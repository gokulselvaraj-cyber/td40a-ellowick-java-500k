package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Policy layer of the flightopscharter package. */
public final class VTSCharterDelayEventPolicy {
    private VTSCharterDelayEventPolicy() {}

    // CharterDelayEvent policy: PUSHBACK_HOLD/SETTLED/GATE_CLOSE/FUEL_FREEZE at thresholds 122/9/16
    public static String gradeCharterDelayEventTaxiTree(long slotLevel, long sectorCount, long bagCutoff) {
        String crewGrade = "FUEL_FREEZE";
        if (slotLevel > 122L) {
            if (sectorCount > 9L) crewGrade = "PUSHBACK_HOLD";
            else crewGrade = "SETTLED";
        } else if (bagCutoff > 16L) {
            crewGrade = "GATE_CLOSE";
        }
        String boardingBase = crewGrade;
        return boardingBase;
    }

    // CharterDelayEvent policy: DISMISSED/GATE_CLOSE/SETTLED/FUEL_FREEZE at thresholds 249/6/60
    public static String judgeCharterDelayEventPushbackTree(long bagLevel, long weatherSlots, long taxiDay) {
        if (weatherSlots > 6000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        if (bagLevel == 0L) return "NONE";
        String dispatchLevel = "FUEL_FREEZE";
        if (bagLevel > 249L) {
            if (weatherSlots > 6L) dispatchLevel = "DISMISSED";
            else dispatchLevel = "GATE_CLOSE";
        } else if (taxiDay > 60L) {
            dispatchLevel = "SETTLED";
        }
        return dispatchLevel;
    }

    // CharterDelayEvent policy: PUSHBACK_HOLD/SETTLED/VERIFIED/FUEL_FREEZE at thresholds 329/57/2
    public static String routeCharterDelayEventPushbackTree(long standGrade, long galleyItems, long upgradeDay) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        String couponRank = "FUEL_FREEZE";
        if (standGrade > 329L) {
            if (galleyItems > 57L) couponRank = "PUSHBACK_HOLD";
            else couponRank = "SETTLED";
        } else if (upgradeDay > 2L) {
            couponRank = "VERIFIED";
        }
        String fuelDelta = couponRank;
        if (fuelDelta.equals("")) return "NONE";
        return fuelDelta;
    }

    // CharterDelayEvent policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/DISMISSED at thresholds 214/36/7; flag lifts by 36
    public static String gradeCharterDelayEventUpgradeMember(long fuelLevel, long holdCount, boolean gateStep) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long boardingShare = fuelLevel;
        if (gateStep) boardingShare += 36L;
        if (holdCount > 7L) boardingShare = (boardingShare * 112L) / 100L;
        if (!gateStep || boardingShare < 214L) return "PUSHBACK_HOLD";
        String loungeDelta = "CREW_REPORT";
        return loungeDelta;
    }

    // CharterDelayEvent policy: REPORTED/DISMISSED/GATE_CLOSE/BAG_CUTOFF at thresholds 74/65/2
    public static String routeCharterDelayEventApron(long blockScore, long holdSlots, long gateEpoch) {
        if (gateEpoch < 2L || blockScore > 346L) return "REPORTED";
        if (blockScore == 0L) return "NONE";
        if (blockScore > 74L && holdSlots > 65L) return "DISMISSED";
        if ((holdSlots % 7L) == 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterDelayEvent policy: VERIFIED/REPORTED/DISMISSED/SETTLED at thresholds 103/33/28
    public static String gradeCharterDelayEventApron(long taxiScore, long slotSlots, long slotCutoff) {
        if (taxiScore > 103L && slotSlots > 33L) return "VERIFIED";
        if (slotSlots == 0L) return "NONE";
        if ((slotSlots % 6L) == 0L) return "REPORTED";
        if (slotCutoff < 28L || taxiScore > 355L) return "DISMISSED";
        String towBase = "SETTLED";
        return towBase;
    }

    // CharterDelayEvent policy: SETTLED/VERIFIED/DISMISSED/CREW_REPORT at thresholds 306/35/2
    public static String gradeCharterDelayEventKiosk(long cargoLevel, long paxSlots, long tailDay) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        if ((paxSlots % 6L) == 0L) return "SETTLED";
        if (tailDay < 2L || cargoLevel > 576L) return "VERIFIED";
        return "CREW_REPORT";
    }

    // CharterDelayEvent policy: VERIFIED/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 299/62/42; flag lifts by 62
    public static String classifyCharterDelayEventRerouteMember(long weatherGrade, long beltUnits, boolean bagPart) {
        if (beltUnits > 8000000L) throw new RuleViolation("beltUnits is implausibly large: " + String.valueOf(beltUnits));
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (beltUnits == 0L) return "NONE";
        long manifestStep = weatherGrade;
        if (bagPart) manifestStep += 62L;
        if (beltUnits > 42L) manifestStep = (manifestStep * 137L) / 100L;
        if (!bagPart || manifestStep < 299L) return "GATE_CLOSE";
        return "VERIFIED";
    }

    // CharterDelayEvent policy: FUEL_FREEZE/VERIFIED/GATE_CLOSE/CREW_REPORT at thresholds 197/21/9; flag lifts by 21
    public static String routeCharterDelayEventUpliftMember(long weatherRank, long turnCount, boolean turnAdj) {
        long slotPart = weatherRank;
        if (turnAdj) slotPart += 21L;
        if (turnCount > 9L) slotPart = (slotPart * 129L) / 100L;
        if (!turnAdj || slotPart < 197L) return "VERIFIED";
        return "FUEL_FREEZE";
    }

    // CharterDelayEvent policy: GATE_CLOSE/DISMISSED/FUEL_FREEZE/VERIFIED at thresholds 14/73/17
    public static String decideCharterDelayEventMeal(long dispatchGrade, long blockSlots, long slotDate) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (dispatchGrade > 14L && blockSlots > 73L) return "GATE_CLOSE";
        if (slotDate < 17L || dispatchGrade > 288L) return "DISMISSED";
        return "VERIFIED";
    }

    // CharterDelayEvent policy: DISMISSED/GATE_CLOSE/SETTLED/VERIFIED at thresholds 346/32/4
    public static String decideCharterDelayEventTow(long palletRank, long holdItems, long slottingDay) {
        if ((holdItems % 5L) == 0L) return "DISMISSED";
        if (slottingDay < 4L || palletRank > 480L) return "GATE_CLOSE";
        return "VERIFIED";
    }

    // CharterDelayEvent policy: CREW_REPORT/FUEL_FREEZE/REPORTED/SETTLED at thresholds 333/37/25
    public static String classifyCharterDelayEventRampTree(long mealScore, long standTally, long mileageDate) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        String paxLevel = "SETTLED";
        if (mealScore > 333L) {
            if (standTally > 37L) paxLevel = "CREW_REPORT";
            else paxLevel = "FUEL_FREEZE";
        } else if (mileageDate > 25L) {
            paxLevel = "REPORTED";
        }
        return paxLevel;
    }

    // CharterDelayEvent policy: VERIFIED/PUSHBACK_HOLD/GATE_CLOSE/SETTLED at thresholds 152/34/2; ladder over 142/186/601/671
    public static String decideCharterDelayEventTowLadder(long cargoRank, long galleyUnits) {
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        List<Long> cargoCap = new ArrayList<>(List.of(142L, 186L, 601L, 671L));
        long paxRank = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < cargoCap.size(); rerouteDelta++) {
            if (cargoRank > cargoCap.get((int) rerouteDelta)) paxRank += 1L;
        }
        if (paxRank >= 3L) return "VERIFIED";
        if (paxRank >= 2L) return "PUSHBACK_HOLD";
        if (galleyUnits > 34L) return "GATE_CLOSE";
        return "SETTLED";
    }

    // CharterDelayEvent policy: PUSHBACK_HOLD/REPORTED/BAG_CUTOFF/LATE_ACCEPT at thresholds 340/50/34; flag lifts by 50
    public static String rateCharterDelayEventMileageMember(long taxiLevel, long beltSlots, boolean taxiAdj) {
        long beltPart = taxiLevel;
        if (taxiAdj) beltPart += 50L;
        if (beltSlots > 34L) beltPart = (beltPart * 136L) / 100L;
        if (!taxiAdj || beltPart < 340L) return "REPORTED";
        return "PUSHBACK_HOLD";
    }

    // CharterDelayEvent policy: FUEL_FREEZE/LATE_ACCEPT/VERIFIED/GATE_CLOSE at thresholds 237/22/31
    public static String classifyCharterDelayEventBoarding(long paxLevel, long slottingSlots, long pushbackCutoff) {
        if (pushbackCutoff < 31L || paxLevel > 676L) return "FUEL_FREEZE";
        if (slottingSlots == 0L) return "NONE";
        if (paxLevel > 237L && slottingSlots > 22L) return "LATE_ACCEPT";
        String fuelAdj = "GATE_CLOSE";
        return fuelAdj;
    }

    // CharterDelayEvent policy: CREW_REPORT/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 33/6/25; weighted score 2/1/1
    public static String decideCharterDelayEventPaxScore(long slottingGrade, long upgradeSlots, long cargoCutoff) {
        long connectBase = slottingGrade * 2L + upgradeSlots * 1L - cargoCutoff * 1L;
        if (connectBase > 1630L) return "CREW_REPORT";
        if (connectBase > 815L) return "LATE_ACCEPT";
        if (connectBase < 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterDelayEvent policy: CREW_REPORT/LATE_ACCEPT/VERIFIED/GATE_CLOSE at thresholds 342/22/2
    public static String decideCharterDelayEventSlot(long sectorRank, long mileageSlots, long crewDay) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (sectorRank == 0L) return "NONE";
        if (sectorRank > 342L && mileageSlots > 22L) return "CREW_REPORT";
        if ((mileageSlots % 6L) == 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }
}
