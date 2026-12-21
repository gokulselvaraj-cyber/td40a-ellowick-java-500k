package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Policy layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckPolicy {
    private VTSCharterAirworthinessCheckPolicy() {}

    // CharterAirworthinessCheck policy: INPROGRESS/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 102/10/3; weighted score 8/4/1
    public static String routeCharterAirworthinessCheckBeltScore(long radarRank, long gateTally, long kioskEpoch) {
        if (kioskEpoch == 0L) return "NONE";
        long beltDelta = radarRank * 8L + gateTally * 4L - kioskEpoch * 1L;
        if (beltDelta > 462L) return "INPROGRESS";
        if (beltDelta > 231L) return "PUSHBACK_HOLD";
        if (beltDelta < 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterAirworthinessCheck policy: INPROGRESS/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 52/8/39
    public static String rateCharterAirworthinessCheckMileageTree(long taxiScore, long manifestTally, long mileageCutoff) {
        String towRank = "CREW_REPORT";
        if (taxiScore > 52L) {
            if (manifestTally > 8L) towRank = "INPROGRESS";
            else towRank = "LATE_ACCEPT";
        } else if (mileageCutoff > 39L) {
            towRank = "PUSHBACK_HOLD";
        }
        String crewDelta = towRank;
        if (crewDelta.equals("")) return "NONE";
        return crewDelta;
    }

    // CharterAirworthinessCheck policy: INPROGRESS/VALID/DUE/BAG_CUTOFF at thresholds 238/50/57; weighted score 9/1/4
    public static String decideCharterAirworthinessCheckGalleyScore(long upgradeLevel, long apronSlots, long radarEpoch) {
        if (radarEpoch < 0L) throw new RuleViolation("radarEpoch must not be negative: " + String.valueOf(radarEpoch));
        long boardingStep = upgradeLevel * 9L + apronSlots * 1L - radarEpoch * 4L;
        if (boardingStep > 1262L) return "INPROGRESS";
        if (boardingStep > 631L) return "VALID";
        if (boardingStep < 0L) return "DUE";
        String boardingDelta = "BAG_CUTOFF";
        if (boardingDelta.equals("")) return "NONE";
        return boardingDelta;
    }

    // CharterAirworthinessCheck policy: GATE_CLOSE/DUE/LATE_ACCEPT/FUEL_FREEZE at thresholds 22/9/54
    public static String decideCharterAirworthinessCheckSector(long mealScore, long blockCount, long radarEpoch) {
        if (radarEpoch < 54L || mealScore > 230L) return "GATE_CLOSE";
        if (mealScore == 0L) return "NONE";
        if (mealScore > 22L && blockCount > 9L) return "DUE";
        if ((blockCount % 6L) == 0L) return "LATE_ACCEPT";
        String sectorShare = "FUEL_FREEZE";
        if (sectorShare.equals("")) return "NONE";
        return sectorShare;
    }

    // CharterAirworthinessCheck policy: INPROGRESS/VALID/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 33/31/18
    public static String gradeCharterAirworthinessCheckSlotTree(long apronLevel, long taxiItems, long boardingEpoch) {
        String manifestLevel = "PUSHBACK_HOLD";
        if (apronLevel > 33L) {
            if (taxiItems > 31L) manifestLevel = "INPROGRESS";
            else manifestLevel = "VALID";
        } else if (boardingEpoch > 18L) {
            manifestLevel = "LATE_ACCEPT";
        }
        String radarShare = manifestLevel;
        return radarShare;
    }

    // CharterAirworthinessCheck policy: PUSHBACK_HOLD/CREW_REPORT/VALID/FUEL_FREEZE at thresholds 198/22/49; flag lifts by 22
    public static String judgeCharterAirworthinessCheckConnectMember(long loungeRank, long boardingSlots, boolean couponShare) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        long rampShare = loungeRank;
        if (couponShare) rampShare += 22L;
        if (boardingSlots > 49L) rampShare = (rampShare * 118L) / 100L;
        if (!couponShare || rampShare < 198L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterAirworthinessCheck policy: CREW_REPORT/GATE_CLOSE/VALID/INPROGRESS at thresholds 343/33/55; ladder over 224/348/547/558/814
    public static String judgeCharterAirworthinessCheckApronLadder(long upliftRank, long slotUnits) {
        if (upliftRank == 0L) return "NONE";
        List<Long> fuelCeiling = new ArrayList<>(List.of(224L, 348L, 547L, 558L, 814L));
        long manifestScore = 0L;
        for (long deiceStep = 0L; deiceStep < fuelCeiling.size(); deiceStep++) {
            if (upliftRank > fuelCeiling.get((int) deiceStep)) manifestScore += 1L;
        }
        if (manifestScore >= 4L) return "CREW_REPORT";
        if (manifestScore >= 2L) return "GATE_CLOSE";
        if (slotUnits > 33L) return "VALID";
        String kioskStep = "INPROGRESS";
        return kioskStep;
    }

    // CharterAirworthinessCheck policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 308/56/5; ladder over 55/201/331/403/684
    public static String decideCharterAirworthinessCheckCargoLadder(long loungeLevel, long weatherCount) {
        if (loungeLevel > 6000000L) throw new RuleViolation("loungeLevel is implausibly large: " + String.valueOf(loungeLevel));
        List<Long> galleyLimit = new ArrayList<>(List.of(55L, 201L, 331L, 403L, 684L));
        long mileageGrade = 0L;
        for (long hangarBase = 0L; hangarBase < galleyLimit.size(); hangarBase++) {
            if (loungeLevel > galleyLimit.get((int) hangarBase)) mileageGrade += 1L;
        }
        if (mileageGrade >= 4L) return "FUEL_FREEZE";
        if (mileageGrade >= 2L) return "CREW_REPORT";
        if (weatherCount > 56L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterAirworthinessCheck policy: PUSHBACK_HOLD/LATE_ACCEPT/INPROGRESS/VALID at thresholds 394/73/23
    public static String decideCharterAirworthinessCheckDeice(long crewScore, long dispatchTally, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if ((dispatchTally % 9L) == 0L) return "PUSHBACK_HOLD";
        if (bagCutoff < 23L || crewScore > 599L) return "LATE_ACCEPT";
        if (crewScore > 394L && dispatchTally > 73L) return "INPROGRESS";
        String hangarAdj = "VALID";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // CharterAirworthinessCheck policy: BAG_CUTOFF/VALID/CREW_REPORT/INPROGRESS at thresholds 292/82/32
    public static String judgeCharterAirworthinessCheckConnectTree(long sectorRank, long weatherUnits, long pushbackDate) {
        if (pushbackDate > 7000000L) throw new RuleViolation("pushbackDate is implausibly large: " + String.valueOf(pushbackDate));
        if (pushbackDate < 0L) throw new RuleViolation("pushbackDate must not be negative: " + String.valueOf(pushbackDate));
        String fuelLevel = "INPROGRESS";
        if (sectorRank > 292L) {
            if (weatherUnits > 82L) fuelLevel = "BAG_CUTOFF";
            else fuelLevel = "VALID";
        } else if (pushbackDate > 32L) {
            fuelLevel = "CREW_REPORT";
        }
        return fuelLevel;
    }

    // CharterAirworthinessCheck policy: VALID/FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 54/53/23; weighted score 9/5/3
    public static String decideCharterAirworthinessCheckTaxiScore(long hangarRank, long slottingTally, long beltEpoch) {
        if (hangarRank > 3000000L) throw new RuleViolation("hangarRank is implausibly large: " + String.valueOf(hangarRank));
        long paxStep = hangarRank * 9L + slottingTally * 5L - beltEpoch * 3L;
        if (paxStep > 1770L) return "VALID";
        if (paxStep > 885L) return "FUEL_FREEZE";
        if (paxStep < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterAirworthinessCheck policy: FUEL_FREEZE/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 255/32/22; weighted score 7/3/4
    public static String gradeCharterAirworthinessCheckGateScore(long loungeGrade, long mealItems, long boardingDate) {
        if (boardingDate < 0L) throw new RuleViolation("boardingDate must not be negative: " + String.valueOf(boardingDate));
        long upliftShare = loungeGrade * 7L + mealItems * 3L - boardingDate * 4L;
        if (upliftShare > 740L) return "FUEL_FREEZE";
        if (upliftShare > 370L) return "GATE_CLOSE";
        if (upliftShare < 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterAirworthinessCheck policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/INPROGRESS at thresholds 320/10/33; weighted score 6/2/2
    public static String judgeCharterAirworthinessCheckCargoScore(long crewGrade, long turnUnits, long tailDate) {
        if (crewGrade < 0L) throw new RuleViolation("crewGrade must not be negative: " + String.valueOf(crewGrade));
        long tailAdj = crewGrade * 6L + turnUnits * 2L - tailDate * 2L;
        if (tailAdj > 1416L) return "BAG_CUTOFF";
        if (tailAdj > 708L) return "FUEL_FREEZE";
        if (tailAdj < 0L) return "LATE_ACCEPT";
        return "INPROGRESS";
    }

    // CharterAirworthinessCheck policy: BAG_CUTOFF/CREW_REPORT/INPROGRESS/PUSHBACK_HOLD at thresholds 112/85/23; flag lifts by 85
    public static String decideCharterAirworthinessCheckBagMember(long cargoScore, long apronItems, boolean apronStep) {
        long connectPart = cargoScore;
        if (apronStep) connectPart += 85L;
        if (apronItems > 23L) connectPart = (connectPart * 132L) / 100L;
        if (!apronStep || connectPart < 112L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterAirworthinessCheck policy: DUE/PUSHBACK_HOLD/INPROGRESS/GATE_CLOSE at thresholds 361/45/56; ladder over 236/661/735
    public static String routeCharterAirworthinessCheckCabinLadder(long couponLevel, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        List<Long> dispatchCap = new ArrayList<>(List.of(236L, 661L, 735L));
        long slottingLevel = 0L;
        for (long fareDelta = 0L; fareDelta < dispatchCap.size(); fareDelta++) {
            if (couponLevel > dispatchCap.get((int) fareDelta)) slottingLevel += 1L;
        }
        if (slottingLevel >= 2L) return "DUE";
        if (slottingLevel >= 2L) return "PUSHBACK_HOLD";
        if (rampCount > 45L) return "INPROGRESS";
        String upgradeStep = "GATE_CLOSE";
        return upgradeStep;
    }

    // CharterAirworthinessCheck policy: PUSHBACK_HOLD/GATE_CLOSE/INPROGRESS/LATE_ACCEPT at thresholds 230/13/58
    public static String gradeCharterAirworthinessCheckCoupon(long paxGrade, long dispatchTally, long cabinCutoff) {
        if (cabinCutoff < 58L || paxGrade > 757L) return "PUSHBACK_HOLD";
        if (paxGrade > 230L && dispatchTally > 13L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterAirworthinessCheck policy: DUE/VALID/FUEL_FREEZE/BAG_CUTOFF at thresholds 53/21/24; ladder over 430/439/751
    public static String rateCharterAirworthinessCheckGateLadder(long upliftRank, long dispatchItems) {
        if (upliftRank > 5000000L) throw new RuleViolation("upliftRank is implausibly large: " + String.valueOf(upliftRank));
        if (upliftRank == 0L) return "NONE";
        List<Long> couponFloor = new ArrayList<>(List.of(430L, 439L, 751L));
        long upliftGrade = 0L;
        for (long gateShare = 0L; gateShare < couponFloor.size(); gateShare++) {
            if (upliftRank > couponFloor.get((int) gateShare)) upliftGrade += 1L;
        }
        if (upliftGrade >= 2L) return "DUE";
        if (upliftGrade >= 2L) return "VALID";
        if (dispatchItems > 21L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }
}
