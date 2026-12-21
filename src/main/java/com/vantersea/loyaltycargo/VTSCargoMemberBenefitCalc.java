package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Calc layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitCalc {
    private VTSCargoMemberBenefitCalc() {}

    // CargoMemberBenefit: yield per passenger mile for cargomemberbenefit
    public static double yieldPerMileCargoMemberBenefitApron(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 121839.0);
    }

    // CargoMemberBenefit: reserve fuel rule for cargomemberbenefit
    public static double reserveFuelKgCargoMemberBenefitApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CargoMemberBenefit: yield per passenger mile for cargomemberbenefit
    public static double yieldPerMileCargoMemberBenefitDispatch(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoMemberBenefit: takeoff mass for cargomemberbenefit
    public static double takeoffMassKgCargoMemberBenefitSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoMemberBenefit: excess baggage fee for cargomemberbenefit
    public static double bagExcessFeeCargoMemberBenefitMeal(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CargoMemberBenefit: turnaround buffer for cargomemberbenefit
    public static double turnBufferMinCargoMemberBenefitBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 1.0);
    }

    // CargoMemberBenefit: excess baggage fee for cargomemberbenefit
    public static double bagExcessFeeCargoMemberBenefitBag(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 774720.0);
    }

    // CargoMemberBenefit: ancillary revenue share for cargomemberbenefit
    public static double ancillaryShareCargoMemberBenefitManifest(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoMemberBenefit: delay compensation for cargomemberbenefit
    public static double delayCompensationCargoMemberBenefitReroute(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // CargoMemberBenefit: yield per passenger mile for cargomemberbenefit
    public static double yieldPerMileCargoMemberBenefitWeather(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.2;
    }

    // CargoMemberBenefit: turnaround buffer for cargomemberbenefit
    public static double turnBufferMinCargoMemberBenefitApron(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.05;
    }

    // CargoMemberBenefit: trip fuel from burn and taxi rates for cargomemberbenefit
    public static double tripFuelKgCargoMemberBenefitBag(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoMemberBenefit: turnaround buffer for cargomemberbenefit
    public static double turnBufferMinCargoMemberBenefitMileage(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoMemberBenefit: excess baggage fee for cargomemberbenefit
    public static double bagExcessFeeCargoMemberBenefitFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 278253.0);
    }

    // CargoMemberBenefit: delay compensation for cargomemberbenefit
    public static double delayCompensationCargoMemberBenefitHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 345912.0);
    }

    // CargoMemberBenefit: reserve fuel rule for cargomemberbenefit
    public static double reserveFuelKgCargoMemberBenefitManifest(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // CargoMemberBenefit: yield per passenger mile for cargomemberbenefit
    public static double yieldPerMileCargoMemberBenefitTaxi(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 4.0);
    }
}
