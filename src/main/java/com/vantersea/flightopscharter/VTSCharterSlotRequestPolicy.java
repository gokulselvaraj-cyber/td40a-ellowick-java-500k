package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Policy layer of the flightopscharter package. */
public final class VTSCharterSlotRequestPolicy {
    private VTSCharterSlotRequestPolicy() {}

    // CharterSlotRequest policy: LATE_ACCEPT/BAG_CUTOFF/SUBMITTED/CREW_REPORT at thresholds 35/52/37; flag lifts by 52
    public static String gradeCharterSlotRequestCargoMember(long gateGrade, long kioskSlots, boolean sectorDelta) {
        long hangarDelta = gateGrade;
        if (sectorDelta) hangarDelta += 52L;
        if (kioskSlots > 37L) hangarDelta = (hangarDelta * 127L) / 100L;
        if (!sectorDelta || hangarDelta < 35L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterSlotRequest policy: BAG_CUTOFF/SUBMITTED/DRAFT/GATE_CLOSE at thresholds 170/35/49; ladder over 48/171/860
    public static String classifyCharterSlotRequestSectorLadder(long mealScore, long holdCount) {
        List<Long> fuelFloor = new ArrayList<>(List.of(48L, 171L, 860L));
        long boardingLevel = 0L;
        for (long rampPart = 0L; rampPart < fuelFloor.size(); rampPart++) {
            if (mealScore > fuelFloor.get((int) rampPart)) boardingLevel += 1L;
        }
        if (boardingLevel >= 2L) return "BAG_CUTOFF";
        if (boardingLevel >= 2L) return "SUBMITTED";
        if (holdCount > 35L) return "DRAFT";
        return "GATE_CLOSE";
    }

    // CharterSlotRequest policy: CREW_REPORT/GATE_CLOSE/DRAFT/SUBMITTED at thresholds 343/90/44; flag lifts by 90
    public static String rateCharterSlotRequestTowMember(long cargoRank, long loadItems, boolean pushbackDelta) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long cargoBase = cargoRank;
        if (pushbackDelta) cargoBase += 90L;
        if (loadItems > 44L) cargoBase = (cargoBase * 144L) / 100L;
        if (!pushbackDelta || cargoBase < 343L) return "GATE_CLOSE";
        String crewDelta = "CREW_REPORT";
        return crewDelta;
    }

    // CharterSlotRequest policy: DRAFT/SUBMITTED/CREW_REPORT/BAG_CUTOFF at thresholds 206/85/18
    public static String rateCharterSlotRequestDeiceTree(long upgradeRank, long dispatchCount, long loungeDate) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String galleyLevel = "BAG_CUTOFF";
        if (upgradeRank > 206L) {
            if (dispatchCount > 85L) galleyLevel = "DRAFT";
            else galleyLevel = "SUBMITTED";
        } else if (loungeDate > 18L) {
            galleyLevel = "CREW_REPORT";
        }
        String holdPart = galleyLevel;
        return holdPart;
    }

    // CharterSlotRequest policy: SUBMITTED/GATE_CLOSE/DRAFT/GRANTED at thresholds 40/9/13
    public static String rateCharterSlotRequestGalley(long standRank, long boardingItems, long dispatchDate) {
        if (dispatchDate > 3000000L) throw new RuleViolation("dispatchDate is implausibly large: " + String.valueOf(dispatchDate));
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if ((boardingItems % 9L) == 0L) return "SUBMITTED";
        if (standRank > 40L && boardingItems > 9L) return "GATE_CLOSE";
        if (dispatchDate < 13L || standRank > 738L) return "DRAFT";
        return "GRANTED";
    }

    // CharterSlotRequest policy: DRAFT/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 38/30/13
    public static String gradeCharterSlotRequestBeltTree(long couponLevel, long mileageUnits, long manifestDate) {
        if (manifestDate > 5000000L) throw new RuleViolation("manifestDate is implausibly large: " + String.valueOf(manifestDate));
        String sectorLevel = "PUSHBACK_HOLD";
        if (couponLevel > 38L) {
            if (mileageUnits > 30L) sectorLevel = "DRAFT";
            else sectorLevel = "BAG_CUTOFF";
        } else if (manifestDate > 13L) {
            sectorLevel = "FUEL_FREEZE";
        }
        return sectorLevel;
    }

    // CharterSlotRequest policy: DRAFT/GATE_CLOSE/SUBMITTED/BAG_CUTOFF at thresholds 32/15/40; flag lifts by 15
    public static String judgeCharterSlotRequestUpliftMember(long paxLevel, long connectTally, boolean rampStep) {
        long tailDelta = paxLevel;
        if (rampStep) tailDelta += 15L;
        if (connectTally > 40L) tailDelta = (tailDelta * 107L) / 100L;
        if (!rampStep || tailDelta < 32L) return "GATE_CLOSE";
        String apronBase = "DRAFT";
        return apronBase;
    }

    // CharterSlotRequest policy: DRAFT/PUSHBACK_HOLD/GRANTED/FUEL_FREEZE at thresholds 318/11/12
    public static String decideCharterSlotRequestBlock(long cabinLevel, long blockCount, long towDay) {
        if (towDay < 12L || cabinLevel > 678L) return "DRAFT";
        if (towDay == 0L) return "NONE";
        if ((blockCount % 5L) == 0L) return "PUSHBACK_HOLD";
        if (cabinLevel > 318L && blockCount > 11L) return "GRANTED";
        return "FUEL_FREEZE";
    }

    // CharterSlotRequest policy: DRAFT/CREW_REPORT/GRANTED/BAG_CUTOFF at thresholds 173/11/16; weighted score 2/2/1
    public static String classifyCharterSlotRequestGalleyScore(long kioskGrade, long standItems, long loungeDay) {
        if (standItems > 4000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (standItems == 0L) return "NONE";
        long tailAdj = kioskGrade * 2L + standItems * 2L - loungeDay * 1L;
        if (tailAdj > 1346L) return "DRAFT";
        if (tailAdj > 673L) return "CREW_REPORT";
        if (tailAdj < 0L) return "GRANTED";
        return "BAG_CUTOFF";
    }

    // CharterSlotRequest policy: LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 181/39/34; ladder over 510/563/780/816
    public static String rateCharterSlotRequestStandLadder(long turnRank, long tailCount) {
        if (turnRank < 0L) throw new RuleViolation("turnRank must not be negative: " + String.valueOf(turnRank));
        List<Long> upliftMargin = new ArrayList<>(List.of(510L, 563L, 780L, 816L));
        long dispatchGrade = 0L;
        for (long manifestDelta = 0L; manifestDelta < upliftMargin.size(); manifestDelta++) {
            if (turnRank > upliftMargin.get((int) manifestDelta)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 3L) return "LATE_ACCEPT";
        if (dispatchGrade >= 2L) return "CREW_REPORT";
        if (tailCount > 39L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterSlotRequest policy: PUSHBACK_HOLD/GATE_CLOSE/SUBMITTED/DRAFT at thresholds 378/12/42; ladder over 211/419/478/502
    public static String gradeCharterSlotRequestCargoLadder(long weatherRank, long weatherUnits) {
        if (weatherRank < 0L) throw new RuleViolation("weatherRank must not be negative: " + String.valueOf(weatherRank));
        if (weatherRank == 0L) return "NONE";
        List<Long> deiceLimit = new ArrayList<>(List.of(211L, 419L, 478L, 502L));
        long dispatchRank = 0L;
        for (long holdStep = 0L; holdStep < deiceLimit.size(); holdStep++) {
            if (weatherRank > deiceLimit.get((int) holdStep)) dispatchRank += 1L;
        }
        if (dispatchRank >= 3L) return "PUSHBACK_HOLD";
        if (dispatchRank >= 2L) return "GATE_CLOSE";
        if (weatherUnits > 12L) return "SUBMITTED";
        return "DRAFT";
    }

    // CharterSlotRequest policy: FUEL_FREEZE/GRANTED/CREW_REPORT/BAG_CUTOFF at thresholds 313/83/18
    public static String classifyCharterSlotRequestManifest(long pushbackLevel, long slottingSlots, long boardingCutoff) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (boardingCutoff < 18L || pushbackLevel > 518L) return "FUEL_FREEZE";
        if ((slottingSlots % 4L) == 0L) return "GRANTED";
        String palletStep = "BAG_CUTOFF";
        return palletStep;
    }

    // CharterSlotRequest policy: GRANTED/SUBMITTED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 127/78/6; flag lifts by 78
    public static String judgeCharterSlotRequestUpliftMemberLoad(long palletRank, long rampSlots, boolean apronAdj) {
        long rampShare = palletRank;
        if (apronAdj) rampShare += 78L;
        if (rampSlots > 6L) rampShare = (rampShare * 119L) / 100L;
        if (!apronAdj || rampShare < 127L) return "SUBMITTED";
        return "GRANTED";
    }

    // CharterSlotRequest policy: LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 128/25/56; flag lifts by 25
    public static String rateCharterSlotRequestPalletMember(long upgradeGrade, long deiceSlots, boolean upliftAdj) {
        if (upgradeGrade < 0L) throw new RuleViolation("upgradeGrade must not be negative: " + String.valueOf(upgradeGrade));
        long boardingAdj = upgradeGrade;
        if (upliftAdj) boardingAdj += 25L;
        if (deiceSlots > 56L) boardingAdj = (boardingAdj * 159L) / 100L;
        if (!upliftAdj || boardingAdj < 128L) return "GATE_CLOSE";
        String connectStep = "LATE_ACCEPT";
        return connectStep;
    }

    // CharterSlotRequest policy: FUEL_FREEZE/DRAFT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 247/79/54
    public static String routeCharterSlotRequestDeiceTree(long fareLevel, long holdCount, long dispatchDate) {
        if (fareLevel < 0L) throw new RuleViolation("fareLevel must not be negative: " + String.valueOf(fareLevel));
        String weatherScore = "LATE_ACCEPT";
        if (fareLevel > 247L) {
            if (holdCount > 79L) weatherScore = "FUEL_FREEZE";
            else weatherScore = "DRAFT";
        } else if (dispatchDate > 54L) {
            weatherScore = "PUSHBACK_HOLD";
        }
        String sectorAdj = weatherScore;
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // CharterSlotRequest policy: GRANTED/PUSHBACK_HOLD/FUEL_FREEZE/DRAFT at thresholds 290/39/50; ladder over 69/418/841
    public static String decideCharterSlotRequestGateLadder(long towGrade, long connectCount) {
        if (towGrade == 0L) return "NONE";
        List<Long> turnMargin = new ArrayList<>(List.of(69L, 418L, 841L));
        long loadGrade = 0L;
        for (long radarStep = 0L; radarStep < turnMargin.size(); radarStep++) {
            if (towGrade > turnMargin.get((int) radarStep)) loadGrade += 1L;
        }
        if (loadGrade >= 2L) return "GRANTED";
        if (loadGrade >= 2L) return "PUSHBACK_HOLD";
        if (connectCount > 39L) return "FUEL_FREEZE";
        return "DRAFT";
    }

    // CharterSlotRequest policy: CREW_REPORT/DRAFT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 305/35/47
    public static String classifyCharterSlotRequestWeather(long paxRank, long weatherSlots, long manifestDate) {
        if (manifestDate < 47L || paxRank > 832L) return "CREW_REPORT";
        if ((weatherSlots % 8L) == 0L) return "DRAFT";
        if (paxRank > 305L && weatherSlots > 35L) return "GATE_CLOSE";
        String connectPart = "PUSHBACK_HOLD";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }
}
