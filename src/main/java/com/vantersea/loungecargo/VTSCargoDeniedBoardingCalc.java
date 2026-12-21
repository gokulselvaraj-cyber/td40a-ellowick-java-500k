package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Calc layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingCalc {
    private VTSCargoDeniedBoardingCalc() {}

    // CargoDeniedBoarding: trip fuel from burn and taxi rates for cargodeniedboarding
    public static double tripFuelKgCargoDeniedBoardingUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // CargoDeniedBoarding: yield per passenger mile for cargodeniedboarding
    public static double yieldPerMileCargoDeniedBoardingTow(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoDeniedBoarding: excess baggage fee for cargodeniedboarding
    public static double bagExcessFeeCargoDeniedBoardingGalley(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CargoDeniedBoarding: turnaround buffer for cargodeniedboarding
    public static double turnBufferMinCargoDeniedBoardingGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoDeniedBoarding: reserve fuel rule for cargodeniedboarding
    public static double reserveFuelKgCargoDeniedBoardingBag(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 9.0);
    }

    // CargoDeniedBoarding: de-icing fluid need for cargodeniedboarding
    public static double deiceFluidLitresCargoDeniedBoardingLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoDeniedBoarding: reserve fuel rule for cargodeniedboarding
    public static double reserveFuelKgCargoDeniedBoardingKiosk(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoDeniedBoarding: de-icing fluid need for cargodeniedboarding
    public static double deiceFluidLitresCargoDeniedBoardingGate(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 551171.0);
    }

    // CargoDeniedBoarding: takeoff mass for cargodeniedboarding
    public static double takeoffMassKgCargoDeniedBoardingCabin(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CargoDeniedBoarding: de-icing fluid need for cargodeniedboarding
    public static double deiceFluidLitresCargoDeniedBoardingGateBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoDeniedBoarding: yield per passenger mile for cargodeniedboarding
    public static double yieldPerMileCargoDeniedBoardingTail(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.8;
    }

    // CargoDeniedBoarding: load factor percent for cargodeniedboarding
    public static double loadFactorPctCargoDeniedBoardingCargo(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 769551.0);
    }

    // CargoDeniedBoarding: de-icing fluid need for cargodeniedboarding
    public static double deiceFluidLitresCargoDeniedBoardingTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoDeniedBoarding: yield per passenger mile for cargodeniedboarding
    public static double yieldPerMileCargoDeniedBoardingGate(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoDeniedBoarding: load factor percent for cargodeniedboarding
    public static double loadFactorPctCargoDeniedBoardingMeal(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 613988.0);
    }

    // CargoDeniedBoarding: ancillary revenue share for cargodeniedboarding
    public static double ancillaryShareCargoDeniedBoardingHold(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CargoDeniedBoarding: yield per passenger mile for cargodeniedboarding
    public static double yieldPerMileCargoDeniedBoardingReroute(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }
}
