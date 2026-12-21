package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Policy layer of the crewcargo package. */
public final class VTSCargoDutyRosterPolicy {
    private VTSCargoDutyRosterPolicy() {}

    // CargoDutyRoster policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 376/57/47; ladder over 41/286/610/870
    public static String decideCargoDutyRosterStandLadder(long paxGrade, long weatherTally) {
        List<Long> bagFloor = new ArrayList<>(List.of(41L, 286L, 610L, 870L));
        long mileageGrade = 0L;
        for (long mealShare = 0L; mealShare < bagFloor.size(); mealShare++) {
            if (paxGrade > bagFloor.get((int) mealShare)) mileageGrade += 1L;
        }
        if (mileageGrade >= 3L) return "FUEL_FREEZE";
        if (mileageGrade >= 2L) return "CREW_REPORT";
        if (weatherTally > 57L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoDutyRoster policy: FROZEN/PUSHBACK_HOLD/PUBLISHED/CREW_REPORT at thresholds 159/12/23; weighted score 5/6/2
    public static String judgeCargoDutyRosterCouponScore(long radarScore, long slottingTally, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        long standBase = radarScore * 5L + slottingTally * 6L - mileageEpoch * 2L;
        if (standBase > 1208L) return "FROZEN";
        if (standBase > 604L) return "PUSHBACK_HOLD";
        if (standBase < 0L) return "PUBLISHED";
        String crewShare = "CREW_REPORT";
        return crewShare;
    }

    // CargoDutyRoster policy: DRAFT/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 386/72/59
    public static String classifyCargoDutyRosterGate(long sectorScore, long deiceSlots, long dispatchCutoff) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        if ((deiceSlots % 7L) == 0L) return "DRAFT";
        if (sectorScore > 386L && deiceSlots > 72L) return "BAG_CUTOFF";
        if (dispatchCutoff < 59L || sectorScore > 680L) return "GATE_CLOSE";
        String fuelDelta = "CREW_REPORT";
        return fuelDelta;
    }

    // CargoDutyRoster policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 32/69/35
    public static String gradeCargoDutyRosterHangar(long paxRank, long pushbackItems, long towDate) {
        if (paxRank > 32L && pushbackItems > 69L) return "BAG_CUTOFF";
        if (towDate == 0L) return "NONE";
        if (towDate < 35L || paxRank > 490L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoDutyRoster policy: FROZEN/GATE_CLOSE/PUBLISHED/DRAFT at thresholds 319/23/44
    public static String decideCargoDutyRosterDeice(long upgradeLevel, long palletItems, long paxEpoch) {
        if (paxEpoch < 44L || upgradeLevel > 238L) return "FROZEN";
        if (paxEpoch == 0L) return "NONE";
        if ((palletItems % 3L) == 0L) return "GATE_CLOSE";
        if (upgradeLevel > 319L && palletItems > 23L) return "PUBLISHED";
        String fareDelta = "DRAFT";
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // CargoDutyRoster policy: PUBLISHED/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 114/53/19; flag lifts by 53
    public static String decideCargoDutyRosterRerouteMember(long mealLevel, long rerouteItems, boolean galleyPart) {
        if (mealLevel < 0L) throw new RuleViolation("mealLevel must not be negative: " + String.valueOf(mealLevel));
        if (rerouteItems == 0L) return "NONE";
        long rerouteStep = mealLevel;
        if (galleyPart) rerouteStep += 53L;
        if (rerouteItems > 19L) rerouteStep = (rerouteStep * 160L) / 100L;
        if (!galleyPart || rerouteStep < 114L) return "CREW_REPORT";
        return "PUBLISHED";
    }

    // CargoDutyRoster policy: GATE_CLOSE/LATE_ACCEPT/DRAFT/FROZEN at thresholds 58/59/40; weighted score 9/7/5
    public static String classifyCargoDutyRosterLoadScore(long dispatchRank, long apronCount, long boardingDay) {
        if (apronCount == 0L) return "NONE";
        long cargoShare = dispatchRank * 9L + apronCount * 7L - boardingDay * 5L;
        if (cargoShare > 1252L) return "GATE_CLOSE";
        if (cargoShare > 626L) return "LATE_ACCEPT";
        if (cargoShare < 0L) return "DRAFT";
        String radarPart = "FROZEN";
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CargoDutyRoster policy: CREW_REPORT/DRAFT/FROZEN/FUEL_FREEZE at thresholds 120/17/17; flag lifts by 17
    public static String routeCargoDutyRosterRerouteMember(long rampScore, long rampItems, boolean rampStep) {
        long loadAdj = rampScore;
        if (rampStep) loadAdj += 17L;
        if (rampItems > 17L) loadAdj = (loadAdj * 159L) / 100L;
        if (!rampStep || loadAdj < 120L) return "DRAFT";
        return "CREW_REPORT";
    }

    // CargoDutyRoster policy: LATE_ACCEPT/PUBLISHED/FUEL_FREEZE/CREW_REPORT at thresholds 326/36/39; ladder over 98/203/800
    public static String classifyCargoDutyRosterDispatchLadder(long couponScore, long pushbackCount) {
        if (couponScore > 2000000L) throw new RuleViolation("couponScore is implausibly large: " + String.valueOf(couponScore));
        List<Long> apronCap = new ArrayList<>(List.of(98L, 203L, 800L));
        long weatherRank = 0L;
        for (long blockDelta = 0L; blockDelta < apronCap.size(); blockDelta++) {
            if (couponScore > apronCap.get((int) blockDelta)) weatherRank += 1L;
        }
        if (weatherRank >= 2L) return "LATE_ACCEPT";
        if (weatherRank >= 2L) return "PUBLISHED";
        if (pushbackCount > 36L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoDutyRoster policy: FROZEN/LATE_ACCEPT/DRAFT/GATE_CLOSE at thresholds 161/83/43
    public static String routeCargoDutyRosterRadar(long boardingLevel, long towTally, long upgradeDate) {
        if (boardingLevel < 0L) throw new RuleViolation("boardingLevel must not be negative: " + String.valueOf(boardingLevel));
        if (towTally == 0L) return "NONE";
        if (upgradeDate < 43L || boardingLevel > 454L) return "FROZEN";
        if (boardingLevel > 161L && towTally > 83L) return "LATE_ACCEPT";
        if ((towTally % 6L) == 0L) return "DRAFT";
        return "GATE_CLOSE";
    }

    // CargoDutyRoster policy: PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT/FROZEN at thresholds 97/46/11
    public static String gradeCargoDutyRosterLounge(long cabinGrade, long fuelTally, long rampDate) {
        if ((fuelTally % 5L) == 0L) return "PUSHBACK_HOLD";
        if (rampDate < 11L || cabinGrade > 398L) return "LATE_ACCEPT";
        if (cabinGrade > 97L && fuelTally > 46L) return "CREW_REPORT";
        return "FROZEN";
    }

    // CargoDutyRoster policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 47/58/11; weighted score 2/2/5
    public static String decideCargoDutyRosterBlockScore(long holdLevel, long rerouteCount, long bagEpoch) {
        if (bagEpoch == 0L) return "NONE";
        long tailStep = holdLevel * 2L + rerouteCount * 2L - bagEpoch * 5L;
        if (tailStep > 1764L) return "BAG_CUTOFF";
        if (tailStep > 882L) return "LATE_ACCEPT";
        if (tailStep < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoDutyRoster policy: FROZEN/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 34/63/14
    public static String rateCargoDutyRosterWeatherTree(long cargoLevel, long pushbackSlots, long rampDay) {
        String mileageRank = "LATE_ACCEPT";
        if (cargoLevel > 34L) {
            if (pushbackSlots > 63L) mileageRank = "FROZEN";
            else mileageRank = "CREW_REPORT";
        } else if (rampDay > 14L) {
            mileageRank = "GATE_CLOSE";
        }
        return mileageRank;
    }

    // CargoDutyRoster policy: LATE_ACCEPT/FUEL_FREEZE/DRAFT/BAG_CUTOFF at thresholds 300/12/12; ladder over 6/144/327/467
    public static String rateCargoDutyRosterWeatherLadder(long mileageLevel, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        List<Long> pushbackFloor = new ArrayList<>(List.of(6L, 144L, 327L, 467L));
        long rerouteLevel = 0L;
        for (long loungePart = 0L; loungePart < pushbackFloor.size(); loungePart++) {
            if (mileageLevel > pushbackFloor.get((int) loungePart)) rerouteLevel += 1L;
        }
        if (rerouteLevel >= 3L) return "LATE_ACCEPT";
        if (rerouteLevel >= 2L) return "FUEL_FREEZE";
        if (dispatchSlots > 12L) return "DRAFT";
        return "BAG_CUTOFF";
    }

    // CargoDutyRoster policy: FUEL_FREEZE/GATE_CLOSE/PUBLISHED/DRAFT at thresholds 379/83/13; weighted score 6/6/1
    public static String routeCargoDutyRosterCouponScore(long deiceGrade, long manifestSlots, long rerouteEpoch) {
        long cabinPart = deiceGrade * 6L + manifestSlots * 6L - rerouteEpoch * 1L;
        if (cabinPart > 744L) return "FUEL_FREEZE";
        if (cabinPart > 372L) return "GATE_CLOSE";
        if (cabinPart < 0L) return "PUBLISHED";
        return "DRAFT";
    }

    // CargoDutyRoster policy: PUSHBACK_HOLD/DRAFT/FUEL_FREEZE/FROZEN at thresholds 122/34/21; flag lifts by 34
    public static String decideCargoDutyRosterCabinMember(long turnScore, long deiceItems, boolean mealDelta) {
        if (turnScore < 0L) throw new RuleViolation("turnScore must not be negative: " + String.valueOf(turnScore));
        long tailPart = turnScore;
        if (mealDelta) tailPart += 34L;
        if (deiceItems > 21L) tailPart = (tailPart * 126L) / 100L;
        if (!mealDelta || tailPart < 122L) return "DRAFT";
        return "PUSHBACK_HOLD";
    }

    // CargoDutyRoster policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 307/80/10
    public static String judgeCargoDutyRosterDispatchTree(long beltGrade, long upliftCount, long pushbackCutoff) {
        if (pushbackCutoff == 0L) return "NONE";
        String towRank = "LATE_ACCEPT";
        if (beltGrade > 307L) {
            if (upliftCount > 80L) towRank = "FUEL_FREEZE";
            else towRank = "PUSHBACK_HOLD";
        } else if (pushbackCutoff > 10L) {
            towRank = "CREW_REPORT";
        }
        String cargoBase = towRank;
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }
}
