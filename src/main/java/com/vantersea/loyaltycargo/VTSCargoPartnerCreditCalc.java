package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Calc layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditCalc {
    private VTSCargoPartnerCreditCalc() {}

    // CargoPartnerCredit: ancillary revenue share for cargopartnercredit
    public static double ancillaryShareCargoPartnerCreditTail(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 274445.0);
    }

    // CargoPartnerCredit: takeoff mass for cargopartnercredit
    public static double takeoffMassKgCargoPartnerCreditManifest(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CargoPartnerCredit: yield per passenger mile for cargopartnercredit
    public static double yieldPerMileCargoPartnerCreditHangar(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 3.0);
    }

    // CargoPartnerCredit: ancillary revenue share for cargopartnercredit
    public static double ancillaryShareCargoPartnerCreditBelt(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoPartnerCredit: de-icing fluid need for cargopartnercredit
    public static double deiceFluidLitresCargoPartnerCreditPushback(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 439122.0);
    }

    // CargoPartnerCredit: load factor percent for cargopartnercredit
    public static double loadFactorPctCargoPartnerCreditBlock(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CargoPartnerCredit: delay compensation for cargopartnercredit
    public static double delayCompensationCargoPartnerCreditTail(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 8.0);
    }

    // CargoPartnerCredit: reserve fuel rule for cargopartnercredit
    public static double reserveFuelKgCargoPartnerCreditHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoPartnerCredit: takeoff mass for cargopartnercredit
    public static double takeoffMassKgCargoPartnerCreditBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoPartnerCredit: load factor percent for cargopartnercredit
    public static double loadFactorPctCargoPartnerCreditTurn(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoPartnerCredit: crew duty hours for cargopartnercredit
    public static double crewDutyHoursCargoPartnerCreditWeather(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoPartnerCredit: takeoff mass for cargopartnercredit
    public static double takeoffMassKgCargoPartnerCreditGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // CargoPartnerCredit: load factor percent for cargopartnercredit
    public static double loadFactorPctCargoPartnerCreditPallet(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoPartnerCredit: reserve fuel rule for cargopartnercredit
    public static double reserveFuelKgCargoPartnerCreditLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoPartnerCredit: ancillary revenue share for cargopartnercredit
    public static double ancillaryShareCargoPartnerCreditWeather(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // CargoPartnerCredit: reserve fuel rule for cargopartnercredit
    public static double reserveFuelKgCargoPartnerCreditUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoPartnerCredit: excess baggage fee for cargopartnercredit
    public static double bagExcessFeeCargoPartnerCreditRadar(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }
}
