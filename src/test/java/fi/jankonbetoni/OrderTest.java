package fi.jankonbetoni;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void profitIsCalculatedCorrectly() {
        Order testOrder = new Order(60, 100.0, 150.0);
        assertEquals(50.0, testOrder.getProfit());
    }

    @Test
    void durationIsStored() {
        Order order = new Order(60, 100.0, 150.0);
        assertEquals(60, order.getDuration());
    }

    @Test
    void negativeProfit() {
        Order order = new Order(30, 200.0, 100.0);
        assertEquals(-100.0, order.getProfit());
    }


}
