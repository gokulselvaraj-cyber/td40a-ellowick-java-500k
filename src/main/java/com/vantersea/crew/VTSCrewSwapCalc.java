package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Calc layer of the crew package. */
public final class VTSCrewSwapCalc {
    private VTSCrewSwapCalc() {}

    // CrewSwap: turnaround buffer for crewswap
    public static double turnBufferMinCrewSwapMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 0.0);
    }

    // CrewSwap: delay compensation for crewswap
    public static double delayCompensationCrewSwapTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CrewSwap: turnaround buffer for crewswap
    public static double turnBufferMinCrewSwapUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CrewSwap: de-icing fluid need for crewswap
    public static double deiceFluidLitresCrewSwapDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CrewSwap: ancillary revenue share for crewswap
    public static double ancillaryShareCrewSwapBag(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CrewSwap: excess baggage fee for crewswap
    public static double bagExcessFeeCrewSwapCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CrewSwap: de-icing fluid need for crewswap
    public static double deiceFluidLitresCrewSwapManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CrewSwap: de-icing fluid need for crewswap
    public static double deiceFluidLitresCrewSwapBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CrewSwap: turnaround buffer for crewswap
    public static double turnBufferMinCrewSwapMealTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CrewSwap: de-icing fluid need for crewswap
    public static double deiceFluidLitresCrewSwapSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CrewSwap: crew duty hours for crewswap
    public static double crewDutyHoursCrewSwapMeal(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CrewSwap: turnaround buffer for crewswap
    public static double turnBufferMinCrewSwapKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CrewSwap: load factor percent for crewswap
    public static double loadFactorPctCrewSwapConnect(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CrewSwap: load factor percent for crewswap
    public static double loadFactorPctCrewSwapLounge(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CrewSwap: trip fuel from burn and taxi rates for crewswap
    public static double tripFuelKgCrewSwapTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CrewSwap: turnaround buffer for crewswap
    public static double turnBufferMinCrewSwapSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CrewSwap: yield per passenger mile for crewswap
    public static double yieldPerMileCrewSwapHangar(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 1.0);
    }
}
