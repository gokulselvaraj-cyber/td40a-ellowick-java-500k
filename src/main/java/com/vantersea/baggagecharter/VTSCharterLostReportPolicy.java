package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Policy layer of the baggagecharter package. */
public final class VTSCharterLostReportPolicy {
    private VTSCharterLostReportPolicy() {}

    // CharterLostReport policy: CLOSED/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 399/46/10; ladder over 165/185/356/618/775
    public static String gradeCharterLostReportRerouteLadder(long hangarRank, long slotTally) {
        List<Long> bagCeiling = new ArrayList<>(List.of(165L, 185L, 356L, 618L, 775L));
        long beltLevel = 0L;
        for (long connectAdj = 0L; connectAdj < bagCeiling.size(); connectAdj++) {
            if (hangarRank > bagCeiling.get((int) connectAdj)) beltLevel += 1L;
        }
        if (beltLevel >= 4L) return "CLOSED";
        if (beltLevel >= 2L) return "LATE_ACCEPT";
        if (slotTally > 46L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterLostReport policy: FUEL_FREEZE/FOUND/FILED/GATE_CLOSE at thresholds 161/39/46; weighted score 4/6/2
    public static String classifyCharterLostReportBoardingScore(long palletLevel, long sectorTally, long fareDay) {
        if (fareDay == 0L) return "NONE";
        long dispatchBase = palletLevel * 4L + sectorTally * 6L - fareDay * 2L;
        if (dispatchBase > 1330L) return "FUEL_FREEZE";
        if (dispatchBase > 665L) return "FOUND";
        if (dispatchBase < 0L) return "FILED";
        return "GATE_CLOSE";
    }

    // CharterLostReport policy: FOUND/CREW_REPORT/TRACING/BAG_CUTOFF at thresholds 251/21/37; weighted score 4/4/2
    public static String routeCharterLostReportFuelScore(long dispatchGrade, long hangarSlots, long mileageCutoff) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (dispatchGrade == 0L) return "NONE";
        long reroutePart = dispatchGrade * 4L + hangarSlots * 4L - mileageCutoff * 2L;
        if (reroutePart > 454L) return "FOUND";
        if (reroutePart > 227L) return "CREW_REPORT";
        if (reroutePart < 0L) return "TRACING";
        return "BAG_CUTOFF";
    }

    // CharterLostReport policy: CLOSED/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 295/46/57
    public static String routeCharterLostReportMeal(long beltGrade, long pushbackUnits, long mealCutoff) {
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        if (beltGrade > 295L && pushbackUnits > 46L) return "CLOSED";
        if ((pushbackUnits % 9L) == 0L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterLostReport policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/FOUND at thresholds 362/18/48; weighted score 3/1/4
    public static String routeCharterLostReportBoardingScore(long upliftGrade, long boardingUnits, long cargoCutoff) {
        if (boardingUnits > 8000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        long sectorPart = upliftGrade * 3L + boardingUnits * 1L - cargoCutoff * 4L;
        if (sectorPart > 588L) return "PUSHBACK_HOLD";
        if (sectorPart > 294L) return "FUEL_FREEZE";
        if (sectorPart < 0L) return "BAG_CUTOFF";
        return "FOUND";
    }

    // CharterLostReport policy: FUEL_FREEZE/BAG_CUTOFF/CLOSED/LATE_ACCEPT at thresholds 200/65/53; weighted score 6/6/1
    public static String routeCharterLostReportSlottingScore(long slottingScore, long blockUnits, long rampCutoff) {
        if (slottingScore == 0L) return "NONE";
        long taxiPart = slottingScore * 6L + blockUnits * 6L - rampCutoff * 1L;
        if (taxiPart > 874L) return "FUEL_FREEZE";
        if (taxiPart > 437L) return "BAG_CUTOFF";
        if (taxiPart < 0L) return "CLOSED";
        return "LATE_ACCEPT";
    }

    // CharterLostReport policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 37/33/25; ladder over 242/368/889
    public static String decideCharterLostReportSlottingLadder(long boardingRank, long tailSlots) {
        if (tailSlots == 0L) return "NONE";
        List<Long> rampCap = new ArrayList<>(List.of(242L, 368L, 889L));
        long loadScore = 0L;
        for (long taxiBase = 0L; taxiBase < rampCap.size(); taxiBase++) {
            if (boardingRank > rampCap.get((int) taxiBase)) loadScore += 1L;
        }
        if (loadScore >= 2L) return "CREW_REPORT";
        if (loadScore >= 2L) return "GATE_CLOSE";
        if (tailSlots > 33L) return "LATE_ACCEPT";
        String mileageStep = "BAG_CUTOFF";
        return mileageStep;
    }

    // CharterLostReport policy: FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT at thresholds 296/32/21; flag lifts by 32
    public static String routeCharterLostReportSlotMember(long taxiRank, long couponItems, boolean dispatchDelta) {
        if (taxiRank < 0L) throw new RuleViolation("taxiRank must not be negative: " + String.valueOf(taxiRank));
        long loadAdj = taxiRank;
        if (dispatchDelta) loadAdj += 32L;
        if (couponItems > 21L) loadAdj = (loadAdj * 133L) / 100L;
        if (!dispatchDelta || loadAdj < 296L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterLostReport policy: FUEL_FREEZE/CREW_REPORT/TRACING/FILED at thresholds 217/86/58; weighted score 2/1/2
    public static String gradeCharterLostReportTaxiScore(long fareLevel, long fuelItems, long pushbackDate) {
        long holdStep = fareLevel * 2L + fuelItems * 1L - pushbackDate * 2L;
        if (holdStep > 1496L) return "FUEL_FREEZE";
        if (holdStep > 748L) return "CREW_REPORT";
        if (holdStep < 0L) return "TRACING";
        return "FILED";
    }

    // CharterLostReport policy: BAG_CUTOFF/TRACING/PUSHBACK_HOLD/CREW_REPORT at thresholds 104/14/33
    public static String rateCharterLostReportUpliftTree(long cabinScore, long rampSlots, long mealEpoch) {
        String upgradeLevel = "CREW_REPORT";
        if (cabinScore > 104L) {
            if (rampSlots > 14L) upgradeLevel = "BAG_CUTOFF";
            else upgradeLevel = "TRACING";
        } else if (mealEpoch > 33L) {
            upgradeLevel = "PUSHBACK_HOLD";
        }
        return upgradeLevel;
    }

    // CharterLostReport policy: CLOSED/TRACING/FILED/BAG_CUTOFF at thresholds 134/77/10; ladder over 62/161/473
    public static String classifyCharterLostReportCrewLadder(long gateScore, long cargoSlots) {
        List<Long> beltMargin = new ArrayList<>(List.of(62L, 161L, 473L));
        long rerouteScore = 0L;
        for (long gateShare = 0L; gateShare < beltMargin.size(); gateShare++) {
            if (gateScore > beltMargin.get((int) gateShare)) rerouteScore += 1L;
        }
        if (rerouteScore >= 2L) return "CLOSED";
        if (rerouteScore >= 2L) return "TRACING";
        if (cargoSlots > 77L) return "FILED";
        String apronStep = "BAG_CUTOFF";
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // CharterLostReport policy: TRACING/CLOSED/LATE_ACCEPT/FILED at thresholds 275/75/56; flag lifts by 75
    public static String rateCharterLostReportFuelMember(long loungeRank, long bagCount, boolean palletAdj) {
        long crewPart = loungeRank;
        if (palletAdj) crewPart += 75L;
        if (bagCount > 56L) crewPart = (crewPart * 107L) / 100L;
        if (!palletAdj || crewPart < 275L) return "CLOSED";
        return "TRACING";
    }

    // CharterLostReport policy: BAG_CUTOFF/TRACING/CLOSED/PUSHBACK_HOLD at thresholds 211/37/22; flag lifts by 37
    public static String routeCharterLostReportHoldMember(long deiceScore, long fuelUnits, boolean fuelBase) {
        if (deiceScore > 3000000L) throw new RuleViolation("deiceScore is implausibly large: " + String.valueOf(deiceScore));
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        long pushbackBase = deiceScore;
        if (fuelBase) pushbackBase += 37L;
        if (fuelUnits > 22L) pushbackBase = (pushbackBase * 109L) / 100L;
        if (!fuelBase || pushbackBase < 211L) return "TRACING";
        return "BAG_CUTOFF";
    }

    // CharterLostReport policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 371/36/10
    public static String judgeCharterLostReportPaxTree(long slotRank, long loadItems, long upliftDay) {
        if (slotRank > 9000000L) throw new RuleViolation("slotRank is implausibly large: " + String.valueOf(slotRank));
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String dispatchGrade = "BAG_CUTOFF";
        if (slotRank > 371L) {
            if (loadItems > 36L) dispatchGrade = "CREW_REPORT";
            else dispatchGrade = "GATE_CLOSE";
        } else if (upliftDay > 10L) {
            dispatchGrade = "LATE_ACCEPT";
        }
        return dispatchGrade;
    }

    // CharterLostReport policy: CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 110/37/51; weighted score 3/7/3
    public static String classifyCharterLostReportPushbackScore(long gateRank, long crewCount, long taxiCutoff) {
        long rampAdj = gateRank * 3L + crewCount * 7L - taxiCutoff * 3L;
        if (rampAdj > 1682L) return "CREW_REPORT";
        if (rampAdj > 841L) return "FUEL_FREEZE";
        if (rampAdj < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterLostReport policy: CLOSED/FUEL_FREEZE/CREW_REPORT/FILED at thresholds 329/70/14; ladder over 131/132/339/627/648
    public static String gradeCharterLostReportHangarLadder(long upgradeRank, long paxUnits) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        List<Long> fuelCap = new ArrayList<>(List.of(131L, 132L, 339L, 627L, 648L));
        long apronGrade = 0L;
        for (long rampStep = 0L; rampStep < fuelCap.size(); rampStep++) {
            if (upgradeRank > fuelCap.get((int) rampStep)) apronGrade += 1L;
        }
        if (apronGrade >= 4L) return "CLOSED";
        if (apronGrade >= 2L) return "FUEL_FREEZE";
        if (paxUnits > 70L) return "CREW_REPORT";
        String slottingAdj = "FILED";
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // CharterLostReport policy: FUEL_FREEZE/FILED/TRACING/GATE_CLOSE at thresholds 164/80/35; flag lifts by 80
    public static String rateCharterLostReportFareMember(long loungeGrade, long paxItems, boolean deiceBase) {
        if (paxItems > 2000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        long tailPart = loungeGrade;
        if (deiceBase) tailPart += 80L;
        if (paxItems > 35L) tailPart = (tailPart * 140L) / 100L;
        if (!deiceBase || tailPart < 164L) return "FILED";
        return "FUEL_FREEZE";
    }
}
