package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Calc layer of the controlcargo package. */
public final class VTSCargoDutyLogCalc {
    private VTSCargoDutyLogCalc() {}

    // CargoDutyLog: crew duty hours for cargodutylog
    public static double crewDutyHoursCargoDutyLogSector(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // CargoDutyLog: crew duty hours for cargodutylog
    public static double crewDutyHoursCargoDutyLogPushback(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoDutyLog: takeoff mass for cargodutylog
    public static double takeoffMassKgCargoDutyLogWeather(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 43039.0);
    }

    // CargoDutyLog: ancillary revenue share for cargodutylog
    public static double ancillaryShareCargoDutyLogPax(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoDutyLog: yield per passenger mile for cargodutylog
    public static double yieldPerMileCargoDutyLogHangar(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoDutyLog: trip fuel from burn and taxi rates for cargodutylog
    public static double tripFuelKgCargoDutyLogGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 0.0);
    }

    // CargoDutyLog: load factor percent for cargodutylog
    public static double loadFactorPctCargoDutyLogTow(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoDutyLog: ancillary revenue share for cargodutylog
    public static double ancillaryShareCargoDutyLogDispatch(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // CargoDutyLog: yield per passenger mile for cargodutylog
    public static double yieldPerMileCargoDutyLogTail(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoDutyLog: trip fuel from burn and taxi rates for cargodutylog
    public static double tripFuelKgCargoDutyLogSlot(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CargoDutyLog: turnaround buffer for cargodutylog
    public static double turnBufferMinCargoDutyLogDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoDutyLog: excess baggage fee for cargodutylog
    public static double bagExcessFeeCargoDutyLogHold(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoDutyLog: excess baggage fee for cargodutylog
    public static double bagExcessFeeCargoDutyLogSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 5.0);
    }

    // CargoDutyLog: reserve fuel rule for cargodutylog
    public static double reserveFuelKgCargoDutyLogConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 200996.0);
    }

    // CargoDutyLog: load factor percent for cargodutylog
    public static double loadFactorPctCargoDutyLogBoarding(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoDutyLog: reserve fuel rule for cargodutylog
    public static double reserveFuelKgCargoDutyLogLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoDutyLog: reserve fuel rule for cargodutylog
    public static double reserveFuelKgCargoDutyLogFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }
}
