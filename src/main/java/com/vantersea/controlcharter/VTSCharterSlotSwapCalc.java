package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Calc layer of the controlcharter package. */
public final class VTSCharterSlotSwapCalc {
    private VTSCharterSlotSwapCalc() {}

    // CharterSlotSwap: crew duty hours for charterslotswap
    public static double crewDutyHoursCharterSlotSwapCabin(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterSlotSwap: excess baggage fee for charterslotswap
    public static double bagExcessFeeCharterSlotSwapSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterSlotSwap: delay compensation for charterslotswap
    public static double delayCompensationCharterSlotSwapGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterSlotSwap: de-icing fluid need for charterslotswap
    public static double deiceFluidLitresCharterSlotSwapApron(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterSlotSwap: turnaround buffer for charterslotswap
    public static double turnBufferMinCharterSlotSwapUplift(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 373709.0);
    }

    // CharterSlotSwap: reserve fuel rule for charterslotswap
    public static double reserveFuelKgCharterSlotSwapUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterSlotSwap: delay compensation for charterslotswap
    public static double delayCompensationCharterSlotSwapTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CharterSlotSwap: delay compensation for charterslotswap
    public static double delayCompensationCharterSlotSwapWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 140473.0);
    }

    // CharterSlotSwap: excess baggage fee for charterslotswap
    public static double bagExcessFeeCharterSlotSwapApron(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterSlotSwap: crew duty hours for charterslotswap
    public static double crewDutyHoursCharterSlotSwapCabinBlock(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterSlotSwap: delay compensation for charterslotswap
    public static double delayCompensationCharterSlotSwapTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CharterSlotSwap: reserve fuel rule for charterslotswap
    public static double reserveFuelKgCharterSlotSwapDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CharterSlotSwap: trip fuel from burn and taxi rates for charterslotswap
    public static double tripFuelKgCharterSlotSwapTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // CharterSlotSwap: excess baggage fee for charterslotswap
    public static double bagExcessFeeCharterSlotSwapTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 414636.0);
    }

    // CharterSlotSwap: excess baggage fee for charterslotswap
    public static double bagExcessFeeCharterSlotSwapLoad(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 640269.0);
    }

    // CharterSlotSwap: yield per passenger mile for charterslotswap
    public static double yieldPerMileCharterSlotSwapStand(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterSlotSwap: turnaround buffer for charterslotswap
    public static double turnBufferMinCharterSlotSwapMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }
}
