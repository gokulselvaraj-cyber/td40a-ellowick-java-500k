package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Calc layer of the lounge package. */
public final class VTSUnaccompaniedMinorCalc {
    private VTSUnaccompaniedMinorCalc() {}

    // UnaccompaniedMinor: crew duty hours for unaccompaniedminor
    public static double crewDutyHoursUnaccompaniedMinorConnect(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // UnaccompaniedMinor: crew duty hours for unaccompaniedminor
    public static double crewDutyHoursUnaccompaniedMinorRadar(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 7.0);
    }

    // UnaccompaniedMinor: turnaround buffer for unaccompaniedminor
    public static double turnBufferMinUnaccompaniedMinorSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // UnaccompaniedMinor: takeoff mass for unaccompaniedminor
    public static double takeoffMassKgUnaccompaniedMinorHold(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // UnaccompaniedMinor: yield per passenger mile for unaccompaniedminor
    public static double yieldPerMileUnaccompaniedMinorCabin(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 3.0);
    }

    // UnaccompaniedMinor: load factor percent for unaccompaniedminor
    public static double loadFactorPctUnaccompaniedMinorUplift(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // UnaccompaniedMinor: turnaround buffer for unaccompaniedminor
    public static double turnBufferMinUnaccompaniedMinorBag(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 379879.0);
    }

    // UnaccompaniedMinor: ancillary revenue share for unaccompaniedminor
    public static double ancillaryShareUnaccompaniedMinorDispatch(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 789817.0);
    }

    // UnaccompaniedMinor: takeoff mass for unaccompaniedminor
    public static double takeoffMassKgUnaccompaniedMinorRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // UnaccompaniedMinor: load factor percent for unaccompaniedminor
    public static double loadFactorPctUnaccompaniedMinorRamp(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 745723.0);
    }

    // UnaccompaniedMinor: reserve fuel rule for unaccompaniedminor
    public static double reserveFuelKgUnaccompaniedMinorManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // UnaccompaniedMinor: reserve fuel rule for unaccompaniedminor
    public static double reserveFuelKgUnaccompaniedMinorCabin(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // UnaccompaniedMinor: ancillary revenue share for unaccompaniedminor
    public static double ancillaryShareUnaccompaniedMinorCargo(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // UnaccompaniedMinor: takeoff mass for unaccompaniedminor
    public static double takeoffMassKgUnaccompaniedMinorTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // UnaccompaniedMinor: reserve fuel rule for unaccompaniedminor
    public static double reserveFuelKgUnaccompaniedMinorLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // UnaccompaniedMinor: ancillary revenue share for unaccompaniedminor
    public static double ancillaryShareUnaccompaniedMinorReroute(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // UnaccompaniedMinor: de-icing fluid need for unaccompaniedminor
    public static double deiceFluidLitresUnaccompaniedMinorLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }
}
