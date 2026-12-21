package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Calc layer of the controlcargo package. */
public final class VTSCargoSlotSwapCalc {
    private VTSCargoSlotSwapCalc() {}

    // CargoSlotSwap: reserve fuel rule for cargoslotswap
    public static double reserveFuelKgCargoSlotSwapGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoSlotSwap: excess baggage fee for cargoslotswap
    public static double bagExcessFeeCargoSlotSwapDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoSlotSwap: reserve fuel rule for cargoslotswap
    public static double reserveFuelKgCargoSlotSwapKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 2.0);
    }

    // CargoSlotSwap: crew duty hours for cargoslotswap
    public static double crewDutyHoursCargoSlotSwapBelt(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoSlotSwap: load factor percent for cargoslotswap
    public static double loadFactorPctCargoSlotSwapCabin(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 725734.0);
    }

    // CargoSlotSwap: reserve fuel rule for cargoslotswap
    public static double reserveFuelKgCargoSlotSwapPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 160838.0);
    }

    // CargoSlotSwap: crew duty hours for cargoslotswap
    public static double crewDutyHoursCargoSlotSwapKiosk(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoSlotSwap: takeoff mass for cargoslotswap
    public static double takeoffMassKgCargoSlotSwapFuel(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoSlotSwap: reserve fuel rule for cargoslotswap
    public static double reserveFuelKgCargoSlotSwapTow(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CargoSlotSwap: delay compensation for cargoslotswap
    public static double delayCompensationCargoSlotSwapDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // CargoSlotSwap: reserve fuel rule for cargoslotswap
    public static double reserveFuelKgCargoSlotSwapBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoSlotSwap: ancillary revenue share for cargoslotswap
    public static double ancillaryShareCargoSlotSwapKiosk(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 64125.0);
    }

    // CargoSlotSwap: crew duty hours for cargoslotswap
    public static double crewDutyHoursCargoSlotSwapCrew(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoSlotSwap: ancillary revenue share for cargoslotswap
    public static double ancillaryShareCargoSlotSwapBelt(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoSlotSwap: delay compensation for cargoslotswap
    public static double delayCompensationCargoSlotSwapConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // CargoSlotSwap: yield per passenger mile for cargoslotswap
    public static double yieldPerMileCargoSlotSwapLounge(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 558539.0);
    }

    // CargoSlotSwap: delay compensation for cargoslotswap
    public static double delayCompensationCargoSlotSwapBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }
}
