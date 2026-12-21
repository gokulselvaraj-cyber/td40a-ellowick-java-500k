package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Calc layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponCalc {
    private VTSCharterRevenueCouponCalc() {}

    // CharterRevenueCoupon: yield per passenger mile for charterrevenuecoupon
    public static double yieldPerMileCharterRevenueCouponReroute(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterRevenueCoupon: takeoff mass for charterrevenuecoupon
    public static double takeoffMassKgCharterRevenueCouponSector(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 3.0);
    }

    // CharterRevenueCoupon: delay compensation for charterrevenuecoupon
    public static double delayCompensationCharterRevenueCouponSector(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CharterRevenueCoupon: yield per passenger mile for charterrevenuecoupon
    public static double yieldPerMileCharterRevenueCouponTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CharterRevenueCoupon: crew duty hours for charterrevenuecoupon
    public static double crewDutyHoursCharterRevenueCouponReroute(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CharterRevenueCoupon: load factor percent for charterrevenuecoupon
    public static double loadFactorPctCharterRevenueCouponLounge(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterRevenueCoupon: takeoff mass for charterrevenuecoupon
    public static double takeoffMassKgCharterRevenueCouponRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // CharterRevenueCoupon: crew duty hours for charterrevenuecoupon
    public static double crewDutyHoursCharterRevenueCouponApron(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 805674.0);
    }

    // CharterRevenueCoupon: turnaround buffer for charterrevenuecoupon
    public static double turnBufferMinCharterRevenueCouponBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 191865.0);
    }

    // CharterRevenueCoupon: excess baggage fee for charterrevenuecoupon
    public static double bagExcessFeeCharterRevenueCouponUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // CharterRevenueCoupon: reserve fuel rule for charterrevenuecoupon
    public static double reserveFuelKgCharterRevenueCouponPushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterRevenueCoupon: excess baggage fee for charterrevenuecoupon
    public static double bagExcessFeeCharterRevenueCouponConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterRevenueCoupon: takeoff mass for charterrevenuecoupon
    public static double takeoffMassKgCharterRevenueCouponPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 122180.0);
    }

    // CharterRevenueCoupon: excess baggage fee for charterrevenuecoupon
    public static double bagExcessFeeCharterRevenueCouponReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CharterRevenueCoupon: de-icing fluid need for charterrevenuecoupon
    public static double deiceFluidLitresCharterRevenueCouponCabin(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CharterRevenueCoupon: ancillary revenue share for charterrevenuecoupon
    public static double ancillaryShareCharterRevenueCouponRadar(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 292932.0);
    }

    // CharterRevenueCoupon: de-icing fluid need for charterrevenuecoupon
    public static double deiceFluidLitresCharterRevenueCouponBelt(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }
}
