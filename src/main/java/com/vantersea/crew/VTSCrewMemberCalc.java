package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember Calc layer of the crew package. */
public final class VTSCrewMemberCalc {
    private VTSCrewMemberCalc() {}

    // CrewMember: trip fuel from burn and taxi rates for crewmember
    public static double tripFuelKgCrewMemberDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CrewMember: trip fuel from burn and taxi rates for crewmember
    public static double tripFuelKgCrewMemberDispatchMeal(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CrewMember: yield per passenger mile for crewmember
    public static double yieldPerMileCrewMemberBag(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CrewMember: reserve fuel rule for crewmember
    public static double reserveFuelKgCrewMemberBlock(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CrewMember: crew duty hours for crewmember
    public static double crewDutyHoursCrewMemberBelt(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CrewMember: crew duty hours for crewmember
    public static double crewDutyHoursCrewMemberPax(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 630625.0);
    }

    // CrewMember: excess baggage fee for crewmember
    public static double bagExcessFeeCrewMemberRamp(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CrewMember: delay compensation for crewmember
    public static double delayCompensationCrewMemberFuel(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // CrewMember: delay compensation for crewmember
    public static double delayCompensationCrewMemberCargo(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 573773.0);
    }

    // CrewMember: trip fuel from burn and taxi rates for crewmember
    public static double tripFuelKgCrewMemberHangar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CrewMember: delay compensation for crewmember
    public static double delayCompensationCrewMemberCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 107277.0);
    }

    // CrewMember: crew duty hours for crewmember
    public static double crewDutyHoursCrewMemberTail(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CrewMember: takeoff mass for crewmember
    public static double takeoffMassKgCrewMemberCoupon(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 6.0);
    }

    // CrewMember: crew duty hours for crewmember
    public static double crewDutyHoursCrewMemberCabin(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CrewMember: crew duty hours for crewmember
    public static double crewDutyHoursCrewMemberTaxi(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CrewMember: turnaround buffer for crewmember
    public static double turnBufferMinCrewMemberBag(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 148981.0);
    }

    // CrewMember: takeoff mass for crewmember
    public static double takeoffMassKgCrewMemberCargo(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }
}
