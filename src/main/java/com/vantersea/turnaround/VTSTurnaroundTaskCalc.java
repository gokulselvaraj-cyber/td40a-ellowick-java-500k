package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Calc layer of the turnaround package. */
public final class VTSTurnaroundTaskCalc {
    private VTSTurnaroundTaskCalc() {}

    // TurnaroundTask: delay compensation for turnaroundtask
    public static double delayCompensationTurnaroundTaskTurn(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // TurnaroundTask: turnaround buffer for turnaroundtask
    public static double turnBufferMinTurnaroundTaskBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 4.0);
    }

    // TurnaroundTask: reserve fuel rule for turnaroundtask
    public static double reserveFuelKgTurnaroundTaskPax(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // TurnaroundTask: reserve fuel rule for turnaroundtask
    public static double reserveFuelKgTurnaroundTaskBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 558577.0);
    }

    // TurnaroundTask: takeoff mass for turnaroundtask
    public static double takeoffMassKgTurnaroundTaskFare(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // TurnaroundTask: takeoff mass for turnaroundtask
    public static double takeoffMassKgTurnaroundTaskMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // TurnaroundTask: ancillary revenue share for turnaroundtask
    public static double ancillaryShareTurnaroundTaskSlotting(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // TurnaroundTask: takeoff mass for turnaroundtask
    public static double takeoffMassKgTurnaroundTaskRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 297861.0);
    }

    // TurnaroundTask: delay compensation for turnaroundtask
    public static double delayCompensationTurnaroundTaskCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // TurnaroundTask: trip fuel from burn and taxi rates for turnaroundtask
    public static double tripFuelKgTurnaroundTaskTail(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // TurnaroundTask: excess baggage fee for turnaroundtask
    public static double bagExcessFeeTurnaroundTaskReroute(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // TurnaroundTask: trip fuel from burn and taxi rates for turnaroundtask
    public static double tripFuelKgTurnaroundTaskSector(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // TurnaroundTask: turnaround buffer for turnaroundtask
    public static double turnBufferMinTurnaroundTaskDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // TurnaroundTask: takeoff mass for turnaroundtask
    public static double takeoffMassKgTurnaroundTaskUplift(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }

    // TurnaroundTask: crew duty hours for turnaroundtask
    public static double crewDutyHoursTurnaroundTaskApron(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // TurnaroundTask: crew duty hours for turnaroundtask
    public static double crewDutyHoursTurnaroundTaskReroute(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // TurnaroundTask: crew duty hours for turnaroundtask
    public static double crewDutyHoursTurnaroundTaskUplift(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 894367.0);
    }
}
