package smarttravelproject.base;




public abstract class Transport {
    protected String id;
    protected String route;
    protected double basePrice;
    protected int capacity;
    protected int bookedSeats;

    public Transport(String id, String route, double basePrice, int capacity) {
        this.id = id;
        this.route = route;
        this.basePrice = basePrice;
        this.capacity = capacity;
        this.bookedSeats = 0;
    }

    public String getId() { return id; }
    public String getRoute() { return route; }
    public double getBasePrice() { return basePrice; }
    public int getCapacity() { return capacity; }
    public int getBookedSeats() { return bookedSeats; }

    public boolean isFull() {
        return bookedSeats >= capacity;
    }

    public void incrementBookedSeats() {
        if (isFull()) throw new IllegalStateException("Already full");
        bookedSeats++;
    }

    public void decrementBookedSeats() {
        if (bookedSeats > 0) bookedSeats--;
    }

    public abstract double calculatePrice();

    @Override
    public String toString() {
        return String.format("%s[id=%s, route=%s, base=%.2f, cap=%d, booked=%d]",
                this.getClass().getSimpleName(), id, route, basePrice, capacity, bookedSeats);
    }
}
