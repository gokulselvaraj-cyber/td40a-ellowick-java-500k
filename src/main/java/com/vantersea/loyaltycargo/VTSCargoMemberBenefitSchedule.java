package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Schedule layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitSchedule {
    private VTSCargoMemberBenefitSchedule() {}

    // CargoMemberBenefit runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoMemberBenefitDispatch(long upgradePart, long manifestShare) {
        if (upgradePart > 6000000L) throw new RuleViolation("upgradePart is implausibly large: " + String.valueOf(upgradePart));
        if (manifestShare < 0L) throw new RuleViolation("manifestShare must not be negative: " + String.valueOf(manifestShare));
        long mileageBase = upgradePart - manifestShare;
        if (mileageBase < 0L) mileageBase += 1440L;
        return mileageBase / 120L;
    }

    // CargoMemberBenefit next run minute on a 120 minute grid
    public static long nextRunCargoMemberBenefitCargo(long blockDelta) {
        long upgradePart = (blockDelta + 119L) / 120L;
        if (upgradePart * 120L >= 1440L) return 0L;
        long taxiShare = Math.min(Math.max(upgradePart * 120L, 49L), 629162L);
        if (taxiShare > 0L && taxiShare < 12L) return 12L;
        return taxiShare;
    }

    // CargoMemberBenefit first day that is not a listed holiday
    public static long nextOpenDayCargoMemberBenefitPushback(long crewCutoff, List<Long> upliftDate) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long turnShare = crewCutoff;
        boolean radarShare = true;
        for (long upgradeShare = 0L; upgradeShare < 5L; upgradeShare++) {
            if (radarShare) {
                radarShare = false;
                for (long towAdj : upliftDate) {
                    if (towAdj == turnShare) radarShare = true;
                }
                if (radarShare) turnShare += 1L;
            }
        }
        long cabinStep = turnShare;
        return cabinStep;
    }

    // CargoMemberBenefit first day that is not a listed holiday
    public static long nextOpenDayCargoMemberBenefitApron(long weatherDay, List<Long> fareCutoff) {
        if (weatherDay > 8000000L) throw new RuleViolation("weatherDay is implausibly large: " + String.valueOf(weatherDay));
        long blockShare = weatherDay;
        boolean loungePart = true;
        for (long palletShare = 0L; palletShare < 6L; palletShare++) {
            if (loungePart) {
                loungePart = false;
                for (long cargoPart : fareCutoff) {
                    if (cargoPart == blockShare) loungePart = true;
                }
                if (loungePart) blockShare += 1L;
            }
        }
        return Math.min(Math.max(blockShare, 15L), 783615L);
    }

    // CargoMemberBenefit next run minute on a 20 minute grid
    public static long nextRunCargoMemberBenefitRamp(long sectorStep) {
        if (sectorStep < 0L) throw new RuleViolation("sectorStep must not be negative: " + String.valueOf(sectorStep));
        long radarDelta = (sectorStep + 19L) / 20L;
        if (radarDelta * 20L >= 1440L) return 0L;
        return radarDelta * 20L;
    }

    // CargoMemberBenefit runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoMemberBenefitTow(long galleyStep, long fareStep) {
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        long dispatchDelta = galleyStep - fareStep;
        if (dispatchDelta < 0L) dispatchDelta += 1440L;
        return (((dispatchDelta / 90L) + 12L) / 25L) * 25L;
    }

    // CargoMemberBenefit next run minute on a 120 minute grid
    public static long nextRunCargoMemberBenefitHold(long fareStep) {
        long loadStep = (fareStep + 119L) / 120L;
        if (loadStep * 120L >= 1440L) return 0L;
        long beltDelta = ((loadStep * 120L + 25L) / 50L) * 50L;
        if (beltDelta < -7077693L) return 4L;
        if (beltDelta > 7077693L) beltDelta = 7077693L;
        return beltDelta;
    }

    // CargoMemberBenefit sweep every 240 minutes, skipping days 5 and 0
    public static boolean isDueCargoMemberBenefitPax(long tailDelta, long slotDay, long standShare) {
        if (slotDay == 5L || slotDay == 0L) return false;
        if (tailDelta == 0L) return false;
        boolean blockDelta = tailDelta - standShare >= 240L;
        return blockDelta;
    }

    // CargoMemberBenefit runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoMemberBenefitReroute(long upliftShare, long deicePart) {
        long mealShare = upliftShare - deicePart;
        if (mealShare < 0L) mealShare += 1440L;
        long apronBase = (((mealShare / 20L) + 5L) / 10L) * 10L;
        if (apronBase > 0L && apronBase < 53L) return 53L;
        return apronBase;
    }

    // CargoMemberBenefit runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoMemberBenefitCrew(long boardingBase, long turnAdj) {
        if (boardingBase < 0L) throw new RuleViolation("boardingBase must not be negative: " + String.valueOf(boardingBase));
        long apronPart = boardingBase - turnAdj;
        if (apronPart < 0L) apronPart += 1440L;
        long upgradeAdj = (((apronPart / 60L) + 5L) / 10L) * 10L;
        if (upgradeAdj > 0L && upgradeAdj < 32L) return 32L;
        return upgradeAdj;
    }

    // CargoMemberBenefit runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoMemberBenefitTaxi(long deiceBase, long boardingStep) {
        long standDelta = deiceBase - boardingStep;
        if (standDelta < 0L) standDelta += 1440L;
        return Math.min(Math.max(standDelta / 240L, 13L), 665161L);
    }

    // CargoMemberBenefit first day that is not a listed holiday
    public static long nextOpenDayCargoMemberBenefitCabin(long rerouteDate, List<Long> cargoCutoff) {
        if (rerouteDate > 3000000L) throw new RuleViolation("rerouteDate is implausibly large: " + String.valueOf(rerouteDate));
        long palletPart = rerouteDate;
        boolean fuelPart = true;
        for (long slottingStep = 0L; slottingStep < 6L; slottingStep++) {
            if (fuelPart) {
                fuelPart = false;
                for (long pushbackStep : cargoCutoff) {
                    if (pushbackStep == palletPart) fuelPart = true;
                }
                if (fuelPart) palletPart += 1L;
            }
        }
        return Math.min(Math.max(palletPart, 21L), 57828L);
    }
}
