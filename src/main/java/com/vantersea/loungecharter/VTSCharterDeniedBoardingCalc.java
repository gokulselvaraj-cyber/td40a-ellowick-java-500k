package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Calc layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingCalc {
    private VTSCharterDeniedBoardingCalc() {}

    // CharterDeniedBoarding: delay compensation for charterdeniedboarding
    public static double delayCompensationCharterDeniedBoardingCargo(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 5.0);
    }

    // CharterDeniedBoarding: ancillary revenue share for charterdeniedboarding
    public static double ancillaryShareCharterDeniedBoardingBlock(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 7.0);
    }

    // CharterDeniedBoarding: yield per passenger mile for charterdeniedboarding
    public static double yieldPerMileCharterDeniedBoardingRamp(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDeniedBoarding: trip fuel from burn and taxi rates for charterdeniedboarding
    public static double tripFuelKgCharterDeniedBoardingDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterDeniedBoarding: de-icing fluid need for charterdeniedboarding
    public static double deiceFluidLitresCharterDeniedBoardingTail(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 547402.0);
    }

    // CharterDeniedBoarding: crew duty hours for charterdeniedboarding
    public static double crewDutyHoursCharterDeniedBoardingUpgrade(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 108682.0);
    }

    // CharterDeniedBoarding: de-icing fluid need for charterdeniedboarding
    public static double deiceFluidLitresCharterDeniedBoardingGate(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // CharterDeniedBoarding: turnaround buffer for charterdeniedboarding
    public static double turnBufferMinCharterDeniedBoardingPax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterDeniedBoarding: delay compensation for charterdeniedboarding
    public static double delayCompensationCharterDeniedBoardingCrew(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterDeniedBoarding: ancillary revenue share for charterdeniedboarding
    public static double ancillaryShareCharterDeniedBoardingBag(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CharterDeniedBoarding: reserve fuel rule for charterdeniedboarding
    public static double reserveFuelKgCharterDeniedBoardingBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 2.0);
    }

    // CharterDeniedBoarding: takeoff mass for charterdeniedboarding
    public static double takeoffMassKgCharterDeniedBoardingLoad(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 601694.0);
    }

    // CharterDeniedBoarding: trip fuel from burn and taxi rates for charterdeniedboarding
    public static double tripFuelKgCharterDeniedBoardingPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 697807.0);
    }

    // CharterDeniedBoarding: ancillary revenue share for charterdeniedboarding
    public static double ancillaryShareCharterDeniedBoardingTaxi(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterDeniedBoarding: crew duty hours for charterdeniedboarding
    public static double crewDutyHoursCharterDeniedBoardingPushback(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 347683.0);
    }

    // CharterDeniedBoarding: ancillary revenue share for charterdeniedboarding
    public static double ancillaryShareCharterDeniedBoardingRadar(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 0.0);
    }

    // CharterDeniedBoarding: yield per passenger mile for charterdeniedboarding
    public static double yieldPerMileCharterDeniedBoardingTaxi(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 0.95;
    }
}
