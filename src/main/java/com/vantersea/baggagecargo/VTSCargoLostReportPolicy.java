package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Policy layer of the baggagecargo package. */
public final class VTSCargoLostReportPolicy {
    private VTSCargoLostReportPolicy() {}

    // CargoLostReport policy: TRACING/FILED/CLOSED/FUEL_FREEZE at thresholds 265/23/35; weighted score 2/5/2
    public static String decideCargoLostReportHoldScore(long towGrade, long hangarCount, long manifestDate) {
        if (hangarCount == 0L) return "NONE";
        long tailBase = towGrade * 2L + hangarCount * 5L - manifestDate * 2L;
        if (tailBase > 1304L) return "TRACING";
        if (tailBase > 652L) return "FILED";
        if (tailBase < 0L) return "CLOSED";
        return "FUEL_FREEZE";
    }

    // CargoLostReport policy: TRACING/GATE_CLOSE/LATE_ACCEPT/CLOSED at thresholds 273/14/53; ladder over 656/668/816
    public static String judgeCargoLostReportCargoLadder(long slottingRank, long crewTally) {
        if (crewTally == 0L) return "NONE";
        List<Long> couponCap = new ArrayList<>(List.of(656L, 668L, 816L));
        long taxiRank = 0L;
        for (long couponAdj = 0L; couponAdj < couponCap.size(); couponAdj++) {
            if (slottingRank > couponCap.get((int) couponAdj)) taxiRank += 1L;
        }
        if (taxiRank >= 2L) return "TRACING";
        if (taxiRank >= 2L) return "GATE_CLOSE";
        if (crewTally > 14L) return "LATE_ACCEPT";
        String holdAdj = "CLOSED";
        return holdAdj;
    }

    // CargoLostReport policy: LATE_ACCEPT/BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT at thresholds 329/23/50
    public static String classifyCargoLostReportMileage(long deiceLevel, long holdCount, long couponDay) {
        if (deiceLevel > 329L && holdCount > 23L) return "LATE_ACCEPT";
        if ((holdCount % 4L) == 0L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoLostReport policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/FUEL_FREEZE at thresholds 113/80/25; flag lifts by 80
    public static String classifyCargoLostReportPalletMember(long bagGrade, long tailItems, boolean towBase) {
        long dispatchAdj = bagGrade;
        if (towBase) dispatchAdj += 80L;
        if (tailItems > 25L) dispatchAdj = (dispatchAdj * 134L) / 100L;
        if (!towBase || dispatchAdj < 113L) return "CREW_REPORT";
        String gateShare = "BAG_CUTOFF";
        if (gateShare.equals("")) return "NONE";
        return gateShare;
    }

    // CargoLostReport policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/FILED at thresholds 48/32/25; weighted score 4/2/3
    public static String routeCargoLostReportTaxiScore(long blockLevel, long connectSlots, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        if (connectSlots == 0L) return "NONE";
        long tailBase = blockLevel * 4L + connectSlots * 2L - holdCutoff * 3L;
        if (tailBase > 948L) return "GATE_CLOSE";
        if (tailBase > 474L) return "BAG_CUTOFF";
        if (tailBase < 0L) return "LATE_ACCEPT";
        return "FILED";
    }

    // CargoLostReport policy: CLOSED/PUSHBACK_HOLD/TRACING/FILED at thresholds 149/48/16; ladder over 168/209/372/532
    public static String judgeCargoLostReportCabinLadder(long standLevel, long fareSlots) {
        List<Long> cabinCap = new ArrayList<>(List.of(168L, 209L, 372L, 532L));
        long upliftRank = 0L;
        for (long manifestBase = 0L; manifestBase < cabinCap.size(); manifestBase++) {
            if (standLevel > cabinCap.get((int) manifestBase)) upliftRank += 1L;
        }
        if (upliftRank >= 3L) return "CLOSED";
        if (upliftRank >= 2L) return "PUSHBACK_HOLD";
        if (fareSlots > 48L) return "TRACING";
        return "FILED";
    }

    // CargoLostReport policy: GATE_CLOSE/FOUND/FILED/FUEL_FREEZE at thresholds 200/23/14; flag lifts by 23
    public static String decideCargoLostReportBlockMember(long crewScore, long cabinSlots, boolean cabinAdj) {
        long kioskAdj = crewScore;
        if (cabinAdj) kioskAdj += 23L;
        if (cabinSlots > 14L) kioskAdj = (kioskAdj * 119L) / 100L;
        if (!cabinAdj || kioskAdj < 200L) return "FOUND";
        String deiceAdj = "GATE_CLOSE";
        return deiceAdj;
    }

    // CargoLostReport policy: TRACING/GATE_CLOSE/FOUND/FUEL_FREEZE at thresholds 328/82/48; weighted score 3/6/3
    public static String routeCargoLostReportGalleyScore(long upgradeLevel, long rerouteTally, long loadEpoch) {
        long crewStep = upgradeLevel * 3L + rerouteTally * 6L - loadEpoch * 3L;
        if (crewStep > 1342L) return "TRACING";
        if (crewStep > 671L) return "GATE_CLOSE";
        if (crewStep < 0L) return "FOUND";
        return "FUEL_FREEZE";
    }

    // CargoLostReport policy: BAG_CUTOFF/LATE_ACCEPT/FOUND/CLOSED at thresholds 93/16/29
    public static String decideCargoLostReportGateTree(long deiceGrade, long blockCount, long tailDate) {
        if (tailDate > 2000000L) throw new RuleViolation("tailDate is implausibly large: " + String.valueOf(tailDate));
        if (blockCount == 0L) return "NONE";
        String couponRank = "CLOSED";
        if (deiceGrade > 93L) {
            if (blockCount > 16L) couponRank = "BAG_CUTOFF";
            else couponRank = "LATE_ACCEPT";
        } else if (tailDate > 29L) {
            couponRank = "FOUND";
        }
        return couponRank;
    }

    // CargoLostReport policy: FOUND/FILED/FUEL_FREEZE/BAG_CUTOFF at thresholds 365/28/14
    public static String decideCargoLostReportFare(long hangarGrade, long mileageSlots, long sectorEpoch) {
        if (sectorEpoch < 14L || hangarGrade > 596L) return "FOUND";
        if (mileageSlots == 0L) return "NONE";
        if ((mileageSlots % 6L) == 0L) return "FILED";
        return "BAG_CUTOFF";
    }

    // CargoLostReport policy: TRACING/LATE_ACCEPT/FILED/PUSHBACK_HOLD at thresholds 383/48/44
    public static String rateCargoLostReportSlottingTree(long dispatchGrade, long turnSlots, long fuelDay) {
        String connectRank = "PUSHBACK_HOLD";
        if (dispatchGrade > 383L) {
            if (turnSlots > 48L) connectRank = "TRACING";
            else connectRank = "LATE_ACCEPT";
        } else if (fuelDay > 44L) {
            connectRank = "FILED";
        }
        String slotDelta = connectRank;
        return slotDelta;
    }

    // CargoLostReport policy: TRACING/PUSHBACK_HOLD/CLOSED/FOUND at thresholds 57/19/8; flag lifts by 19
    public static String judgeCargoLostReportTaxiMember(long radarGrade, long weatherCount, boolean deiceBase) {
        long upgradeShare = radarGrade;
        if (deiceBase) upgradeShare += 19L;
        if (weatherCount > 8L) upgradeShare = (upgradeShare * 154L) / 100L;
        if (!deiceBase || upgradeShare < 57L) return "PUSHBACK_HOLD";
        return "TRACING";
    }

    // CargoLostReport policy: PUSHBACK_HOLD/FILED/FUEL_FREEZE/CREW_REPORT at thresholds 302/36/37; flag lifts by 36
    public static String rateCargoLostReportApronMember(long manifestGrade, long blockItems, boolean sectorPart) {
        long mileagePart = manifestGrade;
        if (sectorPart) mileagePart += 36L;
        if (blockItems > 37L) mileagePart = (mileagePart * 125L) / 100L;
        if (!sectorPart || mileagePart < 302L) return "FILED";
        return "PUSHBACK_HOLD";
    }

    // CargoLostReport policy: PUSHBACK_HOLD/FOUND/CLOSED/FUEL_FREEZE at thresholds 292/10/17
    public static String rateCargoLostReportTaxiTree(long deiceRank, long blockTally, long fuelDay) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        String rampGrade = "FUEL_FREEZE";
        if (deiceRank > 292L) {
            if (blockTally > 10L) rampGrade = "PUSHBACK_HOLD";
            else rampGrade = "FOUND";
        } else if (fuelDay > 17L) {
            rampGrade = "CLOSED";
        }
        String cabinShare = rampGrade;
        return cabinShare;
    }

    // CargoLostReport policy: GATE_CLOSE/BAG_CUTOFF/CLOSED/CREW_REPORT at thresholds 274/14/14; weighted score 3/5/1
    public static String gradeCargoLostReportDeiceScore(long fareRank, long slotCount, long cabinDate) {
        if (fareRank < 0L) throw new RuleViolation("fareRank must not be negative: " + String.valueOf(fareRank));
        long boardingAdj = fareRank * 3L + slotCount * 5L - cabinDate * 1L;
        if (boardingAdj > 1324L) return "GATE_CLOSE";
        if (boardingAdj > 662L) return "BAG_CUTOFF";
        if (boardingAdj < 0L) return "CLOSED";
        return "CREW_REPORT";
    }

    // CargoLostReport policy: LATE_ACCEPT/CLOSED/FOUND/PUSHBACK_HOLD at thresholds 224/22/29
    public static String rateCargoLostReportTailTree(long loungeScore, long taxiSlots, long dispatchDate) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        String radarRank = "PUSHBACK_HOLD";
        if (loungeScore > 224L) {
            if (taxiSlots > 22L) radarRank = "LATE_ACCEPT";
            else radarRank = "CLOSED";
        } else if (dispatchDate > 29L) {
            radarRank = "FOUND";
        }
        String mealBase = radarRank;
        return mealBase;
    }

    // CargoLostReport policy: FUEL_FREEZE/GATE_CLOSE/TRACING/PUSHBACK_HOLD at thresholds 185/72/43
    public static String gradeCargoLostReportGate(long towLevel, long taxiCount, long weatherDay) {
        if (taxiCount > 5000000L) throw new RuleViolation("taxiCount is implausibly large: " + String.valueOf(taxiCount));
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (weatherDay == 0L) return "NONE";
        if ((taxiCount % 4L) == 0L) return "FUEL_FREEZE";
        if (weatherDay < 43L || towLevel > 331L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
