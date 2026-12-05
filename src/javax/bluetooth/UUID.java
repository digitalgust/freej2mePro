package javax.bluetooth;

public class UUID {

    private static final long[] baseUUID = { 0x00000000L, 0x00001000L, 0x80000080L, 0x5F9B34FBL };

    private long[] UUIDval = { 0x00000000L, 0x00000000L, 0x00000000L, 0x00000000L };

    public UUID(long uuidValue) throws IllegalArgumentException {
        if (uuidValue < 0L || uuidValue > 0xffffffffL) {
            throw new IllegalArgumentException("Invalid UUID Value, must be between 0 an (2^32)-1");
        } else {
            UUIDval[0] = uuidValue;
            UUIDval[1] = baseUUID[1];
            UUIDval[2] = baseUUID[2];
            UUIDval[3] = baseUUID[3];
        }
    }

    public UUID(String uuidValue, boolean shortUUID)
            throws IllegalArgumentException, NullPointerException, NumberFormatException {
        int length = uuidValue.length();

        if (length == 0 || length > 32 || (shortUUID && length > 8)) {
            throw new IllegalArgumentException("Received an UUID with invalid length.");
        }

        if (shortUUID) {
            String formattedUuidValue = String.format("%1$" + 8 + "s", uuidValue).replace(' ', '0');
            UUIDval[0] = Long.parseLong(formattedUuidValue, 16);
            UUIDval[1] = baseUUID[1];
            UUIDval[2] = baseUUID[2];
            UUIDval[3] = baseUUID[3];
        } else {
            String formattedUuidValue = String.format("%1$" + 32 + "s", uuidValue).replace(' ', '0');
            UUIDval[0] = Long.parseLong(formattedUuidValue.substring(0, 8), 16);
            UUIDval[1] = Long.parseLong(formattedUuidValue.substring(8, 16), 16);
            UUIDval[2] = Long.parseLong(formattedUuidValue.substring(16, 24), 16);
            UUIDval[3] = Long.parseLong(formattedUuidValue.substring(24, 32), 16);
        }
    }

    @Override
    public boolean equals(Object value) {
        if (value == null || (value instanceof UUID) == false) {
            return false;
        }

        return ((UUID) value).toString().equals(this.toString());
    }

    @Override
    public int hashCode() {
        return (int) (UUIDval[0] & 0xFFFFFFFF);
    }

    @Override
    public String toString() {
        String uuidString = String.format("%08X", UUIDval[0]) + String.format("%08X", UUIDval[1])
                + String.format("%08X", UUIDval[2]) + String.format("%08X", UUIDval[3]);
        return uuidString.replaceFirst("^0+", "");
    }
}
