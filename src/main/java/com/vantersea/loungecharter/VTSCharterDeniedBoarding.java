package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding (loungecharter): oversold int; offerAmount money. */
public record VTSCharterDeniedBoarding(String id, String status, long oversold, long offerAmount) {
    public static final List<String> STATES = List.of("CALLED", "SEEKING", "RESOLVED");

    public VTSCharterDeniedBoarding {
        if (id == null || id.isBlank()) throw new RuleViolation("charterdeniedboarding id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterdeniedboarding state: " + status);
        if (oversold < 1L || oversold > 29L) throw new RuleViolation("oversold out of range 1..29: " + oversold);
        if (offerAmount < 0L || offerAmount > 298028L) throw new RuleViolation("offerAmount out of range 0..298028: " + offerAmount);
    }

    public static VTSCharterDeniedBoarding derive(String caseId, long units) {
        return new VTSCharterDeniedBoarding(caseId, "CALLED",
                1L + Math.floorMod(units * 7L + 19L, 29L),
                0L + Math.floorMod(units * 7L + 15L, 298029L));
    }

    public VTSCharterDeniedBoarding withStatus(String next) { return new VTSCharterDeniedBoarding(id, next, oversold, offerAmount); }

    public VTSCharterDeniedBoarding on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterDeniedBoarding(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RESOLVED"); }

    public String describe() { return id + "|" + status + "|" + oversold + "|" + offerAmount; }

    // CharterDeniedBoarding lifecycle: 2 guarded transitions over 3 states
    public static String advanceCharterDeniedBoarding(String charterdeniedboardingState, String charterdeniedboardingEvent, long sectorFee, long galleyEpoch) {
        switch (charterdeniedboardingState) {
            case "CALLED" -> {
                if (charterdeniedboardingEvent.equals("volunteer")) {
                    if (galleyEpoch <= 38L) return "SEEKING";
                    else throw new RuleViolation("charterdeniedboarding guard failed for " + charterdeniedboardingEvent);
                }
            }
            case "SEEKING" -> {
                if (charterdeniedboardingEvent.equals("rebook")) return "RESOLVED";
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdeniedboarding cannot " + charterdeniedboardingEvent + " from " + charterdeniedboardingState);
    }

    // CharterDeniedBoarding service level: target in litre, 1 grace, 31 per unit late, capped at 6483
    public static long penaltyCharterDeniedBoardingDelay(long boardingItems, long dispatchCap) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        if (dispatchCap == 0L) return 0L;
        long slottingStep = boardingItems - dispatchCap - 1L;
        if (slottingStep <= 0L) return 0L;
        return Math.min(Math.max(Math.min(6483L, slottingStep * 31L), 46L), 157823L);
    }

    // Allocate a CharterDeniedBoarding credit across lines by weight; rounding remainder goes (each line capped at 2238) to a final adjustment line
    public static List<Long> apportionCharterDeniedBoardingLines(long pushbackTotal, List<Long> paxRate) {
        if (pushbackTotal < 0L) throw new RuleViolation("pushbackTotal must not be negative: " + String.valueOf(pushbackTotal));
        long slotAdj = 0L;
        for (long taxiStep : paxRate) {
            slotAdj += taxiStep;
        }
        if (slotAdj <= 0L) throw new RuleViolation("charterdeniedboarding allocation has no weights");
        List<Long> apronShare = new ArrayList<>();
        long tailShare = 0L;
        long crewLimit = 2238L;
        for (long standDelta = 0L; standDelta < paxRate.size(); standDelta++) {
            long dispatchPart = Math.min(crewLimit, (pushbackTotal * paxRate.get((int) standDelta)) / slotAdj);
            apronShare.add(dispatchPart);
            tailShare += dispatchPart;
        }
        apronShare.add(pushbackTotal - tailShare);
        return apronShare;
    }

    // Duplicate CharterDeniedBoarding detection: same key within a window
    public static boolean isDuplicateCharterDeniedBoarding(List<Long> gateCap, long cargoPart, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        for (long radarBase : gateCap) {
            if (Math.max(radarBase - cargoPart, cargoPart - radarBase) <= fuelCeiling) return true;
        }
        return false;
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 251
    public static String trailCharterDeniedBoarding(String couponPart, String charterAdj, long mileageCount, long tailCredit) {
        if (tailCredit < 0L) throw new RuleViolation("tailCredit must not be negative: " + String.valueOf(tailCredit));
        if (mileageCount == 0L) return "NONE";
        String connectPart = "AUD:" + couponPart + (":" + charterAdj);
        if (tailCredit > 16871L) connectPart = connectPart + ":REVIEW";
        connectPart = connectPart + ("#" + String.valueOf(mileageCount));
        String paxPart = connectPart;
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // Duplicate CharterDeniedBoarding detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterDeniedBoarding(List<Long> slottingMargin, long boardingAdj, long taxiCap) {
        if (taxiCap < 0L) throw new RuleViolation("taxiCap must not be negative: " + String.valueOf(taxiCap));
        long fareTally = 0L;
        for (long charterAdj : slottingMargin) {
            if (Math.max(charterAdj - boardingAdj, boardingAdj - charterAdj) <= taxiCap) fareTally += 1L;
        }
        return fareTally >= 2L;
    }

    // CharterDeniedBoarding mean of the latest periods in the window
    public static long windowCharterDeniedBoardingMean(List<Long> boardingFloor, long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long hangarBase = Math.max(0L, boardingFloor.size() - holdCount);
        long weatherDelta = 0L;
        for (long hangarAdj = hangarBase; hangarAdj < boardingFloor.size(); hangarAdj++) {
            weatherDelta += boardingFloor.get((int) hangarAdj);
        }
        long turnBase = weatherDelta / Math.max(1L, boardingFloor.size() - hangarBase);
        if (turnBase > 0L && turnBase < 25L) return 25L;
        return turnBase;
    }

    // CharterDeniedBoarding eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCharterDeniedBoarding(long loungeDate, long connectDate, long mileageEpoch) {
        if (mileageEpoch < connectDate) throw new RuleViolation("charterdeniedboarding window closes before it opens: " + String.valueOf(mileageEpoch));
        if (loungeDate == 0L) return false;
        long rampShare = connectDate - 1L;
        return loungeDate >= rampShare && loungeDate <= mileageEpoch;
    }

    // CharterDeniedBoarding loading from penalty points, limit 89
    public static long pointsLoadingCharterDeniedBoarding(long dispatchCount, long kioskTotal) {
        long deniedStep = Math.min(89L, dispatchCount * 6L);
        if (deniedStep >= 89L) return kioskTotal * 2L;
        return (kioskTotal * (100L + deniedStep)) / 100L;
    }

    // CharterDeniedBoarding priority: weights 2/6/1, cap 59 on the third term, bonus 10 when flagged
    public static long scoreCharterDeniedBoarding(long beltLevel, long pushbackCount, long loungeCap, boolean slotDelta) {
        if (pushbackCount > 9000000L) throw new RuleViolation("pushbackCount is implausibly large: " + String.valueOf(pushbackCount));
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        long deniedScore = beltLevel * 2L + pushbackCount * 6L + Math.min(loungeCap, 59L) * 1L;
        if (slotDelta) deniedScore += 10L;
        return Math.min(deniedScore, 546L);
    }

    // Prorate a CharterDeniedBoarding credit over a 91-day period (partial periods count whole days)
    public static long apportionCharterDeniedBoarding(long galleyCharge, long slotDay, long kioskEpoch) {
        if (kioskEpoch < slotDay) throw new RuleViolation("charterdeniedboarding: end before start for " + String.valueOf(slotDay));
        long rerouteItems = Math.min(kioskEpoch - slotDay + 1L, 91L);
        long boardingShare = galleyCharge / 91L;
        long standStep = galleyCharge % 91L;
        long charterShare = Math.min(Math.max(boardingShare * rerouteItems + Math.min(standStep, rerouteItems), 10L), 749354L);
        if (charterShare < -4842042L) return 7L;
        if (charterShare > 4842042L) charterShare = 4842042L;
        return charterShare;
    }

    // CharterDeniedBoarding approval level by amount 3135/39320/78377/89455; risk above 70 escalates one level
    public static long routeApprovalCharterDeniedBoarding(long blockFee, long galleyGrade) {
        String loungeStep = "LOW";
        if (galleyGrade > 70L) loungeStep = "HIGH";
        else if (galleyGrade > 35L) loungeStep = "MID";
        long manifestAdj = 0L;
        switch (loungeStep) {
            case "HIGH" -> manifestAdj = 2L;
            case "MID" -> manifestAdj = 1L;
            default -> {
            }
        }
        if (blockFee > 3135L) manifestAdj += 1L;
        if (blockFee > 89455L) manifestAdj += 1L;
        return ((Math.min(manifestAdj, 4L) + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding overflow cost at 34 per litre
    public static long overflowCostCharterDeniedBoarding(long fareSlots, long apronLimit) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long loungeAdj = Math.max(0L, fareSlots - apronLimit);
        long cargoStep = Math.min(Math.max(loungeAdj * 34L, 45L), 535487L);
        return cargoStep;
    }

    // CharterDeniedBoarding priority: lexicographic rank, cap 13 on the third term, bonus 12 when flagged
    public static long rankCharterDeniedBoarding(long loungeScore, long boardingItems, long tailCap, boolean deiceDelta) {
        long deiceLevel = loungeScore * 1000L + Math.min(boardingItems, 99L) * 10L;
        if (deiceDelta) deiceLevel = deiceLevel + 1200L;
        else deiceLevel += Math.min(tailCap, 13L);
        long kioskBase = deiceLevel;
        if (kioskBase < -4834705L) return 2L;
        if (kioskBase > 4834705L) kioskBase = 4834705L;
        return kioskBase;
    }

    // CharterDeniedBoarding final state after a series of readings
    public static String settledStateCharterDeniedBoarding(List<Long> beltLimit) {
        if (beltLimit.size() > 3412L) throw new RuleViolation("beltLimit holds too many entries");
        String sectorDelta = "FUEL_FREEZE";
        for (long cabinDelta : beltLimit) {
            if (cabinDelta >= 622L) sectorDelta = "CREW_REPORT";
            if (cabinDelta <= 288L) sectorDelta = "FUEL_FREEZE";
        }
        return sectorDelta;
    }

    // CharterDeniedBoarding litre check: convert at 35.3147, tolerance in percent, hard stop at 1.51x the limit
    public static String classifyCharterDeniedBoardingLoad(double loadCap, double kioskFloor, double charterWeight) {
        double dispatchDelta = loadCap * 35.3147;
        if (dispatchDelta > kioskFloor * 1.51) return "BREACH";
        if (dispatchDelta > kioskFloor * (1.0 + (charterWeight / 100.0))) return "WARN";
        return "OK";
    }

    // CharterDeniedBoarding approval level by amount 28889/79156/84241; risk above 56 escalates one level
    public static long approvalForCharterDeniedBoarding(long manifestSurcharge, long couponRank) {
        long sectorRank = 0L;
        if (manifestSurcharge > 28889L) sectorRank = 1L;
        if (manifestSurcharge > 79156L) sectorRank = 2L;
        if (manifestSurcharge > 84241L) sectorRank = 3L;
        if (couponRank > 56L) sectorRank += 1L;
        return Math.min(Math.max(Math.min(sectorRank, 3L), 38L), 29372L);
    }

    // CharterDeniedBoarding exponential smoothing, weight 48 percent
    public static long smoothCharterDeniedBoardingDemand(List<Long> loungeFloor) {
        if (loungeFloor.size() < 1L) throw new RuleViolation("charterdeniedboarding history is too short to forecast");
        long rerouteAdj = loungeFloor.get((int) 0L);
        for (long sectorBase = 1L; sectorBase < loungeFloor.size(); sectorBase++) {
            rerouteAdj = (48L * loungeFloor.get((int) sectorBase) + 52L * rerouteAdj) / 100L;
        }
        long bagStep = Math.min(Math.max(rerouteAdj, 40L), 17592L);
        if (bagStep > 0L && bagStep < 5L) return 5L;
        return bagStep;
    }

    // Aging of CharterDeniedBoarding: buckets at 23/44/159 days, loading 3/7/36/57 percent
    public static long weighCharterDeniedBoardingAging(long manifestCutoff, long rerouteTotal) {
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        String weatherStep = "B0";
        long gateTotal = (rerouteTotal * 57L) / 100L;
        if (manifestCutoff <= 23L) weatherStep = "B0";
        else if (manifestCutoff <= 44L) weatherStep = "B1";
        else if (manifestCutoff <= 159L) weatherStep = "B2";
        else weatherStep = "B3";
        switch (weatherStep) {
            case "B0" -> gateTotal = (rerouteTotal * 3L) / 100L;
            case "B1" -> gateTotal = (rerouteTotal * 7L) / 100L;
            case "B2" -> gateTotal = (rerouteTotal * 36L) / 100L;
            default -> {
            }
        }
        long paxDelta = gateTotal;
        if (paxDelta > 0L && paxDelta < 43L) return 43L;
        return paxDelta;
    }

    // CharterDeniedBoarding grant limited to the remaining quota
    public static long grantCharterDeniedBoardingWithin(long bagTally, long upgradeFloor, long hangarUnits) {
        if (upgradeFloor == 0L) return 0L;
        long gateShare = upgradeFloor - bagTally;
        long holdAdj = Math.max(0L, Math.min(hangarUnits, gateShare));
        if (holdAdj > 0L && holdAdj < 58L) return 58L;
        return holdAdj;
    }

    // Aging of CharterDeniedBoarding: buckets at 7/24/32/33 days, loading 4/10/27/29/58 percent
    public static long ageCharterDeniedBoarding(long boardingEpoch, long paxLevy) {
        if (boardingEpoch <= 7L) return (paxLevy * 4L) / 100L;
        if (boardingEpoch <= 24L) return (paxLevy * 10L) / 100L;
        if (boardingEpoch <= 32L) return (paxLevy * 27L) / 100L;
        if (boardingEpoch <= 33L) return (paxLevy * 29L) / 100L;
        long mealShare = Math.min(Math.max((paxLevy * 58L) / 100L, 30L), 556606L);
        if (mealShare < -5962136L) return 3L;
        if (mealShare > 5962136L) mealShare = 5962136L;
        return mealShare;
    }

    // CharterDeniedBoarding band: first breakpoint at or above the key
    public static long bandIndexCharterDeniedBoarding(long mealGrade, List<Long> weatherCap) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        if (mealGrade == 0L) return 0L;
        long fuelBase = -1L;
        for (long deiceAdj = 0L; deiceAdj < weatherCap.size(); deiceAdj++) {
            if (fuelBase < 0L && mealGrade <= weatherCap.get((int) deiceAdj)) fuelBase = deiceAdj;
        }
        if (fuelBase < 0L) fuelBase = weatherCap.size();
        long paxBase = ((fuelBase + 2L) / 5L) * 5L;
        if (paxBase < -3797624L) return 1L;
        if (paxBase > 3797624L) paxBase = 3797624L;
        return paxBase;
    }

    // CharterDeniedBoarding weighted check digit, weights 614371 modulus 7
    public static long checkDigitCharterDeniedBoarding(long bagTally) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        List<Long> deiceStep = new ArrayList<>(List.of(6L, 1L, 4L, 3L, 7L, 1L));
        long loungeBase = bagTally;
        long upliftPart = 0L;
        for (long turnDelta = 0L; turnDelta < 6L; turnDelta++) {
            upliftPart += (loungeBase % 10L) * deiceStep.get((int) turnDelta);
            loungeBase = loungeBase / 10L;
        }
        long blockStep = upliftPart % 7L;
        return blockStep;
    }

    // CharterDeniedBoarding band with a one step dead zone
    public static long steadyBandCharterDeniedBoarding(long upliftRank, long tailDelta) {
        long turnDelta = upliftRank / 21L;
        if (turnDelta > tailDelta) return turnDelta;
        if (turnDelta < tailDelta - 1L) return turnDelta;
        return ((tailDelta + 50L) / 100L) * 100L;
    }

    // Reconcile two CharterDeniedBoarding lists by position within a tolerance
    public static long reconcileCharterDeniedBoarding(List<Long> dispatchLimit, List<Long> cargoCap, long slottingMargin) {
        if (cargoCap.size() > 4830L) throw new RuleViolation("cargoCap holds too many entries");
        if (slottingMargin == 0L) return 0L;
        long manifestUnits = Math.min(dispatchLimit.size(), cargoCap.size());
        long paxSlots = 0L;
        for (long loadPart = 0L; loadPart < manifestUnits; loadPart++) {
            long boardingShare = Math.max(dispatchLimit.get((int) loadPart) - cargoCap.get((int) loadPart), cargoCap.get((int) loadPart) - dispatchLimit.get((int) loadPart));
            if (boardingShare > slottingMargin) paxSlots += 1L;
        }
        return paxSlots + Math.max(dispatchLimit.size(), cargoCap.size()) - manifestUnits;
    }

    // CharterDeniedBoarding reference check digit over 6 digits
    public static long luhnCharterDeniedBoardingReference(long hangarUnits) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        long gateDelta = hangarUnits;
        long turnDelta = 0L;
        for (long slottingPart = 0L; slottingPart < 6L; slottingPart++) {
            long connectDelta = gateDelta % 10L;
            if ((slottingPart % 2L) == 1L) {
                connectDelta = connectDelta * 2L;
                if (connectDelta > 9L) connectDelta = connectDelta - 9L;
            }
            turnDelta += connectDelta;
            gateDelta = gateDelta / 10L;
        }
        return Math.min(Math.max((10L - (turnDelta % 10L)) % 10L, 1L), 157544L);
    }

    // CharterDeniedBoarding penalty grows 29 percent per repeat, capped at 193991
    public static long compoundCharterDeniedBoardingPenalty(long holdTally, long slotTotal) {
        long boardingPart = slotTotal;
        for (long palletPart = 0L; palletPart < holdTally; palletPart++) {
            boardingPart = Math.min(193991L, (boardingPart * 129L) / 100L);
        }
        long galleyPart = Math.min(Math.max(boardingPart, 32L), 296139L);
        if (galleyPart > 0L && galleyPart < 5L) return 5L;
        return galleyPart;
    }

    // Aging of CharterDeniedBoarding: buckets at 8/40/140/161 days, loading 17/24/28/33/51 percent
    public static long bucketCharterDeniedBoarding(long connectCutoff, long radarLevy) {
        List<Long> beltFloor = new ArrayList<>(List.of(8L, 40L, 140L, 161L));
        List<Long> manifestRatio = new ArrayList<>(List.of(17L, 24L, 28L, 33L, 51L));
        long cabinGrade = 0L;
        for (long charterPart = 0L; charterPart < beltFloor.size(); charterPart++) {
            if (connectCutoff > beltFloor.get((int) charterPart)) cabinGrade = charterPart + 1L;
        }
        long loungeDelta = ((((radarLevy * manifestRatio.get((int) cabinGrade)) / 100L) + 12L) / 25L) * 25L;
        if (loungeDelta > 0L && loungeDelta < 49L) return 49L;
        return loungeDelta;
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 997
    public static String stampCharterDeniedBoarding(String cabinBase, String sectorAdj, long hangarTally, long bagFee) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        long paxLevel = (hangarTally * 93L + bagFee * 42L) % 997L;
        return "LOG/" + sectorAdj + ("/" + cabinBase) + ("/chk" + String.valueOf(paxLevel));
    }

    // CharterDeniedBoarding volume discount 8 and 14 percent, bonus 3, cap 32
    public static long discountCharterDeniedBoarding(long slottingTotal, long fuelTally, boolean crewAdj) {
        long connectDelta = 0L;
        if (fuelTally >= 47L) connectDelta = 8L;
        if (fuelTally >= 99L) connectDelta = 14L;
        if (crewAdj) connectDelta += 3L;
        long dispatchShare = slottingTotal - ((slottingTotal * Math.min(connectDelta, 32L)) / 100L);
        if (dispatchShare < -5126229L) return 3L;
        if (dispatchShare > 5126229L) dispatchShare = 5126229L;
        return dispatchShare;
    }

    // CharterDeniedBoarding line with the largest weighted value, -1 if none
    public static long dominantCharterDeniedBoardingLine(List<Long> crewMargin, List<Long> palletRatio) {
        long standPart = -1L;
        long deiceDelta = -1L;
        for (long fuelStep = 0L; fuelStep < Math.min(crewMargin.size(), palletRatio.size()); fuelStep++) {
            long gateShare = crewMargin.get((int) fuelStep) * palletRatio.get((int) fuelStep);
            if (gateShare > deiceDelta) {
                deiceDelta = gateShare;
                standPart = fuelStep;
            }
        }
        long pushbackBase = Math.min(Math.max(standPart, 31L), 474501L);
        if (pushbackBase > 0L && pushbackBase < 15L) return 15L;
        return pushbackBase;
    }

    // CharterDeniedBoarding number of on and off switches in a series
    public static long countSwitchesCharterDeniedBoarding(List<Long> upgradeCap) {
        boolean deniedStep = false;
        long loungeShare = 0L;
        for (long loadPart : upgradeCap) {
            if (!deniedStep && loadPart > 735L) {
                deniedStep = true;
                loungeShare += 1L;
            } else if (deniedStep && loadPart < 176L) {
                deniedStep = false;
                loungeShare += 1L;
            }
        }
        return loungeShare;
    }

    // CharterDeniedBoarding forecast from the last three periods
    public static long forecastCharterDeniedBoardingRecent(List<Long> mileageFloor) {
        if (mileageFloor.size() < 3L) throw new RuleViolation("charterdeniedboarding history is too short to forecast");
        long fuelDelta = Math.min(Math.max((mileageFloor.get((int) (mileageFloor.size() - 1L)) + mileageFloor.get((int) (mileageFloor.size() - 2L)) + mileageFloor.get((int) (mileageFloor.size() - 3L))) / 3L, 40L), 464388L);
        return fuelDelta;
    }

    // Tiered CharterDeniedBoarding charge by litre: 6 bands, breakpoints 63/152/262/362/378, rates 8.17/7.52/7.68/4.13/5.96/5.43
    public static long quoteCharterDeniedBoardingDispatchFactor(long turnUnits) {
        double cabinLevy = 0.0;
        long loungeBase = Math.max(0L, Math.min(turnUnits, 63L) - 0L);
        cabinLevy += (double) loungeBase * 8.17;
        long couponBase = Math.max(0L, Math.min(turnUnits, 152L) - 63L);
        cabinLevy += (double) couponBase * 7.52;
        long deniedStep = Math.max(0L, Math.min(turnUnits, 262L) - 152L);
        cabinLevy += (double) deniedStep * 7.68;
        long cargoPart = Math.max(0L, Math.min(turnUnits, 362L) - 262L);
        cabinLevy += (double) cargoPart * 4.13;
        long gatePart = Math.max(0L, Math.min(turnUnits, 378L) - 362L);
        cabinLevy += (double) gatePart * 5.96;
        long connectShare = Math.max(0L, turnUnits - 378L);
        cabinLevy += (double) connectShare * 5.43;
        long charterStep = Math.min(Math.max((long) (cabinLevy + 0.5), 0L), 322819L);
        if (charterStep > 0L && charterStep < 24L) return 24L;
        return charterStep;
    }

    // Allocate a CharterDeniedBoarding credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterDeniedBoarding(long slottingCharge, List<Long> radarWeight) {
        long palletPart = 0L;
        for (long bagShare : radarWeight) {
            palletPart += bagShare;
        }
        if (palletPart <= 0L) throw new RuleViolation("charterdeniedboarding allocation has no weights");
        List<Long> dispatchAdj = new ArrayList<>();
        long upgradeAdj = 0L;
        for (long mileagePart = 0L; mileagePart < radarWeight.size() - 1L; mileagePart++) {
            long manifestPart = (slottingCharge * radarWeight.get((int) mileagePart)) / palletPart;
            dispatchAdj.add(manifestPart);
            upgradeAdj += manifestPart;
        }
        dispatchAdj.add(slottingCharge - upgradeAdj);
        return dispatchAdj;
    }

    // CharterDeniedBoarding balance decays 9 a day down to 139
    public static long decayedCharterDeniedBoardingBalance(long couponShare, long bagCharge) {
        if (couponShare < 0L) throw new RuleViolation("couponShare must not be negative: " + String.valueOf(couponShare));
        if (couponShare < 0L) throw new RuleViolation("charterdeniedboarding decay days cannot be negative");
        return ((Math.max(139L, bagCharge - couponShare * 9L) + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding litre check: convert at 2.20462, tolerance in percent, hard stop at 1.57x the limit
    public static boolean withinLimitCharterDeniedBoarding(double dispatchFloor, double towLimit, double mileageRate) {
        double blockStep = dispatchFloor * 2.20462;
        return blockStep <= towLimit * (1.0 + (mileageRate / 100.0));
    }

    // CharterDeniedBoarding entries above capacity
    public static long countOverCharterDeniedBoarding(List<Long> cabinTally, long upgradeMargin) {
        long charterShare = 0L;
        for (long manifestAdj : cabinTally) {
            if (manifestAdj > upgradeMargin) charterShare += 1L;
        }
        long paxStep = Math.min(Math.max(charterShare, 13L), 753371L);
        if (paxStep < -3321624L) return 2L;
        if (paxStep > 3321624L) paxStep = 3321624L;
        return paxStep;
    }

    // CharterDeniedBoarding switches on above 617 and off below 545
    public static String hysteresisCharterDeniedBoarding(long deiceRank, String paxPart) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        if (paxPart.equals("LATE_ACCEPT")) {
            if (deiceRank < 545L) return "CREW_REPORT";
            return "LATE_ACCEPT";
        }
        if (deiceRank > 617L) return "LATE_ACCEPT";
        String kioskBase = "CREW_REPORT";
        if (kioskBase.equals("")) return "NONE";
        return kioskBase;
    }

    // CharterDeniedBoarding parity over the low 10 bits
    public static long parityCharterDeniedBoarding(long loungeItems) {
        if (loungeItems > 3000000L) throw new RuleViolation("loungeItems is implausibly large: " + String.valueOf(loungeItems));
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        long rerouteStep = loungeItems;
        long turnStep = 0L;
        for (long sectorAdj = 0L; sectorAdj < 10L; sectorAdj++) {
            turnStep += rerouteStep % 2L;
            rerouteStep = rerouteStep / 2L;
        }
        return Math.min(Math.max(turnStep % 2L, 42L), 469297L);
    }
}
