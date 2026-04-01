package fi.jankonbetoni;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvReaderTest {

    List<Order> orders;

    @BeforeEach
    void setUp() {
        orders = CsvReader.readOrders("tilauskirja.csv");
    }

    @Test
    void csvIsNotEmpty() {
        assertFalse(orders.isEmpty());
    }

    @Test
    void csvHasCorrectNumberOfOrders() {
        assertEquals(194, orders.size()); // huom: riippuu datasta
    }

    @Test
    void firstOrderIsReadCorrectly() {
        Order first = orders.get(0);

        assertEquals(135, first.getDuration());
        assertEquals(900.0, first.getCost(), 0.0001);
        assertEquals(1116.0, first.getRevenue(), 0.0001);
        assertEquals(216.0, first.getProfit(), 0.0001);
    }

    @Test
    void profitIsCalculatedCorrectly() {
        Order first = orders.get(0);

        assertEquals(
                first.getRevenue() - first.getCost(),
                first.getProfit(),
                0.0001
        );
    }

    @Test
    void noOrderExceedsWorkday() {
        orders.forEach(order ->
                assertTrue(order.getDuration() <= 480,
                        "Order duration exceeds 8 hours: " + order.getDuration())
        );
    }
}
