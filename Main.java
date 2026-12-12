import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DeviceManager manager = new DeviceManager();

        int choice;

        do {

            System.out.println("\n===== NETWORK ASSET REGISTER =====");
            System.out.println("1. Add Device");
            System.out.println("2. View All Devices");
            System.out.println("3. Search Device");
            System.out.println("4. Delete Device");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nChoose Device Type:");
                    System.out.println("1. Router");
                    System.out.println("2. Switch");
                    System.out.println("3. Access Point");

                    System.out.print("Enter device type: ");
                    int deviceChoice = input.nextInt();
                    input.nextLine();

                    System.out.print("Device Name: ");
                    String name = input.nextLine();

                    System.out.print("IP Address: ");
                    String ip = input.nextLine();

                    System.out.print("Location: ");
                    String location = input.nextLine();

                    System.out.print("Status: ");
                    String status = input.nextLine();

                    NetworkDevice device = null;

                    switch (deviceChoice) {

                        case 1:

                            System.out.print("Routing Protocol: ");
                            String protocol = input.nextLine();

                            device = new Router(
                                name, ip, location, status, protocol
                            );
                            break;

                        case 2:

                            System.out.print("Number of Ports: ");
                            int ports = input.nextInt();
                            input.nextLine();

                            device = new Switch(
                                name, ip, location, status, ports
                            );
                            break;

                        case 3:

                            System.out.print("WiFi Standard: ");
                            String standard = input.nextLine();

                            device = new AccessPoint(
                                name, ip, location, status, standard
                            );
                            break;

                        default:
                            System.out.println("Invalid device type!");
                    }

                    if (device != null) {
                        manager.addDevice(device);
                    }

                    break;

                case 2:

                    manager.viewDevices();
                    break;

                case 3:

                    System.out.print("Enter IP to search: ");
                    String searchIP = input.nextLine();

                    manager.searchDevice(searchIP);
                    break;

                case 4:

                    System.out.print("Enter IP to delete: ");
                    String deleteIP = input.nextLine();

                    manager.deleteDevice(deleteIP);
                    break;

                case 5:

                    System.out.println("Goodbye!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        input.close();
    }
}