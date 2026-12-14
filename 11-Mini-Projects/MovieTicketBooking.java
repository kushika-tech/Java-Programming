public class MovieTicketBooking {
    public static void main(String[] args) {
        boolean[] seats = new boolean[5];
        seats[2] = true;
        for (int i = 0; i < seats.length; i++)
            System.out.println("Seat " + (i + 1) + ": " + (seats[i] ? "Booked" : "Available"));
    }
}
