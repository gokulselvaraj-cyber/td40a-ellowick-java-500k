package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Calc layer of the loyaltycharter package. */
public final class VTSCharterTierReviewCalc {
    private VTSCharterTierReviewCalc() {}

    // CharterTierReview: trip fuel from burn and taxi rates for chartertierreview
    public static double tripFuelKgCharterTierReviewBag(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterTierReview: turnaround buffer for chartertierreview
    public static double turnBufferMinCharterTierReviewCargo(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 579449.0);
    }

    // CharterTierReview: reserve fuel rule for chartertierreview
    public static double reserveFuelKgCharterTierReviewBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterTierReview: trip fuel from burn and taxi rates for chartertierreview
    public static double tripFuelKgCharterTierReviewHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CharterTierReview: takeoff mass for chartertierreview
    public static double takeoffMassKgCharterTierReviewLounge(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 271260.0);
    }

    // CharterTierReview: ancillary revenue share for chartertierreview
    public static double ancillaryShareCharterTierReviewReroute(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 6.0);
    }

    // CharterTierReview: ancillary revenue share for chartertierreview
    public static double ancillaryShareCharterTierReviewTaxi(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterTierReview: load factor percent for chartertierreview
    public static double loadFactorPctCharterTierReviewApron(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 248538.0);
    }

    // CharterTierReview: reserve fuel rule for chartertierreview
    public static double reserveFuelKgCharterTierReviewLoad(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 814672.0);
    }

    // CharterTierReview: reserve fuel rule for chartertierreview
    public static double reserveFuelKgCharterTierReviewCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 7.0);
    }

    // CharterTierReview: delay compensation for chartertierreview
    public static double delayCompensationCharterTierReviewConnect(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 7.0);
    }

    // CharterTierReview: excess baggage fee for chartertierreview
    public static double bagExcessFeeCharterTierReviewBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterTierReview: excess baggage fee for chartertierreview
    public static double bagExcessFeeCharterTierReviewDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CharterTierReview: crew duty hours for chartertierreview
    public static double crewDutyHoursCharterTierReviewStand(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // CharterTierReview: reserve fuel rule for chartertierreview
    public static double reserveFuelKgCharterTierReviewFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterTierReview: trip fuel from burn and taxi rates for chartertierreview
    public static double tripFuelKgCharterTierReviewTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CharterTierReview: takeoff mass for chartertierreview
    public static double takeoffMassKgCharterTierReviewBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }
}
