package domain;

public class Taxi extends TransportService {
    private double baseFare;
    private double ratePerKm;
    private double distanceKm;

    public Taxi(String id, double baseFare, double ratePerKm, double distanceKm) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKm(ratePerKm);
        setDistanceKm(distanceKm);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }
        this.baseFare = baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        if (ratePerKm < 0) {
            throw new IllegalArgumentException("Rate per kilometer cannot be negative.");
        }
        this.ratePerKm = ratePerKm;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        this.distanceKm = distanceKm;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKm * distanceKm);
    }

    @Override
    public String getServiceType() {
        return "Taxi";
    }

    @Override
    public String getDetails() {
        return String.format("Base Fare: $%.2f, Rate/km: $%.2f, Distance: %.2f km",
                baseFare, ratePerKm, distanceKm);
    }
}
