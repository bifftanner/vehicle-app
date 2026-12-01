public class Sportbike extends Motorcycle implements StreetLegal {
    private int maxLeanAngle;
    private int tractionControlLevel;
    private String licensePlate;

    public Sportbike(String charClass, String make, String model, int topSpeed, int engineDisplacement, int passengerCapacity, int maxLeanAngle, int tractionControlLevel, String licensePlate) {
        super(charClass, make, model, topSpeed, engineDisplacement, passengerCapacity);
        this.maxLeanAngle = maxLeanAngle;
        this.tractionControlLevel = tractionControlLevel;
        this.licensePlate = licensePlate;
    }

    @Override
    public String Ride() {
        return getMake() + " " + getModel() + " is riding track at high speed with " + maxLeanAngle + " degree lean angle and " + tractionControlLevel + " traction control level.";
    }

    @Override
    public String toCSV() {
        return "Sportbike," + getMake() + "," + getModel() + "," + getTopSpeed() + "," + getEngineDisplacement() + "," + getPassengerCapacity() + "," + maxLeanAngle + "," + tractionControlLevel+ "," + licensePlate;
    }

    @Override
    public String RideStreetLegal() {
        return getMake() + " " + getModel() + " is riding on the highway street legally at high speed with " + maxLeanAngle + " degree lean angle and " + tractionControlLevel + " traction control level.";
    }
}
