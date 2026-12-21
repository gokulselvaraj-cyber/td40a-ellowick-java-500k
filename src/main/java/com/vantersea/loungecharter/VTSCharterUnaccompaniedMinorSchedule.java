package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Schedule layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorSchedule {
    private VTSCharterUnaccompaniedMinorSchedule() {}

    // CharterUnaccompaniedMinor sweep every 15 minutes, skipping days 1 and 0
    public static boolean isDueCharterUnaccompaniedMinorRamp(long crewShare, long upliftCutoff, long boardingBase) {
        if (crewShare < 0L) throw new RuleViolation("crewShare must not be negative: " + String.valueOf(crewShare));
        if (upliftCutoff == 1L || upliftCutoff == 0L) return false;
        return crewShare - boardingBase >= 15L;
    }

    // CharterUnaccompaniedMinor next run minute on a 5 minute grid
    public static long nextRunCharterUnaccompaniedMinorTaxi(long towAdj) {
        if (towAdj < 0L) throw new RuleViolation("towAdj must not be negative: " + String.valueOf(towAdj));
        if (towAdj == 0L) return 0L;
        long reroutePart = (towAdj + 4L) / 5L;
        if (reroutePart * 5L >= 1440L) return 0L;
        long tailStep = ((reroutePart * 5L + 5L) / 10L) * 10L;
        if (tailStep > 0L && tailStep < 40L) return 40L;
        return tailStep;
    }

    // CharterUnaccompaniedMinor run windows split at minutes 996 and 1120
    public static String windowNowCharterUnaccompaniedMinorDispatch(long galleyDelta, long loungeCutoff) {
        if (galleyDelta > 4000000L) throw new RuleViolation("galleyDelta is implausibly large: " + String.valueOf(galleyDelta));
        if (galleyDelta < 996L) return "GATE_CLOSE";
        if (galleyDelta < 1120L && loungeCutoff != 6L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterUnaccompaniedMinor runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterUnaccompaniedMinorDispatch(long connectDelta, long upgradeAdj) {
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        long manifestStep = connectDelta - upgradeAdj;
        if (manifestStep < 0L) manifestStep += 1440L;
        return Math.min(Math.max(manifestStep / 20L, 4L), 864338L);
    }

    // CharterUnaccompaniedMinor runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterUnaccompaniedMinorTaxi(long manifestPart, long pushbackPart) {
        if (pushbackPart < 0L) throw new RuleViolation("pushbackPart must not be negative: " + String.valueOf(pushbackPart));
        long fuelShare = manifestPart - pushbackPart;
        if (fuelShare < 0L) fuelShare += 1440L;
        long boardingBase = (((fuelShare / 45L) + 5L) / 10L) * 10L;
        if (boardingBase < -8949221L) return 4L;
        if (boardingBase > 8949221L) boardingBase = 8949221L;
        return boardingBase;
    }

    // CharterUnaccompaniedMinor runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterUnaccompaniedMinorManifest(long hangarPart, long cargoPart) {
        if (cargoPart < 0L) throw new RuleViolation("cargoPart must not be negative: " + String.valueOf(cargoPart));
        long standBase = hangarPart - cargoPart;
        if (standBase < 0L) standBase += 1440L;
        long upgradePart = (((standBase / 240L) + 50L) / 100L) * 100L;
        return upgradePart;
    }

    // CharterUnaccompaniedMinor run windows split at minutes 565 and 1299
    public static String windowNowCharterUnaccompaniedMinorUpgrade(long loadDelta, long deiceDay) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        if (loadDelta < 565L) return "GATE_CLOSE";
        if (loadDelta < 1299L && deiceDay != 3L) return "FUEL_FREEZE";
        String crewBase = "PUSHBACK_HOLD";
        if (crewBase.equals("")) return "NONE";
        return crewBase;
    }

    // CharterUnaccompaniedMinor sweep every 30 minutes, skipping days 0 and 5
    public static boolean isDueCharterUnaccompaniedMinorBag(long apronPart, long crewDate, long radarAdj) {
        if (crewDate == 0L || crewDate == 5L) return false;
        if (apronPart == 0L) return false;
        boolean fareStep = apronPart - radarAdj >= 30L;
        return fareStep;
    }

    // CharterUnaccompaniedMinor run windows split at minutes 535 and 1368
    public static String windowNowCharterUnaccompaniedMinorTaxi(long gateShare, long tailDate) {
        if (tailDate > 4000000L) throw new RuleViolation("tailDate is implausibly large: " + String.valueOf(tailDate));
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (gateShare < 535L) return "GATE_CLOSE";
        if (gateShare < 1368L && tailDate != 2L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterUnaccompaniedMinor runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterUnaccompaniedMinorBoarding(long mileageDelta, long standStep) {
        if (standStep < 0L) throw new RuleViolation("standStep must not be negative: " + String.valueOf(standStep));
        long taxiPart = mileageDelta - standStep;
        if (taxiPart < 0L) taxiPart += 1440L;
        long palletShare = (((taxiPart / 90L) + 25L) / 50L) * 50L;
        if (palletShare < -6786273L) return 3L;
        if (palletShare > 6786273L) palletShare = 6786273L;
        return palletShare;
    }

    // CharterUnaccompaniedMinor next run minute on a 45 minute grid
    public static long nextRunCharterUnaccompaniedMinorCargo(long upliftStep) {
        long fareBase = (upliftStep + 44L) / 45L;
        if (fareBase * 45L >= 1440L) return 0L;
        return fareBase * 45L;
    }

    // CharterUnaccompaniedMinor first day that is not a listed holiday
    public static long nextOpenDayCharterUnaccompaniedMinorHold(long taxiDate, List<Long> hangarDay) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        if (taxiDate == 0L) return 0L;
        long apronShare = taxiDate;
        boolean boardingStep = true;
        for (long kioskPart = 0L; kioskPart < 9L; kioskPart++) {
            if (boardingStep) {
                boardingStep = false;
                for (long slottingStep : hangarDay) {
                    if (slottingStep == apronShare) boardingStep = true;
                }
                if (boardingStep) apronShare += 1L;
            }
        }
        long fareStep = ((apronShare + 50L) / 100L) * 100L;
        if (fareStep < -5240743L) return 4L;
        if (fareStep > 5240743L) fareStep = 5240743L;
        return fareStep;
    }
}
