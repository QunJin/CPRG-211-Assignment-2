package problemdomain;

public class Sedan extends Vehicle{
	private String TrunkSize; // "S","M","L"
	
	public Sedan(String carID, String vehicleType, String subType,
            int speed, double fuel, int seats,
            int year, String drivetrain,
            double price, int quantity,
            String TrunkSize) {

	super(carID, vehicleType, subType, speed, fuel, seats,
         year, drivetrain, price, quantity);
    this.TrunkSize = TrunkSize;
	}
	
	
	
	public String getTrunkSize() {
		return TrunkSize;
	}



	public void setTrunkSize(String trunkSize) {
		TrunkSize = trunkSize;
	}



	private String getTrunkSizeDesc() {
        if (TrunkSize.equalsIgnoreCase("L")) {
            return "Large/spacious Trunk";
        } else if (TrunkSize.equalsIgnoreCase("M")) {
            return "Moderate Trunk";
        } else {
            return "Small Trunk";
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
            + "Trunk Size:\t" + getTrunkSizeDesc() + "\n";
    }

    @Override
    public String toDataFileString() {
        // CarID;VehicleType;Subtype;Speed;Fuel;Seats;Year;Drivetrain;Price;Quantity;TrunkSize
        return carID + ";" + vehicleType + ";" + subType + ";" + speed + ";"
                + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";"
                + (int)price + ";" + quantity + ";" + TrunkSize;
    }
}
