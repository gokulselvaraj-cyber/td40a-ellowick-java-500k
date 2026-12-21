package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Calc layer of the ticketingcharter package. */
public final class VTSCharterGroupContractCalc {
    private VTSCharterGroupContractCalc() {}

    // CharterGroupContract: trip fuel from burn and taxi rates for chartergroupcontract
    public static double tripFuelKgCharterGroupContractTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterGroupContract: reserve fuel rule for chartergroupcontract
    public static double reserveFuelKgCharterGroupContractBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 1.05;
    }

    // CharterGroupContract: excess baggage fee for chartergroupcontract
    public static double bagExcessFeeCharterGroupContractWeather(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterGroupContract: turnaround buffer for chartergroupcontract
    public static double turnBufferMinCharterGroupContractUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterGroupContract: load factor percent for chartergroupcontract
    public static double loadFactorPctCharterGroupContractBlock(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 818874.0);
    }

    // CharterGroupContract: load factor percent for chartergroupcontract
    public static double loadFactorPctCharterGroupContractDeice(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterGroupContract: takeoff mass for chartergroupcontract
    public static double takeoffMassKgCharterGroupContractGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CharterGroupContract: load factor percent for chartergroupcontract
    public static double loadFactorPctCharterGroupContractTail(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 8.0);
    }

    // CharterGroupContract: load factor percent for chartergroupcontract
    public static double loadFactorPctCharterGroupContractHold(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // CharterGroupContract: excess baggage fee for chartergroupcontract
    public static double bagExcessFeeCharterGroupContractDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterGroupContract: load factor percent for chartergroupcontract
    public static double loadFactorPctCharterGroupContractLounge(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterGroupContract: ancillary revenue share for chartergroupcontract
    public static double ancillaryShareCharterGroupContractDispatch(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterGroupContract: turnaround buffer for chartergroupcontract
    public static double turnBufferMinCharterGroupContractFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterGroupContract: excess baggage fee for chartergroupcontract
    public static double bagExcessFeeCharterGroupContractPallet(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 2.0);
    }

    // CharterGroupContract: trip fuel from burn and taxi rates for chartergroupcontract
    public static double tripFuelKgCharterGroupContractTaxi(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.8;
    }

    // CharterGroupContract: trip fuel from burn and taxi rates for chartergroupcontract
    public static double tripFuelKgCharterGroupContractMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CharterGroupContract: excess baggage fee for chartergroupcontract
    public static double bagExcessFeeCharterGroupContractTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }
}
