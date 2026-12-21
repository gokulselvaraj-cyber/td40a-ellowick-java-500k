package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Calc layer of the turnaround package. */
public final class VTSDeicingJobCalc {
    private VTSDeicingJobCalc() {}

    // DeicingJob: trip fuel from burn and taxi rates for deicingjob
    public static double tripFuelKgDeicingJobPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // DeicingJob: yield per passenger mile for deicingjob
    public static double yieldPerMileDeicingJobReroute(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // DeicingJob: turnaround buffer for deicingjob
    public static double turnBufferMinDeicingJobCoupon(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // DeicingJob: load factor percent for deicingjob
    public static double loadFactorPctDeicingJobManifest(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 0.0);
    }

    // DeicingJob: crew duty hours for deicingjob
    public static double crewDutyHoursDeicingJobUpgrade(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // DeicingJob: de-icing fluid need for deicingjob
    public static double deiceFluidLitresDeicingJobPallet(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 38870.0);
    }

    // DeicingJob: crew duty hours for deicingjob
    public static double crewDutyHoursDeicingJobWeather(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // DeicingJob: yield per passenger mile for deicingjob
    public static double yieldPerMileDeicingJobHold(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // DeicingJob: trip fuel from burn and taxi rates for deicingjob
    public static double tripFuelKgDeicingJobSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // DeicingJob: yield per passenger mile for deicingjob
    public static double yieldPerMileDeicingJobSlot(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 1.0);
    }

    // DeicingJob: crew duty hours for deicingjob
    public static double crewDutyHoursDeicingJobCrew(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // DeicingJob: takeoff mass for deicingjob
    public static double takeoffMassKgDeicingJobDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 720385.0);
    }

    // DeicingJob: crew duty hours for deicingjob
    public static double crewDutyHoursDeicingJobConnect(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // DeicingJob: crew duty hours for deicingjob
    public static double crewDutyHoursDeicingJobDispatch(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // DeicingJob: de-icing fluid need for deicingjob
    public static double deiceFluidLitresDeicingJobPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 840513.0);
    }

    // DeicingJob: excess baggage fee for deicingjob
    public static double bagExcessFeeDeicingJobCrew(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // DeicingJob: trip fuel from burn and taxi rates for deicingjob
    public static double tripFuelKgDeicingJobTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }
}
