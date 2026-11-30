package busbooking;

public class BusBooking {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new BookingFrame().setVisible(true);
        });
    }
}