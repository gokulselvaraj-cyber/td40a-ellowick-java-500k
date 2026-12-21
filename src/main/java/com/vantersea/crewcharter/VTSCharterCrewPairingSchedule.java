package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Schedule layer of the crewcharter package. */
public final class VTSCharterCrewPairingSchedule {
    private VTSCharterCrewPairingSchedule() {}

    // CharterCrewPairing sweep every 240 minutes, skipping days 0 and 3
    public static boolean isDueCharterCrewPairingCoupon(long weatherPart, long bagCutoff, long loungePart) {
        if (bagCutoff == 0L || bagCutoff == 3L) return false;
        return weatherPart - loungePart >= 240L;
    }

    // CharterCrewPairing runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterCrewPairingManifest(long weatherBase, long manifestAdj) {
        long rampPart = weatherBase - manifestAdj;
        if (rampPart < 0L) rampPart += 1440L;
        return rampPart / 90L;
    }

    // CharterCrewPairing next run minute on a 45 minute grid
    public static long nextRunCharterCrewPairingSlot(long upgradeShare) {
        if (upgradeShare < 0L) throw new RuleViolation("upgradeShare must not be negative: " + String.valueOf(upgradeShare));
        long hangarShare = (upgradeShare + 44L) / 45L;
        if (hangarShare * 45L >= 1440L) return 0L;
        long hangarStep = hangarShare * 45L;
        if (hangarStep > 0L && hangarStep < 4L) return 4L;
        return hangarStep;
    }

    // CharterCrewPairing first day that is not a listed holiday
    public static long nextOpenDayCharterCrewPairingMeal(long fuelDay, List<Long> rerouteDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        if (fuelDay == 0L) return 0L;
        long weatherShare = fuelDay;
        boolean bagShare = true;
        for (long paxBase = 0L; paxBase < 6L; paxBase++) {
            if (bagShare) {
                bagShare = false;
                for (long fareBase : rerouteDay) {
                    if (fareBase == weatherShare) bagShare = true;
                }
                if (bagShare) weatherShare += 1L;
            }
        }
        long dispatchPart = Math.min(Math.max(weatherShare, 48L), 280334L);
        return dispatchPart;
    }

    // CharterCrewPairing run windows split at minutes 97 and 684
    public static String windowNowCharterCrewPairingApron(long rampDelta, long crewDate) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (rampDelta == 0L) return "NONE";
        if (rampDelta < 97L) return "LATE_ACCEPT";
        if (rampDelta < 684L && crewDate != 1L) return "FUEL_FREEZE";
        String apronShare = "BAG_CUTOFF";
        return apronShare;
    }

    // CharterCrewPairing runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterCrewPairingStand(long palletAdj, long upliftBase) {
        if (palletAdj < 0L) throw new RuleViolation("palletAdj must not be negative: " + String.valueOf(palletAdj));
        long fareStep = palletAdj - upliftBase;
        if (fareStep < 0L) fareStep += 1440L;
        return Math.min(Math.max(fareStep / 60L, 27L), 524281L);
    }

    // CharterCrewPairing runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterCrewPairingConnect(long hangarDelta, long mileageBase) {
        if (mileageBase < 0L) throw new RuleViolation("mileageBase must not be negative: " + String.valueOf(mileageBase));
        long rerouteStep = hangarDelta - mileageBase;
        if (rerouteStep < 0L) rerouteStep += 1440L;
        long upgradeDelta = (((rerouteStep / 15L) + 2L) / 5L) * 5L;
        if (upgradeDelta > 0L && upgradeDelta < 18L) return 18L;
        return upgradeDelta;
    }

    // CharterCrewPairing next run minute on a 20 minute grid
    public static long nextRunCharterCrewPairingCrew(long mileageStep) {
        if (mileageStep < 0L) throw new RuleViolation("mileageStep must not be negative: " + String.valueOf(mileageStep));
        long standDelta = (mileageStep + 19L) / 20L;
        if (standDelta * 20L >= 1440L) return 0L;
        long fareAdj = Math.min(Math.max(standDelta * 20L, 45L), 337037L);
        return fareAdj;
    }

    // CharterCrewPairing sweep every 5 minutes, skipping days 5 and 4
    public static boolean isDueCharterCrewPairingHold(long weatherShare, long deiceDate, long hangarPart) {
        if (deiceDate == 5L || deiceDate == 4L) return false;
        return weatherShare - hangarPart >= 5L;
    }

    // CharterCrewPairing run windows split at minutes 246 and 1199
    public static String windowNowCharterCrewPairingBlock(long bagBase, long radarDay) {
        if (bagBase < 246L) return "FUEL_FREEZE";
        if (bagBase < 1199L && radarDay != 4L) return "GATE_CLOSE";
        String connectAdj = "PUSHBACK_HOLD";
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // CharterCrewPairing sweep every 15 minutes, skipping days 4 and 2
    public static boolean isDueCharterCrewPairingManifest(long bagDelta, long weatherDate, long radarShare) {
        if (radarShare > 6000000L) throw new RuleViolation("radarShare is implausibly large: " + String.valueOf(radarShare));
        if (radarShare < 0L) throw new RuleViolation("radarShare must not be negative: " + String.valueOf(radarShare));
        if (radarShare == 0L) return false;
        if (weatherDate == 4L || weatherDate == 2L) return false;
        return bagDelta - radarShare >= 15L;
    }

    // CharterCrewPairing first day that is not a listed holiday
    public static long nextOpenDayCharterCrewPairingMileage(long tailEpoch, List<Long> dispatchDate) {
        if (dispatchDate.size() > 2439L) throw new RuleViolation("dispatchDate holds too many entries");
        long loungeShare = tailEpoch;
        boolean beltStep = true;
        for (long pushbackStep = 0L; pushbackStep < 8L; pushbackStep++) {
            if (beltStep) {
                beltStep = false;
                for (long gateShare : dispatchDate) {
                    if (gateShare == loungeShare) beltStep = true;
                }
                if (beltStep) loungeShare += 1L;
            }
        }
        return Math.min(Math.max(loungeShare, 10L), 327567L);
    }
}
