public class Switch extends NetworkDevice {

 
    int numberOfPorts;

  
    public Switch(String name, String ip,
                  String location, String status,
                  int ports) {

        super(name, "Switch", ip, location, status);

        numberOfPorts = ports;
    }

   
    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("Number of Ports: " + numberOfPorts);
        System.out.println("------------------------");
    }
}
