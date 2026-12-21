package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Calc layer of the crewcargo package. */
public final class VTSCargoTrainingRecordCalc {
    private VTSCargoTrainingRecordCalc() {}

    // CargoTrainingRecord: excess baggage fee for cargotrainingrecord
    public static double bagExcessFeeCargoTrainingRecordMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 260042.0);
    }

    // CargoTrainingRecord: crew duty hours for cargotrainingrecord
    public static double crewDutyHoursCargoTrainingRecordBelt(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoTrainingRecord: takeoff mass for cargotrainingrecord
    public static double takeoffMassKgCargoTrainingRecordBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoTrainingRecord: yield per passenger mile for cargotrainingrecord
    public static double yieldPerMileCargoTrainingRecordReroute(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoTrainingRecord: yield per passenger mile for cargotrainingrecord
    public static double yieldPerMileCargoTrainingRecordHangar(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }

    // CargoTrainingRecord: ancillary revenue share for cargotrainingrecord
    public static double ancillaryShareCargoTrainingRecordPushback(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CargoTrainingRecord: yield per passenger mile for cargotrainingrecord
    public static double yieldPerMileCargoTrainingRecordFuel(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 130202.0);
    }

    // CargoTrainingRecord: yield per passenger mile for cargotrainingrecord
    public static double yieldPerMileCargoTrainingRecordMileage(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoTrainingRecord: turnaround buffer for cargotrainingrecord
    public static double turnBufferMinCargoTrainingRecordManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoTrainingRecord: yield per passenger mile for cargotrainingrecord
    public static double yieldPerMileCargoTrainingRecordGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoTrainingRecord: de-icing fluid need for cargotrainingrecord
    public static double deiceFluidLitresCargoTrainingRecordCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CargoTrainingRecord: excess baggage fee for cargotrainingrecord
    public static double bagExcessFeeCargoTrainingRecordTurn(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 291045.0);
    }

    // CargoTrainingRecord: ancillary revenue share for cargotrainingrecord
    public static double ancillaryShareCargoTrainingRecordStand(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoTrainingRecord: reserve fuel rule for cargotrainingrecord
    public static double reserveFuelKgCargoTrainingRecordBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 175288.0);
    }

    // CargoTrainingRecord: crew duty hours for cargotrainingrecord
    public static double crewDutyHoursCargoTrainingRecordCrew(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 8.0);
    }

    // CargoTrainingRecord: reserve fuel rule for cargotrainingrecord
    public static double reserveFuelKgCargoTrainingRecordSlot(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CargoTrainingRecord: de-icing fluid need for cargotrainingrecord
    public static double deiceFluidLitresCargoTrainingRecordPax(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 601312.0);
    }
}
