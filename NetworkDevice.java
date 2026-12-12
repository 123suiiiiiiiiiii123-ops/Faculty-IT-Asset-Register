public class NetworkDevice {

   
    String deviceName;
    String deviceType;
    String ipAddress;
    String location;
    String status;

 
    public NetworkDevice(String name, String type,
                         String ip, String loc, String stat) {

        deviceName = name;
        deviceType = type;
        ipAddress = ip;
        location = loc;
        status = stat;
    }


    public void displayInfo() {

        System.out.println("Device Name: " + deviceName);
        System.out.println("Device Type: " + deviceType);
        System.out.println("IP Address: " + ipAddress);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);

    }  
}