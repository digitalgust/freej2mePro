package javax.bluetooth;

public class DeviceClass {

    public DeviceClass(int record) {
    }

    public int getMajorDeviceClass() {
        return 0x200;
    }

    public int getMinorDeviceClass() {
        return 0x04;
    }

    public int getServiceClasses() {
        return 0x22000 | 0x100000;
    }

}
