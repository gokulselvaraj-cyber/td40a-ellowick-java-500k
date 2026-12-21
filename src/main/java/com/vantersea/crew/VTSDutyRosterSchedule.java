package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Schedule layer of the crew package. */
public final class VTSDutyRosterSchedule {
    private VTSDutyRosterSchedule() {}

    // DutyRoster run windows split at minutes 519 and 827
    public static String windowNowDutyRosterDispatch(long beltPart, long tailDay) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if (beltPart < 519L) return "LATE_ACCEPT";
        if (beltPart < 827L && tailDay != 0L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // DutyRoster next run minute on a 240 minute grid
    public static long nextRunDutyRosterTurn(long rampPart) {
        if (rampPart > 3000000L) throw new RuleViolation("rampPart is implausibly large: " + String.valueOf(rampPart));
        if (rampPart < 0L) throw new RuleViolation("rampPart must not be negative: " + String.valueOf(rampPart));
        long radarAdj = (rampPart + 239L) / 240L;
        if (radarAdj * 240L >= 1440L) return 0L;
        return radarAdj * 240L;
    }

    // DutyRoster runs missed since the last tick (every 5 minutes)
    public static long missedRunsDutyRosterWeather(long manifestBase, long manifestAdj) {
        long fareShare = manifestBase - manifestAdj;
        if (fareShare < 0L) fareShare += 1440L;
        return fareShare / 5L;
    }

    // DutyRoster next run minute on a 10 minute grid
    public static long nextRunDutyRosterManifest(long sectorPart) {
        if (sectorPart > 8000000L) throw new RuleViolation("sectorPart is implausibly large: " + String.valueOf(sectorPart));
        long kioskStep = (sectorPart + 9L) / 10L;
        if (kioskStep * 10L >= 1440L) return 0L;
        return kioskStep * 10L;
    }

    // DutyRoster next run minute on a 20 minute grid
    public static long nextRunDutyRosterCargo(long pushbackShare) {
        long boardingDelta = (pushbackShare + 19L) / 20L;
        if (boardingDelta * 20L >= 1440L) return 0L;
        long slottingDelta = ((boardingDelta * 20L + 2L) / 5L) * 5L;
        return slottingDelta;
    }

    // DutyRoster sweep every 10 minutes, skipping days 6 and 3
    public static boolean isDueDutyRosterCoupon(long mileagePart, long rerouteCutoff, long fuelShare) {
        if (rerouteCutoff < 0L) throw new RuleViolation("rerouteCutoff must not be negative: " + String.valueOf(rerouteCutoff));
        if (rerouteCutoff == 6L || rerouteCutoff == 3L) return false;
        return mileagePart - fuelShare >= 10L;
    }

    // DutyRoster runs missed since the last tick (every 10 minutes)
    public static long missedRunsDutyRosterSlot(long upgradePart, long galleyPart) {
        long tailDelta = upgradePart - galleyPart;
        if (tailDelta < 0L) tailDelta += 1440L;
        long sectorDelta = (((tailDelta / 10L) + 2L) / 5L) * 5L;
        return sectorDelta;
    }

    // DutyRoster sweep every 90 minutes, skipping days 4 and 2
    public static boolean isDueDutyRosterManifest(long paxAdj, long blockEpoch, long mileageBase) {
        if (mileageBase > 4000000L) throw new RuleViolation("mileageBase is implausibly large: " + String.valueOf(mileageBase));
        if (paxAdj < 0L) throw new RuleViolation("paxAdj must not be negative: " + String.valueOf(paxAdj));
        if (blockEpoch == 4L || blockEpoch == 2L) return false;
        return paxAdj - mileageBase >= 90L;
    }

    // DutyRoster next run minute on a 120 minute grid
    public static long nextRunDutyRosterUpgrade(long slotStep) {
        if (slotStep > 5000000L) throw new RuleViolation("slotStep is implausibly large: " + String.valueOf(slotStep));
        if (slotStep < 0L) throw new RuleViolation("slotStep must not be negative: " + String.valueOf(slotStep));
        long loungePart = (slotStep + 119L) / 120L;
        if (loungePart * 120L >= 1440L) return 0L;
        return Math.min(Math.max(loungePart * 120L, 2L), 490687L);
    }

    // DutyRoster next run minute on a 15 minute grid
    public static long nextRunDutyRosterKiosk(long bagShare) {
        if (bagShare > 7000000L) throw new RuleViolation("bagShare is implausibly large: " + String.valueOf(bagShare));
        if (bagShare < 0L) throw new RuleViolation("bagShare must not be negative: " + String.valueOf(bagShare));
        if (bagShare == 0L) return 0L;
        long loadStep = (bagShare + 14L) / 15L;
        if (loadStep * 15L >= 1440L) return 0L;
        return Math.min(Math.max(loadStep * 15L, 25L), 188818L);
    }

    // DutyRoster next run minute on a 5 minute grid
    public static long nextRunDutyRosterMeal(long palletShare) {
        if (palletShare == 0L) return 0L;
        long blockAdj = (palletShare + 4L) / 5L;
        if (blockAdj * 5L >= 1440L) return 0L;
        long apronDelta = Math.min(Math.max(blockAdj * 5L, 32L), 523037L);
        return apronDelta;
    }

    // DutyRoster sweep every 60 minutes, skipping days 0 and 5
    public static boolean isDueDutyRosterLoad(long crewPart, long sectorEpoch, long crewDelta) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        if (crewPart == 0L) return false;
        if (sectorEpoch == 0L || sectorEpoch == 5L) return false;
        return crewPart - crewDelta >= 60L;
    }
}
