package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Policy layer of the flightopscharter package. */
public final class VTSCharterAircraftPolicy {
    private VTSCharterAircraftPolicy() {}

    // CharterAircraft policy: GATE_CLOSE/CREW_REPORT/ACTIVE/PUSHBACK_HOLD at thresholds 129/42/12
    public static String rateCharterAircraftCabinTree(long galleyLevel, long fareCount, long bagDate) {
        if (bagDate > 3000000L) throw new RuleViolation("bagDate is implausibly large: " + String.valueOf(bagDate));
        String palletScore = "PUSHBACK_HOLD";
        if (galleyLevel > 129L) {
            if (fareCount > 42L) palletScore = "GATE_CLOSE";
            else palletScore = "CREW_REPORT";
        } else if (bagDate > 12L) {
            palletScore = "ACTIVE";
        }
        return palletScore;
    }

    // CharterAircraft policy: RETIRED/GROUNDED/FUEL_FREEZE/ACTIVE at thresholds 309/17/13
    public static String classifyCharterAircraftManifestTree(long fuelRank, long manifestUnits, long slotDate) {
        if (fuelRank < 0L) throw new RuleViolation("fuelRank must not be negative: " + String.valueOf(fuelRank));
        if (slotDate == 0L) return "NONE";
        String dispatchRank = "ACTIVE";
        if (fuelRank > 309L) {
            if (manifestUnits > 17L) dispatchRank = "RETIRED";
            else dispatchRank = "GROUNDED";
        } else if (slotDate > 13L) {
            dispatchRank = "FUEL_FREEZE";
        }
        String farePart = dispatchRank;
        return farePart;
    }

    // CharterAircraft policy: PUSHBACK_HOLD/CREW_REPORT/GROUNDED/ACTIVE at thresholds 209/26/18; weighted score 5/7/3
    public static String routeCharterAircraftConnectScore(long upgradeLevel, long holdCount, long palletDay) {
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        if (palletDay == 0L) return "NONE";
        long hangarStep = upgradeLevel * 5L + holdCount * 7L - palletDay * 3L;
        if (hangarStep > 808L) return "PUSHBACK_HOLD";
        if (hangarStep > 404L) return "CREW_REPORT";
        if (hangarStep < 0L) return "GROUNDED";
        return "ACTIVE";
    }

    // CharterAircraft policy: RETIRED/ACTIVE/LATE_ACCEPT/BAG_CUTOFF at thresholds 224/75/57
    public static String judgeCharterAircraftSectorTree(long apronScore, long fareSlots, long dispatchDay) {
        String weatherGrade = "BAG_CUTOFF";
        if (apronScore > 224L) {
            if (fareSlots > 75L) weatherGrade = "RETIRED";
            else weatherGrade = "ACTIVE";
        } else if (dispatchDay > 57L) {
            weatherGrade = "LATE_ACCEPT";
        }
        String holdPart = weatherGrade;
        return holdPart;
    }

    // CharterAircraft policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 228/29/49; weighted score 6/2/3
    public static String gradeCharterAircraftConnectScore(long loungeLevel, long beltUnits, long standCutoff) {
        long reroutePart = loungeLevel * 6L + beltUnits * 2L - standCutoff * 3L;
        if (reroutePart > 1202L) return "CREW_REPORT";
        if (reroutePart > 601L) return "BAG_CUTOFF";
        if (reroutePart < 0L) return "LATE_ACCEPT";
        String rampPart = "GATE_CLOSE";
        return rampPart;
    }

    // CharterAircraft policy: GATE_CLOSE/PUSHBACK_HOLD/ACTIVE/RETIRED at thresholds 311/27/14; weighted score 3/5/3
    public static String classifyCharterAircraftHoldScore(long upliftScore, long weatherItems, long turnDate) {
        if (turnDate < 0L) throw new RuleViolation("turnDate must not be negative: " + String.valueOf(turnDate));
        if (upliftScore == 0L) return "NONE";
        long slotDelta = upliftScore * 3L + weatherItems * 5L - turnDate * 3L;
        if (slotDelta > 1720L) return "GATE_CLOSE";
        if (slotDelta > 860L) return "PUSHBACK_HOLD";
        if (slotDelta < 0L) return "ACTIVE";
        return "RETIRED";
    }

    // CharterAircraft policy: GATE_CLOSE/FUEL_FREEZE/ACTIVE/PUSHBACK_HOLD at thresholds 195/24/38; weighted score 3/6/4
    public static String rateCharterAircraftDeiceScore(long rerouteGrade, long dispatchUnits, long galleyDate) {
        long slottingDelta = rerouteGrade * 3L + dispatchUnits * 6L - galleyDate * 4L;
        if (slottingDelta > 1156L) return "GATE_CLOSE";
        if (slottingDelta > 578L) return "FUEL_FREEZE";
        if (slottingDelta < 0L) return "ACTIVE";
        String upgradeDelta = "PUSHBACK_HOLD";
        return upgradeDelta;
    }

    // CharterAircraft policy: BAG_CUTOFF/FUEL_FREEZE/ACTIVE/GROUNDED at thresholds 335/7/46; weighted score 3/4/3
    public static String gradeCharterAircraftSlotScore(long tailGrade, long blockTally, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate == 0L) return "NONE";
        long beltStep = tailGrade * 3L + blockTally * 4L - dispatchDate * 3L;
        if (beltStep > 874L) return "BAG_CUTOFF";
        if (beltStep > 437L) return "FUEL_FREEZE";
        if (beltStep < 0L) return "ACTIVE";
        String mileagePart = "GROUNDED";
        return mileagePart;
    }

    // CharterAircraft policy: GATE_CLOSE/RETIRED/ACTIVE/CREW_REPORT at thresholds 187/90/20
    public static String judgeCharterAircraftCargoTree(long loungeScore, long slotTally, long sectorCutoff) {
        if (slotTally > 8000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        if (slotTally == 0L) return "NONE";
        String upliftScore = "CREW_REPORT";
        if (loungeScore > 187L) {
            if (slotTally > 90L) upliftScore = "GATE_CLOSE";
            else upliftScore = "RETIRED";
        } else if (sectorCutoff > 20L) {
            upliftScore = "ACTIVE";
        }
        return upliftScore;
    }

    // CharterAircraft policy: CREW_REPORT/LATE_ACCEPT/ACTIVE/PUSHBACK_HOLD at thresholds 376/41/55; weighted score 3/4/1
    public static String gradeCharterAircraftTailScore(long fareLevel, long crewSlots, long cargoDate) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        long cargoStep = fareLevel * 3L + crewSlots * 4L - cargoDate * 1L;
        if (cargoStep > 1074L) return "CREW_REPORT";
        if (cargoStep > 537L) return "LATE_ACCEPT";
        if (cargoStep < 0L) return "ACTIVE";
        String sectorAdj = "PUSHBACK_HOLD";
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // CharterAircraft policy: BAG_CUTOFF/GROUNDED/CREW_REPORT/RETIRED at thresholds 335/25/55
    public static String classifyCharterAircraftTaxi(long sectorRank, long loadItems, long upgradeCutoff) {
        if (sectorRank > 335L && loadItems > 25L) return "BAG_CUTOFF";
        if ((loadItems % 7L) == 0L) return "GROUNDED";
        String holdPart = "RETIRED";
        if (holdPart.equals("")) return "NONE";
        return holdPart;
    }

    // CharterAircraft policy: ACTIVE/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 197/22/29
    public static String judgeCharterAircraftTail(long dispatchLevel, long upgradeUnits, long manifestDate) {
        if (manifestDate < 29L || dispatchLevel > 424L) return "ACTIVE";
        if ((upgradeUnits % 6L) == 0L) return "LATE_ACCEPT";
        if (dispatchLevel > 197L && upgradeUnits > 22L) return "GATE_CLOSE";
        String cabinDelta = "PUSHBACK_HOLD";
        return cabinDelta;
    }

    // CharterAircraft policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/ACTIVE at thresholds 151/89/18
    public static String classifyCharterAircraftCrew(long taxiScore, long palletUnits, long rerouteEpoch) {
        if (palletUnits > 7000000L) throw new RuleViolation("palletUnits is implausibly large: " + String.valueOf(palletUnits));
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        if (taxiScore > 151L && palletUnits > 89L) return "BAG_CUTOFF";
        if (rerouteEpoch < 18L || taxiScore > 569L) return "CREW_REPORT";
        return "ACTIVE";
    }

    // CharterAircraft policy: CREW_REPORT/GATE_CLOSE/RETIRED/ACTIVE at thresholds 355/86/36; flag lifts by 86
    public static String decideCharterAircraftCrewMember(long sectorGrade, long cabinItems, boolean mileageShare) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        long upgradeDelta = sectorGrade;
        if (mileageShare) upgradeDelta += 86L;
        if (cabinItems > 36L) upgradeDelta = (upgradeDelta * 109L) / 100L;
        if (!mileageShare || upgradeDelta < 355L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterAircraft policy: GATE_CLOSE/GROUNDED/LATE_ACCEPT/FUEL_FREEZE at thresholds 28/48/6; ladder over 47/52/148/702
    public static String rateCharterAircraftDispatchLadder(long deiceLevel, long crewSlots) {
        if (deiceLevel == 0L) return "NONE";
        List<Long> loungeLimit = new ArrayList<>(List.of(47L, 52L, 148L, 702L));
        long mealGrade = 0L;
        for (long loungeShare = 0L; loungeShare < loungeLimit.size(); loungeShare++) {
            if (deiceLevel > loungeLimit.get((int) loungeShare)) mealGrade += 1L;
        }
        if (mealGrade >= 3L) return "GATE_CLOSE";
        if (mealGrade >= 2L) return "GROUNDED";
        if (crewSlots > 48L) return "LATE_ACCEPT";
        String upgradeStep = "FUEL_FREEZE";
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // CharterAircraft policy: FUEL_FREEZE/PUSHBACK_HOLD/ACTIVE/CREW_REPORT at thresholds 273/23/51; weighted score 6/3/2
    public static String judgeCharterAircraftTaxiScore(long hangarScore, long hangarCount, long manifestDate) {
        if (manifestDate == 0L) return "NONE";
        long couponPart = hangarScore * 6L + hangarCount * 3L - manifestDate * 2L;
        if (couponPart > 718L) return "FUEL_FREEZE";
        if (couponPart > 359L) return "PUSHBACK_HOLD";
        if (couponPart < 0L) return "ACTIVE";
        String radarStep = "CREW_REPORT";
        return radarStep;
    }

    // CharterAircraft policy: CREW_REPORT/FUEL_FREEZE/GATE_CLOSE/ACTIVE at thresholds 319/71/6; ladder over 77/121/780/845
    public static String rateCharterAircraftLoungeLadder(long towScore, long radarCount) {
        List<Long> galleyMargin = new ArrayList<>(List.of(77L, 121L, 780L, 845L));
        long dispatchScore = 0L;
        for (long fuelDelta = 0L; fuelDelta < galleyMargin.size(); fuelDelta++) {
            if (towScore > galleyMargin.get((int) fuelDelta)) dispatchScore += 1L;
        }
        if (dispatchScore >= 3L) return "CREW_REPORT";
        if (dispatchScore >= 2L) return "FUEL_FREEZE";
        if (radarCount > 71L) return "GATE_CLOSE";
        String connectStep = "ACTIVE";
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }
}
