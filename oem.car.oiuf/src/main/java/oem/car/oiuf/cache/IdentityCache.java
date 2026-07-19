package oem.car.oiuf.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.DriverIdentity;
import oem.car.oiuf.model.DriverIdentityAssociation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory cache for driver identity associations.
 * Provides O(1) lookup for identities.
 */
public final class IdentityCache {

    private final Map<DriverIdentity, DriverIdentityAssociation> mCache = new ConcurrentHashMap<>();

    public void put(@NonNull DriverIdentityAssociation association) {
        mCache.put(association.getIdentity(), association);
    }

    @Nullable
    public DriverIdentityAssociation get(@NonNull DriverIdentity identity) {
        return mCache.get(identity);
    }

    public void remove(@NonNull DriverIdentity identity) {
        mCache.remove(identity);
    }

    @NonNull
    public List<DriverIdentityAssociation> getAll() {
        return new ArrayList<>(mCache.values());
    }

    public void clear() {
        mCache.clear();
    }
}
