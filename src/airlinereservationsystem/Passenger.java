package airlinereservationsystem;
class Passenger extends User {
    private String destination;
    private int loyaltyPoints;

    public Passenger(int id, String name, String email, String destination) {
        super(id, name, email);
        this.destination = destination;
        this.loyaltyPoints = 0;
    }

    public void addRewardPoints() {
        loyaltyPoints += 50;
    }

    public void updateDestination(String newDestination) {
        destination = newDestination;
    }

    @Override
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Destination: " + destination);
        System.out.println("Reward Points: " + loyaltyPoints);
    }

    public String toFileString() {
        return id + "," + name + "," + email + "," + destination + "," + loyaltyPoints;
    }
}
