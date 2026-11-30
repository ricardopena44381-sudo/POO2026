package domain;

public class Airplane extends TransportService {
    private double baseFare;
    private double ratePerKg;
    private double luggageWeightKg;

    public Airplane(String id, double baseFare, double ratePerKg, double luggageWeightKg) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKg(ratePerKg);
        setLuggageWeightKg(luggageWeightKg);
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

    public double getRatePerKg() {
        return ratePerKg;
    }

    public void setRatePerKg(double ratePerKg) {
        if (ratePerKg < 0) {
            throw new IllegalArgumentException("Rate per kilogram cannot be negative.");
        }
        this.ratePerKg = ratePerKg;
    }

    public double getLuggageWeightKg() {
        return luggageWeightKg;
    }

    public void setLuggageWeightKg(double luggageWeightKg) {
        if (luggageWeightKg < 0) {
            throw new IllegalArgumentException("Luggage weight cannot be negative.");
        }
        this.luggageWeightKg = luggageWeightKg;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKg * luggageWeightKg);
    }

    @Override
    public String getServiceType() {
        return "Airplane";
    }

    @Override
    public String getDetails() {
        return String.format("Base Fare: $%.2f, Rate/kg: $%.2f, Luggage Weight: %.2f kg",
                baseFare, ratePerKg, luggageWeightKg);
    }
}
