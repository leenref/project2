public class SubscribersPassenger extends Passenger{

    public SubscribersPassenger(String name, String id) {
        super(name, id);
    }


    @Override
    public void reserveCar(Car car) throws Exception {
        car.decreaseCapacity();

        this.reservedCar = car;
        this.tripCost = car.getRoute().getPrice() * 0.5;
    }

    @Override
    public void displayInfo() {
        System.out.println(
                "Subscriber Passenger: " +
                        "\nName: " + name + "\nID: " + id +
                        "\n\nCar Code: " +reservedCar.getCode() +
                        "\nRoute: " + reservedCar.getRoute().getsAddress() + " To " + reservedCar.getRoute().getdAddress() +
                        "\nTrip Cost: " + tripCost
        );
    }


}
