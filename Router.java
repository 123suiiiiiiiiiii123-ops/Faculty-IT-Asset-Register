public class Router extends NetworkDevice {

    
    String routingProtocol;

 
    public Router(String name, String ip,
                  String location, String status,
                  String protocol) {

        super(name, "Router", ip, location, status);

        routingProtocol = protocol;
    }

 
    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("Routing Protocol: " + routingProtocol);
        System.out.println("------------------------");
    }
}