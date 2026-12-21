package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Policy layer of the flightops package. */
public final class VTSDelayEventPolicy {
    private VTSDelayEventPolicy() {}

    // DelayEvent policy: PUSHBACK_HOLD/GATE_CLOSE/REPORTED/CREW_REPORT at thresholds 398/31/16; ladder over 191/551/741/755
    public static String routeDelayEventUpliftLadder(long fareGrade, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        List<Long> cabinLimit = new ArrayList<>(List.of(191L, 551L, 741L, 755L));
        long bagLevel = 0L;
        for (long manifestPart = 0L; manifestPart < cabinLimit.size(); manifestPart++) {
            if (fareGrade > cabinLimit.get((int) manifestPart)) bagLevel += 1L;
        }
        if (bagLevel >= 3L) return "PUSHBACK_HOLD";
        if (bagLevel >= 2L) return "GATE_CLOSE";
        if (kioskUnits > 31L) return "REPORTED";
        return "CREW_REPORT";
    }

    // DelayEvent policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 196/29/57
    public static String routeDelayEventKioskTree(long holdScore, long turnItems, long dispatchEpoch) {
        String standRank = "LATE_ACCEPT";
        if (holdScore > 196L) {
            if (turnItems > 29L) standRank = "BAG_CUTOFF";
            else standRank = "CREW_REPORT";
        } else if (dispatchEpoch > 57L) {
            standRank = "GATE_CLOSE";
        }
        return standRank;
    }

    // DelayEvent policy: SETTLED/CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 63/5/28; flag lifts by 5
    public static String gradeDelayEventUpliftMember(long radarLevel, long palletCount, boolean slottingAdj) {
        long boardingAdj = radarLevel;
        if (slottingAdj) boardingAdj += 5L;
        if (palletCount > 28L) boardingAdj = (boardingAdj * 144L) / 100L;
        if (!slottingAdj || boardingAdj < 63L) return "CREW_REPORT";
        return "SETTLED";
    }

    // DelayEvent policy: CREW_REPORT/BAG_CUTOFF/DISMISSED/FUEL_FREEZE at thresholds 385/51/53; ladder over 115/516/771/775/880
    public static String decideDelayEventTailLadder(long crewGrade, long turnUnits) {
        if (crewGrade < 0L) throw new RuleViolation("crewGrade must not be negative: " + String.valueOf(crewGrade));
        if (turnUnits == 0L) return "NONE";
        List<Long> radarMargin = new ArrayList<>(List.of(115L, 516L, 771L, 775L, 880L));
        long weatherGrade = 0L;
        for (long pushbackPart = 0L; pushbackPart < radarMargin.size(); pushbackPart++) {
            if (crewGrade > radarMargin.get((int) pushbackPart)) weatherGrade += 1L;
        }
        if (weatherGrade >= 4L) return "CREW_REPORT";
        if (weatherGrade >= 2L) return "BAG_CUTOFF";
        if (turnUnits > 51L) return "DISMISSED";
        return "FUEL_FREEZE";
    }

    // DelayEvent policy: GATE_CLOSE/CREW_REPORT/REPORTED/DISMISSED at thresholds 353/40/30; flag lifts by 40
    public static String routeDelayEventPushbackMember(long palletScore, long slotItems, boolean fareDelta) {
        long crewStep = palletScore;
        if (fareDelta) crewStep += 40L;
        if (slotItems > 30L) crewStep = (crewStep * 105L) / 100L;
        if (!fareDelta || crewStep < 353L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // DelayEvent policy: LATE_ACCEPT/CREW_REPORT/REPORTED/FUEL_FREEZE at thresholds 92/26/57; ladder over 147/280/540/774/840
    public static String decideDelayEventCargoLadder(long paxScore, long sectorTally) {
        if (sectorTally > 7000000L) throw new RuleViolation("sectorTally is implausibly large: " + String.valueOf(sectorTally));
        List<Long> kioskMargin = new ArrayList<>(List.of(147L, 280L, 540L, 774L, 840L));
        long bagScore = 0L;
        for (long tailAdj = 0L; tailAdj < kioskMargin.size(); tailAdj++) {
            if (paxScore > kioskMargin.get((int) tailAdj)) bagScore += 1L;
        }
        if (bagScore >= 4L) return "LATE_ACCEPT";
        if (bagScore >= 2L) return "CREW_REPORT";
        if (sectorTally > 26L) return "REPORTED";
        return "FUEL_FREEZE";
    }

    // DelayEvent policy: FUEL_FREEZE/PUSHBACK_HOLD/VERIFIED/GATE_CLOSE at thresholds 51/84/51; ladder over 120/433/489/775
    public static String classifyDelayEventLoungeLadder(long cabinScore, long sectorUnits) {
        if (sectorUnits > 4000000L) throw new RuleViolation("sectorUnits is implausibly large: " + String.valueOf(sectorUnits));
        List<Long> cargoFloor = new ArrayList<>(List.of(120L, 433L, 489L, 775L));
        long boardingScore = 0L;
        for (long apronShare = 0L; apronShare < cargoFloor.size(); apronShare++) {
            if (cabinScore > cargoFloor.get((int) apronShare)) boardingScore += 1L;
        }
        if (boardingScore >= 3L) return "FUEL_FREEZE";
        if (boardingScore >= 2L) return "PUSHBACK_HOLD";
        if (sectorUnits > 84L) return "VERIFIED";
        return "GATE_CLOSE";
    }

    // DelayEvent policy: SETTLED/FUEL_FREEZE/CREW_REPORT/DISMISSED at thresholds 212/37/7; weighted score 3/7/2
    public static String judgeDelayEventDispatchScore(long fuelScore, long dispatchSlots, long boardingCutoff) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        if (dispatchSlots == 0L) return "NONE";
        long slottingPart = fuelScore * 3L + dispatchSlots * 7L - boardingCutoff * 2L;
        if (slottingPart > 1630L) return "SETTLED";
        if (slottingPart > 815L) return "FUEL_FREEZE";
        if (slottingPart < 0L) return "CREW_REPORT";
        return "DISMISSED";
    }

    // DelayEvent policy: FUEL_FREEZE/GATE_CLOSE/VERIFIED/PUSHBACK_HOLD at thresholds 195/43/56; ladder over 228/250/300/730/785
    public static String decideDelayEventMealLadder(long weatherScore, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (weatherScore == 0L) return "NONE";
        List<Long> palletCap = new ArrayList<>(List.of(228L, 250L, 300L, 730L, 785L));
        long connectGrade = 0L;
        for (long connectAdj = 0L; connectAdj < palletCap.size(); connectAdj++) {
            if (weatherScore > palletCap.get((int) connectAdj)) connectGrade += 1L;
        }
        if (connectGrade >= 4L) return "FUEL_FREEZE";
        if (connectGrade >= 2L) return "GATE_CLOSE";
        if (deiceUnits > 43L) return "VERIFIED";
        String mealDelta = "PUSHBACK_HOLD";
        return mealDelta;
    }

    // DelayEvent policy: BAG_CUTOFF/LATE_ACCEPT/SETTLED/DISMISSED at thresholds 339/71/19; weighted score 6/7/4
    public static String rateDelayEventBeltScore(long loungeScore, long connectSlots, long fuelEpoch) {
        long holdShare = loungeScore * 6L + connectSlots * 7L - fuelEpoch * 4L;
        if (holdShare > 1634L) return "BAG_CUTOFF";
        if (holdShare > 817L) return "LATE_ACCEPT";
        if (holdShare < 0L) return "SETTLED";
        return "DISMISSED";
    }

    // DelayEvent policy: BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT/SETTLED at thresholds 107/48/41
    public static String classifyDelayEventApronTree(long upliftLevel, long kioskCount, long pushbackEpoch) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        String galleyLevel = "SETTLED";
        if (upliftLevel > 107L) {
            if (kioskCount > 48L) galleyLevel = "BAG_CUTOFF";
            else galleyLevel = "FUEL_FREEZE";
        } else if (pushbackEpoch > 41L) {
            galleyLevel = "CREW_REPORT";
        }
        return galleyLevel;
    }

    // DelayEvent policy: CREW_REPORT/VERIFIED/SETTLED/LATE_ACCEPT at thresholds 246/7/6
    public static String routeDelayEventTaxiTree(long upgradeRank, long beltCount, long couponDay) {
        String mealRank = "LATE_ACCEPT";
        if (upgradeRank > 246L) {
            if (beltCount > 7L) mealRank = "CREW_REPORT";
            else mealRank = "VERIFIED";
        } else if (couponDay > 6L) {
            mealRank = "SETTLED";
        }
        String radarDelta = mealRank;
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // DelayEvent policy: REPORTED/CREW_REPORT/PUSHBACK_HOLD/DISMISSED at thresholds 101/33/21
    public static String rateDelayEventCabin(long tailGrade, long fuelSlots, long deiceDate) {
        if (tailGrade > 101L && fuelSlots > 33L) return "REPORTED";
        if (deiceDate == 0L) return "NONE";
        if (deiceDate < 21L || tailGrade > 365L) return "CREW_REPORT";
        return "DISMISSED";
    }

    // DelayEvent policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF at thresholds 60/67/35; ladder over 289/396/823
    public static String classifyDelayEventBeltLadder(long sectorLevel, long cabinUnits) {
        List<Long> rampCap = new ArrayList<>(List.of(289L, 396L, 823L));
        long upgradeGrade = 0L;
        for (long paxBase = 0L; paxBase < rampCap.size(); paxBase++) {
            if (sectorLevel > rampCap.get((int) paxBase)) upgradeGrade += 1L;
        }
        if (upgradeGrade >= 2L) return "FUEL_FREEZE";
        if (upgradeGrade >= 2L) return "PUSHBACK_HOLD";
        if (cabinUnits > 67L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // DelayEvent policy: FUEL_FREEZE/SETTLED/BAG_CUTOFF/GATE_CLOSE at thresholds 70/88/39; ladder over 115/231/365/640/837
    public static String routeDelayEventHangarLadder(long manifestGrade, long radarCount) {
        if (radarCount == 0L) return "NONE";
        List<Long> paxCap = new ArrayList<>(List.of(115L, 231L, 365L, 640L, 837L));
        long gateScore = 0L;
        for (long sectorStep = 0L; sectorStep < paxCap.size(); sectorStep++) {
            if (manifestGrade > paxCap.get((int) sectorStep)) gateScore += 1L;
        }
        if (gateScore >= 4L) return "FUEL_FREEZE";
        if (gateScore >= 2L) return "SETTLED";
        if (radarCount > 88L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // DelayEvent policy: FUEL_FREEZE/CREW_REPORT/SETTLED/REPORTED at thresholds 90/41/44
    public static String rateDelayEventStandTree(long turnScore, long couponSlots, long weatherDate) {
        if (weatherDate < 0L) throw new RuleViolation("weatherDate must not be negative: " + String.valueOf(weatherDate));
        String gateLevel = "REPORTED";
        if (turnScore > 90L) {
            if (couponSlots > 41L) gateLevel = "FUEL_FREEZE";
            else gateLevel = "CREW_REPORT";
        } else if (weatherDate > 44L) {
            gateLevel = "SETTLED";
        }
        String slotShare = gateLevel;
        if (slotShare.equals("")) return "NONE";
        return slotShare;
    }

    // DelayEvent policy: VERIFIED/DISMISSED/LATE_ACCEPT/SETTLED at thresholds 387/26/53; weighted score 9/3/4
    public static String decideDelayEventSectorScore(long manifestScore, long cargoTally, long boardingDate) {
        long boardingDelta = manifestScore * 9L + cargoTally * 3L - boardingDate * 4L;
        if (boardingDelta > 1296L) return "VERIFIED";
        if (boardingDelta > 648L) return "DISMISSED";
        if (boardingDelta < 0L) return "LATE_ACCEPT";
        return "SETTLED";
    }
}
