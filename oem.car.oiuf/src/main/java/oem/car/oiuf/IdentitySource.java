package oem.car.oiuf;

/**
 * Defines the origin of a driver identity.
 *
 * <p>The identity source represents where an identifier comes from.
 * Future implementations can extend this enum without affecting the
 * user resolution logic.
 */
public enum IdentitySource {

    /**
     * Physical Key FOB.
     */
    KEY_FOB(0),

    /**
     * NFC card.
     */
    NFC(1),

    /**
     * Bluetooth device.
     */
    BLE(2),

    /**
     * Mobile phone (Digital Key).
     */
    PHONE(3),

    /**
     * Face recognition.
     */
    FACE(4),

    /**
     * Unknown source.
     */
    UNKNOWN(100);

    private final int mSource;

    IdentitySource(int source) {
        mSource = source;
    }

    /**
     * Returns the integer value representing the identity source.
     */
    public int getValue() {
        return mSource;
    }

    /**
     * Returns the {@link IdentitySource} corresponding to the given integer value.
     *
     * @param value the integer value to convert
     * @return the matching IdentitySource, or {@link #UNKNOWN} if no match is found
     */
    public static IdentitySource fromInt(int value) {
        for (IdentitySource source : IdentitySource.values()) {
            if (source.mSource == value) {
                return source;
            }
        }
        return UNKNOWN;
    }
}
