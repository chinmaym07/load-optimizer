package com.example.load_optimizer;

import com.example.load_optimizer.dtos.OptimalCombinationReqDto;
import com.example.load_optimizer.dtos.OptimizationResult;
import com.example.load_optimizer.dtos.Order;
import com.example.load_optimizer.dtos.Truck;
import com.example.load_optimizer.service.LoadOptimizerService;
import com.example.load_optimizer.service.impl.LoadOptimizerServiceImpl;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoadOptimizerTest {

    private final LoadOptimizerService optimizer = new LoadOptimizerServiceImpl();

    @Test
    void emptyOrders() {
        Truck truck = new Truck("t1", 44000, 3000);
        OptimizationResult result = optimizer.optimizeLoadCombinationForTruck(new OptimalCombinationReqDto(truck, List.of()));
        assertEquals(0, result.getTotalPayoutCents());
    }

    @Test
    void singleOrderFits() {
        Truck truck = new Truck("t1", 44000, 3000);
        Order o = new Order(
                "o1", 100_000, 10_000, 500,
                "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2),
                false
        );

        OptimizationResult result = optimizer.optimizeLoadCombinationForTruck(new OptimalCombinationReqDto(truck, List.of(o)));
        assertEquals(100_000, result.getTotalPayoutCents());
        assertEquals(1, result.getSelectedOrderIds().size());
    }

    @Test
    void overweightOrderRejected() {
        Truck truck = new Truck("t1", 10_000, 3000);
        Order o = new Order(
                "o1", 200_000, 20_000, 500,
                "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2),
                false
        );

        OptimizationResult result = optimizer.optimizeLoadCombinationForTruck(new OptimalCombinationReqDto(truck, List.of(o)));
        assertEquals(0, result.getTotalPayoutCents());
    }

    @Test
    void hazmatIsolation() {
        Truck truck = new Truck("t1", 44000, 3000);

        Order hazmat = new Order(
                "h1", 300_000, 15_000, 1000,
                "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2),
                true
        );

        Order nonHazmat = new Order(
                "n1", 200_000, 10_000, 800,
                "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2),
                false
        );

        OptimizationResult result = optimizer.optimizeLoadCombinationForTruck(new OptimalCombinationReqDto(truck, List.of(hazmat, nonHazmat)));
        assertEquals(300_000, result.getTotalPayoutCents());
        assertEquals(List.of("h1"), result.getSelectedOrderIds());
    }

    @Test
    void bestCombinationChosen() {
        Truck truck = new Truck("t1", 30_000, 2000);

        Order o1 = new Order("o1", 100_000, 10_000, 500, "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2), false);
        Order o2 = new Order("o2", 180_000, 15_000, 1000, "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2), false);
        Order o3 = new Order("o3", 250_000, 25_000, 1500, "LA", "TX",
                LocalDate.now(), LocalDate.now().plusDays(2), false);

        OptimizationResult result = optimizer.optimizeLoadCombinationForTruck(new OptimalCombinationReqDto(truck, List.of(o1, o2, o3)));
        assertEquals(280_000, result.getTotalPayoutCents()); // o1 + o2
    }
}
