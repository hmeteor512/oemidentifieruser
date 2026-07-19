package oem.car.oiuf.repository;

import androidx.annotation.NonNull;

import oem.car.oiuf.model.DriverIdentityAssociation;
import oem.car.oiuf.storage.IdentityStorage;

import java.util.List;
import java.util.Objects;

/**
 * Repository for driver identity associations.
 * Handles CRUD operations without business logic.
 */
public final class IdentityRepository {

    private final IdentityStorage mStorage;

    public IdentityRepository(@NonNull IdentityStorage storage) {
        mStorage = Objects.requireNonNull(storage);
    }

    public void saveAll(@NonNull List<DriverIdentityAssociation> associations) {
        mStorage.save(associations);
    }

    @NonNull
    public List<DriverIdentityAssociation> fetchAll() {
        return mStorage.load();
    }
}
