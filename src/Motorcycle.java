public abstract class Motorcycle {
    private String charClass;
    private String make;
    private String model;
    private int topSpeed;
    private int engineDisplacement;
    private int passengerCapacity;

    public abstract String Ride();

    public abstract String toCSV();

    public Motorcycle(String charClass, String make, String model, int topSpeed, int engineDisplacement, int passengerCapacity) {
        this.charClass = charClass;
        this.make = make;
        this.model = model;
        this.topSpeed = topSpeed;
        this.engineDisplacement = engineDisplacement;
        this.passengerCapacity = passengerCapacity;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getTopSpeed() {return topSpeed;}

    public int getEngineDisplacement() {return engineDisplacement;}

    public int getPassengerCapacity() {return passengerCapacity;}
}
