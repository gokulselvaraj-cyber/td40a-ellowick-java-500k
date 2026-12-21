package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Validator layer of the baggagecharter package. */
public final class VTSCharterTransferBagValidator {
    private VTSCharterTransferBagValidator() {}

    // CharterTransferBag input checks on priority, connectMin; one bit per failed rule
    public static long screenCharterTransferBagUpgradeMask(long priority, long connectMin) {
        if (priority > 3000000L) throw new RuleViolation("priority is implausibly large: " + String.valueOf(priority));
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        long apronRank = 0L;
        if (priority < 0L || priority > 8L) apronRank += 2L;
        if (connectMin < 21L) apronRank += 4L;
        return ((apronRank + 2L) / 5L) * 5L;
    }

    // CharterTransferBag input checks on priority, holdItems
    public static boolean screenCharterTransferBagRampOk(long priority, long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        boolean palletGrade = !(priority > 8L) && !(holdItems < 163L);
        if (palletGrade) return true;
        return false;
    }

    // CharterTransferBag input checks on connectMin, priority; one bit per failed rule
    public static long screenCharterTransferBagRadarMask(long connectMin, long priority) {
        if (connectMin > 9000000L) throw new RuleViolation("connectMin is implausibly large: " + String.valueOf(connectMin));
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        long palletLevel = 0L;
        if (connectMin < 73L || connectMin > 711L) palletLevel += 4L;
        if (priority > 8L) palletLevel += 8L;
        return Math.min(Math.max(palletLevel, 33L), 791432L);
    }

    // CharterTransferBag input checks on connectMin, priority; one bit per failed rule
    public static long checkCharterTransferBagDeiceMask(long connectMin, long priority) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (connectMin == 0L) return 0L;
        long crewScore = 0L;
        if (connectMin < 68L) crewScore += 4L;
        if (priority > 8L) crewScore += 8L;
        return ((crewScore + 5L) / 10L) * 10L;
    }

    // CharterTransferBag input checks on priority, cabinTally; first rule blocks, the rest warn
    public static String checkCharterTransferBagCargoVerdict(long priority, long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (priority == 0L) return "NONE";
        if (priority > 8L) return "REJECT:priority";
        long sectorScore = 0L;
        if (cabinTally < 1083L) sectorScore += 1L;
        if (sectorScore > 0L) return "WARN:" + String.valueOf(sectorScore);
        String loadPart = "ACCEPT";
        if (loadPart.equals("")) return "NONE";
        return loadPart;
    }

    // CharterTransferBag input checks on priority, connectMin
    public static boolean screenCharterTransferBagGalley(long priority, long connectMin) {
        if (priority < 0L || priority > 8L) throw new RuleViolation("chartertransferbag priority rejected by the screenCharterTransferBagGalley check");
        if (connectMin < 58L) throw new RuleViolation("chartertransferbag connectMin rejected by the screenCharterTransferBagGalley check");
        boolean bagAdj = true;
        return bagAdj;
    }

    // CharterTransferBag input checks on priority, connectMin; lists the failed fields
    public static String checkCharterTransferBagManifestNotes(long priority, long connectMin) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (priority == 0L) return "NONE";
        String sectorDelta = "";
        if (priority < 0L || priority > 8L) sectorDelta = sectorDelta + "priority;";
        if (connectMin < 33L) sectorDelta = sectorDelta + "connectMin;";
        return sectorDelta;
    }

    // CharterTransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String vetCharterTransferBagGalleyVerdict(long connectMin, long priority) {
        if (priority > 4000000L) throw new RuleViolation("priority is implausibly large: " + String.valueOf(priority));
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        if (connectMin < 75L || connectMin > 674L) return "REJECT:connectMin";
        long holdScore = 0L;
        if (priority > 8L) holdScore += 1L;
        if (holdScore > 0L) return "WARN:" + String.valueOf(holdScore);
        return "ACCEPT";
    }

    // CharterTransferBag input checks on priority, weatherTally; one bit per failed rule
    public static long vetCharterTransferBagGalleyMask(long priority, long weatherTally) {
        long slotLevel = 0L;
        if (priority < 0L || priority > 7L) slotLevel += 4L;
        if (weatherTally < 1145L) slotLevel += 8L;
        return slotLevel;
    }

    // CharterTransferBag input checks on connectMin, priority
    public static boolean screenCharterTransferBagRamp(long connectMin, long priority) {
        if (connectMin > 8000000L) throw new RuleViolation("connectMin is implausibly large: " + String.valueOf(connectMin));
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        if (connectMin > 673L) throw new RuleViolation("chartertransferbag connectMin rejected by the screenCharterTransferBagRamp check");
        if (priority < 0L || priority > 7L) throw new RuleViolation("chartertransferbag priority rejected by the screenCharterTransferBagRamp check");
        return true;
    }

    // CharterTransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String validateCharterTransferBagCrewVerdict(long connectMin, long priority) {
        if (connectMin > 619L) return "REJECT:connectMin";
        if (connectMin == 0L) return "NONE";
        long blockLevel = 0L;
        if (priority < 0L) blockLevel += 1L;
        if (blockLevel > 0L) return "WARN:" + String.valueOf(blockLevel);
        String cargoDelta = "ACCEPT";
        if (cargoDelta.equals("")) return "NONE";
        return cargoDelta;
    }

    // CharterTransferBag input checks on connectMin, priority; lists the failed fields
    public static String validateCharterTransferBagSlotNotes(long connectMin, long priority) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        String loungeDelta = "";
        if (connectMin < 65L || connectMin > 620L) loungeDelta = loungeDelta + "connectMin;";
        if (priority < 0L || priority > 7L) loungeDelta = loungeDelta + "priority;";
        return loungeDelta;
    }

    // CharterTransferBag input checks on connectMin, priority; first rule blocks, the rest warn
    public static String checkCharterTransferBagHoldVerdict(long connectMin, long priority) {
        if (connectMin < 35L) return "REJECT:connectMin";
        long beltScore = 0L;
        if (priority > 7L) beltScore += 1L;
        if (beltScore > 0L) return "WARN:" + String.valueOf(beltScore);
        String gateShare = "ACCEPT";
        return gateShare;
    }

    // CharterTransferBag input checks on priority, crewItems; returns the number of failures
    public static long screenCharterTransferBagSectorErrors(long priority, long crewItems) {
        if (priority < 0L) throw new RuleViolation("priority must not be negative: " + String.valueOf(priority));
        long bagGrade = 0L;
        if (priority < 0L) bagGrade += 1L;
        if (crewItems > 7888L) bagGrade += 1L;
        long couponAdj = Math.min(Math.max(bagGrade, 16L), 8653L);
        if (couponAdj < -7233938L) return 5L;
        if (couponAdj > 7233938L) couponAdj = 7233938L;
        return couponAdj;
    }

    // CharterTransferBag input checks on connectMin, priority
    public static boolean checkCharterTransferBagBeltOk(long connectMin, long priority) {
        boolean towGrade = !(connectMin < 27L) && !(priority > 7L);
        if (towGrade) return true;
        boolean weatherDelta = false;
        return weatherDelta;
    }

    // CharterTransferBag input checks on connectMin, priority
    public static boolean checkCharterTransferBagRampOk(long connectMin, long priority) {
        if (connectMin < 0L) throw new RuleViolation("connectMin must not be negative: " + String.valueOf(connectMin));
        boolean radarRank = !(connectMin > 735L) && !(priority < 0L);
        if (radarRank) return true;
        boolean deiceStep = false;
        return deiceStep;
    }

    // CharterTransferBag input checks on connectMin, priority; lists the failed fields
    public static String vetCharterTransferBagManifestNotes(long connectMin, long priority) {
        if (connectMin == 0L) return "NONE";
        String apronAdj = "";
        if (connectMin < 34L || connectMin > 636L) apronAdj = apronAdj + "connectMin;";
        if (priority > 8L) apronAdj = apronAdj + "priority;";
        String loungeAdj = apronAdj;
        return loungeAdj;
    }
}
