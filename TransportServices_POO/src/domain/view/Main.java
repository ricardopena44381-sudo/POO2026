package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.Train;
import domain.TransportService;
import java.util.Scanner;

public class Main {
    private static final int MAX_SERVICES = 50;
    private static TransportService[] services = new TransportService[MAX_SERVICES];
    private static int serviceCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option = 0;

        do {
            printMenu();
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
                switch (option) {
                    case 1:
                        createServiceMenu();
                        break;
                    case 2:
                        showAllServices();
                        break;
                    case 3:
                        searchServiceById();
                        break;
                    case 4:
                        showTotalFares();
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer number.");
            }
            System.out.println();
        } while (option != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=========================================");
        System.out.println("     TRANSPORT SERVICES SYSTEM           ");
        System.out.println("=========================================");
        System.out.println("1. Create a new transport service");
        System.out.println("2. Show all stored services");
        System.out.println("3. Search service by ID");
        System.out.println("4. Calculate total fares of all services");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    private static void createServiceMenu() {
        if (serviceCount >= MAX_SERVICES) {
            System.out.println("Error: Storage capacity reached. Cannot add more services.");
            return;
        }

        System.out.println("\n--- Select Transport Type ---");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println("4. Airplane");
        System.out.println("5. Boat");
        System.out.print("Option: ");

        try {
            int type = Integer.parseInt(scanner.nextLine().trim());
            if (type < 1 || type > 5) {
                System.out.println("Invalid transport type.");
                return;
            }

            System.out.print("Enter unique service ID: ");
            String id = scanner.nextLine().trim();

            if (existsId(id)) {
                System.out.println("Error: A service with ID '" + id + "' already exists.");
                return;
            }

            TransportService newService = null;

            switch (type) {
                case 1:
                    double taxiBaseFare = readDouble("Enter base fare: ");
                    double taxiRateKm = readDouble("Enter rate per km: ");
                    double taxiDistance = readDouble("Enter distance (km): ");
                    newService = new Taxi(id, taxiBaseFare, taxiRateKm, taxiDistance);
                    break;
                case 2:
                    double busFarePassenger = readDouble("Enter fare per passenger: ");
                    int passengerCount = readInt("Enter number of passengers: ");
                    newService = new Bus(id, busFarePassenger, passengerCount);
                    break;
                case 3:
                    double trainRateKm = readDouble("Enter rate per km: ");
                    double trainDistance = readDouble("Enter distance (km): ");
                    double railwayFee = readDouble("Enter fixed railway fee: ");
                    newService = new Train(id, trainRateKm, trainDistance, railwayFee);
                    break;
                case 4:
                    double planeBaseFare = readDouble("Enter base fare: ");
                    double planeRateKg = readDouble("Enter rate per kg of luggage: ");
                    double luggageWeight = readDouble("Enter luggage weight (kg): ");
                    newService = new Airplane(id, planeBaseFare, planeRateKg, luggageWeight);
                    break;
                case 5:
                    double boatBaseFare = readDouble("Enter base fare: ");
                    double boatRateKm = readDouble("Enter rate per km: ");
                    double boatDistance = readDouble("Enter distance (km): ");
                    double boardingFee = readDouble("Enter fixed boarding fee: ");
                    newService = new Boat(id, boatBaseFare, boatRateKm, boatDistance, boardingFee);
                    break;
            }

            services[serviceCount++] = newService;
            System.out.println("Service registered successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Input error: Numeric value expected.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }

    private static void showAllServices() {
        if (serviceCount == 0) {
            System.out.println("No transport services registered yet.");
            return;
        }

        System.out.println("\n--- Registered Transport Services ---");
        for (int i = 0; i < serviceCount; i++) {
            TransportService service = services[i];
            System.out.println((i + 1) + ". " + service.toString());
        }
    }

    private static void searchServiceById() {
        if (serviceCount == 0) {
            System.out.println("No transport services registered yet.");
            return;
        }

        System.out.print("Enter service ID to search: ");
        String searchId = scanner.nextLine().trim();

        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId().equalsIgnoreCase(searchId)) {
                System.out.println("Service found:");
                System.out.println(services[i].toString());
                return;
            }
        }

        System.out.println("No service found with ID: " + searchId);
    }

    private static void showTotalFares() {
        if (serviceCount == 0) {
            System.out.println("No transport services registered yet.");
            return;
        }

        double total = 0.0;
        for (int i = 0; i < serviceCount; i++) {
            total += services[i].calculateFare();
        }

        System.out.printf("Total calculated fares across %d service(s): $%.2f%n", serviceCount, total);
    }

    private static boolean existsId(String id) {
        if (id == null || id.isEmpty()) {
            return false;
        }
        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }
}
