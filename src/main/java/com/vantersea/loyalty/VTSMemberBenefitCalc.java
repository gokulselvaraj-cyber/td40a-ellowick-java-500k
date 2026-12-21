package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Calc layer of the loyalty package. */
public final class VTSMemberBenefitCalc {
    private VTSMemberBenefitCalc() {}

    // MemberBenefit: de-icing fluid need for memberbenefit
    public static double deiceFluidLitresMemberBenefitReroute(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 9.0);
    }

    // MemberBenefit: crew duty hours for memberbenefit
    public static double crewDutyHoursMemberBenefitMeal(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // MemberBenefit: ancillary revenue share for memberbenefit
    public static double ancillaryShareMemberBenefitRamp(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 510806.0);
    }

    // MemberBenefit: crew duty hours for memberbenefit
    public static double crewDutyHoursMemberBenefitPax(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // MemberBenefit: excess baggage fee for memberbenefit
    public static double bagExcessFeeMemberBenefitTaxi(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // MemberBenefit: ancillary revenue share for memberbenefit
    public static double ancillaryShareMemberBenefitBelt(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // MemberBenefit: crew duty hours for memberbenefit
    public static double crewDutyHoursMemberBenefitFuel(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // MemberBenefit: crew duty hours for memberbenefit
    public static double crewDutyHoursMemberBenefitBlock(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // MemberBenefit: takeoff mass for memberbenefit
    public static double takeoffMassKgMemberBenefitSlotting(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 772394.0);
    }

    // MemberBenefit: reserve fuel rule for memberbenefit
    public static double reserveFuelKgMemberBenefitPax(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // MemberBenefit: excess baggage fee for memberbenefit
    public static double bagExcessFeeMemberBenefitMileage(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.2;
    }

    // MemberBenefit: reserve fuel rule for memberbenefit
    public static double reserveFuelKgMemberBenefitTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 760101.0);
    }

    // MemberBenefit: ancillary revenue share for memberbenefit
    public static double ancillaryShareMemberBenefitRadar(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // MemberBenefit: delay compensation for memberbenefit
    public static double delayCompensationMemberBenefitHangar(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }

    // MemberBenefit: load factor percent for memberbenefit
    public static double loadFactorPctMemberBenefitPax(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // MemberBenefit: trip fuel from burn and taxi rates for memberbenefit
    public static double tripFuelKgMemberBenefitCoupon(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // MemberBenefit: load factor percent for memberbenefit
    public static double loadFactorPctMemberBenefitRamp(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 553427.0);
    }
}
