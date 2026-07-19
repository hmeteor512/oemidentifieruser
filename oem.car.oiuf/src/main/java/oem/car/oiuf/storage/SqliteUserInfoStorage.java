package oem.car.oiuf.storage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.model.UserInfoIdentifier;

import java.util.Objects;

/**
 * SQLite implementation of {@link UserInfoStorage}.
 */
public final class SqliteUserInfoStorage implements UserInfoStorage {

    private static final String DATABASE_NAME = "user_info.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USER_INFO = "user_info";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_PROFILE_INDEX = "profile_index";

    private final OpenHelper mOpenHelper;

    public SqliteUserInfoStorage(@NonNull Context context) {
        mOpenHelper = new OpenHelper(Objects.requireNonNull(context));
    }

    @Override
    public void save(@NonNull UserInfoIdentifier userInfo) {
        SQLiteDatabase db = mOpenHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_ID, userInfo.getUserId());
        values.put(COLUMN_PROFILE_INDEX, userInfo.getProfileIndex());
        db.insertWithOnConflict(TABLE_USER_INFO, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    @Override
    @Nullable
    public UserInfoIdentifier load(int userId) {
        SQLiteDatabase db = mOpenHelper.getReadableDatabase();
        try (Cursor cursor = db.query(TABLE_USER_INFO, null,
                COLUMN_USER_ID + "=?", new String[]{String.valueOf(userId)},
                null, null, null)) {
            if (cursor.moveToFirst()) {
                int profileIndex = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PROFILE_INDEX));
                return new UserInfoIdentifier(profileIndex, userId, null);
            }
        }
        return null;
    }

    @Override
    public void remove(int userId) {
        SQLiteDatabase db = mOpenHelper.getWritableDatabase();
        db.delete(TABLE_USER_INFO, COLUMN_USER_ID + "=?", new String[]{String.valueOf(userId)});
    }

    private static class OpenHelper extends SQLiteOpenHelper {
        OpenHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE " + TABLE_USER_INFO + " (" +
                    COLUMN_USER_ID + " INTEGER PRIMARY KEY, " +
                    COLUMN_PROFILE_INDEX + " INTEGER" +
                    ")");
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_INFO);
            onCreate(db);
        }
    }
}
