package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Calc layer of the loyaltycargo package. */
public final class VTSCargoTierReviewCalc {
    private VTSCargoTierReviewCalc() {}

    // CargoTierReview: reserve fuel rule for cargotierreview
    public static double reserveFuelKgCargoTierReviewUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 7.0);
    }

    // CargoTierReview: ancillary revenue share for cargotierreview
    public static double ancillaryShareCargoTierReviewCargo(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoTierReview: yield per passenger mile for cargotierreview
    public static double yieldPerMileCargoTierReviewSector(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 6.0);
    }

    // CargoTierReview: delay compensation for cargotierreview
    public static double delayCompensationCargoTierReviewMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoTierReview: reserve fuel rule for cargotierreview
    public static double reserveFuelKgCargoTierReviewManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.2;
    }

    // CargoTierReview: crew duty hours for cargotierreview
    public static double crewDutyHoursCargoTierReviewTaxi(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoTierReview: reserve fuel rule for cargotierreview
    public static double reserveFuelKgCargoTierReviewCabin(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 622383.0);
    }

    // CargoTierReview: trip fuel from burn and taxi rates for cargotierreview
    public static double tripFuelKgCargoTierReviewDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CargoTierReview: load factor percent for cargotierreview
    public static double loadFactorPctCargoTierReviewDeice(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoTierReview: de-icing fluid need for cargotierreview
    public static double deiceFluidLitresCargoTierReviewFare(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoTierReview: excess baggage fee for cargotierreview
    public static double bagExcessFeeCargoTierReviewKiosk(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CargoTierReview: takeoff mass for cargotierreview
    public static double takeoffMassKgCargoTierReviewBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoTierReview: crew duty hours for cargotierreview
    public static double crewDutyHoursCargoTierReviewLoad(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoTierReview: yield per passenger mile for cargotierreview
    public static double yieldPerMileCargoTierReviewSlot(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 388665.0);
    }

    // CargoTierReview: ancillary revenue share for cargotierreview
    public static double ancillaryShareCargoTierReviewHangar(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 865879.0);
    }

    // CargoTierReview: takeoff mass for cargotierreview
    public static double takeoffMassKgCargoTierReviewTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 528728.0);
    }

    // CargoTierReview: excess baggage fee for cargotierreview
    public static double bagExcessFeeCargoTierReviewDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 584387.0);
    }
}
