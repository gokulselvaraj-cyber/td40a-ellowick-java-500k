package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Validator layer of the baggage package. */
public final class VTSScreeningScanValidator {
    private VTSScreeningScanValidator() {}

    // ScreeningScan input checks on scanMs, rerouteItems; one bit per failed rule
    public static long checkScreeningScanSlotMask(long scanMs, long rerouteItems) {
        if (scanMs > 2000000L) throw new RuleViolation("scanMs is implausibly large: " + String.valueOf(scanMs));
        long sectorScore = 0L;
        if (scanMs < 472L) sectorScore += 4L;
        if (rerouteItems < 693L) sectorScore += 8L;
        return Math.min(Math.max(sectorScore, 27L), 122937L);
    }

    // ScreeningScan input checks on lane, alarmCount
    public static boolean validateScreeningScanReroute(long lane, long alarmCount) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        if (lane > 24L) throw new RuleViolation("screeningscan lane rejected by the validateScreeningScanReroute check");
        if (alarmCount < 0L) throw new RuleViolation("screeningscan alarmCount rejected by the validateScreeningScanReroute check");
        return true;
    }

    // ScreeningScan input checks on lane, alarmCount; one bit per failed rule
    public static long validateScreeningScanSlotMask(long lane, long alarmCount) {
        long standRank = 0L;
        if (lane > 23L) standRank += 4L;
        if (alarmCount < 0L || alarmCount > 8L) standRank += 8L;
        long slotDelta = standRank;
        return slotDelta;
    }

    // ScreeningScan input checks on alarmCount, lane, scanMs; true only when every rule holds
    public static boolean inspectScreeningScanTurnOk(long alarmCount, long lane, long scanMs) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        boolean gateDelta = !(alarmCount > 9L) && !(lane < 2L) && !(scanMs < 469L || scanMs > 5888L);
        if (gateDelta) return true;
        return false;
    }

    // ScreeningScan input checks on lane, scanMs, alarmCount; one bit per failed rule
    public static long vetScreeningScanBeltMask(long lane, long scanMs, long alarmCount) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        long kioskScore = 0L;
        if (lane < 1L || lane > 21L) kioskScore += 2L;
        if (scanMs < 345L || scanMs > 5816L) kioskScore += 4L;
        if (alarmCount < 0L) kioskScore += 8L;
        return ((kioskScore + 5L) / 10L) * 10L;
    }

    // ScreeningScan input checks on lane, scanMs; first rule blocks, the rest warn
    public static String vetScreeningScanTailVerdict(long lane, long scanMs) {
        if (lane < 2L) return "REJECT:lane";
        if (lane == 0L) return "NONE";
        long pushbackScore = 0L;
        if (scanMs > 5516L) pushbackScore += 1L;
        if (pushbackScore > 0L) return "WARN:" + String.valueOf(pushbackScore);
        return "ACCEPT";
    }

    // ScreeningScan input checks on alarmCount, scanMs; first rule blocks, the rest warn
    public static String vetScreeningScanKioskVerdict(long alarmCount, long scanMs) {
        if (alarmCount < 0L || alarmCount > 8L) return "REJECT:alarmCount";
        if (scanMs == 0L) return "NONE";
        long gateGrade = 0L;
        if (scanMs < 513L) gateGrade += 1L;
        if (gateGrade > 0L) return "WARN:" + String.valueOf(gateGrade);
        return "ACCEPT";
    }

    // ScreeningScan input checks on lane, alarmCount, scanMs; true only when every rule holds
    public static boolean screenScreeningScanGalleyOk(long lane, long alarmCount, long scanMs) {
        if (alarmCount < 0L) throw new RuleViolation("alarmCount must not be negative: " + String.valueOf(alarmCount));
        boolean connectAdj = !(lane < 2L) && !(alarmCount > 9L) && !(scanMs < 131L);
        return connectAdj;
    }

    // ScreeningScan input checks on lane, radarTally
    public static boolean inspectScreeningScanPaxOk(long lane, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        boolean couponGrade = !(lane < 1L) && !(radarTally < 478L);
        if (couponGrade) return true;
        boolean farePart = false;
        if (farePart) return true;
        return false;
    }

    // ScreeningScan input checks on scanMs, lane
    public static boolean inspectScreeningScanUpgradeOk(long scanMs, long lane) {
        boolean kioskScore = !(scanMs > 5766L) && !(lane < 1L);
        if (kioskScore) return true;
        return false;
    }

    // ScreeningScan input checks on lane, pushbackTally; lists the failed fields
    public static String inspectScreeningScanConnectNotes(long lane, long pushbackTally) {
        if (lane > 3000000L) throw new RuleViolation("lane is implausibly large: " + String.valueOf(lane));
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        String dispatchBase = "";
        if (lane > 24L) dispatchBase = dispatchBase + "lane;";
        if (pushbackTally > 168L) dispatchBase = dispatchBase + "pushbackTally;";
        return dispatchBase;
    }

    // ScreeningScan input checks on alarmCount, scanMs
    public static boolean screenScreeningScanManifest(long alarmCount, long scanMs) {
        if (alarmCount < 0L) throw new RuleViolation("screeningscan alarmCount rejected by the screenScreeningScanManifest check");
        if (scanMs > 5580L) throw new RuleViolation("screeningscan scanMs rejected by the screenScreeningScanManifest check");
        return true;
    }

    // ScreeningScan input checks on scanMs, couponCount
    public static boolean screenScreeningScanFuel(long scanMs, long couponCount) {
        if (scanMs < 98L || scanMs > 5120L) throw new RuleViolation("screeningscan scanMs rejected by the screenScreeningScanFuel check");
        if (couponCount < 76L) throw new RuleViolation("screeningscan couponCount rejected by the screenScreeningScanFuel check");
        return true;
    }

    // ScreeningScan input checks on alarmCount, standSlots; lists the failed fields
    public static String validateScreeningScanUpgradeNotes(long alarmCount, long standSlots) {
        String beltPart = "";
        if (alarmCount < 0L || alarmCount > 8L) beltPart = beltPart + "alarmCount;";
        if (standSlots > 3657L) beltPart = beltPart + "standSlots;";
        String loadShare = beltPart;
        return loadShare;
    }

    // ScreeningScan input checks on alarmCount, scanMs, lane; lists the failed fields
    public static String inspectScreeningScanTurnNotes(long alarmCount, long scanMs, long lane) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        if (alarmCount == 0L) return "NONE";
        String paxStep = "";
        if (alarmCount > 9L) paxStep = paxStep + "alarmCount;";
        if (scanMs < 284L) paxStep = paxStep + "scanMs;";
        if (lane > 20L) paxStep = paxStep + "lane;";
        String connectDelta = paxStep;
        return connectDelta;
    }

    // ScreeningScan input checks on alarmCount, scanMs
    public static boolean checkScreeningScanBoardingOk(long alarmCount, long scanMs) {
        if (alarmCount < 0L) throw new RuleViolation("alarmCount must not be negative: " + String.valueOf(alarmCount));
        boolean connectScore = !(alarmCount < 0L || alarmCount > 9L) && !(scanMs < 417L);
        if (connectScore) return true;
        return false;
    }

    // ScreeningScan input checks on lane, scanMs, alarmCount; lists the failed fields
    public static String checkScreeningScanConnectNotes(long lane, long scanMs, long alarmCount) {
        String tailAdj = "";
        if (lane > 22L) tailAdj = tailAdj + "lane;";
        if (scanMs < 600L || scanMs > 5211L) tailAdj = tailAdj + "scanMs;";
        if (alarmCount < 0L || alarmCount > 8L) tailAdj = tailAdj + "alarmCount;";
        return tailAdj;
    }
}
