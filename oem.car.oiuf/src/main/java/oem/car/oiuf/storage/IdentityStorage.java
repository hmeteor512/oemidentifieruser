package oem.car.oiuf.storage;

import androidx.annotation.NonNull;

import oem.car.oiuf.model.DriverIdentityAssociation;

import java.util.List;

/**
 * Interface for persistence backend of driver identities.
 */
public interface IdentityStorage {

    /**
     * Saves all associations to persistent storage.
     */
    void save(@NonNull List<DriverIdentityAssociation> associations);

    /**
     * Loads all associations from persistent storage.
     */
    @NonNull
    List<DriverIdentityAssociation> load();
}
