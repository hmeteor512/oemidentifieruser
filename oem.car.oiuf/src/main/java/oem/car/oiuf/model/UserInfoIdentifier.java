package oem.car.oiuf.model;

import android.content.pm.UserInfo;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Objects;

/**
 * Identifier for an Android user, including profile index and detailed user information.
 */
public final class UserInfoIdentifier implements Parcelable {

    private final int mProfileIndex;
    private final int mUserId;
    @Nullable
    private final UserInfo mUserInfo;

    public UserInfoIdentifier(int profileIndex, int userId, @Nullable UserInfo userInfo) {
        mProfileIndex = profileIndex;
        mUserId = userId;
        mUserInfo = userInfo;
    }

    protected UserInfoIdentifier(Parcel in) {
        mProfileIndex = in.readInt();
        mUserId = in.readInt();
        mUserInfo = in.readParcelable(UserInfo.class.getClassLoader());
    }

    public int getProfileIndex() {
        return mProfileIndex;
    }

    public int getUserId() {
        return mUserId;
    }

    @Nullable
    public UserInfo getUserInfo() {
        return mUserInfo;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(mProfileIndex);
        dest.writeInt(mUserId);
        dest.writeParcelable(mUserInfo, flags);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<UserInfoIdentifier> CREATOR = new Creator<UserInfoIdentifier>() {
        @Override
        public UserInfoIdentifier createFromParcel(Parcel in) {
            return new UserInfoIdentifier(in);
        }

        @Override
        public UserInfoIdentifier[] newArray(int size) {
            return new UserInfoIdentifier[size];
        }
    };

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserInfoIdentifier that = (UserInfoIdentifier) o;
        return mProfileIndex == that.mProfileIndex && mUserId == that.mUserId && Objects.equals(mUserInfo, that.mUserInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mProfileIndex, mUserId, mUserInfo);
    }

    @Override
    @NonNull
    public String toString() {
        return "UserInfoIdentifier{" +
                "profileIndex=" + mProfileIndex +
                ", userId=" + mUserId +
                ", userInfo=" + mUserInfo +
                '}';
    }
}
