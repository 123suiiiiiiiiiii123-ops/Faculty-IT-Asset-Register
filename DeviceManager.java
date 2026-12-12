import java.util.ArrayList;

public class DeviceManager {

    ArrayList<NetworkDevice> devices = new ArrayList<>();

   
    public void addDevice(NetworkDevice device) {
        devices.add(device);
        System.out.println("Device added successfully!");
    }


    public void viewDevices() {
        if (devices.isEmpty()) {
            System.out.println("No devices found!");
            return;
        }

        for (NetworkDevice device : devices) {
            device.displayInfo();
        }
    }


    public void searchDevice(String ip) {
        for (NetworkDevice device : devices) {
            if (device.ipAddress.equals(ip)) {
                System.out.println("Device Found:");
                device.displayInfo();
                return;
            }
        }

        System.out.println("Device not found!");
    }

 
    public void deleteDevice(String ip) {
        for (NetworkDevice device : devices) {
            if (device.ipAddress.equals(ip)) {
                devices.remove(device);
                System.out.println("Device deleted successfully!");
                return;
            }
        }

        System.out.println("Device not found!");
    }
}