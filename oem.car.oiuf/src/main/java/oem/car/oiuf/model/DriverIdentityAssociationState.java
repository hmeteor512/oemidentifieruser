package oem.car.oiuf.model;

/**
 * State of a driver identity association.
 */
public enum DriverIdentityAssociationState {
    /**
     * Association is active and valid.
     */
    ASSOCIATED,

    /**
     * Association is pending verification.
     */
    PENDING,

    /**
     * Association is temporarily suspended.
     */
    SUSPENDED,

    /**
     * Association has been removed or is invalid.
     */
    DISASSOCIATED
}
