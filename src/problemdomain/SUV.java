package problemdomain;

public class SUV extends Vehicle {

    public SUV(String carID, String vehicleType, String subType,
               int speed, double fuel, int seats,
               int year, String drivetrain,
               double price, int quantity) {

        super(carID, vehicleType, subType, speed, fuel, seats,
              year, drivetrain, price, quantity);
    }
    
    private String getDriveTrain() {
        if (drivetrain.equalsIgnoreCase("AWD")) {
            return "All wheel drive";
        } else if (drivetrain.equalsIgnoreCase("4WD")) {
            return "Four wheel drive ";
        } else {
            return "Front Wheel drive";
        }
    }

    @Override
    public String toString() {
        return ""
            + "Car ID:\t\t" + carID + "\n"
            + "Vehicle Type:\t" + vehicleType + "\n"
            + "Sub Type:\t" + subType + "\n"
            + "Speed:\t\t" + speed + "\n"
            + "Fuel:\t\t" + fuel + "\n"
            + "Number of Seats:\t" + seats + "\n"
            + "Year:\t\t" + year + "\n"
            + "DriveTrain:\t\t" + drivetrain + "\n"
            + "Price:\t\t" + (int)price + "\n"
            + "Available:\t\t" + quantity + "\n"
            + "DriveTrain:\t" + getDriveTrain() + "\n";
    }

    @Override
    public String toDataFileString() {
        // CarID;VehicleType;Subtype;Speed;Fuel;Seats;Year;Drivetrain;Price;Quantity
        return carID + ";" + vehicleType + ";" + subType + ";" + speed + ";"
                + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";"
                + (int)price + ";" + quantity;
    }
}
