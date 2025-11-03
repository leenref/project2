public class NonSubscribersPassenger extends Passenger{
        private boolean discountCoupon;

        public NonSubscribersPassenger(String name, String id, boolean discountCoupon) {
            super(name, id);
            this.discountCoupon = discountCoupon;
        }

        @Override
        public void reserveCar(Car car) throws Exception {
            car.decreaseCapacity();
            this.reservedCar = car;

            if (discountCoupon) {
                this.tripCost = car.getRoute().getPrice() - (car.getRoute().getPrice() * 0.1);

            } else {
                this.tripCost = car.getRoute().getPrice();
            }
        }

        @Override
        public void displayInfo() {
            System.out.println(
                    "Non-Subscriber Passenger: " +
                            "\nName: " + name + "\nID: " + id +
                            "\n\nCar Code: " +reservedCar.getCode() +
                            "\nRoute: " + reservedCar.getRoute().getsAddress() + " To " + reservedCar.getRoute().getdAddress() +
                            "\nTrip Cost: " + tripCost
            );
        }


}
