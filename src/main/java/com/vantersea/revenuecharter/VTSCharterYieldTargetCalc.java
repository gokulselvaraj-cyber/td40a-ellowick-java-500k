package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Calc layer of the revenuecharter package. */
public final class VTSCharterYieldTargetCalc {
    private VTSCharterYieldTargetCalc() {}

    // CharterYieldTarget: excess baggage fee for charteryieldtarget
    public static double bagExcessFeeCharterYieldTargetReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 9.0);
    }

    // CharterYieldTarget: delay compensation for charteryieldtarget
    public static double delayCompensationCharterYieldTargetCoupon(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 200792.0);
    }

    // CharterYieldTarget: crew duty hours for charteryieldtarget
    public static double crewDutyHoursCharterYieldTargetPushback(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CharterYieldTarget: load factor percent for charteryieldtarget
    public static double loadFactorPctCharterYieldTargetConnect(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CharterYieldTarget: reserve fuel rule for charteryieldtarget
    public static double reserveFuelKgCharterYieldTargetUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterYieldTarget: crew duty hours for charteryieldtarget
    public static double crewDutyHoursCharterYieldTargetCoupon(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterYieldTarget: excess baggage fee for charteryieldtarget
    public static double bagExcessFeeCharterYieldTargetPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterYieldTarget: load factor percent for charteryieldtarget
    public static double loadFactorPctCharterYieldTargetSector(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 8.0);
    }

    // CharterYieldTarget: reserve fuel rule for charteryieldtarget
    public static double reserveFuelKgCharterYieldTargetHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterYieldTarget: excess baggage fee for charteryieldtarget
    public static double bagExcessFeeCharterYieldTargetKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 812509.0);
    }

    // CharterYieldTarget: delay compensation for charteryieldtarget
    public static double delayCompensationCharterYieldTargetTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 655076.0);
    }

    // CharterYieldTarget: delay compensation for charteryieldtarget
    public static double delayCompensationCharterYieldTargetKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CharterYieldTarget: crew duty hours for charteryieldtarget
    public static double crewDutyHoursCharterYieldTargetGate(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterYieldTarget: load factor percent for charteryieldtarget
    public static double loadFactorPctCharterYieldTargetDispatch(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 871831.0);
    }

    // CharterYieldTarget: takeoff mass for charteryieldtarget
    public static double takeoffMassKgCharterYieldTargetGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CharterYieldTarget: turnaround buffer for charteryieldtarget
    public static double turnBufferMinCharterYieldTargetUplift(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CharterYieldTarget: takeoff mass for charteryieldtarget
    public static double takeoffMassKgCharterYieldTargetLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 7.0);
    }
}
