public class Customer {

    private String name;
    private int units;
    private double amount;

    public Customer(String name, int units, double amount) {
        this.name = name;
        this.units = units;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public int getUnits() {
        return units;
    }

    public double getAmount() {
        return amount;
    }
}