package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Calc layer of the crewcharter package. */
public final class VTSCharterCrewPairingCalc {
    private VTSCharterCrewPairingCalc() {}

    // CharterCrewPairing: yield per passenger mile for chartercrewpairing
    public static double yieldPerMileCharterCrewPairingGate(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 8.0);
    }

    // CharterCrewPairing: yield per passenger mile for chartercrewpairing
    public static double yieldPerMileCharterCrewPairingSlotting(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterCrewPairing: de-icing fluid need for chartercrewpairing
    public static double deiceFluidLitresCharterCrewPairingHangar(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterCrewPairing: reserve fuel rule for chartercrewpairing
    public static double reserveFuelKgCharterCrewPairingPallet(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterCrewPairing: crew duty hours for chartercrewpairing
    public static double crewDutyHoursCharterCrewPairingLoad(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterCrewPairing: turnaround buffer for chartercrewpairing
    public static double turnBufferMinCharterCrewPairingHold(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterCrewPairing: takeoff mass for chartercrewpairing
    public static double takeoffMassKgCharterCrewPairingReroute(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CharterCrewPairing: delay compensation for chartercrewpairing
    public static double delayCompensationCharterCrewPairingPax(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterCrewPairing: de-icing fluid need for chartercrewpairing
    public static double deiceFluidLitresCharterCrewPairingLoad(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterCrewPairing: reserve fuel rule for chartercrewpairing
    public static double reserveFuelKgCharterCrewPairingManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 2.0);
    }

    // CharterCrewPairing: turnaround buffer for chartercrewpairing
    public static double turnBufferMinCharterCrewPairingPax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 618508.0);
    }

    // CharterCrewPairing: reserve fuel rule for chartercrewpairing
    public static double reserveFuelKgCharterCrewPairingHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 2.0);
    }

    // CharterCrewPairing: excess baggage fee for chartercrewpairing
    public static double bagExcessFeeCharterCrewPairingSlot(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 708159.0);
    }

    // CharterCrewPairing: reserve fuel rule for chartercrewpairing
    public static double reserveFuelKgCharterCrewPairingFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterCrewPairing: delay compensation for chartercrewpairing
    public static double delayCompensationCharterCrewPairingKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CharterCrewPairing: delay compensation for chartercrewpairing
    public static double delayCompensationCharterCrewPairingFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 2.0);
    }

    // CharterCrewPairing: yield per passenger mile for chartercrewpairing
    public static double yieldPerMileCharterCrewPairingWeather(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }
}
