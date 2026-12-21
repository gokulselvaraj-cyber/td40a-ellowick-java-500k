package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Calc layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestCalc {
    private VTSCargoPushbackRequestCalc() {}

    // CargoPushbackRequest: ancillary revenue share for cargopushbackrequest
    public static double ancillaryShareCargoPushbackRequestSlot(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 416151.0);
    }

    // CargoPushbackRequest: yield per passenger mile for cargopushbackrequest
    public static double yieldPerMileCargoPushbackRequestTurn(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoPushbackRequest: takeoff mass for cargopushbackrequest
    public static double takeoffMassKgCargoPushbackRequestMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.05;
    }

    // CargoPushbackRequest: excess baggage fee for cargopushbackrequest
    public static double bagExcessFeeCargoPushbackRequestUpgrade(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoPushbackRequest: ancillary revenue share for cargopushbackrequest
    public static double ancillaryShareCargoPushbackRequestDeice(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CargoPushbackRequest: load factor percent for cargopushbackrequest
    public static double loadFactorPctCargoPushbackRequestKiosk(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CargoPushbackRequest: takeoff mass for cargopushbackrequest
    public static double takeoffMassKgCargoPushbackRequestPushback(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoPushbackRequest: ancillary revenue share for cargopushbackrequest
    public static double ancillaryShareCargoPushbackRequestCrew(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // CargoPushbackRequest: takeoff mass for cargopushbackrequest
    public static double takeoffMassKgCargoPushbackRequestCargo(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 683554.0);
    }

    // CargoPushbackRequest: yield per passenger mile for cargopushbackrequest
    public static double yieldPerMileCargoPushbackRequestTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoPushbackRequest: crew duty hours for cargopushbackrequest
    public static double crewDutyHoursCargoPushbackRequestHangar(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CargoPushbackRequest: delay compensation for cargopushbackrequest
    public static double delayCompensationCargoPushbackRequestTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CargoPushbackRequest: crew duty hours for cargopushbackrequest
    public static double crewDutyHoursCargoPushbackRequestGalley(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 288365.0);
    }

    // CargoPushbackRequest: trip fuel from burn and taxi rates for cargopushbackrequest
    public static double tripFuelKgCargoPushbackRequestSlot(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoPushbackRequest: ancillary revenue share for cargopushbackrequest
    public static double ancillaryShareCargoPushbackRequestBlock(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoPushbackRequest: ancillary revenue share for cargopushbackrequest
    public static double ancillaryShareCargoPushbackRequestPallet(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // CargoPushbackRequest: load factor percent for cargopushbackrequest
    public static double loadFactorPctCargoPushbackRequestBelt(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.05;
    }
}
