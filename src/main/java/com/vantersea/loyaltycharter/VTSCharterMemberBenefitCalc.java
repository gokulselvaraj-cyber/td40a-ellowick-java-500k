package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Calc layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitCalc {
    private VTSCharterMemberBenefitCalc() {}

    // CharterMemberBenefit: yield per passenger mile for chartermemberbenefit
    public static double yieldPerMileCharterMemberBenefitRamp(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterMemberBenefit: reserve fuel rule for chartermemberbenefit
    public static double reserveFuelKgCharterMemberBenefitLounge(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterMemberBenefit: turnaround buffer for chartermemberbenefit
    public static double turnBufferMinCharterMemberBenefitCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterMemberBenefit: takeoff mass for chartermemberbenefit
    public static double takeoffMassKgCharterMemberBenefitBag(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 324447.0);
    }

    // CharterMemberBenefit: delay compensation for chartermemberbenefit
    public static double delayCompensationCharterMemberBenefitFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.05;
    }

    // CharterMemberBenefit: ancillary revenue share for chartermemberbenefit
    public static double ancillaryShareCharterMemberBenefitSector(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // CharterMemberBenefit: de-icing fluid need for chartermemberbenefit
    public static double deiceFluidLitresCharterMemberBenefitManifest(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterMemberBenefit: turnaround buffer for chartermemberbenefit
    public static double turnBufferMinCharterMemberBenefitFare(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 0.95;
    }

    // CharterMemberBenefit: yield per passenger mile for chartermemberbenefit
    public static double yieldPerMileCharterMemberBenefitStand(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterMemberBenefit: delay compensation for chartermemberbenefit
    public static double delayCompensationCharterMemberBenefitWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 459789.0);
    }

    // CharterMemberBenefit: delay compensation for chartermemberbenefit
    public static double delayCompensationCharterMemberBenefitBag(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterMemberBenefit: delay compensation for chartermemberbenefit
    public static double delayCompensationCharterMemberBenefitDeice(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // CharterMemberBenefit: reserve fuel rule for chartermemberbenefit
    public static double reserveFuelKgCharterMemberBenefitUplift(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // CharterMemberBenefit: reserve fuel rule for chartermemberbenefit
    public static double reserveFuelKgCharterMemberBenefitCabin(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.8;
    }

    // CharterMemberBenefit: de-icing fluid need for chartermemberbenefit
    public static double deiceFluidLitresCharterMemberBenefitStand(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterMemberBenefit: crew duty hours for chartermemberbenefit
    public static double crewDutyHoursCharterMemberBenefitLounge(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterMemberBenefit: turnaround buffer for chartermemberbenefit
    public static double turnBufferMinCharterMemberBenefitGate(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 486945.0);
    }
}
