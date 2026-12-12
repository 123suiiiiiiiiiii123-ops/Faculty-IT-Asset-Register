public class AccessPoint extends NetworkDevice {

   
    String wifiStandard;


    public AccessPoint(String name, String ip,
                       String location, String status,
                       String standard) {

        super(name, "Access Point", ip, location, status);

        wifiStandard = standard;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("WiFi Standard: " + wifiStandard);
        System.out.println("------------------------");
    }
}
