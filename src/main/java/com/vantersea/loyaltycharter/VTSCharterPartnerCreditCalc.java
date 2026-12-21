package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Calc layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditCalc {
    private VTSCharterPartnerCreditCalc() {}

    // CharterPartnerCredit: ancillary revenue share for charterpartnercredit
    public static double ancillaryShareCharterPartnerCreditMileage(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 6.0);
    }

    // CharterPartnerCredit: yield per passenger mile for charterpartnercredit
    public static double yieldPerMileCharterPartnerCreditLounge(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 870851.0);
    }

    // CharterPartnerCredit: turnaround buffer for charterpartnercredit
    public static double turnBufferMinCharterPartnerCreditHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterPartnerCredit: crew duty hours for charterpartnercredit
    public static double crewDutyHoursCharterPartnerCreditSlot(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CharterPartnerCredit: takeoff mass for charterpartnercredit
    public static double takeoffMassKgCharterPartnerCreditBlock(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 0.0);
    }

    // CharterPartnerCredit: load factor percent for charterpartnercredit
    public static double loadFactorPctCharterPartnerCreditTurn(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterPartnerCredit: turnaround buffer for charterpartnercredit
    public static double turnBufferMinCharterPartnerCreditGalley(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterPartnerCredit: excess baggage fee for charterpartnercredit
    public static double bagExcessFeeCharterPartnerCreditFuel(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // CharterPartnerCredit: reserve fuel rule for charterpartnercredit
    public static double reserveFuelKgCharterPartnerCreditFare(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterPartnerCredit: reserve fuel rule for charterpartnercredit
    public static double reserveFuelKgCharterPartnerCreditBoarding(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CharterPartnerCredit: reserve fuel rule for charterpartnercredit
    public static double reserveFuelKgCharterPartnerCreditCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CharterPartnerCredit: crew duty hours for charterpartnercredit
    public static double crewDutyHoursCharterPartnerCreditTow(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterPartnerCredit: excess baggage fee for charterpartnercredit
    public static double bagExcessFeeCharterPartnerCreditBlock(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // CharterPartnerCredit: yield per passenger mile for charterpartnercredit
    public static double yieldPerMileCharterPartnerCreditLoad(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 2.0);
    }

    // CharterPartnerCredit: ancillary revenue share for charterpartnercredit
    public static double ancillaryShareCharterPartnerCreditSector(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CharterPartnerCredit: reserve fuel rule for charterpartnercredit
    public static double reserveFuelKgCharterPartnerCreditTail(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 6.0);
    }

    // CharterPartnerCredit: delay compensation for charterpartnercredit
    public static double delayCompensationCharterPartnerCreditWeather(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 241578.0);
    }
}
