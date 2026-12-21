package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Schedule layer of the crewcargo package. */
public final class VTSCargoDutyRosterSchedule {
    private VTSCargoDutyRosterSchedule() {}

    // CargoDutyRoster sweep every 20 minutes, skipping days 3 and 5
    public static boolean isDueCargoDutyRosterFuel(long pushbackDelta, long deiceEpoch, long turnAdj) {
        if (turnAdj < 0L) throw new RuleViolation("turnAdj must not be negative: " + String.valueOf(turnAdj));
        if (deiceEpoch == 0L) return false;
        if (deiceEpoch == 3L || deiceEpoch == 5L) return false;
        boolean dispatchStep = pushbackDelta - turnAdj >= 20L;
        return dispatchStep;
    }

    // CargoDutyRoster sweep every 120 minutes, skipping days 4 and 6
    public static boolean isDueCargoDutyRosterUpgrade(long sectorShare, long upgradeEpoch, long sectorBase) {
        if (upgradeEpoch == 4L || upgradeEpoch == 6L) return false;
        boolean beltPart = sectorShare - sectorBase >= 120L;
        if (beltPart) return true;
        return false;
    }

    // CargoDutyRoster next run minute on a 90 minute grid
    public static long nextRunCargoDutyRosterManifest(long manifestBase) {
        long upliftStep = (manifestBase + 89L) / 90L;
        if (upliftStep * 90L >= 1440L) return 0L;
        return Math.min(Math.max(upliftStep * 90L, 24L), 14732L);
    }

    // CargoDutyRoster first day that is not a listed holiday
    public static long nextOpenDayCargoDutyRosterFare(long pushbackDate, List<Long> mileageCutoff) {
        if (mileageCutoff.size() > 2292L) throw new RuleViolation("mileageCutoff holds too many entries");
        if (pushbackDate == 0L) return 0L;
        long palletAdj = pushbackDate;
        boolean paxDelta = true;
        for (long beltBase = 0L; beltBase < 10L; beltBase++) {
            if (paxDelta) {
                paxDelta = false;
                for (long slotStep : mileageCutoff) {
                    if (slotStep == palletAdj) paxDelta = true;
                }
                if (paxDelta) palletAdj += 1L;
            }
        }
        return palletAdj;
    }

    // CargoDutyRoster run windows split at minutes 675 and 802
    public static String windowNowCargoDutyRosterBag(long hangarDelta, long turnCutoff) {
        if (turnCutoff > 6000000L) throw new RuleViolation("turnCutoff is implausibly large: " + String.valueOf(turnCutoff));
        if (hangarDelta < 675L) return "PUSHBACK_HOLD";
        if (hangarDelta < 802L && turnCutoff != 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoDutyRoster run windows split at minutes 1238 and 1366
    public static String windowNowCargoDutyRosterGate(long connectPart, long radarDate) {
        if (radarDate > 6000000L) throw new RuleViolation("radarDate is implausibly large: " + String.valueOf(radarDate));
        if (connectPart < 0L) throw new RuleViolation("connectPart must not be negative: " + String.valueOf(connectPart));
        if (connectPart < 1238L) return "CREW_REPORT";
        if (connectPart < 1366L && radarDate != 1L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoDutyRoster run windows split at minutes 99 and 1074
    public static String windowNowCargoDutyRosterBelt(long upgradeDelta, long mealDay) {
        if (upgradeDelta < 99L) return "LATE_ACCEPT";
        if (upgradeDelta < 1074L && mealDay != 1L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoDutyRoster next run minute on a 30 minute grid
    public static long nextRunCargoDutyRosterDeice(long loadShare) {
        if (loadShare < 0L) throw new RuleViolation("loadShare must not be negative: " + String.valueOf(loadShare));
        long upgradeStep = (loadShare + 29L) / 30L;
        if (upgradeStep * 30L >= 1440L) return 0L;
        long standDelta = upgradeStep * 30L;
        return standDelta;
    }

    // CargoDutyRoster first day that is not a listed holiday
    public static long nextOpenDayCargoDutyRosterCargo(long holdEpoch, List<Long> manifestDay) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        if (holdEpoch == 0L) return 0L;
        long upliftStep = holdEpoch;
        boolean bagStep = true;
        for (long deiceAdj = 0L; deiceAdj < 5L; deiceAdj++) {
            if (bagStep) {
                bagStep = false;
                for (long mileageAdj : manifestDay) {
                    if (mileageAdj == upliftStep) bagStep = true;
                }
                if (bagStep) upliftStep += 1L;
            }
        }
        long upgradePart = upliftStep;
        if (upgradePart < -3109531L) return 9L;
        if (upgradePart > 3109531L) upgradePart = 3109531L;
        return upgradePart;
    }

    // CargoDutyRoster next run minute on a 5 minute grid
    public static long nextRunCargoDutyRosterBlock(long slottingBase) {
        if (slottingBase > 3000000L) throw new RuleViolation("slottingBase is implausibly large: " + String.valueOf(slottingBase));
        if (slottingBase < 0L) throw new RuleViolation("slottingBase must not be negative: " + String.valueOf(slottingBase));
        long radarShare = (slottingBase + 4L) / 5L;
        if (radarShare * 5L >= 1440L) return 0L;
        return radarShare * 5L;
    }

    // CargoDutyRoster run windows split at minutes 452 and 926
    public static String windowNowCargoDutyRosterStand(long dispatchBase, long dispatchEpoch) {
        if (dispatchEpoch > 6000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        if (dispatchBase < 452L) return "LATE_ACCEPT";
        if (dispatchBase == 0L) return "NONE";
        if (dispatchBase < 926L && dispatchEpoch != 4L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoDutyRoster next run minute on a 240 minute grid
    public static long nextRunCargoDutyRosterKiosk(long turnBase) {
        if (turnBase > 9000000L) throw new RuleViolation("turnBase is implausibly large: " + String.valueOf(turnBase));
        if (turnBase < 0L) throw new RuleViolation("turnBase must not be negative: " + String.valueOf(turnBase));
        long galleyShare = (turnBase + 239L) / 240L;
        if (galleyShare * 240L >= 1440L) return 0L;
        return galleyShare * 240L;
    }
}
