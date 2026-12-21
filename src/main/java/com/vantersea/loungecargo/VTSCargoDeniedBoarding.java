package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding (loungecargo): oversold int; volunteers int; offerAmount money. */
public record VTSCargoDeniedBoarding(String id, String status, long oversold, long volunteers, long offerAmount) {
    public static final List<String> STATES = List.of("CALLED", "SEEKING", "RESOLVED", "FORCED");

    public VTSCargoDeniedBoarding {
        if (id == null || id.isBlank()) throw new RuleViolation("cargodeniedboarding id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargodeniedboarding state: " + status);
        if (oversold < 1L || oversold > 43L) throw new RuleViolation("oversold out of range 1..43: " + oversold);
        if (volunteers < 0L || volunteers > 38L) throw new RuleViolation("volunteers out of range 0..38: " + volunteers);
        if (offerAmount < 0L || offerAmount > 172120L) throw new RuleViolation("offerAmount out of range 0..172120: " + offerAmount);
    }

    public static VTSCargoDeniedBoarding derive(String caseId, long units) {
        return new VTSCargoDeniedBoarding(caseId, "CALLED",
                1L + Math.floorMod(units * 4L + 27L, 43L),
                0L + Math.floorMod(units * 8L + 22L, 39L),
                0L + Math.floorMod(units * 8L + 29L, 172121L));
    }

    public VTSCargoDeniedBoarding withStatus(String next) { return new VTSCargoDeniedBoarding(id, next, oversold, volunteers, offerAmount); }

    public VTSCargoDeniedBoarding on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoDeniedBoarding(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RESOLVED") || status.equals("FORCED"); }

    public String describe() { return id + "|" + status + "|" + oversold + "|" + volunteers + "|" + offerAmount; }

    // CargoDeniedBoarding lifecycle: 3 guarded transitions over 4 states
    public static String advanceCargoDeniedBoarding(String cargodeniedboardingState, String cargodeniedboardingEvent, long dispatchTotal, long hangarDate) {
        switch (cargodeniedboardingState) {
            case "CALLED" -> {
                if (cargodeniedboardingEvent.equals("volunteer")) return "SEEKING";
                if (cargodeniedboardingEvent.equals("enforce")) {
                    if (dispatchTotal <= 13364L) return "FORCED";
                    else throw new RuleViolation("cargodeniedboarding guard failed for " + cargodeniedboardingEvent);
                }
            }
            case "SEEKING" -> {
                if (cargodeniedboardingEvent.equals("rebook")) return "RESOLVED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeniedboarding cannot " + cargodeniedboardingEvent + " from " + cargodeniedboardingState);
    }

    // Prorate a CargoDeniedBoarding charge over a 365-day period (partial periods count whole days)
    public static long prorateCargoDeniedBoardingDays(long hangarFee, long loadCutoff, long deniedDate) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        long taxiUnits = Math.min(deniedDate, 365L) - Math.max(loadCutoff, 1L) + 1L;
        if (taxiUnits <= 0L) return 0L;
        return ((((hangarFee * taxiUnits) / 365L) + 2L) / 5L) * 5L;
    }

    // CargoDeniedBoarding number of on and off switches in a series
    public static long countSwitchesCargoDeniedBoarding(List<Long> gateCap) {
        boolean boardingDelta = false;
        long rerouteStep = 0L;
        for (long loadShare : gateCap) {
            if (!boardingDelta && loadShare > 790L) {
                boardingDelta = true;
                rerouteStep += 1L;
            } else if (boardingDelta && loadShare < 769L) {
                boardingDelta = false;
                rerouteStep += 1L;
            }
        }
        return ((rerouteStep + 50L) / 100L) * 100L;
    }

    // CargoDeniedBoarding quota with 16 percent carry over
    public static long carryOverCargoDeniedBoarding(long loadTally, long towCeiling, long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        long loadDelta = (towCeiling * 16L) / 100L;
        long bagAdj = towCeiling + loadDelta - loadTally;
        if (bagAdj <= 0L) throw new RuleViolation("cargodeniedboarding quota exhausted at " + String.valueOf(loadTally));
        long towAdj = Math.min(paxSlots, bagAdj);
        return towAdj;
    }

    // Allocate a CargoDeniedBoarding charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoDeniedBoarding(long cabinFee, List<Long> crewWeight) {
        if (cabinFee < 0L) throw new RuleViolation("cabinFee must not be negative: " + String.valueOf(cabinFee));
        long couponAdj = 0L;
        for (long loadAdj : crewWeight) {
            couponAdj += loadAdj;
        }
        if (couponAdj <= 0L) throw new RuleViolation("cargodeniedboarding allocation has no weights");
        List<Long> couponPart = new ArrayList<>();
        long pushbackDelta = 0L;
        for (long palletShare = 0L; palletShare < crewWeight.size() - 1L; palletShare++) {
            long towPart = (cabinFee * crewWeight.get((int) palletShare)) / couponAdj;
            couponPart.add(towPart);
            pushbackDelta += towPart;
        }
        couponPart.add(cabinFee - pushbackDelta);
        return couponPart;
    }

    // CargoDeniedBoarding band: first breakpoint at or above the key
    public static long bandIndexCargoDeniedBoarding(long paxGrade, List<Long> mealCap) {
        long apronPart = -1L;
        for (long apronStep = 0L; apronStep < mealCap.size(); apronStep++) {
            if (apronPart < 0L && paxGrade <= mealCap.get((int) apronStep)) apronPart = apronStep;
        }
        if (apronPart < 0L) apronPart = mealCap.size();
        long blockAdj = Math.min(Math.max(apronPart, 31L), 758033L);
        if (blockAdj < -1040070L) return 0L;
        if (blockAdj > 1040070L) blockAdj = 1040070L;
        return blockAdj;
    }

    // CargoDeniedBoarding service level: target in litre, 8 grace, 37 per unit late, capped at 16658; extra steps after 37 and 111
    public static long steppedPenaltyCargoDeniedBoarding(long mealItems, long cargoFloor) {
        if (cargoFloor > 2000000L) throw new RuleViolation("cargoFloor is implausibly large: " + String.valueOf(cargoFloor));
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long towShare = mealItems - cargoFloor - 8L;
        long boardingLevy = 0L;
        if (towShare > 0L) boardingLevy = towShare * 37L;
        if (towShare > 37L) boardingLevy += 4164L;
        if (towShare > 111L) boardingLevy += 8329L;
        return Math.min(Math.max(Math.min(boardingLevy, 16658L), 27L), 861742L);
    }

    // Back-off for CargoDeniedBoarding retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoDeniedBoarding(long gateUnits, long blockMargin, long boardingMargin) {
        long dispatchPart = blockMargin;
        long weatherPart = blockMargin;
        for (long weatherBase = 0L; weatherBase < gateUnits; weatherBase++) {
            long palletDelta = dispatchPart + weatherPart;
            weatherPart = dispatchPart;
            dispatchPart = Math.min(boardingMargin, palletDelta);
        }
        long couponShare = Math.min(Math.max(dispatchPart, 0L), 590053L);
        if (couponShare > 0L && couponShare < 48L) return 48L;
        return couponShare;
    }

    // CargoDeniedBoarding priority: lexicographic rank, cap 53 on the third term, bonus 6 when flagged
    public static long rankCargoDeniedBoarding(long gateRank, long taxiCount, long slotMargin, boolean deniedStep) {
        if (slotMargin == 0L) return 0L;
        long manifestLevel = gateRank * 1000L + Math.min(taxiCount, 99L) * 10L;
        if (deniedStep) manifestLevel = manifestLevel + 600L;
        else manifestLevel += Math.min(slotMargin, 53L);
        return ((manifestLevel + 2L) / 5L) * 5L;
    }

    // Aging of CargoDeniedBoarding: buckets at 54/101/102/152 days, loading 6/15/18/30/53 percent
    public static long ageCargoDeniedBoarding(long upgradeDay, long bagTotal) {
        if (bagTotal > 2000000L) throw new RuleViolation("bagTotal is implausibly large: " + String.valueOf(bagTotal));
        if (upgradeDay <= 54L) return (bagTotal * 6L) / 100L;
        if (bagTotal == 0L) return 0L;
        if (upgradeDay <= 101L) return (bagTotal * 15L) / 100L;
        if (upgradeDay <= 102L) return (bagTotal * 18L) / 100L;
        if (upgradeDay <= 152L) return (bagTotal * 30L) / 100L;
        return Math.min(Math.max((bagTotal * 53L) / 100L, 3L), 718826L);
    }

    // CargoDeniedBoarding linear trend carried forward
    public static long trendCargoDeniedBoardingOutlook(List<Long> hangarLimit, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (hangarLimit.size() < 2L) throw new RuleViolation("cargodeniedboarding history is too short to forecast");
        long pushbackPart = (hangarLimit.get((int) (hangarLimit.size() - 1L)) - hangarLimit.get((int) 0L)) / (hangarLimit.size() - 1L);
        long blockShare = Math.min(Math.max(hangarLimit.get((int) (hangarLimit.size() - 1L)) + pushbackPart * rampCount, 41L), 499965L);
        if (blockShare > 0L && blockShare < 38L) return 38L;
        return blockShare;
    }

    // Prorate a CargoDeniedBoarding charge over a 90-day period (partial periods count whole days)
    public static long splitCargoDeniedBoardingCharge(long rampCharge, long sectorDay, long palletCutoff) {
        if (rampCharge < 0L) throw new RuleViolation("rampCharge must not be negative: " + String.valueOf(rampCharge));
        double weatherRatio = (double) rampCharge / 90.0;
        long sectorItems = Math.max(0L, Math.min(palletCutoff, 90L) - sectorDay + 1L);
        return (long) (weatherRatio * (double) sectorItems + 0.5);
    }

    // CargoDeniedBoarding priority: weights 7/4/4, cap 57 on the third term, bonus 8 when flagged
    public static long weighCargoDeniedBoardingPriority(long galleyScore, long mileageSlots, long radarLimit, boolean slottingPart) {
        if (mileageSlots == 0L) return 0L;
        long turnLevel = galleyScore * 7L;
        if (slottingPart) turnLevel = turnLevel * 2L;
        else if (mileageSlots > 57L) turnLevel += mileageSlots * 4L;
        else turnLevel += radarLimit;
        long towAdj = Math.min(turnLevel, 717L);
        return towAdj;
    }

    // Back-off for CargoDeniedBoarding retries (milliseconds), linear step 855 to the cap
    public static long delayCargoDeniedBoardingRetry(long fareItems, long tailFloor, long dispatchMargin) {
        if (fareItems > 2000000L) throw new RuleViolation("fareItems is implausibly large: " + String.valueOf(fareItems));
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        if (fareItems < 0L) throw new RuleViolation("cargodeniedboarding retry attempt is negative");
        return Math.min(Math.max(Math.min(dispatchMargin, tailFloor + fareItems * 855L), 12L), 316486L);
    }

    // CargoDeniedBoarding weighted average, half up
    public static long averageCargoDeniedBoardingWeighted(List<Long> cargoCeiling, List<Long> beltRatio) {
        long radarDelta = Math.min(cargoCeiling.size(), beltRatio.size());
        if (radarDelta <= 0L) throw new RuleViolation("cargodeniedboarding weighted average needs at least one line");
        long pushbackDelta = 0L;
        long deiceDelta = 0L;
        for (long apronDelta = 0L; apronDelta < radarDelta; apronDelta++) {
            pushbackDelta += cargoCeiling.get((int) apronDelta) * beltRatio.get((int) apronDelta);
            deiceDelta += beltRatio.get((int) apronDelta);
        }
        if (deiceDelta <= 0L) return 0L;
        long boardingPart = Math.min(Math.max((pushbackDelta + (deiceDelta / 2L)) / deiceDelta, 7L), 573093L);
        return boardingPart;
    }

    // CargoDeniedBoarding service level: target in litre, 11 grace, 8 per unit late, capped at 6162
    public static long penaltyCargoDeniedBoardingDelay(long galleyItems, long dispatchFloor) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        long galleyPart = galleyItems - dispatchFloor - 11L;
        if (galleyPart <= 0L) return 0L;
        long rampStep = Math.min(Math.max(Math.min(6162L, galleyPart * 8L), 32L), 697513L);
        if (rampStep > 0L && rampStep < 22L) return 22L;
        return rampStep;
    }

    // Duplicate CargoDeniedBoarding detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoDeniedBoarding(List<Long> tailLimit, long apronShare, long connectMargin) {
        long cargoTally = 0L;
        for (long boardingAdj : tailLimit) {
            if (Math.max(boardingAdj - apronShare, apronShare - boardingAdj) <= connectMargin) cargoTally += 1L;
        }
        boolean palletBase = cargoTally >= 2L;
        if (palletBase) return true;
        return false;
    }

    // CargoDeniedBoarding eligibility window: open day to close day skipping blackout weekdays 1 and 3
    public static boolean canProcessCargoDeniedBoarding(long pushbackDay, long radarCutoff, long palletDay) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        long cabinAdj = pushbackDay % 7L;
        if (cabinAdj == 1L || cabinAdj == 3L) return false;
        return pushbackDay >= radarCutoff && pushbackDay <= palletDay;
    }

    // CargoDeniedBoarding count of breakpoints passed
    public static long stepsPassedCargoDeniedBoarding(long cargoScore, List<Long> upgradeCap) {
        if (cargoScore > 6000000L) throw new RuleViolation("cargoScore is implausibly large: " + String.valueOf(cargoScore));
        long cabinShare = 0L;
        for (long fareShare : upgradeCap) {
            if (cargoScore > fareShare) cabinShare += 1L;
        }
        return cabinShare;
    }

    // Back-off for CargoDeniedBoarding retries (milliseconds), doubling to the cap
    public static long backoffCargoDeniedBoarding(long loungeSlots, long deiceFloor, long kioskCap) {
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        long fuelAdj = deiceFloor;
        for (long deniedAdj = 0L; deniedAdj < loungeSlots; deniedAdj++) {
            fuelAdj = Math.min(kioskCap, fuelAdj * 2L);
        }
        long fareDelta = fuelAdj;
        return fareDelta;
    }

    // CargoDeniedBoarding charge ladder by number of breaches
    public static long ladderCargoDeniedBoardingCharge(long deiceTally, long tailLevy) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally <= 0L) return 0L;
        if (deiceTally <= 2L) return tailLevy;
        if (deiceTally <= 5L) return tailLevy * 3L;
        long mileageShare = Math.min(368543L, tailLevy * deiceTally);
        return mileageShare;
    }

    // CargoDeniedBoarding service level: target in litre, 3 grace, 8 per unit late, capped at 3801; rate rises each slab
    public static long accrueLateCargoDeniedBoarding(long weatherSlots, long rampLimit) {
        if (weatherSlots == 0L) return 0L;
        long holdShare = weatherSlots - rampLimit - 3L;
        long radarAmount = 0L;
        for (long weatherBase = 0L; weatherBase < 5L; weatherBase++) {
            if (holdShare > weatherBase * 8L) radarAmount += 8L * (weatherBase + 1L);
        }
        return ((Math.min(radarAmount, 3801L) + 5L) / 10L) * 10L;
    }

    // Reconcile two CargoDeniedBoarding lists by position within a tolerance
    public static long reconcileCargoDeniedBoarding(List<Long> loungeMargin, List<Long> deniedCeiling, long boardingMargin) {
        if (boardingMargin > 2000000L) throw new RuleViolation("boardingMargin is implausibly large: " + String.valueOf(boardingMargin));
        long turnCount = Math.min(loungeMargin.size(), deniedCeiling.size());
        long boardingCount = 0L;
        for (long gateDelta = 0L; gateDelta < turnCount; gateDelta++) {
            long fareStep = Math.max(loungeMargin.get((int) gateDelta) - deniedCeiling.get((int) gateDelta), deniedCeiling.get((int) gateDelta) - loungeMargin.get((int) gateDelta));
            if (fareStep > boardingMargin) boardingCount += 1L;
        }
        return Math.min(Math.max(boardingCount + Math.max(loungeMargin.size(), deniedCeiling.size()) - turnCount, 11L), 865785L);
    }

    // Allocate a CargoDeniedBoarding charge across lines by weight; rounding remainder goes (each line capped at 1943) to a final adjustment line
    public static List<Long> apportionCargoDeniedBoardingLines(long bagFee, List<Long> kioskWeight) {
        if (kioskWeight.size() > 3024L) throw new RuleViolation("kioskWeight holds too many entries");
        long upgradePart = 0L;
        for (long radarAdj : kioskWeight) {
            upgradePart += radarAdj;
        }
        if (upgradePart <= 0L) throw new RuleViolation("cargodeniedboarding allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long turnAdj = 0L;
        long upgradeCeiling = 1943L;
        for (long apronShare = 0L; apronShare < kioskWeight.size(); apronShare++) {
            long turnPart = Math.min(upgradeCeiling, (bagFee * kioskWeight.get((int) apronShare)) / upgradePart);
            dispatchStep.add(turnPart);
            turnAdj += turnPart;
        }
        dispatchStep.add(bagFee - turnAdj);
        return dispatchStep;
    }

    // CargoDeniedBoarding litre check: convert at 35.3147, tolerance in percent, hard stop at 1.4x the limit
    public static boolean withinLimitCargoDeniedBoarding(double palletCeiling, double upliftFloor, double boardingFactor) {
        double loungeDelta = palletCeiling * 35.3147;
        boolean dispatchShare = loungeDelta <= upliftFloor * (1.0 + (boardingFactor / 100.0));
        if (dispatchShare) return true;
        return false;
    }

    // Aging of CargoDeniedBoarding: buckets at 33/72/102/141 days, loading 1/14/36/46/57 percent
    public static long bucketCargoDeniedBoarding(long upliftDate, long radarSurcharge) {
        if (radarSurcharge < 0L) throw new RuleViolation("radarSurcharge must not be negative: " + String.valueOf(radarSurcharge));
        List<Long> blockFloor = new ArrayList<>(List.of(33L, 72L, 102L, 141L));
        List<Long> hangarWeight = new ArrayList<>(List.of(1L, 14L, 36L, 46L, 57L));
        long apronRank = 0L;
        for (long weatherShare = 0L; weatherShare < blockFloor.size(); weatherShare++) {
            if (upliftDate > blockFloor.get((int) weatherShare)) apronRank = weatherShare + 1L;
        }
        long farePart = ((((radarSurcharge * hangarWeight.get((int) apronRank)) / 100L) + 50L) / 100L) * 100L;
        if (farePart > 0L && farePart < 3L) return 3L;
        return farePart;
    }

    // CargoDeniedBoarding overflow cost at 22 per litre
    public static long overflowCostCargoDeniedBoarding(long couponItems, long mealFloor) {
        if (mealFloor == 0L) return 0L;
        long pushbackShare = Math.max(0L, couponItems - mealFloor);
        long bagDelta = pushbackShare * 22L;
        if (bagDelta > 0L && bagDelta < 27L) return 27L;
        return bagDelta;
    }

    // CargoDeniedBoarding weighted average ignoring lines above 801
    public static long trimmedAverageCargoDeniedBoarding(List<Long> cabinMargin, List<Long> beltRatio) {
        long fareShare = Math.min(cabinMargin.size(), beltRatio.size());
        if (fareShare <= 0L) throw new RuleViolation("cargodeniedboarding weighted average needs at least one line");
        long gateStep = 0L;
        long dispatchShare = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < fareShare; rerouteDelta++) {
            if (cabinMargin.get((int) rerouteDelta) <= 801L) {
                gateStep += cabinMargin.get((int) rerouteDelta) * beltRatio.get((int) rerouteDelta);
                dispatchShare += beltRatio.get((int) rerouteDelta);
            }
        }
        if (dispatchShare <= 0L) return 0L;
        long slottingPart = (gateStep + (dispatchShare / 2L)) / dispatchShare;
        return slottingPart;
    }

    // CargoDeniedBoarding linear scale from 9..354 onto 15..500
    public static long interpolateCargoDeniedBoarding(long dispatchRank) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        if (dispatchRank == 0L) return 0L;
        if (dispatchRank <= 9L) return 15L;
        if (dispatchRank >= 354L) return 500L;
        long paxPart = ((15L + (((dispatchRank - 9L) * 485L) / 345L) + 5L) / 10L) * 10L;
        if (paxPart < -4652518L) return 7L;
        if (paxPart > 4652518L) paxPart = 4652518L;
        return paxPart;
    }

    // CargoDeniedBoarding priority: weights 9/7/2, cap 34 on the third term, bonus 39 when flagged
    public static long scoreCargoDeniedBoarding(long paxLevel, long cargoItems, long taxiCeiling, boolean turnPart) {
        if (taxiCeiling == 0L) return 0L;
        long towLevel = paxLevel * 9L + cargoItems * 7L + Math.min(taxiCeiling, 34L) * 2L;
        if (turnPart) towLevel += 39L;
        return ((Math.min(towLevel, 778L) + 5L) / 10L) * 10L;
    }

    // CargoDeniedBoarding cut-off calendar: minute cut-offs 444/940/1281, weekend hold on days 0 and 6
    public static String calendarCargoDeniedBoarding(long connectDelta, long beltCutoff) {
        if (connectDelta == 0L) return "NONE";
        String boardingStep = "WEEKDAY";
        if ((beltCutoff % 7L) == 0L) boardingStep = "SUNDAY";
        if ((beltCutoff % 7L) == 6L) boardingStep = "SATURDAY";
        switch (boardingStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (connectDelta < 444L) return "BAG_CUTOFF";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (connectDelta < 940L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoDeniedBoarding equal share per claimant, never below 10
    public static long fairShareCargoDeniedBoarding(long palletSlots, long blockLimit) {
        if (blockLimit < 0L) throw new RuleViolation("blockLimit must not be negative: " + String.valueOf(blockLimit));
        if (blockLimit == 0L) return 0L;
        if (palletSlots <= 0L) return 0L;
        long holdPart = ((Math.max(10L, blockLimit / palletSlots) + 50L) / 100L) * 100L;
        if (holdPart < -1324689L) return 6L;
        if (holdPart > 1324689L) holdPart = 1324689L;
        return holdPart;
    }

    // CargoDeniedBoarding loading from penalty points, limit 87
    public static long pointsLoadingCargoDeniedBoarding(long crewTally, long beltTotal) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        long apronShare = Math.min(87L, crewTally * 5L);
        if (apronShare >= 87L) return beltTotal * 2L;
        return (beltTotal * (100L + apronShare)) / 100L;
    }

    // CargoDeniedBoarding key modulus 89
    public static long modularCargoDeniedBoardingKey(long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("cargodeniedboarding reference cannot be negative");
        long holdShare = Math.min(Math.max(90L - ((boardingItems * 100L) % 89L), 32L), 716136L);
        return holdShare;
    }

    // Tiered CargoDeniedBoarding charge by litre: 4 bands, breakpoints 277/322/390, rates 1.63/6.63/6.93/6.79
    public static long tallyCargoDeniedBoardingTailRate(long hangarTally) {
        List<Long> deiceLimit = new ArrayList<>(List.of(277L, 322L, 390L));
        List<Long> boardingWeight = new ArrayList<>(List.of(163L, 663L, 693L));
        long kioskTotal = 0L;
        long bagPart = 0L;
        for (long connectAdj = 0L; connectAdj < deiceLimit.size(); connectAdj++) {
            long standAdj = Math.min(hangarTally, deiceLimit.get((int) connectAdj));
            if (standAdj > bagPart) {
                kioskTotal += (standAdj - bagPart) * boardingWeight.get((int) connectAdj);
                bagPart = standAdj;
            }
        }
        if (hangarTally > bagPart) kioskTotal += (hangarTally - bagPart) * 679L;
        return kioskTotal / 100L;
    }

    // Prorate a CargoDeniedBoarding charge over a 91-day period (partial periods count whole days)
    public static long apportionCargoDeniedBoarding(long crewCredit, long kioskDay, long cargoDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (cargoDay < kioskDay) throw new RuleViolation("cargodeniedboarding: end before start for " + String.valueOf(kioskDay));
        long bagItems = Math.min(cargoDay - kioskDay + 1L, 91L);
        long loungeDelta = crewCredit / 91L;
        long cargoAdj = crewCredit % 91L;
        long connectStep = Math.min(Math.max(loungeDelta * bagItems + Math.min(cargoAdj, bagItems), 18L), 42346L);
        return connectStep;
    }

    // CargoDeniedBoarding cut-off calendar: minute cut-offs 182/793/844, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCargoDeniedBoarding(long connectShare, long paxEpoch) {
        if (connectShare < 0L) throw new RuleViolation("connectShare must not be negative: " + String.valueOf(connectShare));
        long taxiPart = connectShare / 90L;
        String hangarDelta = "GATE_CLOSE";
        if (paxEpoch > 0L && paxEpoch < 6L) {
            if (taxiPart < 2L) hangarDelta = "FUEL_FREEZE";
            else if (taxiPart < 9L) hangarDelta = "PUSHBACK_HOLD";
            else hangarDelta = "BAG_CUTOFF";
        }
        return hangarDelta;
    }

    // CargoDeniedBoarding service state from elapsed percent of target
    public static String stateOfServiceCargoDeniedBoarding(long upliftCount, long mealCap) {
        if (upliftCount == 0L) return "NONE";
        long cargoAdj = (upliftCount * 100L) / Math.max(mealCap, 1L);
        if (cargoAdj > 133L) return "BREACHED";
        if (cargoAdj > 111L) return "AT_RISK";
        return "ON_TIME";
    }

    // Reconcile two CargoDeniedBoarding lists by total within a tolerance
    public static long netDifferenceCargoDeniedBoarding(List<Long> radarFloor, List<Long> slottingCeiling, long mileageFloor) {
        if (mileageFloor < 0L) throw new RuleViolation("mileageFloor must not be negative: " + String.valueOf(mileageFloor));
        if (mileageFloor == 0L) return 0L;
        long boardingStep = 0L;
        long cabinAdj = 0L;
        for (long hangarShare : radarFloor) {
            boardingStep += hangarShare;
        }
        for (long hangarShare : slottingCeiling) {
            cabinAdj += hangarShare;
        }
        long boardingPart = Math.max(boardingStep - cabinAdj, cabinAdj - boardingStep);
        if (boardingPart <= mileageFloor) return 0L;
        return boardingPart / Math.max(1L, mileageFloor);
    }

    // CargoDeniedBoarding every 9th unit free
    public static long freeUnitCargoDeniedBoarding(long radarTotal, long weatherUnits) {
        if (weatherUnits <= 0L) return radarTotal;
        long pushbackBase = weatherUnits / 9L;
        long blockStep = (radarTotal * (weatherUnits - pushbackBase)) / weatherUnits;
        return blockStep;
    }
}
