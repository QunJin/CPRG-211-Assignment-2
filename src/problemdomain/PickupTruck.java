package problemdomain;

public class PickupTruck extends Vehicle {

    private String CargoBeds; // "SB","EB","DB"
    private int cargoCapacity;  

    public PickupTruck(String carID, String vehicleType, String subType,
                       int speed, double fuel, int seats,
                       int year, String drivetrain,
                       double price, int quantity,
                       String CargoBeds, int cargoCapacity) {

        super(carID, vehicleType, subType, speed, fuel, seats,
              year, drivetrain, price, quantity);
        this.CargoBeds = CargoBeds;
        this.cargoCapacity = cargoCapacity;
    }
    
    

    public String getCargoBeds() {
		return CargoBeds;
	}



	public void setCargoBeds(String cargoBeds) {
		CargoBeds = cargoBeds;
	}



	public int getCargoCapacity() {
		return cargoCapacity;
	}



	public void setCargoCapacity(int cargoCapacity) {
		this.cargoCapacity = cargoCapacity;
	}



	private String getCargoBedsDesc() {
        if (CargoBeds.equalsIgnoreCase("SB")) {
            return "Short Bed";
        } else if (CargoBeds.equalsIgnoreCase("EB")) {
            return "Extended Bed";
        } else {
            return "Dump Bed";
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
            + "Cargo Capacity:\t" + cargoCapacity + "\n"
            + "Cargo Beds:\t" + getCargoBedsDesc() + "\n";
    }

    @Override
    public String toDataFileString() {
        // CarID;VehicleType;Subtype;Speed;Fuel;Seats;Year;Drivetrain;Price;Quantity;CargoBeds;CargoCapacity
        return carID + ";" + vehicleType + ";" + subType + ";" + speed + ";"
                + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";"
                + (int)price + ";" + quantity + ";" + CargoBeds + ";"
                + cargoCapacity;
    }
}
