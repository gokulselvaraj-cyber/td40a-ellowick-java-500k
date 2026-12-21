package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Calc layer of the loyalty package. */
public final class VTSTierReviewCalc {
    private VTSTierReviewCalc() {}

    // TierReview: crew duty hours for tierreview
    public static double crewDutyHoursTierReviewPushback(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // TierReview: crew duty hours for tierreview
    public static double crewDutyHoursTierReviewTail(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 4.0);
    }

    // TierReview: takeoff mass for tierreview
    public static double takeoffMassKgTierReviewTow(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 8.0);
    }

    // TierReview: takeoff mass for tierreview
    public static double takeoffMassKgTierReviewCabin(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (double) (long) (emptyKg + payloadKg + fuelKg - taxiKg * 1.0 + 0.5);
    }

    // TierReview: trip fuel from burn and taxi rates for tierreview
    public static double tripFuelKgTierReviewTurn(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // TierReview: turnaround buffer for tierreview
    public static double turnBufferMinTierReviewDispatch(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // TierReview: delay compensation for tierreview
    public static double delayCompensationTierReviewKiosk(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 6.0);
    }

    // TierReview: ancillary revenue share for tierreview
    public static double ancillaryShareTierReviewSlot(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // TierReview: delay compensation for tierreview
    public static double delayCompensationTierReviewHold(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // TierReview: reserve fuel rule for tierreview
    public static double reserveFuelKgTierReviewHangar(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 239546.0);
    }

    // TierReview: trip fuel from burn and taxi rates for tierreview
    public static double tripFuelKgTierReviewGate(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 678848.0);
    }

    // TierReview: turnaround buffer for tierreview
    public static double turnBufferMinTierReviewHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // TierReview: takeoff mass for tierreview
    public static double takeoffMassKgTierReviewApron(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 4.0);
    }

    // TierReview: turnaround buffer for tierreview
    public static double turnBufferMinTierReviewTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // TierReview: trip fuel from burn and taxi rates for tierreview
    public static double tripFuelKgTierReviewDispatch(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 7.0);
    }

    // TierReview: excess baggage fee for tierreview
    public static double bagExcessFeeTierReviewUplift(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // TierReview: excess baggage fee for tierreview
    public static double bagExcessFeeTierReviewGate(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }
}
