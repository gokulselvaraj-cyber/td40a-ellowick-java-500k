package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Policy layer of the controlcargo package. */
public final class VTSCargoWeatherBriefPolicy {
    private VTSCargoWeatherBriefPolicy() {}

    // CargoWeatherBrief policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE at thresholds 75/20/28
    public static String classifyCargoWeatherBriefCargoTree(long mealLevel, long towSlots, long dispatchDay) {
        String dispatchGrade = "FUEL_FREEZE";
        if (mealLevel > 75L) {
            if (towSlots > 20L) dispatchGrade = "LATE_ACCEPT";
            else dispatchGrade = "BAG_CUTOFF";
        } else if (dispatchDay > 28L) {
            dispatchGrade = "CREW_REPORT";
        }
        String upgradeAdj = dispatchGrade;
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // CargoWeatherBrief policy: ACKED/OLD/CREW_REPORT/GATE_CLOSE at thresholds 190/12/30
    public static String judgeCargoWeatherBriefTaxiTree(long kioskRank, long fareTally, long weatherDay) {
        if (kioskRank < 0L) throw new RuleViolation("kioskRank must not be negative: " + String.valueOf(kioskRank));
        if (kioskRank == 0L) return "NONE";
        String upliftRank = "GATE_CLOSE";
        if (kioskRank > 190L) {
            if (fareTally > 12L) upliftRank = "ACKED";
            else upliftRank = "OLD";
        } else if (weatherDay > 30L) {
            upliftRank = "CREW_REPORT";
        }
        return upliftRank;
    }

    // CargoWeatherBrief policy: OLD/PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF at thresholds 256/83/55; weighted score 6/5/2
    public static String gradeCargoWeatherBriefPalletScore(long standGrade, long mealItems, long paxEpoch) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long slottingStep = standGrade * 6L + mealItems * 5L - paxEpoch * 2L;
        if (slottingStep > 594L) return "OLD";
        if (slottingStep > 297L) return "PUSHBACK_HOLD";
        if (slottingStep < 0L) return "LATE_ACCEPT";
        String mealAdj = "BAG_CUTOFF";
        return mealAdj;
    }

    // CargoWeatherBrief policy: PUSHBACK_HOLD/LATE_ACCEPT/ACKED/FUEL_FREEZE at thresholds 344/13/39
    public static String decideCargoWeatherBriefPaxTree(long paxLevel, long hangarItems, long fareCutoff) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        String towRank = "FUEL_FREEZE";
        if (paxLevel > 344L) {
            if (hangarItems > 13L) towRank = "PUSHBACK_HOLD";
            else towRank = "LATE_ACCEPT";
        } else if (fareCutoff > 39L) {
            towRank = "ACKED";
        }
        String upliftAdj = towRank;
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // CargoWeatherBrief policy: PUSHBACK_HOLD/ACKED/CREW_REPORT/LATE_ACCEPT at thresholds 18/51/55; flag lifts by 51
    public static String classifyCargoWeatherBriefFareMember(long gateLevel, long rerouteTally, boolean kioskStep) {
        long connectAdj = gateLevel;
        if (kioskStep) connectAdj += 51L;
        if (rerouteTally > 55L) connectAdj = (connectAdj * 135L) / 100L;
        if (!kioskStep || connectAdj < 18L) return "ACKED";
        String tailBase = "PUSHBACK_HOLD";
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // CargoWeatherBrief policy: OLD/PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF at thresholds 12/87/50; ladder over 187/383/446/801
    public static String judgeCargoWeatherBriefFareLadder(long rerouteLevel, long standItems) {
        if (standItems == 0L) return "NONE";
        List<Long> beltMargin = new ArrayList<>(List.of(187L, 383L, 446L, 801L));
        long upliftGrade = 0L;
        for (long tailDelta = 0L; tailDelta < beltMargin.size(); tailDelta++) {
            if (rerouteLevel > beltMargin.get((int) tailDelta)) upliftGrade += 1L;
        }
        if (upliftGrade >= 3L) return "OLD";
        if (upliftGrade >= 2L) return "PUSHBACK_HOLD";
        if (standItems > 87L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoWeatherBrief policy: PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF/OLD at thresholds 65/70/56; flag lifts by 70
    public static String routeCargoWeatherBriefUpliftMember(long gateRank, long connectUnits, boolean dispatchPart) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        long tailPart = gateRank;
        if (dispatchPart) tailPart += 70L;
        if (connectUnits > 56L) tailPart = (tailPart * 105L) / 100L;
        if (!dispatchPart || tailPart < 65L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoWeatherBrief policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 94/12/36; flag lifts by 12
    public static String rateCargoWeatherBriefUpgradeMember(long paxScore, long crewCount, boolean loungeShare) {
        long dispatchBase = paxScore;
        if (loungeShare) dispatchBase += 12L;
        if (crewCount > 36L) dispatchBase = (dispatchBase * 120L) / 100L;
        if (!loungeShare || dispatchBase < 94L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoWeatherBrief policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/OLD at thresholds 298/65/37; flag lifts by 65
    public static String decideCargoWeatherBriefRadarMember(long holdScore, long loadTally, boolean turnStep) {
        long palletDelta = holdScore;
        if (turnStep) palletDelta += 65L;
        if (loadTally > 37L) palletDelta = (palletDelta * 146L) / 100L;
        if (!turnStep || palletDelta < 298L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoWeatherBrief policy: ISSUED/ACKED/OLD/LATE_ACCEPT at thresholds 255/40/50; flag lifts by 40
    public static String judgeCargoWeatherBriefBagMember(long boardingScore, long beltCount, boolean holdDelta) {
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        long turnPart = boardingScore;
        if (holdDelta) turnPart += 40L;
        if (beltCount > 50L) turnPart = (turnPart * 107L) / 100L;
        if (!holdDelta || turnPart < 255L) return "ACKED";
        return "ISSUED";
    }

    // CargoWeatherBrief policy: FUEL_FREEZE/ACKED/CREW_REPORT/ISSUED at thresholds 361/46/52
    public static String rateCargoWeatherBriefGalley(long holdGrade, long mileageSlots, long mealCutoff) {
        if (holdGrade < 0L) throw new RuleViolation("holdGrade must not be negative: " + String.valueOf(holdGrade));
        if ((mileageSlots % 8L) == 0L) return "FUEL_FREEZE";
        if (mealCutoff < 52L || holdGrade > 371L) return "ACKED";
        if (holdGrade > 361L && mileageSlots > 46L) return "CREW_REPORT";
        return "ISSUED";
    }

    // CargoWeatherBrief policy: PUSHBACK_HOLD/ACKED/BAG_CUTOFF/FUEL_FREEZE at thresholds 369/76/43
    public static String rateCargoWeatherBriefSlot(long crewLevel, long apronCount, long towDate) {
        if (towDate > 5000000L) throw new RuleViolation("towDate is implausibly large: " + String.valueOf(towDate));
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        if (crewLevel == 0L) return "NONE";
        if (crewLevel > 369L && apronCount > 76L) return "PUSHBACK_HOLD";
        if ((apronCount % 7L) == 0L) return "ACKED";
        if (towDate < 43L || crewLevel > 807L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoWeatherBrief policy: ISSUED/GATE_CLOSE/OLD/CREW_REPORT at thresholds 186/45/39
    public static String routeCargoWeatherBriefDispatch(long mileageRank, long radarCount, long tailCutoff) {
        if (tailCutoff < 39L || mileageRank > 815L) return "ISSUED";
        if (radarCount == 0L) return "NONE";
        if ((radarCount % 8L) == 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoWeatherBrief policy: PUSHBACK_HOLD/ISSUED/ACKED/LATE_ACCEPT at thresholds 76/70/30; weighted score 2/5/1
    public static String classifyCargoWeatherBriefLoadScore(long couponScore, long palletItems, long standEpoch) {
        long taxiAdj = couponScore * 2L + palletItems * 5L - standEpoch * 1L;
        if (taxiAdj > 682L) return "PUSHBACK_HOLD";
        if (taxiAdj > 341L) return "ISSUED";
        if (taxiAdj < 0L) return "ACKED";
        String slotDelta = "LATE_ACCEPT";
        return slotDelta;
    }

    // CargoWeatherBrief policy: CREW_REPORT/OLD/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 120/6/4
    public static String routeCargoWeatherBriefDeiceTree(long upliftLevel, long mileageUnits, long apronEpoch) {
        if (mileageUnits == 0L) return "NONE";
        String hangarGrade = "BAG_CUTOFF";
        if (upliftLevel > 120L) {
            if (mileageUnits > 6L) hangarGrade = "CREW_REPORT";
            else hangarGrade = "OLD";
        } else if (apronEpoch > 4L) {
            hangarGrade = "PUSHBACK_HOLD";
        }
        return hangarGrade;
    }

    // CargoWeatherBrief policy: ACKED/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 278/87/28; flag lifts by 87
    public static String gradeCargoWeatherBriefMileageMember(long palletGrade, long tailTally, boolean reroutePart) {
        if (tailTally == 0L) return "NONE";
        long towBase = palletGrade;
        if (reroutePart) towBase += 87L;
        if (tailTally > 28L) towBase = (towBase * 137L) / 100L;
        if (!reroutePart || towBase < 278L) return "FUEL_FREEZE";
        return "ACKED";
    }

    // CargoWeatherBrief policy: GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE/ISSUED at thresholds 166/15/35; weighted score 2/4/4
    public static String decideCargoWeatherBriefDispatchScore(long turnScore, long fuelUnits, long blockEpoch) {
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        long rampAdj = turnScore * 2L + fuelUnits * 4L - blockEpoch * 4L;
        if (rampAdj > 780L) return "GATE_CLOSE";
        if (rampAdj > 390L) return "PUSHBACK_HOLD";
        if (rampAdj < 0L) return "FUEL_FREEZE";
        String weatherStep = "ISSUED";
        return weatherStep;
    }
}
