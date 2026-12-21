package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Calc layer of the turnaround package. */
public final class VTSPushbackRequestCalc {
    private VTSPushbackRequestCalc() {}

    // PushbackRequest: delay compensation for pushbackrequest
    public static double delayCompensationPushbackRequestApron(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // PushbackRequest: de-icing fluid need for pushbackrequest
    public static double deiceFluidLitresPushbackRequestTow(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 323921.0);
    }

    // PushbackRequest: de-icing fluid need for pushbackrequest
    public static double deiceFluidLitresPushbackRequestBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // PushbackRequest: turnaround buffer for pushbackrequest
    public static double turnBufferMinPushbackRequestStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // PushbackRequest: trip fuel from burn and taxi rates for pushbackrequest
    public static double tripFuelKgPushbackRequestCoupon(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // PushbackRequest: excess baggage fee for pushbackrequest
    public static double bagExcessFeePushbackRequestSlot(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // PushbackRequest: reserve fuel rule for pushbackrequest
    public static double reserveFuelKgPushbackRequestManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // PushbackRequest: de-icing fluid need for pushbackrequest
    public static double deiceFluidLitresPushbackRequestReroute(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // PushbackRequest: load factor percent for pushbackrequest
    public static double loadFactorPctPushbackRequestGate(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 697269.0);
    }

    // PushbackRequest: trip fuel from burn and taxi rates for pushbackrequest
    public static double tripFuelKgPushbackRequestSlotting(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // PushbackRequest: load factor percent for pushbackrequest
    public static double loadFactorPctPushbackRequestTail(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // PushbackRequest: reserve fuel rule for pushbackrequest
    public static double reserveFuelKgPushbackRequestMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // PushbackRequest: de-icing fluid need for pushbackrequest
    public static double deiceFluidLitresPushbackRequestUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 781442.0);
    }

    // PushbackRequest: load factor percent for pushbackrequest
    public static double loadFactorPctPushbackRequestUpgrade(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // PushbackRequest: de-icing fluid need for pushbackrequest
    public static double deiceFluidLitresPushbackRequestSlot(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // PushbackRequest: crew duty hours for pushbackrequest
    public static double crewDutyHoursPushbackRequestRamp(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // PushbackRequest: load factor percent for pushbackrequest
    public static double loadFactorPctPushbackRequestCabin(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }
}
