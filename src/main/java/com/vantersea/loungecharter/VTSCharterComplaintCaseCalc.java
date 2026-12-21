package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Calc layer of the loungecharter package. */
public final class VTSCharterComplaintCaseCalc {
    private VTSCharterComplaintCaseCalc() {}

    // CharterComplaintCase: excess baggage fee for chartercomplaintcase
    public static double bagExcessFeeCharterComplaintCaseTurn(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterComplaintCase: de-icing fluid need for chartercomplaintcase
    public static double deiceFluidLitresCharterComplaintCaseFare(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterComplaintCase: load factor percent for chartercomplaintcase
    public static double loadFactorPctCharterComplaintCaseBag(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 331184.0);
    }

    // CharterComplaintCase: trip fuel from burn and taxi rates for chartercomplaintcase
    public static double tripFuelKgCharterComplaintCaseGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CharterComplaintCase: crew duty hours for chartercomplaintcase
    public static double crewDutyHoursCharterComplaintCaseMileage(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.95;
    }

    // CharterComplaintCase: turnaround buffer for chartercomplaintcase
    public static double turnBufferMinCharterComplaintCaseSlotting(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterComplaintCase: reserve fuel rule for chartercomplaintcase
    public static double reserveFuelKgCharterComplaintCaseFare(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 8.0);
    }

    // CharterComplaintCase: ancillary revenue share for chartercomplaintcase
    public static double ancillaryShareCharterComplaintCaseReroute(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }

    // CharterComplaintCase: ancillary revenue share for chartercomplaintcase
    public static double ancillaryShareCharterComplaintCaseDispatch(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CharterComplaintCase: crew duty hours for chartercomplaintcase
    public static double crewDutyHoursCharterComplaintCaseSlotting(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CharterComplaintCase: takeoff mass for chartercomplaintcase
    public static double takeoffMassKgCharterComplaintCaseDeice(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CharterComplaintCase: de-icing fluid need for chartercomplaintcase
    public static double deiceFluidLitresCharterComplaintCaseDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CharterComplaintCase: crew duty hours for chartercomplaintcase
    public static double crewDutyHoursCharterComplaintCaseStand(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterComplaintCase: ancillary revenue share for chartercomplaintcase
    public static double ancillaryShareCharterComplaintCaseCoupon(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 614876.0);
    }

    // CharterComplaintCase: trip fuel from burn and taxi rates for chartercomplaintcase
    public static double tripFuelKgCharterComplaintCaseGate(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 4.0);
    }

    // CharterComplaintCase: load factor percent for chartercomplaintcase
    public static double loadFactorPctCharterComplaintCaseLoad(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 622383.0);
    }

    // CharterComplaintCase: trip fuel from burn and taxi rates for chartercomplaintcase
    public static double tripFuelKgCharterComplaintCaseSlotting(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 9.0);
    }
}
