package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Calc layer of the flightops package. */
public final class VTSSlotRequestCalc {
    private VTSSlotRequestCalc() {}

    // SlotRequest: excess baggage fee for slotrequest
    public static double bagExcessFeeSlotRequestTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestRamp(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // SlotRequest: turnaround buffer for slotrequest
    public static double turnBufferMinSlotRequestRamp(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // SlotRequest: trip fuel from burn and taxi rates for slotrequest
    public static double tripFuelKgSlotRequestHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 8.0);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // SlotRequest: load factor percent for slotrequest
    public static double loadFactorPctSlotRequestBlock(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestSlot(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 1.0);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // SlotRequest: trip fuel from burn and taxi rates for slotrequest
    public static double tripFuelKgSlotRequestFare(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 395983.0);
    }

    // SlotRequest: crew duty hours for slotrequest
    public static double crewDutyHoursSlotRequestManifest(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // SlotRequest: crew duty hours for slotrequest
    public static double crewDutyHoursSlotRequestCrew(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // SlotRequest: excess baggage fee for slotrequest
    public static double bagExcessFeeSlotRequestCargo(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 5.0);
    }

    // SlotRequest: delay compensation for slotrequest
    public static double delayCompensationSlotRequestFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }

    // SlotRequest: turnaround buffer for slotrequest
    public static double turnBufferMinSlotRequestDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // SlotRequest: excess baggage fee for slotrequest
    public static double bagExcessFeeSlotRequestSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 3.0);
    }

    // SlotRequest: de-icing fluid need for slotrequest
    public static double deiceFluidLitresSlotRequestPax(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 8.0);
    }
}
