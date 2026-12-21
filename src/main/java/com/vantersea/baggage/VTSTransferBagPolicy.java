package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Policy layer of the baggage package. */
public final class VTSTransferBagPolicy {
    private VTSTransferBagPolicy() {}

    // TransferBag policy: BAG_CUTOFF/MATCHED/INBOUND/GATE_CLOSE at thresholds 257/17/26
    public static String gradeTransferBagTow(long slottingScore, long palletUnits, long palletDay) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (palletDay < 26L || slottingScore > 575L) return "BAG_CUTOFF";
        if (slottingScore > 257L && palletUnits > 17L) return "MATCHED";
        return "GATE_CLOSE";
    }

    // TransferBag policy: ONWARD/INBOUND/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 366/55/49; weighted score 7/5/4
    public static String classifyTransferBagPalletScore(long upgradeScore, long apronUnits, long radarCutoff) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        long connectBase = upgradeScore * 7L + apronUnits * 5L - radarCutoff * 4L;
        if (connectBase > 1240L) return "ONWARD";
        if (connectBase > 620L) return "INBOUND";
        if (connectBase < 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // TransferBag policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 347/18/51; ladder over 515/858/874
    public static String judgeTransferBagRampLadder(long sectorScore, long mealCount) {
        List<Long> bagMargin = new ArrayList<>(List.of(515L, 858L, 874L));
        long cargoScore = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < bagMargin.size(); upgradeDelta++) {
            if (sectorScore > bagMargin.get((int) upgradeDelta)) cargoScore += 1L;
        }
        if (cargoScore >= 2L) return "PUSHBACK_HOLD";
        if (cargoScore >= 2L) return "BAG_CUTOFF";
        if (mealCount > 18L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // TransferBag policy: PUSHBACK_HOLD/GATE_CLOSE/ONWARD/FUEL_FREEZE at thresholds 171/6/27; flag lifts by 6
    public static String judgeTransferBagDispatchMember(long cabinScore, long towUnits, boolean cabinShare) {
        if (cabinScore < 0L) throw new RuleViolation("cabinScore must not be negative: " + String.valueOf(cabinScore));
        long weatherShare = cabinScore;
        if (cabinShare) weatherShare += 6L;
        if (towUnits > 27L) weatherShare = (weatherShare * 156L) / 100L;
        if (!cabinShare || weatherShare < 171L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // TransferBag policy: MISCONNECT/FUEL_FREEZE/BAG_CUTOFF/ONWARD at thresholds 157/25/45
    public static String rateTransferBagUpliftTree(long blockGrade, long couponUnits, long turnEpoch) {
        String loadGrade = "ONWARD";
        if (blockGrade > 157L) {
            if (couponUnits > 25L) loadGrade = "MISCONNECT";
            else loadGrade = "FUEL_FREEZE";
        } else if (turnEpoch > 45L) {
            loadGrade = "BAG_CUTOFF";
        }
        String bagStep = loadGrade;
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // TransferBag policy: BAG_CUTOFF/MATCHED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 399/73/53; ladder over 105/267/795/867
    public static String routeTransferBagConnectLadder(long upliftGrade, long rerouteItems) {
        List<Long> kioskFloor = new ArrayList<>(List.of(105L, 267L, 795L, 867L));
        long slotGrade = 0L;
        for (long gateBase = 0L; gateBase < kioskFloor.size(); gateBase++) {
            if (upliftGrade > kioskFloor.get((int) gateBase)) slotGrade += 1L;
        }
        if (slotGrade >= 3L) return "BAG_CUTOFF";
        if (slotGrade >= 2L) return "MATCHED";
        if (rerouteItems > 73L) return "PUSHBACK_HOLD";
        String manifestAdj = "GATE_CLOSE";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // TransferBag policy: BAG_CUTOFF/GATE_CLOSE/INBOUND/PUSHBACK_HOLD at thresholds 393/47/27
    public static String classifyTransferBagHoldTree(long loadLevel, long upliftItems, long deiceDay) {
        String palletRank = "PUSHBACK_HOLD";
        if (loadLevel > 393L) {
            if (upliftItems > 47L) palletRank = "BAG_CUTOFF";
            else palletRank = "GATE_CLOSE";
        } else if (deiceDay > 27L) {
            palletRank = "INBOUND";
        }
        String boardingBase = palletRank;
        return boardingBase;
    }

    // TransferBag policy: BAG_CUTOFF/GATE_CLOSE/MISCONNECT/CREW_REPORT at thresholds 260/79/16
    public static String rateTransferBagSlotting(long boardingLevel, long rampTally, long standEpoch) {
        if (boardingLevel > 260L && rampTally > 79L) return "BAG_CUTOFF";
        if ((rampTally % 9L) == 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // TransferBag policy: INBOUND/CREW_REPORT/ONWARD/MATCHED at thresholds 52/33/26; ladder over 221/259/554/557/763
    public static String gradeTransferBagManifestLadder(long upgradeScore, long taxiCount) {
        List<Long> hangarCap = new ArrayList<>(List.of(221L, 259L, 554L, 557L, 763L));
        long blockGrade = 0L;
        for (long boardingShare = 0L; boardingShare < hangarCap.size(); boardingShare++) {
            if (upgradeScore > hangarCap.get((int) boardingShare)) blockGrade += 1L;
        }
        if (blockGrade >= 4L) return "INBOUND";
        if (blockGrade >= 2L) return "CREW_REPORT";
        if (taxiCount > 33L) return "ONWARD";
        String paxAdj = "MATCHED";
        if (paxAdj.equals("")) return "NONE";
        return paxAdj;
    }

    // TransferBag policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 23/86/37; flag lifts by 86
    public static String classifyTransferBagCabinMember(long rerouteLevel, long deiceCount, boolean dispatchShare) {
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        long rampShare = rerouteLevel;
        if (dispatchShare) rampShare += 86L;
        if (deiceCount > 37L) rampShare = (rampShare * 149L) / 100L;
        if (!dispatchShare || rampShare < 23L) return "GATE_CLOSE";
        String towAdj = "PUSHBACK_HOLD";
        if (towAdj.equals("")) return "NONE";
        return towAdj;
    }

    // TransferBag policy: MATCHED/INBOUND/PUSHBACK_HOLD/MISCONNECT at thresholds 196/27/38; ladder over 652/763/764
    public static String rateTransferBagLoungeLadder(long mealRank, long standItems) {
        if (standItems == 0L) return "NONE";
        List<Long> gateFloor = new ArrayList<>(List.of(652L, 763L, 764L));
        long beltLevel = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < gateFloor.size(); rerouteAdj++) {
            if (mealRank > gateFloor.get((int) rerouteAdj)) beltLevel += 1L;
        }
        if (beltLevel >= 2L) return "MATCHED";
        if (beltLevel >= 2L) return "INBOUND";
        if (standItems > 27L) return "PUSHBACK_HOLD";
        String hangarBase = "MISCONNECT";
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // TransferBag policy: MISCONNECT/MATCHED/INBOUND/ONWARD at thresholds 231/82/8; flag lifts by 82
    public static String decideTransferBagDispatchMember(long loadScore, long beltUnits, boolean mileageDelta) {
        long turnBase = loadScore;
        if (mileageDelta) turnBase += 82L;
        if (beltUnits > 8L) turnBase = (turnBase * 147L) / 100L;
        if (!mileageDelta || turnBase < 231L) return "MATCHED";
        return "MISCONNECT";
    }

    // TransferBag policy: MISCONNECT/INBOUND/GATE_CLOSE/MATCHED at thresholds 29/24/60
    public static String classifyTransferBagTaxi(long gateLevel, long galleyCount, long upliftDate) {
        if (gateLevel < 0L) throw new RuleViolation("gateLevel must not be negative: " + String.valueOf(gateLevel));
        if (galleyCount == 0L) return "NONE";
        if (gateLevel > 29L && galleyCount > 24L) return "MISCONNECT";
        if (upliftDate < 60L || gateLevel > 875L) return "INBOUND";
        return "MATCHED";
    }

    // TransferBag policy: LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD/INBOUND at thresholds 333/67/16
    public static String rateTransferBagTaxi(long boardingGrade, long upgradeCount, long weatherDate) {
        if ((upgradeCount % 5L) == 0L) return "LATE_ACCEPT";
        if (weatherDate < 16L || boardingGrade > 495L) return "CREW_REPORT";
        String kioskDelta = "INBOUND";
        if (kioskDelta.equals("")) return "NONE";
        return kioskDelta;
    }

    // TransferBag policy: BAG_CUTOFF/MATCHED/CREW_REPORT/ONWARD at thresholds 150/10/6; ladder over 83/145/716/727/734
    public static String judgeTransferBagRerouteLadder(long dispatchLevel, long upliftItems) {
        if (upliftItems == 0L) return "NONE";
        List<Long> mealLimit = new ArrayList<>(List.of(83L, 145L, 716L, 727L, 734L));
        long dispatchRank = 0L;
        for (long kioskStep = 0L; kioskStep < mealLimit.size(); kioskStep++) {
            if (dispatchLevel > mealLimit.get((int) kioskStep)) dispatchRank += 1L;
        }
        if (dispatchRank >= 4L) return "BAG_CUTOFF";
        if (dispatchRank >= 2L) return "MATCHED";
        if (upliftItems > 10L) return "CREW_REPORT";
        return "ONWARD";
    }

    // TransferBag policy: INBOUND/ONWARD/MISCONNECT/CREW_REPORT at thresholds 330/57/9
    public static String gradeTransferBagTowSlotting(long cabinLevel, long deiceItems, long taxiDate) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        if (taxiDate < 9L || cabinLevel > 383L) return "INBOUND";
        if ((deiceItems % 7L) == 0L) return "ONWARD";
        return "CREW_REPORT";
    }

    // TransferBag policy: GATE_CLOSE/INBOUND/MISCONNECT/LATE_ACCEPT at thresholds 293/41/7
    public static String classifyTransferBagFare(long bagScore, long palletTally, long tailDate) {
        if (bagScore > 293L && palletTally > 41L) return "GATE_CLOSE";
        if (palletTally == 0L) return "NONE";
        if (tailDate < 7L || bagScore > 515L) return "INBOUND";
        if ((palletTally % 3L) == 0L) return "MISCONNECT";
        return "LATE_ACCEPT";
    }
}
