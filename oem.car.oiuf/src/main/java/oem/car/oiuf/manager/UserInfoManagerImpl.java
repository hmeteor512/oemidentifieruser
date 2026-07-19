package oem.car.oiuf.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.model.UserInfoIdentifier;
import oem.car.oiuf.storage.UserInfoStorage;

import java.util.Objects;

/**
 * Implementation of {@link UserInfoManager}.
 */
public final class UserInfoManagerImpl implements UserInfoManager {

    private final UserInfoStorage mStorage;

    public UserInfoManagerImpl(@NonNull UserInfoStorage storage) {
        mStorage = Objects.requireNonNull(storage);
    }

    @Override
    @Nullable
    public UserInfoIdentifier getUserInfo(int userId) {
        return mStorage.load(userId);
    }

    @Override
    public void updateUserInfo(@NonNull UserInfoIdentifier userInfo) {
        mStorage.save(userInfo);
    }

    @Override
    public void removeUserInfo(int userId) {
        mStorage.remove(userId);
    }
}
