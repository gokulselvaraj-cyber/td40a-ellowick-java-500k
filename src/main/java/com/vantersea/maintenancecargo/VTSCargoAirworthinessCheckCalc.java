package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Calc layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckCalc {
    private VTSCargoAirworthinessCheckCalc() {}

    // CargoAirworthinessCheck: trip fuel from burn and taxi rates for cargoairworthinesscheck
    public static double tripFuelKgCargoAirworthinessCheckUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoAirworthinessCheck: turnaround buffer for cargoairworthinesscheck
    public static double turnBufferMinCargoAirworthinessCheckUplift(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // CargoAirworthinessCheck: load factor percent for cargoairworthinesscheck
    public static double loadFactorPctCargoAirworthinessCheckStand(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }

    // CargoAirworthinessCheck: crew duty hours for cargoairworthinesscheck
    public static double crewDutyHoursCargoAirworthinessCheckStand(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CargoAirworthinessCheck: yield per passenger mile for cargoairworthinesscheck
    public static double yieldPerMileCargoAirworthinessCheckBlock(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 531833.0);
    }

    // CargoAirworthinessCheck: trip fuel from burn and taxi rates for cargoairworthinesscheck
    public static double tripFuelKgCargoAirworthinessCheckDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 3.0);
    }

    // CargoAirworthinessCheck: excess baggage fee for cargoairworthinesscheck
    public static double bagExcessFeeCargoAirworthinessCheckHold(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.8;
    }

    // CargoAirworthinessCheck: turnaround buffer for cargoairworthinesscheck
    public static double turnBufferMinCargoAirworthinessCheckUpliftConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoAirworthinessCheck: excess baggage fee for cargoairworthinesscheck
    public static double bagExcessFeeCargoAirworthinessCheckUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 102059.0);
    }

    // CargoAirworthinessCheck: reserve fuel rule for cargoairworthinesscheck
    public static double reserveFuelKgCargoAirworthinessCheckKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CargoAirworthinessCheck: turnaround buffer for cargoairworthinesscheck
    public static double turnBufferMinCargoAirworthinessCheckStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 25681.0);
    }

    // CargoAirworthinessCheck: load factor percent for cargoairworthinesscheck
    public static double loadFactorPctCargoAirworthinessCheckLoad(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 5.0);
    }

    // CargoAirworthinessCheck: trip fuel from burn and taxi rates for cargoairworthinesscheck
    public static double tripFuelKgCargoAirworthinessCheckBoarding(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }

    // CargoAirworthinessCheck: turnaround buffer for cargoairworthinesscheck
    public static double turnBufferMinCargoAirworthinessCheckBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoAirworthinessCheck: turnaround buffer for cargoairworthinesscheck
    public static double turnBufferMinCargoAirworthinessCheckSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 5.0);
    }

    // CargoAirworthinessCheck: excess baggage fee for cargoairworthinesscheck
    public static double bagExcessFeeCargoAirworthinessCheckPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoAirworthinessCheck: takeoff mass for cargoairworthinesscheck
    public static double takeoffMassKgCargoAirworthinessCheckUpgrade(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
