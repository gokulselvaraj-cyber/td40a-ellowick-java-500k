package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Schedule layer of the maintenancecharter package. */
public final class VTSCharterDefectReportSchedule {
    private VTSCharterDefectReportSchedule() {}

    // CharterDefectReport next run minute on a 5 minute grid
    public static long nextRunCharterDefectReportBoarding(long deiceAdj) {
        if (deiceAdj < 0L) throw new RuleViolation("deiceAdj must not be negative: " + String.valueOf(deiceAdj));
        if (deiceAdj == 0L) return 0L;
        long boardingShare = (deiceAdj + 4L) / 5L;
        if (boardingShare * 5L >= 1440L) return 0L;
        return boardingShare * 5L;
    }

    // CharterDefectReport runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterDefectReportConnect(long cargoPart, long loadStep) {
        if (loadStep < 0L) throw new RuleViolation("loadStep must not be negative: " + String.valueOf(loadStep));
        long upgradeDelta = cargoPart - loadStep;
        if (upgradeDelta < 0L) upgradeDelta += 1440L;
        return Math.min(Math.max(upgradeDelta / 10L, 3L), 85582L);
    }

    // CharterDefectReport first day that is not a listed holiday
    public static long nextOpenDayCharterDefectReportDeice(long upliftDay, List<Long> crewCutoff) {
        long holdShare = upliftDay;
        boolean fareBase = true;
        for (long dispatchBase = 0L; dispatchBase < 10L; dispatchBase++) {
            if (fareBase) {
                fareBase = false;
                for (long paxPart : crewCutoff) {
                    if (paxPart == holdShare) fareBase = true;
                }
                if (fareBase) holdShare += 1L;
            }
        }
        long apronPart = Math.min(Math.max(holdShare, 1L), 551960L);
        if (apronPart < -4737023L) return 9L;
        if (apronPart > 4737023L) apronPart = 4737023L;
        return apronPart;
    }

    // CharterDefectReport run windows split at minutes 210 and 878
    public static String windowNowCharterDefectReportTurn(long blockStep, long paxDay) {
        if (paxDay > 4000000L) throw new RuleViolation("paxDay is implausibly large: " + String.valueOf(paxDay));
        if (blockStep < 210L) return "LATE_ACCEPT";
        if (paxDay == 0L) return "NONE";
        if (blockStep < 878L && paxDay != 4L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterDefectReport run windows split at minutes 502 and 834
    public static String windowNowCharterDefectReportUpgrade(long radarAdj, long tailCutoff) {
        if (radarAdj > 8000000L) throw new RuleViolation("radarAdj is implausibly large: " + String.valueOf(radarAdj));
        if (radarAdj < 0L) throw new RuleViolation("radarAdj must not be negative: " + String.valueOf(radarAdj));
        if (tailCutoff == 0L) return "NONE";
        if (radarAdj < 502L) return "FUEL_FREEZE";
        if (radarAdj < 834L && tailCutoff != 4L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterDefectReport next run minute on a 10 minute grid
    public static long nextRunCharterDefectReportDispatch(long cargoShare) {
        if (cargoShare == 0L) return 0L;
        long taxiBase = (cargoShare + 9L) / 10L;
        if (taxiBase * 10L >= 1440L) return 0L;
        long pushbackAdj = Math.min(Math.max(taxiBase * 10L, 31L), 102566L);
        if (pushbackAdj < -2342702L) return 0L;
        if (pushbackAdj > 2342702L) pushbackAdj = 2342702L;
        return pushbackAdj;
    }

    // CharterDefectReport first day that is not a listed holiday
    public static long nextOpenDayCharterDefectReportBlock(long gateDate, List<Long> sectorDate) {
        long crewPart = gateDate;
        boolean rerouteBase = true;
        for (long upgradeBase = 0L; upgradeBase < 9L; upgradeBase++) {
            if (rerouteBase) {
                rerouteBase = false;
                for (long mealBase : sectorDate) {
                    if (mealBase == crewPart) rerouteBase = true;
                }
                if (rerouteBase) crewPart += 1L;
            }
        }
        long fuelBase = crewPart;
        return fuelBase;
    }

    // CharterDefectReport sweep every 240 minutes, skipping days 6 and 0
    public static boolean isDueCharterDefectReportDeice(long blockBase, long sectorDay, long cargoBase) {
        if (sectorDay > 5000000L) throw new RuleViolation("sectorDay is implausibly large: " + String.valueOf(sectorDay));
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        if (cargoBase == 0L) return false;
        if (sectorDay == 6L || sectorDay == 0L) return false;
        return blockBase - cargoBase >= 240L;
    }

    // CharterDefectReport runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterDefectReportConnectBlock(long slottingDelta, long blockAdj) {
        if (slottingDelta < 0L) throw new RuleViolation("slottingDelta must not be negative: " + String.valueOf(slottingDelta));
        long slotAdj = slottingDelta - blockAdj;
        if (slotAdj < 0L) slotAdj += 1440L;
        return slotAdj / 45L;
    }

    // CharterDefectReport next run minute on a 240 minute grid
    public static long nextRunCharterDefectReportLoad(long towBase) {
        long upgradeAdj = (towBase + 239L) / 240L;
        if (upgradeAdj * 240L >= 1440L) return 0L;
        return Math.min(Math.max(upgradeAdj * 240L, 25L), 59504L);
    }

    // CharterDefectReport first day that is not a listed holiday
    public static long nextOpenDayCharterDefectReportManifest(long gateCutoff, List<Long> radarDate) {
        long dispatchDelta = gateCutoff;
        boolean crewStep = true;
        for (long boardingDelta = 0L; boardingDelta < 7L; boardingDelta++) {
            if (crewStep) {
                crewStep = false;
                for (long palletBase : radarDate) {
                    if (palletBase == dispatchDelta) crewStep = true;
                }
                if (crewStep) dispatchDelta += 1L;
            }
        }
        long beltPart = ((dispatchDelta + 12L) / 25L) * 25L;
        if (beltPart < -8523218L) return 1L;
        if (beltPart > 8523218L) beltPart = 8523218L;
        return beltPart;
    }

    // CharterDefectReport run windows split at minutes 995 and 1317
    public static String windowNowCharterDefectReportUpgradeStand(long manifestDelta, long loungeEpoch) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (loungeEpoch == 0L) return "NONE";
        if (manifestDelta < 995L) return "LATE_ACCEPT";
        if (manifestDelta < 1317L && loungeEpoch != 2L) return "FUEL_FREEZE";
        String holdPart = "PUSHBACK_HOLD";
        if (holdPart.equals("")) return "NONE";
        return holdPart;
    }
}
