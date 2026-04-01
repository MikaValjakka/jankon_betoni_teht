package fi.jankonbetoni;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KnapsackTest {


        private List<Order> orders;

        @BeforeEach
        void setUp() {
        orders = CsvReader.readOrders("tilauskirja.csv");
    }

        @Test
        void selectedOrdersIsNotEmpty() {
        List<Order> selected = Knapsack.selectOrders(orders);
        assertFalse(selected.isEmpty());
    }

        @Test
        void totalDurationDoesNotExceedWorkday() {
        List<Order> selected = Knapsack.selectOrders(orders);
        int totalDuration = Knapsack.totalDuration(selected);
        assertTrue(totalDuration <= 480, "Total duration exceeded 480 min: " + totalDuration);
    }

        @Test
        void knapsackProfitIsHigherThanGreedy() {
        List<Order> knapsack = Knapsack.selectOrders(orders);
        List<Order> greedy = GreedyKnapsack.selectOrders(orders);
        assertTrue(
                Knapsack.totalProfit(knapsack) >= GreedyKnapsack.totalProfit(greedy),
                "Knapsack should always be equal or better than greedy"
        );
    }

        @Test
        void totalProfitIsCorrect() {
        List<Order> selected = Knapsack.selectOrders(orders);
        assertEquals(780.0, Knapsack.totalProfit(selected));
    }

        @Test
        void emptyOrderListReturnsEmptySelection() {
        List<Order> selected = Knapsack.selectOrders(List.of());
        assertTrue(selected.isEmpty());
    }

        @Test
        void singleOrderThatFitsIsSelected() {
        List<Order> singleOrder = List.of(new Order(480, 100.0, 200.0));
        List<Order> selected = Knapsack.selectOrders(singleOrder);
        assertEquals(1, selected.size());
    }

        @Test
        void singleOrderThatDoesNotFitIsSkipped() {
        List<Order> singleOrder = List.of(new Order(481, 100.0, 200.0));
        List<Order> selected = Knapsack.selectOrders(singleOrder);
        assertTrue(selected.isEmpty());
    }
    }
