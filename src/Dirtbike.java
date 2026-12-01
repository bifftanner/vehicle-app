public class Dirtbike extends Motorcycle {
    private String engineType;
    private int suspensionTravel;
    private int tireSize;

    public Dirtbike(String charClass, String make, String model, int topSpeed, int engineDisplacement, int passengerCapacity, String engineType, int suspensionTravel, int tireSize) {
        super(charClass, make, model, topSpeed, engineDisplacement, passengerCapacity);
        this.engineType = engineType;
        this.suspensionTravel = suspensionTravel;
        this.tireSize = tireSize;
    }

    @Override
    public String Ride() {
        return getMake() + " " +  getModel() + " hit a jump with " + suspensionTravel + " inch suspension travel and " + tireSize + " tire size";
    }

    @Override
    public String toCSV() {
        return "Dirtbike," + getMake() + "," + getModel() + "," + getTopSpeed() + "," + getEngineDisplacement() + "," + getPassengerCapacity() + "," + engineType + "," + suspensionTravel + "," + tireSize;
    }
}
