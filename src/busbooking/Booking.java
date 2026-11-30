package busbooking;

public class Booking {
    public int passengerCount;
    public String pickupLocation;
    public String dropoffLocation;
    public boolean isTwoWay;
    public String departDate;
    public String departTime;
    public String returnDate;
    public String returnTime;
    public String selectedSeats;
    public String contactNumber;
    public String email;
    public double totalFare;

    public Booking(int passengerCount, String pickupLocation, String dropoffLocation,
                   boolean isTwoWay, String departDate, String departTime,
                   String returnDate, String returnTime, double basePrice) {
        this.passengerCount = passengerCount;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.isTwoWay = isTwoWay;
        this.departDate = departDate;
        this.departTime = departTime;
        this.returnDate = returnDate;
        this.returnTime = returnTime;

        double tripMultiplier = isTwoWay ? 2.0 : 1.0;
        this.totalFare = basePrice * passengerCount * tripMultiplier;
    }
}