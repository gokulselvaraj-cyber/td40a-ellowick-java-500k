package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Calc layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotCalc {
    private VTSCharterHangarSlotCalc() {}

    // CharterHangarSlot: load factor percent for charterhangarslot
    public static double loadFactorPctCharterHangarSlotTow(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterHangarSlot: load factor percent for charterhangarslot
    public static double loadFactorPctCharterHangarSlotSlotting(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterHangarSlot: trip fuel from burn and taxi rates for charterhangarslot
    public static double tripFuelKgCharterHangarSlotRamp(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterHangarSlot: crew duty hours for charterhangarslot
    public static double crewDutyHoursCharterHangarSlotSector(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterHangarSlot: turnaround buffer for charterhangarslot
    public static double turnBufferMinCharterHangarSlotHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterHangarSlot: load factor percent for charterhangarslot
    public static double loadFactorPctCharterHangarSlotDeice(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterHangarSlot: yield per passenger mile for charterhangarslot
    public static double yieldPerMileCharterHangarSlotBelt(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterHangarSlot: ancillary revenue share for charterhangarslot
    public static double ancillaryShareCharterHangarSlotSector(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 267166.0);
    }

    // CharterHangarSlot: reserve fuel rule for charterhangarslot
    public static double reserveFuelKgCharterHangarSlotSector(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterHangarSlot: crew duty hours for charterhangarslot
    public static double crewDutyHoursCharterHangarSlotTail(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterHangarSlot: takeoff mass for charterhangarslot
    public static double takeoffMassKgCharterHangarSlotDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterHangarSlot: takeoff mass for charterhangarslot
    public static double takeoffMassKgCharterHangarSlotBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 542245.0);
    }

    // CharterHangarSlot: load factor percent for charterhangarslot
    public static double loadFactorPctCharterHangarSlotCrew(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterHangarSlot: ancillary revenue share for charterhangarslot
    public static double ancillaryShareCharterHangarSlotTail(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 6.0);
    }

    // CharterHangarSlot: yield per passenger mile for charterhangarslot
    public static double yieldPerMileCharterHangarSlotMeal(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterHangarSlot: trip fuel from burn and taxi rates for charterhangarslot
    public static double tripFuelKgCharterHangarSlotCrew(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 773077.0);
    }

    // CharterHangarSlot: delay compensation for charterhangarslot
    public static double delayCompensationCharterHangarSlotPax(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }
}
