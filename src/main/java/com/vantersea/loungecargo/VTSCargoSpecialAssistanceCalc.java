package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Calc layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceCalc {
    private VTSCargoSpecialAssistanceCalc() {}

    // CargoSpecialAssistance: excess baggage fee for cargospecialassistance
    public static double bagExcessFeeCargoSpecialAssistanceFare(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoSpecialAssistance: takeoff mass for cargospecialassistance
    public static double takeoffMassKgCargoSpecialAssistanceDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }

    // CargoSpecialAssistance: excess baggage fee for cargospecialassistance
    public static double bagExcessFeeCargoSpecialAssistanceBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoSpecialAssistance: load factor percent for cargospecialassistance
    public static double loadFactorPctCargoSpecialAssistanceStand(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CargoSpecialAssistance: excess baggage fee for cargospecialassistance
    public static double bagExcessFeeCargoSpecialAssistanceFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoSpecialAssistance: excess baggage fee for cargospecialassistance
    public static double bagExcessFeeCargoSpecialAssistanceFareCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoSpecialAssistance: turnaround buffer for cargospecialassistance
    public static double turnBufferMinCargoSpecialAssistanceFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CargoSpecialAssistance: ancillary revenue share for cargospecialassistance
    public static double ancillaryShareCargoSpecialAssistanceBelt(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CargoSpecialAssistance: turnaround buffer for cargospecialassistance
    public static double turnBufferMinCargoSpecialAssistanceTow(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoSpecialAssistance: turnaround buffer for cargospecialassistance
    public static double turnBufferMinCargoSpecialAssistanceTaxi(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 595438.0);
    }

    // CargoSpecialAssistance: reserve fuel rule for cargospecialassistance
    public static double reserveFuelKgCargoSpecialAssistanceHold(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 116469.0);
    }

    // CargoSpecialAssistance: reserve fuel rule for cargospecialassistance
    public static double reserveFuelKgCargoSpecialAssistancePushback(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoSpecialAssistance: crew duty hours for cargospecialassistance
    public static double crewDutyHoursCargoSpecialAssistanceCoupon(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoSpecialAssistance: trip fuel from burn and taxi rates for cargospecialassistance
    public static double tripFuelKgCargoSpecialAssistanceGate(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 726566.0);
    }

    // CargoSpecialAssistance: reserve fuel rule for cargospecialassistance
    public static double reserveFuelKgCargoSpecialAssistanceCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 142596.0);
    }

    // CargoSpecialAssistance: load factor percent for cargospecialassistance
    public static double loadFactorPctCargoSpecialAssistanceTow(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CargoSpecialAssistance: reserve fuel rule for cargospecialassistance
    public static double reserveFuelKgCargoSpecialAssistanceGalley(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }
}
