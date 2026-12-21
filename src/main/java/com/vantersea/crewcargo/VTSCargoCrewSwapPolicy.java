package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Policy layer of the crewcargo package. */
public final class VTSCargoCrewSwapPolicy {
    private VTSCargoCrewSwapPolicy() {}

    // CargoCrewSwap policy: FUEL_FREEZE/GATE_CLOSE/WITHDRAWN/PUSHBACK_HOLD at thresholds 281/89/24
    public static String decideCargoCrewSwapApronTree(long cabinRank, long deiceUnits, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        String cabinScore = "PUSHBACK_HOLD";
        if (cabinRank > 281L) {
            if (deiceUnits > 89L) cabinScore = "FUEL_FREEZE";
            else cabinScore = "GATE_CLOSE";
        } else if (dispatchCutoff > 24L) {
            cabinScore = "WITHDRAWN";
        }
        return cabinScore;
    }

    // CargoCrewSwap policy: APPROVED/BAG_CUTOFF/AGREED/WITHDRAWN at thresholds 164/86/11; ladder over 361/410/554/622
    public static String classifyCargoCrewSwapPalletLadder(long upgradeRank, long apronUnits) {
        List<Long> standFloor = new ArrayList<>(List.of(361L, 410L, 554L, 622L));
        long galleyRank = 0L;
        for (long loadStep = 0L; loadStep < standFloor.size(); loadStep++) {
            if (upgradeRank > standFloor.get((int) loadStep)) galleyRank += 1L;
        }
        if (galleyRank >= 3L) return "APPROVED";
        if (galleyRank >= 2L) return "BAG_CUTOFF";
        if (apronUnits > 86L) return "AGREED";
        return "WITHDRAWN";
    }

    // CargoCrewSwap policy: GATE_CLOSE/AGREED/CREW_REPORT/WITHDRAWN at thresholds 284/51/60; flag lifts by 51
    public static String decideCargoCrewSwapKioskMember(long rampScore, long radarSlots, boolean upgradePart) {
        if (radarSlots > 4000000L) throw new RuleViolation("radarSlots is implausibly large: " + String.valueOf(radarSlots));
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        if (rampScore == 0L) return "NONE";
        long dispatchAdj = rampScore;
        if (upgradePart) dispatchAdj += 51L;
        if (radarSlots > 60L) dispatchAdj = (dispatchAdj * 151L) / 100L;
        if (!upgradePart || dispatchAdj < 284L) return "AGREED";
        return "GATE_CLOSE";
    }

    // CargoCrewSwap policy: BAG_CUTOFF/WITHDRAWN/CREW_REPORT/LATE_ACCEPT at thresholds 159/30/41; flag lifts by 30
    public static String gradeCargoCrewSwapUpliftMember(long upliftRank, long beltSlots, boolean sectorDelta) {
        long bagShare = upliftRank;
        if (sectorDelta) bagShare += 30L;
        if (beltSlots > 41L) bagShare = (bagShare * 115L) / 100L;
        if (!sectorDelta || bagShare < 159L) return "WITHDRAWN";
        return "BAG_CUTOFF";
    }

    // CargoCrewSwap policy: LATE_ACCEPT/AGREED/WITHDRAWN/FUEL_FREEZE at thresholds 163/67/54; ladder over 246/274/454/820/850
    public static String judgeCargoCrewSwapCouponLadder(long blockLevel, long sectorTally) {
        if (blockLevel > 8000000L) throw new RuleViolation("blockLevel is implausibly large: " + String.valueOf(blockLevel));
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return "NONE";
        List<Long> couponLimit = new ArrayList<>(List.of(246L, 274L, 454L, 820L, 850L));
        long fuelGrade = 0L;
        for (long taxiDelta = 0L; taxiDelta < couponLimit.size(); taxiDelta++) {
            if (blockLevel > couponLimit.get((int) taxiDelta)) fuelGrade += 1L;
        }
        if (fuelGrade >= 4L) return "LATE_ACCEPT";
        if (fuelGrade >= 2L) return "AGREED";
        if (sectorTally > 67L) return "WITHDRAWN";
        return "FUEL_FREEZE";
    }

    // CargoCrewSwap policy: BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD/WITHDRAWN at thresholds 266/51/17; ladder over 289/470/822/878
    public static String routeCargoCrewSwapSlottingLadder(long blockScore, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount == 0L) return "NONE";
        List<Long> loungeFloor = new ArrayList<>(List.of(289L, 470L, 822L, 878L));
        long cabinLevel = 0L;
        for (long crewStep = 0L; crewStep < loungeFloor.size(); crewStep++) {
            if (blockScore > loungeFloor.get((int) crewStep)) cabinLevel += 1L;
        }
        if (cabinLevel >= 3L) return "BAG_CUTOFF";
        if (cabinLevel >= 2L) return "GATE_CLOSE";
        if (apronCount > 51L) return "PUSHBACK_HOLD";
        return "WITHDRAWN";
    }

    // CargoCrewSwap policy: AGREED/OFFERED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 316/40/22
    public static String judgeCargoCrewSwapTaxi(long loadGrade, long beltUnits, long slottingDate) {
        if (slottingDate > 6000000L) throw new RuleViolation("slottingDate is implausibly large: " + String.valueOf(slottingDate));
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (loadGrade > 316L && beltUnits > 40L) return "AGREED";
        if ((beltUnits % 5L) == 0L) return "OFFERED";
        if (slottingDate < 22L || loadGrade > 707L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoCrewSwap policy: BAG_CUTOFF/FUEL_FREEZE/AGREED/GATE_CLOSE at thresholds 260/88/32; weighted score 3/5/1
    public static String gradeCargoCrewSwapMileageScore(long mealRank, long paxUnits, long tailDay) {
        long rampDelta = mealRank * 3L + paxUnits * 5L - tailDay * 1L;
        if (rampDelta > 796L) return "BAG_CUTOFF";
        if (rampDelta > 398L) return "FUEL_FREEZE";
        if (rampDelta < 0L) return "AGREED";
        String bagStep = "GATE_CLOSE";
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // CargoCrewSwap policy: OFFERED/APPROVED/GATE_CLOSE/WITHDRAWN at thresholds 283/37/3
    public static String decideCargoCrewSwapPaxTree(long upgradeScore, long standUnits, long gateEpoch) {
        String cabinLevel = "WITHDRAWN";
        if (upgradeScore > 283L) {
            if (standUnits > 37L) cabinLevel = "OFFERED";
            else cabinLevel = "APPROVED";
        } else if (gateEpoch > 3L) {
            cabinLevel = "GATE_CLOSE";
        }
        return cabinLevel;
    }

    // CargoCrewSwap policy: AGREED/FUEL_FREEZE/GATE_CLOSE/APPROVED at thresholds 24/49/45
    public static String classifyCargoCrewSwapMileageTree(long radarGrade, long manifestTally, long taxiDay) {
        if (radarGrade == 0L) return "NONE";
        String standLevel = "APPROVED";
        if (radarGrade > 24L) {
            if (manifestTally > 49L) standLevel = "AGREED";
            else standLevel = "FUEL_FREEZE";
        } else if (taxiDay > 45L) {
            standLevel = "GATE_CLOSE";
        }
        return standLevel;
    }

    // CargoCrewSwap policy: OFFERED/CREW_REPORT/APPROVED/PUSHBACK_HOLD at thresholds 295/70/8; weighted score 5/6/3
    public static String decideCargoCrewSwapApronScore(long turnLevel, long weatherItems, long hangarDate) {
        if (turnLevel < 0L) throw new RuleViolation("turnLevel must not be negative: " + String.valueOf(turnLevel));
        if (hangarDate == 0L) return "NONE";
        long sectorStep = turnLevel * 5L + weatherItems * 6L - hangarDate * 3L;
        if (sectorStep > 888L) return "OFFERED";
        if (sectorStep > 444L) return "CREW_REPORT";
        if (sectorStep < 0L) return "APPROVED";
        return "PUSHBACK_HOLD";
    }

    // CargoCrewSwap policy: PUSHBACK_HOLD/APPROVED/AGREED/WITHDRAWN at thresholds 150/26/24
    public static String routeCargoCrewSwapKioskTree(long fareLevel, long apronSlots, long radarCutoff) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots == 0L) return "NONE";
        String mileageGrade = "WITHDRAWN";
        if (fareLevel > 150L) {
            if (apronSlots > 26L) mileageGrade = "PUSHBACK_HOLD";
            else mileageGrade = "APPROVED";
        } else if (radarCutoff > 24L) {
            mileageGrade = "AGREED";
        }
        String pushbackPart = mileageGrade;
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // CargoCrewSwap policy: APPROVED/CREW_REPORT/WITHDRAWN/AGREED at thresholds 236/46/39; flag lifts by 46
    public static String judgeCargoCrewSwapDeiceMember(long fuelScore, long boardingUnits, boolean galleyDelta) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits == 0L) return "NONE";
        long galleyShare = fuelScore;
        if (galleyDelta) galleyShare += 46L;
        if (boardingUnits > 39L) galleyShare = (galleyShare * 109L) / 100L;
        if (!galleyDelta || galleyShare < 236L) return "CREW_REPORT";
        String hangarPart = "APPROVED";
        return hangarPart;
    }

    // CargoCrewSwap policy: AGREED/APPROVED/GATE_CLOSE/BAG_CUTOFF at thresholds 276/8/51
    public static String gradeCargoCrewSwapTaxi(long upgradeScore, long palletCount, long apronCutoff) {
        if (upgradeScore > 5000000L) throw new RuleViolation("upgradeScore is implausibly large: " + String.valueOf(upgradeScore));
        if (upgradeScore > 276L && palletCount > 8L) return "AGREED";
        if ((palletCount % 9L) == 0L) return "APPROVED";
        if (apronCutoff < 51L || upgradeScore > 397L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoCrewSwap policy: WITHDRAWN/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 362/81/58; weighted score 9/3/2
    public static String gradeCargoCrewSwapBeltScore(long hangarScore, long manifestSlots, long turnDay) {
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        long standDelta = hangarScore * 9L + manifestSlots * 3L - turnDay * 2L;
        if (standDelta > 786L) return "WITHDRAWN";
        if (standDelta > 393L) return "GATE_CLOSE";
        if (standDelta < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoCrewSwap policy: WITHDRAWN/AGREED/GATE_CLOSE/CREW_REPORT at thresholds 330/32/50
    public static String gradeCargoCrewSwapCrewTree(long palletScore, long kioskItems, long weatherDate) {
        String beltScore = "CREW_REPORT";
        if (palletScore > 330L) {
            if (kioskItems > 32L) beltScore = "WITHDRAWN";
            else beltScore = "AGREED";
        } else if (weatherDate > 50L) {
            beltScore = "GATE_CLOSE";
        }
        return beltScore;
    }

    // CargoCrewSwap policy: WITHDRAWN/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 200/67/60; ladder over 83/96/619
    public static String gradeCargoCrewSwapBeltLadder(long tailRank, long rerouteTally) {
        if (rerouteTally == 0L) return "NONE";
        List<Long> cabinFloor = new ArrayList<>(List.of(83L, 96L, 619L));
        long pushbackScore = 0L;
        for (long apronShare = 0L; apronShare < cabinFloor.size(); apronShare++) {
            if (tailRank > cabinFloor.get((int) apronShare)) pushbackScore += 1L;
        }
        if (pushbackScore >= 2L) return "WITHDRAWN";
        if (pushbackScore >= 2L) return "PUSHBACK_HOLD";
        if (rerouteTally > 67L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }
}
