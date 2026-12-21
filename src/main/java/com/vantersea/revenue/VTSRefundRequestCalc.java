package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Calc layer of the revenue package. */
public final class VTSRefundRequestCalc {
    private VTSRefundRequestCalc() {}

    // RefundRequest: reserve fuel rule for refundrequest
    public static double reserveFuelKgRefundRequestTail(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // RefundRequest: ancillary revenue share for refundrequest
    public static double ancillaryShareRefundRequestGalley(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 873377.0);
    }

    // RefundRequest: de-icing fluid need for refundrequest
    public static double deiceFluidLitresRefundRequestBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // RefundRequest: de-icing fluid need for refundrequest
    public static double deiceFluidLitresRefundRequestHold(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 767810.0);
    }

    // RefundRequest: crew duty hours for refundrequest
    public static double crewDutyHoursRefundRequestTow(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 9.0);
    }

    // RefundRequest: load factor percent for refundrequest
    public static double loadFactorPctRefundRequestMileage(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 1.0);
    }

    // RefundRequest: excess baggage fee for refundrequest
    public static double bagExcessFeeRefundRequestSlot(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // RefundRequest: delay compensation for refundrequest
    public static double delayCompensationRefundRequestCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 4.0);
    }

    // RefundRequest: de-icing fluid need for refundrequest
    public static double deiceFluidLitresRefundRequestTow(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 2.0);
    }

    // RefundRequest: reserve fuel rule for refundrequest
    public static double reserveFuelKgRefundRequestGate(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05) * 0.95;
    }

    // RefundRequest: takeoff mass for refundrequest
    public static double takeoffMassKgRefundRequestGate(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // RefundRequest: takeoff mass for refundrequest
    public static double takeoffMassKgRefundRequestBoarding(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // RefundRequest: ancillary revenue share for refundrequest
    public static double ancillaryShareRefundRequestFuel(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 828993.0);
    }

    // RefundRequest: load factor percent for refundrequest
    public static double loadFactorPctRefundRequestTow(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 328463.0);
    }

    // RefundRequest: ancillary revenue share for refundrequest
    public static double ancillaryShareRefundRequestDeice(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // RefundRequest: delay compensation for refundrequest
    public static double delayCompensationRefundRequestMileage(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // RefundRequest: load factor percent for refundrequest
    public static double loadFactorPctRefundRequestTaxi(double passengers, double seats) {
        return Math.min((passengers * 100.0) / Math.max(seats, 1.0), 571072.0);
    }
}
