package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview (loyalty): segments int; qualifyingSpend money; reviewDay day. */
public record VTSTierReview(String id, String status, long segments, long qualifyingSpend, long reviewDay) {
    public static final List<String> STATES = List.of("DUE", "ASSESSED", "NOTIFIED", "DEFERRED");

    public VTSTierReview {
        if (id == null || id.isBlank()) throw new RuleViolation("tierreview id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown tierreview state: " + status);
        if (segments < 0L || segments > 200L) throw new RuleViolation("segments out of range 0..200: " + segments);
        if (qualifyingSpend < 0L || qualifyingSpend > 900000L) throw new RuleViolation("qualifyingSpend out of range 0..900000: " + qualifyingSpend);
        if (reviewDay < 18000L || reviewDay > 24000L) throw new RuleViolation("reviewDay out of range 18000..24000: " + reviewDay);
    }

    public static VTSTierReview derive(String caseId, long units) {
        return new VTSTierReview(caseId, "DUE",
                0L + Math.floorMod(units * 6L + 19L, 201L),
                0L + Math.floorMod(units * 9L + 10L, 900001L),
                18000L + Math.floorMod(units * 4L + 19L, 6000L));
    }

    public VTSTierReview withStatus(String next) { return new VTSTierReview(id, next, segments, qualifyingSpend, reviewDay); }

    public VTSTierReview on(String event, long amount, long ageDays) {
        return withStatus(advanceTierReview(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("NOTIFIED") || status.equals("DEFERRED"); }

    public String describe() { return id + "|" + status + "|" + segments + "|" + qualifyingSpend + "|" + reviewDay; }

    // TierReview lifecycle: 3 guarded transitions over 4 states
    public static String advanceTierReview(String tierreviewState, String tierreviewEvent, long palletCredit, long connectDay) {
        switch (tierreviewState) {
            case "DUE" -> {
                if (tierreviewEvent.equals("assess")) {
                    if (connectDay <= 73L) return "ASSESSED";
                    else throw new RuleViolation("tierreview guard failed for " + tierreviewEvent);
                }
                if (tierreviewEvent.equals("defer")) return "DEFERRED";
            }
            case "ASSESSED" -> {
                if (tierreviewEvent.equals("notify")) {
                    if (palletCredit <= 6686L) return "NOTIFIED";
                    else throw new RuleViolation("tierreview guard failed for " + tierreviewEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("tierreview cannot " + tierreviewEvent + " from " + tierreviewState);
    }

    // TierReview minute check: convert at 0.0283168, tolerance in percent, hard stop at 1.48x the limit
    public static boolean enforceTierReviewLimit(double slotLimit, double sectorFloor, double hangarFactor) {
        double apronDelta = slotLimit * 0.0283168;
        if (apronDelta > sectorFloor * 1.48) throw new RuleViolation("tierreview over hard limit: " + String.valueOf((long) apronDelta));
        return apronDelta < sectorFloor;
    }

    // Tiered TierReview charge by minute: 4 bands, breakpoints 171/219/286, rates 7.64/6.22/1.13/4.49
    public static long tallyTierReviewSectorWeight(long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        List<Long> slotFloor = new ArrayList<>(List.of(171L, 219L, 286L));
        List<Long> deiceRatio = new ArrayList<>(List.of(764L, 622L, 112L));
        long towSurcharge = 0L;
        long sectorBase = 0L;
        for (long upliftBase = 0L; upliftBase < slotFloor.size(); upliftBase++) {
            long radarShare = Math.min(towSlots, slotFloor.get((int) upliftBase));
            if (radarShare > sectorBase) {
                towSurcharge += (radarShare - sectorBase) * deiceRatio.get((int) upliftBase);
                sectorBase = radarShare;
            }
        }
        if (towSlots > sectorBase) towSurcharge += (towSlots - sectorBase) * 449L;
        return towSurcharge / 100L;
    }

    // TierReview eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleTierReview(long crewCutoff, long rampDate, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        boolean kioskShare = crewCutoff >= rampDate && crewCutoff <= weatherDay + 2L;
        return kioskShare;
    }

    // TierReview mean of the latest periods in the window
    public static long windowTierReviewMean(List<Long> cabinCeiling, long couponItems) {
        if (cabinCeiling.size() > 3589L) throw new RuleViolation("cabinCeiling holds too many entries");
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (couponItems == 0L) return 0L;
        long reviewDelta = Math.max(0L, cabinCeiling.size() - couponItems);
        long holdDelta = 0L;
        for (long kioskShare = reviewDelta; kioskShare < cabinCeiling.size(); kioskShare++) {
            holdDelta += cabinCeiling.get((int) kioskShare);
        }
        return Math.min(Math.max(holdDelta / Math.max(1L, cabinCeiling.size() - reviewDelta), 20L), 320584L);
    }

    // TierReview every 8th unit free
    public static long freeUnitTierReview(long hangarLevy, long loungeItems) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        if (loungeItems <= 0L) return hangarLevy;
        long crewStep = loungeItems / 8L;
        return Math.min(Math.max((hangarLevy * (loungeItems - crewStep)) / loungeItems, 25L), 793750L);
    }

    // TierReview priority: weights 2/6/5, cap 10 on the third term, bonus 10 when flagged
    public static long scoreTierReview(long loungeScore, long holdCount, long tailCap, boolean deiceBase) {
        if (loungeScore < 0L) throw new RuleViolation("loungeScore must not be negative: " + String.valueOf(loungeScore));
        if (tailCap == 0L) return 0L;
        long connectLevel = loungeScore * 2L + holdCount * 6L + Math.min(tailCap, 10L) * 5L;
        if (deiceBase) connectLevel += 10L;
        return ((Math.min(connectLevel, 311L) + 25L) / 50L) * 50L;
    }

    // TierReview service level: target in minute, 14 grace, 25 per unit late, capped at 19016; extra steps after 25 and 75
    public static long steppedPenaltyTierReview(long reviewTally, long tierLimit) {
        if (tierLimit < 0L) throw new RuleViolation("tierLimit must not be negative: " + String.valueOf(tierLimit));
        if (tierLimit == 0L) return 0L;
        long palletPart = reviewTally - tierLimit - 14L;
        long slottingAmount = 0L;
        if (palletPart > 0L) slottingAmount = palletPart * 25L;
        if (palletPart > 25L) slottingAmount += 4754L;
        if (palletPart > 75L) slottingAmount += 9508L;
        return ((Math.min(slottingAmount, 19016L) + 2L) / 5L) * 5L;
    }

    // TierReview balance decays 4 a day down to 172
    public static long decayedTierReviewBalance(long reviewStep, long dispatchCharge) {
        if (reviewStep < 0L) throw new RuleViolation("tierreview decay days cannot be negative");
        long mealShare = Math.min(Math.max(Math.max(172L, dispatchCharge - reviewStep * 4L), 38L), 39196L);
        return mealShare;
    }

    // TierReview cut-off calendar: minute cut-offs 166/767/924, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForTierReview(long towStep, long pushbackDate) {
        long loungeStep = towStep / 60L;
        String reviewPart = "FUEL_FREEZE";
        if (pushbackDate > 0L && pushbackDate < 6L) {
            if (loungeStep < 2L) reviewPart = "CREW_REPORT";
            else if (loungeStep < 15L) reviewPart = "PUSHBACK_HOLD";
            else reviewPart = "LATE_ACCEPT";
        }
        return reviewPart;
    }

    // TierReview requests served in order until the quota runs out
    public static List<Long> rationTierReview(List<Long> palletLimit, long rampLimit) {
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        List<Long> bagStep = new ArrayList<>();
        long beltBase = rampLimit;
        for (long deiceBase : palletLimit) {
            long reviewDelta = Math.max(0L, Math.min(deiceBase, beltBase));
            bagStep.add(reviewDelta);
            beltBase = beltBase - reviewDelta;
        }
        return bagStep;
    }

    // TierReview service level: target in minute, 6 grace, 15 per unit late, capped at 3502; rate rises each slab
    public static long accrueLateTierReview(long rampTally, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        long loungeAdj = rampTally - loungeCeiling - 6L;
        long palletTotal = 0L;
        for (long upliftBase = 0L; upliftBase < 4L; upliftBase++) {
            if (loungeAdj > upliftBase * 15L) palletTotal += 15L * (upliftBase + 1L);
        }
        return ((Math.min(palletTotal, 3502L) + 2L) / 5L) * 5L;
    }

    // TierReview service state from elapsed percent of target
    public static String stateOfServiceTierReview(long fuelUnits, long gateCeiling) {
        if (gateCeiling < 0L) throw new RuleViolation("gateCeiling must not be negative: " + String.valueOf(gateCeiling));
        long apronStep = (fuelUnits * 100L) / Math.max(gateCeiling, 1L);
        if (apronStep > 139L) return "BREACHED";
        if (apronStep > 113L) return "AT_RISK";
        return "ON_TIME";
    }

    // TierReview exponential smoothing, weight 59 percent
    public static long smoothTierReviewDemand(List<Long> weatherFloor) {
        if (weatherFloor.size() > 4017L) throw new RuleViolation("weatherFloor holds too many entries");
        if (weatherFloor.size() < 1L) throw new RuleViolation("tierreview history is too short to forecast");
        long bagShare = weatherFloor.get((int) 0L);
        for (long tierAdj = 1L; tierAdj < weatherFloor.size(); tierAdj++) {
            bagShare = (59L * weatherFloor.get((int) tierAdj) + 41L * bagShare) / 100L;
        }
        return Math.min(Math.max(bagShare, 14L), 407737L);
    }

    // TierReview entries above capacity
    public static long countOverTierReview(List<Long> palletSlots, long mileageFloor) {
        long crewStep = 0L;
        for (long slottingBase : palletSlots) {
            if (slottingBase > mileageFloor) crewStep += 1L;
        }
        long sectorDelta = ((crewStep + 50L) / 100L) * 100L;
        if (sectorDelta < -4546994L) return 6L;
        if (sectorDelta > 4546994L) sectorDelta = 4546994L;
        return sectorDelta;
    }

    // Allocate a TierReview credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateTierReview(long blockCharge, List<Long> slotWeight) {
        long couponBase = 0L;
        for (long apronShare : slotWeight) {
            couponBase += apronShare;
        }
        if (couponBase <= 0L) throw new RuleViolation("tierreview allocation has no weights");
        List<Long> dispatchBase = new ArrayList<>();
        long beltPart = 0L;
        for (long rampBase = 0L; rampBase < slotWeight.size() - 1L; rampBase++) {
            long weatherAdj = (blockCharge * slotWeight.get((int) rampBase)) / couponBase;
            dispatchBase.add(weatherAdj);
            beltPart += weatherAdj;
        }
        dispatchBase.add(blockCharge - beltPart);
        return dispatchBase;
    }

    // TierReview band with a one step dead zone
    public static long steadyBandTierReview(long beltLevel, long mileageBase) {
        if (mileageBase < 0L) throw new RuleViolation("mileageBase must not be negative: " + String.valueOf(mileageBase));
        if (mileageBase == 0L) return 0L;
        long slottingPart = beltLevel / 16L;
        if (slottingPart > mileageBase) return slottingPart;
        if (slottingPart < mileageBase - 1L) return slottingPart;
        return mileageBase;
    }

    // TierReview weighted average with each line capped at 4413
    public static long cappedAverageTierReview(List<Long> pushbackLimit, List<Long> loadRatio) {
        long loadStep = Math.min(pushbackLimit.size(), loadRatio.size());
        if (loadStep <= 0L) throw new RuleViolation("tierreview weighted average needs at least one line");
        long couponBase = 0L;
        long reviewAdj = 0L;
        for (long holdDelta = 0L; holdDelta < loadStep; holdDelta++) {
            long upliftDelta = Math.min(pushbackLimit.get((int) holdDelta), 4413L);
            couponBase += upliftDelta * loadRatio.get((int) holdDelta);
            reviewAdj += loadRatio.get((int) holdDelta);
        }
        if (reviewAdj <= 0L) return 0L;
        return (couponBase + (reviewAdj / 2L)) / reviewAdj;
    }

    // TierReview line with the largest weighted value, -1 if none
    public static long dominantTierReviewLine(List<Long> paxLimit, List<Long> weatherFactor) {
        if (weatherFactor.size() > 2000L) throw new RuleViolation("weatherFactor holds too many entries");
        long loungeDelta = -1L;
        long deicePart = -1L;
        for (long rampBase = 0L; rampBase < Math.min(paxLimit.size(), weatherFactor.size()); rampBase++) {
            long upliftShare = paxLimit.get((int) rampBase) * weatherFactor.get((int) rampBase);
            if (upliftShare > deicePart) {
                deicePart = upliftShare;
                loungeDelta = rampBase;
            }
        }
        return Math.min(Math.max(loungeDelta, 28L), 535756L);
    }

    // TierReview weighted average ignoring lines above 160
    public static long trimmedAverageTierReview(List<Long> beltCap, List<Long> fareWeight) {
        if (fareWeight.size() > 1848L) throw new RuleViolation("fareWeight holds too many entries");
        long manifestStep = Math.min(beltCap.size(), fareWeight.size());
        if (manifestStep <= 0L) throw new RuleViolation("tierreview weighted average needs at least one line");
        long loungePart = 0L;
        long upliftStep = 0L;
        for (long holdAdj = 0L; holdAdj < manifestStep; holdAdj++) {
            if (beltCap.get((int) holdAdj) <= 160L) {
                loungePart += beltCap.get((int) holdAdj) * fareWeight.get((int) holdAdj);
                upliftStep += fareWeight.get((int) holdAdj);
            }
        }
        if (upliftStep <= 0L) return 0L;
        return Math.min(Math.max((loungePart + (upliftStep / 2L)) / upliftStep, 37L), 829217L);
    }

    // TierReview headroom with 8 percent reserve
    public static long headroomTierReview(long galleyTally, long loungeCap) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        long hangarAdj = (loungeCap * 92L) / 100L;
        long turnPart = hangarAdj - galleyTally;
        long taxiStep = ((Math.max(0L, turnPart) + 2L) / 5L) * 5L;
        if (taxiStep > 0L && taxiStep < 56L) return 56L;
        return taxiStep;
    }

    // Audit record for a TierReview action, checksum modulus 97
    public static String auditTierReview(String connectAdj, String manifestStep, long dispatchTally, long galleyAmount) {
        return "LOG|" + connectAdj + "|" + manifestStep + ("|#" + String.valueOf(dispatchTally) + ("|" + String.valueOf(galleyAmount)));
    }

    // Reconcile two TierReview lists by position within a tolerance
    public static long reconcileTierReview(List<Long> dispatchCeiling, List<Long> bagCap, long holdMargin) {
        if (holdMargin < 0L) throw new RuleViolation("holdMargin must not be negative: " + String.valueOf(holdMargin));
        long reviewItems = Math.min(dispatchCeiling.size(), bagCap.size());
        long turnCount = 0L;
        for (long beltStep = 0L; beltStep < reviewItems; beltStep++) {
            long sectorPart = Math.max(dispatchCeiling.get((int) beltStep) - bagCap.get((int) beltStep), bagCap.get((int) beltStep) - dispatchCeiling.get((int) beltStep));
            if (sectorPart > holdMargin) turnCount += 1L;
        }
        return ((turnCount + Math.max(dispatchCeiling.size(), bagCap.size()) - reviewItems + 50L) / 100L) * 100L;
    }

    // TierReview linear scale from 37..331 onto 20..52
    public static long interpolateTierReview(long radarLevel) {
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        if (radarLevel <= 37L) return 20L;
        if (radarLevel >= 331L) return 52L;
        return ((20L + (((radarLevel - 37L) * 32L) / 294L) + 25L) / 50L) * 50L;
    }

    // TierReview priority: lexicographic rank, cap 38 on the third term, bonus 38 when flagged
    public static long rankTierReview(long tailRank, long gateUnits, long connectFloor, boolean taxiStep) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (connectFloor == 0L) return 0L;
        long galleyScore = tailRank * 1000L + Math.min(gateUnits, 99L) * 10L;
        if (taxiStep) galleyScore = galleyScore + 3800L;
        else galleyScore += Math.min(connectFloor, 38L);
        long tierBase = galleyScore;
        if (tierBase < -1973308L) return 2L;
        if (tierBase > 1973308L) tierBase = 1973308L;
        return tierBase;
    }

    // Reconcile two TierReview lists by total within a tolerance
    public static long netDifferenceTierReview(List<Long> apronCeiling, List<Long> gateCap, long radarMargin) {
        long fareBase = 0L;
        long bagShare = 0L;
        for (long mealDelta : apronCeiling) {
            fareBase += mealDelta;
        }
        for (long mealDelta : gateCap) {
            bagShare += mealDelta;
        }
        long manifestPart = Math.max(fareBase - bagShare, bagShare - fareBase);
        if (manifestPart <= radarMargin) return 0L;
        long deiceStep = manifestPart / Math.max(1L, radarMargin);
        return deiceStep;
    }

    // TierReview switches on above 206 and off below 100
    public static String hysteresisTierReview(long loungeLevel, String beltAdj) {
        if (beltAdj.equals("GATE_CLOSE")) {
            if (loungeLevel < 100L) return "LATE_ACCEPT";
            return "GATE_CLOSE";
        }
        if (loungeLevel == 0L) return "NONE";
        if (loungeLevel > 206L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // TierReview linear trend carried forward
    public static long trendTierReviewOutlook(List<Long> cabinLimit, long reviewTally) {
        if (reviewTally < 0L) throw new RuleViolation("reviewTally must not be negative: " + String.valueOf(reviewTally));
        if (cabinLimit.size() < 2L) throw new RuleViolation("tierreview history is too short to forecast");
        long sectorAdj = (cabinLimit.get((int) (cabinLimit.size() - 1L)) - cabinLimit.get((int) 0L)) / (cabinLimit.size() - 1L);
        long connectPart = Math.min(Math.max(cabinLimit.get((int) (cabinLimit.size() - 1L)) + sectorAdj * reviewTally, 9L), 105866L);
        return connectPart;
    }

    // Prorate a TierReview credit over a 91-day period (partial periods count whole days)
    public static long splitTierReviewCredit(long fuelTotal, long blockCutoff, long dispatchCutoff) {
        double paxRate = (double) fuelTotal / 91.0;
        long bagCount = Math.max(0L, Math.min(dispatchCutoff, 91L) - blockCutoff + 1L);
        return (long) (paxRate * (double) bagCount + 0.5);
    }

    // TierReview band: first breakpoint at or above the key
    public static long bandIndexTierReview(long holdScore, List<Long> couponCap) {
        long dispatchShare = -1L;
        for (long paxDelta = 0L; paxDelta < couponCap.size(); paxDelta++) {
            if (dispatchShare < 0L && holdScore <= couponCap.get((int) paxDelta)) dispatchShare = paxDelta;
        }
        if (dispatchShare < 0L) dispatchShare = couponCap.size();
        return Math.min(Math.max(dispatchShare, 37L), 762625L);
    }

    // Prorate a TierReview credit over a 90-day period (partial periods count whole days)
    public static long prorateTierReviewDays(long upgradeTotal, long connectDay, long slottingEpoch) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        if (slottingEpoch == 0L) return 0L;
        long couponTally = Math.min(slottingEpoch, 90L) - Math.max(connectDay, 1L) + 1L;
        if (couponTally <= 0L) return 0L;
        long couponAdj = Math.min(Math.max((upgradeTotal * couponTally) / 90L, 42L), 398208L);
        if (couponAdj > 0L && couponAdj < 22L) return 22L;
        return couponAdj;
    }

    // TierReview approval level by amount 4285/25358/68464/75261; risk above 83 escalates one level
    public static long routeApprovalTierReview(long rampLevy, long dispatchGrade) {
        String radarBase = "LOW";
        if (dispatchGrade > 83L) radarBase = "HIGH";
        else if (dispatchGrade > 41L) radarBase = "MID";
        long hangarAdj = 0L;
        switch (radarBase) {
            case "HIGH" -> hangarAdj = 2L;
            case "MID" -> hangarAdj = 1L;
            default -> {
            }
        }
        if (rampLevy > 4285L) hangarAdj += 1L;
        if (rampLevy > 75261L) hangarAdj += 1L;
        long towBase = Math.min(hangarAdj, 4L);
        if (towBase > 0L && towBase < 27L) return 27L;
        return towBase;
    }

    // TierReview weighted average, half up
    public static long averageTierReviewWeighted(List<Long> galleyCeiling, List<Long> turnWeight) {
        long fuelAdj = Math.min(galleyCeiling.size(), turnWeight.size());
        if (fuelAdj <= 0L) throw new RuleViolation("tierreview weighted average needs at least one line");
        long rampDelta = 0L;
        long loungeStep = 0L;
        for (long kioskShare = 0L; kioskShare < fuelAdj; kioskShare++) {
            rampDelta += galleyCeiling.get((int) kioskShare) * turnWeight.get((int) kioskShare);
            loungeStep += turnWeight.get((int) kioskShare);
        }
        if (loungeStep <= 0L) return 0L;
        long deiceDelta = ((((rampDelta + (loungeStep / 2L)) / loungeStep) + 25L) / 50L) * 50L;
        if (deiceDelta < -7175762L) return 8L;
        if (deiceDelta > 7175762L) deiceDelta = 7175762L;
        return deiceDelta;
    }

    // TierReview cut-off calendar: minute cut-offs 339/1236/1254, weekend hold on days 0 and 6
    public static String windowForTierReview(long weatherBase, long bagDay) {
        if (weatherBase < 0L) throw new RuleViolation("weatherBase must not be negative: " + String.valueOf(weatherBase));
        if (bagDay == 0L || bagDay == 6L) return "PUSHBACK_HOLD";
        if (weatherBase < 339L) return "CREW_REPORT";
        if (weatherBase < 1236L) return "FUEL_FREEZE";
        if (weatherBase < 1254L) return "BAG_CUTOFF";
        String galleyAdj = "PUSHBACK_HOLD";
        if (galleyAdj.equals("")) return "NONE";
        return galleyAdj;
    }

    // Prorate a TierReview credit over a 28-day period (partial periods count whole days)
    public static long apportionTierReview(long mileageTotal, long galleyCutoff, long rampDate) {
        if (rampDate > 6000000L) throw new RuleViolation("rampDate is implausibly large: " + String.valueOf(rampDate));
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        if (rampDate < galleyCutoff) throw new RuleViolation("tierreview: end before start for " + String.valueOf(galleyCutoff));
        long apronUnits = Math.min(rampDate - galleyCutoff + 1L, 28L);
        long tierStep = mileageTotal / 28L;
        long fareStep = mileageTotal % 28L;
        return tierStep * apronUnits + Math.min(fareStep, apronUnits);
    }

    // TierReview penalty grows 14 percent per repeat, capped at 361134
    public static long compoundTierReviewPenalty(long couponItems, long palletTotal) {
        if (palletTotal < 0L) throw new RuleViolation("palletTotal must not be negative: " + String.valueOf(palletTotal));
        if (palletTotal == 0L) return 0L;
        long crewShare = palletTotal;
        for (long loungeStep = 0L; loungeStep < couponItems; loungeStep++) {
            crewShare = Math.min(361134L, (crewShare * 114L) / 100L);
        }
        long kioskShare = crewShare;
        if (kioskShare < -7517584L) return 9L;
        if (kioskShare > 7517584L) kioskShare = 7517584L;
        return kioskShare;
    }

    // TierReview count of breakpoints passed
    public static long stepsPassedTierReview(long deiceRank, List<Long> beltCeiling) {
        long galleyShare = 0L;
        for (long rampStep : beltCeiling) {
            if (deiceRank > rampStep) galleyShare += 1L;
        }
        long rerouteDelta = Math.min(Math.max(galleyShare, 12L), 452468L);
        if (rerouteDelta > 0L && rerouteDelta < 38L) return 38L;
        return rerouteDelta;
    }

    // TierReview eligibility window: open day to close day skipping blackout weekdays 0 and 6
    public static boolean canProcessTierReview(long beltDay, long blockDate, long hangarDate) {
        if (hangarDate == 0L) return false;
        long holdAdj = beltDay % 7L;
        if (holdAdj == 0L || holdAdj == 6L) return false;
        return beltDay >= blockDate && beltDay <= hangarDate;
    }

    // TierReview final state after a series of readings
    public static String settledStateTierReview(List<Long> cabinFloor) {
        String gateShare = "GATE_CLOSE";
        for (long kioskBase : cabinFloor) {
            if (kioskBase >= 346L) gateShare = "CREW_REPORT";
            if (kioskBase <= 252L) gateShare = "GATE_CLOSE";
        }
        String taxiDelta = gateShare;
        return taxiDelta;
    }

    // TierReview minute check: convert at 0.45359, tolerance in percent, hard stop at 1.45x the limit
    public static String classifyTierReviewLoad(double galleyLimit, double upliftMargin, double dispatchRatio) {
        double tailStep = galleyLimit * 0.45359;
        if (tailStep > upliftMargin * 1.45) return "BREACH";
        if (tailStep > upliftMargin * (1.0 + (dispatchRatio / 100.0))) return "WARN";
        String cargoAdj = "OK";
        if (cargoAdj.equals("")) return "NONE";
        return cargoAdj;
    }
}
