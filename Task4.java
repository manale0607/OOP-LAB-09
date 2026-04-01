package Lab09_Tasks;

interface GPSTracking {
    void startTracking();
    void stopTracking();
    String getCurrentLocation();
}

interface PaymentSystem {
    void processPayment(double amount);
    void refundPayment(double amount);
    double getBalance();
}

class Ride implements GPSTracking, PaymentSystem {

    private String rideId;
    private String driverName;
    private String currentLocation;
    private boolean isTracking;
    private double balance;

    static class CompanyRules {
        static final double baseFare = 50.0;
        static final double perKmCharge = 20.0;
        static final double maxRefundPCT = 0.80;
        static final int maxWaitMin = 5;

        static void displayRules() {
            System.out.println("--- Company Rules ---");
            System.out.println("Base Fare     : PKR " + baseFare);
            System.out.println("Per KM Charge : PKR " + perKmCharge);
            System.out.println("Max Refund    : "     + (maxRefundPCT * 100) + "%");
            System.out.println("Max Wait Time : "     + maxWaitMin + " mins");
        }
    }

    public Ride(String rideId, String driverName, double initialBalance) {
        this.rideId      = rideId;
        this.driverName  = driverName;
        this.balance     = initialBalance;
        this.isTracking  = false;
        this.currentLocation = "Unknown";
    }

    @Override
    public void startTracking() {
        isTracking = true;
        currentLocation = "DHA Phase 5, Karachi";
        System.out.println("[GPS] Tracking started for Ride ID: " + rideId);
    }

    @Override
    public void stopTracking() {
        isTracking = false;
        System.out.println("[GPS] Tracking stopped.");
    }

    @Override
    public String getCurrentLocation() {
        if (isTracking)
            return currentLocation;
        return "Tracking is off.";
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[Payment] Invalid amount.");
            return;
        }
        balance -= amount;
        System.out.printf("[Payment] PKR %.2f deducted. Balance: PKR %.2f%n", amount, balance);
    }

    @Override
    public void refundPayment(double amount) {
        double maxRefund = amount * CompanyRules.maxRefundPCT;
        balance += maxRefund;
        System.out.printf("[Refund] PKR %.2f refunded (80%% policy). Balance: PKR %.2f%n",
                maxRefund, balance);
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public void showRideInfo() {
        System.out.println("\n--- Ride Info ---");
        System.out.println("Ride ID  : " + rideId);
        System.out.println("Driver   : " + driverName);
        System.out.println("Location : " + getCurrentLocation());
        System.out.printf ("Balance  : PKR %.2f%n", balance);
    }

    public static void main(String[] args) {
        CompanyRules.displayRules();

        Ride ride = new Ride("R1", "Moiz", 500.0);

        ride.startTracking();
        System.out.println("Location: " + ride.getCurrentLocation());

        ride.processPayment(CompanyRules.baseFare + 3 * CompanyRules.perKmCharge);
        ride.refundPayment(30.0);

        ride.showRideInfo();

        ride.stopTracking();
        System.out.println("Location after stop: " + ride.getCurrentLocation());
    }
}