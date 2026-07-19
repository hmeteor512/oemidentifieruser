package oem.car.oiuf;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Objects;

/**
 * Represents a physical driver identity identifier and its source.
 */
public final class DriverIdentity implements Parcelable {

    @NonNull
    private final String mIdentifier;
    @NonNull
    private final IdentitySource mSource;

    public DriverIdentity(@NonNull String identifier, @NonNull IdentitySource source) {
        mIdentifier = Objects.requireNonNull(identifier);
        mSource = Objects.requireNonNull(source);
    }

    protected DriverIdentity(Parcel in) {
        mIdentifier = in.readString();
        mSource = IdentitySource.fromInt(in.readInt());
    }

    @NonNull
    public String getIdentifier() {
        return mIdentifier;
    }

    @NonNull
    public IdentitySource getSource() {
        return mSource;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(mIdentifier);
        dest.writeInt(mSource.getValue());
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<DriverIdentity> CREATOR = new Creator<DriverIdentity>() {
        @Override
        public DriverIdentity createFromParcel(Parcel in) {
            return new DriverIdentity(in);
        }

        @Override
        public DriverIdentity[] newArray(int size) {
            return new DriverIdentity[size];
        }
    };

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DriverIdentity that = (DriverIdentity) o;
        return mIdentifier.equals(that.mIdentifier) && mSource == that.mSource;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mIdentifier, mSource);
    }

    @Override
    @NonNull
    public String toString() {
        return "DriverIdentity{" +
                "identifier='" + mIdentifier + '\'' +
                ", source=" + mSource +
                '}';
    }
}
