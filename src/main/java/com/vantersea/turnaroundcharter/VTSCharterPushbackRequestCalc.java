package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest Calc layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestCalc {
    private VTSCharterPushbackRequestCalc() {}

    // CharterPushbackRequest: excess baggage fee for charterpushbackrequest
    public static double bagExcessFeeCharterPushbackRequestCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterPushbackRequest: de-icing fluid need for charterpushbackrequest
    public static double deiceFluidLitresCharterPushbackRequestManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // CharterPushbackRequest: takeoff mass for charterpushbackrequest
    public static double takeoffMassKgCharterPushbackRequestHold(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 214478.0);
    }

    // CharterPushbackRequest: ancillary revenue share for charterpushbackrequest
    public static double ancillaryShareCharterPushbackRequestTow(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 769444.0);
    }

    // CharterPushbackRequest: crew duty hours for charterpushbackrequest
    public static double crewDutyHoursCharterPushbackRequestGate(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 5.0);
    }

    // CharterPushbackRequest: excess baggage fee for charterpushbackrequest
    public static double bagExcessFeeCharterPushbackRequestCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterPushbackRequest: turnaround buffer for charterpushbackrequest
    public static double turnBufferMinCharterPushbackRequestMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CharterPushbackRequest: de-icing fluid need for charterpushbackrequest
    public static double deiceFluidLitresCharterPushbackRequestSlotting(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CharterPushbackRequest: delay compensation for charterpushbackrequest
    public static double delayCompensationCharterPushbackRequestDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // CharterPushbackRequest: load factor percent for charterpushbackrequest
    public static double loadFactorPctCharterPushbackRequestTow(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterPushbackRequest: turnaround buffer for charterpushbackrequest
    public static double turnBufferMinCharterPushbackRequestReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterPushbackRequest: de-icing fluid need for charterpushbackrequest
    public static double deiceFluidLitresCharterPushbackRequestSlot(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterPushbackRequest: takeoff mass for charterpushbackrequest
    public static double takeoffMassKgCharterPushbackRequestPushback(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterPushbackRequest: de-icing fluid need for charterpushbackrequest
    public static double deiceFluidLitresCharterPushbackRequestStand(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 775725.0);
    }

    // CharterPushbackRequest: delay compensation for charterpushbackrequest
    public static double delayCompensationCharterPushbackRequestCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterPushbackRequest: de-icing fluid need for charterpushbackrequest
    public static double deiceFluidLitresCharterPushbackRequestGalley(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CharterPushbackRequest: takeoff mass for charterpushbackrequest
    public static double takeoffMassKgCharterPushbackRequestHoldMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
