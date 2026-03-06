package pkg2023assm;

/**
 *
 * @author Asus
 */
import java.util.List;

public class SeminarBooking {
    public static String bookSeminar(String seminarTitle, int numSeats) {
        VendorSeminarRegistration registration = new VendorSeminarRegistration();
        List<Seminar> allSeminars = registration.getAllSeminars();

        Seminar bookedSeminar = null;
        for (Seminar seminar : allSeminars) {
            if (seminar.getTitle().equals(seminarTitle)) {
                bookedSeminar = seminar;
                break;
            }
        }

        if (bookedSeminar == null || bookedSeminar.getAvailableSeats() < numSeats) {
            return "Booking failed. Seminar not found or insufficient seats available.";
        }

        bookedSeminar.setAvailableSeats(bookedSeminar.getAvailableSeats() - numSeats);

        return "\nBooking successful!\n" +
               "Seminar Title: " + bookedSeminar.getTitle() + "\n" +
               "Date: " + bookedSeminar.getDate() + "\n" +
               "Time: " + bookedSeminar.getTime() + "\n" +
               "Number of Seats Booked: " + numSeats;
    }
}
