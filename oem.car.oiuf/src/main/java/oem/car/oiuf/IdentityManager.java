package oem.car.oiuf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.model.DriverIdentityAssociation;
import oem.car.oiuf.model.UserInfoIdentifier;

import java.util.List;

/**
 * Manager for driver identity and Android user associations.
 */
public interface IdentityManager {

    /**
     * Resolves a physical identity to an association.
     */
    @Nullable
    DriverIdentityAssociation resolve(@NonNull DriverIdentity identity);

    /**
     * Binds a physical identity to an Android user.
     */
    void bind(@NonNull DriverIdentity identity, @NonNull UserInfoIdentifier userIdentifier);

    /**
     * Unbinds a physical identity.
     */
    void unbind(@NonNull DriverIdentity identity);

    /**
     * Finds association for a given user ID.
     */
    @Nullable
    DriverIdentityAssociation findByUserId(int userId);

    /**
     * Returns all associations.
     */
    @NonNull
    List<DriverIdentityAssociation> getAllAssociations();

    /**
     * Adds a listener for changes.
     */
    void addListener(@NonNull IdentityListener listener);

    /**
     * Removes a listener.
     */
    void removeListener(@NonNull IdentityListener listener);
}
