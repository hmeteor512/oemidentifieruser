package oem.car.oiuf.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.model.UserInfoIdentifier;

/**
 * Manager for user-specific information.
 */
public interface UserInfoManager {

    /**
     * Gets user information for a given user ID.
     */
    @Nullable
    UserInfoIdentifier getUserInfo(int userId);

    /**
     * Updates user information.
     */
    void updateUserInfo(@NonNull UserInfoIdentifier userInfo);

    /**
     * Removes user information.
     */
    void removeUserInfo(int userId);
}
