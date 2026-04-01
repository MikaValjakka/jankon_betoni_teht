package fi.jankonbetoni;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    /*
    * Tämä luokka lukee scv tiedostoa.
    * Erottelee merkkijonon pilkuista osiin
    * ja tallentaa ne muuttujiin
    * */

    public static List<Order> readOrders(String filePath) {
        // Lista johon tallennetaan luetut tilaukset
        List<Order> orders = new ArrayList<>();

        // Try-with-resources: sulkee BufferedReaderin automaattisesti
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            // Ohitetaan otsikkorivi
            br.readLine();

            while ((line = br.readLine()) != null) {
                // Jaetaan rivi pilkun kohdalta
                String[] parts = line.split(",");
                int duration = Integer.parseInt(parts[0].trim());
                double cost = Double.parseDouble(parts[1].trim());
                double revenue = Double.parseDouble(parts[2].trim());

                // Luodaan Order-olio ja lisätään listaan
                orders.add(new Order(duration, cost, revenue));
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        // Palautetaan kaikki luetut tilaukset
        return orders;
    }
}
