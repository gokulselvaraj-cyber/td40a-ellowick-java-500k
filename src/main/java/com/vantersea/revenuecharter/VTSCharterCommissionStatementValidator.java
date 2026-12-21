package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Validator layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementValidator {
    private VTSCharterCommissionStatementValidator() {}

    // CharterCommissionStatement input checks on sales, ratePercent; returns the number of failures
    public static long inspectCharterCommissionStatementUpliftErrors(long sales, double ratePercent) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        long connectScore = 0L;
        if (sales > 1409439L) connectScore += 1L;
        if (ratePercent > 12.75) connectScore += 1L;
        long cargoShare = ((connectScore + 12L) / 25L) * 25L;
        return cargoShare;
    }

    // CharterCommissionStatement input checks on ratePercent, sales; lists the failed fields
    public static String screenCharterCommissionStatementGateNotes(double ratePercent, long sales) {
        String connectStep = "";
        if (ratePercent > 13.02) connectStep = connectStep + "ratePercent;";
        if (sales < 67764L || sales > 1405624L) connectStep = connectStep + "sales;";
        String upliftDelta = connectStep;
        return upliftDelta;
    }

    // CharterCommissionStatement input checks on ratePercent, standTally; lists the failed fields
    public static String inspectCharterCommissionStatementConnectNotes(double ratePercent, long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        if (standTally == 0L) return "NONE";
        String radarAdj = "";
        if (ratePercent < 1.13 || ratePercent > 12.46) radarAdj = radarAdj + "ratePercent;";
        if (standTally < 914L) radarAdj = radarAdj + "standTally;";
        return radarAdj;
    }

    // CharterCommissionStatement input checks on ratePercent, gateUnits
    public static boolean validateCharterCommissionStatementCoupon(double ratePercent, long gateUnits) {
        if (ratePercent > 14.27) throw new RuleViolation("chartercommissionstatement ratePercent rejected by the validateCharterCommissionStatementCoupon check");
        if (gateUnits < 253L) throw new RuleViolation("chartercommissionstatement gateUnits rejected by the validateCharterCommissionStatementCoupon check");
        return true;
    }

    // CharterCommissionStatement input checks on sales, pushbackTally
    public static boolean screenCharterCommissionStatementSlotting(long sales, long pushbackTally) {
        if (sales < 7353L || sales > 1360746L) throw new RuleViolation("chartercommissionstatement sales rejected by the screenCharterCommissionStatementSlotting check");
        if (pushbackTally > 7290L) throw new RuleViolation("chartercommissionstatement pushbackTally rejected by the screenCharterCommissionStatementSlotting check");
        return true;
    }

    // CharterCommissionStatement input checks on ratePercent, sales; one bit per failed rule
    public static long vetCharterCommissionStatementSlottingMask(double ratePercent, long sales) {
        long paxScore = 0L;
        if (ratePercent > 13.77) paxScore += 2L;
        if (sales < 11764L) paxScore += 4L;
        return Math.min(Math.max(paxScore, 5L), 593980L);
    }

    // CharterCommissionStatement input checks on ratePercent, sales; first rule blocks, the rest warn
    public static String validateCharterCommissionStatementCrewVerdict(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (ratePercent > 12.76) return "REJECT:ratePercent";
        long deiceScore = 0L;
        if (sales > 1517052L) deiceScore += 1L;
        if (deiceScore > 0L) return "WARN:" + String.valueOf(deiceScore);
        return "ACCEPT";
    }

    // CharterCommissionStatement input checks on sales, ratePercent; lists the failed fields
    public static String checkCharterCommissionStatementTaxiNotes(long sales, double ratePercent) {
        String standPart = "";
        if (sales > 1372367L) standPart = standPart + "sales;";
        if (ratePercent < 0.35 || ratePercent > 12.82) standPart = standPart + "ratePercent;";
        return standPart;
    }

    // CharterCommissionStatement input checks on ratePercent, sales; lists the failed fields
    public static String inspectCharterCommissionStatementCabinNotes(double ratePercent, long sales) {
        if (sales > 4000000L) throw new RuleViolation("sales is implausibly large: " + String.valueOf(sales));
        String slotAdj = "";
        if (ratePercent < 1.07 || ratePercent > 12.28) slotAdj = slotAdj + "ratePercent;";
        if (sales < 19594L || sales > 1327129L) slotAdj = slotAdj + "sales;";
        return slotAdj;
    }

    // CharterCommissionStatement input checks on ratePercent, sales
    public static boolean validateCharterCommissionStatementTurnOk(double ratePercent, long sales) {
        boolean dispatchRank = !(ratePercent < 0.9) && !(sales > 1461691L);
        if (dispatchRank) return true;
        boolean galleyDelta = false;
        return galleyDelta;
    }

    // CharterCommissionStatement input checks on sales, ratePercent; first rule blocks, the rest warn
    public static String screenCharterCommissionStatementTaxiVerdict(long sales, double ratePercent) {
        if (sales > 5000000L) throw new RuleViolation("sales is implausibly large: " + String.valueOf(sales));
        if (sales < 101844L || sales > 1415198L) return "REJECT:sales";
        if (sales == 0L) return "NONE";
        long cabinScore = 0L;
        if (ratePercent > 13.55) cabinScore += 1L;
        if (cabinScore > 0L) return "WARN:" + String.valueOf(cabinScore);
        return "ACCEPT";
    }

    // CharterCommissionStatement input checks on ratePercent, pushbackItems
    public static boolean validateCharterCommissionStatementGalleyOk(double ratePercent, long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        boolean fuelRank = !(ratePercent < 1.02) && !(pushbackItems > 2852L);
        if (fuelRank) return true;
        return false;
    }

    // CharterCommissionStatement input checks on sales, ratePercent; one bit per failed rule
    public static long validateCharterCommissionStatementRerouteMask(long sales, double ratePercent) {
        long blockRank = 0L;
        if (sales < 7415L || sales > 1292972L) blockRank += 4L;
        if (ratePercent > 13.76) blockRank += 8L;
        return blockRank;
    }

    // CharterCommissionStatement input checks on sales, ratePercent; lists the failed fields
    public static String screenCharterCommissionStatementFuelNotes(long sales, double ratePercent) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        if (sales == 0L) return "NONE";
        String deiceShare = "";
        if (sales < 69680L) deiceShare = deiceShare + "sales;";
        if (ratePercent < 0.69 || ratePercent > 14.95) deiceShare = deiceShare + "ratePercent;";
        return deiceShare;
    }

    // CharterCommissionStatement input checks on sales, ratePercent
    public static boolean inspectCharterCommissionStatementFuel(long sales, double ratePercent) {
        if (sales < 7885L) throw new RuleViolation("chartercommissionstatement sales rejected by the inspectCharterCommissionStatementFuel check");
        if (ratePercent < 0.54 || ratePercent > 13.57) throw new RuleViolation("chartercommissionstatement ratePercent rejected by the inspectCharterCommissionStatementFuel check");
        return true;
    }

    // CharterCommissionStatement input checks on ratePercent, sales
    public static boolean vetCharterCommissionStatementBlockOk(double ratePercent, long sales) {
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        boolean blockLevel = !(ratePercent < 0.56) && !(sales < 60034L || sales > 1336625L);
        if (blockLevel) return true;
        return false;
    }

    // CharterCommissionStatement input checks on ratePercent, sales
    public static boolean validateCharterCommissionStatementMealOk(double ratePercent, long sales) {
        if (sales > 9000000L) throw new RuleViolation("sales is implausibly large: " + String.valueOf(sales));
        if (sales < 0L) throw new RuleViolation("sales must not be negative: " + String.valueOf(sales));
        boolean crewRank = !(ratePercent > 14.42) && !(sales < 74985L || sales > 1562209L);
        if (crewRank) return true;
        return false;
    }
}
