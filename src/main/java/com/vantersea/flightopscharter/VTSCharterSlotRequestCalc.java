package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Calc layer of the flightopscharter package. */
public final class VTSCharterSlotRequestCalc {
    private VTSCharterSlotRequestCalc() {}

    // CharterSlotRequest: crew duty hours for charterslotrequest
    public static double crewDutyHoursCharterSlotRequestUpgrade(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterSlotRequest: de-icing fluid need for charterslotrequest
    public static double deiceFluidLitresCharterSlotRequestPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CharterSlotRequest: takeoff mass for charterslotrequest
    public static double takeoffMassKgCharterSlotRequestDispatch(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 1.0);
    }

    // CharterSlotRequest: excess baggage fee for charterslotrequest
    public static double bagExcessFeeCharterSlotRequestPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterSlotRequest: reserve fuel rule for charterslotrequest
    public static double reserveFuelKgCharterSlotRequestDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CharterSlotRequest: reserve fuel rule for charterslotrequest
    public static double reserveFuelKgCharterSlotRequestCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterSlotRequest: turnaround buffer for charterslotrequest
    public static double turnBufferMinCharterSlotRequestApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 0.0);
    }

    // CharterSlotRequest: crew duty hours for charterslotrequest
    public static double crewDutyHoursCharterSlotRequestHold(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 8.0);
    }

    // CharterSlotRequest: turnaround buffer for charterslotrequest
    public static double turnBufferMinCharterSlotRequestSector(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterSlotRequest: yield per passenger mile for charterslotrequest
    public static double yieldPerMileCharterSlotRequestRamp(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterSlotRequest: yield per passenger mile for charterslotrequest
    public static double yieldPerMileCharterSlotRequestGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }

    // CharterSlotRequest: ancillary revenue share for charterslotrequest
    public static double ancillaryShareCharterSlotRequestStand(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterSlotRequest: delay compensation for charterslotrequest
    public static double delayCompensationCharterSlotRequestUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterSlotRequest: reserve fuel rule for charterslotrequest
    public static double reserveFuelKgCharterSlotRequestDispatchSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterSlotRequest: excess baggage fee for charterslotrequest
    public static double bagExcessFeeCharterSlotRequestGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 107782.0);
    }

    // CharterSlotRequest: reserve fuel rule for charterslotrequest
    public static double reserveFuelKgCharterSlotRequestConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterSlotRequest: trip fuel from burn and taxi rates for charterslotrequest
    public static double tripFuelKgCharterSlotRequestConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }
}
