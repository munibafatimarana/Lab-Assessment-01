public class Bus {
    private String busNumber;
    private Seat[][] seats;

    //default constructor
    public Bus() {
        this("BUS-DEFAULT", 2);
    }
    //parameterized constructor
    public Bus(String busNumber, int rows) {
        this.busNumber = busNumber;
        seats = new Seat[rows][4];
        int seatNumber = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < 4; j++) {
                seats[i][j] = new Seat(seatNumber);
                seatNumber++;
            }
    }
    public void displaySeats() {
        System.out.println("\nBus Number: " + busNumber);
        System.out.println("Seating Arrangement:");
        System.out.println("Left Seats     Aisle     Right Seats");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (seats[i][j].isReserved()) {
                    System.out.print("[X] ");
                } else {
                    System.out.printf("[%2d] ", 
                        seats[i][j].getSeatNumber());
                }

                if (j == 1) {
                    System.out.print("   ||   ");
                }
            }
            System.out.println();
        }
    }

    public void reserveSeat(int seatNumber) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (seats[i][j].getSeatNumber() == seatNumber) {
                    if (seats[i][j].reserve()) {
                        System.out.println(
                            "Seat " + seatNumber + " reserved successfully."
                        );
                    } else {
                        System.out.println(
                            "Seat " + seatNumber + " is already reserved."
                        );
                    }
                    return;
        }

        System.out.println("Invalid seat number: " + seatNumber);
    }

    public int countAvailableSeats() {
        int count = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (!seats[i][j].isReserved()) {
                    count++;
        }
        return count;
    }
}