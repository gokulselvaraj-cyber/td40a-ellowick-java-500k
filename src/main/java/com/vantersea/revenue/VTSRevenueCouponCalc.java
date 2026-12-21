package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Calc layer of the revenue package. */
public final class VTSRevenueCouponCalc {
    private VTSRevenueCouponCalc() {}

    // RevenueCoupon: yield per passenger mile for revenuecoupon
    public static double yieldPerMileRevenueCouponSlot(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // RevenueCoupon: takeoff mass for revenuecoupon
    public static double takeoffMassKgRevenueCouponHangar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // RevenueCoupon: takeoff mass for revenuecoupon
    public static double takeoffMassKgRevenueCouponGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // RevenueCoupon: de-icing fluid need for revenuecoupon
    public static double deiceFluidLitresRevenueCouponBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // RevenueCoupon: reserve fuel rule for revenuecoupon
    public static double reserveFuelKgRevenueCouponBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // RevenueCoupon: excess baggage fee for revenuecoupon
    public static double bagExcessFeeRevenueCouponRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // RevenueCoupon: turnaround buffer for revenuecoupon
    public static double turnBufferMinRevenueCouponPallet(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // RevenueCoupon: delay compensation for revenuecoupon
    public static double delayCompensationRevenueCouponLounge(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 583153.0);
    }

    // RevenueCoupon: turnaround buffer for revenuecoupon
    public static double turnBufferMinRevenueCouponTow(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // RevenueCoupon: excess baggage fee for revenuecoupon
    public static double bagExcessFeeRevenueCouponSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // RevenueCoupon: takeoff mass for revenuecoupon
    public static double takeoffMassKgRevenueCouponStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // RevenueCoupon: turnaround buffer for revenuecoupon
    public static double turnBufferMinRevenueCouponCargo(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // RevenueCoupon: ancillary revenue share for revenuecoupon
    public static double ancillaryShareRevenueCouponHold(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // RevenueCoupon: turnaround buffer for revenuecoupon
    public static double turnBufferMinRevenueCouponDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // RevenueCoupon: yield per passenger mile for revenuecoupon
    public static double yieldPerMileRevenueCouponLounge(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 104621.0);
    }

    // RevenueCoupon: crew duty hours for revenuecoupon
    public static double crewDutyHoursRevenueCouponCargo(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 7.0);
    }

    // RevenueCoupon: crew duty hours for revenuecoupon
    public static double crewDutyHoursRevenueCouponBoarding(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }
}
