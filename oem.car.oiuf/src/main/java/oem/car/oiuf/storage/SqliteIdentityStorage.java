package oem.car.oiuf.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

import oem.car.oiuf.DriverIdentity;
import oem.car.oiuf.IdentitySource;
import oem.car.oiuf.model.DriverIdentityAssociation;
import oem.car.oiuf.model.DriverIdentityAssociationState;
import oem.car.oiuf.model.UserInfoIdentifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * SQLite implementation of {@link IdentityStorage}.
 */
public final class SqliteIdentityStorage implements IdentityStorage {

    private static final String DATABASE_NAME = "identity_user_framework.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ASSOCIATIONS = "associations";
    private static final String COLUMN_IDENTIFIER = "identifier";
    private static final String COLUMN_SOURCE = "source";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_STATE = "state";
    private static final String COLUMN_LAST_UPDATED = "last_updated";

    private final OpenHelper mOpenHelper;

    public SqliteIdentityStorage(@NonNull Context context) {
        mOpenHelper = new OpenHelper(Objects.requireNonNull(context));
    }

    @Override
    public void save(@NonNull List<DriverIdentityAssociation> associations) {
        SQLiteDatabase db = mOpenHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Simple sync: clear and insert all
            db.delete(TABLE_ASSOCIATIONS, null, null);
            for (DriverIdentityAssociation association : associations) {
                ContentValues values = new ContentValues();
                values.put(COLUMN_IDENTIFIER, association.getIdentity().getIdentifier());
                values.put(COLUMN_SOURCE, association.getIdentity().getSource().getValue());
                values.put(COLUMN_USER_ID, association.getUserId());
                values.put(COLUMN_STATE, association.getState().name());
                values.put(COLUMN_LAST_UPDATED, association.getLastUpdatedMillis());
                db.insert(TABLE_ASSOCIATIONS, null, values);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    @Override
    @NonNull
    public List<DriverIdentityAssociation> load() {
        List<DriverIdentityAssociation> result = new ArrayList<>();
        SQLiteDatabase db = mOpenHelper.getReadableDatabase();
        try (Cursor cursor = db.query(TABLE_ASSOCIATIONS, null, null, null, null, null, null)) {
            while (cursor.moveToNext()) {
                String identifier = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IDENTIFIER));
                int sourceVal = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SOURCE));
                int userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID));
                String stateName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATE));
                long lastUpdated = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_LAST_UPDATED));

                DriverIdentity identity = new DriverIdentity(identifier, IdentitySource.fromInt(sourceVal));
                // Note: We reconstruct UserInfoIdentifier with placeholder profileIndex.
                // It should be enriched from UserInfoManager.
                UserInfoIdentifier userIdentifier = new UserInfoIdentifier(-1, userId, null); 
                
                DriverIdentityAssociation association = new DriverIdentityAssociation(
                        identity,
                        userIdentifier,
                        DriverIdentityAssociationState.valueOf(stateName),
                        lastUpdated
                );
                result.add(association);
            }
        }
        return result;
    }

    private static class OpenHelper extends SQLiteOpenHelper {
        OpenHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE " + TABLE_ASSOCIATIONS + " (" +
                    COLUMN_IDENTIFIER + " TEXT, " +
                    COLUMN_SOURCE + " INTEGER, " +
                    COLUMN_USER_ID + " INTEGER, " +
                    COLUMN_STATE + " TEXT, " +
                    COLUMN_LAST_UPDATED + " INTEGER, " +
                    "PRIMARY KEY (" + COLUMN_IDENTIFIER + ", " + COLUMN_SOURCE + ")" +
                    ")");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSOCIATIONS);
            onCreate(db);
        }
    }
}
