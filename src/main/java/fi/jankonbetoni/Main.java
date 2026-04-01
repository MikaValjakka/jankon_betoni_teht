package fi.jankonbetoni;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to jankon Betoni!");

        List<Order> orders = CsvReader.readOrders("tilauskirja.csv");
        System.out.println("Ensi ahne Knapsack algo:");
        List<Order> selected = GreedyKnapsack.selectOrders(orders);

        List<Order> greedy = GreedyKnapsack.selectOrders(orders);
        System.out.println("=== Greedy ===");
        System.out.println("Tilauksia: " + greedy.size());
        System.out.println("Kesto: " + GreedyKnapsack.totalDuration(greedy) + " min");
        System.out.println("Kate: " + GreedyKnapsack.totalProfit(greedy) + " e");

        System.out.println("\nSitten 0/1 Knapsack algo:");
        List<Order> knapsack = Knapsack.selectOrders(orders);
        System.out.println("=== Knapsack ===");
        System.out.println("Tilauksia: " + knapsack.size());
        System.out.println("Kesto: " + Knapsack.totalDuration(knapsack) + " min");
        System.out.println("Kate: " + Knapsack.totalProfit(knapsack) + " e");

    }
}