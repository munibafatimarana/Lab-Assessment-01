public class Main {
    public static void main(String[] args) {
        Bus bus1 = new Bus("BUS-101", 3);
        bus1.displaySeats();
        System.out.println("Available seats: " + bus1.countAvailableSeats());

        bus1.reserveSeat(2);
        bus1.reserveSeat(6);
        bus1.reserveSeat(11);
        bus1.reserveSeat(6);

        bus1.displaySeats();
        System.out.println("Available seats: " + bus1.countAvailableSeats());

        Bus bus2 = new Bus();
        bus2.displaySeats();
        System.out.println("Available seats: " + bus2.countAvailableSeats());
    }
}
