package domain;

public class Train extends TransportService {
    private double ratePerKm;
    private double distanceKm;
    private double railwayFee;

    public Train(String id, double ratePerKm, double distanceKm, double railwayFee) {
        super(id);
        setRatePerKm(ratePerKm);
        setDistanceKm(distanceKm);
        setRailwayFee(railwayFee);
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

    public double getRailwayFee() {
        return railwayFee;
    }

    public void setRailwayFee(double railwayFee) {
        if (railwayFee < 0) {
            throw new IllegalArgumentException("Railway fee cannot be negative.");
        }
        this.railwayFee = railwayFee;
    }

    @Override
    public double calculateFare() {
        return (ratePerKm * distanceKm) + railwayFee;
    }

    @Override
    public String getServiceType() {
        return "Train";
    }

    @Override
    public String getDetails() {
        return String.format("Rate/km: $%.2f, Distance: %.2f km, Railway Fee: $%.2f",
                ratePerKm, distanceKm, railwayFee);
    }
}
