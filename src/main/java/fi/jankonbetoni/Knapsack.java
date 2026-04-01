package fi.jankonbetoni;

import java.util.ArrayList;
import java.util.List;

public class Knapsack {

    // Työpäivän maksimikesto minuutteina
    private static final int WORKDAY_MINUTES = 480;

    public static List<Order> selectOrders(List<Order> orders) {
        int n = orders.size();

        // dp[i][t] =  paras mahdollinen kate
        // kun käytetään ensimmäiset i tilausta ja aikaa t minuuttia
        double[][] dp = new double[n + 1][WORKDAY_MINUTES + 1];

        // Täytetään taulukko rivi riviltä
        for (int i = 1; i <= n; i++) {

            // Otetaan käsittelyyn yksi tilaus
            Order order = orders.get(i - 1);
            int duration = order.getDuration();
            double profit = order.getProfit();

            // Käydään läpi kaikki mahdolliset aikarajat (0-480 min)
            for (int t = 0; t <= WORKDAY_MINUTES; t++) {
                // Vaihtoehto 1: jätetään tilaus ottamatta
                dp[i][t] = dp[i - 1][t];

                // Vaihtoehto 2: otetaan tilaus mukaan (jos mahtuu aikaan)
                if (t >= duration) {

                    // Kate jos otetaan tämä tilaus mukaan
                    double withOrder = dp[i - 1][t - duration] + profit;
                    // Valitaan parempi vaihtoehto
                    if (withOrder > dp[i][t]) {
                        dp[i][t] = withOrder;
                    }
                }
            }
        }

        // Rekonstruoidaan ratkaisu taulukosta (mitkä tilaukset valittiin)
        List<Order> selected = new ArrayList<>();
        int t = WORKDAY_MINUTES;

        // Käydään taulukko takaperin
        for (int i = n; i >= 1; i--) {

            // Jos arvo muuttui → tämä tilaus on mukana ratkaisussa
            if (dp[i][t] != dp[i - 1][t]) {
                Order order = orders.get(i - 1);
                selected.add(order);
                // Vähennetään käytetty aika
                t -= order.getDuration();
            }
        }

        return selected;
    }

    // Laskee kokonaiskatteen valituista tilauksista
    public static double totalProfit(List<Order> orders) {
        return orders.stream()
                .mapToDouble(Order::getProfit)
                .sum();
    }

    // Laskee kokonaiskeston valituista tilauksista
    public static int totalDuration(List<Order> orders) {
        return orders.stream()
                .mapToInt(Order::getDuration)
                .sum();
    }
}

