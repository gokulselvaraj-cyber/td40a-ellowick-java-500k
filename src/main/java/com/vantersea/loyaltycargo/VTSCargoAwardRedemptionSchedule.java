package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Schedule layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionSchedule {
    private VTSCargoAwardRedemptionSchedule() {}

    // CargoAwardRedemption runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoAwardRedemptionTaxi(long pushbackShare, long tailPart) {
        if (tailPart < 0L) throw new RuleViolation("tailPart must not be negative: " + String.valueOf(tailPart));
        long bagAdj = pushbackShare - tailPart;
        if (bagAdj < 0L) bagAdj += 1440L;
        long galleyBase = Math.min(Math.max(bagAdj / 20L, 38L), 280839L);
        return galleyBase;
    }

    // CargoAwardRedemption run windows split at minutes 1024 and 1390
    public static String windowNowCargoAwardRedemptionCrew(long slottingStep, long radarCutoff) {
        if (slottingStep < 1024L) return "GATE_CLOSE";
        if (radarCutoff == 0L) return "NONE";
        if (slottingStep < 1390L && radarCutoff != 1L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoAwardRedemption runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoAwardRedemptionHold(long palletShare, long fareStep) {
        if (fareStep < 0L) throw new RuleViolation("fareStep must not be negative: " + String.valueOf(fareStep));
        long mealBase = palletShare - fareStep;
        if (mealBase < 0L) mealBase += 1440L;
        return mealBase / 5L;
    }

    // CargoAwardRedemption runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoAwardRedemptionLoad(long pushbackDelta, long weatherDelta) {
        if (pushbackDelta == 0L) return 0L;
        long upliftDelta = pushbackDelta - weatherDelta;
        if (upliftDelta < 0L) upliftDelta += 1440L;
        return Math.min(Math.max(upliftDelta / 45L, 33L), 423503L);
    }

    // CargoAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCargoAwardRedemptionTow(long blockDay, List<Long> dispatchDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        long weatherBase = blockDay;
        boolean standPart = true;
        for (long apronDelta = 0L; apronDelta < 6L; apronDelta++) {
            if (standPart) {
                standPart = false;
                for (long tailBase : dispatchDay) {
                    if (tailBase == weatherBase) standPart = true;
                }
                if (standPart) weatherBase += 1L;
            }
        }
        return weatherBase;
    }

    // CargoAwardRedemption sweep every 60 minutes, skipping days 3 and 6
    public static boolean isDueCargoAwardRedemptionBoarding(long taxiDelta, long loungeDate, long cabinShare) {
        if (loungeDate < 0L) throw new RuleViolation("loungeDate must not be negative: " + String.valueOf(loungeDate));
        if (loungeDate == 3L || loungeDate == 6L) return false;
        return taxiDelta - cabinShare >= 60L;
    }

    // CargoAwardRedemption next run minute on a 90 minute grid
    public static long nextRunCargoAwardRedemptionReroute(long deiceBase) {
        if (deiceBase < 0L) throw new RuleViolation("deiceBase must not be negative: " + String.valueOf(deiceBase));
        if (deiceBase == 0L) return 0L;
        long sectorBase = (deiceBase + 89L) / 90L;
        if (sectorBase * 90L >= 1440L) return 0L;
        long crewDelta = sectorBase * 90L;
        if (crewDelta > 0L && crewDelta < 18L) return 18L;
        return crewDelta;
    }

    // CargoAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCargoAwardRedemptionMeal(long turnCutoff, List<Long> bagDate) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        long cabinAdj = turnCutoff;
        boolean rerouteBase = true;
        for (long boardingAdj = 0L; boardingAdj < 9L; boardingAdj++) {
            if (rerouteBase) {
                rerouteBase = false;
                for (long gatePart : bagDate) {
                    if (gatePart == cabinAdj) rerouteBase = true;
                }
                if (rerouteBase) cabinAdj += 1L;
            }
        }
        return cabinAdj;
    }

    // CargoAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCargoAwardRedemptionStand(long hangarDay, List<Long> blockEpoch) {
        if (blockEpoch.size() > 3685L) throw new RuleViolation("blockEpoch holds too many entries");
        long mealDelta = hangarDay;
        boolean kioskDelta = true;
        for (long pushbackShare = 0L; pushbackShare < 5L; pushbackShare++) {
            if (kioskDelta) {
                kioskDelta = false;
                for (long holdShare : blockEpoch) {
                    if (holdShare == mealDelta) kioskDelta = true;
                }
                if (kioskDelta) mealDelta += 1L;
            }
        }
        return ((mealDelta + 25L) / 50L) * 50L;
    }

    // CargoAwardRedemption next run minute on a 90 minute grid
    public static long nextRunCargoAwardRedemptionFuel(long apronPart) {
        long standDelta = (apronPart + 89L) / 90L;
        if (standDelta * 90L >= 1440L) return 0L;
        return standDelta * 90L;
    }

    // CargoAwardRedemption runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoAwardRedemptionSector(long upgradeBase, long blockPart) {
        if (upgradeBase < 0L) throw new RuleViolation("upgradeBase must not be negative: " + String.valueOf(upgradeBase));
        long standShare = upgradeBase - blockPart;
        if (standShare < 0L) standShare += 1440L;
        return Math.min(Math.max(standShare / 45L, 0L), 30464L);
    }

    // CargoAwardRedemption first day that is not a listed holiday
    public static long nextOpenDayCargoAwardRedemptionDispatch(long connectDate, List<Long> dispatchDate) {
        long deiceDelta = connectDate;
        boolean slotStep = true;
        for (long towAdj = 0L; towAdj < 6L; towAdj++) {
            if (slotStep) {
                slotStep = false;
                for (long dispatchPart : dispatchDate) {
                    if (dispatchPart == deiceDelta) slotStep = true;
                }
                if (slotStep) deiceDelta += 1L;
            }
        }
        long palletStep = deiceDelta;
        return palletStep;
    }
}
