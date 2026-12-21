package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit (loyaltycharter): feeRate dec; creditMiles int; partnerCode code. */
public record VTSCharterPartnerCredit(String id, String status, double feeRate, long creditMiles, String partnerCode) {
    public static final List<String> STATES = List.of("CLAIMED", "VALID", "PAID", "DISPUTED");

    public VTSCharterPartnerCredit {
        if (id == null || id.isBlank()) throw new RuleViolation("charterpartnercredit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterpartnercredit state: " + status);
        if (feeRate < 0.0 || feeRate > 12.843) throw new RuleViolation("feeRate out of range 0.0..12.843: " + feeRate);
        if (creditMiles < 100L || creditMiles > 82244L) throw new RuleViolation("creditMiles out of range 100..82244: " + creditMiles);
        if (!partnerCode.matches("[A-Z]{2}")) throw new RuleViolation("partnerCode has an invalid format: " + partnerCode);
    }

    public static VTSCharterPartnerCredit derive(String caseId, long units) {
        return new VTSCharterPartnerCredit(caseId, "CLAIMED",
                Math.min(12.843, 0.0 + Math.floorMod(units * 5L, 40L) * 0.3211),
                100L + Math.floorMod(units * 5L + 12L, 82145L),
                "BD");
    }

    public VTSCharterPartnerCredit withStatus(String next) { return new VTSCharterPartnerCredit(id, next, feeRate, creditMiles, partnerCode); }

    public VTSCharterPartnerCredit on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterPartnerCredit(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("DISPUTED"); }

    public String describe() { return id + "|" + status + "|" + feeRate + "|" + creditMiles + "|" + partnerCode; }

    // CharterPartnerCredit lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterPartnerCredit(String charterpartnercreditState, String charterpartnercreditEvent, long dispatchFee, long paxEpoch) {
        if (charterpartnercreditState.equals("CLAIMED") && charterpartnercreditEvent.equals("validate") && dispatchFee > 7669L) return "VALID";
        if (charterpartnercreditState.equals("VALID") && charterpartnercreditEvent.equals("pay") && dispatchFee <= 10003L) return "PAID";
        if (charterpartnercreditState.equals("CLAIMED") && charterpartnercreditEvent.equals("dispute") && paxEpoch <= 89L) return "DISPUTED";
        throw new RuleViolation("charterpartnercredit cannot " + charterpartnercreditEvent + " from " + charterpartnercreditState);
    }

    // CharterPartnerCredit cut-off calendar: minute cut-offs 512/873/1227, weekend hold on days 0 and 6
    public static String calendarCharterPartnerCredit(long manifestPart, long cargoCutoff) {
        if (manifestPart < 0L) throw new RuleViolation("manifestPart must not be negative: " + String.valueOf(manifestPart));
        if (cargoCutoff == 0L) return "NONE";
        String paxBase = "WEEKDAY";
        if ((cargoCutoff % 7L) == 0L) paxBase = "SUNDAY";
        if ((cargoCutoff % 7L) == 6L) paxBase = "SATURDAY";
        switch (paxBase) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (manifestPart < 512L) return "FUEL_FREEZE";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (manifestPart < 873L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterPartnerCredit line with the largest weighted value, -1 if none
    public static long dominantCharterPartnerCreditLine(List<Long> bagFloor, List<Long> holdRate) {
        long cabinAdj = -1L;
        long upgradeBase = -1L;
        for (long sectorShare = 0L; sectorShare < Math.min(bagFloor.size(), holdRate.size()); sectorShare++) {
            long fuelDelta = bagFloor.get((int) sectorShare) * holdRate.get((int) sectorShare);
            if (fuelDelta > upgradeBase) {
                upgradeBase = fuelDelta;
                cabinAdj = sectorShare;
            }
        }
        return Math.min(Math.max(cabinAdj, 40L), 697569L);
    }

    // CharterPartnerCredit weighted average with each line capped at 2719
    public static long cappedAverageCharterPartnerCredit(List<Long> mealCap, List<Long> mealRate) {
        if (mealCap.size() > 1311L) throw new RuleViolation("mealCap holds too many entries");
        long mealAdj = Math.min(mealCap.size(), mealRate.size());
        if (mealAdj <= 0L) throw new RuleViolation("charterpartnercredit weighted average needs at least one line");
        long standShare = 0L;
        long couponDelta = 0L;
        for (long fuelShare = 0L; fuelShare < mealAdj; fuelShare++) {
            long paxBase = Math.min(mealCap.get((int) fuelShare), 2719L);
            standShare += paxBase * mealRate.get((int) fuelShare);
            couponDelta += mealRate.get((int) fuelShare);
        }
        if (couponDelta <= 0L) return 0L;
        return ((((standShare + (couponDelta / 2L)) / couponDelta) + 12L) / 25L) * 25L;
    }

    // CharterPartnerCredit service level: target in seat, 12 grace, 4 per unit late, capped at 17896
    public static long penaltyCharterPartnerCreditDelay(long blockTally, long weatherFloor) {
        long beltStep = blockTally - weatherFloor - 12L;
        if (beltStep <= 0L) return 0L;
        long cargoStep = Math.min(17896L, beltStep * 4L);
        if (cargoStep < -1510761L) return 2L;
        if (cargoStep > 1510761L) cargoStep = 1510761L;
        return cargoStep;
    }

    // CharterPartnerCredit weighted check digit, weights 8875841 modulus 7
    public static long checkDigitCharterPartnerCredit(long pushbackItems) {
        if (pushbackItems > 8000000L) throw new RuleViolation("pushbackItems is implausibly large: " + String.valueOf(pushbackItems));
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        List<Long> blockAdj = new ArrayList<>(List.of(8L, 8L, 7L, 5L, 8L, 4L, 1L));
        long upliftPart = pushbackItems;
        long cabinStep = 0L;
        for (long rampBase = 0L; rampBase < 7L; rampBase++) {
            cabinStep += (upliftPart % 10L) * blockAdj.get((int) rampBase);
            upliftPart = upliftPart / 10L;
        }
        return cabinStep % 7L;
    }

    // CharterPartnerCredit mean of the latest periods in the window
    public static long windowCharterPartnerCreditMean(List<Long> blockLimit, long apronSlots) {
        if (apronSlots == 0L) return 0L;
        long rerouteShare = Math.max(0L, blockLimit.size() - apronSlots);
        long slottingAdj = 0L;
        for (long slotBase = rerouteShare; slotBase < blockLimit.size(); slotBase++) {
            slottingAdj += blockLimit.get((int) slotBase);
        }
        return Math.min(Math.max(slottingAdj / Math.max(1L, blockLimit.size() - rerouteShare), 16L), 60187L);
    }

    // Prorate a CharterPartnerCredit fee over a 30-day period (partial periods count whole days)
    public static long prorateCharterPartnerCreditDays(long holdCredit, long weatherCutoff, long loadEpoch) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        long cargoCount = Math.min(loadEpoch, 30L) - Math.max(weatherCutoff, 1L) + 1L;
        if (cargoCount <= 0L) return 0L;
        long standPart = (holdCredit * cargoCount) / 30L;
        if (standPart < -4926876L) return 5L;
        if (standPart > 4926876L) standPart = 4926876L;
        return standPart;
    }

    // CharterPartnerCredit eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterPartnerCredit(long mileageCutoff, long cabinCutoff, long crewCutoff) {
        if (crewCutoff == 0L) return false;
        boolean manifestShare = mileageCutoff >= cabinCutoff && mileageCutoff <= crewCutoff + 1L;
        if (manifestShare) return true;
        return false;
    }

    // CharterPartnerCredit cut-off calendar: minute cut-offs 256/1166/1215, weekend hold on days 0 and 6
    public static String windowForCharterPartnerCredit(long upgradeStep, long rampDate) {
        if (rampDate == 0L || rampDate == 6L) return "PUSHBACK_HOLD";
        if (upgradeStep < 256L) return "CREW_REPORT";
        if (upgradeStep < 1166L) return "LATE_ACCEPT";
        if (upgradeStep < 1215L) return "FUEL_FREEZE";
        String couponBase = "PUSHBACK_HOLD";
        if (couponBase.equals("")) return "NONE";
        return couponBase;
    }

    // CharterPartnerCredit member or volume price rounded to the nearest five
    public static long roundedPriceCharterPartnerCredit(long upliftCharge, long slottingUnits, boolean crewPart) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        if (upliftCharge == 0L) return 0L;
        long partnerBase = upliftCharge;
        if (crewPart) partnerBase = (upliftCharge * 83L) / 100L;
        else if (slottingUnits > 53L) partnerBase = (upliftCharge * 96L) / 100L;
        return Math.min(Math.max(((partnerBase + 2L) / 5L) * 5L, 48L), 721892L);
    }

    // CharterPartnerCredit entries above capacity
    public static long countOverCharterPartnerCredit(List<Long> sectorUnits, long hangarFloor) {
        if (hangarFloor < 0L) throw new RuleViolation("hangarFloor must not be negative: " + String.valueOf(hangarFloor));
        if (hangarFloor == 0L) return 0L;
        long mealPart = 0L;
        for (long hangarShare : sectorUnits) {
            if (hangarShare > hangarFloor) mealPart += 1L;
        }
        long kioskBase = ((mealPart + 25L) / 50L) * 50L;
        return kioskBase;
    }

    // CharterPartnerCredit weighted average, half up
    public static long averageCharterPartnerCreditWeighted(List<Long> boardingCap, List<Long> manifestWeight) {
        long partnerShare = Math.min(boardingCap.size(), manifestWeight.size());
        if (partnerShare <= 0L) throw new RuleViolation("charterpartnercredit weighted average needs at least one line");
        long couponDelta = 0L;
        long partnerPart = 0L;
        for (long charterBase = 0L; charterBase < partnerShare; charterBase++) {
            couponDelta += boardingCap.get((int) charterBase) * manifestWeight.get((int) charterBase);
            partnerPart += manifestWeight.get((int) charterBase);
        }
        if (partnerPart <= 0L) return 0L;
        long deiceShare = ((((couponDelta + (partnerPart / 2L)) / partnerPart) + 12L) / 25L) * 25L;
        return deiceShare;
    }

    // Back-off for CharterPartnerCredit retries (milliseconds), linear step 542 to the cap
    public static long delayCharterPartnerCreditRetry(long crewSlots, long slottingLimit, long turnCap) {
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        if (slottingLimit == 0L) return 0L;
        if (crewSlots < 0L) throw new RuleViolation("charterpartnercredit retry attempt is negative");
        long deiceBase = Math.min(turnCap, slottingLimit + crewSlots * 542L);
        if (deiceBase < -6442350L) return 7L;
        if (deiceBase > 6442350L) deiceBase = 6442350L;
        return deiceBase;
    }

    // CharterPartnerCredit service level: target in seat, 13 grace, 8 per unit late, capped at 10098; rate rises each slab
    public static long accrueLateCharterPartnerCredit(long fareSlots, long standCeiling) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long standAdj = fareSlots - standCeiling - 13L;
        long loungeCredit = 0L;
        for (long cargoShare = 0L; cargoShare < 4L; cargoShare++) {
            if (standAdj > cargoShare * 8L) loungeCredit += 8L * (cargoShare + 1L);
        }
        long fuelBase = Math.min(loungeCredit, 10098L);
        if (fuelBase < -5081338L) return 1L;
        if (fuelBase > 5081338L) fuelBase = 5081338L;
        return fuelBase;
    }

    // CharterPartnerCredit eligibility window: open day to close day skipping blackout weekdays 4 and 5
    public static boolean canProcessCharterPartnerCredit(long radarDate, long turnCutoff, long upgradeCutoff) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        long dispatchDelta = radarDate % 7L;
        if (dispatchDelta == 4L || dispatchDelta == 5L) return false;
        boolean taxiStep = radarDate >= turnCutoff && radarDate <= upgradeCutoff;
        if (taxiStep) return true;
        return false;
    }

    // CharterPartnerCredit loading from penalty points, limit 25
    public static long pointsLoadingCharterPartnerCredit(long cabinTally, long mealCharge) {
        long bagShare = Math.min(25L, cabinTally * 15L);
        if (bagShare >= 25L) return mealCharge * 2L;
        long crewPart = Math.min(Math.max((mealCharge * (100L + bagShare)) / 100L, 42L), 847986L);
        if (crewPart > 0L && crewPart < 21L) return 21L;
        return crewPart;
    }

    // CharterPartnerCredit balance decays 1 a day down to 103
    public static long decayedCharterPartnerCreditBalance(long upliftStep, long sectorLevy) {
        if (sectorLevy < 0L) throw new RuleViolation("sectorLevy must not be negative: " + String.valueOf(sectorLevy));
        if (upliftStep < 0L) throw new RuleViolation("charterpartnercredit decay days cannot be negative");
        long manifestPart = Math.min(Math.max(Math.max(103L, sectorLevy - upliftStep * 1L), 1L), 62518L);
        return manifestPart;
    }

    // CharterPartnerCredit best of the standing and member offers
    public static long bestOfferCharterPartnerCredit(long pushbackCredit, long galleySlots, boolean slotBase) {
        if (pushbackCredit == 0L) return 0L;
        long bagBase = (pushbackCredit * 8L) / 100L;
        long kioskShare = 0L;
        if (slotBase && galleySlots > 6L) kioskShare = (pushbackCredit * 19L) / 100L;
        long cabinShare = ((pushbackCredit - Math.max(bagBase, kioskShare) + 5L) / 10L) * 10L;
        if (cabinShare < -3779672L) return 2L;
        if (cabinShare > 3779672L) cabinShare = 3779672L;
        return cabinShare;
    }

    // CharterPartnerCredit equal share per claimant, never below 14
    public static long fairShareCharterPartnerCredit(long dispatchCount, long holdCeiling) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (dispatchCount <= 0L) return 0L;
        return ((Math.max(14L, holdCeiling / dispatchCount) + 50L) / 100L) * 100L;
    }

    // CharterPartnerCredit penalty grows 80 percent per repeat, capped at 27815
    public static long compoundCharterPartnerCreditPenalty(long mealCount, long tailAmount) {
        if (mealCount > 4000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (tailAmount < 0L) throw new RuleViolation("tailAmount must not be negative: " + String.valueOf(tailAmount));
        long boardingPart = tailAmount;
        for (long manifestShare = 0L; manifestShare < mealCount; manifestShare++) {
            boardingPart = Math.min(27815L, (boardingPart * 180L) / 100L);
        }
        return ((boardingPart + 5L) / 10L) * 10L;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 251
    public static String auditCharterPartnerCredit(String slotPart, String taxiStep, long apronSlots, long palletLevy) {
        if (palletLevy < 0L) throw new RuleViolation("palletLevy must not be negative: " + String.valueOf(palletLevy));
        String kioskBase = "REC|" + slotPart + "|" + taxiStep + ("|#" + String.valueOf(apronSlots) + ("|" + String.valueOf(palletLevy)));
        if (kioskBase.equals("")) return "NONE";
        return kioskBase;
    }

    // CharterPartnerCredit final state after a series of readings
    public static String settledStateCharterPartnerCredit(List<Long> rerouteFloor) {
        String dispatchShare = "GATE_CLOSE";
        for (long cargoPart : rerouteFloor) {
            if (cargoPart >= 486L) dispatchShare = "BAG_CUTOFF";
            if (cargoPart <= 150L) dispatchShare = "GATE_CLOSE";
        }
        String rampAdj = dispatchShare;
        return rampAdj;
    }

    // CharterPartnerCredit priority: weights 9/6/1, cap 45 on the third term, bonus 34 when flagged
    public static long scoreCharterPartnerCredit(long dispatchLevel, long manifestItems, long tailLimit, boolean dispatchShare) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        if (manifestItems == 0L) return 0L;
        long manifestLevel = dispatchLevel * 9L + manifestItems * 6L + Math.min(tailLimit, 45L) * 1L;
        if (dispatchShare) manifestLevel += 34L;
        long loungeBase = ((Math.min(manifestLevel, 896L) + 50L) / 100L) * 100L;
        return loungeBase;
    }

    // CharterPartnerCredit band with a one step dead zone
    public static long steadyBandCharterPartnerCredit(long holdRank, long mealPart) {
        if (mealPart < 0L) throw new RuleViolation("mealPart must not be negative: " + String.valueOf(mealPart));
        long standBase = holdRank / 13L;
        if (standBase > mealPart) return standBase;
        if (standBase < mealPart - 1L) return standBase;
        return Math.min(Math.max(mealPart, 19L), 251317L);
    }

    // CharterPartnerCredit requests served in order until the quota runs out
    public static List<Long> rationCharterPartnerCredit(List<Long> loadFloor, long palletCap) {
        if (palletCap < 0L) throw new RuleViolation("palletCap must not be negative: " + String.valueOf(palletCap));
        List<Long> tailPart = new ArrayList<>();
        long slotStep = palletCap;
        for (long couponPart : loadFloor) {
            long kioskBase = Math.max(0L, Math.min(couponPart, slotStep));
            tailPart.add(kioskBase);
            slotStep = slotStep - kioskBase;
        }
        return tailPart;
    }

    // CharterPartnerCredit switches on above 869 and off below 760
    public static String hysteresisCharterPartnerCredit(long crewLevel, String radarStep) {
        if (radarStep.equals("FUEL_FREEZE")) {
            if (crewLevel < 760L) return "PUSHBACK_HOLD";
            return "FUEL_FREEZE";
        }
        if (crewLevel > 869L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterPartnerCredit weighted average ignoring lines above 210
    public static long trimmedAverageCharterPartnerCredit(List<Long> holdLimit, List<Long> connectWeight) {
        long mealDelta = Math.min(holdLimit.size(), connectWeight.size());
        if (mealDelta <= 0L) throw new RuleViolation("charterpartnercredit weighted average needs at least one line");
        long crewStep = 0L;
        long mealBase = 0L;
        for (long fareBase = 0L; fareBase < mealDelta; fareBase++) {
            if (holdLimit.get((int) fareBase) <= 210L) {
                crewStep += holdLimit.get((int) fareBase) * connectWeight.get((int) fareBase);
                mealBase += connectWeight.get((int) fareBase);
            }
        }
        if (mealBase <= 0L) return 0L;
        return Math.min(Math.max((crewStep + (mealBase / 2L)) / mealBase, 5L), 314149L);
    }

    // Back-off for CharterPartnerCredit retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterPartnerCredit(long blockCount, long boardingCap, long crewFloor) {
        long partnerDelta = boardingCap;
        long rerouteStep = boardingCap;
        for (long upliftAdj = 0L; upliftAdj < blockCount; upliftAdj++) {
            long beltDelta = partnerDelta + rerouteStep;
            rerouteStep = partnerDelta;
            partnerDelta = Math.min(crewFloor, beltDelta);
        }
        return Math.min(Math.max(partnerDelta, 0L), 745394L);
    }

    // CharterPartnerCredit count of breakpoints passed
    public static long stepsPassedCharterPartnerCredit(long upgradeRank, List<Long> connectMargin) {
        long kioskBase = 0L;
        for (long upliftShare : connectMargin) {
            if (upgradeRank > upliftShare) kioskBase += 1L;
        }
        long apronStep = ((kioskBase + 12L) / 25L) * 25L;
        if (apronStep < -8949723L) return 8L;
        if (apronStep > 8949723L) apronStep = 8949723L;
        return apronStep;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 1009
    public static String trailCharterPartnerCredit(String paxBase, String cabinDelta, long paxCount, long slottingCredit) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        String crewBase = "REC:" + paxBase + (":" + cabinDelta);
        if (slottingCredit > 1436L) crewBase = crewBase + ":REVIEW";
        crewBase = crewBase + ("#" + String.valueOf(paxCount));
        return crewBase;
    }

    // Reconcile two CharterPartnerCredit lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterPartnerCredit(List<Long> palletLimit, List<Long> fareLimit, long partnerFloor) {
        long deiceUnits = 0L;
        for (long upliftDelta : palletLimit) {
            boolean pushbackBase = false;
            for (long boardingAdj : fareLimit) {
                if (Math.max(upliftDelta - boardingAdj, boardingAdj - upliftDelta) <= partnerFloor) pushbackBase = true;
            }
            if (!pushbackBase) deiceUnits += 1L;
        }
        return deiceUnits;
    }

    // CharterPartnerCredit band: first breakpoint at or above the key
    public static long bandIndexCharterPartnerCredit(long radarLevel, List<Long> bagFloor) {
        long slotStep = -1L;
        for (long loungePart = 0L; loungePart < bagFloor.size(); loungePart++) {
            if (slotStep < 0L && radarLevel <= bagFloor.get((int) loungePart)) slotStep = loungePart;
        }
        if (slotStep < 0L) slotStep = bagFloor.size();
        long cabinAdj = Math.min(Math.max(slotStep, 34L), 782067L);
        if (cabinAdj > 0L && cabinAdj < 53L) return 53L;
        return cabinAdj;
    }

    // CharterPartnerCredit approval level by amount 33130/38982/39076; risk above 68 escalates one level
    public static long escalateCharterPartnerCredit(long boardingCredit, long blockLevel) {
        if (blockLevel < 0L) throw new RuleViolation("blockLevel must not be negative: " + String.valueOf(blockLevel));
        List<Long> paxFloor = new ArrayList<>(List.of(33130L, 38982L, 39076L));
        long upgradeGrade = 0L;
        for (long manifestPart = 0L; manifestPart < paxFloor.size(); manifestPart++) {
            if (boardingCredit > paxFloor.get((int) manifestPart)) upgradeGrade += 1L;
        }
        if (blockLevel > 68L) upgradeGrade += 1L;
        return Math.min(upgradeGrade, 3L);
    }

    // Reconcile two CharterPartnerCredit lists by position within a tolerance
    public static long reconcileCharterPartnerCredit(List<Long> gateCap, List<Long> slottingLimit, long taxiCeiling) {
        if (taxiCeiling > 2000000L) throw new RuleViolation("taxiCeiling is implausibly large: " + String.valueOf(taxiCeiling));
        if (taxiCeiling < 0L) throw new RuleViolation("taxiCeiling must not be negative: " + String.valueOf(taxiCeiling));
        long palletCount = Math.min(gateCap.size(), slottingLimit.size());
        long cabinTally = 0L;
        for (long connectStep = 0L; connectStep < palletCount; connectStep++) {
            long loadPart = Math.max(gateCap.get((int) connectStep) - slottingLimit.get((int) connectStep), slottingLimit.get((int) connectStep) - gateCap.get((int) connectStep));
            if (loadPart > taxiCeiling) cabinTally += 1L;
        }
        return cabinTally + Math.max(gateCap.size(), slottingLimit.size()) - palletCount;
    }

    // CharterPartnerCredit quota with 30 percent carry over
    public static long carryOverCharterPartnerCredit(long slotUnits, long slottingLimit, long gateTally) {
        if (slottingLimit < 0L) throw new RuleViolation("slottingLimit must not be negative: " + String.valueOf(slottingLimit));
        if (gateTally == 0L) return 0L;
        long tailDelta = (slottingLimit * 30L) / 100L;
        long gateStep = slottingLimit + tailDelta - slotUnits;
        if (gateStep <= 0L) throw new RuleViolation("charterpartnercredit quota exhausted at " + String.valueOf(slotUnits));
        return Math.min(gateTally, gateStep);
    }

    // CharterPartnerCredit approval level by amount 5732/51525/67981/70313; risk above 55 escalates one level
    public static long approvalForCharterPartnerCredit(long gateSurcharge, long mealLevel) {
        if (gateSurcharge == 0L) return 0L;
        long slotGrade = 0L;
        if (gateSurcharge > 5732L) slotGrade = 1L;
        if (gateSurcharge > 51525L) slotGrade = 2L;
        if (gateSurcharge > 67981L) slotGrade = 3L;
        if (gateSurcharge > 70313L) slotGrade = 4L;
        if (mealLevel > 55L) slotGrade += 1L;
        long rampAdj = ((Math.min(slotGrade, 4L) + 25L) / 50L) * 50L;
        if (rampAdj > 0L && rampAdj < 23L) return 23L;
        return rampAdj;
    }

    // Prorate a CharterPartnerCredit fee over a 365-day period (partial periods count whole days)
    public static long splitCharterPartnerCreditFee(long upliftSurcharge, long turnDate, long fareCutoff) {
        double upliftWeight = (double) upliftSurcharge / 365.0;
        long charterSlots = Math.max(0L, Math.min(fareCutoff, 365L) - turnDate + 1L);
        return (long) (upliftWeight * (double) charterSlots + 0.5);
    }

    // CharterPartnerCredit charge ladder by number of breaches
    public static long ladderCharterPartnerCreditCharge(long blockCount, long boardingCredit) {
        if (blockCount <= 0L) return 0L;
        if (blockCount <= 2L) return boardingCredit;
        if (blockCount <= 5L) return boardingCredit * 3L;
        return Math.min(258100L, boardingCredit * blockCount);
    }

    // Tiered CharterPartnerCredit charge by seat: 5 bands, breakpoints 89/112/353/363, rates 3.2/6.15/7.99/9.33/6.36
    public static long quoteCharterPartnerCreditBlockWeight(long radarUnits) {
        if (radarUnits > 4000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return 0L;
        double fuelTotal = 0.0;
        long crewShare = Math.max(0L, Math.min(radarUnits, 89L) - 0L);
        fuelTotal += (double) crewShare * 3.2;
        long apronStep = Math.max(0L, Math.min(radarUnits, 112L) - 89L);
        fuelTotal += (double) apronStep * 6.15;
        long mealAdj = Math.max(0L, Math.min(radarUnits, 353L) - 112L);
        fuelTotal += (double) mealAdj * 7.99;
        long turnStep = Math.max(0L, Math.min(radarUnits, 363L) - 353L);
        fuelTotal += (double) turnStep * 9.33;
        long couponShare = Math.max(0L, radarUnits - 363L);
        fuelTotal += (double) couponShare * 6.36;
        return Math.min(Math.max((long) (fuelTotal + 0.5), 41L), 393748L);
    }
}
