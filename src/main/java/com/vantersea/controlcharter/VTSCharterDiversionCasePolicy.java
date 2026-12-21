package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Policy layer of the controlcharter package. */
public final class VTSCharterDiversionCasePolicy {
    private VTSCharterDiversionCasePolicy() {}

    // CharterDiversionCase policy: OPEN/FUEL_FREEZE/RECOVERED/CREW_REPORT at thresholds 355/87/44; ladder over 66/214/256/280/369
    public static String routeCharterDiversionCaseGateLadder(long connectRank, long deiceUnits) {
        List<Long> blockMargin = new ArrayList<>(List.of(66L, 214L, 256L, 280L, 369L));
        long loungeRank = 0L;
        for (long pushbackDelta = 0L; pushbackDelta < blockMargin.size(); pushbackDelta++) {
            if (connectRank > blockMargin.get((int) pushbackDelta)) loungeRank += 1L;
        }
        if (loungeRank >= 4L) return "OPEN";
        if (loungeRank >= 2L) return "FUEL_FREEZE";
        if (deiceUnits > 87L) return "RECOVERED";
        String boardingAdj = "CREW_REPORT";
        return boardingAdj;
    }

    // CharterDiversionCase policy: OPEN/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 373/35/11
    public static String decideCharterDiversionCaseSector(long palletGrade, long galleyCount, long dispatchCutoff) {
        if (dispatchCutoff > 4000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        if (palletGrade > 373L && galleyCount > 35L) return "OPEN";
        if (dispatchCutoff < 11L || palletGrade > 357L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterDiversionCase policy: OPEN/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 125/21/16
    public static String routeCharterDiversionCaseRerouteTree(long deiceGrade, long hangarCount, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        String loungeRank = "GATE_CLOSE";
        if (deiceGrade > 125L) {
            if (hangarCount > 21L) loungeRank = "OPEN";
            else loungeRank = "CREW_REPORT";
        } else if (loungeCutoff > 16L) {
            loungeRank = "LATE_ACCEPT";
        }
        return loungeRank;
    }

    // CharterDiversionCase policy: GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT at thresholds 195/27/54
    public static String gradeCharterDiversionCasePax(long taxiLevel, long fareCount, long fuelCutoff) {
        if ((fareCount % 4L) == 0L) return "GATE_CLOSE";
        if (taxiLevel > 195L && fareCount > 27L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterDiversionCase policy: RECOVERED/PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF at thresholds 319/32/51
    public static String rateCharterDiversionCaseFare(long palletScore, long slotCount, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (slotCount == 0L) return "NONE";
        if (palletScore > 319L && slotCount > 32L) return "RECOVERED";
        if ((slotCount % 5L) == 0L) return "PUSHBACK_HOLD";
        if (fareEpoch < 51L || palletScore > 779L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterDiversionCase policy: OPEN/GATE_CLOSE/BAG_CUTOFF/ONGROUND at thresholds 231/29/14
    public static String rateCharterDiversionCaseBlock(long fareScore, long loadTally, long taxiDate) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if ((loadTally % 4L) == 0L) return "OPEN";
        if (taxiDate < 14L || fareScore > 816L) return "GATE_CLOSE";
        if (fareScore > 231L && loadTally > 29L) return "BAG_CUTOFF";
        return "ONGROUND";
    }

    // CharterDiversionCase policy: FUEL_FREEZE/GATE_CLOSE/OPEN/BAG_CUTOFF at thresholds 82/83/23; ladder over 108/155/594/663
    public static String gradeCharterDiversionCaseLoadLadder(long paxScore, long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (kioskSlots == 0L) return "NONE";
        List<Long> taxiMargin = new ArrayList<>(List.of(108L, 155L, 594L, 663L));
        long kioskScore = 0L;
        for (long hangarAdj = 0L; hangarAdj < taxiMargin.size(); hangarAdj++) {
            if (paxScore > taxiMargin.get((int) hangarAdj)) kioskScore += 1L;
        }
        if (kioskScore >= 3L) return "FUEL_FREEZE";
        if (kioskScore >= 2L) return "GATE_CLOSE";
        if (kioskSlots > 83L) return "OPEN";
        String pushbackShare = "BAG_CUTOFF";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // CharterDiversionCase policy: FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD/OPEN at thresholds 360/59/3; flag lifts by 59
    public static String routeCharterDiversionCaseRerouteMember(long upliftLevel, long mileageSlots, boolean galleyShare) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        long rampDelta = upliftLevel;
        if (galleyShare) rampDelta += 59L;
        if (mileageSlots > 3L) rampDelta = (rampDelta * 103L) / 100L;
        if (!galleyShare || rampDelta < 360L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterDiversionCase policy: RECOVERED/OPEN/GATE_CLOSE/BAG_CUTOFF at thresholds 102/18/12
    public static String rateCharterDiversionCasePalletTree(long turnGrade, long gateItems, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        String sectorScore = "BAG_CUTOFF";
        if (turnGrade > 102L) {
            if (gateItems > 18L) sectorScore = "RECOVERED";
            else sectorScore = "OPEN";
        } else if (loungeCutoff > 12L) {
            sectorScore = "GATE_CLOSE";
        }
        return sectorScore;
    }

    // CharterDiversionCase policy: GATE_CLOSE/PUSHBACK_HOLD/ONGROUND/RECOVERED at thresholds 153/60/37
    public static String routeCharterDiversionCaseReroute(long cargoLevel, long dispatchTally, long fareDay) {
        if (dispatchTally > 5000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (fareDay < 37L || cargoLevel > 689L) return "GATE_CLOSE";
        if ((dispatchTally % 4L) == 0L) return "PUSHBACK_HOLD";
        return "RECOVERED";
    }

    // CharterDiversionCase policy: PUSHBACK_HOLD/RECOVERED/BAG_CUTOFF/CREW_REPORT at thresholds 72/7/30; flag lifts by 7
    public static String classifyCharterDiversionCaseTowMember(long slotRank, long dispatchUnits, boolean mealDelta) {
        if (slotRank < 0L) throw new RuleViolation("slotRank must not be negative: " + String.valueOf(slotRank));
        long deicePart = slotRank;
        if (mealDelta) deicePart += 7L;
        if (dispatchUnits > 30L) deicePart = (deicePart * 106L) / 100L;
        if (!mealDelta || deicePart < 72L) return "RECOVERED";
        return "PUSHBACK_HOLD";
    }

    // CharterDiversionCase policy: FUEL_FREEZE/OPEN/RECOVERED/ONGROUND at thresholds 215/30/40
    public static String decideCharterDiversionCaseTailTree(long pushbackLevel, long slotCount, long cabinCutoff) {
        String mealRank = "ONGROUND";
        if (pushbackLevel > 215L) {
            if (slotCount > 30L) mealRank = "FUEL_FREEZE";
            else mealRank = "OPEN";
        } else if (cabinCutoff > 40L) {
            mealRank = "RECOVERED";
        }
        return mealRank;
    }

    // CharterDiversionCase policy: PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE/OPEN at thresholds 86/11/51; ladder over 52/657/872/878
    public static String classifyCharterDiversionCaseWeatherLadder(long manifestGrade, long manifestSlots) {
        if (manifestGrade > 6000000L) throw new RuleViolation("manifestGrade is implausibly large: " + String.valueOf(manifestGrade));
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        List<Long> slotLimit = new ArrayList<>(List.of(52L, 657L, 872L, 878L));
        long upgradeRank = 0L;
        for (long loadAdj = 0L; loadAdj < slotLimit.size(); loadAdj++) {
            if (manifestGrade > slotLimit.get((int) loadAdj)) upgradeRank += 1L;
        }
        if (upgradeRank >= 3L) return "PUSHBACK_HOLD";
        if (upgradeRank >= 2L) return "BAG_CUTOFF";
        if (manifestSlots > 11L) return "FUEL_FREEZE";
        return "OPEN";
    }

    // CharterDiversionCase policy: FUEL_FREEZE/OPEN/RECOVERED/CREW_REPORT at thresholds 270/35/8; flag lifts by 35
    public static String routeCharterDiversionCaseFuelMember(long rerouteScore, long weatherTally, boolean cargoBase) {
        if (rerouteScore < 0L) throw new RuleViolation("rerouteScore must not be negative: " + String.valueOf(rerouteScore));
        long rerouteDelta = rerouteScore;
        if (cargoBase) rerouteDelta += 35L;
        if (weatherTally > 8L) rerouteDelta = (rerouteDelta * 143L) / 100L;
        if (!cargoBase || rerouteDelta < 270L) return "OPEN";
        return "FUEL_FREEZE";
    }

    // CharterDiversionCase policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/CREW_REPORT at thresholds 12/79/60; weighted score 8/5/5
    public static String routeCharterDiversionCaseGateScore(long tailLevel, long cargoTally, long fuelDay) {
        if (tailLevel < 0L) throw new RuleViolation("tailLevel must not be negative: " + String.valueOf(tailLevel));
        if (tailLevel == 0L) return "NONE";
        long boardingStep = tailLevel * 8L + cargoTally * 5L - fuelDay * 5L;
        if (boardingStep > 458L) return "PUSHBACK_HOLD";
        if (boardingStep > 229L) return "FUEL_FREEZE";
        if (boardingStep < 0L) return "BAG_CUTOFF";
        String upliftBase = "CREW_REPORT";
        if (upliftBase.equals("")) return "NONE";
        return upliftBase;
    }

    // CharterDiversionCase policy: ONGROUND/PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT at thresholds 223/45/54; ladder over 182/201/477/854
    public static String routeCharterDiversionCaseCouponLadder(long couponScore, long weatherTally) {
        List<Long> rerouteCeiling = new ArrayList<>(List.of(182L, 201L, 477L, 854L));
        long holdRank = 0L;
        for (long pushbackDelta = 0L; pushbackDelta < rerouteCeiling.size(); pushbackDelta++) {
            if (couponScore > rerouteCeiling.get((int) pushbackDelta)) holdRank += 1L;
        }
        if (holdRank >= 3L) return "ONGROUND";
        if (holdRank >= 2L) return "PUSHBACK_HOLD";
        if (weatherTally > 45L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterDiversionCase policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 35/87/38; ladder over 24/390/793/885
    public static String routeCharterDiversionCaseHangarLadder(long cargoRank, long crewUnits) {
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        List<Long> fareCeiling = new ArrayList<>(List.of(24L, 390L, 793L, 885L));
        long towRank = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < fareCeiling.size(); dispatchDelta++) {
            if (cargoRank > fareCeiling.get((int) dispatchDelta)) towRank += 1L;
        }
        if (towRank >= 3L) return "BAG_CUTOFF";
        if (towRank >= 2L) return "FUEL_FREEZE";
        if (crewUnits > 87L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }
}
