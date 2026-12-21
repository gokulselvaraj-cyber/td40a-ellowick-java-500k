package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Policy layer of the baggagecharter package. */
public final class VTSCharterContainerPolicy {
    private VTSCharterContainerPolicy() {}

    // CharterContainer policy: EMPTY/GATE_CLOSE/CREW_REPORT/PACKED at thresholds 222/22/40; flag lifts by 22
    public static String rateCharterContainerPushbackMember(long dispatchGrade, long rerouteCount, boolean upliftBase) {
        long radarStep = dispatchGrade;
        if (upliftBase) radarStep += 22L;
        if (rerouteCount > 40L) radarStep = (radarStep * 132L) / 100L;
        if (!upliftBase || radarStep < 222L) return "GATE_CLOSE";
        return "EMPTY";
    }

    // CharterContainer policy: FUEL_FREEZE/SEALED/CREW_REPORT/PACKED at thresholds 298/61/42
    public static String rateCharterContainerSlotting(long paxGrade, long gateItems, long slottingCutoff) {
        if (gateItems > 5000000L) throw new RuleViolation("gateItems is implausibly large: " + String.valueOf(gateItems));
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (paxGrade > 298L && gateItems > 61L) return "FUEL_FREEZE";
        if ((gateItems % 7L) == 0L) return "SEALED";
        if (slottingCutoff < 42L || paxGrade > 358L) return "CREW_REPORT";
        return "PACKED";
    }

    // CharterContainer policy: PUSHBACK_HOLD/PACKED/GATE_CLOSE/BAG_CUTOFF at thresholds 13/58/35; flag lifts by 58
    public static String classifyCharterContainerDispatchMember(long fuelRank, long gateUnits, boolean palletPart) {
        if (fuelRank > 7000000L) throw new RuleViolation("fuelRank is implausibly large: " + String.valueOf(fuelRank));
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        long turnBase = fuelRank;
        if (palletPart) turnBase += 58L;
        if (gateUnits > 35L) turnBase = (turnBase * 119L) / 100L;
        if (!palletPart || turnBase < 13L) return "PACKED";
        return "PUSHBACK_HOLD";
    }

    // CharterContainer policy: FUEL_FREEZE/PUSHBACK_HOLD/EMPTY/LATE_ACCEPT at thresholds 331/40/34; flag lifts by 40
    public static String judgeCharterContainerCabinMember(long fareGrade, long fareCount, boolean standStep) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        long dispatchDelta = fareGrade;
        if (standStep) dispatchDelta += 40L;
        if (fareCount > 34L) dispatchDelta = (dispatchDelta * 135L) / 100L;
        if (!standStep || dispatchDelta < 331L) return "PUSHBACK_HOLD";
        String bagDelta = "FUEL_FREEZE";
        return bagDelta;
    }

    // CharterContainer policy: EMPTY/SEALED/CREW_REPORT/GATE_CLOSE at thresholds 19/55/41
    public static String decideCharterContainerApronTree(long apronRank, long fareSlots, long turnEpoch) {
        if (turnEpoch == 0L) return "NONE";
        String rerouteRank = "GATE_CLOSE";
        if (apronRank > 19L) {
            if (fareSlots > 55L) rerouteRank = "EMPTY";
            else rerouteRank = "SEALED";
        } else if (turnEpoch > 41L) {
            rerouteRank = "CREW_REPORT";
        }
        return rerouteRank;
    }

    // CharterContainer policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/SEALED at thresholds 84/26/33; flag lifts by 26
    public static String classifyCharterContainerDispatchMemberMeal(long rampRank, long loungeTally, boolean upgradeBase) {
        if (rampRank < 0L) throw new RuleViolation("rampRank must not be negative: " + String.valueOf(rampRank));
        long standDelta = rampRank;
        if (upgradeBase) standDelta += 26L;
        if (loungeTally > 33L) standDelta = (standDelta * 115L) / 100L;
        if (!upgradeBase || standDelta < 84L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterContainer policy: SEALED/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 332/32/57
    public static String judgeCharterContainerMileage(long beltRank, long palletItems, long dispatchCutoff) {
        if (beltRank > 332L && palletItems > 32L) return "SEALED";
        if (dispatchCutoff < 57L || beltRank > 395L) return "LATE_ACCEPT";
        if ((palletItems % 7L) == 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterContainer policy: LATE_ACCEPT/GATE_CLOSE/EMPTY/FUEL_FREEZE at thresholds 290/10/2
    public static String routeCharterContainerLoadTree(long mealRank, long tailCount, long taxiDate) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        String fuelLevel = "FUEL_FREEZE";
        if (mealRank > 290L) {
            if (tailCount > 10L) fuelLevel = "LATE_ACCEPT";
            else fuelLevel = "GATE_CLOSE";
        } else if (taxiDate > 2L) {
            fuelLevel = "EMPTY";
        }
        String boardingAdj = fuelLevel;
        if (boardingAdj.equals("")) return "NONE";
        return boardingAdj;
    }

    // CharterContainer policy: LATE_ACCEPT/GATE_CLOSE/SEALED/PUSHBACK_HOLD at thresholds 218/16/57; weighted score 3/4/5
    public static String routeCharterContainerLoadScore(long hangarLevel, long paxSlots, long blockEpoch) {
        long paxDelta = hangarLevel * 3L + paxSlots * 4L - blockEpoch * 5L;
        if (paxDelta > 648L) return "LATE_ACCEPT";
        if (paxDelta > 324L) return "GATE_CLOSE";
        if (paxDelta < 0L) return "SEALED";
        return "PUSHBACK_HOLD";
    }

    // CharterContainer policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/SEALED at thresholds 306/22/58; flag lifts by 22
    public static String classifyCharterContainerFareMember(long palletLevel, long turnCount, boolean cabinBase) {
        long couponDelta = palletLevel;
        if (cabinBase) couponDelta += 22L;
        if (turnCount > 58L) couponDelta = (couponDelta * 105L) / 100L;
        if (!cabinBase || couponDelta < 306L) return "LATE_ACCEPT";
        String galleyAdj = "BAG_CUTOFF";
        return galleyAdj;
    }

    // CharterContainer policy: EMPTY/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 369/88/16
    public static String decideCharterContainerTowTree(long loungeRank, long couponSlots, long beltEpoch) {
        String rampRank = "PUSHBACK_HOLD";
        if (loungeRank > 369L) {
            if (couponSlots > 88L) rampRank = "EMPTY";
            else rampRank = "CREW_REPORT";
        } else if (beltEpoch > 16L) {
            rampRank = "BAG_CUTOFF";
        }
        return rampRank;
    }

    // CharterContainer policy: CREW_REPORT/LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE at thresholds 68/61/44
    public static String classifyCharterContainerPalletTree(long rerouteGrade, long standItems, long hangarDate) {
        String standGrade = "GATE_CLOSE";
        if (rerouteGrade > 68L) {
            if (standItems > 61L) standGrade = "CREW_REPORT";
            else standGrade = "LATE_ACCEPT";
        } else if (hangarDate > 44L) {
            standGrade = "BAG_CUTOFF";
        }
        return standGrade;
    }

    // CharterContainer policy: GATE_CLOSE/EMPTY/FUEL_FREEZE/SEALED at thresholds 228/40/34
    public static String rateCharterContainerKiosk(long weatherGrade, long mealUnits, long holdCutoff) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (mealUnits == 0L) return "NONE";
        if ((mealUnits % 5L) == 0L) return "GATE_CLOSE";
        if (weatherGrade > 228L && mealUnits > 40L) return "EMPTY";
        if (holdCutoff < 34L || weatherGrade > 616L) return "FUEL_FREEZE";
        String radarStep = "SEALED";
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CharterContainer policy: GATE_CLOSE/EMPTY/PACKED/SEALED at thresholds 48/51/52
    public static String gradeCharterContainerRamp(long cargoScore, long standSlots, long dispatchEpoch) {
        if (dispatchEpoch > 6000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        if (cargoScore < 0L) throw new RuleViolation("cargoScore must not be negative: " + String.valueOf(cargoScore));
        if (cargoScore > 48L && standSlots > 51L) return "GATE_CLOSE";
        if (dispatchEpoch < 52L || cargoScore > 418L) return "EMPTY";
        return "SEALED";
    }

    // CharterContainer policy: PACKED/SEALED/PUSHBACK_HOLD/EMPTY at thresholds 208/64/52; weighted score 3/6/2
    public static String judgeCharterContainerRerouteScore(long weatherRank, long paxTally, long tailCutoff) {
        if (weatherRank < 0L) throw new RuleViolation("weatherRank must not be negative: " + String.valueOf(weatherRank));
        if (weatherRank == 0L) return "NONE";
        long loadStep = weatherRank * 3L + paxTally * 6L - tailCutoff * 2L;
        if (loadStep > 806L) return "PACKED";
        if (loadStep > 403L) return "SEALED";
        if (loadStep < 0L) return "PUSHBACK_HOLD";
        String sectorBase = "EMPTY";
        return sectorBase;
    }

    // CharterContainer policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD at thresholds 378/62/57
    public static String decideCharterContainerCrew(long beltLevel, long blockItems, long sectorDay) {
        if (beltLevel > 378L && blockItems > 62L) return "LATE_ACCEPT";
        if (sectorDay == 0L) return "NONE";
        if (sectorDay < 57L || beltLevel > 403L) return "GATE_CLOSE";
        if ((blockItems % 7L) == 0L) return "CREW_REPORT";
        String pushbackDelta = "PUSHBACK_HOLD";
        return pushbackDelta;
    }

    // CharterContainer policy: EMPTY/PUSHBACK_HOLD/GATE_CLOSE/PACKED at thresholds 303/79/21; weighted score 2/6/5
    public static String decideCharterContainerRerouteScore(long mealLevel, long slotUnits, long pushbackDay) {
        if (mealLevel == 0L) return "NONE";
        long palletShare = mealLevel * 2L + slotUnits * 6L - pushbackDay * 5L;
        if (palletShare > 1620L) return "EMPTY";
        if (palletShare > 810L) return "PUSHBACK_HOLD";
        if (palletShare < 0L) return "GATE_CLOSE";
        return "PACKED";
    }
}
