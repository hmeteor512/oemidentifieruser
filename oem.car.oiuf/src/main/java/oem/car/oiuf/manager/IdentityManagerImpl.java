package oem.car.oiuf.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import oem.car.oiuf.DriverIdentity;
import oem.car.oiuf.IdentityListener;
import oem.car.oiuf.IdentityManager;
import oem.car.oiuf.model.DriverIdentityAssociation;
import oem.car.oiuf.model.DriverIdentityAssociationState;
import oem.car.oiuf.model.UserInfoIdentifier;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Implementation of {@link IdentityManager}.
 */
public final class IdentityManagerImpl implements IdentityManager {

    private final IdentityStore mStore;
    private final List<IdentityListener> mListeners = new CopyOnWriteArrayList<>();

    public IdentityManagerImpl(@NonNull IdentityStore store) {
        mStore = Objects.requireNonNull(store);
    }

    @Override
    @Nullable
    public DriverIdentityAssociation resolve(@NonNull DriverIdentity identity) {
        return mStore.get(identity);
    }

    @Override
    public void bind(@NonNull DriverIdentity identity, @NonNull UserInfoIdentifier userIdentifier) {
        DriverIdentityAssociation association = new DriverIdentityAssociation(
                identity,
                userIdentifier,
                DriverIdentityAssociationState.ASSOCIATED,
                System.currentTimeMillis()
        );
        mStore.put(association);
        notifyBound(association);
    }

    @Override
    public void unbind(@NonNull DriverIdentity identity) {
        mStore.remove(identity);
        notifyUnbound(identity);
    }

    @Override
    @Nullable
    public DriverIdentityAssociation findByUserId(int userId) {
        for (DriverIdentityAssociation association : mStore.getAll()) {
            if (association.getUserId() == userId) {
                return association;
            }
        }
        return null;
    }

    @Override
    @NonNull
    public List<DriverIdentityAssociation> getAllAssociations() {
        return mStore.getAll();
    }

    @Override
    public void addListener(@NonNull IdentityListener listener) {
        if (!mListeners.contains(listener)) {
            mListeners.add(listener);
        }
    }

    @Override
    public void removeListener(@NonNull IdentityListener listener) {
        mListeners.remove(listener);
    }

    private void notifyBound(DriverIdentityAssociation association) {
        for (IdentityListener listener : mListeners) {
            listener.onIdentityBound(association);
        }
    }

    private void notifyUnbound(DriverIdentity identity) {
        for (IdentityListener listener : mListeners) {
            listener.onIdentityUnbound(identity);
        }
    }
}
