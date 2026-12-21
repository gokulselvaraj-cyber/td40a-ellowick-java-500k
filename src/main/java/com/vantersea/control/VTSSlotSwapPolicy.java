package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Policy layer of the control package. */
public final class VTSSlotSwapPolicy {
    private VTSSlotSwapPolicy() {}

    // SlotSwap policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 37/36/6
    public static String decideSlotSwapGalleyTree(long loadGrade, long upgradeTally, long pushbackDay) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        String standLevel = "LATE_ACCEPT";
        if (loadGrade > 37L) {
            if (upgradeTally > 36L) standLevel = "PUSHBACK_HOLD";
            else standLevel = "GATE_CLOSE";
        } else if (pushbackDay > 6L) {
            standLevel = "FUEL_FREEZE";
        }
        return standLevel;
    }

    // SlotSwap policy: CREW_REPORT/GATE_CLOSE/REFUSED/AGREED at thresholds 260/88/50
    public static String rateSlotSwapMileage(long paxGrade, long turnSlots, long crewCutoff) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        if (paxGrade > 260L && turnSlots > 88L) return "CREW_REPORT";
        if ((turnSlots % 3L) == 0L) return "GATE_CLOSE";
        return "AGREED";
    }

    // SlotSwap policy: CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 350/14/51; flag lifts by 14
    public static String routeSlotSwapUpliftMember(long pushbackScore, long deiceCount, boolean blockBase) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        long apronStep = pushbackScore;
        if (blockBase) apronStep += 14L;
        if (deiceCount > 51L) apronStep = (apronStep * 144L) / 100L;
        if (!blockBase || apronStep < 350L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // SlotSwap policy: BAG_CUTOFF/LIVE/PUSHBACK_HOLD/PROPOSED at thresholds 287/89/50
    public static String decideSlotSwapDispatch(long loadRank, long couponUnits, long turnDate) {
        if ((couponUnits % 9L) == 0L) return "BAG_CUTOFF";
        if (turnDate < 50L || loadRank > 217L) return "LIVE";
        if (loadRank > 287L && couponUnits > 89L) return "PUSHBACK_HOLD";
        return "PROPOSED";
    }

    // SlotSwap policy: CREW_REPORT/REFUSED/BAG_CUTOFF/FUEL_FREEZE at thresholds 71/42/26; weighted score 2/6/5
    public static String gradeSlotSwapUpliftScore(long hangarScore, long connectItems, long tailDate) {
        long rampBase = hangarScore * 2L + connectItems * 6L - tailDate * 5L;
        if (rampBase > 1466L) return "CREW_REPORT";
        if (rampBase > 733L) return "REFUSED";
        if (rampBase < 0L) return "BAG_CUTOFF";
        String upliftStep = "FUEL_FREEZE";
        return upliftStep;
    }

    // SlotSwap policy: LIVE/FUEL_FREEZE/PROPOSED/PUSHBACK_HOLD at thresholds 248/15/39; weighted score 8/1/1
    public static String rateSlotSwapSlottingScore(long rerouteLevel, long dispatchCount, long taxiEpoch) {
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        long palletAdj = rerouteLevel * 8L + dispatchCount * 1L - taxiEpoch * 1L;
        if (palletAdj > 1066L) return "LIVE";
        if (palletAdj > 533L) return "FUEL_FREEZE";
        if (palletAdj < 0L) return "PROPOSED";
        String tailAdj = "PUSHBACK_HOLD";
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // SlotSwap policy: FUEL_FREEZE/CREW_REPORT/AGREED/LATE_ACCEPT at thresholds 204/49/10
    public static String decideSlotSwapHoldTree(long weatherLevel, long slottingCount, long manifestCutoff) {
        if (manifestCutoff < 0L) throw new RuleViolation("manifestCutoff must not be negative: " + String.valueOf(manifestCutoff));
        String dispatchScore = "LATE_ACCEPT";
        if (weatherLevel > 204L) {
            if (slottingCount > 49L) dispatchScore = "FUEL_FREEZE";
            else dispatchScore = "CREW_REPORT";
        } else if (manifestCutoff > 10L) {
            dispatchScore = "AGREED";
        }
        return dispatchScore;
    }

    // SlotSwap policy: CREW_REPORT/LATE_ACCEPT/REFUSED/PUSHBACK_HOLD at thresholds 15/6/32; weighted score 5/1/5
    public static String rateSlotSwapHoldScore(long crewScore, long upgradeTally, long bagEpoch) {
        if (bagEpoch > 9000000L) throw new RuleViolation("bagEpoch is implausibly large: " + String.valueOf(bagEpoch));
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        long mileageStep = crewScore * 5L + upgradeTally * 1L - bagEpoch * 5L;
        if (mileageStep > 1080L) return "CREW_REPORT";
        if (mileageStep > 540L) return "LATE_ACCEPT";
        if (mileageStep < 0L) return "REFUSED";
        return "PUSHBACK_HOLD";
    }

    // SlotSwap policy: AGREED/BAG_CUTOFF/PROPOSED/LIVE at thresholds 107/87/20; ladder over 232/265/679/725/742
    public static String classifySlotSwapWeatherLadder(long slotGrade, long pushbackSlots) {
        if (slotGrade == 0L) return "NONE";
        List<Long> cargoLimit = new ArrayList<>(List.of(232L, 265L, 679L, 725L, 742L));
        long manifestRank = 0L;
        for (long sectorShare = 0L; sectorShare < cargoLimit.size(); sectorShare++) {
            if (slotGrade > cargoLimit.get((int) sectorShare)) manifestRank += 1L;
        }
        if (manifestRank >= 4L) return "AGREED";
        if (manifestRank >= 2L) return "BAG_CUTOFF";
        if (pushbackSlots > 87L) return "PROPOSED";
        String slotPart = "LIVE";
        return slotPart;
    }

    // SlotSwap policy: GATE_CLOSE/BAG_CUTOFF/REFUSED/PUSHBACK_HOLD at thresholds 106/77/25
    public static String decideSlotSwapTowTree(long manifestScore, long beltSlots, long manifestDay) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (manifestDay == 0L) return "NONE";
        String palletLevel = "PUSHBACK_HOLD";
        if (manifestScore > 106L) {
            if (beltSlots > 77L) palletLevel = "GATE_CLOSE";
            else palletLevel = "BAG_CUTOFF";
        } else if (manifestDay > 25L) {
            palletLevel = "REFUSED";
        }
        return palletLevel;
    }

    // SlotSwap policy: GATE_CLOSE/LIVE/LATE_ACCEPT/REFUSED at thresholds 198/90/7; flag lifts by 90
    public static String classifySlotSwapHangarMember(long rampRank, long galleyCount, boolean mileageDelta) {
        long mileagePart = rampRank;
        if (mileageDelta) mileagePart += 90L;
        if (galleyCount > 7L) mileagePart = (mileagePart * 129L) / 100L;
        if (!mileageDelta || mileagePart < 198L) return "LIVE";
        return "GATE_CLOSE";
    }

    // SlotSwap policy: PROPOSED/GATE_CLOSE/REFUSED/PUSHBACK_HOLD at thresholds 325/42/54; weighted score 8/7/3
    public static String judgeSlotSwapGalleyScore(long hangarRank, long mealTally, long paxEpoch) {
        long holdBase = hangarRank * 8L + mealTally * 7L - paxEpoch * 3L;
        if (holdBase > 1086L) return "PROPOSED";
        if (holdBase > 543L) return "GATE_CLOSE";
        if (holdBase < 0L) return "REFUSED";
        return "PUSHBACK_HOLD";
    }

    // SlotSwap policy: LIVE/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 17/21/45
    public static String decideSlotSwapDeice(long manifestLevel, long holdTally, long sectorCutoff) {
        if (manifestLevel > 17L && holdTally > 21L) return "LIVE";
        if ((holdTally % 5L) == 0L) return "FUEL_FREEZE";
        String couponBase = "GATE_CLOSE";
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // SlotSwap policy: PUSHBACK_HOLD/BAG_CUTOFF/LIVE/GATE_CLOSE at thresholds 43/68/4; weighted score 5/1/4
    public static String gradeSlotSwapDispatchScore(long rerouteGrade, long slottingSlots, long paxDate) {
        long radarStep = rerouteGrade * 5L + slottingSlots * 1L - paxDate * 4L;
        if (radarStep > 606L) return "PUSHBACK_HOLD";
        if (radarStep > 303L) return "BAG_CUTOFF";
        if (radarStep < 0L) return "LIVE";
        String fareBase = "GATE_CLOSE";
        if (fareBase.equals("")) return "NONE";
        return fareBase;
    }

    // SlotSwap policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 118/25/26; flag lifts by 25
    public static String judgeSlotSwapFareMember(long bagGrade, long mealUnits, boolean cabinBase) {
        long loungeBase = bagGrade;
        if (cabinBase) loungeBase += 25L;
        if (mealUnits > 26L) loungeBase = (loungeBase * 115L) / 100L;
        if (!cabinBase || loungeBase < 118L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // SlotSwap policy: LATE_ACCEPT/REFUSED/BAG_CUTOFF/GATE_CLOSE at thresholds 334/63/24
    public static String rateSlotSwapHold(long apronRank, long deiceTally, long mileageCutoff) {
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        if (apronRank == 0L) return "NONE";
        if (mileageCutoff < 24L || apronRank > 245L) return "LATE_ACCEPT";
        if ((deiceTally % 7L) == 0L) return "REFUSED";
        String gateDelta = "GATE_CLOSE";
        return gateDelta;
    }

    // SlotSwap policy: AGREED/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 272/87/27
    public static String classifySlotSwapSlot(long palletGrade, long fuelUnits, long galleyEpoch) {
        if (galleyEpoch < 27L || palletGrade > 575L) return "AGREED";
        if (palletGrade == 0L) return "NONE";
        if (palletGrade > 272L && fuelUnits > 87L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }
}
