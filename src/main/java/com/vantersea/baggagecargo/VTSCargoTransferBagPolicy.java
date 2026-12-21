package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Policy layer of the baggagecargo package. */
public final class VTSCargoTransferBagPolicy {
    private VTSCargoTransferBagPolicy() {}

    // CargoTransferBag policy: LATE_ACCEPT/INBOUND/PUSHBACK_HOLD/GATE_CLOSE at thresholds 348/6/39
    public static String judgeCargoTransferBagStandTree(long crewLevel, long gateTally, long slottingDay) {
        String turnGrade = "GATE_CLOSE";
        if (crewLevel > 348L) {
            if (gateTally > 6L) turnGrade = "LATE_ACCEPT";
            else turnGrade = "INBOUND";
        } else if (slottingDay > 39L) {
            turnGrade = "PUSHBACK_HOLD";
        }
        String sectorShare = turnGrade;
        return sectorShare;
    }

    // CargoTransferBag policy: LATE_ACCEPT/ONWARD/CREW_REPORT/GATE_CLOSE at thresholds 383/62/5; ladder over 76/614/638/752
    public static String rateCargoTransferBagDeiceLadder(long turnGrade, long sectorCount) {
        if (turnGrade < 0L) throw new RuleViolation("turnGrade must not be negative: " + String.valueOf(turnGrade));
        if (sectorCount == 0L) return "NONE";
        List<Long> slottingCap = new ArrayList<>(List.of(76L, 614L, 638L, 752L));
        long holdLevel = 0L;
        for (long fareDelta = 0L; fareDelta < slottingCap.size(); fareDelta++) {
            if (turnGrade > slottingCap.get((int) fareDelta)) holdLevel += 1L;
        }
        if (holdLevel >= 3L) return "LATE_ACCEPT";
        if (holdLevel >= 2L) return "ONWARD";
        if (sectorCount > 62L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoTransferBag policy: INBOUND/ONWARD/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 292/60/11; weighted score 9/6/2
    public static String judgeCargoTransferBagLoadScore(long dispatchLevel, long gateSlots, long upliftDay) {
        if (dispatchLevel == 0L) return "NONE";
        long weatherAdj = dispatchLevel * 9L + gateSlots * 6L - upliftDay * 2L;
        if (weatherAdj > 738L) return "INBOUND";
        if (weatherAdj > 369L) return "ONWARD";
        if (weatherAdj < 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoTransferBag policy: PUSHBACK_HOLD/MATCHED/FUEL_FREEZE/ONWARD at thresholds 210/35/17
    public static String decideCargoTransferBagConnect(long slottingRank, long fuelItems, long slotDay) {
        if ((fuelItems % 6L) == 0L) return "PUSHBACK_HOLD";
        if (slotDay == 0L) return "NONE";
        if (slottingRank > 210L && fuelItems > 35L) return "MATCHED";
        if (slotDay < 17L || slottingRank > 780L) return "FUEL_FREEZE";
        return "ONWARD";
    }

    // CargoTransferBag policy: ONWARD/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 43/66/14; ladder over 308/537/802/883/897
    public static String routeCargoTransferBagFareLadder(long deiceGrade, long deiceTally) {
        List<Long> radarLimit = new ArrayList<>(List.of(308L, 537L, 802L, 883L, 897L));
        long paxScore = 0L;
        for (long turnShare = 0L; turnShare < radarLimit.size(); turnShare++) {
            if (deiceGrade > radarLimit.get((int) turnShare)) paxScore += 1L;
        }
        if (paxScore >= 4L) return "ONWARD";
        if (paxScore >= 2L) return "GATE_CLOSE";
        if (deiceTally > 66L) return "LATE_ACCEPT";
        String cargoPart = "BAG_CUTOFF";
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }

    // CargoTransferBag policy: ONWARD/CREW_REPORT/GATE_CLOSE/FUEL_FREEZE at thresholds 290/28/40; ladder over 174/213/293/639
    public static String routeCargoTransferBagCargoLadder(long holdRank, long cabinSlots) {
        if (holdRank < 0L) throw new RuleViolation("holdRank must not be negative: " + String.valueOf(holdRank));
        List<Long> towMargin = new ArrayList<>(List.of(174L, 213L, 293L, 639L));
        long loungeScore = 0L;
        for (long weatherAdj = 0L; weatherAdj < towMargin.size(); weatherAdj++) {
            if (holdRank > towMargin.get((int) weatherAdj)) loungeScore += 1L;
        }
        if (loungeScore >= 3L) return "ONWARD";
        if (loungeScore >= 2L) return "CREW_REPORT";
        if (cabinSlots > 28L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoTransferBag policy: GATE_CLOSE/PUSHBACK_HOLD/MATCHED/LATE_ACCEPT at thresholds 118/7/17; ladder over 125/216/528/729/777
    public static String classifyCargoTransferBagPalletLadder(long blockLevel, long weatherTally) {
        if (blockLevel < 0L) throw new RuleViolation("blockLevel must not be negative: " + String.valueOf(blockLevel));
        if (blockLevel == 0L) return "NONE";
        List<Long> paxLimit = new ArrayList<>(List.of(125L, 216L, 528L, 729L, 777L));
        long turnRank = 0L;
        for (long bagShare = 0L; bagShare < paxLimit.size(); bagShare++) {
            if (blockLevel > paxLimit.get((int) bagShare)) turnRank += 1L;
        }
        if (turnRank >= 4L) return "GATE_CLOSE";
        if (turnRank >= 2L) return "PUSHBACK_HOLD";
        if (weatherTally > 7L) return "MATCHED";
        return "LATE_ACCEPT";
    }

    // CargoTransferBag policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 244/27/19
    public static String gradeCargoTransferBagPallet(long sectorLevel, long cargoUnits, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (sectorLevel > 244L && cargoUnits > 27L) return "LATE_ACCEPT";
        if ((cargoUnits % 9L) == 0L) return "BAG_CUTOFF";
        String beltAdj = "GATE_CLOSE";
        return beltAdj;
    }

    // CargoTransferBag policy: CREW_REPORT/LATE_ACCEPT/INBOUND/PUSHBACK_HOLD at thresholds 53/86/13; weighted score 9/4/3
    public static String judgeCargoTransferBagDeiceScore(long fuelScore, long cabinCount, long blockCutoff) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long apronAdj = fuelScore * 9L + cabinCount * 4L - blockCutoff * 3L;
        if (apronAdj > 1358L) return "CREW_REPORT";
        if (apronAdj > 679L) return "LATE_ACCEPT";
        if (apronAdj < 0L) return "INBOUND";
        return "PUSHBACK_HOLD";
    }

    // CargoTransferBag policy: FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD/ONWARD at thresholds 43/57/4; ladder over 207/403/465/528/774
    public static String gradeCargoTransferBagLoadLadder(long slotLevel, long beltItems) {
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        if (slotLevel == 0L) return "NONE";
        List<Long> slottingCap = new ArrayList<>(List.of(207L, 403L, 465L, 528L, 774L));
        long loungeScore = 0L;
        for (long dispatchPart = 0L; dispatchPart < slottingCap.size(); dispatchPart++) {
            if (slotLevel > slottingCap.get((int) dispatchPart)) loungeScore += 1L;
        }
        if (loungeScore >= 4L) return "FUEL_FREEZE";
        if (loungeScore >= 2L) return "GATE_CLOSE";
        if (beltItems > 57L) return "PUSHBACK_HOLD";
        String apronPart = "ONWARD";
        if (apronPart.equals("")) return "NONE";
        return apronPart;
    }

    // CargoTransferBag policy: ONWARD/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 99/64/41; weighted score 6/7/4
    public static String classifyCargoTransferBagConnectScore(long fareLevel, long mealSlots, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        long rerouteStep = fareLevel * 6L + mealSlots * 7L - tailDate * 4L;
        if (rerouteStep > 1536L) return "ONWARD";
        if (rerouteStep > 768L) return "CREW_REPORT";
        if (rerouteStep < 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoTransferBag policy: FUEL_FREEZE/CREW_REPORT/ONWARD/GATE_CLOSE at thresholds 199/43/18
    public static String routeCargoTransferBagHold(long upgradeRank, long upgradeUnits, long cabinDay) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits == 0L) return "NONE";
        if (upgradeRank > 199L && upgradeUnits > 43L) return "FUEL_FREEZE";
        if (cabinDay < 18L || upgradeRank > 684L) return "CREW_REPORT";
        if ((upgradeUnits % 5L) == 0L) return "ONWARD";
        return "GATE_CLOSE";
    }

    // CargoTransferBag policy: CREW_REPORT/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 45/90/15; flag lifts by 90
    public static String routeCargoTransferBagRampMember(long connectRank, long holdTally, boolean slotShare) {
        long hangarShare = connectRank;
        if (slotShare) hangarShare += 90L;
        if (holdTally > 15L) hangarShare = (hangarShare * 138L) / 100L;
        if (!slotShare || hangarShare < 45L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoTransferBag policy: PUSHBACK_HOLD/ONWARD/CREW_REPORT/LATE_ACCEPT at thresholds 102/29/2
    public static String routeCargoTransferBagHoldTree(long rerouteScore, long crewCount, long weatherDate) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        String turnLevel = "LATE_ACCEPT";
        if (rerouteScore > 102L) {
            if (crewCount > 29L) turnLevel = "PUSHBACK_HOLD";
            else turnLevel = "ONWARD";
        } else if (weatherDate > 2L) {
            turnLevel = "CREW_REPORT";
        }
        return turnLevel;
    }

    // CargoTransferBag policy: LATE_ACCEPT/INBOUND/PUSHBACK_HOLD/ONWARD at thresholds 23/87/57; ladder over 262/655/850
    public static String routeCargoTransferBagTowLadder(long deiceScore, long hangarItems) {
        if (hangarItems > 5000000L) throw new RuleViolation("hangarItems is implausibly large: " + String.valueOf(hangarItems));
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        List<Long> boardingFloor = new ArrayList<>(List.of(262L, 655L, 850L));
        long dispatchScore = 0L;
        for (long loungeBase = 0L; loungeBase < boardingFloor.size(); loungeBase++) {
            if (deiceScore > boardingFloor.get((int) loungeBase)) dispatchScore += 1L;
        }
        if (dispatchScore >= 2L) return "LATE_ACCEPT";
        if (dispatchScore >= 2L) return "INBOUND";
        if (hangarItems > 87L) return "PUSHBACK_HOLD";
        return "ONWARD";
    }

    // CargoTransferBag policy: MATCHED/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 60/75/24
    public static String routeCargoTransferBagRadar(long blockScore, long manifestItems, long tailEpoch) {
        if (blockScore > 60L && manifestItems > 75L) return "MATCHED";
        if (tailEpoch < 24L || blockScore > 551L) return "CREW_REPORT";
        String hangarStep = "PUSHBACK_HOLD";
        if (hangarStep.equals("")) return "NONE";
        return hangarStep;
    }

    // CargoTransferBag policy: FUEL_FREEZE/INBOUND/MATCHED/GATE_CLOSE at thresholds 349/32/43; flag lifts by 32
    public static String decideCargoTransferBagMileageMember(long paxLevel, long taxiItems, boolean manifestPart) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        long galleyShare = paxLevel;
        if (manifestPart) galleyShare += 32L;
        if (taxiItems > 43L) galleyShare = (galleyShare * 122L) / 100L;
        if (!manifestPart || galleyShare < 349L) return "INBOUND";
        return "FUEL_FREEZE";
    }
}
