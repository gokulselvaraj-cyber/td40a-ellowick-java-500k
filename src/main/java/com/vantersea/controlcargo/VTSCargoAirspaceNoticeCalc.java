package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Calc layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeCalc {
    private VTSCargoAirspaceNoticeCalc() {}

    // CargoAirspaceNotice: turnaround buffer for cargoairspacenotice
    public static double turnBufferMinCargoAirspaceNoticeCargo(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 2.0);
    }

    // CargoAirspaceNotice: trip fuel from burn and taxi rates for cargoairspacenotice
    public static double tripFuelKgCargoAirspaceNoticePallet(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoAirspaceNotice: load factor percent for cargoairspacenotice
    public static double loadFactorPctCargoAirspaceNoticeKiosk(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoAirspaceNotice: crew duty hours for cargoairspacenotice
    public static double crewDutyHoursCargoAirspaceNoticeWeather(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoAirspaceNotice: ancillary revenue share for cargoairspacenotice
    public static double ancillaryShareCargoAirspaceNoticeBlock(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoAirspaceNotice: crew duty hours for cargoairspacenotice
    public static double crewDutyHoursCargoAirspaceNoticePax(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoAirspaceNotice: de-icing fluid need for cargoairspacenotice
    public static double deiceFluidLitresCargoAirspaceNoticeFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 24297.0);
    }

    // CargoAirspaceNotice: reserve fuel rule for cargoairspacenotice
    public static double reserveFuelKgCargoAirspaceNoticeDeice(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoAirspaceNotice: turnaround buffer for cargoairspacenotice
    public static double turnBufferMinCargoAirspaceNoticeSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 6.0);
    }

    // CargoAirspaceNotice: delay compensation for cargoairspacenotice
    public static double delayCompensationCargoAirspaceNoticeDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CargoAirspaceNotice: yield per passenger mile for cargoairspacenotice
    public static double yieldPerMileCargoAirspaceNoticeGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoAirspaceNotice: yield per passenger mile for cargoairspacenotice
    public static double yieldPerMileCargoAirspaceNoticeConnect(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoAirspaceNotice: de-icing fluid need for cargoairspacenotice
    public static double deiceFluidLitresCargoAirspaceNoticeUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoAirspaceNotice: excess baggage fee for cargoairspacenotice
    public static double bagExcessFeeCargoAirspaceNoticeLounge(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoAirspaceNotice: excess baggage fee for cargoairspacenotice
    public static double bagExcessFeeCargoAirspaceNoticeSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 77916.0);
    }

    // CargoAirspaceNotice: turnaround buffer for cargoairspacenotice
    public static double turnBufferMinCargoAirspaceNoticeTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CargoAirspaceNotice: reserve fuel rule for cargoairspacenotice
    public static double reserveFuelKgCargoAirspaceNoticeFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 130004.0);
    }
}
