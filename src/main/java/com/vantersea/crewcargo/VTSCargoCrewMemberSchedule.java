package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember Schedule layer of the crewcargo package. */
public final class VTSCargoCrewMemberSchedule {
    private VTSCargoCrewMemberSchedule() {}

    // CargoCrewMember sweep every 5 minutes, skipping days 0 and 3
    public static boolean isDueCargoCrewMemberSector(long palletPart, long paxEpoch, long turnDelta) {
        if (palletPart < 0L) throw new RuleViolation("palletPart must not be negative: " + String.valueOf(palletPart));
        if (palletPart == 0L) return false;
        if (paxEpoch == 0L || paxEpoch == 3L) return false;
        return palletPart - turnDelta >= 5L;
    }

    // CargoCrewMember sweep every 240 minutes, skipping days 3 and 1
    public static boolean isDueCargoCrewMemberBlock(long manifestDelta, long connectCutoff, long slottingDelta) {
        if (connectCutoff == 3L || connectCutoff == 1L) return false;
        return manifestDelta - slottingDelta >= 240L;
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberTail(long apronCutoff, List<Long> palletDate) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (apronCutoff == 0L) return 0L;
        long fareStep = apronCutoff;
        boolean dispatchDelta = true;
        for (long rerouteStep = 0L; rerouteStep < 10L; rerouteStep++) {
            if (dispatchDelta) {
                dispatchDelta = false;
                for (long connectStep : palletDate) {
                    if (connectStep == fareStep) dispatchDelta = true;
                }
                if (dispatchDelta) fareStep += 1L;
            }
        }
        return ((fareStep + 50L) / 100L) * 100L;
    }

    // CargoCrewMember next run minute on a 90 minute grid
    public static long nextRunCargoCrewMemberLounge(long loadAdj) {
        if (loadAdj < 0L) throw new RuleViolation("loadAdj must not be negative: " + String.valueOf(loadAdj));
        long radarShare = (loadAdj + 89L) / 90L;
        if (radarShare * 90L >= 1440L) return 0L;
        long dispatchPart = Math.min(Math.max(radarShare * 90L, 1L), 558571L);
        return dispatchPart;
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberCabin(long cabinDate, List<Long> couponEpoch) {
        if (couponEpoch.size() > 1759L) throw new RuleViolation("couponEpoch holds too many entries");
        long slottingPart = cabinDate;
        boolean mealStep = true;
        for (long upgradeAdj = 0L; upgradeAdj < 6L; upgradeAdj++) {
            if (mealStep) {
                mealStep = false;
                for (long crewShare : couponEpoch) {
                    if (crewShare == slottingPart) mealStep = true;
                }
                if (mealStep) slottingPart += 1L;
            }
        }
        return slottingPart;
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberReroute(long standCutoff, List<Long> deiceEpoch) {
        if (deiceEpoch.size() > 1320L) throw new RuleViolation("deiceEpoch holds too many entries");
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        long connectShare = standCutoff;
        boolean upgradeShare = true;
        for (long dispatchDelta = 0L; dispatchDelta < 6L; dispatchDelta++) {
            if (upgradeShare) {
                upgradeShare = false;
                for (long radarBase : deiceEpoch) {
                    if (radarBase == connectShare) upgradeShare = true;
                }
                if (upgradeShare) connectShare += 1L;
            }
        }
        return Math.min(Math.max(connectShare, 48L), 612821L);
    }

    // CargoCrewMember run windows split at minutes 398 and 509
    public static String windowNowCargoCrewMemberHold(long tailAdj, long dispatchCutoff) {
        if (dispatchCutoff > 5000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        if (tailAdj < 398L) return "LATE_ACCEPT";
        if (dispatchCutoff == 0L) return "NONE";
        if (tailAdj < 509L && dispatchCutoff != 6L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberCrew(long mileageEpoch, List<Long> cabinDate) {
        long cabinDelta = mileageEpoch;
        boolean apronPart = true;
        for (long towAdj = 0L; towAdj < 6L; towAdj++) {
            if (apronPart) {
                apronPart = false;
                for (long tailPart : cabinDate) {
                    if (tailPart == cabinDelta) apronPart = true;
                }
                if (apronPart) cabinDelta += 1L;
            }
        }
        return Math.min(Math.max(cabinDelta, 37L), 635427L);
    }

    // CargoCrewMember sweep every 240 minutes, skipping days 0 and 1
    public static boolean isDueCargoCrewMemberBoarding(long fuelAdj, long loadCutoff, long hangarBase) {
        if (loadCutoff == 0L || loadCutoff == 1L) return false;
        boolean sectorDelta = fuelAdj - hangarBase >= 240L;
        if (sectorDelta) return true;
        return false;
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberUpgrade(long standEpoch, List<Long> upgradeCutoff) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long upliftPart = standEpoch;
        boolean boardingShare = true;
        for (long taxiPart = 0L; taxiPart < 7L; taxiPart++) {
            if (boardingShare) {
                boardingShare = false;
                for (long rerouteBase : upgradeCutoff) {
                    if (rerouteBase == upliftPart) boardingShare = true;
                }
                if (boardingShare) upliftPart += 1L;
            }
        }
        long fuelPart = upliftPart;
        if (fuelPart > 0L && fuelPart < 28L) return 28L;
        return fuelPart;
    }

    // CargoCrewMember run windows split at minutes 164 and 1097
    public static String windowNowCargoCrewMemberApron(long boardingPart, long loungeDay) {
        if (loungeDay > 2000000L) throw new RuleViolation("loungeDay is implausibly large: " + String.valueOf(loungeDay));
        if (boardingPart < 0L) throw new RuleViolation("boardingPart must not be negative: " + String.valueOf(boardingPart));
        if (boardingPart == 0L) return "NONE";
        if (boardingPart < 164L) return "LATE_ACCEPT";
        if (boardingPart < 1097L && loungeDay != 5L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoCrewMember first day that is not a listed holiday
    public static long nextOpenDayCargoCrewMemberBelt(long mileageCutoff, List<Long> rampCutoff) {
        long mileageShare = mileageCutoff;
        boolean cargoPart = true;
        for (long deiceAdj = 0L; deiceAdj < 7L; deiceAdj++) {
            if (cargoPart) {
                cargoPart = false;
                for (long taxiShare : rampCutoff) {
                    if (taxiShare == mileageShare) cargoPart = true;
                }
                if (cargoPart) mileageShare += 1L;
            }
        }
        long upliftStep = Math.min(Math.max(mileageShare, 3L), 132315L);
        return upliftStep;
    }
}
