//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {

            Route route1 = new Route("Jeddah", "Makkah", 500);
            Route route2 = new Route("Riyadh", "Dammam", 1000);


            Car car1 = new Car("C101", route1, 2);
            Car car2 = new Car("C102", route2, 0);


            Passenger[] passengers = new Passenger[2];

            passengers[0] = new SubscribersPassenger("Leen", "1123747745");
            passengers[1] = new NonSubscribersPassenger("Nada", "1322644949", true);

            passengers[0].reserveCar(car1);
            passengers[1].reserveCar(car2);

            for (Passenger p : passengers) {
                p.displayInfo();
                System.out.println();
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}