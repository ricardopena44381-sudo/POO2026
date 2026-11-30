package domain;

public abstract class TransportService {
    private String id;

    public TransportService(String id) {
        setId(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Service ID cannot be null or empty.");
        }
        this.id = id.trim();
    }

    public abstract double calculateFare();

    public abstract String getServiceType();

    public abstract String getDetails();

    @Override
    public String toString() {
        return String.format("ID: %s | Type: %s | %s | Calculated Fare: $%.2f",
                id, getServiceType(), getDetails(), calculateFare());
    }
}
