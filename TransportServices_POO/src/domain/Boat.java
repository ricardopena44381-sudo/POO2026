package domain;

public class Boat extends TransportService {
    private double baseFare;
    private double ratePerKm;
    private double distanceKm;
    private double boardingFee;

    public Boat(String id, double baseFare, double ratePerKm, double distanceKm, double boardingFee) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKm(ratePerKm);
        setDistanceKm(distanceKm);
        setBoardingFee(boardingFee);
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

    public double getBoardingFee() {
        return boardingFee;
    }

    public void setBoardingFee(double boardingFee) {
        if (boardingFee < 0) {
            throw new IllegalArgumentException("Boarding fee cannot be negative.");
        }
        this.boardingFee = boardingFee;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKm * distanceKm) + boardingFee;
    }

    @Override
    public String getServiceType() {
        return "Boat";
    }

    @Override
    public String getDetails() {
        return String.format("Base Fare: $%.2f, Rate/km: $%.2f, Distance: %.2f km, Boarding Fee: $%.2f",
                baseFare, ratePerKm, distanceKm, boardingFee);
    }
}
