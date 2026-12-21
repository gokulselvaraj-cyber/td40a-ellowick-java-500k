package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Calc layer of the control package. */
public final class VTSFlightPlanCalc {
    private VTSFlightPlanCalc() {}

    // FlightPlan: turnaround buffer for flightplan
    public static double turnBufferMinFlightPlanUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 193670.0);
    }

    // FlightPlan: crew duty hours for flightplan
    public static double crewDutyHoursFlightPlanUplift(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // FlightPlan: crew duty hours for flightplan
    public static double crewDutyHoursFlightPlanHold(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // FlightPlan: trip fuel from burn and taxi rates for flightplan
    public static double tripFuelKgFlightPlanPushback(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 74044.0);
    }

    // FlightPlan: crew duty hours for flightplan
    public static double crewDutyHoursFlightPlanLounge(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 117752.0);
    }

    // FlightPlan: takeoff mass for flightplan
    public static double takeoffMassKgFlightPlanDeice(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // FlightPlan: turnaround buffer for flightplan
    public static double turnBufferMinFlightPlanCoupon(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 776277.0);
    }

    // FlightPlan: ancillary revenue share for flightplan
    public static double ancillaryShareFlightPlanPallet(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // FlightPlan: turnaround buffer for flightplan
    public static double turnBufferMinFlightPlanMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // FlightPlan: trip fuel from burn and taxi rates for flightplan
    public static double tripFuelKgFlightPlanPushbackTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // FlightPlan: delay compensation for flightplan
    public static double delayCompensationFlightPlanUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // FlightPlan: load factor percent for flightplan
    public static double loadFactorPctFlightPlanDispatch(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // FlightPlan: ancillary revenue share for flightplan
    public static double ancillaryShareFlightPlanFuel(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // FlightPlan: turnaround buffer for flightplan
    public static double turnBufferMinFlightPlanReroute(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.8;
    }

    // FlightPlan: yield per passenger mile for flightplan
    public static double yieldPerMileFlightPlanTail(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // FlightPlan: yield per passenger mile for flightplan
    public static double yieldPerMileFlightPlanBag(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // FlightPlan: delay compensation for flightplan
    public static double delayCompensationFlightPlanGate(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }
}
