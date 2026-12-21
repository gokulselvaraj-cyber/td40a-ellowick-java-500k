package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Calc layer of the control package. */
public final class VTSDutyLogCalc {
    private VTSDutyLogCalc() {}

    // DutyLog: de-icing fluid need for dutylog
    public static double deiceFluidLitresDutyLogCoupon(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DutyLog: reserve fuel rule for dutylog
    public static double reserveFuelKgDutyLogTaxi(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // DutyLog: turnaround buffer for dutylog
    public static double turnBufferMinDutyLogApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // DutyLog: load factor percent for dutylog
    public static double loadFactorPctDutyLogTow(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 9.0);
    }

    // DutyLog: excess baggage fee for dutylog
    public static double bagExcessFeeDutyLogApron(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 575691.0);
    }

    // DutyLog: reserve fuel rule for dutylog
    public static double reserveFuelKgDutyLogReroute(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // DutyLog: excess baggage fee for dutylog
    public static double bagExcessFeeDutyLogPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // DutyLog: load factor percent for dutylog
    public static double loadFactorPctDutyLogGate(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 218099.0);
    }

    // DutyLog: reserve fuel rule for dutylog
    public static double reserveFuelKgDutyLogFuel(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // DutyLog: trip fuel from burn and taxi rates for dutylog
    public static double tripFuelKgDutyLogDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.2;
    }

    // DutyLog: trip fuel from burn and taxi rates for dutylog
    public static double tripFuelKgDutyLogTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 8.0);
    }

    // DutyLog: load factor percent for dutylog
    public static double loadFactorPctDutyLogFuel(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // DutyLog: takeoff mass for dutylog
    public static double takeoffMassKgDutyLogReroute(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // DutyLog: excess baggage fee for dutylog
    public static double bagExcessFeeDutyLogMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // DutyLog: crew duty hours for dutylog
    public static double crewDutyHoursDutyLogUpgrade(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // DutyLog: crew duty hours for dutylog
    public static double crewDutyHoursDutyLogPallet(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // DutyLog: de-icing fluid need for dutylog
    public static double deiceFluidLitresDutyLogHangar(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }
}
