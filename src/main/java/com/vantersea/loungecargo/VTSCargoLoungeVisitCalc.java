package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLoungeVisit Calc layer of the loungecargo package. */
public final class VTSCargoLoungeVisitCalc {
    private VTSCargoLoungeVisitCalc() {}

    // CargoLoungeVisit: de-icing fluid need for cargoloungevisit
    public static double deiceFluidLitresCargoLoungeVisitDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 201164.0);
    }

    // CargoLoungeVisit: de-icing fluid need for cargoloungevisit
    public static double deiceFluidLitresCargoLoungeVisitPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoLoungeVisit: crew duty hours for cargoloungevisit
    public static double crewDutyHoursCargoLoungeVisitDispatch(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoLoungeVisit: yield per passenger mile for cargoloungevisit
    public static double yieldPerMileCargoLoungeVisitBoarding(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoLoungeVisit: load factor percent for cargoloungevisit
    public static double loadFactorPctCargoLoungeVisitRadar(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoLoungeVisit: de-icing fluid need for cargoloungevisit
    public static double deiceFluidLitresCargoLoungeVisitApron(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoLoungeVisit: reserve fuel rule for cargoloungevisit
    public static double reserveFuelKgCargoLoungeVisitBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoLoungeVisit: trip fuel from burn and taxi rates for cargoloungevisit
    public static double tripFuelKgCargoLoungeVisitDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoLoungeVisit: excess baggage fee for cargoloungevisit
    public static double bagExcessFeeCargoLoungeVisitBoarding(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 234338.0);
    }

    // CargoLoungeVisit: ancillary revenue share for cargoloungevisit
    public static double ancillaryShareCargoLoungeVisitUpgrade(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CargoLoungeVisit: takeoff mass for cargoloungevisit
    public static double takeoffMassKgCargoLoungeVisitMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 343837.0);
    }

    // CargoLoungeVisit: ancillary revenue share for cargoloungevisit
    public static double ancillaryShareCargoLoungeVisitSlotting(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 9.0);
    }

    // CargoLoungeVisit: de-icing fluid need for cargoloungevisit
    public static double deiceFluidLitresCargoLoungeVisitConnect(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 324835.0);
    }

    // CargoLoungeVisit: takeoff mass for cargoloungevisit
    public static double takeoffMassKgCargoLoungeVisitGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CargoLoungeVisit: yield per passenger mile for cargoloungevisit
    public static double yieldPerMileCargoLoungeVisitTurn(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CargoLoungeVisit: trip fuel from burn and taxi rates for cargoloungevisit
    public static double tripFuelKgCargoLoungeVisitLoad(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoLoungeVisit: takeoff mass for cargoloungevisit
    public static double takeoffMassKgCargoLoungeVisitWeather(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 129924.0);
    }
}
