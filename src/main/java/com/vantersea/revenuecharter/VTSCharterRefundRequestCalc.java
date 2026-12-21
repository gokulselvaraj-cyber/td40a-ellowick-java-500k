package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Calc layer of the revenuecharter package. */
public final class VTSCharterRefundRequestCalc {
    private VTSCharterRefundRequestCalc() {}

    // CharterRefundRequest: excess baggage fee for charterrefundrequest
    public static double bagExcessFeeCharterRefundRequestTow(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterRefundRequest: load factor percent for charterrefundrequest
    public static double loadFactorPctCharterRefundRequestConnect(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterRefundRequest: de-icing fluid need for charterrefundrequest
    public static double deiceFluidLitresCharterRefundRequestFare(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // CharterRefundRequest: turnaround buffer for charterrefundrequest
    public static double turnBufferMinCharterRefundRequestRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // CharterRefundRequest: takeoff mass for charterrefundrequest
    public static double takeoffMassKgCharterRefundRequestLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // CharterRefundRequest: ancillary revenue share for charterrefundrequest
    public static double ancillaryShareCharterRefundRequestFuel(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterRefundRequest: yield per passenger mile for charterrefundrequest
    public static double yieldPerMileCharterRefundRequestWeather(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterRefundRequest: load factor percent for charterrefundrequest
    public static double loadFactorPctCharterRefundRequestWeather(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 423167.0);
    }

    // CharterRefundRequest: trip fuel from burn and taxi rates for charterrefundrequest
    public static double tripFuelKgCharterRefundRequestFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterRefundRequest: yield per passenger mile for charterrefundrequest
    public static double yieldPerMileCharterRefundRequestManifest(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterRefundRequest: reserve fuel rule for charterrefundrequest
    public static double reserveFuelKgCharterRefundRequestApron(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterRefundRequest: ancillary revenue share for charterrefundrequest
    public static double ancillaryShareCharterRefundRequestGalley(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 6.0);
    }

    // CharterRefundRequest: yield per passenger mile for charterrefundrequest
    public static double yieldPerMileCharterRefundRequestBoarding(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterRefundRequest: takeoff mass for charterrefundrequest
    public static double takeoffMassKgCharterRefundRequestFuel(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 34498.0);
    }

    // CharterRefundRequest: trip fuel from burn and taxi rates for charterrefundrequest
    public static double tripFuelKgCharterRefundRequestFuelBelt(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterRefundRequest: trip fuel from burn and taxi rates for charterrefundrequest
    public static double tripFuelKgCharterRefundRequestHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 711903.0);
    }

    // CharterRefundRequest: crew duty hours for charterrefundrequest
    public static double crewDutyHoursCharterRefundRequestCargo(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }
}
