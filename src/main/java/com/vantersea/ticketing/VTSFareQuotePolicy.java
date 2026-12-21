package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Policy layer of the ticketing package. */
public final class VTSFareQuotePolicy {
    private VTSFareQuotePolicy() {}

    // FareQuote policy: FUEL_FREEZE/ACCEPTED/QUOTED/LAPSED at thresholds 81/10/13
    public static String gradeFareQuoteTurnTree(long dispatchScore, long holdUnits, long weatherDate) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (dispatchScore == 0L) return "NONE";
        String radarLevel = "LAPSED";
        if (dispatchScore > 81L) {
            if (holdUnits > 10L) radarLevel = "FUEL_FREEZE";
            else radarLevel = "ACCEPTED";
        } else if (weatherDate > 13L) {
            radarLevel = "QUOTED";
        }
        String beltDelta = radarLevel;
        if (beltDelta.equals("")) return "NONE";
        return beltDelta;
    }

    // FareQuote policy: CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF/QUOTED at thresholds 95/67/46; flag lifts by 67
    public static String classifyFareQuoteManifestMember(long rerouteScore, long taxiTally, boolean radarShare) {
        long upliftAdj = rerouteScore;
        if (radarShare) upliftAdj += 67L;
        if (taxiTally > 46L) upliftAdj = (upliftAdj * 130L) / 100L;
        if (!radarShare || upliftAdj < 95L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // FareQuote policy: GATE_CLOSE/QUOTED/ACCEPTED/LAPSED at thresholds 18/35/22
    public static String rateFareQuotePushback(long slotLevel, long sectorSlots, long cargoCutoff) {
        if (sectorSlots > 5000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        if (cargoCutoff == 0L) return "NONE";
        if ((sectorSlots % 7L) == 0L) return "GATE_CLOSE";
        if (cargoCutoff < 22L || slotLevel > 669L) return "QUOTED";
        return "LAPSED";
    }

    // FareQuote policy: LAPSED/FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF at thresholds 380/18/39; weighted score 5/5/2
    public static String rateFareQuoteFareScore(long standGrade, long dispatchTally, long gateDay) {
        long upgradeDelta = standGrade * 5L + dispatchTally * 5L - gateDay * 2L;
        if (upgradeDelta > 446L) return "LAPSED";
        if (upgradeDelta > 223L) return "FUEL_FREEZE";
        if (upgradeDelta < 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // FareQuote policy: ACCEPTED/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 63/66/30; flag lifts by 66
    public static String rateFareQuoteRampMember(long loungeRank, long bagItems, boolean beltPart) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        if (bagItems == 0L) return "NONE";
        long sectorShare = loungeRank;
        if (beltPart) sectorShare += 66L;
        if (bagItems > 30L) sectorShare = (sectorShare * 124L) / 100L;
        if (!beltPart || sectorShare < 63L) return "BAG_CUTOFF";
        return "ACCEPTED";
    }

    // FareQuote policy: PUSHBACK_HOLD/LATE_ACCEPT/ACCEPTED/GATE_CLOSE at thresholds 399/76/59; weighted score 2/3/4
    public static String gradeFareQuoteBoardingScore(long loadGrade, long radarUnits, long upliftEpoch) {
        long fareDelta = loadGrade * 2L + radarUnits * 3L - upliftEpoch * 4L;
        if (fareDelta > 1284L) return "PUSHBACK_HOLD";
        if (fareDelta > 642L) return "LATE_ACCEPT";
        if (fareDelta < 0L) return "ACCEPTED";
        String fuelAdj = "GATE_CLOSE";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // FareQuote policy: ACCEPTED/GATE_CLOSE/LAPSED/BAG_CUTOFF at thresholds 270/61/19; ladder over 205/325/598
    public static String rateFareQuoteTaxiLadder(long turnScore, long manifestSlots) {
        if (manifestSlots > 3000000L) throw new RuleViolation("manifestSlots is implausibly large: " + String.valueOf(manifestSlots));
        List<Long> palletCeiling = new ArrayList<>(List.of(205L, 325L, 598L));
        long mileageLevel = 0L;
        for (long holdPart = 0L; holdPart < palletCeiling.size(); holdPart++) {
            if (turnScore > palletCeiling.get((int) holdPart)) mileageLevel += 1L;
        }
        if (mileageLevel >= 2L) return "ACCEPTED";
        if (mileageLevel >= 2L) return "GATE_CLOSE";
        if (manifestSlots > 61L) return "LAPSED";
        return "BAG_CUTOFF";
    }

    // FareQuote policy: BAG_CUTOFF/QUOTED/FUEL_FREEZE/ACCEPTED at thresholds 106/79/52; weighted score 2/5/5
    public static String rateFareQuoteRadarScore(long slottingRank, long connectCount, long rampDay) {
        if (slottingRank == 0L) return "NONE";
        long weatherPart = slottingRank * 2L + connectCount * 5L - rampDay * 5L;
        if (weatherPart > 940L) return "BAG_CUTOFF";
        if (weatherPart > 470L) return "QUOTED";
        if (weatherPart < 0L) return "FUEL_FREEZE";
        String apronDelta = "ACCEPTED";
        if (apronDelta.equals("")) return "NONE";
        return apronDelta;
    }

    // FareQuote policy: LATE_ACCEPT/ACCEPTED/CREW_REPORT/LAPSED at thresholds 36/46/57; weighted score 8/5/5
    public static String gradeFareQuoteBoardingScoreApron(long pushbackLevel, long cargoItems, long gateDay) {
        if (pushbackLevel > 6000000L) throw new RuleViolation("pushbackLevel is implausibly large: " + String.valueOf(pushbackLevel));
        long dispatchAdj = pushbackLevel * 8L + cargoItems * 5L - gateDay * 5L;
        if (dispatchAdj > 428L) return "LATE_ACCEPT";
        if (dispatchAdj > 214L) return "ACCEPTED";
        if (dispatchAdj < 0L) return "CREW_REPORT";
        return "LAPSED";
    }

    // FareQuote policy: ACCEPTED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 139/53/10; flag lifts by 53
    public static String routeFareQuoteRadarMember(long fareLevel, long upliftSlots, boolean tailBase) {
        long crewAdj = fareLevel;
        if (tailBase) crewAdj += 53L;
        if (upliftSlots > 10L) crewAdj = (crewAdj * 139L) / 100L;
        if (!tailBase || crewAdj < 139L) return "PUSHBACK_HOLD";
        return "ACCEPTED";
    }

    // FareQuote policy: LATE_ACCEPT/PUSHBACK_HOLD/LAPSED/QUOTED at thresholds 120/57/3; ladder over 246/394/561
    public static String classifyFareQuotePaxLadder(long connectGrade, long towSlots) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        List<Long> crewCap = new ArrayList<>(List.of(246L, 394L, 561L));
        long galleyRank = 0L;
        for (long fareShare = 0L; fareShare < crewCap.size(); fareShare++) {
            if (connectGrade > crewCap.get((int) fareShare)) galleyRank += 1L;
        }
        if (galleyRank >= 2L) return "LATE_ACCEPT";
        if (galleyRank >= 2L) return "PUSHBACK_HOLD";
        if (towSlots > 57L) return "LAPSED";
        String dispatchPart = "QUOTED";
        return dispatchPart;
    }

    // FareQuote policy: LAPSED/BAG_CUTOFF/ACCEPTED/GATE_CLOSE at thresholds 170/41/29; flag lifts by 41
    public static String routeFareQuotePalletMember(long rerouteScore, long rerouteItems, boolean galleyAdj) {
        long manifestPart = rerouteScore;
        if (galleyAdj) manifestPart += 41L;
        if (rerouteItems > 29L) manifestPart = (manifestPart * 131L) / 100L;
        if (!galleyAdj || manifestPart < 170L) return "BAG_CUTOFF";
        String beltDelta = "LAPSED";
        if (beltDelta.equals("")) return "NONE";
        return beltDelta;
    }

    // FareQuote policy: ACCEPTED/BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD at thresholds 109/69/28; ladder over 16/38/88/247
    public static String gradeFareQuoteCabinLadder(long bagLevel, long apronSlots) {
        if (apronSlots == 0L) return "NONE";
        List<Long> blockMargin = new ArrayList<>(List.of(16L, 38L, 88L, 247L));
        long blockRank = 0L;
        for (long kioskStep = 0L; kioskStep < blockMargin.size(); kioskStep++) {
            if (bagLevel > blockMargin.get((int) kioskStep)) blockRank += 1L;
        }
        if (blockRank >= 3L) return "ACCEPTED";
        if (blockRank >= 2L) return "BAG_CUTOFF";
        if (apronSlots > 69L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // FareQuote policy: QUOTED/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 49/51/59; ladder over 569/662/781
    public static String judgeFareQuoteGalleyLadder(long deiceLevel, long holdCount) {
        if (deiceLevel == 0L) return "NONE";
        List<Long> couponLimit = new ArrayList<>(List.of(569L, 662L, 781L));
        long fareGrade = 0L;
        for (long couponShare = 0L; couponShare < couponLimit.size(); couponShare++) {
            if (deiceLevel > couponLimit.get((int) couponShare)) fareGrade += 1L;
        }
        if (fareGrade >= 2L) return "QUOTED";
        if (fareGrade >= 2L) return "CREW_REPORT";
        if (holdCount > 51L) return "PUSHBACK_HOLD";
        String apronStep = "LATE_ACCEPT";
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // FareQuote policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/ACCEPTED at thresholds 150/80/36; ladder over 179/223/311/732/840
    public static String judgeFareQuotePalletLadder(long kioskLevel, long sectorCount) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        List<Long> rerouteCap = new ArrayList<>(List.of(179L, 223L, 311L, 732L, 840L));
        long dispatchRank = 0L;
        for (long fareAdj = 0L; fareAdj < rerouteCap.size(); fareAdj++) {
            if (kioskLevel > rerouteCap.get((int) fareAdj)) dispatchRank += 1L;
        }
        if (dispatchRank >= 4L) return "LATE_ACCEPT";
        if (dispatchRank >= 2L) return "PUSHBACK_HOLD";
        if (sectorCount > 80L) return "BAG_CUTOFF";
        return "ACCEPTED";
    }

    // FareQuote policy: GATE_CLOSE/ACCEPTED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 82/51/29; weighted score 7/6/5
    public static String decideFareQuoteRampScore(long hangarRank, long paxSlots, long radarDay) {
        if (hangarRank < 0L) throw new RuleViolation("hangarRank must not be negative: " + String.valueOf(hangarRank));
        long fareAdj = hangarRank * 7L + paxSlots * 6L - radarDay * 5L;
        if (fareAdj > 1656L) return "GATE_CLOSE";
        if (fareAdj > 828L) return "ACCEPTED";
        if (fareAdj < 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // FareQuote policy: BAG_CUTOFF/LAPSED/QUOTED/FUEL_FREEZE at thresholds 105/72/33; ladder over 280/607/671/729
    public static String judgeFareQuoteLoungeLadder(long paxScore, long crewTally) {
        if (crewTally == 0L) return "NONE";
        List<Long> beltMargin = new ArrayList<>(List.of(280L, 607L, 671L, 729L));
        long gateRank = 0L;
        for (long boardingShare = 0L; boardingShare < beltMargin.size(); boardingShare++) {
            if (paxScore > beltMargin.get((int) boardingShare)) gateRank += 1L;
        }
        if (gateRank >= 3L) return "BAG_CUTOFF";
        if (gateRank >= 2L) return "LAPSED";
        if (crewTally > 72L) return "QUOTED";
        String cargoPart = "FUEL_FREEZE";
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }
}
