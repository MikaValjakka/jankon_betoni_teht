package fi.jankonbetoni;

public class Order {
    private int duration;
    private double cost;
    private double revenue;
    private double profit;

    public Order(int duration, double cost, double revenue) {
        this.duration = duration;
        this.cost = cost;
        this.revenue = revenue;
        this.profit = revenue - cost;
    }

    public int getDuration() { return duration; }
    public double getCost() { return cost; }
    public double getRevenue() { return revenue; }
    public double getProfit() { return profit; }

    @Override
    public String toString() {
        return "Order{duration=" + duration + "min, cost=" + cost + "€, revenue=" + revenue + "€, profit=" + profit + "€}";
    }

}
