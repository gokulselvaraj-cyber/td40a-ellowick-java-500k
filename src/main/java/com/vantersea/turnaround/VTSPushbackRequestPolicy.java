package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Policy layer of the turnaround package. */
public final class VTSPushbackRequestPolicy {
    private VTSPushbackRequestPolicy() {}

    // PushbackRequest policy: GATE_CLOSE/ASKED/APPROVED/DENIED at thresholds 267/24/16
    public static String classifyPushbackRequestKiosk(long taxiGrade, long slottingItems, long fareDate) {
        if (fareDate < 16L || taxiGrade > 717L) return "GATE_CLOSE";
        if (taxiGrade > 267L && slottingItems > 24L) return "ASKED";
        if ((slottingItems % 3L) == 0L) return "APPROVED";
        return "DENIED";
    }

    // PushbackRequest policy: BAG_CUTOFF/DENIED/APPROVED/PUSHBACK_HOLD at thresholds 41/63/51
    public static String classifyPushbackRequestHangar(long crewRank, long cabinTally, long manifestDate) {
        if (cabinTally > 2000000L) throw new RuleViolation("cabinTally is implausibly large: " + String.valueOf(cabinTally));
        if (crewRank > 41L && cabinTally > 63L) return "BAG_CUTOFF";
        if (manifestDate < 51L || crewRank > 845L) return "DENIED";
        return "PUSHBACK_HOLD";
    }

    // PushbackRequest policy: FUEL_FREEZE/PUSHBACK_HOLD/APPROVED/CREW_REPORT at thresholds 330/25/53
    public static String gradePushbackRequestHangarTree(long turnRank, long rampUnits, long standCutoff) {
        if (standCutoff == 0L) return "NONE";
        String dispatchRank = "CREW_REPORT";
        if (turnRank > 330L) {
            if (rampUnits > 25L) dispatchRank = "FUEL_FREEZE";
            else dispatchRank = "PUSHBACK_HOLD";
        } else if (standCutoff > 53L) {
            dispatchRank = "APPROVED";
        }
        String crewPart = dispatchRank;
        return crewPart;
    }

    // PushbackRequest policy: PUSHBACK_HOLD/APPROVED/PUSHED/ASKED at thresholds 198/66/60; ladder over 8/100/680/745
    public static String decidePushbackRequestMileageLadder(long boardingGrade, long weatherCount) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        List<Long> paxLimit = new ArrayList<>(List.of(8L, 100L, 680L, 745L));
        long taxiGrade = 0L;
        for (long hangarAdj = 0L; hangarAdj < paxLimit.size(); hangarAdj++) {
            if (boardingGrade > paxLimit.get((int) hangarAdj)) taxiGrade += 1L;
        }
        if (taxiGrade >= 3L) return "PUSHBACK_HOLD";
        if (taxiGrade >= 2L) return "APPROVED";
        if (weatherCount > 66L) return "PUSHED";
        return "ASKED";
    }

    // PushbackRequest policy: DENIED/PUSHED/LATE_ACCEPT/CREW_REPORT at thresholds 334/8/6
    public static String gradePushbackRequestDeice(long mealScore, long kioskSlots, long sectorEpoch) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        if ((kioskSlots % 8L) == 0L) return "DENIED";
        if (mealScore > 334L && kioskSlots > 8L) return "PUSHED";
        if (sectorEpoch < 6L || mealScore > 840L) return "LATE_ACCEPT";
        String standDelta = "CREW_REPORT";
        return standDelta;
    }

    // PushbackRequest policy: CREW_REPORT/PUSHED/FUEL_FREEZE/APPROVED at thresholds 191/50/41; ladder over 106/194/317/513/652
    public static String decidePushbackRequestPaxLadder(long hangarScore, long sectorTally) {
        if (hangarScore == 0L) return "NONE";
        List<Long> sectorFloor = new ArrayList<>(List.of(106L, 194L, 317L, 513L, 652L));
        long beltScore = 0L;
        for (long cargoStep = 0L; cargoStep < sectorFloor.size(); cargoStep++) {
            if (hangarScore > sectorFloor.get((int) cargoStep)) beltScore += 1L;
        }
        if (beltScore >= 4L) return "CREW_REPORT";
        if (beltScore >= 2L) return "PUSHED";
        if (sectorTally > 50L) return "FUEL_FREEZE";
        return "APPROVED";
    }

    // PushbackRequest policy: LATE_ACCEPT/ASKED/GATE_CLOSE/APPROVED at thresholds 12/37/58; weighted score 4/5/4
    public static String judgePushbackRequestSectorScore(long couponRank, long standItems, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        long loungeAdj = couponRank * 4L + standItems * 5L - fuelDate * 4L;
        if (loungeAdj > 850L) return "LATE_ACCEPT";
        if (loungeAdj > 425L) return "ASKED";
        if (loungeAdj < 0L) return "GATE_CLOSE";
        return "APPROVED";
    }

    // PushbackRequest policy: APPROVED/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 44/13/17; weighted score 7/1/2
    public static String classifyPushbackRequestPaxScore(long cargoGrade, long crewItems, long hangarEpoch) {
        if (hangarEpoch == 0L) return "NONE";
        long boardingPart = cargoGrade * 7L + crewItems * 1L - hangarEpoch * 2L;
        if (boardingPart > 800L) return "APPROVED";
        if (boardingPart > 400L) return "GATE_CLOSE";
        if (boardingPart < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // PushbackRequest policy: APPROVED/GATE_CLOSE/ASKED/DENIED at thresholds 99/58/37
    public static String decidePushbackRequestConnectTree(long pushbackGrade, long radarSlots, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        String towGrade = "DENIED";
        if (pushbackGrade > 99L) {
            if (radarSlots > 58L) towGrade = "APPROVED";
            else towGrade = "GATE_CLOSE";
        } else if (deiceDate > 37L) {
            towGrade = "ASKED";
        }
        String upliftDelta = towGrade;
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // PushbackRequest policy: DENIED/GATE_CLOSE/PUSHED/BAG_CUTOFF at thresholds 264/6/6
    public static String gradePushbackRequestRamp(long gateRank, long fuelCount, long paxDate) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (gateRank > 264L && fuelCount > 6L) return "DENIED";
        if ((fuelCount % 3L) == 0L) return "GATE_CLOSE";
        if (paxDate < 6L || gateRank > 531L) return "PUSHED";
        return "BAG_CUTOFF";
    }

    // PushbackRequest policy: BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD/APPROVED at thresholds 265/32/9; flag lifts by 32
    public static String classifyPushbackRequestPaxMember(long mileageScore, long deiceUnits, boolean rampPart) {
        if (mileageScore < 0L) throw new RuleViolation("mileageScore must not be negative: " + String.valueOf(mileageScore));
        long weatherShare = mileageScore;
        if (rampPart) weatherShare += 32L;
        if (deiceUnits > 9L) weatherShare = (weatherShare * 158L) / 100L;
        if (!rampPart || weatherShare < 265L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // PushbackRequest policy: GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD/ASKED at thresholds 144/37/44; flag lifts by 37
    public static String classifyPushbackRequestPalletMember(long holdScore, long mileageUnits, boolean pushbackShare) {
        if (mileageUnits == 0L) return "NONE";
        long rampAdj = holdScore;
        if (pushbackShare) rampAdj += 37L;
        if (mileageUnits > 44L) rampAdj = (rampAdj * 145L) / 100L;
        if (!pushbackShare || rampAdj < 144L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // PushbackRequest policy: PUSHBACK_HOLD/DENIED/APPROVED/LATE_ACCEPT at thresholds 351/8/54; flag lifts by 8
    public static String routePushbackRequestMealMember(long dispatchGrade, long standItems, boolean mealAdj) {
        long dispatchDelta = dispatchGrade;
        if (mealAdj) dispatchDelta += 8L;
        if (standItems > 54L) dispatchDelta = (dispatchDelta * 119L) / 100L;
        if (!mealAdj || dispatchDelta < 351L) return "DENIED";
        return "PUSHBACK_HOLD";
    }

    // PushbackRequest policy: PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 133/84/2; weighted score 8/2/1
    public static String ratePushbackRequestUpliftScore(long upgradeScore, long turnTally, long radarCutoff) {
        if (upgradeScore > 5000000L) throw new RuleViolation("upgradeScore is implausibly large: " + String.valueOf(upgradeScore));
        if (turnTally == 0L) return "NONE";
        long dispatchAdj = upgradeScore * 8L + turnTally * 2L - radarCutoff * 1L;
        if (dispatchAdj > 416L) return "PUSHBACK_HOLD";
        if (dispatchAdj > 208L) return "GATE_CLOSE";
        if (dispatchAdj < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // PushbackRequest policy: PUSHBACK_HOLD/DENIED/FUEL_FREEZE/LATE_ACCEPT at thresholds 184/33/47; flag lifts by 33
    public static String routePushbackRequestTowMember(long couponGrade, long blockItems, boolean rerouteDelta) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (couponGrade == 0L) return "NONE";
        long manifestDelta = couponGrade;
        if (rerouteDelta) manifestDelta += 33L;
        if (blockItems > 47L) manifestDelta = (manifestDelta * 159L) / 100L;
        if (!rerouteDelta || manifestDelta < 184L) return "DENIED";
        String mealDelta = "PUSHBACK_HOLD";
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // PushbackRequest policy: PUSHBACK_HOLD/ASKED/CREW_REPORT/DENIED at thresholds 313/21/2; ladder over 109/120/169/374/818
    public static String judgePushbackRequestUpgradeLadder(long fuelLevel, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        List<Long> dispatchFloor = new ArrayList<>(List.of(109L, 120L, 169L, 374L, 818L));
        long rerouteLevel = 0L;
        for (long radarShare = 0L; radarShare < dispatchFloor.size(); radarShare++) {
            if (fuelLevel > dispatchFloor.get((int) radarShare)) rerouteLevel += 1L;
        }
        if (rerouteLevel >= 4L) return "PUSHBACK_HOLD";
        if (rerouteLevel >= 2L) return "ASKED";
        if (mealSlots > 21L) return "CREW_REPORT";
        return "DENIED";
    }

    // PushbackRequest policy: GATE_CLOSE/PUSHED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 146/67/3
    public static String ratePushbackRequestPushback(long pushbackScore, long standUnits, long loungeDate) {
        if ((standUnits % 9L) == 0L) return "GATE_CLOSE";
        if (pushbackScore > 146L && standUnits > 67L) return "PUSHED";
        if (loungeDate < 3L || pushbackScore > 571L) return "FUEL_FREEZE";
        String rampBase = "PUSHBACK_HOLD";
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }
}
