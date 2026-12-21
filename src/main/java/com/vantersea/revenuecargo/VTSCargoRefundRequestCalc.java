package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Calc layer of the revenuecargo package. */
public final class VTSCargoRefundRequestCalc {
    private VTSCargoRefundRequestCalc() {}

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestMeal(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 81171.0);
    }

    // CargoRefundRequest: yield per passenger mile for cargorefundrequest
    public static double yieldPerMileCargoRefundRequestMileage(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoRefundRequest: crew duty hours for cargorefundrequest
    public static double crewDutyHoursCargoRefundRequestSlot(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoRefundRequest: de-icing fluid need for cargorefundrequest
    public static double deiceFluidLitresCargoRefundRequestMileage(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestWeather(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestBelt(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoRefundRequest: delay compensation for cargorefundrequest
    public static double delayCompensationCargoRefundRequestBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestSector(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 608627.0);
    }

    // CargoRefundRequest: trip fuel from burn and taxi rates for cargorefundrequest
    public static double tripFuelKgCargoRefundRequestKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 123149.0);
    }

    // CargoRefundRequest: reserve fuel rule for cargorefundrequest
    public static double reserveFuelKgCargoRefundRequestApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoRefundRequest: reserve fuel rule for cargorefundrequest
    public static double reserveFuelKgCargoRefundRequestMeal(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoRefundRequest: de-icing fluid need for cargorefundrequest
    public static double deiceFluidLitresCargoRefundRequestPallet(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestCabin(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoRefundRequest: crew duty hours for cargorefundrequest
    public static double crewDutyHoursCargoRefundRequestManifest(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoRefundRequest: delay compensation for cargorefundrequest
    public static double delayCompensationCargoRefundRequestGalley(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CargoRefundRequest: load factor percent for cargorefundrequest
    public static double loadFactorPctCargoRefundRequestLounge(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoRefundRequest: yield per passenger mile for cargorefundrequest
    public static double yieldPerMileCargoRefundRequestBag(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }
}
