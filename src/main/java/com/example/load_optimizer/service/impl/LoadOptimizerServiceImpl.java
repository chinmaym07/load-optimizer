package com.example.load_optimizer.service.impl;

import com.example.load_optimizer.dtos.OptimalCombinationReqDto;
import com.example.load_optimizer.dtos.OptimizationResult;
import com.example.load_optimizer.dtos.Order;
import com.example.load_optimizer.dtos.Truck;
import com.example.load_optimizer.service.LoadOptimizerService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.example.load_optimizer.util.LoadUtil.percentUtilization;

@Service
public class LoadOptimizerServiceImpl implements LoadOptimizerService {

    @Override
    public OptimizationResult optimizeLoadCombinationForTruck(OptimalCombinationReqDto optimalCombinationDto) {
        if (optimalCombinationDto.getOrder() == null || optimalCombinationDto.getOrder().isEmpty()) {
            return OptimizationResult.empty();
        }
        List<Order> orders = optimalCombinationDto.getOrder();
        Truck truck = optimalCombinationDto.getTruck();

        List<Order> filtered = orders.stream()
                .filter(o -> o.getWeightLbs() <= truck.getMaxWeightLbs())
                .filter(o -> o.getVolumeCuft() <= truck.getMaxVolumeCuft())
                .toList();

        if (filtered.isEmpty()) {
            return OptimizationResult.empty();
        }

        int n = filtered.size();
        if (n > 22) {
            throw new IllegalArgumentException("Maximum 22 orders supported");
        }

        int[] incompatibleMask = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (!compatible(filtered.get(i), filtered.get(j))) {
                    incompatibleMask[i] |= (1 << j);
                }
            }
        }

        int maxMask = 1 << n;

        long[] weight = new long[maxMask];
        long[] volume = new long[maxMask];
        long[] payout = new long[maxMask];
        boolean[] valid = new boolean[maxMask];
        boolean[] hasHazmat = new boolean[maxMask];
        boolean[] hasNonHazmat = new boolean[maxMask];

        valid[0] = true;

        long bestRevenue = 0;
        int bestMask = 0;

        for (int mask = 1; mask < maxMask; mask++) {
            int lsb = mask & -mask;
            int prev = mask ^ lsb;
            int i = Integer.numberOfTrailingZeros(lsb);

            if (!valid[prev]) continue;

            Order o = filtered.get(i);

            long newWeight = weight[prev] + o.getWeightLbs();
            long newVolume = volume[prev] + o.getVolumeCuft();

            if (newWeight > truck.getMaxWeightLbs()) continue;
            if (newVolume > truck.getMaxVolumeCuft()) continue;

            if ((prev & incompatibleMask[i]) != 0) continue;

            boolean newHasHazmat = hasHazmat[prev] || o.isHazmat();
            boolean newHasNonHazmat = hasNonHazmat[prev] || !o.isHazmat();

            if (newHasHazmat && newHasNonHazmat) continue;

            valid[mask] = true;
            weight[mask] = newWeight;
            volume[mask] = newVolume;
            payout[mask] = payout[prev] + o.getPayoutCents();

            hasHazmat[mask] = newHasHazmat;
            hasNonHazmat[mask] = newHasNonHazmat;

            if (payout[mask] > bestRevenue) {
                bestRevenue = payout[mask];
                bestMask = mask;
            }
        }


        if (bestMask == 0) {
            return OptimizationResult.empty();
        }

        return buildResult(truck, bestMask, filtered, weight, volume, payout);
    }

    private boolean compatible(Order a, Order b) {
        return a.getOrigin().equals(b.getOrigin())
                && a.getDestination().equals(b.getDestination())
                && !a.getPickupDate().isAfter(b.getDeliveryDate())
                && !b.getPickupDate().isAfter(a.getDeliveryDate());
    }


    private OptimizationResult buildResult(
            Truck truck,
            int mask,
            List<Order> orders,
            long[] weight,
            long[] volume,
            long[] payout
    ) {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < orders.size(); i++) {
            if (((mask >> i) & 1) == 1) {
                ids.add(orders.get(i).getId());
            }
        }
        int totalWeight = (int) weight[mask];
        int totalVolume = (int) volume[mask];
        return new OptimizationResult(
                truck.getId(),
                payout[mask],
                totalWeight,
                totalVolume,
                ids,
                percentUtilization(totalWeight, truck.getMaxWeightLbs()),
                percentUtilization(totalVolume, truck.getMaxVolumeCuft())
        );
    }
}
