package oem.car.oiuf;

import androidx.annotation.NonNull;

import oem.car.oiuf.model.DriverIdentityAssociation;

/**
 * Listener for identity association changes.
 */
public interface IdentityListener {

    /**
     * Called when an identity is bound to a user.
     */
    void onIdentityBound(@NonNull DriverIdentityAssociation association);

    /**
     * Called when an identity is unbound.
     */
    void onIdentityUnbound(@NonNull DriverIdentity identity);
}
