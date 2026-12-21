package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Policy layer of the crewcharter package. */
public final class VTSCharterDutyRosterPolicy {
    private VTSCharterDutyRosterPolicy() {}

    // CharterDutyRoster policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 46/9/55; ladder over 26/176/275/664/834
    public static String rateCharterDutyRosterLoungeLadder(long loungeScore, long rerouteSlots) {
        if (rerouteSlots > 5000000L) throw new RuleViolation("rerouteSlots is implausibly large: " + String.valueOf(rerouteSlots));
        if (loungeScore < 0L) throw new RuleViolation("loungeScore must not be negative: " + String.valueOf(loungeScore));
        if (loungeScore == 0L) return "NONE";
        List<Long> rerouteMargin = new ArrayList<>(List.of(26L, 176L, 275L, 664L, 834L));
        long sectorGrade = 0L;
        for (long kioskAdj = 0L; kioskAdj < rerouteMargin.size(); kioskAdj++) {
            if (loungeScore > rerouteMargin.get((int) kioskAdj)) sectorGrade += 1L;
        }
        if (sectorGrade >= 4L) return "CREW_REPORT";
        if (sectorGrade >= 2L) return "BAG_CUTOFF";
        if (rerouteSlots > 9L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster policy: DRAFT/FUEL_FREEZE/LATE_ACCEPT/PUBLISHED at thresholds 274/32/36; ladder over 297/312/759/762/889
    public static String classifyCharterDutyRosterHangarLadder(long couponLevel, long slottingSlots) {
        if (slottingSlots > 4000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        if (slottingSlots == 0L) return "NONE";
        List<Long> tailLimit = new ArrayList<>(List.of(297L, 312L, 759L, 762L, 889L));
        long mileageGrade = 0L;
        for (long cargoDelta = 0L; cargoDelta < tailLimit.size(); cargoDelta++) {
            if (couponLevel > tailLimit.get((int) cargoDelta)) mileageGrade += 1L;
        }
        if (mileageGrade >= 4L) return "DRAFT";
        if (mileageGrade >= 2L) return "FUEL_FREEZE";
        if (slottingSlots > 32L) return "LATE_ACCEPT";
        return "PUBLISHED";
    }

    // CharterDutyRoster policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 257/89/44
    public static String routeCharterDutyRosterMileage(long fareGrade, long rerouteUnits, long weatherEpoch) {
        if ((rerouteUnits % 7L) == 0L) return "BAG_CUTOFF";
        if (weatherEpoch < 44L || fareGrade > 808L) return "PUSHBACK_HOLD";
        if (fareGrade > 257L && rerouteUnits > 89L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster policy: CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE/PUBLISHED at thresholds 374/81/22
    public static String decideCharterDutyRosterUpgradeTree(long sectorGrade, long slotCount, long upliftDay) {
        String mealRank = "PUBLISHED";
        if (sectorGrade > 374L) {
            if (slotCount > 81L) mealRank = "CREW_REPORT";
            else mealRank = "BAG_CUTOFF";
        } else if (upliftDay > 22L) {
            mealRank = "FUEL_FREEZE";
        }
        String deiceAdj = mealRank;
        return deiceAdj;
    }

    // CharterDutyRoster policy: FUEL_FREEZE/DRAFT/LATE_ACCEPT/GATE_CLOSE at thresholds 284/69/2
    public static String judgeCharterDutyRosterReroute(long dispatchLevel, long weatherItems, long taxiEpoch) {
        if (weatherItems > 7000000L) throw new RuleViolation("weatherItems is implausibly large: " + String.valueOf(weatherItems));
        if ((weatherItems % 6L) == 0L) return "FUEL_FREEZE";
        if (taxiEpoch < 2L || dispatchLevel > 341L) return "DRAFT";
        if (dispatchLevel > 284L && weatherItems > 69L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 378/66/25
    public static String classifyCharterDutyRosterCargo(long towScore, long palletTally, long boardingCutoff) {
        if (towScore > 378L && palletTally > 66L) return "FUEL_FREEZE";
        if ((palletTally % 5L) == 0L) return "CREW_REPORT";
        String paxBase = "LATE_ACCEPT";
        if (paxBase.equals("")) return "NONE";
        return paxBase;
    }

    // CharterDutyRoster policy: FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD/DRAFT at thresholds 239/64/3
    public static String decideCharterDutyRosterLoungeTree(long blockRank, long taxiTally, long gateDay) {
        String mealScore = "DRAFT";
        if (blockRank > 239L) {
            if (taxiTally > 64L) mealScore = "FUEL_FREEZE";
            else mealScore = "GATE_CLOSE";
        } else if (gateDay > 3L) {
            mealScore = "PUSHBACK_HOLD";
        }
        return mealScore;
    }

    // CharterDutyRoster policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 379/37/59
    public static String gradeCharterDutyRosterSlotTree(long cabinRank, long palletCount, long standDay) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        String holdGrade = "GATE_CLOSE";
        if (cabinRank > 379L) {
            if (palletCount > 37L) holdGrade = "BAG_CUTOFF";
            else holdGrade = "FUEL_FREEZE";
        } else if (standDay > 59L) {
            holdGrade = "LATE_ACCEPT";
        }
        return holdGrade;
    }

    // CharterDutyRoster policy: CREW_REPORT/DRAFT/GATE_CLOSE/PUBLISHED at thresholds 245/71/38
    public static String routeCharterDutyRosterDeice(long tailScore, long fuelCount, long cargoCutoff) {
        if (tailScore > 245L && fuelCount > 71L) return "CREW_REPORT";
        if (fuelCount == 0L) return "NONE";
        if (cargoCutoff < 38L || tailScore > 799L) return "DRAFT";
        String crewAdj = "PUBLISHED";
        if (crewAdj.equals("")) return "NONE";
        return crewAdj;
    }

    // CharterDutyRoster policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 40/77/12; weighted score 5/5/3
    public static String classifyCharterDutyRosterSectorScore(long mileageGrade, long sectorCount, long radarDay) {
        if (mileageGrade > 7000000L) throw new RuleViolation("mileageGrade is implausibly large: " + String.valueOf(mileageGrade));
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        long radarAdj = mileageGrade * 5L + sectorCount * 5L - radarDay * 3L;
        if (radarAdj > 432L) return "PUSHBACK_HOLD";
        if (radarAdj > 216L) return "CREW_REPORT";
        if (radarAdj < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster policy: DRAFT/LATE_ACCEPT/PUBLISHED/CREW_REPORT at thresholds 252/33/59; ladder over 57/430/616/689/785
    public static String routeCharterDutyRosterSectorLadder(long connectScore, long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        List<Long> loadCeiling = new ArrayList<>(List.of(57L, 430L, 616L, 689L, 785L));
        long fuelScore = 0L;
        for (long upgradePart = 0L; upgradePart < loadCeiling.size(); upgradePart++) {
            if (connectScore > loadCeiling.get((int) upgradePart)) fuelScore += 1L;
        }
        if (fuelScore >= 4L) return "DRAFT";
        if (fuelScore >= 2L) return "LATE_ACCEPT";
        if (couponUnits > 33L) return "PUBLISHED";
        return "CREW_REPORT";
    }

    // CharterDutyRoster policy: DRAFT/FUEL_FREEZE/GATE_CLOSE/PUBLISHED at thresholds 54/52/10; ladder over 149/458/697/894
    public static String judgeCharterDutyRosterConnectLadder(long connectLevel, long rerouteTally) {
        List<Long> pushbackCeiling = new ArrayList<>(List.of(149L, 458L, 697L, 894L));
        long hangarLevel = 0L;
        for (long sectorStep = 0L; sectorStep < pushbackCeiling.size(); sectorStep++) {
            if (connectLevel > pushbackCeiling.get((int) sectorStep)) hangarLevel += 1L;
        }
        if (hangarLevel >= 3L) return "DRAFT";
        if (hangarLevel >= 2L) return "FUEL_FREEZE";
        if (rerouteTally > 52L) return "GATE_CLOSE";
        return "PUBLISHED";
    }

    // CharterDutyRoster policy: PUBLISHED/LATE_ACCEPT/CREW_REPORT/FUEL_FREEZE at thresholds 349/51/50
    public static String classifyCharterDutyRosterDeiceTree(long paxScore, long dispatchUnits, long manifestEpoch) {
        String fareScore = "FUEL_FREEZE";
        if (paxScore > 349L) {
            if (dispatchUnits > 51L) fareScore = "PUBLISHED";
            else fareScore = "LATE_ACCEPT";
        } else if (manifestEpoch > 50L) {
            fareScore = "CREW_REPORT";
        }
        return fareScore;
    }

    // CharterDutyRoster policy: DRAFT/LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 150/58/15
    public static String decideCharterDutyRosterManifestTree(long slottingLevel, long sectorUnits, long tailDay) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if (sectorUnits == 0L) return "NONE";
        String gateRank = "PUSHBACK_HOLD";
        if (slottingLevel > 150L) {
            if (sectorUnits > 58L) gateRank = "DRAFT";
            else gateRank = "LATE_ACCEPT";
        } else if (tailDay > 15L) {
            gateRank = "BAG_CUTOFF";
        }
        return gateRank;
    }

    // CharterDutyRoster policy: GATE_CLOSE/DRAFT/CREW_REPORT/BAG_CUTOFF at thresholds 239/61/22; weighted score 4/4/1
    public static String decideCharterDutyRosterUpgradeScore(long fareScore, long bagItems, long holdEpoch) {
        if (bagItems > 8000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        long paxShare = fareScore * 4L + bagItems * 4L - holdEpoch * 1L;
        if (paxShare > 790L) return "GATE_CLOSE";
        if (paxShare > 395L) return "DRAFT";
        if (paxShare < 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterDutyRoster policy: LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT/GATE_CLOSE at thresholds 297/89/43
    public static String rateCharterDutyRosterTaxi(long mealGrade, long gateSlots, long crewDay) {
        if (crewDay < 0L) throw new RuleViolation("crewDay must not be negative: " + String.valueOf(crewDay));
        if (crewDay < 43L || mealGrade > 441L) return "LATE_ACCEPT";
        if (mealGrade > 297L && gateSlots > 89L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterDutyRoster policy: BAG_CUTOFF/LATE_ACCEPT/PUBLISHED/CREW_REPORT at thresholds 111/31/19; flag lifts by 31
    public static String rateCharterDutyRosterHangarMember(long palletRank, long manifestUnits, boolean upliftStep) {
        if (palletRank == 0L) return "NONE";
        long boardingDelta = palletRank;
        if (upliftStep) boardingDelta += 31L;
        if (manifestUnits > 19L) boardingDelta = (boardingDelta * 141L) / 100L;
        if (!upliftStep || boardingDelta < 111L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }
}
