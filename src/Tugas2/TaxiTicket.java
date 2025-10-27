package Tugas2;

public class TaxiTicket {
    public static final double TAX_RATE = 0.1;
    private String passengerName;
    private String startLocation;
    private String destination;
    private double price;
    private double duration;
    private double speed;
    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    public TaxiTicket(String passengerName, String startLocation, String destination,
                      double price, double duration, double speed) {
        this.passengerName = passengerName;
        this.startLocation = startLocation;
        this.destination = destination;
        this.price = price;
        this.duration = duration;
        this.speed = speed;
    }

    public void checkStatus() {
        System.out.println("Your taxi is heading to " + destination);
    }

    public void displayEstimatedDuration() {
        System.out.println("Estimated travel duration: " + duration + " minutes");
    }

    public void displayRoute() {
        System.out.println("Route: " + startLocation + " -> " + destination);
    }

    public void slowDown(double speedReduction) {
        speed -= speedReduction;
        if (speed < MIN_SPEED) {
            speed = MIN_SPEED;
        }
        duration *= 1.5;
        System.out.println("Taxi slowed down! Current speed: " + speed + " km/h");
    }

    public void speedUp(double speedIncrease) {
        speed += speedIncrease;
        if (speed > MAX_SPEED) {
            speed = MAX_SPEED;
        }
        duration *= 0.8;
        System.out.println("Taxi sped up! Current speed: " + speed + " km/h");
    }

    public void displayInfo() {
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Start Location : " + startLocation);
        System.out.println("Destination    : " + destination);
        System.out.println("Base Price     : $" + price);
        System.out.println("Final Price (+10% TAX): $" + (price + (price * TAX_RATE)));
    }

    public void detailedInfo() {
        displayInfo();
        System.out.println("Duration       : " + duration + " minutes");
        System.out.println("Speed          : " + speed + " km/h");
    }

    public void applyLoyaltyDiscount(double discountPercent) {
        double discountAmount = price * (discountPercent / 100);
        price -= discountAmount;
        System.out.println("Loyalty discount applied! New price: $" + price);
    }
}
