package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Policy layer of the revenuecharter package. */
public final class VTSCharterCurrencyRatePolicy {
    private VTSCharterCurrencyRatePolicy() {}

    // CharterCurrencyRate policy: HISTORIC/LOADED/BAG_CUTOFF/FUEL_FREEZE at thresholds 396/61/45
    public static String gradeCharterCurrencyRateCabin(long mealGrade, long fareTally, long loungeDate) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally == 0L) return "NONE";
        if (mealGrade > 396L && fareTally > 61L) return "HISTORIC";
        if (loungeDate < 45L || mealGrade > 861L) return "LOADED";
        if ((fareTally % 3L) == 0L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CharterCurrencyRate policy: CURRENT/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 230/42/55
    public static String decideCharterCurrencyRateSlotTree(long hangarRank, long gateItems, long pushbackDate) {
        String bagRank = "FUEL_FREEZE";
        if (hangarRank > 230L) {
            if (gateItems > 42L) bagRank = "CURRENT";
            else bagRank = "GATE_CLOSE";
        } else if (pushbackDate > 55L) {
            bagRank = "CREW_REPORT";
        }
        String tailAdj = bagRank;
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // CharterCurrencyRate policy: LATE_ACCEPT/PUSHBACK_HOLD/CURRENT/HISTORIC at thresholds 299/41/25; ladder over 111/116/300/677/846
    public static String decideCharterCurrencyRateSlotLadder(long upgradeLevel, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        List<Long> sectorMargin = new ArrayList<>(List.of(111L, 116L, 300L, 677L, 846L));
        long taxiScore = 0L;
        for (long cargoPart = 0L; cargoPart < sectorMargin.size(); cargoPart++) {
            if (upgradeLevel > sectorMargin.get((int) cargoPart)) taxiScore += 1L;
        }
        if (taxiScore >= 4L) return "LATE_ACCEPT";
        if (taxiScore >= 2L) return "PUSHBACK_HOLD";
        if (upliftUnits > 41L) return "CURRENT";
        String weatherAdj = "HISTORIC";
        if (weatherAdj.equals("")) return "NONE";
        return weatherAdj;
    }

    // CharterCurrencyRate policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/CURRENT at thresholds 368/7/2
    public static String decideCharterCurrencyRateSector(long paxRank, long tailTally, long mileageCutoff) {
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        if ((tailTally % 5L) == 0L) return "LATE_ACCEPT";
        if (paxRank > 368L && tailTally > 7L) return "PUSHBACK_HOLD";
        String mileageBase = "CURRENT";
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // CharterCurrencyRate policy: REJECTED/GATE_CLOSE/PUSHBACK_HOLD/CURRENT at thresholds 40/10/10
    public static String routeCharterCurrencyRateTurn(long hangarLevel, long palletUnits, long palletDate) {
        if ((palletUnits % 3L) == 0L) return "REJECTED";
        if (hangarLevel > 40L && palletUnits > 10L) return "GATE_CLOSE";
        if (palletDate < 10L || hangarLevel > 253L) return "PUSHBACK_HOLD";
        return "CURRENT";
    }

    // CharterCurrencyRate policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/LOADED at thresholds 201/50/16
    public static String classifyCharterCurrencyRateSlottingTree(long holdRank, long fuelUnits, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        String sectorLevel = "LOADED";
        if (holdRank > 201L) {
            if (fuelUnits > 50L) sectorLevel = "LATE_ACCEPT";
            else sectorLevel = "BAG_CUTOFF";
        } else if (boardingCutoff > 16L) {
            sectorLevel = "FUEL_FREEZE";
        }
        return sectorLevel;
    }

    // CharterCurrencyRate policy: CURRENT/HISTORIC/REJECTED/PUSHBACK_HOLD at thresholds 147/75/11; ladder over 62/222/620/750
    public static String rateCharterCurrencyRatePushbackLadder(long rerouteGrade, long loadCount) {
        List<Long> rampCeiling = new ArrayList<>(List.of(62L, 222L, 620L, 750L));
        long hangarScore = 0L;
        for (long cabinBase = 0L; cabinBase < rampCeiling.size(); cabinBase++) {
            if (rerouteGrade > rampCeiling.get((int) cabinBase)) hangarScore += 1L;
        }
        if (hangarScore >= 3L) return "CURRENT";
        if (hangarScore >= 2L) return "HISTORIC";
        if (loadCount > 75L) return "REJECTED";
        return "PUSHBACK_HOLD";
    }

    // CharterCurrencyRate policy: GATE_CLOSE/PUSHBACK_HOLD/CURRENT/LOADED at thresholds 297/39/3; flag lifts by 39
    public static String classifyCharterCurrencyRateTaxiMember(long hangarRank, long slottingCount, boolean slotBase) {
        long manifestPart = hangarRank;
        if (slotBase) manifestPart += 39L;
        if (slottingCount > 3L) manifestPart = (manifestPart * 152L) / 100L;
        if (!slotBase || manifestPart < 297L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterCurrencyRate policy: REJECTED/FUEL_FREEZE/CURRENT/LOADED at thresholds 132/56/46; ladder over 32/194/206/601/740
    public static String classifyCharterCurrencyRateBagLadder(long beltRank, long loadItems) {
        List<Long> cabinCap = new ArrayList<>(List.of(32L, 194L, 206L, 601L, 740L));
        long mileageRank = 0L;
        for (long palletBase = 0L; palletBase < cabinCap.size(); palletBase++) {
            if (beltRank > cabinCap.get((int) palletBase)) mileageRank += 1L;
        }
        if (mileageRank >= 4L) return "REJECTED";
        if (mileageRank >= 2L) return "FUEL_FREEZE";
        if (loadItems > 56L) return "CURRENT";
        return "LOADED";
    }

    // CharterCurrencyRate policy: HISTORIC/GATE_CLOSE/CURRENT/LATE_ACCEPT at thresholds 12/86/25
    public static String classifyCharterCurrencyRateLoadTree(long bagLevel, long deiceSlots, long kioskDate) {
        if (bagLevel > 7000000L) throw new RuleViolation("bagLevel is implausibly large: " + String.valueOf(bagLevel));
        if (kioskDate == 0L) return "NONE";
        String loungeLevel = "LATE_ACCEPT";
        if (bagLevel > 12L) {
            if (deiceSlots > 86L) loungeLevel = "HISTORIC";
            else loungeLevel = "GATE_CLOSE";
        } else if (kioskDate > 25L) {
            loungeLevel = "CURRENT";
        }
        return loungeLevel;
    }

    // CharterCurrencyRate policy: BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 145/39/15; weighted score 5/1/5
    public static String judgeCharterCurrencyRateConnectScore(long boardingRank, long radarCount, long kioskDate) {
        long towPart = boardingRank * 5L + radarCount * 1L - kioskDate * 5L;
        if (towPart > 1008L) return "BAG_CUTOFF";
        if (towPart > 504L) return "CREW_REPORT";
        if (towPart < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterCurrencyRate policy: GATE_CLOSE/HISTORIC/REJECTED/LATE_ACCEPT at thresholds 263/89/39; flag lifts by 89
    public static String gradeCharterCurrencyRateRampMember(long towScore, long slotItems, boolean galleyShare) {
        long manifestDelta = towScore;
        if (galleyShare) manifestDelta += 89L;
        if (slotItems > 39L) manifestDelta = (manifestDelta * 132L) / 100L;
        if (!galleyShare || manifestDelta < 263L) return "HISTORIC";
        return "GATE_CLOSE";
    }

    // CharterCurrencyRate policy: PUSHBACK_HOLD/REJECTED/HISTORIC/LATE_ACCEPT at thresholds 243/89/35; ladder over 230/401/596/780/859
    public static String judgeCharterCurrencyRatePushbackLadder(long beltGrade, long deiceUnits) {
        List<Long> beltMargin = new ArrayList<>(List.of(230L, 401L, 596L, 780L, 859L));
        long galleyScore = 0L;
        for (long blockPart = 0L; blockPart < beltMargin.size(); blockPart++) {
            if (beltGrade > beltMargin.get((int) blockPart)) galleyScore += 1L;
        }
        if (galleyScore >= 4L) return "PUSHBACK_HOLD";
        if (galleyScore >= 2L) return "REJECTED";
        if (deiceUnits > 89L) return "HISTORIC";
        String boardingBase = "LATE_ACCEPT";
        return boardingBase;
    }

    // CharterCurrencyRate policy: PUSHBACK_HOLD/LOADED/REJECTED/CURRENT at thresholds 111/44/12
    public static String classifyCharterCurrencyRateStand(long dispatchRank, long connectItems, long apronDay) {
        if (dispatchRank > 111L && connectItems > 44L) return "PUSHBACK_HOLD";
        if (connectItems == 0L) return "NONE";
        if (apronDay < 12L || dispatchRank > 397L) return "LOADED";
        String galleyAdj = "CURRENT";
        return galleyAdj;
    }

    // CharterCurrencyRate policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 122/5/13
    public static String judgeCharterCurrencyRateRadar(long fareRank, long kioskTally, long fuelCutoff) {
        if (fuelCutoff < 0L) throw new RuleViolation("fuelCutoff must not be negative: " + String.valueOf(fuelCutoff));
        if (fuelCutoff < 13L || fareRank > 652L) return "PUSHBACK_HOLD";
        if ((kioskTally % 5L) == 0L) return "CREW_REPORT";
        if (fareRank > 122L && kioskTally > 5L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterCurrencyRate policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 261/47/22
    public static String judgeCharterCurrencyRateRerouteTree(long slotLevel, long couponTally, long crewDay) {
        if (couponTally > 2000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (crewDay < 0L) throw new RuleViolation("crewDay must not be negative: " + String.valueOf(crewDay));
        String towScore = "FUEL_FREEZE";
        if (slotLevel > 261L) {
            if (couponTally > 47L) towScore = "PUSHBACK_HOLD";
            else towScore = "CREW_REPORT";
        } else if (crewDay > 22L) {
            towScore = "LATE_ACCEPT";
        }
        return towScore;
    }

    // CharterCurrencyRate policy: LOADED/CURRENT/LATE_ACCEPT/HISTORIC at thresholds 221/19/56
    public static String rateCharterCurrencyRateFuel(long kioskLevel, long couponUnits, long hangarCutoff) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (hangarCutoff == 0L) return "NONE";
        if (kioskLevel > 221L && couponUnits > 19L) return "LOADED";
        if ((couponUnits % 4L) == 0L) return "CURRENT";
        if (hangarCutoff < 56L || kioskLevel > 824L) return "LATE_ACCEPT";
        return "HISTORIC";
    }
}
