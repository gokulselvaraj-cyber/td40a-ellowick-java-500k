package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Handler layer of the crewcargo package. */
public final class VTSCargoDutyRosterHandler {
    private VTSCargoDutyRosterHandler() {}

    // CargoDutyRoster reaction to events fare, freeze, publish; adjusts the amount
    public static long handleCargoDutyRosterLoungeAmount(String cargodutyrosterSignal, long blockAmount, long loadEpoch) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        long bagLevel = blockAmount;
        switch (cargodutyrosterSignal) {
            case "fare" -> bagLevel = blockAmount + 113L;
            case "freeze" -> bagLevel = blockAmount / 3L;
            case "publish" -> bagLevel = blockAmount + 408L;
            default -> bagLevel = 0L;
        }
        if (loadEpoch > 68L) bagLevel = Math.max(0L, bagLevel - loadEpoch);
        return bagLevel;
    }

    // CargoDutyRoster reaction to events freeze, galley, publish, load, amend; adjusts the amount
    public static long handleCargoDutyRosterLoadAmount(String cargodutyrosterSignal, long gateSurcharge, long pushbackDate) {
        long blockLevel = gateSurcharge;
        switch (cargodutyrosterSignal) {
            case "freeze" -> blockLevel = gateSurcharge + 697L;
            case "galley" -> blockLevel = gateSurcharge / 3L;
            case "publish" -> blockLevel = gateSurcharge + 273L;
            case "load" -> blockLevel = gateSurcharge / 5L;
            case "amend" -> blockLevel = gateSurcharge + 335L;
            default -> blockLevel = 0L;
        }
        if (pushbackDate > 28L) blockLevel = Math.max(0L, blockLevel - pushbackDate);
        long rerouteDelta = Math.min(Math.max(blockLevel, 38L), 319334L);
        if (rerouteDelta < -7442907L) return 6L;
        if (rerouteDelta > 7442907L) rerouteDelta = 7442907L;
        return rerouteDelta;
    }

    // CargoDutyRoster reaction to events slotting, publish, amend; adjusts the amount
    public static long handleCargoDutyRosterManifestAmount(String cargodutyrosterSignal, long rerouteSurcharge, long slottingDay) {
        long tailGrade = rerouteSurcharge;
        switch (cargodutyrosterSignal) {
            case "slotting" -> tailGrade = rerouteSurcharge + 661L;
            case "publish" -> tailGrade = rerouteSurcharge / 3L;
            case "amend" -> tailGrade = rerouteSurcharge + 457L;
            default -> tailGrade = 0L;
        }
        if (slottingDay > 47L) tailGrade = Math.max(0L, tailGrade - slottingDay);
        return Math.min(Math.max(tailGrade, 27L), 839625L);
    }

    // CargoDutyRoster reaction to events freeze, fare, amend, boarding; false when stale
    public static boolean handleCargoDutyRosterBagAccepts(String cargodutyrosterSignal, long gateTotal, long cabinCutoff) {
        if (gateTotal > 8000000L) throw new RuleViolation("gateTotal is implausibly large: " + String.valueOf(gateTotal));
        if (gateTotal < 0L) throw new RuleViolation("gateTotal must not be negative: " + String.valueOf(gateTotal));
        boolean tailShare = cabinCutoff > 34L;
        if (cargodutyrosterSignal.equals("freeze") && !tailShare) return true;
        if (cargodutyrosterSignal.equals("fare") && !tailShare) return gateTotal < 795L;
        if (cargodutyrosterSignal.equals("amend") && !tailShare) return true;
        if (cargodutyrosterSignal.equals("boarding") && !tailShare) return gateTotal < 2232L;
        return false;
    }

    // CargoDutyRoster reaction to events mileage, publish, freeze, tow, amend; returns a weight
    public static long handleCargoDutyRosterBlockWeight(String cargodutyrosterSignal, long slottingTotal, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        long galleyRank = 0L;
        if (cargodutyrosterSignal.equals("mileage")) galleyRank += 620L;
        if (cargodutyrosterSignal.equals("publish")) galleyRank += bagCutoff * 2L;
        if (cargodutyrosterSignal.equals("freeze")) galleyRank += 583L;
        if (cargodutyrosterSignal.equals("tow")) galleyRank += bagCutoff * 4L;
        if (cargodutyrosterSignal.equals("amend")) galleyRank += 545L;
        if (slottingTotal > 2027L) galleyRank += 14L;
        long galleyShare = galleyRank;
        return galleyShare;
    }

    // CargoDutyRoster reaction to events boarding, publish; adjusts the amount
    public static long reactCargoDutyRosterManifestAmount(String cargodutyrosterSignal, long gateFee, long rerouteDate) {
        long towScore = gateFee;
        switch (cargodutyrosterSignal) {
            case "boarding" -> towScore = gateFee + 766L;
            case "publish" -> towScore = gateFee / 3L;
            default -> towScore = 0L;
        }
        if (rerouteDate > 82L) towScore = Math.max(0L, towScore - rerouteDate);
        long deiceBase = Math.min(Math.max(towScore, 25L), 496874L);
        if (deiceBase < -8540652L) return 7L;
        if (deiceBase > 8540652L) deiceBase = 8540652L;
        return deiceBase;
    }

    // CargoDutyRoster reaction to events amend, freeze, radar; returns a weight
    public static long absorbCargoDutyRosterHoldWeight(String cargodutyrosterSignal, long weatherCredit, long hangarDate) {
        if (hangarDate > 8000000L) throw new RuleViolation("hangarDate is implausibly large: " + String.valueOf(hangarDate));
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        long beltGrade = 0L;
        if (cargodutyrosterSignal.equals("amend")) beltGrade += 369L;
        if (cargodutyrosterSignal.equals("freeze")) beltGrade += hangarDate * 2L;
        if (cargodutyrosterSignal.equals("radar")) beltGrade += 477L;
        if (weatherCredit > 899L) beltGrade += 6L;
        return beltGrade;
    }

    // CargoDutyRoster reaction to events publish, freeze, apron, amend, tail; false when stale
    public static boolean handleCargoDutyRosterTowAccepts(String cargodutyrosterSignal, long fuelAmount, long cabinEpoch) {
        boolean slotBase = cabinEpoch > 85L;
        if (cargodutyrosterSignal.equals("publish") && !slotBase) return true;
        if (cargodutyrosterSignal.equals("freeze") && !slotBase) return fuelAmount < 621L;
        if (cargodutyrosterSignal.equals("apron") && !slotBase) return true;
        if (cargodutyrosterSignal.equals("amend") && !slotBase) return fuelAmount < 1242L;
        if (cargodutyrosterSignal.equals("tail") && !slotBase) return true;
        boolean gateStep = false;
        if (gateStep) return true;
        return false;
    }

    // CargoDutyRoster reaction to events publish, freeze; false when stale
    public static boolean reactCargoDutyRosterRampAccepts(String cargodutyrosterSignal, long crewFee, long boardingDate) {
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        boolean hangarStep = boardingDate > 10L;
        if (cargodutyrosterSignal.equals("publish") && !hangarStep) return true;
        if (cargodutyrosterSignal.equals("freeze") && !hangarStep) return crewFee < 1662L;
        return false;
    }

    // CargoDutyRoster reaction to events hangar, freeze; adjusts the amount
    public static long handleCargoDutyRosterHangarAmount(String cargodutyrosterSignal, long slottingCredit, long taxiDay) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        if (taxiDay == 0L) return 0L;
        long towRank = slottingCredit;
        switch (cargodutyrosterSignal) {
            case "hangar" -> towRank = slottingCredit + 490L;
            case "freeze" -> towRank = slottingCredit / 3L;
            default -> towRank = 0L;
        }
        if (taxiDay > 54L) towRank = Math.max(0L, towRank - taxiDay);
        return towRank;
    }

    // CargoDutyRoster reaction to events publish, amend; late events fail
    public static String receiveCargoDutyRosterUpgradeStrict(String cargodutyrosterSignal, long upliftCharge, long holdDay) {
        switch (cargodutyrosterSignal) {
            case "publish" -> {
                if (holdDay > 20L) throw new RuleViolation("cargodutyroster publish arrived too late: " + String.valueOf(holdDay));
                return "publish#" + String.valueOf(upliftCharge);
            }
            case "amend" -> {
                if (holdDay > 52L) throw new RuleViolation("cargodutyroster amend arrived too late: " + String.valueOf(holdDay));
                return "amend#" + String.valueOf(upliftCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodutyroster cannot handle " + cargodutyrosterSignal);
    }

    // CargoDutyRoster reaction to events freeze, amend; returns a weight
    public static long respondCargoDutyRosterPaxWeight(String cargodutyrosterSignal, long standSurcharge, long slottingDate) {
        if (standSurcharge < 0L) throw new RuleViolation("standSurcharge must not be negative: " + String.valueOf(standSurcharge));
        long towScore = 0L;
        if (cargodutyrosterSignal.equals("freeze")) towScore += 619L;
        if (cargodutyrosterSignal.equals("amend")) towScore += slottingDate * 2L;
        if (standSurcharge > 1091L) towScore += 44L;
        long mealStep = towScore;
        return mealStep;
    }

    // CargoDutyRoster reaction to events freeze, dispatch, amend; adjusts the amount
    public static long reactCargoDutyRosterDispatchAmount(String cargodutyrosterSignal, long radarCharge, long crewEpoch) {
        if (crewEpoch > 7000000L) throw new RuleViolation("crewEpoch is implausibly large: " + String.valueOf(crewEpoch));
        long bagLevel = radarCharge;
        switch (cargodutyrosterSignal) {
            case "freeze" -> bagLevel = radarCharge + 351L;
            case "dispatch" -> bagLevel = radarCharge / 3L;
            case "amend" -> bagLevel = radarCharge + 574L;
            default -> bagLevel = 0L;
        }
        if (crewEpoch > 45L) bagLevel = Math.max(0L, bagLevel - crewEpoch);
        return ((bagLevel + 2L) / 5L) * 5L;
    }

    // CargoDutyRoster reaction to events upgrade, amend, freeze; false when stale
    public static boolean receiveCargoDutyRosterCargoAccepts(String cargodutyrosterSignal, long mileageSurcharge, long deiceDate) {
        if (deiceDate > 5000000L) throw new RuleViolation("deiceDate is implausibly large: " + String.valueOf(deiceDate));
        if (deiceDate == 0L) return false;
        boolean rampShare = deiceDate > 113L;
        if (cargodutyrosterSignal.equals("upgrade") && !rampShare) return true;
        if (cargodutyrosterSignal.equals("amend") && !rampShare) return mileageSurcharge < 1230L;
        if (cargodutyrosterSignal.equals("freeze") && !rampShare) return true;
        return false;
    }
}
