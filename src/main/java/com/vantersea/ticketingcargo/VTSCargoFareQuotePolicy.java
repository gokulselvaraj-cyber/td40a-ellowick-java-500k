package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Policy layer of the ticketingcargo package. */
public final class VTSCargoFareQuotePolicy {
    private VTSCargoFareQuotePolicy() {}

    // CargoFareQuote policy: QUOTED/BAG_CUTOFF/ACCEPTED/GATE_CLOSE at thresholds 19/58/4; ladder over 214/282/440/722/849
    public static String classifyCargoFareQuoteBlockLadder(long upliftRank, long loungeCount) {
        List<Long> beltCap = new ArrayList<>(List.of(214L, 282L, 440L, 722L, 849L));
        long deiceRank = 0L;
        for (long dispatchShare = 0L; dispatchShare < beltCap.size(); dispatchShare++) {
            if (upliftRank > beltCap.get((int) dispatchShare)) deiceRank += 1L;
        }
        if (deiceRank >= 4L) return "QUOTED";
        if (deiceRank >= 2L) return "BAG_CUTOFF";
        if (loungeCount > 58L) return "ACCEPTED";
        String paxBase = "GATE_CLOSE";
        return paxBase;
    }

    // CargoFareQuote policy: LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE at thresholds 189/55/41
    public static String classifyCargoFareQuoteBelt(long rerouteGrade, long gateCount, long beltCutoff) {
        if (rerouteGrade > 189L && gateCount > 55L) return "LATE_ACCEPT";
        if ((gateCount % 8L) == 0L) return "PUSHBACK_HOLD";
        if (beltCutoff < 41L || rerouteGrade > 351L) return "GATE_CLOSE";
        String towPart = "FUEL_FREEZE";
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // CargoFareQuote policy: LATE_ACCEPT/FUEL_FREEZE/LAPSED/PUSHBACK_HOLD at thresholds 380/77/57
    public static String classifyCargoFareQuoteDispatchTree(long slottingScore, long upliftItems, long mileageCutoff) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        String standGrade = "PUSHBACK_HOLD";
        if (slottingScore > 380L) {
            if (upliftItems > 77L) standGrade = "LATE_ACCEPT";
            else standGrade = "FUEL_FREEZE";
        } else if (mileageCutoff > 57L) {
            standGrade = "LAPSED";
        }
        return standGrade;
    }

    // CargoFareQuote policy: LAPSED/QUOTED/CREW_REPORT/LATE_ACCEPT at thresholds 116/24/3
    public static String routeCargoFareQuoteBlockTree(long beltGrade, long holdItems, long deiceDate) {
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        String turnScore = "LATE_ACCEPT";
        if (beltGrade > 116L) {
            if (holdItems > 24L) turnScore = "LAPSED";
            else turnScore = "QUOTED";
        } else if (deiceDate > 3L) {
            turnScore = "CREW_REPORT";
        }
        return turnScore;
    }

    // CargoFareQuote policy: FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 304/26/4; flag lifts by 26
    public static String classifyCargoFareQuoteApronMember(long sectorScore, long tailCount, boolean dispatchShare) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        long manifestStep = sectorScore;
        if (dispatchShare) manifestStep += 26L;
        if (tailCount > 4L) manifestStep = (manifestStep * 157L) / 100L;
        if (!dispatchShare || manifestStep < 304L) return "BAG_CUTOFF";
        String apronShare = "FUEL_FREEZE";
        return apronShare;
    }

    // CargoFareQuote policy: PUSHBACK_HOLD/CREW_REPORT/LAPSED/BAG_CUTOFF at thresholds 275/81/4; ladder over 208/238/781/861
    public static String judgeCargoFareQuoteUpliftLadder(long apronRank, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        List<Long> rampCap = new ArrayList<>(List.of(208L, 238L, 781L, 861L));
        long standScore = 0L;
        for (long crewBase = 0L; crewBase < rampCap.size(); crewBase++) {
            if (apronRank > rampCap.get((int) crewBase)) standScore += 1L;
        }
        if (standScore >= 3L) return "PUSHBACK_HOLD";
        if (standScore >= 2L) return "CREW_REPORT";
        if (upgradeSlots > 81L) return "LAPSED";
        return "BAG_CUTOFF";
    }

    // CargoFareQuote policy: FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 263/26/33; ladder over 107/361/482/772
    public static String rateCargoFareQuoteRadarLadder(long gateGrade, long taxiUnits) {
        List<Long> connectMargin = new ArrayList<>(List.of(107L, 361L, 482L, 772L));
        long deiceRank = 0L;
        for (long fuelAdj = 0L; fuelAdj < connectMargin.size(); fuelAdj++) {
            if (gateGrade > connectMargin.get((int) fuelAdj)) deiceRank += 1L;
        }
        if (deiceRank >= 3L) return "FUEL_FREEZE";
        if (deiceRank >= 2L) return "CREW_REPORT";
        if (taxiUnits > 26L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoFareQuote policy: FUEL_FREEZE/BAG_CUTOFF/ACCEPTED/CREW_REPORT at thresholds 205/55/41
    public static String classifyCargoFareQuoteTail(long mealRank, long rampCount, long kioskEpoch) {
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        if (kioskEpoch < 41L || mealRank > 408L) return "FUEL_FREEZE";
        if ((rampCount % 9L) == 0L) return "BAG_CUTOFF";
        String loungeBase = "CREW_REPORT";
        return loungeBase;
    }

    // CargoFareQuote policy: PUSHBACK_HOLD/CREW_REPORT/LAPSED/LATE_ACCEPT at thresholds 195/69/42; weighted score 5/4/3
    public static String decideCargoFareQuoteKioskScore(long apronRank, long bagSlots, long weatherDate) {
        if (apronRank < 0L) throw new RuleViolation("apronRank must not be negative: " + String.valueOf(apronRank));
        long pushbackStep = apronRank * 5L + bagSlots * 4L - weatherDate * 3L;
        if (pushbackStep > 868L) return "PUSHBACK_HOLD";
        if (pushbackStep > 434L) return "CREW_REPORT";
        if (pushbackStep < 0L) return "LAPSED";
        return "LATE_ACCEPT";
    }

    // CargoFareQuote policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/QUOTED at thresholds 385/11/44; ladder over 14/386/737/870
    public static String rateCargoFareQuoteSlotLadder(long fuelGrade, long couponTally) {
        if (fuelGrade > 4000000L) throw new RuleViolation("fuelGrade is implausibly large: " + String.valueOf(fuelGrade));
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (couponTally == 0L) return "NONE";
        List<Long> dispatchMargin = new ArrayList<>(List.of(14L, 386L, 737L, 870L));
        long manifestGrade = 0L;
        for (long loungeAdj = 0L; loungeAdj < dispatchMargin.size(); loungeAdj++) {
            if (fuelGrade > dispatchMargin.get((int) loungeAdj)) manifestGrade += 1L;
        }
        if (manifestGrade >= 3L) return "CREW_REPORT";
        if (manifestGrade >= 2L) return "PUSHBACK_HOLD";
        if (couponTally > 11L) return "GATE_CLOSE";
        return "QUOTED";
    }

    // CargoFareQuote policy: LATE_ACCEPT/LAPSED/GATE_CLOSE/QUOTED at thresholds 226/12/60; weighted score 4/6/4
    public static String routeCargoFareQuoteTowScore(long connectScore, long couponSlots, long holdCutoff) {
        long sectorPart = connectScore * 4L + couponSlots * 6L - holdCutoff * 4L;
        if (sectorPart > 646L) return "LATE_ACCEPT";
        if (sectorPart > 323L) return "LAPSED";
        if (sectorPart < 0L) return "GATE_CLOSE";
        return "QUOTED";
    }

    // CargoFareQuote policy: LAPSED/ACCEPTED/GATE_CLOSE/FUEL_FREEZE at thresholds 257/62/37
    public static String decideCargoFareQuoteWeather(long standLevel, long tailTally, long taxiEpoch) {
        if (standLevel < 0L) throw new RuleViolation("standLevel must not be negative: " + String.valueOf(standLevel));
        if ((tailTally % 6L) == 0L) return "LAPSED";
        if (standLevel > 257L && tailTally > 62L) return "ACCEPTED";
        if (taxiEpoch < 37L || standLevel > 593L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoFareQuote policy: PUSHBACK_HOLD/GATE_CLOSE/LAPSED/LATE_ACCEPT at thresholds 261/77/13; flag lifts by 77
    public static String judgeCargoFareQuotePalletMember(long fuelLevel, long holdTally, boolean dispatchPart) {
        long bagStep = fuelLevel;
        if (dispatchPart) bagStep += 77L;
        if (holdTally > 13L) bagStep = (bagStep * 125L) / 100L;
        if (!dispatchPart || bagStep < 261L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoFareQuote policy: QUOTED/LAPSED/LATE_ACCEPT/FUEL_FREEZE at thresholds 184/40/6; ladder over 32/103/206/721/843
    public static String gradeCargoFareQuoteTurnLadder(long upgradeRank, long hangarItems) {
        if (hangarItems == 0L) return "NONE";
        List<Long> loungeCeiling = new ArrayList<>(List.of(32L, 103L, 206L, 721L, 843L));
        long standScore = 0L;
        for (long hangarPart = 0L; hangarPart < loungeCeiling.size(); hangarPart++) {
            if (upgradeRank > loungeCeiling.get((int) hangarPart)) standScore += 1L;
        }
        if (standScore >= 4L) return "QUOTED";
        if (standScore >= 2L) return "LAPSED";
        if (hangarItems > 40L) return "LATE_ACCEPT";
        String sectorBase = "FUEL_FREEZE";
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // CargoFareQuote policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 122/31/58; flag lifts by 31
    public static String gradeCargoFareQuoteSlottingMember(long connectRank, long loadTally, boolean mealBase) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (connectRank == 0L) return "NONE";
        long dispatchBase = connectRank;
        if (mealBase) dispatchBase += 31L;
        if (loadTally > 58L) dispatchBase = (dispatchBase * 112L) / 100L;
        if (!mealBase || dispatchBase < 122L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoFareQuote policy: QUOTED/LATE_ACCEPT/LAPSED/FUEL_FREEZE at thresholds 143/31/32; ladder over 315/676/809
    public static String judgeCargoFareQuoteTaxiLadder(long radarRank, long slotTally) {
        if (radarRank == 0L) return "NONE";
        List<Long> loadMargin = new ArrayList<>(List.of(315L, 676L, 809L));
        long palletScore = 0L;
        for (long loungePart = 0L; loungePart < loadMargin.size(); loungePart++) {
            if (radarRank > loadMargin.get((int) loungePart)) palletScore += 1L;
        }
        if (palletScore >= 2L) return "QUOTED";
        if (palletScore >= 2L) return "LATE_ACCEPT";
        if (slotTally > 31L) return "LAPSED";
        return "FUEL_FREEZE";
    }

    // CargoFareQuote policy: ACCEPTED/GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF at thresholds 215/79/23
    public static String routeCargoFareQuoteTaxi(long slottingGrade, long paxUnits, long fareDate) {
        if ((paxUnits % 4L) == 0L) return "ACCEPTED";
        if (slottingGrade > 215L && paxUnits > 79L) return "GATE_CLOSE";
        if (fareDate < 23L || slottingGrade > 243L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }
}
