package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Policy layer of the ticketingcharter package. */
public final class VTSCharterFareQuotePolicy {
    private VTSCharterFareQuotePolicy() {}

    // CharterFareQuote policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/QUOTED at thresholds 105/43/17; flag lifts by 43
    public static String rateCharterFareQuoteDispatchMember(long cargoLevel, long palletUnits, boolean slotAdj) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        if (cargoLevel == 0L) return "NONE";
        long sectorDelta = cargoLevel;
        if (slotAdj) sectorDelta += 43L;
        if (palletUnits > 17L) sectorDelta = (sectorDelta * 123L) / 100L;
        if (!slotAdj || sectorDelta < 105L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterFareQuote policy: CREW_REPORT/PUSHBACK_HOLD/LAPSED/LATE_ACCEPT at thresholds 104/90/11
    public static String rateCharterFareQuoteSlotTree(long apronGrade, long fuelTally, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        String taxiGrade = "LATE_ACCEPT";
        if (apronGrade > 104L) {
            if (fuelTally > 90L) taxiGrade = "CREW_REPORT";
            else taxiGrade = "PUSHBACK_HOLD";
        } else if (cabinDate > 11L) {
            taxiGrade = "LAPSED";
        }
        return taxiGrade;
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/LAPSED/FUEL_FREEZE/CREW_REPORT at thresholds 193/68/56
    public static String routeCharterFareQuoteDeiceTree(long deiceScore, long mileageTally, long kioskCutoff) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        if (mileageTally == 0L) return "NONE";
        String pushbackScore = "CREW_REPORT";
        if (deiceScore > 193L) {
            if (mileageTally > 68L) pushbackScore = "PUSHBACK_HOLD";
            else pushbackScore = "LAPSED";
        } else if (kioskCutoff > 56L) {
            pushbackScore = "FUEL_FREEZE";
        }
        return pushbackScore;
    }

    // CharterFareQuote policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/CREW_REPORT at thresholds 295/77/58; weighted score 7/6/5
    public static String rateCharterFareQuoteRadarScore(long connectScore, long blockItems, long rampCutoff) {
        long standBase = connectScore * 7L + blockItems * 6L - rampCutoff * 5L;
        if (standBase > 1786L) return "BAG_CUTOFF";
        if (standBase > 893L) return "PUSHBACK_HOLD";
        if (standBase < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterFareQuote policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/QUOTED at thresholds 288/47/35
    public static String rateCharterFareQuoteUplift(long slotScore, long fareCount, long hangarDay) {
        if (fareCount > 7000000L) throw new RuleViolation("fareCount is implausibly large: " + String.valueOf(fareCount));
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (slotScore > 288L && fareCount > 47L) return "CREW_REPORT";
        if (hangarDay < 35L || slotScore > 792L) return "PUSHBACK_HOLD";
        return "QUOTED";
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE at thresholds 40/36/55
    public static String routeCharterFareQuoteWeatherTree(long slottingScore, long loadTally, long kioskCutoff) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (slottingScore == 0L) return "NONE";
        String holdRank = "GATE_CLOSE";
        if (slottingScore > 40L) {
            if (loadTally > 36L) holdRank = "PUSHBACK_HOLD";
            else holdRank = "FUEL_FREEZE";
        } else if (kioskCutoff > 55L) {
            holdRank = "BAG_CUTOFF";
        }
        return holdRank;
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 169/20/23
    public static String routeCharterFareQuoteSector(long radarScore, long fareCount, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        if ((fareCount % 4L) == 0L) return "PUSHBACK_HOLD";
        if (radarScore > 169L && fareCount > 20L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterFareQuote policy: GATE_CLOSE/ACCEPTED/CREW_REPORT/PUSHBACK_HOLD at thresholds 204/77/19; flag lifts by 77
    public static String decideCharterFareQuoteCouponMember(long holdRank, long weatherCount, boolean hangarBase) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        long dispatchDelta = holdRank;
        if (hangarBase) dispatchDelta += 77L;
        if (weatherCount > 19L) dispatchDelta = (dispatchDelta * 131L) / 100L;
        if (!hangarBase || dispatchDelta < 204L) return "ACCEPTED";
        return "GATE_CLOSE";
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT/QUOTED at thresholds 131/80/6
    public static String judgeCharterFareQuoteDispatch(long sectorRank, long tailUnits, long gateEpoch) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (sectorRank == 0L) return "NONE";
        if (sectorRank > 131L && tailUnits > 80L) return "PUSHBACK_HOLD";
        if (gateEpoch < 6L || sectorRank > 796L) return "FUEL_FREEZE";
        return "QUOTED";
    }

    // CharterFareQuote policy: GATE_CLOSE/CREW_REPORT/ACCEPTED/LATE_ACCEPT at thresholds 311/79/36
    public static String decideCharterFareQuoteRerouteTree(long cargoRank, long tailTally, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (cargoRank == 0L) return "NONE";
        String rampRank = "LATE_ACCEPT";
        if (cargoRank > 311L) {
            if (tailTally > 79L) rampRank = "GATE_CLOSE";
            else rampRank = "CREW_REPORT";
        } else if (upgradeDay > 36L) {
            rampRank = "ACCEPTED";
        }
        String couponShare = rampRank;
        return couponShare;
    }

    // CharterFareQuote policy: QUOTED/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 169/57/39; flag lifts by 57
    public static String rateCharterFareQuoteGalleyMember(long tailGrade, long apronSlots, boolean dispatchAdj) {
        if (tailGrade == 0L) return "NONE";
        long rerouteStep = tailGrade;
        if (dispatchAdj) rerouteStep += 57L;
        if (apronSlots > 39L) rerouteStep = (rerouteStep * 114L) / 100L;
        if (!dispatchAdj || rerouteStep < 169L) return "GATE_CLOSE";
        return "QUOTED";
    }

    // CharterFareQuote policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF at thresholds 248/76/17; flag lifts by 76
    public static String routeCharterFareQuoteSlotMember(long upgradeScore, long pushbackCount, boolean dispatchPart) {
        if (upgradeScore < 0L) throw new RuleViolation("upgradeScore must not be negative: " + String.valueOf(upgradeScore));
        long hangarAdj = upgradeScore;
        if (dispatchPart) hangarAdj += 76L;
        if (pushbackCount > 17L) hangarAdj = (hangarAdj * 121L) / 100L;
        if (!dispatchPart || hangarAdj < 248L) return "GATE_CLOSE";
        String gateShare = "CREW_REPORT";
        return gateShare;
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/BAG_CUTOFF/CREW_REPORT/ACCEPTED at thresholds 24/70/55; ladder over 416/554/557/730
    public static String judgeCharterFareQuoteHangarLadder(long upliftLevel, long upliftSlots) {
        List<Long> tailCap = new ArrayList<>(List.of(416L, 554L, 557L, 730L));
        long sectorScore = 0L;
        for (long tailShare = 0L; tailShare < tailCap.size(); tailShare++) {
            if (upliftLevel > tailCap.get((int) tailShare)) sectorScore += 1L;
        }
        if (sectorScore >= 3L) return "PUSHBACK_HOLD";
        if (sectorScore >= 2L) return "BAG_CUTOFF";
        if (upliftSlots > 70L) return "CREW_REPORT";
        return "ACCEPTED";
    }

    // CharterFareQuote policy: PUSHBACK_HOLD/CREW_REPORT/GATE_CLOSE/LAPSED at thresholds 12/56/25
    public static String rateCharterFareQuoteTail(long cargoScore, long apronItems, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (apronItems == 0L) return "NONE";
        if ((apronItems % 9L) == 0L) return "PUSHBACK_HOLD";
        if (cargoScore > 12L && apronItems > 56L) return "CREW_REPORT";
        if (dispatchDay < 25L || cargoScore > 499L) return "GATE_CLOSE";
        return "LAPSED";
    }

    // CharterFareQuote policy: QUOTED/BAG_CUTOFF/LAPSED/GATE_CLOSE at thresholds 258/52/11
    public static String routeCharterFareQuoteCabinTree(long crewGrade, long loadCount, long crewCutoff) {
        if (crewGrade < 0L) throw new RuleViolation("crewGrade must not be negative: " + String.valueOf(crewGrade));
        String couponScore = "GATE_CLOSE";
        if (crewGrade > 258L) {
            if (loadCount > 52L) couponScore = "QUOTED";
            else couponScore = "BAG_CUTOFF";
        } else if (crewCutoff > 11L) {
            couponScore = "LAPSED";
        }
        return couponScore;
    }

    // CharterFareQuote policy: GATE_CLOSE/BAG_CUTOFF/ACCEPTED/PUSHBACK_HOLD at thresholds 302/51/33; ladder over 182/477/525/604
    public static String judgeCharterFareQuoteFareLadder(long boardingRank, long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (boardingRank == 0L) return "NONE";
        List<Long> holdCap = new ArrayList<>(List.of(182L, 477L, 525L, 604L));
        long radarRank = 0L;
        for (long rerouteShare = 0L; rerouteShare < holdCap.size(); rerouteShare++) {
            if (boardingRank > holdCap.get((int) rerouteShare)) radarRank += 1L;
        }
        if (radarRank >= 3L) return "GATE_CLOSE";
        if (radarRank >= 2L) return "BAG_CUTOFF";
        if (upgradeCount > 51L) return "ACCEPTED";
        return "PUSHBACK_HOLD";
    }

    // CharterFareQuote policy: QUOTED/LAPSED/LATE_ACCEPT/GATE_CLOSE at thresholds 314/9/58; flag lifts by 9
    public static String gradeCharterFareQuoteSlotMember(long manifestGrade, long hangarUnits, boolean fuelPart) {
        long gatePart = manifestGrade;
        if (fuelPart) gatePart += 9L;
        if (hangarUnits > 58L) gatePart = (gatePart * 137L) / 100L;
        if (!fuelPart || gatePart < 314L) return "LAPSED";
        return "QUOTED";
    }
}
