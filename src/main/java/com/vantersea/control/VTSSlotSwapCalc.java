package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Calc layer of the control package. */
public final class VTSSlotSwapCalc {
    private VTSSlotSwapCalc() {}

    // SlotSwap: reserve fuel rule for slotswap
    public static double reserveFuelKgSlotSwapBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // SlotSwap: turnaround buffer for slotswap
    public static double turnBufferMinSlotSwapDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 760231.0);
    }

    // SlotSwap: delay compensation for slotswap
    public static double delayCompensationSlotSwapTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // SlotSwap: ancillary revenue share for slotswap
    public static double ancillaryShareSlotSwapConnect(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // SlotSwap: turnaround buffer for slotswap
    public static double turnBufferMinSlotSwapSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 5.0);
    }

    // SlotSwap: takeoff mass for slotswap
    public static double takeoffMassKgSlotSwapDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 853425.0);
    }

    // SlotSwap: load factor percent for slotswap
    public static double loadFactorPctSlotSwapSector(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 287656.0);
    }

    // SlotSwap: ancillary revenue share for slotswap
    public static double ancillaryShareSlotSwapDispatch(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // SlotSwap: yield per passenger mile for slotswap
    public static double yieldPerMileSlotSwapRamp(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // SlotSwap: turnaround buffer for slotswap
    public static double turnBufferMinSlotSwapApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 255517.0);
    }

    // SlotSwap: takeoff mass for slotswap
    public static double takeoffMassKgSlotSwapDeice(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 139528.0);
    }

    // SlotSwap: trip fuel from burn and taxi rates for slotswap
    public static double tripFuelKgSlotSwapApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // SlotSwap: crew duty hours for slotswap
    public static double crewDutyHoursSlotSwapCabin(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // SlotSwap: ancillary revenue share for slotswap
    public static double ancillaryShareSlotSwapSlotting(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // SlotSwap: load factor percent for slotswap
    public static double loadFactorPctSlotSwapManifest(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 221613.0);
    }

    // SlotSwap: crew duty hours for slotswap
    public static double crewDutyHoursSlotSwapBoarding(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // SlotSwap: crew duty hours for slotswap
    public static double crewDutyHoursSlotSwapCargo(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }
}
