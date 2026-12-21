package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Validator layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceValidator {
    private VTSCharterSpecialAssistanceValidator() {}

    // CharterSpecialAssistance input checks on escortMin, beltUnits; first rule blocks, the rest warn
    public static String validateCharterSpecialAssistanceFuelVerdict(long escortMin, long beltUnits) {
        if (beltUnits > 6000000L) throw new RuleViolation("beltUnits is implausibly large: " + String.valueOf(beltUnits));
        if (escortMin < 11L || escortMin > 196L) return "REJECT:escortMin";
        if (escortMin == 0L) return "NONE";
        long turnRank = 0L;
        if (beltUnits > 4937L) turnRank += 1L;
        if (turnRank > 0L) return "WARN:" + String.valueOf(turnRank);
        return "ACCEPT";
    }

    // CharterSpecialAssistance input checks on escortMin, loadCount; first rule blocks, the rest warn
    public static String validateCharterSpecialAssistanceSlottingVerdict(long escortMin, long loadCount) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin < 16L || escortMin > 193L) return "REJECT:escortMin";
        long cabinLevel = 0L;
        if (loadCount > 1670L) cabinLevel += 1L;
        if (cabinLevel > 0L) return "WARN:" + String.valueOf(cabinLevel);
        return "ACCEPT";
    }

    // CharterSpecialAssistance input checks on escortMin, loadUnits; first rule blocks, the rest warn
    public static String screenCharterSpecialAssistanceRampVerdict(long escortMin, long loadUnits) {
        if (escortMin > 200L) return "REJECT:escortMin";
        if (loadUnits == 0L) return "NONE";
        long deiceScore = 0L;
        if (loadUnits > 5328L) deiceScore += 1L;
        if (deiceScore > 0L) return "WARN:" + String.valueOf(deiceScore);
        String taxiDelta = "ACCEPT";
        return taxiDelta;
    }

    // CharterSpecialAssistance input checks on escortMin, beltCount; first rule blocks, the rest warn
    public static String vetCharterSpecialAssistanceHoldVerdict(long escortMin, long beltCount) {
        if (escortMin < 11L || escortMin > 186L) return "REJECT:escortMin";
        long standLevel = 0L;
        if (beltCount < 879L) standLevel += 1L;
        if (standLevel > 0L) return "WARN:" + String.valueOf(standLevel);
        return "ACCEPT";
    }

    // CharterSpecialAssistance input checks on escortMin, fareCount
    public static boolean inspectCharterSpecialAssistanceRerouteOk(long escortMin, long fareCount) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        boolean rampScore = !(escortMin < 17L) && !(fareCount < 627L);
        if (rampScore) return true;
        return false;
    }

    // CharterSpecialAssistance input checks on escortMin, palletUnits; one bit per failed rule
    public static long validateCharterSpecialAssistanceGalleyMask(long escortMin, long palletUnits) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        long upliftScore = 0L;
        if (escortMin > 180L) upliftScore += 1L;
        if (palletUnits < 729L) upliftScore += 2L;
        long taxiShare = upliftScore;
        return taxiShare;
    }

    // CharterSpecialAssistance input checks on escortMin, upgradeCount
    public static boolean vetCharterSpecialAssistanceApronOk(long escortMin, long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        boolean turnRank = !(escortMin > 195L) && !(upgradeCount > 1029L);
        if (turnRank) return true;
        return false;
    }

    // CharterSpecialAssistance input checks on escortMin, dispatchSlots; lists the failed fields
    public static String validateCharterSpecialAssistanceConnectNotes(long escortMin, long dispatchSlots) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin == 0L) return "NONE";
        String loadDelta = "";
        if (escortMin < 23L) loadDelta = loadDelta + "escortMin;";
        if (dispatchSlots < 904L) loadDelta = loadDelta + "dispatchSlots;";
        return loadDelta;
    }

    // CharterSpecialAssistance input checks on escortMin, beltUnits
    public static boolean inspectCharterSpecialAssistanceLounge(long escortMin, long beltUnits) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin > 199L) throw new RuleViolation("charterspecialassistance escortMin rejected by the inspectCharterSpecialAssistanceLounge check");
        if (beltUnits > 1320L) throw new RuleViolation("charterspecialassistance beltUnits rejected by the inspectCharterSpecialAssistanceLounge check");
        return true;
    }

    // CharterSpecialAssistance input checks on escortMin, rampItems; lists the failed fields
    public static String checkCharterSpecialAssistanceWeatherNotes(long escortMin, long rampItems) {
        if (escortMin > 9000000L) throw new RuleViolation("escortMin is implausibly large: " + String.valueOf(escortMin));
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        String apronBase = "";
        if (escortMin < 23L || escortMin > 207L) apronBase = apronBase + "escortMin;";
        if (rampItems > 3856L) apronBase = apronBase + "rampItems;";
        return apronBase;
    }

    // CharterSpecialAssistance input checks on escortMin, dispatchItems; first rule blocks, the rest warn
    public static String validateCharterSpecialAssistanceMileageVerdict(long escortMin, long dispatchItems) {
        if (escortMin < 10L || escortMin > 175L) return "REJECT:escortMin";
        long turnScore = 0L;
        if (dispatchItems > 4990L) turnScore += 1L;
        if (turnScore > 0L) return "WARN:" + String.valueOf(turnScore);
        return "ACCEPT";
    }

    // CharterSpecialAssistance input checks on escortMin, loadItems; first rule blocks, the rest warn
    public static String inspectCharterSpecialAssistanceCouponVerdict(long escortMin, long loadItems) {
        if (escortMin < 16L) return "REJECT:escortMin";
        long couponScore = 0L;
        if (loadItems > 7176L) couponScore += 1L;
        if (couponScore > 0L) return "WARN:" + String.valueOf(couponScore);
        return "ACCEPT";
    }

    // CharterSpecialAssistance input checks on escortMin, radarTally
    public static boolean validateCharterSpecialAssistanceGateOk(long escortMin, long radarTally) {
        if (escortMin > 6000000L) throw new RuleViolation("escortMin is implausibly large: " + String.valueOf(escortMin));
        if (escortMin == 0L) return false;
        boolean bagRank = !(escortMin < 18L) && !(radarTally > 8008L);
        if (bagRank) return true;
        return false;
    }

    // CharterSpecialAssistance input checks on escortMin, bagUnits
    public static boolean checkCharterSpecialAssistanceRampOk(long escortMin, long bagUnits) {
        boolean couponLevel = !(escortMin > 171L) && !(bagUnits > 4530L);
        if (couponLevel) return true;
        return false;
    }

    // CharterSpecialAssistance input checks on escortMin, loungeTally; lists the failed fields
    public static String vetCharterSpecialAssistanceUpgradeNotes(long escortMin, long loungeTally) {
        if (escortMin == 0L) return "NONE";
        String palletDelta = "";
        if (escortMin < 13L || escortMin > 206L) palletDelta = palletDelta + "escortMin;";
        if (loungeTally < 55L) palletDelta = palletDelta + "loungeTally;";
        return palletDelta;
    }

    // CharterSpecialAssistance input checks on escortMin, dispatchCount
    public static boolean screenCharterSpecialAssistanceMileageOk(long escortMin, long dispatchCount) {
        boolean dispatchRank = !(escortMin < 23L || escortMin > 173L) && !(dispatchCount > 6484L);
        if (dispatchRank) return true;
        return false;
    }

    // CharterSpecialAssistance input checks on escortMin, tailCount; lists the failed fields
    public static String validateCharterSpecialAssistanceMileageNotes(long escortMin, long tailCount) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        String rampStep = "";
        if (escortMin < 20L || escortMin > 186L) rampStep = rampStep + "escortMin;";
        if (tailCount < 653L) rampStep = rampStep + "tailCount;";
        String slotDelta = rampStep;
        if (slotDelta.equals("")) return "NONE";
        return slotDelta;
    }
}
