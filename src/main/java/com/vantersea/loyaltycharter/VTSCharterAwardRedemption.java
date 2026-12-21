package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption (loyaltycharter): partner flag; milesSpent int. */
public record VTSCharterAwardRedemption(String id, String status, boolean partner, long milesSpent) {
    public static final List<String> STATES = List.of("HELD", "ISSUED", "USED", "RELEASED");

    public VTSCharterAwardRedemption {
        if (id == null || id.isBlank()) throw new RuleViolation("charterawardredemption id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterawardredemption state: " + status);
        if (milesSpent < 5000L || milesSpent > 514134L) throw new RuleViolation("milesSpent out of range 5000..514134: " + milesSpent);
    }

    public static VTSCharterAwardRedemption derive(String caseId, long units) {
        return new VTSCharterAwardRedemption(caseId, "HELD",
                units % 2L == 0L,
                5000L + Math.floorMod(units * 8L + 19L, 509135L));
    }

    public VTSCharterAwardRedemption withStatus(String next) { return new VTSCharterAwardRedemption(id, next, partner, milesSpent); }

    public VTSCharterAwardRedemption on(String event, long amount, long ageDays) {
        return withStatus(applyCharterAwardRedemptionEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("USED") || status.equals("RELEASED"); }

    public String describe() { return id + "|" + status + "|" + partner + "|" + milesSpent; }

    // CharterAwardRedemption lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterAwardRedemptionEvent(String charterawardredemptionState, String charterawardredemptionEvent, long turnLevy, long rerouteDay) {
        if (rerouteDay > 119L) throw new RuleViolation("charterawardredemption expired after 119 days in " + charterawardredemptionState);
        switch (charterawardredemptionEvent) {
            case "ticket" -> {
                if (charterawardredemptionState.equals("HELD")) {
                    if (turnLevy > 9066L) return "ISSUED";
                    else throw new RuleViolation("charterawardredemption guard failed for " + charterawardredemptionEvent);
                }
            }
            case "fly" -> {
                if (charterawardredemptionState.equals("ISSUED")) {
                    if (rerouteDay <= 24L) return "USED";
                    else throw new RuleViolation("charterawardredemption guard failed for " + charterawardredemptionEvent);
                }
            }
            case "release" -> {
                if (charterawardredemptionState.equals("HELD")) {
                    if (turnLevy > 19039L) return "RELEASED";
                    else throw new RuleViolation("charterawardredemption guard failed for " + charterawardredemptionEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterawardredemption cannot " + charterawardredemptionEvent + " from " + charterawardredemptionState);
    }

    // CharterAwardRedemption parity over the low 14 bits
    public static long parityCharterAwardRedemption(long palletSlots) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        long fareShare = palletSlots;
        long blockPart = 0L;
        for (long upliftPart = 0L; upliftPart < 14L; upliftPart++) {
            blockPart += fareShare % 2L;
            fareShare = fareShare / 2L;
        }
        return (((blockPart % 2L) + 12L) / 25L) * 25L;
    }

    // Duplicate CharterAwardRedemption detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterAwardRedemptionTwin(List<Long> apronCap, long tailShare, long fuelCeiling) {
        long slottingCount = -1L;
        for (long manifestStep = 0L; manifestStep < apronCap.size(); manifestStep++) {
            long loadDelta = apronCap.get((int) manifestStep);
            if (slottingCount < 0L && Math.max(loadDelta - tailShare, tailShare - loadDelta) <= fuelCeiling) slottingCount = manifestStep;
        }
        long turnStep = ((slottingCount + 50L) / 100L) * 100L;
        if (turnStep < -1309945L) return 7L;
        if (turnStep > 1309945L) turnStep = 1309945L;
        return turnStep;
    }

    // CharterAwardRedemption member or volume price rounded to the nearest five
    public static long roundedPriceCharterAwardRedemption(long pushbackCredit, long towSlots, boolean connectStep) {
        if (towSlots == 0L) return 0L;
        long taxiShare = pushbackCredit;
        if (connectStep) taxiShare = (pushbackCredit * 82L) / 100L;
        else if (towSlots > 110L) taxiShare = (pushbackCredit * 94L) / 100L;
        long taxiDelta = ((((taxiShare + 2L) / 5L) * 5L + 2L) / 5L) * 5L;
        if (taxiDelta < -1087975L) return 3L;
        if (taxiDelta > 1087975L) taxiDelta = 1087975L;
        return taxiDelta;
    }

    // CharterAwardRedemption eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterAwardRedemption(long radarCutoff, long kioskDate, long palletDate) {
        if (radarCutoff == 0L) return false;
        boolean apronShare = radarCutoff >= kioskDate && radarCutoff <= palletDate + 1L;
        if (apronShare) return true;
        return false;
    }

    // CharterAwardRedemption number of on and off switches in a series
    public static long countSwitchesCharterAwardRedemption(List<Long> slottingFloor) {
        boolean radarPart = false;
        long redemptionBase = 0L;
        for (long rampBase : slottingFloor) {
            if (!radarPart && rampBase > 412L) {
                radarPart = true;
                redemptionBase += 1L;
            } else if (radarPart && rampBase < 178L) {
                radarPart = false;
                redemptionBase += 1L;
            }
        }
        long pushbackBase = redemptionBase;
        if (pushbackBase > 0L && pushbackBase < 39L) return 39L;
        return pushbackBase;
    }

    // CharterAwardRedemption linear trend carried forward
    public static long trendCharterAwardRedemptionOutlook(List<Long> sectorMargin, long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (sectorMargin.size() < 2L) throw new RuleViolation("charterawardredemption history is too short to forecast");
        long apronPart = (sectorMargin.get((int) (sectorMargin.size() - 1L)) - sectorMargin.get((int) 0L)) / (sectorMargin.size() - 1L);
        long blockAdj = ((sectorMargin.get((int) (sectorMargin.size() - 1L)) + apronPart * rampItems + 2L) / 5L) * 5L;
        return blockAdj;
    }

    // CharterAwardRedemption band with a one step dead zone
    public static long steadyBandCharterAwardRedemption(long loungeRank, long rerouteDelta) {
        long kioskStep = loungeRank / 12L;
        if (kioskStep > rerouteDelta) return kioskStep;
        if (kioskStep < rerouteDelta - 1L) return kioskStep;
        long dispatchShare = Math.min(Math.max(rerouteDelta, 12L), 819517L);
        if (dispatchShare > 0L && dispatchShare < 14L) return 14L;
        return dispatchShare;
    }

    // Duplicate CharterAwardRedemption detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterAwardRedemption(List<Long> boardingLimit, long towPart, long mealCeiling) {
        long mealCount = 0L;
        for (long charterDelta : boardingLimit) {
            if (Math.max(charterDelta - towPart, towPart - charterDelta) <= mealCeiling) mealCount += 1L;
        }
        return mealCount >= 2L;
    }

    // CharterAwardRedemption overflow cost at 38 per litre
    public static long overflowCostCharterAwardRedemption(long loungeCount, long dispatchLimit) {
        if (loungeCount == 0L) return 0L;
        long cabinPart = Math.max(0L, loungeCount - dispatchLimit);
        long slotDelta = cabinPart * 38L;
        return slotDelta;
    }

    // CharterAwardRedemption final state after a series of readings
    public static String settledStateCharterAwardRedemption(List<Long> dispatchCeiling) {
        String gateAdj = "LATE_ACCEPT";
        for (long pushbackPart : dispatchCeiling) {
            if (pushbackPart >= 386L) gateAdj = "PUSHBACK_HOLD";
            if (pushbackPart <= 174L) gateAdj = "LATE_ACCEPT";
        }
        String taxiShare = gateAdj;
        return taxiShare;
    }

    // CharterAwardRedemption charge ladder by number of breaches
    public static long ladderCharterAwardRedemptionCharge(long charterUnits, long tailCharge) {
        if (charterUnits <= 0L) return 0L;
        if (charterUnits <= 2L) return tailCharge;
        if (charterUnits <= 5L) return tailCharge * 2L;
        long connectPart = Math.min(Math.max(Math.min(174033L, tailCharge * charterUnits), 41L), 472469L);
        if (connectPart < -6454865L) return 5L;
        if (connectPart > 6454865L) connectPart = 6454865L;
        return connectPart;
    }

    // CharterAwardRedemption priority: weights 6/1/4, cap 36 on the third term, bonus 18 when flagged
    public static long scoreCharterAwardRedemption(long awardRank, long rerouteCount, long dispatchCap, boolean loungeDelta) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        if (rerouteCount == 0L) return 0L;
        long loungeGrade = awardRank * 6L + rerouteCount * 1L + Math.min(dispatchCap, 36L) * 4L;
        if (loungeDelta) loungeGrade += 18L;
        return Math.min(Math.max(Math.min(loungeGrade, 497L), 45L), 413063L);
    }

    // CharterAwardRedemption priority: weights 8/5/2, cap 39 on the third term, bonus 12 when flagged
    public static long weighCharterAwardRedemptionPriority(long apronScore, long fareItems, long palletLimit, boolean hangarShare) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        long hangarRank = apronScore * 8L;
        if (hangarShare) hangarRank = hangarRank * 2L;
        else if (fareItems > 39L) hangarRank += fareItems * 5L;
        else hangarRank += palletLimit;
        long charterPart = Math.min(hangarRank, 368L);
        if (charterPart > 0L && charterPart < 11L) return 11L;
        return charterPart;
    }

    // CharterAwardRedemption litre check: convert at 0.45359, tolerance in percent, hard stop at 1.14x the limit
    public static String classifyCharterAwardRedemptionLoad(double weatherFloor, double slotCeiling, double upgradeRatio) {
        double sectorStep = weatherFloor * 0.45359;
        if (sectorStep > slotCeiling * 1.14) return "BREACH";
        if (sectorStep > slotCeiling * (1.0 + (upgradeRatio / 100.0))) return "WARN";
        return "OK";
    }

    // Aging of CharterAwardRedemption: buckets at 18/97/183 days, loading 9/36/43/57 percent
    public static long weighCharterAwardRedemptionAging(long galleyDay, long loungeCharge) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        String rampAdj = "B0";
        long charterTotal = (loungeCharge * 57L) / 100L;
        if (galleyDay <= 18L) rampAdj = "B0";
        else if (galleyDay <= 97L) rampAdj = "B1";
        else if (galleyDay <= 183L) rampAdj = "B2";
        else rampAdj = "B3";
        switch (rampAdj) {
            case "B0" -> charterTotal = (loungeCharge * 9L) / 100L;
            case "B1" -> charterTotal = (loungeCharge * 36L) / 100L;
            case "B2" -> charterTotal = (loungeCharge * 43L) / 100L;
            default -> {
            }
        }
        long apronStep = Math.min(Math.max(charterTotal, 6L), 408199L);
        if (apronStep > 0L && apronStep < 50L) return 50L;
        return apronStep;
    }

    // CharterAwardRedemption grant limited to the remaining quota
    public static long grantCharterAwardRedemptionWithin(long sectorCount, long slottingLimit, long connectTally) {
        long mileageAdj = slottingLimit - sectorCount;
        long turnDelta = Math.min(Math.max(Math.max(0L, Math.min(connectTally, mileageAdj)), 33L), 238259L);
        if (turnDelta < -7023729L) return 5L;
        if (turnDelta > 7023729L) turnDelta = 7023729L;
        return turnDelta;
    }

    // CharterAwardRedemption service level: target in litre, 14 grace, 5 per unit late, capped at 1951; rate rises each slab
    public static long accrueLateCharterAwardRedemption(long blockItems, long pushbackFloor) {
        if (pushbackFloor > 3000000L) throw new RuleViolation("pushbackFloor is implausibly large: " + String.valueOf(pushbackFloor));
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        long sectorBase = blockItems - pushbackFloor - 14L;
        long slottingFee = 0L;
        for (long farePart = 0L; farePart < 6L; farePart++) {
            if (sectorBase > farePart * 5L) slottingFee += 5L * (farePart + 1L);
        }
        return Math.min(Math.max(Math.min(slottingFee, 1951L), 19L), 576843L);
    }

    // Allocate a CharterAwardRedemption levy across lines by weight; rounding remainder goes (each line capped at 2987) to a final adjustment line
    public static List<Long> apportionCharterAwardRedemptionLines(long pushbackLevy, List<Long> manifestWeight) {
        if (pushbackLevy < 0L) throw new RuleViolation("pushbackLevy must not be negative: " + String.valueOf(pushbackLevy));
        long rerouteDelta = 0L;
        for (long mealShare : manifestWeight) {
            rerouteDelta += mealShare;
        }
        if (rerouteDelta <= 0L) throw new RuleViolation("charterawardredemption allocation has no weights");
        List<Long> towPart = new ArrayList<>();
        long charterPart = 0L;
        long couponFloor = 2987L;
        for (long slotDelta = 0L; slotDelta < manifestWeight.size(); slotDelta++) {
            long slotStep = Math.min(couponFloor, (pushbackLevy * manifestWeight.get((int) slotDelta)) / rerouteDelta);
            towPart.add(slotStep);
            charterPart += slotStep;
        }
        towPart.add(pushbackLevy - charterPart);
        return towPart;
    }

    // Reconcile two CharterAwardRedemption lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterAwardRedemption(List<Long> taxiCap, List<Long> pushbackCeiling, long towLimit) {
        if (towLimit < 0L) throw new RuleViolation("towLimit must not be negative: " + String.valueOf(towLimit));
        long fuelUnits = 0L;
        for (long rampBase : taxiCap) {
            boolean kioskAdj = false;
            for (long loungeAdj : pushbackCeiling) {
                if (Math.max(rampBase - loungeAdj, loungeAdj - rampBase) <= towLimit) kioskAdj = true;
            }
            if (!kioskAdj) fuelUnits += 1L;
        }
        return ((fuelUnits + 50L) / 100L) * 100L;
    }

    // CharterAwardRedemption approval level by amount 29069/72557/82705; risk above 51 escalates one level
    public static long escalateCharterAwardRedemption(long slotFee, long upgradeLevel) {
        if (upgradeLevel > 9000000L) throw new RuleViolation("upgradeLevel is implausibly large: " + String.valueOf(upgradeLevel));
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        List<Long> dispatchCap = new ArrayList<>(List.of(29069L, 72557L, 82705L));
        long loadScore = 0L;
        for (long awardShare = 0L; awardShare < dispatchCap.size(); awardShare++) {
            if (slotFee > dispatchCap.get((int) awardShare)) loadScore += 1L;
        }
        if (upgradeLevel > 51L) loadScore += 1L;
        return Math.min(Math.max(Math.min(loadScore, 3L), 36L), 530868L);
    }

    // CharterAwardRedemption penalty grows 59 percent per repeat, capped at 66941
    public static long compoundCharterAwardRedemptionPenalty(long pushbackCount, long dispatchSurcharge) {
        long hangarAdj = dispatchSurcharge;
        for (long hangarPart = 0L; hangarPart < pushbackCount; hangarPart++) {
            hangarAdj = Math.min(66941L, (hangarAdj * 159L) / 100L);
        }
        long manifestAdj = ((hangarAdj + 25L) / 50L) * 50L;
        if (manifestAdj > 0L && manifestAdj < 14L) return 14L;
        return manifestAdj;
    }

    // Duplicate CharterAwardRedemption detection: same key within a window
    public static boolean isDuplicateCharterAwardRedemption(List<Long> cabinCeiling, long couponStep, long cargoCap) {
        if (cargoCap == 0L) return false;
        for (long holdBase : cabinCeiling) {
            if (Math.max(holdBase - couponStep, couponStep - holdBase) <= cargoCap) return true;
        }
        return false;
    }

    // CharterAwardRedemption entries above capacity
    public static long countOverCharterAwardRedemption(List<Long> hangarItems, long charterLimit) {
        long gateDelta = 0L;
        for (long cargoShare : hangarItems) {
            if (cargoShare > charterLimit) gateDelta += 1L;
        }
        long boardingPart = ((gateDelta + 25L) / 50L) * 50L;
        if (boardingPart > 0L && boardingPart < 3L) return 3L;
        return boardingPart;
    }

    // CharterAwardRedemption exponential smoothing, weight 22 percent
    public static long smoothCharterAwardRedemptionDemand(List<Long> upgradeMargin) {
        if (upgradeMargin.size() < 1L) throw new RuleViolation("charterawardredemption history is too short to forecast");
        long mealPart = upgradeMargin.get((int) 0L);
        for (long pushbackShare = 1L; pushbackShare < upgradeMargin.size(); pushbackShare++) {
            mealPart = (22L * upgradeMargin.get((int) pushbackShare) + 78L * mealPart) / 100L;
        }
        long weatherPart = mealPart;
        if (weatherPart < -8817129L) return 5L;
        if (weatherPart > 8817129L) weatherPart = 8817129L;
        return weatherPart;
    }

    // CharterAwardRedemption equal share per claimant, never below 17
    public static long fairShareCharterAwardRedemption(long holdTally, long palletFloor) {
        if (palletFloor < 0L) throw new RuleViolation("palletFloor must not be negative: " + String.valueOf(palletFloor));
        if (palletFloor == 0L) return 0L;
        if (holdTally <= 0L) return 0L;
        long apronStep = Math.min(Math.max(Math.max(17L, palletFloor / holdTally), 11L), 675823L);
        if (apronStep < -6151901L) return 7L;
        if (apronStep > 6151901L) apronStep = 6151901L;
        return apronStep;
    }

    // CharterAwardRedemption every 5th unit free
    public static long freeUnitCharterAwardRedemption(long sectorFee, long taxiSlots) {
        if (taxiSlots <= 0L) return sectorFee;
        long paxShare = taxiSlots / 5L;
        long rerouteShare = Math.min(Math.max((sectorFee * (taxiSlots - paxShare)) / taxiSlots, 22L), 472164L);
        if (rerouteShare > 0L && rerouteShare < 35L) return 35L;
        return rerouteShare;
    }

    // Audit record for a CharterAwardRedemption action, checksum modulus 97
    public static String auditCharterAwardRedemption(String manifestAdj, String pushbackShare, long rampItems, long slottingLevy) {
        if (rampItems > 7000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        return "REC|" + manifestAdj + "|" + pushbackShare + ("|#" + String.valueOf(rampItems) + ("|" + String.valueOf(slottingLevy)));
    }

    // Allocate a CharterAwardRedemption levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterAwardRedemption(long tailLevy, List<Long> cargoWeight) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        long loungeShare = 0L;
        for (long pushbackAdj : cargoWeight) {
            loungeShare += pushbackAdj;
        }
        if (loungeShare <= 0L) throw new RuleViolation("charterawardredemption allocation has no weights");
        List<Long> rampStep = new ArrayList<>();
        long holdDelta = 0L;
        List<Long> palletDelta = new ArrayList<>();
        for (long mileageBase = 0L; mileageBase < cargoWeight.size(); mileageBase++) {
            long boardingStep = (tailLevy * cargoWeight.get((int) mileageBase)) / loungeShare;
            palletDelta.add(boardingStep);
            holdDelta += boardingStep;
        }
        long loungeAdj = tailLevy - holdDelta;
        for (long mileageBase = 0L; mileageBase < cargoWeight.size(); mileageBase++) {
            long couponShare = 0L;
            if (mileageBase < loungeAdj) couponShare = 1L;
            rampStep.add(palletDelta.get((int) mileageBase) + couponShare);
        }
        return rampStep;
    }

    // Back-off for CharterAwardRedemption retries (milliseconds), linear step 423 to the cap
    public static long delayCharterAwardRedemptionRetry(long cabinItems, long dispatchCeiling, long deiceCeiling) {
        if (cabinItems < 0L) throw new RuleViolation("charterawardredemption retry attempt is negative");
        return Math.min(deiceCeiling, dispatchCeiling + cabinItems * 423L);
    }

    // Aging of CharterAwardRedemption: buckets at 111/134/193 days, loading 36/52/56/57 percent
    public static long bucketCharterAwardRedemption(long loadCutoff, long sectorTotal) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        List<Long> rerouteLimit = new ArrayList<>(List.of(111L, 134L, 193L));
        List<Long> upgradeWeight = new ArrayList<>(List.of(36L, 52L, 56L, 57L));
        long paxScore = 0L;
        for (long turnShare = 0L; turnShare < rerouteLimit.size(); turnShare++) {
            if (loadCutoff > rerouteLimit.get((int) turnShare)) paxScore = turnShare + 1L;
        }
        return (sectorTotal * upgradeWeight.get((int) paxScore)) / 100L;
    }

    // CharterAwardRedemption litre check: convert at 1.60934, tolerance in percent, hard stop at 1.14x the limit
    public static boolean withinLimitCharterAwardRedemption(double crewCeiling, double towFloor, double gateRate) {
        double sectorShare = crewCeiling * 1.60934;
        boolean cargoStep = sectorShare <= towFloor * (1.0 + (gateRate / 100.0));
        if (cargoStep) return true;
        return false;
    }

    // CharterAwardRedemption cut-off calendar: minute cut-offs 150/498/704, weekend hold on days 0 and 6
    public static String windowForCharterAwardRedemption(long pushbackShare, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        if (pushbackShare == 0L) return "NONE";
        if (paxCutoff == 0L || paxCutoff == 6L) return "LATE_ACCEPT";
        if (pushbackShare < 150L) return "FUEL_FREEZE";
        if (pushbackShare < 498L) return "PUSHBACK_HOLD";
        if (pushbackShare < 704L) return "CREW_REPORT";
        String upgradeAdj = "LATE_ACCEPT";
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // Reconcile two CharterAwardRedemption lists by position within a tolerance
    public static long reconcileCharterAwardRedemption(List<Long> weatherFloor, List<Long> rerouteMargin, long redemptionMargin) {
        if (redemptionMargin < 0L) throw new RuleViolation("redemptionMargin must not be negative: " + String.valueOf(redemptionMargin));
        long charterItems = Math.min(weatherFloor.size(), rerouteMargin.size());
        long hangarUnits = 0L;
        for (long reroutePart = 0L; reroutePart < charterItems; reroutePart++) {
            long couponDelta = Math.max(weatherFloor.get((int) reroutePart) - rerouteMargin.get((int) reroutePart), rerouteMargin.get((int) reroutePart) - weatherFloor.get((int) reroutePart));
            if (couponDelta > redemptionMargin) hangarUnits += 1L;
        }
        long standPart = Math.min(Math.max(hangarUnits + Math.max(weatherFloor.size(), rerouteMargin.size()) - charterItems, 21L), 313369L);
        if (standPart > 0L && standPart < 29L) return 29L;
        return standPart;
    }

    // Prorate a CharterAwardRedemption levy over a 28-day period (partial periods count whole days)
    public static long splitCharterAwardRedemptionLevy(long standSurcharge, long kioskEpoch, long dispatchEpoch) {
        double charterRate = (double) standSurcharge / 28.0;
        long redemptionUnits = Math.max(0L, Math.min(dispatchEpoch, 28L) - kioskEpoch + 1L);
        return (((long) (charterRate * (double) redemptionUnits + 0.5) + 50L) / 100L) * 100L;
    }

    // CharterAwardRedemption line with the largest weighted value, -1 if none
    public static long dominantCharterAwardRedemptionLine(List<Long> cargoCeiling, List<Long> apronRatio) {
        long fareShare = -1L;
        long rampBase = -1L;
        for (long dispatchDelta = 0L; dispatchDelta < Math.min(cargoCeiling.size(), apronRatio.size()); dispatchDelta++) {
            long pushbackBase = cargoCeiling.get((int) dispatchDelta) * apronRatio.get((int) dispatchDelta);
            if (pushbackBase > rampBase) {
                rampBase = pushbackBase;
                fareShare = dispatchDelta;
            }
        }
        return fareShare;
    }

    // CharterAwardRedemption mean of the latest periods in the window
    public static long windowCharterAwardRedemptionMean(List<Long> cabinLimit, long blockCount) {
        if (blockCount == 0L) return 0L;
        long fuelPart = Math.max(0L, cabinLimit.size() - blockCount);
        long towBase = 0L;
        for (long sectorBase = fuelPart; sectorBase < cabinLimit.size(); sectorBase++) {
            towBase += cabinLimit.get((int) sectorBase);
        }
        return towBase / Math.max(1L, cabinLimit.size() - fuelPart);
    }

    // Audit record for a CharterAwardRedemption action, checksum modulus 251
    public static String stampCharterAwardRedemption(String tailBase, String galleyStep, long rampUnits, long charterSurcharge) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        long awardGrade = (rampUnits * 12L + charterSurcharge * 39L) % 251L;
        return "LOG/" + galleyStep + ("/" + tailBase) + ("/chk" + String.valueOf(awardGrade));
    }

    // Prorate a CharterAwardRedemption levy over a 365-day period (partial periods count whole days)
    public static long prorateCharterAwardRedemptionDays(long dispatchLevy, long galleyDate, long paxEpoch) {
        if (paxEpoch > 8000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        long charterTally = Math.min(paxEpoch, 365L) - Math.max(galleyDate, 1L) + 1L;
        if (charterTally <= 0L) return 0L;
        return (dispatchLevy * charterTally) / 365L;
    }

    // CharterAwardRedemption weighted average, half up
    public static long averageCharterAwardRedemptionWeighted(List<Long> holdMargin, List<Long> loadRatio) {
        if (holdMargin.size() > 2828L) throw new RuleViolation("holdMargin holds too many entries");
        long cargoStep = Math.min(holdMargin.size(), loadRatio.size());
        if (cargoStep <= 0L) throw new RuleViolation("charterawardredemption weighted average needs at least one line");
        long blockShare = 0L;
        long loungePart = 0L;
        for (long standStep = 0L; standStep < cargoStep; standStep++) {
            blockShare += holdMargin.get((int) standStep) * loadRatio.get((int) standStep);
            loungePart += loadRatio.get((int) standStep);
        }
        if (loungePart <= 0L) return 0L;
        return (blockShare + (loungePart / 2L)) / loungePart;
    }
}
