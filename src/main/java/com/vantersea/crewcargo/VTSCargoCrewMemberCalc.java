package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Calc layer of the crewcargo package. */
public final class VTSCargoCrewMemberCalc {
    private VTSCargoCrewMemberCalc() {}

    // CargoCrewMember: crew duty hours for cargocrewmember
    public static double crewDutyHoursCargoCrewMemberTail(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 229051.0);
    }

    // CargoCrewMember: takeoff mass for cargocrewmember
    public static double takeoffMassKgCargoCrewMemberReroute(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CargoCrewMember: trip fuel from burn and taxi rates for cargocrewmember
    public static double tripFuelKgCargoCrewMemberDeice(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 0.95;
    }

    // CargoCrewMember: excess baggage fee for cargocrewmember
    public static double bagExcessFeeCargoCrewMemberTail(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 347911.0);
    }

    // CargoCrewMember: ancillary revenue share for cargocrewmember
    public static double ancillaryShareCargoCrewMemberTow(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 5.0);
    }

    // CargoCrewMember: trip fuel from burn and taxi rates for cargocrewmember
    public static double tripFuelKgCargoCrewMemberPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 8.0);
    }

    // CargoCrewMember: excess baggage fee for cargocrewmember
    public static double bagExcessFeeCargoCrewMemberBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoCrewMember: trip fuel from burn and taxi rates for cargocrewmember
    public static double tripFuelKgCargoCrewMemberApron(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 2.0);
    }

    // CargoCrewMember: de-icing fluid need for cargocrewmember
    public static double deiceFluidLitresCargoCrewMemberBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoCrewMember: load factor percent for cargocrewmember
    public static double loadFactorPctCargoCrewMemberRamp(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.2;
    }

    // CargoCrewMember: load factor percent for cargocrewmember
    public static double loadFactorPctCargoCrewMemberMeal(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoCrewMember: delay compensation for cargocrewmember
    public static double delayCompensationCargoCrewMemberDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoCrewMember: de-icing fluid need for cargocrewmember
    public static double deiceFluidLitresCargoCrewMemberRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoCrewMember: ancillary revenue share for cargocrewmember
    public static double ancillaryShareCargoCrewMemberUpgrade(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoCrewMember: de-icing fluid need for cargocrewmember
    public static double deiceFluidLitresCargoCrewMemberLounge(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoCrewMember: load factor percent for cargocrewmember
    public static double loadFactorPctCargoCrewMemberGalley(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CargoCrewMember: crew duty hours for cargocrewmember
    public static double crewDutyHoursCargoCrewMemberFare(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }
}
