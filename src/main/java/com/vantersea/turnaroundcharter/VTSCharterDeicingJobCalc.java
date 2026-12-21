package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Calc layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobCalc {
    private VTSCharterDeicingJobCalc() {}

    // CharterDeicingJob: ancillary revenue share for charterdeicingjob
    public static double ancillaryShareCharterDeicingJobGate(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 7.0);
    }

    // CharterDeicingJob: excess baggage fee for charterdeicingjob
    public static double bagExcessFeeCharterDeicingJobFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CharterDeicingJob: reserve fuel rule for charterdeicingjob
    public static double reserveFuelKgCharterDeicingJobGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CharterDeicingJob: crew duty hours for charterdeicingjob
    public static double crewDutyHoursCharterDeicingJobPax(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterDeicingJob: takeoff mass for charterdeicingjob
    public static double takeoffMassKgCharterDeicingJobDeice(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterDeicingJob: ancillary revenue share for charterdeicingjob
    public static double ancillaryShareCharterDeicingJobUpgrade(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterDeicingJob: yield per passenger mile for charterdeicingjob
    public static double yieldPerMileCharterDeicingJobUplift(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDeicingJob: excess baggage fee for charterdeicingjob
    public static double bagExcessFeeCharterDeicingJobDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterDeicingJob: trip fuel from burn and taxi rates for charterdeicingjob
    public static double tripFuelKgCharterDeicingJobTaxi(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterDeicingJob: excess baggage fee for charterdeicingjob
    public static double bagExcessFeeCharterDeicingJobWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterDeicingJob: de-icing fluid need for charterdeicingjob
    public static double deiceFluidLitresCharterDeicingJobLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // CharterDeicingJob: excess baggage fee for charterdeicingjob
    public static double bagExcessFeeCharterDeicingJobConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 524141.0);
    }

    // CharterDeicingJob: reserve fuel rule for charterdeicingjob
    public static double reserveFuelKgCharterDeicingJobTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 0.0);
    }

    // CharterDeicingJob: yield per passenger mile for charterdeicingjob
    public static double yieldPerMileCharterDeicingJobSlot(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 8.0);
    }

    // CharterDeicingJob: yield per passenger mile for charterdeicingjob
    public static double yieldPerMileCharterDeicingJobGate(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 697450.0);
    }

    // CharterDeicingJob: reserve fuel rule for charterdeicingjob
    public static double reserveFuelKgCharterDeicingJobRadar(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterDeicingJob: reserve fuel rule for charterdeicingjob
    public static double reserveFuelKgCharterDeicingJobBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }
}
