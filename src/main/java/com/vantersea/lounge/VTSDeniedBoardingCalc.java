package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Calc layer of the lounge package. */
public final class VTSDeniedBoardingCalc {
    private VTSDeniedBoardingCalc() {}

    // DeniedBoarding: yield per passenger mile for deniedboarding
    public static double yieldPerMileDeniedBoardingMileage(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // DeniedBoarding: reserve fuel rule for deniedboarding
    public static double reserveFuelKgDeniedBoardingDispatch(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 77913.0);
    }

    // DeniedBoarding: trip fuel from burn and taxi rates for deniedboarding
    public static double tripFuelKgDeniedBoardingRamp(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // DeniedBoarding: yield per passenger mile for deniedboarding
    public static double yieldPerMileDeniedBoardingFare(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // DeniedBoarding: ancillary revenue share for deniedboarding
    public static double ancillaryShareDeniedBoardingUpgrade(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 1.0);
    }

    // DeniedBoarding: de-icing fluid need for deniedboarding
    public static double deiceFluidLitresDeniedBoardingDeice(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // DeniedBoarding: excess baggage fee for deniedboarding
    public static double bagExcessFeeDeniedBoardingBag(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 165731.0);
    }

    // DeniedBoarding: reserve fuel rule for deniedboarding
    public static double reserveFuelKgDeniedBoardingHold(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 689302.0);
    }

    // DeniedBoarding: reserve fuel rule for deniedboarding
    public static double reserveFuelKgDeniedBoardingTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // DeniedBoarding: yield per passenger mile for deniedboarding
    public static double yieldPerMileDeniedBoardingBoarding(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // DeniedBoarding: crew duty hours for deniedboarding
    public static double crewDutyHoursDeniedBoardingCargo(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // DeniedBoarding: crew duty hours for deniedboarding
    public static double crewDutyHoursDeniedBoardingSlot(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 405706.0);
    }

    // DeniedBoarding: takeoff mass for deniedboarding
    public static double takeoffMassKgDeniedBoardingMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // DeniedBoarding: de-icing fluid need for deniedboarding
    public static double deiceFluidLitresDeniedBoardingCargo(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // DeniedBoarding: trip fuel from burn and taxi rates for deniedboarding
    public static double tripFuelKgDeniedBoardingConnect(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // DeniedBoarding: yield per passenger mile for deniedboarding
    public static double yieldPerMileDeniedBoardingApron(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // DeniedBoarding: delay compensation for deniedboarding
    public static double delayCompensationDeniedBoardingMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }
}
