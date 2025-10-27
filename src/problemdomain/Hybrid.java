package problemdomain;

public class Hybrid extends Vehicle {

    private String PowerTrain; // "E","A","PHEV"
    private int electricRange;    

    public Hybrid(String carID, String vehicleType, String subType,
                  int speed, double fuel, int seats,
                  int year, String drivetrain,
                  double price, int quantity,
                  String PowerTrain, int electricRange) {

        super(carID, vehicleType, subType, speed, fuel, seats,
              year, drivetrain, price, quantity);
        this.PowerTrain = PowerTrain;
        this.electricRange = electricRange;
    }
    
    

    public String getPowerTrain() {
		return PowerTrain;
	}



	public void setPowerTrain(String powerTrain) {
		PowerTrain = powerTrain;
	}



	public int getElectricRange() {
		return electricRange;
	}



	public void setElectricRange(int electricRange) {
		this.electricRange = electricRange;
	}



	private String getPowerTrainDesc() {
        if (PowerTrain.equalsIgnoreCase("E")) {
            return "Series Hybrid";
        } else if (PowerTrain.equalsIgnoreCase("A")) {
            return "Parallel Hybrid";
        } else {
            // PHEV or anything else
            return "Plug-in Hybrid";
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
            + "Power Train:\t" + getPowerTrainDesc() + "\n"
            + "Electric Range:\t" + electricRange + "\n";
    }

    @Override
    public String toDataFileString() {
        // CarID;VehicleType;Subtype;Speed;Fuel;Seats;Year;Drivetrain;Price;Quantity;PowerTrain;ElectricRange
        return carID + ";" + vehicleType + ";" + subType + ";" + speed + ";"
                + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";"
                + (int)price + ";" + quantity + ";" + PowerTrain + ";"
                + electricRange;
    }
}
