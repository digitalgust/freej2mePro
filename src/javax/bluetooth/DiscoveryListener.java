package javax.bluetooth;

public interface DiscoveryListener
{

    static final int INQUIRY_COMPLETED = 0x00;

    static final int INQUIRY_ERROR = 0x07;

    static final int INQUIRY_TERMINATED = 0x05;

    static final int SERVICE_SEARCH_COMPLETED = 0x01;

    static final int SERVICE_SEARCH_DEVICE_NOT_REACHABLE  = 0x06;

    static final int SERVICE_SEARCH_ERROR = 0x03;

    static final int SERVICE_SEARCH_NO_RECORDS = 0x04;

    static final int SERVICE_SEARCH_TERMINATED = 0x02;

    void deviceDiscovered(RemoteDevice btDevice, DeviceClass cod);

    void inquiryCompleted(int discType);

    void servicesDiscovered(int transID, ServiceRecord[] servRecord);

    void serviceSearchCompleted(int transID, int respCode);

}
