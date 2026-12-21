package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Calc layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponCalc {
    private VTSCargoRevenueCouponCalc() {}

    // CargoRevenueCoupon: ancillary revenue share for cargorevenuecoupon
    public static double ancillaryShareCargoRevenueCouponRamp(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }

    // CargoRevenueCoupon: turnaround buffer for cargorevenuecoupon
    public static double turnBufferMinCargoRevenueCouponTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoRevenueCoupon: turnaround buffer for cargorevenuecoupon
    public static double turnBufferMinCargoRevenueCouponReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 858395.0);
    }

    // CargoRevenueCoupon: takeoff mass for cargorevenuecoupon
    public static double takeoffMassKgCargoRevenueCouponSector(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CargoRevenueCoupon: de-icing fluid need for cargorevenuecoupon
    public static double deiceFluidLitresCargoRevenueCouponMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoRevenueCoupon: trip fuel from burn and taxi rates for cargorevenuecoupon
    public static double tripFuelKgCargoRevenueCouponMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoRevenueCoupon: ancillary revenue share for cargorevenuecoupon
    public static double ancillaryShareCargoRevenueCouponBlock(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 2.0);
    }

    // CargoRevenueCoupon: crew duty hours for cargorevenuecoupon
    public static double crewDutyHoursCargoRevenueCouponGate(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 664563.0);
    }

    // CargoRevenueCoupon: reserve fuel rule for cargorevenuecoupon
    public static double reserveFuelKgCargoRevenueCouponSlot(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoRevenueCoupon: turnaround buffer for cargorevenuecoupon
    public static double turnBufferMinCargoRevenueCouponSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 6.0);
    }

    // CargoRevenueCoupon: takeoff mass for cargorevenuecoupon
    public static double takeoffMassKgCargoRevenueCouponSectorGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoRevenueCoupon: turnaround buffer for cargorevenuecoupon
    public static double turnBufferMinCargoRevenueCouponWeather(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // CargoRevenueCoupon: load factor percent for cargorevenuecoupon
    public static double loadFactorPctCargoRevenueCouponRadar(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoRevenueCoupon: load factor percent for cargorevenuecoupon
    public static double loadFactorPctCargoRevenueCouponDeice(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoRevenueCoupon: turnaround buffer for cargorevenuecoupon
    public static double turnBufferMinCargoRevenueCouponRerouteSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 5.0);
    }

    // CargoRevenueCoupon: ancillary revenue share for cargorevenuecoupon
    public static double ancillaryShareCargoRevenueCouponBelt(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoRevenueCoupon: reserve fuel rule for cargorevenuecoupon
    public static double reserveFuelKgCargoRevenueCouponPax(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }
}
