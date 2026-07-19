package oem.car.oiuf.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.DriverIdentity;
import oem.car.oiuf.cache.IdentityCache;
import oem.car.oiuf.model.DriverIdentityAssociation;
import oem.car.oiuf.model.UserInfoIdentifier;
import oem.car.oiuf.repository.IdentityRepository;

import java.util.List;
import java.util.Objects;

/**
 * Orchestrates Cache and Repository to ensure consistency.
 */
public final class IdentityStore {

    private final IdentityCache mCache;
    private final IdentityRepository mRepository;
    private final UserInfoManager mUserInfoManager;

    public IdentityStore(@NonNull IdentityCache cache,
                         @NonNull IdentityRepository repository,
                         @NonNull UserInfoManager userInfoManager) {
        mCache = Objects.requireNonNull(cache);
        mRepository = Objects.requireNonNull(repository);
        mUserInfoManager = Objects.requireNonNull(userInfoManager);
        // Load initial data from repository to cache
        syncFromRepository();
    }

    public void put(@NonNull DriverIdentityAssociation association) {
        mCache.put(association);
        mUserInfoManager.updateUserInfo(association.getUserIdentifier());
        saveAll();
    }

    @Nullable
    public DriverIdentityAssociation get(@NonNull DriverIdentity identity) {
        return mCache.get(identity);
    }

    public void remove(@NonNull DriverIdentity identity) {
        DriverIdentityAssociation association = mCache.get(identity);
        if (association != null) {
            mCache.remove(identity);
            // We might want to keep UserInfo if other identities point to the same user.
            // For now, let's keep it simple.
            saveAll();
        }
    }

    @NonNull
    public List<DriverIdentityAssociation> getAll() {
        return mCache.getAll();
    }

    private void saveAll() {
        mRepository.saveAll(mCache.getAll());
    }

    private void syncFromRepository() {
        List<DriverIdentityAssociation> associations = mRepository.fetchAll();
        for (DriverIdentityAssociation association : associations) {
            // Enrich with full UserInfoIdentifier
            UserInfoIdentifier fullUserInfo = mUserInfoManager.getUserInfo(association.getUserId());
            DriverIdentityAssociation enrichedAssociation = association;
            if (fullUserInfo != null) {
                enrichedAssociation = new DriverIdentityAssociation(
                        association.getIdentity(),
                        fullUserInfo,
                        association.getState(),
                        association.getLastUpdatedMillis()
                );
            }
            mCache.put(enrichedAssociation);
        }
    }
}
