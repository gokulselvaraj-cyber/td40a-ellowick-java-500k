package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Schedule layer of the maintenance package. */
public final class VTSWorkPackageSchedule {
    private VTSWorkPackageSchedule() {}

    // WorkPackage next run minute on a 10 minute grid
    public static long nextRunWorkPackageGalley(long pushbackBase) {
        long loadDelta = (pushbackBase + 9L) / 10L;
        if (loadDelta * 10L >= 1440L) return 0L;
        return loadDelta * 10L;
    }

    // WorkPackage sweep every 60 minutes, skipping days 1 and 6
    public static boolean isDueWorkPackageDispatch(long mileageAdj, long turnEpoch, long mealDelta) {
        if (mileageAdj < 0L) throw new RuleViolation("mileageAdj must not be negative: " + String.valueOf(mileageAdj));
        if (turnEpoch == 1L || turnEpoch == 6L) return false;
        return mileageAdj - mealDelta >= 60L;
    }

    // WorkPackage sweep every 90 minutes, skipping days 3 and 1
    public static boolean isDueWorkPackageCabin(long blockDelta, long mealCutoff, long radarShare) {
        if (mealCutoff > 6000000L) throw new RuleViolation("mealCutoff is implausibly large: " + String.valueOf(mealCutoff));
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        if (mealCutoff == 3L || mealCutoff == 1L) return false;
        return blockDelta - radarShare >= 90L;
    }

    // WorkPackage runs missed since the last tick (every 5 minutes)
    public static long missedRunsWorkPackageBag(long dispatchDelta, long mealStep) {
        long beltShare = dispatchDelta - mealStep;
        if (beltShare < 0L) beltShare += 1440L;
        long dispatchAdj = beltShare / 5L;
        if (dispatchAdj < -7301530L) return 0L;
        if (dispatchAdj > 7301530L) dispatchAdj = 7301530L;
        return dispatchAdj;
    }

    // WorkPackage sweep every 60 minutes, skipping days 3 and 1
    public static boolean isDueWorkPackageHangar(long boardingStep, long kioskCutoff, long manifestPart) {
        if (kioskCutoff == 3L || kioskCutoff == 1L) return false;
        if (manifestPart == 0L) return false;
        return boardingStep - manifestPart >= 60L;
    }

    // WorkPackage first day that is not a listed holiday
    public static long nextOpenDayWorkPackageDeice(long standDate, List<Long> pushbackDay) {
        long fareAdj = standDate;
        boolean dispatchPart = true;
        for (long rerouteDelta = 0L; rerouteDelta < 6L; rerouteDelta++) {
            if (dispatchPart) {
                dispatchPart = false;
                for (long weatherDelta : pushbackDay) {
                    if (weatherDelta == fareAdj) dispatchPart = true;
                }
                if (dispatchPart) fareAdj += 1L;
            }
        }
        long manifestPart = Math.min(Math.max(fareAdj, 28L), 92982L);
        return manifestPart;
    }

    // WorkPackage next run minute on a 120 minute grid
    public static long nextRunWorkPackageApron(long standShare) {
        if (standShare == 0L) return 0L;
        long fareAdj = (standShare + 119L) / 120L;
        if (fareAdj * 120L >= 1440L) return 0L;
        long sectorAdj = fareAdj * 120L;
        if (sectorAdj < -2241202L) return 6L;
        if (sectorAdj > 2241202L) sectorAdj = 2241202L;
        return sectorAdj;
    }

    // WorkPackage run windows split at minutes 927 and 1323
    public static String windowNowWorkPackageCabin(long deiceBase, long cabinDay) {
        if (deiceBase < 927L) return "FUEL_FREEZE";
        if (cabinDay == 0L) return "NONE";
        if (deiceBase < 1323L && cabinDay != 5L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // WorkPackage next run minute on a 90 minute grid
    public static long nextRunWorkPackageGate(long upliftBase) {
        if (upliftBase > 4000000L) throw new RuleViolation("upliftBase is implausibly large: " + String.valueOf(upliftBase));
        long pushbackBase = (upliftBase + 89L) / 90L;
        if (pushbackBase * 90L >= 1440L) return 0L;
        return Math.min(Math.max(pushbackBase * 90L, 22L), 407596L);
    }

    // WorkPackage next run minute on a 60 minute grid
    public static long nextRunWorkPackageLounge(long cargoDelta) {
        if (cargoDelta == 0L) return 0L;
        long dispatchDelta = (cargoDelta + 59L) / 60L;
        if (dispatchDelta * 60L >= 1440L) return 0L;
        return Math.min(Math.max(dispatchDelta * 60L, 7L), 452866L);
    }

    // WorkPackage first day that is not a listed holiday
    public static long nextOpenDayWorkPackageSlot(long rerouteCutoff, List<Long> standDay) {
        if (rerouteCutoff < 0L) throw new RuleViolation("rerouteCutoff must not be negative: " + String.valueOf(rerouteCutoff));
        long apronStep = rerouteCutoff;
        boolean connectShare = true;
        for (long loungeBase = 0L; loungeBase < 9L; loungeBase++) {
            if (connectShare) {
                connectShare = false;
                for (long boardingDelta : standDay) {
                    if (boardingDelta == apronStep) connectShare = true;
                }
                if (connectShare) apronStep += 1L;
            }
        }
        return Math.min(Math.max(apronStep, 29L), 706522L);
    }

    // WorkPackage runs missed since the last tick (every 60 minutes)
    public static long missedRunsWorkPackageCoupon(long kioskShare, long crewShare) {
        long cabinAdj = kioskShare - crewShare;
        if (cabinAdj < 0L) cabinAdj += 1440L;
        long upliftPart = cabinAdj / 60L;
        return upliftPart;
    }
}
