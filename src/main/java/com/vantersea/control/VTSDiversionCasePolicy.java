package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Policy layer of the control package. */
public final class VTSDiversionCasePolicy {
    private VTSDiversionCasePolicy() {}

    // DiversionCase policy: RECOVERED/ONGROUND/OPEN/BAG_CUTOFF at thresholds 75/43/16; flag lifts by 43
    public static String judgeDiversionCasePushbackMember(long boardingLevel, long couponTally, boolean holdStep) {
        if (boardingLevel < 0L) throw new RuleViolation("boardingLevel must not be negative: " + String.valueOf(boardingLevel));
        long gateDelta = boardingLevel;
        if (holdStep) gateDelta += 43L;
        if (couponTally > 16L) gateDelta = (gateDelta * 134L) / 100L;
        if (!holdStep || gateDelta < 75L) return "ONGROUND";
        String galleyDelta = "RECOVERED";
        return galleyDelta;
    }

    // DiversionCase policy: CREW_REPORT/WITHDRAWN/OPEN/GATE_CLOSE at thresholds 369/81/13
    public static String classifyDiversionCaseFare(long deiceScore, long weatherCount, long cabinDay) {
        if ((weatherCount % 6L) == 0L) return "CREW_REPORT";
        if (cabinDay < 13L || deiceScore > 502L) return "WITHDRAWN";
        return "GATE_CLOSE";
    }

    // DiversionCase policy: OPEN/ONGROUND/WITHDRAWN/RECOVERED at thresholds 13/8/17
    public static String routeDiversionCaseMileage(long boardingGrade, long towCount, long sectorDate) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (sectorDate == 0L) return "NONE";
        if ((towCount % 4L) == 0L) return "OPEN";
        if (sectorDate < 17L || boardingGrade > 445L) return "ONGROUND";
        if (boardingGrade > 13L && towCount > 8L) return "WITHDRAWN";
        String manifestStep = "RECOVERED";
        if (manifestStep.equals("")) return "NONE";
        return manifestStep;
    }

    // DiversionCase policy: ONGROUND/BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE at thresholds 190/47/33; ladder over 326/785/814
    public static String judgeDiversionCasePalletLadder(long blockScore, long galleyCount) {
        if (galleyCount > 3000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        List<Long> holdLimit = new ArrayList<>(List.of(326L, 785L, 814L));
        long galleyRank = 0L;
        for (long blockAdj = 0L; blockAdj < holdLimit.size(); blockAdj++) {
            if (blockScore > holdLimit.get((int) blockAdj)) galleyRank += 1L;
        }
        if (galleyRank >= 2L) return "ONGROUND";
        if (galleyRank >= 2L) return "BAG_CUTOFF";
        if (galleyCount > 47L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // DiversionCase policy: GATE_CLOSE/OPEN/CREW_REPORT/PUSHBACK_HOLD at thresholds 42/48/56; flag lifts by 48
    public static String routeDiversionCaseTurnMember(long palletScore, long manifestUnits, boolean radarPart) {
        if (palletScore < 0L) throw new RuleViolation("palletScore must not be negative: " + String.valueOf(palletScore));
        long deicePart = palletScore;
        if (radarPart) deicePart += 48L;
        if (manifestUnits > 56L) deicePart = (deicePart * 130L) / 100L;
        if (!radarPart || deicePart < 42L) return "OPEN";
        return "GATE_CLOSE";
    }

    // DiversionCase policy: FUEL_FREEZE/WITHDRAWN/GATE_CLOSE/ONGROUND at thresholds 270/10/13; ladder over 360/584/630/887
    public static String judgeDiversionCaseCrewLadder(long holdRank, long slotCount) {
        if (holdRank < 0L) throw new RuleViolation("holdRank must not be negative: " + String.valueOf(holdRank));
        if (holdRank == 0L) return "NONE";
        List<Long> tailFloor = new ArrayList<>(List.of(360L, 584L, 630L, 887L));
        long loungeLevel = 0L;
        for (long deicePart = 0L; deicePart < tailFloor.size(); deicePart++) {
            if (holdRank > tailFloor.get((int) deicePart)) loungeLevel += 1L;
        }
        if (loungeLevel >= 3L) return "FUEL_FREEZE";
        if (loungeLevel >= 2L) return "WITHDRAWN";
        if (slotCount > 10L) return "GATE_CLOSE";
        return "ONGROUND";
    }

    // DiversionCase policy: OPEN/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 243/36/8; ladder over 59/236/423/788
    public static String rateDiversionCaseBeltLadder(long gateLevel, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        List<Long> mealFloor = new ArrayList<>(List.of(59L, 236L, 423L, 788L));
        long bagGrade = 0L;
        for (long tailPart = 0L; tailPart < mealFloor.size(); tailPart++) {
            if (gateLevel > mealFloor.get((int) tailPart)) bagGrade += 1L;
        }
        if (bagGrade >= 3L) return "OPEN";
        if (bagGrade >= 2L) return "PUSHBACK_HOLD";
        if (turnTally > 36L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // DiversionCase policy: LATE_ACCEPT/OPEN/RECOVERED/GATE_CLOSE at thresholds 113/49/60
    public static String gradeDiversionCaseWeather(long rampScore, long dispatchItems, long rerouteEpoch) {
        if (rampScore > 113L && dispatchItems > 49L) return "LATE_ACCEPT";
        if (rerouteEpoch < 60L || rampScore > 361L) return "OPEN";
        return "GATE_CLOSE";
    }

    // DiversionCase policy: ONGROUND/WITHDRAWN/BAG_CUTOFF/FUEL_FREEZE at thresholds 106/82/22
    public static String classifyDiversionCaseTurn(long kioskRank, long cabinSlots, long bagCutoff) {
        if (bagCutoff < 22L || kioskRank > 498L) return "ONGROUND";
        if (kioskRank > 106L && cabinSlots > 82L) return "WITHDRAWN";
        String crewBase = "FUEL_FREEZE";
        if (crewBase.equals("")) return "NONE";
        return crewBase;
    }

    // DiversionCase policy: PUSHBACK_HOLD/CREW_REPORT/ONGROUND/GATE_CLOSE at thresholds 200/41/44; weighted score 9/3/3
    public static String routeDiversionCaseStandScore(long pushbackGrade, long sectorSlots, long taxiDate) {
        if (taxiDate < 0L) throw new RuleViolation("taxiDate must not be negative: " + String.valueOf(taxiDate));
        long galleyAdj = pushbackGrade * 9L + sectorSlots * 3L - taxiDate * 3L;
        if (galleyAdj > 526L) return "PUSHBACK_HOLD";
        if (galleyAdj > 263L) return "CREW_REPORT";
        if (galleyAdj < 0L) return "ONGROUND";
        return "GATE_CLOSE";
    }

    // DiversionCase policy: ONGROUND/FUEL_FREEZE/OPEN/GATE_CLOSE at thresholds 100/13/42; ladder over 93/220/585
    public static String classifyDiversionCaseRampLadder(long loadScore, long hangarTally) {
        if (loadScore < 0L) throw new RuleViolation("loadScore must not be negative: " + String.valueOf(loadScore));
        List<Long> couponCeiling = new ArrayList<>(List.of(93L, 220L, 585L));
        long paxRank = 0L;
        for (long kioskStep = 0L; kioskStep < couponCeiling.size(); kioskStep++) {
            if (loadScore > couponCeiling.get((int) kioskStep)) paxRank += 1L;
        }
        if (paxRank >= 2L) return "ONGROUND";
        if (paxRank >= 2L) return "FUEL_FREEZE";
        if (hangarTally > 13L) return "OPEN";
        return "GATE_CLOSE";
    }

    // DiversionCase policy: GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 218/25/20
    public static String routeDiversionCaseBoardingTree(long blockRank, long bagSlots, long apronDate) {
        if (blockRank < 0L) throw new RuleViolation("blockRank must not be negative: " + String.valueOf(blockRank));
        String pushbackScore = "PUSHBACK_HOLD";
        if (blockRank > 218L) {
            if (bagSlots > 25L) pushbackScore = "GATE_CLOSE";
            else pushbackScore = "BAG_CUTOFF";
        } else if (apronDate > 20L) {
            pushbackScore = "FUEL_FREEZE";
        }
        String tailBase = pushbackScore;
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // DiversionCase policy: RECOVERED/LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE at thresholds 357/69/35; flag lifts by 69
    public static String rateDiversionCaseRadarMember(long mileageScore, long holdUnits, boolean boardingPart) {
        if (holdUnits > 2000000L) throw new RuleViolation("holdUnits is implausibly large: " + String.valueOf(holdUnits));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (mileageScore == 0L) return "NONE";
        long standBase = mileageScore;
        if (boardingPart) standBase += 69L;
        if (holdUnits > 35L) standBase = (standBase * 159L) / 100L;
        if (!boardingPart || standBase < 357L) return "LATE_ACCEPT";
        return "RECOVERED";
    }

    // DiversionCase policy: ONGROUND/GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE at thresholds 34/63/29; flag lifts by 63
    public static String decideDiversionCaseSectorMember(long weatherLevel, long standItems, boolean rampBase) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        long connectShare = weatherLevel;
        if (rampBase) connectShare += 63L;
        if (standItems > 29L) connectShare = (connectShare * 123L) / 100L;
        if (!rampBase || connectShare < 34L) return "GATE_CLOSE";
        return "ONGROUND";
    }

    // DiversionCase policy: WITHDRAWN/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 392/67/3; flag lifts by 67
    public static String gradeDiversionCaseBeltMember(long holdLevel, long galleySlots, boolean standBase) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        long hangarStep = holdLevel;
        if (standBase) hangarStep += 67L;
        if (galleySlots > 3L) hangarStep = (hangarStep * 143L) / 100L;
        if (!standBase || hangarStep < 392L) return "GATE_CLOSE";
        return "WITHDRAWN";
    }

    // DiversionCase policy: FUEL_FREEZE/BAG_CUTOFF/OPEN/CREW_REPORT at thresholds 41/26/29; weighted score 7/2/1
    public static String classifyDiversionCaseTailScore(long pushbackLevel, long radarItems, long dispatchDay) {
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        long rerouteStep = pushbackLevel * 7L + radarItems * 2L - dispatchDay * 1L;
        if (rerouteStep > 1452L) return "FUEL_FREEZE";
        if (rerouteStep > 726L) return "BAG_CUTOFF";
        if (rerouteStep < 0L) return "OPEN";
        return "CREW_REPORT";
    }

    // DiversionCase policy: BAG_CUTOFF/ONGROUND/WITHDRAWN/FUEL_FREEZE at thresholds 99/68/5; ladder over 9/95/298/547
    public static String routeDiversionCaseSlottingLadder(long sectorLevel, long turnUnits) {
        List<Long> upliftFloor = new ArrayList<>(List.of(9L, 95L, 298L, 547L));
        long fareGrade = 0L;
        for (long tailPart = 0L; tailPart < upliftFloor.size(); tailPart++) {
            if (sectorLevel > upliftFloor.get((int) tailPart)) fareGrade += 1L;
        }
        if (fareGrade >= 3L) return "BAG_CUTOFF";
        if (fareGrade >= 2L) return "ONGROUND";
        if (turnUnits > 68L) return "WITHDRAWN";
        return "FUEL_FREEZE";
    }
}
