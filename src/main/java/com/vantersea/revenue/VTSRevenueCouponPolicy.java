package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Policy layer of the revenue package. */
public final class VTSRevenueCouponPolicy {
    private VTSRevenueCouponPolicy() {}

    // RevenueCoupon policy: SETTLED/BILLED/LATE_ACCEPT/FUEL_FREEZE at thresholds 125/64/29; weighted score 2/4/1
    public static String classifyRevenueCouponCouponScore(long apronLevel, long manifestUnits, long rampCutoff) {
        long weatherShare = apronLevel * 2L + manifestUnits * 4L - rampCutoff * 1L;
        if (weatherShare > 1676L) return "SETTLED";
        if (weatherShare > 838L) return "BILLED";
        if (weatherShare < 0L) return "LATE_ACCEPT";
        String weatherPart = "FUEL_FREEZE";
        if (weatherPart.equals("")) return "NONE";
        return weatherPart;
    }

    // RevenueCoupon policy: BILLED/BAG_CUTOFF/SETTLED/LATE_ACCEPT at thresholds 296/90/32
    public static String rateRevenueCouponLoungeTree(long blockScore, long manifestUnits, long deiceDate) {
        String mileageLevel = "LATE_ACCEPT";
        if (blockScore > 296L) {
            if (manifestUnits > 90L) mileageLevel = "BILLED";
            else mileageLevel = "BAG_CUTOFF";
        } else if (deiceDate > 32L) {
            mileageLevel = "SETTLED";
        }
        String sectorShare = mileageLevel;
        return sectorShare;
    }

    // RevenueCoupon policy: SETTLED/BILLED/CREW_REPORT/PUSHBACK_HOLD at thresholds 119/45/33; ladder over 81/220/262/724/821
    public static String classifyRevenueCouponSectorLadder(long dispatchScore, long crewItems) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        List<Long> galleyLimit = new ArrayList<>(List.of(81L, 220L, 262L, 724L, 821L));
        long slottingGrade = 0L;
        for (long taxiPart = 0L; taxiPart < galleyLimit.size(); taxiPart++) {
            if (dispatchScore > galleyLimit.get((int) taxiPart)) slottingGrade += 1L;
        }
        if (slottingGrade >= 4L) return "SETTLED";
        if (slottingGrade >= 2L) return "BILLED";
        if (crewItems > 45L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // RevenueCoupon policy: GATE_CLOSE/SETTLED/UPLIFTED/FUEL_FREEZE at thresholds 378/60/53
    public static String routeRevenueCouponLoad(long turnScore, long couponItems, long towDate) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (towDate < 53L || turnScore > 781L) return "GATE_CLOSE";
        if ((couponItems % 5L) == 0L) return "SETTLED";
        if (turnScore > 378L && couponItems > 60L) return "UPLIFTED";
        return "FUEL_FREEZE";
    }

    // RevenueCoupon policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/UPLIFTED at thresholds 168/67/31; ladder over 353/401/680
    public static String classifyRevenueCouponUpgradeLadder(long taxiGrade, long blockCount) {
        List<Long> dispatchLimit = new ArrayList<>(List.of(353L, 401L, 680L));
        long cargoGrade = 0L;
        for (long cabinShare = 0L; cabinShare < dispatchLimit.size(); cabinShare++) {
            if (taxiGrade > dispatchLimit.get((int) cabinShare)) cargoGrade += 1L;
        }
        if (cargoGrade >= 2L) return "CREW_REPORT";
        if (cargoGrade >= 2L) return "BAG_CUTOFF";
        if (blockCount > 67L) return "LATE_ACCEPT";
        String manifestShare = "UPLIFTED";
        if (manifestShare.equals("")) return "NONE";
        return manifestShare;
    }

    // RevenueCoupon policy: SETTLED/LATE_ACCEPT/UPLIFTED/GATE_CLOSE at thresholds 99/50/11; weighted score 3/4/1
    public static String classifyRevenueCouponConnectScore(long bagLevel, long paxTally, long kioskEpoch) {
        long upliftPart = bagLevel * 3L + paxTally * 4L - kioskEpoch * 1L;
        if (upliftPart > 606L) return "SETTLED";
        if (upliftPart > 303L) return "LATE_ACCEPT";
        if (upliftPart < 0L) return "UPLIFTED";
        return "GATE_CLOSE";
    }

    // RevenueCoupon policy: VALUED/FUEL_FREEZE/BILLED/GATE_CLOSE at thresholds 82/35/54; flag lifts by 35
    public static String gradeRevenueCouponTaxiMember(long loadGrade, long galleyCount, boolean dispatchAdj) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        long manifestBase = loadGrade;
        if (dispatchAdj) manifestBase += 35L;
        if (galleyCount > 54L) manifestBase = (manifestBase * 154L) / 100L;
        if (!dispatchAdj || manifestBase < 82L) return "FUEL_FREEZE";
        return "VALUED";
    }

    // RevenueCoupon policy: LATE_ACCEPT/UPLIFTED/SETTLED/VALUED at thresholds 119/64/58; weighted score 4/5/5
    public static String judgeRevenueCouponApronScore(long deiceGrade, long sectorTally, long bagDay) {
        if (deiceGrade > 7000000L) throw new RuleViolation("deiceGrade is implausibly large: " + String.valueOf(deiceGrade));
        long cabinDelta = deiceGrade * 4L + sectorTally * 5L - bagDay * 5L;
        if (cabinDelta > 1006L) return "LATE_ACCEPT";
        if (cabinDelta > 503L) return "UPLIFTED";
        if (cabinDelta < 0L) return "SETTLED";
        return "VALUED";
    }

    // RevenueCoupon policy: VALUED/LATE_ACCEPT/BAG_CUTOFF/BILLED at thresholds 230/86/57; flag lifts by 86
    public static String routeRevenueCouponCabinMember(long connectScore, long upliftCount, boolean turnStep) {
        if (upliftCount > 3000000L) throw new RuleViolation("upliftCount is implausibly large: " + String.valueOf(upliftCount));
        long mileageAdj = connectScore;
        if (turnStep) mileageAdj += 86L;
        if (upliftCount > 57L) mileageAdj = (mileageAdj * 110L) / 100L;
        if (!turnStep || mileageAdj < 230L) return "LATE_ACCEPT";
        return "VALUED";
    }

    // RevenueCoupon policy: PUSHBACK_HOLD/BILLED/SETTLED/VALUED at thresholds 35/40/37
    public static String routeRevenueCouponCabinTree(long apronLevel, long tailTally, long hangarEpoch) {
        if (hangarEpoch == 0L) return "NONE";
        String loungeGrade = "VALUED";
        if (apronLevel > 35L) {
            if (tailTally > 40L) loungeGrade = "PUSHBACK_HOLD";
            else loungeGrade = "BILLED";
        } else if (hangarEpoch > 37L) {
            loungeGrade = "SETTLED";
        }
        return loungeGrade;
    }

    // RevenueCoupon policy: FUEL_FREEZE/SETTLED/VALUED/BILLED at thresholds 214/63/18; weighted score 6/3/4
    public static String classifyRevenueCouponFareScore(long dispatchGrade, long palletTally, long loungeDate) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        long tailAdj = dispatchGrade * 6L + palletTally * 3L - loungeDate * 4L;
        if (tailAdj > 592L) return "FUEL_FREEZE";
        if (tailAdj > 296L) return "SETTLED";
        if (tailAdj < 0L) return "VALUED";
        return "BILLED";
    }

    // RevenueCoupon policy: PUSHBACK_HOLD/LATE_ACCEPT/FUEL_FREEZE/GATE_CLOSE at thresholds 168/49/17
    public static String classifyRevenueCouponPallet(long gateScore, long galleyUnits, long beltEpoch) {
        if ((galleyUnits % 5L) == 0L) return "PUSHBACK_HOLD";
        if (beltEpoch < 17L || gateScore > 859L) return "LATE_ACCEPT";
        if (gateScore > 168L && galleyUnits > 49L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // RevenueCoupon policy: BAG_CUTOFF/LATE_ACCEPT/BILLED/SETTLED at thresholds 99/85/17
    public static String routeRevenueCouponManifest(long manifestScore, long paxCount, long apronDate) {
        if (paxCount > 9000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (manifestScore > 99L && paxCount > 85L) return "BAG_CUTOFF";
        if ((paxCount % 4L) == 0L) return "LATE_ACCEPT";
        return "SETTLED";
    }

    // RevenueCoupon policy: CREW_REPORT/UPLIFTED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 290/19/19; weighted score 4/2/3
    public static String rateRevenueCouponUpgradeScore(long upgradeRank, long mileageUnits, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long slotStep = upgradeRank * 4L + mileageUnits * 2L - crewCutoff * 3L;
        if (slotStep > 1276L) return "CREW_REPORT";
        if (slotStep > 638L) return "UPLIFTED";
        if (slotStep < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // RevenueCoupon policy: PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE/VALUED at thresholds 24/11/48
    public static String classifyRevenueCouponApronTree(long taxiLevel, long galleyItems, long galleyDay) {
        if (galleyItems > 9000000L) throw new RuleViolation("galleyItems is implausibly large: " + String.valueOf(galleyItems));
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        String loadScore = "VALUED";
        if (taxiLevel > 24L) {
            if (galleyItems > 11L) loadScore = "PUSHBACK_HOLD";
            else loadScore = "CREW_REPORT";
        } else if (galleyDay > 48L) {
            loadScore = "FUEL_FREEZE";
        }
        return loadScore;
    }

    // RevenueCoupon policy: UPLIFTED/SETTLED/CREW_REPORT/BILLED at thresholds 322/55/58; weighted score 4/4/5
    public static String gradeRevenueCouponHoldScore(long holdScore, long taxiUnits, long fareDate) {
        long hangarDelta = holdScore * 4L + taxiUnits * 4L - fareDate * 5L;
        if (hangarDelta > 1466L) return "UPLIFTED";
        if (hangarDelta > 733L) return "SETTLED";
        if (hangarDelta < 0L) return "CREW_REPORT";
        String reroutePart = "BILLED";
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // RevenueCoupon policy: BAG_CUTOFF/VALUED/LATE_ACCEPT/BILLED at thresholds 237/86/55
    public static String judgeRevenueCouponCabin(long weatherLevel, long mileageTally, long mileageEpoch) {
        if (mileageEpoch < 55L || weatherLevel > 462L) return "BAG_CUTOFF";
        if (weatherLevel > 237L && mileageTally > 86L) return "VALUED";
        return "BILLED";
    }
}
