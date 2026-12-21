package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Calc layer of the flightopscharter package. */
public final class VTSCharterFlightCalc {
    private VTSCharterFlightCalc() {}

    // CharterFlight: de-icing fluid need for charterflight
    public static double deiceFluidLitresCharterFlightCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 78270.0);
    }

    // CharterFlight: turnaround buffer for charterflight
    public static double turnBufferMinCharterFlightApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // CharterFlight: turnaround buffer for charterflight
    public static double turnBufferMinCharterFlightKiosk(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CharterFlight: yield per passenger mile for charterflight
    public static double yieldPerMileCharterFlightMeal(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 3.0);
    }

    // CharterFlight: yield per passenger mile for charterflight
    public static double yieldPerMileCharterFlightFuel(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterFlight: yield per passenger mile for charterflight
    public static double yieldPerMileCharterFlightCabin(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 154132.0);
    }

    // CharterFlight: turnaround buffer for charterflight
    public static double turnBufferMinCharterFlightFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 7.0);
    }

    // CharterFlight: crew duty hours for charterflight
    public static double crewDutyHoursCharterFlightCargo(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 1.0);
    }

    // CharterFlight: de-icing fluid need for charterflight
    public static double deiceFluidLitresCharterFlightRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CharterFlight: ancillary revenue share for charterflight
    public static double ancillaryShareCharterFlightApron(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterFlight: turnaround buffer for charterflight
    public static double turnBufferMinCharterFlightGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterFlight: reserve fuel rule for charterflight
    public static double reserveFuelKgCharterFlightDeice(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 867979.0);
    }

    // CharterFlight: yield per passenger mile for charterflight
    public static double yieldPerMileCharterFlightTaxi(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 444134.0);
    }

    // CharterFlight: takeoff mass for charterflight
    public static double takeoffMassKgCharterFlightKiosk(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterFlight: yield per passenger mile for charterflight
    public static double yieldPerMileCharterFlightReroute(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CharterFlight: load factor percent for charterflight
    public static double loadFactorPctCharterFlightDeice(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterFlight: ancillary revenue share for charterflight
    public static double ancillaryShareCharterFlightFuel(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }
}
