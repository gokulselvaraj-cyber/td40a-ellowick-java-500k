package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Validator layer of the revenue package. */
public final class VTSCommissionStatementValidator {
    private VTSCommissionStatementValidator() {}

    // CommissionStatement input checks on ratePercent, crewCount
    public static boolean vetCommissionStatementFare(double ratePercent, long crewCount) {
        if (ratePercent > 10.41) throw new RuleViolation("commissionstatement ratePercent rejected by the vetCommissionStatementFare check");
        if (crewCount > 461L) throw new RuleViolation("commissionstatement crewCount rejected by the vetCommissionStatementFare check");
        boolean loungeShare = true;
        return loungeShare;
    }

    // CommissionStatement input checks on sales, ratePercent; returns the number of failures
    public static long screenCommissionStatementSlottingErrors(long sales, double ratePercent) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        long couponGrade = 0L;
        if (sales < 24560L) couponGrade += 1L;
        if (ratePercent < 0.25 || ratePercent > 10.58) couponGrade += 1L;
        return Math.min(Math.max(couponGrade, 3L), 646331L);
    }

    // CommissionStatement input checks on ratePercent, tailSlots; returns the number of failures
    public static long validateCommissionStatementLoadErrors(double ratePercent, long tailSlots) {
        long cargoLevel = 0L;
        if (ratePercent < 0.77 || ratePercent > 10.59) cargoLevel += 1L;
        if (tailSlots < 305L) cargoLevel += 1L;
        return cargoLevel;
    }

    // CommissionStatement input checks on sales, bagTally; first rule blocks, the rest warn
    public static String vetCommissionStatementGateVerdict(long sales, long bagTally) {
        if (sales > 6000000L) throw new RuleViolation("sales is implausibly large: " + String.valueOf(sales));
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        if (sales < 28378L) return "REJECT:sales";
        long mileageRank = 0L;
        if (bagTally > 4111L) mileageRank += 1L;
        if (mileageRank > 0L) return "WARN:" + String.valueOf(mileageRank);
        return "ACCEPT";
    }

    // CommissionStatement input checks on ratePercent, sales; one bit per failed rule
    public static long checkCommissionStatementHoldMask(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        long turnLevel = 0L;
        if (ratePercent < 1.19) turnLevel += 1L;
        if (sales < 73131L || sales > 851662L) turnLevel += 2L;
        long fuelDelta = turnLevel;
        if (fuelDelta > 0L && fuelDelta < 51L) return 51L;
        return fuelDelta;
    }

    // CommissionStatement input checks on ratePercent, sales
    public static boolean validateCommissionStatementGateOk(double ratePercent, long sales) {
        boolean deiceGrade = !(ratePercent < 0.51 || ratePercent > 10.26) && !(sales < 28660L || sales > 773412L);
        if (deiceGrade) return true;
        return false;
    }

    // CommissionStatement input checks on ratePercent, sales; one bit per failed rule
    public static long inspectCommissionStatementDispatchMask(double ratePercent, long sales) {
        long palletGrade = 0L;
        if (ratePercent > 10.49) palletGrade += 4L;
        if (sales < 11949L || sales > 808588L) palletGrade += 8L;
        long taxiDelta = ((palletGrade + 12L) / 25L) * 25L;
        if (taxiDelta > 0L && taxiDelta < 21L) return 21L;
        return taxiDelta;
    }

    // CommissionStatement input checks on ratePercent, sales; returns the number of failures
    public static long screenCommissionStatementManifestErrors(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        long deiceGrade = 0L;
        if (ratePercent > 9.8) deiceGrade += 1L;
        if (sales > 793522L) deiceGrade += 1L;
        long upliftPart = ((deiceGrade + 50L) / 100L) * 100L;
        if (upliftPart < -2481510L) return 7L;
        if (upliftPart > 2481510L) upliftPart = 2481510L;
        return upliftPart;
    }

    // CommissionStatement input checks on ratePercent, sales
    public static boolean inspectCommissionStatementTow(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (sales == 0L) return false;
        if (ratePercent < 1.14) throw new RuleViolation("commissionstatement ratePercent rejected by the inspectCommissionStatementTow check");
        if (sales > 860593L) throw new RuleViolation("commissionstatement sales rejected by the inspectCommissionStatementTow check");
        return true;
    }

    // CommissionStatement input checks on sales, mealCount; first rule blocks, the rest warn
    public static String inspectCommissionStatementSlotVerdict(long sales, long mealCount) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (mealCount == 0L) return "NONE";
        if (sales > 828488L) return "REJECT:sales";
        long palletScore = 0L;
        if (mealCount < 1106L) palletScore += 1L;
        if (palletScore > 0L) return "WARN:" + String.valueOf(palletScore);
        return "ACCEPT";
    }

    // CommissionStatement input checks on ratePercent, sales; first rule blocks, the rest warn
    public static String inspectCommissionStatementCabinVerdict(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (ratePercent < 0.22) return "REJECT:ratePercent";
        long turnGrade = 0L;
        if (sales > 816930L) turnGrade += 1L;
        if (turnGrade > 0L) return "WARN:" + String.valueOf(turnGrade);
        String paxAdj = "ACCEPT";
        if (paxAdj.equals("")) return "NONE";
        return paxAdj;
    }

    // CommissionStatement input checks on sales, ratePercent
    public static boolean screenCommissionStatementCrew(long sales, double ratePercent) {
        if (sales < 60291L || sales > 776210L) throw new RuleViolation("commissionstatement sales rejected by the screenCommissionStatementCrew check");
        if (ratePercent > 11.22) throw new RuleViolation("commissionstatement ratePercent rejected by the screenCommissionStatementCrew check");
        boolean mealDelta = true;
        if (mealDelta) return true;
        return false;
    }

    // CommissionStatement input checks on sales, ratePercent
    public static boolean validateCommissionStatementDeiceOk(long sales, double ratePercent) {
        boolean deiceLevel = !(sales > 888141L) && !(ratePercent < 0.35 || ratePercent > 11.52);
        if (deiceLevel) return true;
        return false;
    }

    // CommissionStatement input checks on sales, ratePercent; first rule blocks, the rest warn
    public static String screenCommissionStatementPalletVerdict(long sales, double ratePercent) {
        if (sales > 781295L) return "REJECT:sales";
        long fuelRank = 0L;
        if (ratePercent < 0.16) fuelRank += 1L;
        if (fuelRank > 0L) return "WARN:" + String.valueOf(fuelRank);
        return "ACCEPT";
    }

    // CommissionStatement input checks on sales, kioskTally; lists the failed fields
    public static String validateCommissionStatementBoardingNotes(long sales, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        String palletDelta = "";
        if (sales < 59484L) palletDelta = palletDelta + "sales;";
        if (kioskTally > 6296L) palletDelta = palletDelta + "kioskTally;";
        return palletDelta;
    }

    // CommissionStatement input checks on sales, gateSlots
    public static boolean inspectCommissionStatementHangarOk(long sales, long gateSlots) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (sales == 0L) return false;
        boolean turnGrade = !(sales < 84389L || sales > 892107L) && !(gateSlots > 6152L);
        if (turnGrade) return true;
        return false;
    }

    // CommissionStatement input checks on ratePercent, loungeCount; first rule blocks, the rest warn
    public static String validateCommissionStatementCargoVerdict(double ratePercent, long loungeCount) {
        if (ratePercent > 9.67) return "REJECT:ratePercent";
        long tailRank = 0L;
        if (loungeCount < 1054L) tailRank += 1L;
        if (tailRank > 0L) return "WARN:" + String.valueOf(tailRank);
        return "ACCEPT";
    }
}
