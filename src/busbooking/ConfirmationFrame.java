package busbooking;

import java.awt.*;
import javax.swing.*;

public class ConfirmationFrame extends JFrame {

    private Booking booking;
    private JTextField txtContact;
    private JTextField txtEmail;
    private JTextArea txtSummary;

    // Default constructor (for standalone testing)
    public ConfirmationFrame() {
        this(new Booking(2, "Daraga Bus Stop", "Naga CBD Central Bus Terminal",
                false, "Dec 15, 2026", "07:00 AM", "", "", 450.0));
    }

    // Main constructor called from SeatSelectionFrame
    public ConfirmationFrame(Booking booking) {
        this.booking = booking;
        setupUI();
    }

    private void setupUI() {
        setTitle("Booking Confirmation");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Contact Number & Email inputs
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        inputPanel.add(new JLabel("Contact Number:"));
        txtContact = new JTextField();
        inputPanel.add(txtContact);

        inputPanel.add(new JLabel("Email Address:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        add(inputPanel, BorderLayout.NORTH);

        // Center Panel: Receipt Display Area
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 5, 25));
        centerPanel.add(new JLabel("Booking Summary:"), BorderLayout.NORTH);

        txtSummary = new JTextArea();
        txtSummary.setEditable(false);
        txtSummary.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtSummary.setText("Enter your contact details above and click\n'Confirm & Book Ticket' to generate your receipt.");
        centerPanel.add(new JScrollPane(txtSummary), BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel: Back & Confirm Buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 15, 25));

        JButton btnBack = new JButton("< Back");
        JButton btnConfirm = new JButton("Confirm & Book Ticket");

        btnBack.addActionListener(e -> {
            new SeatSelectionFrame(booking).setVisible(true);
            this.dispose();
        });

        btnConfirm.addActionListener(e -> confirmBooking());

        bottomPanel.add(btnBack);
        bottomPanel.add(btnConfirm);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void confirmBooking() {
        String contact = txtContact.getText().trim();
        String email = txtEmail.getText().trim();

        if (contact.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both your contact number and email address.");
            return;
        }

        booking.contactNumber = contact;
        booking.email = email;

        String receipt = "======================================\n"
                + "      BUS TICKET BOOKING RECEIPT      \n"
                + "======================================\n"
                + "Passengers: " + booking.passengerCount + "\n"
                + "Contact   : " + booking.contactNumber + "\n"
                + "Email     : " + booking.email + "\n"
                + "Pickup    : " + booking.pickupLocation + "\n"
                + "Dropoff   : " + booking.dropoffLocation + "\n"
                + "Trip Type : " + (booking.isTwoWay ? "Two-Way" : "One-Way") + "\n"
                + "Departure : " + booking.departDate + " (" + booking.departTime + ")\n"
                + (booking.isTwoWay ? "Return    : " + booking.returnDate + " (" + booking.returnTime + ")\n" : "")
                + "Seat No.  : " + (booking.selectedSeats != null ? booking.selectedSeats : "N/A") + "\n"
                + "Total Fare: PHP " + String.format("%.2f", booking.totalFare) + "\n"
                + "======================================";

        txtSummary.setText(receipt);
        JOptionPane.showMessageDialog(this, "Booking Confirmed! Receipt sent to " + booking.email);
    }
}