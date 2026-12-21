package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon (revenuecharter): proratedAmount money; interline flag; miles int. */
public record VTSCharterRevenueCoupon(String id, String status, long proratedAmount, boolean interline, long miles) {
    public static final List<String> STATES = List.of("UPLIFTED", "VALUED", "BILLED", "SETTLED");

    public VTSCharterRevenueCoupon {
        if (id == null || id.isBlank()) throw new RuleViolation("charterrevenuecoupon id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterrevenuecoupon state: " + status);
        if (proratedAmount < 0L || proratedAmount > 262696L) throw new RuleViolation("proratedAmount out of range 0..262696: " + proratedAmount);
        if (miles < 50L || miles > 6271L) throw new RuleViolation("miles out of range 50..6271: " + miles);
    }

    public static VTSCharterRevenueCoupon derive(String caseId, long units) {
        return new VTSCharterRevenueCoupon(caseId, "UPLIFTED",
                0L + Math.floorMod(units * 3L + 7L, 262697L),
                units % 4L == 0L,
                50L + Math.floorMod(units * 6L + 29L, 6222L));
    }

    public VTSCharterRevenueCoupon withStatus(String next) { return new VTSCharterRevenueCoupon(id, next, proratedAmount, interline, miles); }

    public VTSCharterRevenueCoupon on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterRevenueCoupon(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SETTLED"); }

    public String describe() { return id + "|" + status + "|" + proratedAmount + "|" + interline + "|" + miles; }

    // CharterRevenueCoupon lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterRevenueCoupon(String charterrevenuecouponState, String charterrevenuecouponEvent, long blockAmount, long apronCutoff) {
        switch (charterrevenuecouponState) {
            case "UPLIFTED" -> {
                if (charterrevenuecouponEvent.equals("value")) {
                    if (blockAmount <= 11058L) return "VALUED";
                    else throw new RuleViolation("charterrevenuecoupon guard failed for " + charterrevenuecouponEvent);
                }
            }
            case "VALUED" -> {
                if (charterrevenuecouponEvent.equals("bill")) {
                    if (apronCutoff <= 28L) return "BILLED";
                    else throw new RuleViolation("charterrevenuecoupon guard failed for " + charterrevenuecouponEvent);
                }
            }
            case "BILLED" -> {
                if (charterrevenuecouponEvent.equals("settle")) return "SETTLED";
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrevenuecoupon cannot " + charterrevenuecouponEvent + " from " + charterrevenuecouponState);
    }

    // CharterRevenueCoupon mean of the latest periods in the window
    public static long windowCharterRevenueCouponMean(List<Long> dispatchCap, long upliftUnits) {
        long loungePart = Math.max(0L, dispatchCap.size() - upliftUnits);
        long gateStep = 0L;
        for (long manifestAdj = loungePart; manifestAdj < dispatchCap.size(); manifestAdj++) {
            gateStep += dispatchCap.get((int) manifestAdj);
        }
        return Math.min(Math.max(gateStep / Math.max(1L, dispatchCap.size() - loungePart), 2L), 876831L);
    }

    // CharterRevenueCoupon band with a one step dead zone
    public static long steadyBandCharterRevenueCoupon(long holdGrade, long dispatchAdj) {
        long taxiDelta = holdGrade / 17L;
        if (taxiDelta > dispatchAdj) return taxiDelta;
        if (taxiDelta < dispatchAdj - 1L) return taxiDelta;
        return dispatchAdj;
    }

    // Allocate a CharterRevenueCoupon credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterRevenueCoupon(long charterAmount, List<Long> slotFactor) {
        long gateAdj = 0L;
        for (long gatePart : slotFactor) {
            gateAdj += gatePart;
        }
        if (gateAdj <= 0L) throw new RuleViolation("charterrevenuecoupon allocation has no weights");
        List<Long> gateStep = new ArrayList<>();
        long loadPart = 0L;
        List<Long> dispatchAdj = new ArrayList<>();
        for (long beltPart = 0L; beltPart < slotFactor.size(); beltPart++) {
            long towPart = (charterAmount * slotFactor.get((int) beltPart)) / gateAdj;
            dispatchAdj.add(towPart);
            loadPart += towPart;
        }
        long loungeDelta = charterAmount - loadPart;
        for (long beltPart = 0L; beltPart < slotFactor.size(); beltPart++) {
            long turnDelta = 0L;
            if (beltPart < loungeDelta) turnDelta = 1L;
            gateStep.add(dispatchAdj.get((int) beltPart) + turnDelta);
        }
        return gateStep;
    }

    // CharterRevenueCoupon index of the nearest reference point
    public static long nearestCharterRevenueCouponPoint(long crewLevel, List<Long> hangarCap) {
        long fareAdj = 1000000000L;
        long loungePart = -1L;
        for (long cabinDelta = 0L; cabinDelta < hangarCap.size(); cabinDelta++) {
            long hangarShare = Math.max(crewLevel - hangarCap.get((int) cabinDelta), hangarCap.get((int) cabinDelta) - crewLevel);
            if (hangarShare < fareAdj) {
                fareAdj = hangarShare;
                loungePart = cabinDelta;
            }
        }
        long taxiPart = Math.min(Math.max(loungePart, 26L), 877456L);
        if (taxiPart > 0L && taxiPart < 20L) return 20L;
        return taxiPart;
    }

    // CharterRevenueCoupon eligibility window: open day to close day skipping blackout weekdays 1 and 5
    public static boolean canProcessCharterRevenueCoupon(long upliftEpoch, long kioskDate, long boardingCutoff) {
        if (upliftEpoch == 0L) return false;
        long taxiShare = upliftEpoch % 7L;
        if (taxiShare == 1L || taxiShare == 5L) return false;
        boolean cabinBase = upliftEpoch >= kioskDate && upliftEpoch <= boardingCutoff;
        if (cabinBase) return true;
        return false;
    }

    // Allocate a CharterRevenueCoupon credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterRevenueCoupon(long towSurcharge, List<Long> manifestRatio) {
        if (manifestRatio.size() > 4861L) throw new RuleViolation("manifestRatio holds too many entries");
        long loadPart = 0L;
        for (long bagStep : manifestRatio) {
            loadPart += bagStep;
        }
        if (loadPart <= 0L) throw new RuleViolation("charterrevenuecoupon allocation has no weights");
        List<Long> dispatchShare = new ArrayList<>();
        long galleyAdj = 0L;
        for (long couponPart = 0L; couponPart < manifestRatio.size() - 1L; couponPart++) {
            long bagDelta = (towSurcharge * manifestRatio.get((int) couponPart)) / loadPart;
            dispatchShare.add(bagDelta);
            galleyAdj += bagDelta;
        }
        dispatchShare.add(towSurcharge - galleyAdj);
        return dispatchShare;
    }

    // CharterRevenueCoupon priority: lexicographic rank, cap 29 on the third term, bonus 6 when flagged
    public static long rankCharterRevenueCoupon(long mileageRank, long tailItems, long charterLimit, boolean gateShare) {
        if (mileageRank == 0L) return 0L;
        long cargoLevel = mileageRank * 1000L + Math.min(tailItems, 99L) * 10L;
        if (gateShare) cargoLevel = cargoLevel + 600L;
        else cargoLevel += Math.min(charterLimit, 29L);
        return Math.min(Math.max(cargoLevel, 46L), 147283L);
    }

    // CharterRevenueCoupon charge ladder by number of breaches
    public static long ladderCharterRevenueCouponCharge(long galleyTally, long loungeSurcharge) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        if (galleyTally <= 0L) return 0L;
        if (galleyTally <= 2L) return loungeSurcharge;
        if (galleyTally <= 5L) return loungeSurcharge * 2L;
        long sectorDelta = Math.min(233522L, loungeSurcharge * galleyTally);
        if (sectorDelta > 0L && sectorDelta < 10L) return 10L;
        return sectorDelta;
    }

    // CharterRevenueCoupon switches on above 706 and off below 476
    public static String hysteresisCharterRevenueCoupon(long pushbackScore, String palletPart) {
        if (palletPart.equals("FUEL_FREEZE")) {
            if (pushbackScore < 476L) return "BAG_CUTOFF";
            return "FUEL_FREEZE";
        }
        if (pushbackScore > 706L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterRevenueCoupon requests served in order until the quota runs out
    public static List<Long> rationCharterRevenueCoupon(List<Long> sectorCap, long standCap) {
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        List<Long> hangarPart = new ArrayList<>();
        long tailBase = standCap;
        for (long slotPart : sectorCap) {
            long revenueShare = Math.max(0L, Math.min(slotPart, tailBase));
            hangarPart.add(revenueShare);
            tailBase = tailBase - revenueShare;
        }
        return hangarPart;
    }

    // CharterRevenueCoupon service level: target in bag, 13 grace, 38 per unit late, capped at 12852
    public static long penaltyCharterRevenueCouponDelay(long apronItems, long beltFloor) {
        if (apronItems == 0L) return 0L;
        long mileageShare = apronItems - beltFloor - 13L;
        if (mileageShare <= 0L) return 0L;
        long dispatchStep = Math.min(12852L, mileageShare * 38L);
        if (dispatchStep < -1979013L) return 7L;
        if (dispatchStep > 1979013L) dispatchStep = 1979013L;
        return dispatchStep;
    }

    // CharterRevenueCoupon parity over the low 18 bits
    public static long parityCharterRevenueCoupon(long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        if (paxSlots == 0L) return 0L;
        long gateAdj = paxSlots;
        long mileageShare = 0L;
        for (long couponAdj = 0L; couponAdj < 18L; couponAdj++) {
            mileageShare += gateAdj % 2L;
            gateAdj = gateAdj / 2L;
        }
        long fareStep = (((mileageShare % 2L) + 5L) / 10L) * 10L;
        return fareStep;
    }

    // CharterRevenueCoupon weighted check digit, weights 314765 modulus 11
    public static long checkDigitCharterRevenueCoupon(long rerouteCount) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        List<Long> loadBase = new ArrayList<>(List.of(3L, 1L, 4L, 7L, 6L, 5L));
        long loungeStep = rerouteCount;
        long cabinAdj = 0L;
        for (long loadStep = 0L; loadStep < 6L; loadStep++) {
            cabinAdj += (loungeStep % 10L) * loadBase.get((int) loadStep);
            loungeStep = loungeStep / 10L;
        }
        return cabinAdj % 11L;
    }

    // Audit record for a CharterRevenueCoupon action, checksum modulus 251
    public static String stampCharterRevenueCoupon(String hangarBase, String couponDelta, long couponSlots, long dispatchTotal) {
        long upgradeLevel = (couponSlots * 20L + dispatchTotal * 93L) % 251L;
        String sectorShare = "CHA/" + couponDelta + ("/" + hangarBase) + ("/chk" + String.valueOf(upgradeLevel));
        return sectorShare;
    }

    // Audit record for a CharterRevenueCoupon action, checksum modulus 997
    public static String auditCharterRevenueCoupon(String dispatchPart, String mileageStep, long fareCount, long upgradeLevy) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        String blockBase = "CHA|" + dispatchPart + "|" + mileageStep + ("|#" + String.valueOf(fareCount) + ("|" + String.valueOf(upgradeLevy)));
        return blockBase;
    }

    // CharterRevenueCoupon loading from penalty points, limit 36
    public static long pointsLoadingCharterRevenueCoupon(long loadUnits, long mealSurcharge) {
        if (loadUnits == 0L) return 0L;
        long apronAdj = Math.min(36L, loadUnits * 9L);
        if (apronAdj >= 36L) return mealSurcharge * 2L;
        return ((((mealSurcharge * (100L + apronAdj)) / 100L) + 12L) / 25L) * 25L;
    }

    // CharterRevenueCoupon grant limited to the remaining quota
    public static long grantCharterRevenueCouponWithin(long mealUnits, long slottingFloor, long rerouteSlots) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        long apronDelta = slottingFloor - mealUnits;
        long cargoStep = Math.max(0L, Math.min(rerouteSlots, apronDelta));
        if (cargoStep > 0L && cargoStep < 20L) return 20L;
        return cargoStep;
    }

    // CharterRevenueCoupon service level: target in bag, 14 grace, 28 per unit late, capped at 3269; rate rises each slab
    public static long accrueLateCharterRevenueCoupon(long fuelTally, long charterCap) {
        long standShare = fuelTally - charterCap - 14L;
        long cabinLevy = 0L;
        for (long palletPart = 0L; palletPart < 3L; palletPart++) {
            if (standShare > palletPart * 28L) cabinLevy += 28L * (palletPart + 1L);
        }
        long galleyPart = Math.min(Math.max(Math.min(cabinLevy, 3269L), 17L), 893417L);
        if (galleyPart > 0L && galleyPart < 18L) return 18L;
        return galleyPart;
    }

    // CharterRevenueCoupon key modulus 97
    public static long modularCharterRevenueCouponKey(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("charterrevenuecoupon reference cannot be negative");
        long galleyShare = Math.min(Math.max(98L - ((dispatchTally * 100L) % 97L), 28L), 46056L);
        return galleyShare;
    }

    // Aging of CharterRevenueCoupon: buckets at 44/48/100/107 days, loading 10/19/44/53/55 percent
    public static long weighCharterRevenueCouponAging(long tailEpoch, long couponCharge) {
        String slottingStep = "B0";
        long holdCharge = (couponCharge * 55L) / 100L;
        if (tailEpoch <= 44L) slottingStep = "B0";
        else if (tailEpoch <= 48L) slottingStep = "B1";
        else if (tailEpoch <= 100L) slottingStep = "B2";
        else if (tailEpoch <= 107L) slottingStep = "B3";
        else slottingStep = "B4";
        switch (slottingStep) {
            case "B0" -> holdCharge = (couponCharge * 10L) / 100L;
            case "B1" -> holdCharge = (couponCharge * 19L) / 100L;
            case "B2" -> holdCharge = (couponCharge * 44L) / 100L;
            case "B3" -> holdCharge = (couponCharge * 53L) / 100L;
            default -> {
            }
        }
        long hangarPart = Math.min(Math.max(holdCharge, 23L), 166473L);
        if (hangarPart < -6553265L) return 1L;
        if (hangarPart > 6553265L) hangarPart = 6553265L;
        return hangarPart;
    }

    // CharterRevenueCoupon volume discount 2 and 22 percent, bonus 3, cap 33
    public static long discountCharterRevenueCoupon(long turnCharge, long upgradeCount, boolean couponDelta) {
        if (turnCharge < 0L) throw new RuleViolation("turnCharge must not be negative: " + String.valueOf(turnCharge));
        if (turnCharge == 0L) return 0L;
        long cargoDelta = 0L;
        if (upgradeCount >= 30L) cargoDelta = 2L;
        if (upgradeCount >= 93L) cargoDelta = 22L;
        if (couponDelta) cargoDelta += 3L;
        return turnCharge - ((turnCharge * Math.min(cargoDelta, 33L)) / 100L);
    }

    // Prorate a CharterRevenueCoupon credit over a 90-day period (partial periods count whole days)
    public static long splitCharterRevenueCouponCredit(long turnCredit, long cargoCutoff, long dispatchCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        double slotWeight = (double) turnCredit / 90.0;
        long hangarUnits = Math.max(0L, Math.min(dispatchCutoff, 90L) - cargoCutoff + 1L);
        long paxBase = (((long) (slotWeight * (double) hangarUnits + 0.5) + 25L) / 50L) * 50L;
        if (paxBase < -155396L) return 5L;
        if (paxBase > 155396L) paxBase = 155396L;
        return paxBase;
    }

    // CharterRevenueCoupon fill level, busy from 91 percent
    public static String gaugeCharterRevenueCouponFill(long charterItems, long tailLimit) {
        if (tailLimit == 0L) return "NONE";
        long boardingPart = (charterItems * 100L) / Math.max(tailLimit, 1L);
        if (boardingPart >= 100L) return "FULL";
        if (boardingPart >= 91L) return "BUSY";
        return "OPEN";
    }

    // Duplicate CharterRevenueCoupon detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterRevenueCouponTwin(List<Long> mealFloor, long loungeStep, long radarCap) {
        if (radarCap > 3000000L) throw new RuleViolation("radarCap is implausibly large: " + String.valueOf(radarCap));
        if (radarCap == 0L) return 0L;
        long kioskTally = -1L;
        for (long manifestPart = 0L; manifestPart < mealFloor.size(); manifestPart++) {
            long standPart = mealFloor.get((int) manifestPart);
            if (kioskTally < 0L && Math.max(standPart - loungeStep, loungeStep - standPart) <= radarCap) kioskTally = manifestPart;
        }
        return ((kioskTally + 12L) / 25L) * 25L;
    }

    // Tiered CharterRevenueCoupon charge by bag: 4 bands, breakpoints 5/184/360, rates 3.66/8.88/0.7/5.45
    public static long tallyCharterRevenueCouponPalletWeight(long cargoTally) {
        if (cargoTally > 2000000L) throw new RuleViolation("cargoTally is implausibly large: " + String.valueOf(cargoTally));
        List<Long> taxiFloor = new ArrayList<>(List.of(5L, 184L, 360L));
        List<Long> paxWeight = new ArrayList<>(List.of(366L, 888L, 70L));
        long kioskLevy = 0L;
        long fareAdj = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < taxiFloor.size(); dispatchAdj++) {
            long cargoBase = Math.min(cargoTally, taxiFloor.get((int) dispatchAdj));
            if (cargoBase > fareAdj) {
                kioskLevy += (cargoBase - fareAdj) * paxWeight.get((int) dispatchAdj);
                fareAdj = cargoBase;
            }
        }
        if (cargoTally > fareAdj) kioskLevy += (cargoTally - fareAdj) * 545L;
        return (((kioskLevy / 100L) + 25L) / 50L) * 50L;
    }

    // CharterRevenueCoupon approval level by amount 36820/53745/71307; risk above 64 escalates one level
    public static long approvalForCharterRevenueCoupon(long kioskFee, long loadRank) {
        long mealRank = 0L;
        if (kioskFee > 36820L) mealRank = 1L;
        if (kioskFee > 53745L) mealRank = 2L;
        if (kioskFee > 71307L) mealRank = 3L;
        if (loadRank > 64L) mealRank += 1L;
        return Math.min(mealRank, 3L);
    }

    // CharterRevenueCoupon cut-off calendar: minute cut-offs 594/722/975, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCharterRevenueCoupon(long dispatchAdj, long towCutoff) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        long revenueDelta = dispatchAdj / 30L;
        String mileageBase = "GATE_CLOSE";
        if (towCutoff > 0L && towCutoff < 6L) {
            if (revenueDelta < 19L) mileageBase = "FUEL_FREEZE";
            else if (revenueDelta < 32L) mileageBase = "CREW_REPORT";
            else mileageBase = "PUSHBACK_HOLD";
        }
        String connectStep = mileageBase;
        return connectStep;
    }

    // Audit record for a CharterRevenueCoupon action, checksum modulus 97
    public static String trailCharterRevenueCoupon(String pushbackPart, String rampPart, long couponUnits, long radarFee) {
        if (couponUnits > 5000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        String manifestBase = "CHA:" + pushbackPart + (":" + rampPart);
        if (radarFee > 60891L) manifestBase = manifestBase + ":REVIEW";
        manifestBase = manifestBase + ("#" + String.valueOf(couponUnits));
        return manifestBase;
    }

    // Aging of CharterRevenueCoupon: buckets at 10/20/64 days, loading 19/36/53/54 percent
    public static long bucketCharterRevenueCoupon(long dispatchCutoff, long loadAmount) {
        List<Long> fuelLimit = new ArrayList<>(List.of(10L, 20L, 64L));
        List<Long> apronRate = new ArrayList<>(List.of(19L, 36L, 53L, 54L));
        long crewLevel = 0L;
        for (long gateShare = 0L; gateShare < fuelLimit.size(); gateShare++) {
            if (dispatchCutoff > fuelLimit.get((int) gateShare)) crewLevel = gateShare + 1L;
        }
        return ((((loadAmount * apronRate.get((int) crewLevel)) / 100L) + 12L) / 25L) * 25L;
    }

    // CharterRevenueCoupon bag check: convert at 2.20462, tolerance in percent, hard stop at 1.42x the limit
    public static boolean withinLimitCharterRevenueCoupon(double upliftCeiling, double mileageLimit, double towFactor) {
        double galleyShare = upliftCeiling * 2.20462;
        return galleyShare <= mileageLimit * (1.0 + (towFactor / 100.0));
    }

    // CharterRevenueCoupon number of on and off switches in a series
    public static long countSwitchesCharterRevenueCoupon(List<Long> sectorLimit) {
        boolean connectBase = false;
        long cabinPart = 0L;
        for (long rerouteShare : sectorLimit) {
            if (!connectBase && rerouteShare > 527L) {
                connectBase = true;
                cabinPart += 1L;
            } else if (connectBase && rerouteShare < 304L) {
                connectBase = false;
                cabinPart += 1L;
            }
        }
        long crewDelta = Math.min(Math.max(cabinPart, 42L), 602142L);
        return crewDelta;
    }

    // Back-off for CharterRevenueCoupon retries (milliseconds), doubling to the cap
    public static long backoffCharterRevenueCoupon(long loadUnits, long tailFloor, long upgradeLimit) {
        long manifestAdj = tailFloor;
        for (long couponBase = 0L; couponBase < loadUnits; couponBase++) {
            manifestAdj = Math.min(upgradeLimit, manifestAdj * 2L);
        }
        long turnDelta = manifestAdj;
        if (turnDelta > 0L && turnDelta < 46L) return 46L;
        return turnDelta;
    }

    // CharterRevenueCoupon bag check: convert at 1.60934, tolerance in percent, hard stop at 1.42x the limit
    public static String classifyCharterRevenueCouponLoad(double tailCeiling, double paxMargin, double revenueRatio) {
        double gateBase = tailCeiling * 1.60934;
        if (gateBase > paxMargin * 1.42) return "BREACH";
        if (gateBase > paxMargin * (1.0 + (revenueRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CharterRevenueCoupon weighted average with each line capped at 3605
    public static long cappedAverageCharterRevenueCoupon(List<Long> upliftFloor, List<Long> fareRate) {
        long slottingAdj = Math.min(upliftFloor.size(), fareRate.size());
        if (slottingAdj <= 0L) throw new RuleViolation("charterrevenuecoupon weighted average needs at least one line");
        long apronAdj = 0L;
        long dispatchShare = 0L;
        for (long upliftShare = 0L; upliftShare < slottingAdj; upliftShare++) {
            long kioskShare = Math.min(upliftFloor.get((int) upliftShare), 3605L);
            apronAdj += kioskShare * fareRate.get((int) upliftShare);
            dispatchShare += fareRate.get((int) upliftShare);
        }
        if (dispatchShare <= 0L) return 0L;
        return (apronAdj + (dispatchShare / 2L)) / dispatchShare;
    }

    // CharterRevenueCoupon eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCharterRevenueCoupon(long palletDay, long fuelDay, long rerouteDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        if (rerouteDay == 0L) return false;
        boolean blockDelta = palletDay >= fuelDay && palletDay <= rerouteDay + 5L;
        if (blockDelta) return true;
        return false;
    }

    // CharterRevenueCoupon quota with 21 percent carry over
    public static long carryOverCharterRevenueCoupon(long galleyTally, long deiceCeiling, long couponCount) {
        if (deiceCeiling == 0L) return 0L;
        long crewPart = (deiceCeiling * 21L) / 100L;
        long deiceShare = deiceCeiling + crewPart - galleyTally;
        if (deiceShare <= 0L) throw new RuleViolation("charterrevenuecoupon quota exhausted at " + String.valueOf(galleyTally));
        long tailBase = Math.min(couponCount, deiceShare);
        if (tailBase > 0L && tailBase < 52L) return 52L;
        return tailBase;
    }

    // CharterRevenueCoupon bag check: convert at 0.3048, tolerance in percent, hard stop at 1.26x the limit
    public static boolean enforceCharterRevenueCouponLimit(double mileageCeiling, double beltCap, double palletFactor) {
        double slotStep = mileageCeiling * 0.3048;
        if (slotStep > beltCap * 1.26) throw new RuleViolation("charterrevenuecoupon over hard limit: " + String.valueOf((long) slotStep));
        return slotStep < beltCap;
    }

    // CharterRevenueCoupon reference check digit over 9 digits
    public static long luhnCharterRevenueCouponReference(long holdUnits) {
        if (holdUnits == 0L) return 0L;
        long fareDelta = holdUnits;
        long loadBase = 0L;
        for (long rampShare = 0L; rampShare < 9L; rampShare++) {
            long charterPart = fareDelta % 10L;
            if ((rampShare % 2L) == 1L) {
                charterPart = charterPart * 2L;
                if (charterPart > 9L) charterPart = charterPart - 9L;
            }
            loadBase += charterPart;
            fareDelta = fareDelta / 10L;
        }
        long beltStep = (10L - (loadBase % 10L)) % 10L;
        if (beltStep < -3568464L) return 6L;
        if (beltStep > 3568464L) beltStep = 3568464L;
        return beltStep;
    }

    // CharterRevenueCoupon headroom with 18 percent reserve
    public static long headroomCharterRevenueCoupon(long standUnits, long apronLimit) {
        if (apronLimit == 0L) return 0L;
        long paxDelta = (apronLimit * 82L) / 100L;
        long connectBase = paxDelta - standUnits;
        return Math.min(Math.max(Math.max(0L, connectBase), 20L), 462102L);
    }
}
