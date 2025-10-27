import java.io.*;
import java.util.*;
import problemdomain.*;

public class DriveMastersApp {

    private static ArrayList<Vehicle> inventory = new ArrayList<Vehicle>();

    // IMPORTANT: vehicles.txt lives in /res now, not project root
    private static final String DATA_FILE = "res/vehicles.txt";

    public static void main(String[] args) {
        loadData();

        Scanner in = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Welcome to DriveMasters\n");
            System.out.println("Please choose any option below");
            System.out.println("---------------------------------");
            System.out.println("1\tPurchase Vehicle");
            System.out.println("2\tDisplay Vehicles by Type");
            System.out.println("3\tDisplay Vehicles by Subtype");
            System.out.println("4\tProduce a Random List of Vehicles");
            System.out.println("5\tSave & Exit\n");

            System.out.print("Enter option: ");
            String choice = in.nextLine().trim();

            if (choice.equals("1")) {
                purchaseVehicle(in);
            } else if (choice.equals("2")) {
                displayByType(in);
            } else if (choice.equals("3")) {
                displayBySubtype(in);
            } else if (choice.equals("4")) {
                randomVehicles(in);
            } else if (choice.equals("5")) {
                saveData();
                System.out.println("\nGoodbye!");
                running = false;
            } else {
                System.out.println("Invalid option.\n");
            }
        }

        in.close();
    }

    // -------------------------------------------------
    // loadData(): read res/vehicles.txt into inventory
    // -------------------------------------------------
    private static void loadData() {
        inventory.clear();
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(DATA_FILE));
            String line;
            while ((line = br.readLine()) != null) {
                // split by ';'
                String[] parts = line.split(";");
                
                String carID = parts[0];
                char first = carID.charAt(0);

                if (first == '1') {
                    // Sedan format:
                    //TrunkSize
                    String trunkCode = parts[10];

                    inventory.add(
                        new Sedan(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7],
                            Double.parseDouble(parts[8]),
                            Integer.parseInt(parts[9]),
                            trunkCode
                        )
                    );

                } else if (first == '2') {
                    //Hatchback format:
                    //HatchType
                    String hatchCode = parts[10];

                    inventory.add(
                        new Hatchback(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7],
                            Double.parseDouble(parts[8]),
                            Integer.parseInt(parts[9]),
                            hatchCode
                        )
                    );

                } else if (first == '3') {
                    // SUV format:
                    // ...;DriveTrain;..
                    inventory.add(
                        new SUV(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7],
                            Double.parseDouble(parts[8]),
                            Integer.parseInt(parts[9])
                        )
                    );

                } else if (first == '4' || first == '5') {
                    // Hybrid format:
                    // ...;Quantity;PowerTrain;ElectricRange;
                    String powerTrainCode = parts[10];
                    int electricRange = Integer.parseInt(parts[11]);

                    inventory.add(
                        new Hybrid(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7],
                            Double.parseDouble(parts[8]),
                            Integer.parseInt(parts[9]),
                            powerTrainCode,
                            electricRange
                        )
                    );

                } else if (first == '6') {
                    // Pickup Truck format:
                    // ...;CargoBeds;CargoCapacity
                    String bedsCode = parts[10];
                    int capacity = Integer.parseInt(parts[11]);

                    inventory.add(
                        new PickupTruck(
                            parts[0], parts[1], parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Integer.parseInt(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7],
                            Double.parseDouble(parts[8]),
                            Integer.parseInt(parts[9]),
                            bedsCode,
                            capacity
                        )
                    );
                } else {
                    // Unknown 
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading data from " + DATA_FILE + ": " + e.getMessage());
        } finally {
            try {
                if (br != null) { br.close(); }
            } catch (IOException e) {
                // ignore
            }
        }
    }

    // purchaseVehicle(): menu option 1
    private static void purchaseVehicle(Scanner in) {
        System.out.print("Enter CarId: ");
        String id = in.nextLine().trim();

        Vehicle found = null;
        for (Vehicle v : inventory) {
            if (v.getCarID().equals(id)) {
                found = v;
                break;
            }
        }

        if (found == null) {
            System.out.println("\nCarID not found.\n");
            return;
        }

        if (found.getQuantity() > 0) {
            found.decrementQuantity();
            System.out.println("\nThe Vehicle \"" 
                    + found.getVehicleType() + " " 
                    + found.getSubType() 
                    + "\" has been checked out.\n");
        } else {
            System.out.println("\nThat vehicle is not available.\n");
        }
    }

    // displayByType(): menu option 2
    private static void displayByType(Scanner in) {
        System.out.print("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car) ");
        String type = in.nextLine().trim();

        System.out.println("\nMatching vehicles:\n");

        for (Vehicle v : inventory) {
            if (v.getVehicleType().equalsIgnoreCase(type)) {
                System.out.println(v.toString());
                System.out.println();
            }
        }
    }

    // displayBySubtype(): menu option 3
    private static void displayBySubtype(Scanner in) {

        System.out.println("#\tSub Type");
        System.out.println("1\tSedan");
        System.out.println("2\tHatchBack");
        System.out.println("3\tSUV");
        System.out.println("4\tHybrid");
        System.out.println("5\tPickup Truck\n");

        System.out.print("Enter type of vehicle: ");
        String opt = in.nextLine().trim();

        if (opt.equals("1")) {
            System.out.print("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk): ");
            String code = in.nextLine().trim();

            System.out.println("\nMatching Vehicles:\n");
            for (Vehicle v : inventory) {
                if (v instanceof Sedan) {
                    Sedan s = (Sedan) v;
                    if (s.getTrunkSize().equalsIgnoreCase(code)) {
                        System.out.println(s.toString());
                        System.out.println();
                    }
                }
            }

        } else if (opt.equals("2")) {
            System.out.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate): ");
            String code = in.nextLine().trim();

            System.out.println("\nMatching Vehicles:\n");
            for (Vehicle v : inventory) {
                if (v instanceof Hatchback) {
                    Hatchback h = (Hatchback) v;
                    if (h.getHatchType().equalsIgnoreCase(code)) {
                        System.out.println(h.toString());
                        System.out.println();
                    }
                }
            }

        } else if (opt.equals("3")) {
            System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive): ");
            String drive = in.nextLine().trim();

            System.out.println("\nMatching Vehicles:\n");
            for (Vehicle v : inventory) {
                if (v instanceof SUV) {
                    if (v.getDrivetrain().equalsIgnoreCase(drive)) {
                        System.out.println(v.toString());
                        System.out.println();
                    }
                }
            }

        } else if (opt.equals("4")) {
            System.out.print("Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid): ");
            String ptrain = in.nextLine().trim();

            System.out.println("\nMatching Vehicles:\n");
            for (Vehicle v : inventory) {
                if (v instanceof Hybrid) {
                    Hybrid h = (Hybrid) v;
                    if (h.getPowerTrain().equalsIgnoreCase(ptrain)) {
                        System.out.println(h.toString());
                        System.out.println();
                    }
                }
            }

        } else if (opt.equals("5")) {
            System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds): ");
            String bed = in.nextLine().trim();

            System.out.println("\nMatching Vehicles:\n");
            for (Vehicle v : inventory) {
                if (v instanceof PickupTruck) {
                    PickupTruck p = (PickupTruck) v;
                    if (p.getCargoBeds().equalsIgnoreCase(bed)) {
                        System.out.println(p.toString());
                        System.out.println();
                    }
                }
            }

        } else {
            System.out.println("Invalid vehicle type option.\n");
        }
    }
    
    // randomVehicles(): menu option 4
    private static void randomVehicles(Scanner in) {
        System.out.print("Enter number of vehicles to display: ");
        int n;
        try {
            n = Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.\n");
            return;
        }

        System.out.println("\nRandom Vehicles:\n");

        if (inventory.isEmpty()) return;

        Random rng = new Random();
        for (int i = 0; i < n; i++) {
            Vehicle v = inventory.get(rng.nextInt(inventory.size()));
            System.out.println(v.toString());
            System.out.println("----------------------------------\n");
        }
    }

    // saveData(): menu option 5
    private static void saveData() {
        System.out.println("Saving Vehicles...");

        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(DATA_FILE));
            for (Vehicle v : inventory) {
                pw.println(v.toDataFileString());
            }
            System.out.println("Done!");
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }
}
