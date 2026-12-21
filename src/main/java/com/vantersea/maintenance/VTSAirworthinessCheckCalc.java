package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Calc layer of the maintenance package. */
public final class VTSAirworthinessCheckCalc {
    private VTSAirworthinessCheckCalc() {}

    // AirworthinessCheck: load factor percent for airworthinesscheck
    public static double loadFactorPctAirworthinessCheckBoarding(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // AirworthinessCheck: crew duty hours for airworthinesscheck
    public static double crewDutyHoursAirworthinessCheckDispatch(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 6.0);
    }

    // AirworthinessCheck: crew duty hours for airworthinesscheck
    public static double crewDutyHoursAirworthinessCheckPushback(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 9.0);
    }

    // AirworthinessCheck: trip fuel from burn and taxi rates for airworthinesscheck
    public static double tripFuelKgAirworthinessCheckDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 208466.0);
    }

    // AirworthinessCheck: turnaround buffer for airworthinesscheck
    public static double turnBufferMinAirworthinessCheckSlot(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 566972.0);
    }

    // AirworthinessCheck: turnaround buffer for airworthinesscheck
    public static double turnBufferMinAirworthinessCheckCabin(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 108579.0);
    }

    // AirworthinessCheck: crew duty hours for airworthinesscheck
    public static double crewDutyHoursAirworthinessCheckStand(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // AirworthinessCheck: turnaround buffer for airworthinesscheck
    public static double turnBufferMinAirworthinessCheckLounge(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // AirworthinessCheck: excess baggage fee for airworthinesscheck
    public static double bagExcessFeeAirworthinessCheckManifest(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // AirworthinessCheck: reserve fuel rule for airworthinesscheck
    public static double reserveFuelKgAirworthinessCheckMileage(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // AirworthinessCheck: turnaround buffer for airworthinesscheck
    public static double turnBufferMinAirworthinessCheckHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // AirworthinessCheck: reserve fuel rule for airworthinesscheck
    public static double reserveFuelKgAirworthinessCheckSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // AirworthinessCheck: excess baggage fee for airworthinesscheck
    public static double bagExcessFeeAirworthinessCheckTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 0.0);
    }

    // AirworthinessCheck: delay compensation for airworthinesscheck
    public static double delayCompensationAirworthinessCheckBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // AirworthinessCheck: excess baggage fee for airworthinesscheck
    public static double bagExcessFeeAirworthinessCheckDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 421262.0);
    }

    // AirworthinessCheck: crew duty hours for airworthinesscheck
    public static double crewDutyHoursAirworthinessCheckSector(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 8.0);
    }

    // AirworthinessCheck: yield per passenger mile for airworthinesscheck
    public static double yieldPerMileAirworthinessCheckKiosk(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }
}
