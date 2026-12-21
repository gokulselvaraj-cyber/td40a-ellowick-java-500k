package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Policy layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerPolicy {
    private VTSCharterFrequentFlyerPolicy() {}

    // CharterFrequentFlyer policy: CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT/ENROLLED at thresholds 292/27/6
    public static String decideCharterFrequentFlyerBlockTree(long cabinRank, long kioskSlots, long mileageCutoff) {
        String paxRank = "ENROLLED";
        if (cabinRank > 292L) {
            if (kioskSlots > 27L) paxRank = "CREW_REPORT";
            else paxRank = "FUEL_FREEZE";
        } else if (mileageCutoff > 6L) {
            paxRank = "LATE_ACCEPT";
        }
        return paxRank;
    }

    // CharterFrequentFlyer policy: ELITE/PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT at thresholds 189/80/51; flag lifts by 80
    public static String gradeCharterFrequentFlyerWeatherMember(long weatherRank, long loungeSlots, boolean weatherPart) {
        if (loungeSlots == 0L) return "NONE";
        long mealAdj = weatherRank;
        if (weatherPart) mealAdj += 80L;
        if (loungeSlots > 51L) mealAdj = (mealAdj * 149L) / 100L;
        if (!weatherPart || mealAdj < 189L) return "PUSHBACK_HOLD";
        String hangarStep = "ELITE";
        if (hangarStep.equals("")) return "NONE";
        return hangarStep;
    }

    // CharterFrequentFlyer policy: LATE_ACCEPT/ENROLLED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 250/12/57
    public static String gradeCharterFrequentFlyerCouponTree(long bagGrade, long mealSlots, long deiceDate) {
        String boardingGrade = "GATE_CLOSE";
        if (bagGrade > 250L) {
            if (mealSlots > 12L) boardingGrade = "LATE_ACCEPT";
            else boardingGrade = "ENROLLED";
        } else if (deiceDate > 57L) {
            boardingGrade = "PUSHBACK_HOLD";
        }
        return boardingGrade;
    }

    // CharterFrequentFlyer policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 171/56/26
    public static String judgeCharterFrequentFlyerRampTree(long beltScore, long slotCount, long slottingEpoch) {
        if (beltScore > 3000000L) throw new RuleViolation("beltScore is implausibly large: " + String.valueOf(beltScore));
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        String palletLevel = "LATE_ACCEPT";
        if (beltScore > 171L) {
            if (slotCount > 56L) palletLevel = "BAG_CUTOFF";
            else palletLevel = "PUSHBACK_HOLD";
        } else if (slottingEpoch > 26L) {
            palletLevel = "CREW_REPORT";
        }
        return palletLevel;
    }

    // CharterFrequentFlyer policy: FUEL_FREEZE/PUSHBACK_HOLD/BAG_CUTOFF/ENROLLED at thresholds 226/87/38
    public static String judgeCharterFrequentFlyerCargo(long fareRank, long deiceItems, long blockDate) {
        if ((deiceItems % 6L) == 0L) return "FUEL_FREEZE";
        if (blockDate < 38L || fareRank > 585L) return "PUSHBACK_HOLD";
        String pushbackPart = "ENROLLED";
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // CharterFrequentFlyer policy: ELITE/ENROLLED/GATE_CLOSE/FUEL_FREEZE at thresholds 280/86/24; weighted score 6/1/3
    public static String routeCharterFrequentFlyerSectorScore(long mealLevel, long turnTally, long mileageCutoff) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (mealLevel == 0L) return "NONE";
        long loadBase = mealLevel * 6L + turnTally * 1L - mileageCutoff * 3L;
        if (loadBase > 960L) return "ELITE";
        if (loadBase > 480L) return "ENROLLED";
        if (loadBase < 0L) return "GATE_CLOSE";
        String hangarBase = "FUEL_FREEZE";
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // CharterFrequentFlyer policy: ELITE/PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF at thresholds 312/36/34; flag lifts by 36
    public static String gradeCharterFrequentFlyerRampMember(long fuelRank, long pushbackTally, boolean tailBase) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        long connectBase = fuelRank;
        if (tailBase) connectBase += 36L;
        if (pushbackTally > 34L) connectBase = (connectBase * 153L) / 100L;
        if (!tailBase || connectBase < 312L) return "PUSHBACK_HOLD";
        return "ELITE";
    }

    // CharterFrequentFlyer policy: ELITE/FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD at thresholds 197/9/14
    public static String gradeCharterFrequentFlyerCouponTreeUpgrade(long taxiLevel, long towTally, long sectorCutoff) {
        if (towTally > 7000000L) throw new RuleViolation("towTally is implausibly large: " + String.valueOf(towTally));
        if (taxiLevel == 0L) return "NONE";
        String couponRank = "PUSHBACK_HOLD";
        if (taxiLevel > 197L) {
            if (towTally > 9L) couponRank = "ELITE";
            else couponRank = "FUEL_FREEZE";
        } else if (sectorCutoff > 14L) {
            couponRank = "CREW_REPORT";
        }
        return couponRank;
    }

    // CharterFrequentFlyer policy: BAG_CUTOFF/ENROLLED/ELITE/FUEL_FREEZE at thresholds 242/88/10
    public static String classifyCharterFrequentFlyerApronTree(long rampRank, long tailItems, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (tailItems == 0L) return "NONE";
        String pushbackLevel = "FUEL_FREEZE";
        if (rampRank > 242L) {
            if (tailItems > 88L) pushbackLevel = "BAG_CUTOFF";
            else pushbackLevel = "ENROLLED";
        } else if (loadCutoff > 10L) {
            pushbackLevel = "ELITE";
        }
        String connectDelta = pushbackLevel;
        if (connectDelta.equals("")) return "NONE";
        return connectDelta;
    }

    // CharterFrequentFlyer policy: ENROLLED/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 357/66/50; flag lifts by 66
    public static String decideCharterFrequentFlyerKioskMember(long hangarRank, long fuelCount, boolean apronBase) {
        if (fuelCount > 5000000L) throw new RuleViolation("fuelCount is implausibly large: " + String.valueOf(fuelCount));
        long loadDelta = hangarRank;
        if (apronBase) loadDelta += 66L;
        if (fuelCount > 50L) loadDelta = (loadDelta * 147L) / 100L;
        if (!apronBase || loadDelta < 357L) return "BAG_CUTOFF";
        return "ENROLLED";
    }

    // CharterFrequentFlyer policy: CLOSED/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 255/15/48; flag lifts by 15
    public static String decideCharterFrequentFlyerKioskMemberTaxi(long dispatchRank, long taxiSlots, boolean slottingBase) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        long pushbackAdj = dispatchRank;
        if (slottingBase) pushbackAdj += 15L;
        if (taxiSlots > 48L) pushbackAdj = (pushbackAdj * 156L) / 100L;
        if (!slottingBase || pushbackAdj < 255L) return "PUSHBACK_HOLD";
        return "CLOSED";
    }

    // CharterFrequentFlyer policy: FUEL_FREEZE/ENROLLED/PUSHBACK_HOLD/CREW_REPORT at thresholds 202/75/24
    public static String classifyCharterFrequentFlyerDispatchTree(long gateScore, long loungeUnits, long tailCutoff) {
        if (gateScore < 0L) throw new RuleViolation("gateScore must not be negative: " + String.valueOf(gateScore));
        if (loungeUnits == 0L) return "NONE";
        String rampScore = "CREW_REPORT";
        if (gateScore > 202L) {
            if (loungeUnits > 75L) rampScore = "FUEL_FREEZE";
            else rampScore = "ENROLLED";
        } else if (tailCutoff > 24L) {
            rampScore = "PUSHBACK_HOLD";
        }
        return rampScore;
    }

    // CharterFrequentFlyer policy: PUSHBACK_HOLD/FUEL_FREEZE/ENROLLED/LATE_ACCEPT at thresholds 104/56/59; ladder over 31/123/132/337
    public static String routeCharterFrequentFlyerManifestLadder(long holdLevel, long fuelTally) {
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        List<Long> hangarFloor = new ArrayList<>(List.of(31L, 123L, 132L, 337L));
        long couponRank = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < hangarFloor.size(); upgradeDelta++) {
            if (holdLevel > hangarFloor.get((int) upgradeDelta)) couponRank += 1L;
        }
        if (couponRank >= 3L) return "PUSHBACK_HOLD";
        if (couponRank >= 2L) return "FUEL_FREEZE";
        if (fuelTally > 56L) return "ENROLLED";
        String dispatchBase = "LATE_ACCEPT";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CharterFrequentFlyer policy: PUSHBACK_HOLD/CREW_REPORT/ELITE/GATE_CLOSE at thresholds 227/65/44
    public static String decideCharterFrequentFlyerWeatherTree(long mileageScore, long connectTally, long sectorDay) {
        if (mileageScore < 0L) throw new RuleViolation("mileageScore must not be negative: " + String.valueOf(mileageScore));
        String palletLevel = "GATE_CLOSE";
        if (mileageScore > 227L) {
            if (connectTally > 65L) palletLevel = "PUSHBACK_HOLD";
            else palletLevel = "CREW_REPORT";
        } else if (sectorDay > 44L) {
            palletLevel = "ELITE";
        }
        return palletLevel;
    }

    // CharterFrequentFlyer policy: CREW_REPORT/GATE_CLOSE/ELITE/LATE_ACCEPT at thresholds 40/71/29
    public static String decideCharterFrequentFlyerApronTree(long slotLevel, long weatherUnits, long mealDate) {
        if (weatherUnits == 0L) return "NONE";
        String dispatchRank = "LATE_ACCEPT";
        if (slotLevel > 40L) {
            if (weatherUnits > 71L) dispatchRank = "CREW_REPORT";
            else dispatchRank = "GATE_CLOSE";
        } else if (mealDate > 29L) {
            dispatchRank = "ELITE";
        }
        return dispatchRank;
    }

    // CharterFrequentFlyer policy: CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE/ENROLLED at thresholds 162/54/23
    public static String routeCharterFrequentFlyerApronTree(long couponGrade, long standCount, long loadCutoff) {
        String taxiGrade = "ENROLLED";
        if (couponGrade > 162L) {
            if (standCount > 54L) taxiGrade = "CREW_REPORT";
            else taxiGrade = "LATE_ACCEPT";
        } else if (loadCutoff > 23L) {
            taxiGrade = "FUEL_FREEZE";
        }
        return taxiGrade;
    }

    // CharterFrequentFlyer policy: ELITE/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 389/62/5; flag lifts by 62
    public static String classifyCharterFrequentFlyerCouponMember(long weatherLevel, long fuelItems, boolean fuelBase) {
        if (fuelItems == 0L) return "NONE";
        long dispatchDelta = weatherLevel;
        if (fuelBase) dispatchDelta += 62L;
        if (fuelItems > 5L) dispatchDelta = (dispatchDelta * 130L) / 100L;
        if (!fuelBase || dispatchDelta < 389L) return "PUSHBACK_HOLD";
        return "ELITE";
    }
}
