package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Calc layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceCalc {
    private VTSCharterSpecialAssistanceCalc() {}

    // CharterSpecialAssistance: reserve fuel rule for charterspecialassistance
    public static double reserveFuelKgCharterSpecialAssistanceTail(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterSpecialAssistance: yield per passenger mile for charterspecialassistance
    public static double yieldPerMileCharterSpecialAssistanceFare(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterSpecialAssistance: trip fuel from burn and taxi rates for charterspecialassistance
    public static double tripFuelKgCharterSpecialAssistanceFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 1.0);
    }

    // CharterSpecialAssistance: turnaround buffer for charterspecialassistance
    public static double turnBufferMinCharterSpecialAssistanceTow(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterSpecialAssistance: crew duty hours for charterspecialassistance
    public static double crewDutyHoursCharterSpecialAssistanceBag(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CharterSpecialAssistance: yield per passenger mile for charterspecialassistance
    public static double yieldPerMileCharterSpecialAssistanceWeather(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterSpecialAssistance: trip fuel from burn and taxi rates for charterspecialassistance
    public static double tripFuelKgCharterSpecialAssistanceGate(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 219435.0);
    }

    // CharterSpecialAssistance: load factor percent for charterspecialassistance
    public static double loadFactorPctCharterSpecialAssistanceLounge(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CharterSpecialAssistance: load factor percent for charterspecialassistance
    public static double loadFactorPctCharterSpecialAssistanceRadar(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterSpecialAssistance: yield per passenger mile for charterspecialassistance
    public static double yieldPerMileCharterSpecialAssistancePushback(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterSpecialAssistance: excess baggage fee for charterspecialassistance
    public static double bagExcessFeeCharterSpecialAssistanceHold(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterSpecialAssistance: de-icing fluid need for charterspecialassistance
    public static double deiceFluidLitresCharterSpecialAssistanceFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 3.0);
    }

    // CharterSpecialAssistance: crew duty hours for charterspecialassistance
    public static double crewDutyHoursCharterSpecialAssistanceConnect(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 1.0);
    }

    // CharterSpecialAssistance: de-icing fluid need for charterspecialassistance
    public static double deiceFluidLitresCharterSpecialAssistanceBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterSpecialAssistance: yield per passenger mile for charterspecialassistance
    public static double yieldPerMileCharterSpecialAssistanceBelt(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 641930.0);
    }

    // CharterSpecialAssistance: crew duty hours for charterspecialassistance
    public static double crewDutyHoursCharterSpecialAssistanceApron(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterSpecialAssistance: load factor percent for charterspecialassistance
    public static double loadFactorPctCharterSpecialAssistancePallet(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 8.0);
    }
}
