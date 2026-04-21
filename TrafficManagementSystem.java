import java.util.*;

class Vehicle {
    String vehicleNumber;
    String ownerName;
    String type;

    Vehicle(String vehicleNumber, String ownerName, String type) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.type = type;
    }
}

class Violation {
    String vehicleNumber;
    String violationType;
    int fineAmount;

    Violation(String vehicleNumber, String violationType, int fineAmount) {
        this.vehicleNumber = vehicleNumber;
        this.violationType = violationType;
        this.fineAmount = fineAmount;
    }
}

class TrafficSignal {
    String signalName;
    String currentState;

    TrafficSignal(String signalName) {
        this.signalName = signalName;
        this.currentState = "RED";
    }

    void changeSignal() {
        if (currentState.equals("RED")) {
            currentState = "GREEN";
        } else if (currentState.equals("GREEN")) {
            currentState = "YELLOW";
        } else {
            currentState = "RED";
        }
    }
}

public class TrafficManagementSystem {

    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Violation> violations = new ArrayList<>();
    static HashMap<String, TrafficSignal> signals = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Preloaded signals (data)
        signals.put("Signal1", new TrafficSignal("Signal1"));
        signals.put("Signal2", new TrafficSignal("Signal2"));

        while (true) {
            System.out.println("\n===== TRAFFIC MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Add Violation");
            System.out.println("4. View Violations");
            System.out.println("5. Change Traffic Signal");
            System.out.println("6. View Signals");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerVehicle();
                    break;

                case 2:
                    viewVehicles();
                    break;

                case 3:
                    addViolation();
                    break;

                case 4:
                    viewViolations();
                    break;

                case 5:
                    changeSignal();
                    break;

                case 6:
                    viewSignals();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Register Vehicle
    static void registerVehicle() {
        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();

        System.out.print("Enter Vehicle Type (Car/Bike/etc): ");
        String type = sc.nextLine();

        vehicles.add(new Vehicle(number, owner, type));
        System.out.println("Vehicle Registered Successfully!");
    }

    // View Vehicles
    static void viewVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found!");
            return;
        }

        System.out.println("\n--- Vehicle List ---");
        for (Vehicle v : vehicles) {
            System.out.println("Number: " + v.vehicleNumber +
                    ", Owner: " + v.ownerName +
                    ", Type: " + v.type);
        }
    }

    // Add Violation
    static void addViolation() {
        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Violation Type: ");
        String type = sc.nextLine();

        int fine = 0;

        // Simple fine logic
        if (type.equalsIgnoreCase("No Helmet")) {
            fine = 500;
        } else if (type.equalsIgnoreCase("Signal Jump")) {
            fine = 1000;
        } else {
            fine = 300;
        }

        violations.add(new Violation(number, type, fine));
        System.out.println("Violation Added! Fine: ₹" + fine);
    }

    // View Violations
    static void viewViolations() {
        if (violations.isEmpty()) {
            System.out.println("No violations found!");
            return;
        }

        System.out.println("\n--- Violation List ---");
        for (Violation v : violations) {
            System.out.println("Vehicle: " + v.vehicleNumber +
                    ", Violation: " + v.violationType +
                    ", Fine: ₹" + v.fineAmount);
        }
    }

    // Change Signal
    static void changeSignal() {
        System.out.print("Enter Signal Name: ");
        String name = sc.nextLine();

        TrafficSignal signal = signals.get(name);

        if (signal == null) {
            System.out.println("Signal not found!");
            return;
        }

        signal.changeSignal();
        System.out.println("Signal changed to: " + signal.currentState);
    }

    // View Signals
    static void viewSignals() {
        System.out.println("\n--- Traffic Signals ---");
        for (TrafficSignal s : signals.values()) {
            System.out.println(s.signalName + " -> " + s.currentState);
        }
    }
}