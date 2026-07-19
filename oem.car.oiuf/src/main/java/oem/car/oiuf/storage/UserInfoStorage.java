package oem.car.oiuf.storage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.model.UserInfoIdentifier;

/**
 * Interface for persisting user-specific information like profile indices.
 */
public interface UserInfoStorage {

    /**
     * Saves the user info identifier.
     */
    void save(@NonNull UserInfoIdentifier userInfo);

    /**
     * Loads the user info identifier for a specific user ID.
     */
    @Nullable
    UserInfoIdentifier load(int userId);

    /**
     * Removes user info for a specific user ID.
     */
    void remove(int userId);
}
