package fi.jankonbetoni;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GreedyKnapsack {

    /*
    * Tämä luokka on vai itselleni vertailuksi Greedy knapsackilla ja 0/1 knapsack algoritmilla
    * Ajettaessa main. Nähdään tulosten ero
    *
    * */

    // Työpäivän maksimikesto minuutteina
    private static final int WORKDAY_MINUTES = 480;

    // Luodana Method selectOrders
    // Valitsee tilaukset greedy-strategialla (€/min mukaan)
    public static List<Order> selectOrders(List<Order> orders) {

        // Kopioidaan lista, ettei alkuperäinen muutu
        List<Order> sorted = new ArrayList<>(orders);

        // Järjestetään tilaukset tehokkuuden mukaan:
        // profit / duration (eli €/min), suurin ensin
        sorted.sort(Comparator.comparingDouble(
                o -> -o.getProfit() / o.getDuration()
        ));

        List<Order> selected = new ArrayList<>();
        int timeUsed = 0; // tähän kerätään käytetty aika

        // Käydään tilaukset läpi parhaasta huonoimpaan
        for (Order order : sorted) {

            // Jos tilaus mahtuu vielä työpäivään
            if (timeUsed + order.getDuration() <= WORKDAY_MINUTES) {

                // Lisätään tilaus valittuihin
                selected.add(order);

                // Päivitetään käytetty aika
                timeUsed += order.getDuration();
            }
        }

        // Palautetaan valitut tilaukset
        return selected;
    }

    // Laskee valittujen tilausten kokonaiskatteen
    public static double totalProfit(List<Order> orders) {
        return orders.stream()
                .mapToDouble(Order::getProfit) // otetaan katteet
                .sum(); // summataan yhteen
    }

    // Laskee valittujen tilausten kokonaiskeston
    public static int totalDuration(List<Order> orders) {
        return orders.stream()
                .mapToInt(Order::getDuration) // otetaan kestot
                .sum(); // summataan yhteen
    }
}