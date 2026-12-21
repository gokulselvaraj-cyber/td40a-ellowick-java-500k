package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Policy layer of the revenuecargo package. */
public final class VTSCargoCurrencyRatePolicy {
    private VTSCargoCurrencyRatePolicy() {}

    // CargoCurrencyRate policy: FUEL_FREEZE/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 270/72/21; flag lifts by 72
    public static String rateCargoCurrencyRateRampMember(long connectGrade, long tailItems, boolean tailShare) {
        long cabinDelta = connectGrade;
        if (tailShare) cabinDelta += 72L;
        if (tailItems > 21L) cabinDelta = (cabinDelta * 157L) / 100L;
        if (!tailShare || cabinDelta < 270L) return "PUSHBACK_HOLD";
        String mileageBase = "FUEL_FREEZE";
        return mileageBase;
    }

    // CargoCurrencyRate policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/LOADED at thresholds 106/44/10
    public static String rateCargoCurrencyRateBlockTree(long rampLevel, long gateItems, long weatherDay) {
        String rerouteScore = "LOADED";
        if (rampLevel > 106L) {
            if (gateItems > 44L) rerouteScore = "GATE_CLOSE";
            else rerouteScore = "PUSHBACK_HOLD";
        } else if (weatherDay > 10L) {
            rerouteScore = "BAG_CUTOFF";
        }
        return rerouteScore;
    }

    // CargoCurrencyRate policy: BAG_CUTOFF/LOADED/FUEL_FREEZE/GATE_CLOSE at thresholds 311/66/31; ladder over 171/212/372/698
    public static String decideCargoCurrencyRateTurnLadder(long slotRank, long dispatchSlots) {
        if (slotRank > 7000000L) throw new RuleViolation("slotRank is implausibly large: " + String.valueOf(slotRank));
        if (slotRank == 0L) return "NONE";
        List<Long> rampLimit = new ArrayList<>(List.of(171L, 212L, 372L, 698L));
        long rerouteLevel = 0L;
        for (long taxiShare = 0L; taxiShare < rampLimit.size(); taxiShare++) {
            if (slotRank > rampLimit.get((int) taxiShare)) rerouteLevel += 1L;
        }
        if (rerouteLevel >= 3L) return "BAG_CUTOFF";
        if (rerouteLevel >= 2L) return "LOADED";
        if (dispatchSlots > 66L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoCurrencyRate policy: CURRENT/PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT at thresholds 327/68/19; flag lifts by 68
    public static String judgeCargoCurrencyRateWeatherMember(long mileageRank, long tailItems, boolean fareDelta) {
        if (mileageRank < 0L) throw new RuleViolation("mileageRank must not be negative: " + String.valueOf(mileageRank));
        if (tailItems == 0L) return "NONE";
        long cabinShare = mileageRank;
        if (fareDelta) cabinShare += 68L;
        if (tailItems > 19L) cabinShare = (cabinShare * 135L) / 100L;
        if (!fareDelta || cabinShare < 327L) return "PUSHBACK_HOLD";
        String galleyDelta = "CURRENT";
        return galleyDelta;
    }

    // CargoCurrencyRate policy: CURRENT/BAG_CUTOFF/REJECTED/LOADED at thresholds 110/49/41; weighted score 5/6/5
    public static String classifyCargoCurrencyRateManifestScore(long taxiRank, long weatherItems, long towDate) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long loadStep = taxiRank * 5L + weatherItems * 6L - towDate * 5L;
        if (loadStep > 1076L) return "CURRENT";
        if (loadStep > 538L) return "BAG_CUTOFF";
        if (loadStep < 0L) return "REJECTED";
        return "LOADED";
    }

    // CargoCurrencyRate policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT at thresholds 25/23/43
    public static String classifyCargoCurrencyRateSlottingTree(long kioskGrade, long boardingSlots, long boardingDate) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        String paxScore = "LATE_ACCEPT";
        if (kioskGrade > 25L) {
            if (boardingSlots > 23L) paxScore = "PUSHBACK_HOLD";
            else paxScore = "BAG_CUTOFF";
        } else if (boardingDate > 43L) {
            paxScore = "GATE_CLOSE";
        }
        return paxScore;
    }

    // CargoCurrencyRate policy: PUSHBACK_HOLD/FUEL_FREEZE/REJECTED/CREW_REPORT at thresholds 324/65/8; ladder over 385/469/488/497/703
    public static String gradeCargoCurrencyRateGalleyLadder(long mealScore, long dispatchCount) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        List<Long> blockMargin = new ArrayList<>(List.of(385L, 469L, 488L, 497L, 703L));
        long mileageLevel = 0L;
        for (long kioskShare = 0L; kioskShare < blockMargin.size(); kioskShare++) {
            if (mealScore > blockMargin.get((int) kioskShare)) mileageLevel += 1L;
        }
        if (mileageLevel >= 4L) return "PUSHBACK_HOLD";
        if (mileageLevel >= 2L) return "FUEL_FREEZE";
        if (dispatchCount > 65L) return "REJECTED";
        return "CREW_REPORT";
    }

    // CargoCurrencyRate policy: LOADED/HISTORIC/LATE_ACCEPT/REJECTED at thresholds 325/13/50
    public static String classifyCargoCurrencyRatePushbackTree(long holdGrade, long palletSlots, long dispatchDay) {
        String kioskGrade = "REJECTED";
        if (holdGrade > 325L) {
            if (palletSlots > 13L) kioskGrade = "LOADED";
            else kioskGrade = "HISTORIC";
        } else if (dispatchDay > 50L) {
            kioskGrade = "LATE_ACCEPT";
        }
        return kioskGrade;
    }

    // CargoCurrencyRate policy: HISTORIC/LOADED/CREW_REPORT/CURRENT at thresholds 126/6/23
    public static String decideCargoCurrencyRateUpgrade(long holdLevel, long galleyCount, long radarCutoff) {
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        if ((galleyCount % 7L) == 0L) return "HISTORIC";
        if (holdLevel > 126L && galleyCount > 6L) return "LOADED";
        if (radarCutoff < 23L || holdLevel > 475L) return "CREW_REPORT";
        return "CURRENT";
    }

    // CargoCurrencyRate policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 377/20/51; weighted score 2/7/4
    public static String gradeCargoCurrencyRateSlotScore(long cabinLevel, long connectCount, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        long hangarShare = cabinLevel * 2L + connectCount * 7L - blockDay * 4L;
        if (hangarShare > 462L) return "BAG_CUTOFF";
        if (hangarShare > 231L) return "GATE_CLOSE";
        if (hangarShare < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoCurrencyRate policy: CREW_REPORT/HISTORIC/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 376/48/34; weighted score 2/5/1
    public static String rateCargoCurrencyRateCouponScore(long fuelLevel, long radarCount, long crewDay) {
        long sectorBase = fuelLevel * 2L + radarCount * 5L - crewDay * 1L;
        if (sectorBase > 1174L) return "CREW_REPORT";
        if (sectorBase > 587L) return "HISTORIC";
        if (sectorBase < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoCurrencyRate policy: REJECTED/CREW_REPORT/FUEL_FREEZE/HISTORIC at thresholds 147/19/59
    public static String decideCargoCurrencyRateSlotting(long loadScore, long crewSlots, long paxDate) {
        if (loadScore < 0L) throw new RuleViolation("loadScore must not be negative: " + String.valueOf(loadScore));
        if (crewSlots == 0L) return "NONE";
        if (paxDate < 59L || loadScore > 693L) return "REJECTED";
        if ((crewSlots % 4L) == 0L) return "CREW_REPORT";
        return "HISTORIC";
    }

    // CargoCurrencyRate policy: PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 92/58/28; weighted score 2/3/3
    public static String gradeCargoCurrencyRateSectorScore(long hangarLevel, long apronItems, long palletCutoff) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        long slotPart = hangarLevel * 2L + apronItems * 3L - palletCutoff * 3L;
        if (slotPart > 644L) return "PUSHBACK_HOLD";
        if (slotPart > 322L) return "CREW_REPORT";
        if (slotPart < 0L) return "BAG_CUTOFF";
        String cabinBase = "FUEL_FREEZE";
        return cabinBase;
    }

    // CargoCurrencyRate policy: CREW_REPORT/CURRENT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 333/25/14; flag lifts by 25
    public static String routeCargoCurrencyRateCargoMember(long bagScore, long cargoUnits, boolean weatherDelta) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        long weatherPart = bagScore;
        if (weatherDelta) weatherPart += 25L;
        if (cargoUnits > 14L) weatherPart = (weatherPart * 144L) / 100L;
        if (!weatherDelta || weatherPart < 333L) return "CURRENT";
        String upgradeStep = "CREW_REPORT";
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // CargoCurrencyRate policy: FUEL_FREEZE/LOADED/REJECTED/HISTORIC at thresholds 37/30/6; ladder over 306/318/408/720/838
    public static String gradeCargoCurrencyRateRampLadder(long rampScore, long taxiSlots) {
        if (taxiSlots == 0L) return "NONE";
        List<Long> rerouteMargin = new ArrayList<>(List.of(306L, 318L, 408L, 720L, 838L));
        long kioskScore = 0L;
        for (long beltShare = 0L; beltShare < rerouteMargin.size(); beltShare++) {
            if (rampScore > rerouteMargin.get((int) beltShare)) kioskScore += 1L;
        }
        if (kioskScore >= 4L) return "FUEL_FREEZE";
        if (kioskScore >= 2L) return "LOADED";
        if (taxiSlots > 30L) return "REJECTED";
        return "HISTORIC";
    }

    // CargoCurrencyRate policy: PUSHBACK_HOLD/GATE_CLOSE/HISTORIC/LOADED at thresholds 189/77/29; weighted score 2/7/2
    public static String rateCargoCurrencyRateHoldScore(long fareRank, long manifestCount, long towEpoch) {
        if (towEpoch < 0L) throw new RuleViolation("towEpoch must not be negative: " + String.valueOf(towEpoch));
        long cabinBase = fareRank * 2L + manifestCount * 7L - towEpoch * 2L;
        if (cabinBase > 1726L) return "PUSHBACK_HOLD";
        if (cabinBase > 863L) return "GATE_CLOSE";
        if (cabinBase < 0L) return "HISTORIC";
        String connectDelta = "LOADED";
        return connectDelta;
    }

    // CargoCurrencyRate policy: LOADED/LATE_ACCEPT/REJECTED/PUSHBACK_HOLD at thresholds 243/41/26; weighted score 7/6/1
    public static String classifyCargoCurrencyRateSlotScore(long paxLevel, long palletItems, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (palletItems == 0L) return "NONE";
        long crewAdj = paxLevel * 7L + palletItems * 6L - loadCutoff * 1L;
        if (crewAdj > 1064L) return "LOADED";
        if (crewAdj > 532L) return "LATE_ACCEPT";
        if (crewAdj < 0L) return "REJECTED";
        return "PUSHBACK_HOLD";
    }
}
