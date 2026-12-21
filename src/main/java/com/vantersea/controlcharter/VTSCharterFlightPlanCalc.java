package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan Calc layer of the controlcharter package. */
public final class VTSCharterFlightPlanCalc {
    private VTSCharterFlightPlanCalc() {}

    // CharterFlightPlan: load factor percent for charterflightplan
    public static double loadFactorPctCharterFlightPlanConnect(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 4.0);
    }

    // CharterFlightPlan: reserve fuel rule for charterflightplan
    public static double reserveFuelKgCharterFlightPlanSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CharterFlightPlan: yield per passenger mile for charterflightplan
    public static double yieldPerMileCharterFlightPlanWeather(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 853387.0);
    }

    // CharterFlightPlan: load factor percent for charterflightplan
    public static double loadFactorPctCharterFlightPlanTurn(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterFlightPlan: crew duty hours for charterflightplan
    public static double crewDutyHoursCharterFlightPlanBag(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CharterFlightPlan: takeoff mass for charterflightplan
    public static double takeoffMassKgCharterFlightPlanBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CharterFlightPlan: crew duty hours for charterflightplan
    public static double crewDutyHoursCharterFlightPlanDispatch(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterFlightPlan: turnaround buffer for charterflightplan
    public static double turnBufferMinCharterFlightPlanDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterFlightPlan: crew duty hours for charterflightplan
    public static double crewDutyHoursCharterFlightPlanBagWeather(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterFlightPlan: de-icing fluid need for charterflightplan
    public static double deiceFluidLitresCharterFlightPlanCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CharterFlightPlan: load factor percent for charterflightplan
    public static double loadFactorPctCharterFlightPlanBoarding(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 1.0);
    }

    // CharterFlightPlan: yield per passenger mile for charterflightplan
    public static double yieldPerMileCharterFlightPlanRamp(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 0.0);
    }

    // CharterFlightPlan: load factor percent for charterflightplan
    public static double loadFactorPctCharterFlightPlanCabin(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterFlightPlan: excess baggage fee for charterflightplan
    public static double bagExcessFeeCharterFlightPlanMileage(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CharterFlightPlan: yield per passenger mile for charterflightplan
    public static double yieldPerMileCharterFlightPlanTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterFlightPlan: yield per passenger mile for charterflightplan
    public static double yieldPerMileCharterFlightPlanTurn(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 9.0);
    }

    // CharterFlightPlan: takeoff mass for charterflightplan
    public static double takeoffMassKgCharterFlightPlanPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }
}
