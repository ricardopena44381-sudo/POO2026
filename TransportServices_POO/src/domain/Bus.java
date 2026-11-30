package domain;

public class Bus extends TransportService {
    private double farePerPassenger;
    private int passengerCount;

    public Bus(String id, double farePerPassenger, int passengerCount) {
        super(id);
        setFarePerPassenger(farePerPassenger);
        setPassengerCount(passengerCount);
    }

    public double getFarePerPassenger() {
        return farePerPassenger;
    }

    public void setFarePerPassenger(double farePerPassenger) {
        if (farePerPassenger < 0) {
            throw new IllegalArgumentException("Fare per passenger cannot be negative.");
        }
        this.farePerPassenger = farePerPassenger;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount <= 0) {
            throw new IllegalArgumentException("Passenger count must be greater than zero.");
        }
        this.passengerCount = passengerCount;
    }

    @Override
    public double calculateFare() {
        return farePerPassenger * passengerCount;
    }

    @Override
    public String getServiceType() {
        return "Bus";
    }

    @Override
    public String getDetails() {
        return String.format("Fare/Passenger: $%.2f, Passengers: %d",
                farePerPassenger, passengerCount);
    }
}
