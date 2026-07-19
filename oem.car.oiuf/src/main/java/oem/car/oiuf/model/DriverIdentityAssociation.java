package oem.car.oiuf.model;

import androidx.annotation.NonNull;

import oem.car.oiuf.DriverIdentity;

import java.util.Objects;

/**
 * Represents an association between a physical driver identity and an Android user.
 */
public final class DriverIdentityAssociation {

    @NonNull
    private final DriverIdentity mIdentity;
    @NonNull
    private final UserInfoIdentifier mUserIdentifier;
    @NonNull
    private final DriverIdentityAssociationState mState;
    private final long mLastUpdatedMillis;

    public DriverIdentityAssociation(
            @NonNull DriverIdentity identity,
            @NonNull UserInfoIdentifier userIdentifier,
            @NonNull DriverIdentityAssociationState state,
            long lastUpdatedMillis) {
        mIdentity = Objects.requireNonNull(identity);
        mUserIdentifier = Objects.requireNonNull(userIdentifier);
        mState = Objects.requireNonNull(state);
        mLastUpdatedMillis = lastUpdatedMillis;
    }

    @NonNull
    public DriverIdentity getIdentity() {
        return mIdentity;
    }

    @NonNull
    public UserInfoIdentifier getUserIdentifier() {
        return mUserIdentifier;
    }

    public int getUserId() {
        return mUserIdentifier.getUserId();
    }

    @NonNull
    public DriverIdentityAssociationState getState() {
        return mState;
    }

    public long getLastUpdatedMillis() {
        return mLastUpdatedMillis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DriverIdentityAssociation that = (DriverIdentityAssociation) o;
        return mLastUpdatedMillis == that.mLastUpdatedMillis &&
                mIdentity.equals(that.mIdentity) &&
                mUserIdentifier.equals(that.mUserIdentifier) &&
                mState == that.mState;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mIdentity, mUserIdentifier, mState, mLastUpdatedMillis);
    }

    @Override
    @NonNull
    public String toString() {
        return "DriverIdentityAssociation{" +
                "identity=" + mIdentity +
                ", userIdentifier=" + mUserIdentifier +
                ", state=" + mState +
                ", lastUpdatedMillis=" + mLastUpdatedMillis +
                '}';
    }
}
