package smarttravelproject.base;

public class Train extends Transport implements  Reservable{
    public Train(String id, String route, double basePrice, int capacity) {
        super(id, route, basePrice, capacity);
    }

    @Override
    public void bookSeat() throws Exception {

    }

    @Override
    public void cancelSeat() throws Exception {

    }

    @Override
    public double calculatePrice() {
        return 0;
    }
}
