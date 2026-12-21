package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Calc layer of the ticketing package. */
public final class VTSGroupContractCalc {
    private VTSGroupContractCalc() {}

    // GroupContract: crew duty hours for groupcontract
    public static double crewDutyHoursGroupContractSlotting(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // GroupContract: delay compensation for groupcontract
    public static double delayCompensationGroupContractRadar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // GroupContract: takeoff mass for groupcontract
    public static double takeoffMassKgGroupContractMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 6.0);
    }

    // GroupContract: delay compensation for groupcontract
    public static double delayCompensationGroupContractBoarding(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 113076.0);
    }

    // GroupContract: de-icing fluid need for groupcontract
    public static double deiceFluidLitresGroupContractUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // GroupContract: load factor percent for groupcontract
    public static double loadFactorPctGroupContractUplift(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 3.0);
    }

    // GroupContract: reserve fuel rule for groupcontract
    public static double reserveFuelKgGroupContractMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // GroupContract: excess baggage fee for groupcontract
    public static double bagExcessFeeGroupContractUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 441689.0);
    }

    // GroupContract: turnaround buffer for groupcontract
    public static double turnBufferMinGroupContractKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 242413.0);
    }

    // GroupContract: turnaround buffer for groupcontract
    public static double turnBufferMinGroupContractBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 9.0);
    }

    // GroupContract: trip fuel from burn and taxi rates for groupcontract
    public static double tripFuelKgGroupContractLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // GroupContract: trip fuel from burn and taxi rates for groupcontract
    public static double tripFuelKgGroupContractCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // GroupContract: trip fuel from burn and taxi rates for groupcontract
    public static double tripFuelKgGroupContractDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // GroupContract: load factor percent for groupcontract
    public static double loadFactorPctGroupContractLoad(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.2;
    }

    // GroupContract: trip fuel from burn and taxi rates for groupcontract
    public static double tripFuelKgGroupContractLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 646999.0);
    }

    // GroupContract: load factor percent for groupcontract
    public static double loadFactorPctGroupContractUpgrade(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // GroupContract: excess baggage fee for groupcontract
    public static double bagExcessFeeGroupContractGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 4.0);
    }
}
