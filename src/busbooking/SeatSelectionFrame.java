package busbooking;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class SeatSelectionFrame extends JFrame {

    private Booking booking;
    private List<String> selectedSeats = new ArrayList<>();
    private JButton[] seatButtons = new JButton[20];
    private JLabel lblSelectedSeat;

    public SeatSelectionFrame() {
        this(new Booking(2, "Daraga Bus Stop", "Naga CBD Central Bus Terminal",
                false, "Dec 15, 2026", "07:00 AM", "", "", 450.0));
    }

    public SeatSelectionFrame(Booking booking) {
        this.booking = booking;
        setupUI();
    }

    private void setupUI() {
        setTitle("Select Your Seat");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Header: [DRIVER] and [DOOR]
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 5, 25));
        JLabel lblDriver = new JLabel("[ DRIVER ]");
        lblDriver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel lblDoor = new JLabel("[ DOOR ]");
        lblDoor.setFont(new Font("Segoe UI", Font.BOLD, 13));
        topPanel.add(lblDriver, BorderLayout.WEST);
        topPanel.add(lblDoor, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel: 5 rows x 5 columns (2 seats | aisle | 2 seats)
        JPanel seatGrid = new JPanel(new GridLayout(5, 5, 10, 10));
        seatGrid.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        int seatNumber = 1;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (col == 2) {
                    seatGrid.add(new JLabel("", SwingConstants.CENTER));
                } else {
                    int index = seatNumber - 1;
                    JButton btn = new JButton(String.valueOf(seatNumber));
                    btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    btn.setFocusPainted(false);

                    // Pre-mark seats 2, 7, and 14 as occupied (Red)
                    if (seatNumber == 2 || seatNumber == 7 || seatNumber == 14) {
                        btn.setBackground(Color.RED);
                        btn.setForeground(Color.WHITE);
                    }

                    btn.addActionListener(e -> handleSeatClick(btn));
                    seatButtons[index] = btn;
                    seatGrid.add(btn);
                    seatNumber++;
                }
            }
        }
        add(seatGrid, BorderLayout.CENTER);

        // Bottom Panel: Status & Navigation
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 15, 25));

        lblSelectedSeat = new JLabel("Select " + booking.passengerCount + " seat(s): None");
        bottomPanel.add(lblSelectedSeat, BorderLayout.NORTH);

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("< Back");
        JButton btnNextSeat = new JButton("Next: Contact Info >");

        btnBack.addActionListener(e -> {
            new BookingFrame().setVisible(true);
            this.dispose();
        });

        btnNextSeat.addActionListener(e -> {
            if (selectedSeats.size() < booking.passengerCount) {
                JOptionPane.showMessageDialog(this,
                    "Please select " + booking.passengerCount + " seat(s) before proceeding.");
                return;
            }
            booking.selectedSeats = String.join(", ", selectedSeats);
            new ConfirmationFrame(booking).setVisible(true);
            this.dispose();
        });

        navPanel.add(btnBack);
        navPanel.add(btnNextSeat);
        bottomPanel.add(navPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void handleSeatClick(JButton clickedBtn) {
        if (Color.RED.equals(clickedBtn.getBackground())) {
            JOptionPane.showMessageDialog(this, "Seat " + clickedBtn.getText() + " is already occupied!");
            return;
        }

        String seatNum = clickedBtn.getText();

        if (selectedSeats.contains(seatNum)) {
            selectedSeats.remove(seatNum);
            clickedBtn.setBackground(null);
            clickedBtn.setForeground(Color.BLACK);
        } else {
            if (selectedSeats.size() >= booking.passengerCount) {
                JOptionPane.showMessageDialog(this,
                    "You already selected " + booking.passengerCount + " seat(s). Click a green seat to unselect it first.");
                return;
            }
            selectedSeats.add(seatNum);
            clickedBtn.setBackground(Color.GREEN);
        }

        String displaySeats = selectedSeats.isEmpty() ? "None" : String.join(", ", selectedSeats);
        lblSelectedSeat.setText("Selected (" + selectedSeats.size() + "/" + booking.passengerCount + "): " + displaySeats);
    }
}