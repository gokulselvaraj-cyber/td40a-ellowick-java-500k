package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Calc layer of the loungecharter package. */
public final class VTSCharterLoungeVisitCalc {
    private VTSCharterLoungeVisitCalc() {}

    // CharterLoungeVisit: reserve fuel rule for charterloungevisit
    public static double reserveFuelKgCharterLoungeVisitTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterLoungeVisit: de-icing fluid need for charterloungevisit
    public static double deiceFluidLitresCharterLoungeVisitCrew(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 354280.0);
    }

    // CharterLoungeVisit: yield per passenger mile for charterloungevisit
    public static double yieldPerMileCharterLoungeVisitFare(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterLoungeVisit: crew duty hours for charterloungevisit
    public static double crewDutyHoursCharterLoungeVisitConnect(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CharterLoungeVisit: excess baggage fee for charterloungevisit
    public static double bagExcessFeeCharterLoungeVisitGalley(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 751273.0);
    }

    // CharterLoungeVisit: crew duty hours for charterloungevisit
    public static double crewDutyHoursCharterLoungeVisitCargo(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterLoungeVisit: yield per passenger mile for charterloungevisit
    public static double yieldPerMileCharterLoungeVisitSlotting(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterLoungeVisit: delay compensation for charterloungevisit
    public static double delayCompensationCharterLoungeVisitBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 780083.0);
    }

    // CharterLoungeVisit: load factor percent for charterloungevisit
    public static double loadFactorPctCharterLoungeVisitUpgrade(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterLoungeVisit: load factor percent for charterloungevisit
    public static double loadFactorPctCharterLoungeVisitHangar(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterLoungeVisit: excess baggage fee for charterloungevisit
    public static double bagExcessFeeCharterLoungeVisitHangar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterLoungeVisit: ancillary revenue share for charterloungevisit
    public static double ancillaryShareCharterLoungeVisitHold(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CharterLoungeVisit: de-icing fluid need for charterloungevisit
    public static double deiceFluidLitresCharterLoungeVisitUpgrade(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 3.0);
    }

    // CharterLoungeVisit: reserve fuel rule for charterloungevisit
    public static double reserveFuelKgCharterLoungeVisitWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterLoungeVisit: yield per passenger mile for charterloungevisit
    public static double yieldPerMileCharterLoungeVisitPallet(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 223581.0);
    }

    // CharterLoungeVisit: yield per passenger mile for charterloungevisit
    public static double yieldPerMileCharterLoungeVisitSlottingManifest(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }

    // CharterLoungeVisit: ancillary revenue share for charterloungevisit
    public static double ancillaryShareCharterLoungeVisitStand(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }
}
