package problemdomain;

public class Hatchback extends Vehicle {

    private String HatchType; // "S","T","P"

    public Hatchback(String carID, String vehicleType, String subType,
                     int speed, double fuel, int seats,
                     int year, String drivetrain,
                     double price, int quantity,
                     String HatchType) {

        super(carID, vehicleType, subType, speed, fuel, seats,
              year, drivetrain, price, quantity);
        this.HatchType = HatchType;
    }
    
    

    public String getHatchType() {
		return HatchType;
	}

    
    
	public void setHatchType(String hatchType) {
		HatchType = hatchType;
	}



	private String getHatchTypeDesc() {
        if (HatchType.equalsIgnoreCase("S")) {
            return "Standard Liftgate";
        } else if (HatchType.equalsIgnoreCase("T")) {
            return "Split Liftgate";
        } else {
            return "Power Liftgate";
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
            + "Hatch Type:\t" + getHatchTypeDesc() + "\n";
    }

    @Override
    public String toDataFileString() {
        // CarID;VehicleType;Subtype;Speed;Fuel;Seats;Year;Drivetrain;Price;Quantity;HatchType
        return carID + ";" + vehicleType + ";" + subType + ";" + speed + ";"
                + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";"
                + (int)price + ";" + quantity + ";" + HatchType;
    }
}
