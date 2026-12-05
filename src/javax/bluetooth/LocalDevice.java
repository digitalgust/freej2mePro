package javax.bluetooth;

import javax.microedition.io.Connection;

import java.util.Hashtable;

public class LocalDevice {

    private static LocalDevice locDevc;

    private static DiscoveryAgent disAgnt;

    private static DeviceClass devcCls;

    private static ServiceRecord srvcRcd;

    private static Hashtable<String, String> properties = new Hashtable<String, String>();

    static { /* We won't have functional Bluetooth yet */
        properties.put("bluetooth.api.version", "0.0");
        properties.put("bluetooth.master.switch", "false");
        properties.put("bluetooth.sd.attr.retrievable.max", "0");
        properties.put("bluetooth.connected.devices.max", "0");
        properties.put("bluetooth.l2cap.receiveMTU.max", "0");
        properties.put("bluetooth.sd.trans.max", "0");
        properties.put("bluetooth.connected.inquiry.scan", "false");
        properties.put("bluetooth.connected.page.scan", "false");
        properties.put("bluetooth.connected.inquiry", "false");
        properties.put("bluetooth.connected.page", "false");
    }

    public String getBluetoothAddress() throws BluetoothStateException {
        return "000000000000";
    }

    public DeviceClass getDeviceClass() {
        return devcCls;
    }

    public int getDiscoverable() {
        return DiscoveryAgent.NOT_DISCOVERABLE;
    }

    public DiscoveryAgent getDiscoveryAgent() {
        return disAgnt;
    }

    public String getFriendlyName() {
        return "noDevice";
    }

    public static LocalDevice getLocalDevice() throws BluetoothStateException {
        return locDevc;
    }

    public static String getProperty(String property) {
        return properties.get(property);
    }

    public ServiceRecord getRecord(Connection notifier) throws IllegalArgumentException, NullPointerException {
        return srvcRcd;
    }

    public static boolean isPowerOn() {
        return false;
    }

    public boolean setDiscoverable(int mode) throws IllegalArgumentException, BluetoothStateException {
        return false;
    }

    public void updateRecord(ServiceRecord srvRecord)
            throws NullPointerException, IllegalArgumentException, ServiceRegistrationException {
    }

}
