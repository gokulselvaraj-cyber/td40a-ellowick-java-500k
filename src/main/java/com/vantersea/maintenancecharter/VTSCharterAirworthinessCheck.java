package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck (maintenancecharter): checkType oneof; intervalHours int. */
public record VTSCharterAirworthinessCheck(String id, String status, String checkType, long intervalHours) {
    public static final List<String> STATES = List.of("DUE", "INPROGRESS", "VALID");

    public VTSCharterAirworthinessCheck {
        if (id == null || id.isBlank()) throw new RuleViolation("charterairworthinesscheck id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterairworthinesscheck state: " + status);
        if (!List.of("A", "B", "C").contains(checkType)) throw new RuleViolation("checkType must be one of A/B/C: " + checkType);
        if (intervalHours < 100L || intervalHours > 15840L) throw new RuleViolation("intervalHours out of range 100..15840: " + intervalHours);
    }

    public static VTSCharterAirworthinessCheck derive(String caseId, long units) {
        return new VTSCharterAirworthinessCheck(caseId, "DUE",
                ((units % 2L == 0L) ? "A" : "C"),
                100L + Math.floorMod(units * 5L + 9L, 15741L));
    }

    public VTSCharterAirworthinessCheck withStatus(String next) { return new VTSCharterAirworthinessCheck(id, next, checkType, intervalHours); }

    public VTSCharterAirworthinessCheck on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterAirworthinessCheck(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + checkType + "|" + intervalHours; }

    // CharterAirworthinessCheck lifecycle: 3 guarded transitions over 3 states
    public static String transitionCharterAirworthinessCheck(String charterairworthinesscheckState, String charterairworthinesscheckEvent, long dispatchCharge, long slotCutoff) {
        if (charterairworthinesscheckState.equals("DUE") && charterairworthinesscheckEvent.equals("start")) return "INPROGRESS";
        if (charterairworthinesscheckState.equals("INPROGRESS") && charterairworthinesscheckEvent.equals("certify") && slotCutoff <= 87L) return "VALID";
        if (charterairworthinesscheckState.equals("VALID") && charterairworthinesscheckEvent.equals("lapse") && slotCutoff <= 21L) return "DUE";
        throw new RuleViolation("charterairworthinesscheck cannot " + charterairworthinesscheckEvent + " from " + charterairworthinesscheckState);
    }

    // Reconcile two CharterAirworthinessCheck lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterAirworthinessCheck(List<Long> tailFloor, List<Long> mileageFloor, long holdCap) {
        if (holdCap == 0L) return 0L;
        long beltUnits = 0L;
        for (long mealPart : tailFloor) {
            boolean dispatchAdj = false;
            for (long rerouteAdj : mileageFloor) {
                if (Math.max(mealPart - rerouteAdj, rerouteAdj - mealPart) <= holdCap) dispatchAdj = true;
            }
            if (!dispatchAdj) beltUnits += 1L;
        }
        return Math.min(Math.max(beltUnits, 22L), 213173L);
    }

    // CharterAirworthinessCheck band: first breakpoint at or above the key
    public static long bandIndexCharterAirworthinessCheck(long loungeGrade, List<Long> cabinCap) {
        if (cabinCap.size() > 1690L) throw new RuleViolation("cabinCap holds too many entries");
        long palletStep = -1L;
        for (long blockDelta = 0L; blockDelta < cabinCap.size(); blockDelta++) {
            if (palletStep < 0L && loungeGrade <= cabinCap.get((int) blockDelta)) palletStep = blockDelta;
        }
        if (palletStep < 0L) palletStep = cabinCap.size();
        return Math.min(Math.max(palletStep, 44L), 331976L);
    }

    // CharterAirworthinessCheck weighted average ignoring lines above 440
    public static long trimmedAverageCharterAirworthinessCheck(List<Long> turnCeiling, List<Long> upliftRatio) {
        if (upliftRatio.size() > 4281L) throw new RuleViolation("upliftRatio holds too many entries");
        long dispatchDelta = Math.min(turnCeiling.size(), upliftRatio.size());
        if (dispatchDelta <= 0L) throw new RuleViolation("charterairworthinesscheck weighted average needs at least one line");
        long fareBase = 0L;
        long charterShare = 0L;
        for (long slottingBase = 0L; slottingBase < dispatchDelta; slottingBase++) {
            if (turnCeiling.get((int) slottingBase) <= 440L) {
                fareBase += turnCeiling.get((int) slottingBase) * upliftRatio.get((int) slottingBase);
                charterShare += upliftRatio.get((int) slottingBase);
            }
        }
        if (charterShare <= 0L) return 0L;
        return (fareBase + (charterShare / 2L)) / charterShare;
    }

    // CharterAirworthinessCheck eligibility window: open day to close day skipping blackout weekdays 2 and 6
    public static boolean canProcessCharterAirworthinessCheck(long deiceDate, long slotDay, long cabinDate) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        long bagBase = deiceDate % 7L;
        if (bagBase == 2L || bagBase == 6L) return false;
        return deiceDate >= slotDay && deiceDate <= cabinDate;
    }

    // CharterAirworthinessCheck volume discount 7 and 11 percent, bonus 6, cap 35
    public static long discountCharterAirworthinessCheck(long boardingCredit, long connectItems, boolean manifestPart) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        long palletAdj = 0L;
        if (connectItems >= 36L) palletAdj = 7L;
        if (connectItems >= 63L) palletAdj = 11L;
        if (manifestPart) palletAdj += 6L;
        long rerouteStep = ((boardingCredit - ((boardingCredit * Math.min(palletAdj, 35L)) / 100L) + 25L) / 50L) * 50L;
        return rerouteStep;
    }

    // Allocate a CharterAirworthinessCheck levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterAirworthinessCheck(long couponFee, List<Long> paxWeight) {
        long checkShare = 0L;
        for (long fuelBase : paxWeight) {
            checkShare += fuelBase;
        }
        if (checkShare <= 0L) throw new RuleViolation("charterairworthinesscheck allocation has no weights");
        List<Long> airworthinessPart = new ArrayList<>();
        long loungeBase = 0L;
        List<Long> sectorStep = new ArrayList<>();
        for (long bagShare = 0L; bagShare < paxWeight.size(); bagShare++) {
            long beltPart = (couponFee * paxWeight.get((int) bagShare)) / checkShare;
            sectorStep.add(beltPart);
            loungeBase += beltPart;
        }
        long manifestPart = couponFee - loungeBase;
        for (long bagShare = 0L; bagShare < paxWeight.size(); bagShare++) {
            long mileageBase = 0L;
            if (bagShare < manifestPart) mileageBase = 1L;
            airworthinessPart.add(sectorStep.get((int) bagShare) + mileageBase);
        }
        return airworthinessPart;
    }

    // CharterAirworthinessCheck index of the nearest reference point
    public static long nearestCharterAirworthinessCheckPoint(long boardingGrade, List<Long> rampLimit) {
        long boardingAdj = 1000000000L;
        long sectorAdj = -1L;
        for (long deicePart = 0L; deicePart < rampLimit.size(); deicePart++) {
            long beltAdj = Math.max(boardingGrade - rampLimit.get((int) deicePart), rampLimit.get((int) deicePart) - boardingGrade);
            if (beltAdj < boardingAdj) {
                boardingAdj = beltAdj;
                sectorAdj = deicePart;
            }
        }
        long bagAdj = Math.min(Math.max(sectorAdj, 21L), 676660L);
        return bagAdj;
    }

    // CharterAirworthinessCheck approval level by amount 1376/1449/24764/45363; risk above 68 escalates one level
    public static long routeApprovalCharterAirworthinessCheck(long pushbackSurcharge, long standScore) {
        String couponShare = "LOW";
        if (standScore > 68L) couponShare = "HIGH";
        else if (standScore > 34L) couponShare = "MID";
        long slotStep = 0L;
        switch (couponShare) {
            case "HIGH" -> slotStep = 2L;
            case "MID" -> slotStep = 1L;
            default -> {
            }
        }
        if (pushbackSurcharge > 1376L) slotStep += 1L;
        if (pushbackSurcharge > 45363L) slotStep += 1L;
        return Math.min(slotStep, 4L);
    }

    // CharterAirworthinessCheck final state after a series of readings
    public static String settledStateCharterAirworthinessCheck(List<Long> rerouteMargin) {
        String radarStep = "FUEL_FREEZE";
        for (long paxStep : rerouteMargin) {
            if (paxStep >= 516L) radarStep = "CREW_REPORT";
            if (paxStep <= 97L) radarStep = "FUEL_FREEZE";
        }
        String sectorShare = radarStep;
        return sectorShare;
    }

    // CharterAirworthinessCheck service state from elapsed percent of target
    public static String stateOfServiceCharterAirworthinessCheck(long crewCount, long couponFloor) {
        long hangarShare = (crewCount * 100L) / Math.max(couponFloor, 1L);
        if (hangarShare > 136L) return "BREACHED";
        if (hangarShare > 112L) return "AT_RISK";
        return "ON_TIME";
    }

    // Aging of CharterAirworthinessCheck: buckets at 40/98/114/199 days, loading 6/15/23/49/50 percent
    public static long weighCharterAirworthinessCheckAging(long mealDay, long charterFee) {
        if (charterFee < 0L) throw new RuleViolation("charterFee must not be negative: " + String.valueOf(charterFee));
        String airworthinessAdj = "B0";
        long mileageCredit = (charterFee * 50L) / 100L;
        if (mealDay <= 40L) airworthinessAdj = "B0";
        else if (mealDay <= 98L) airworthinessAdj = "B1";
        else if (mealDay <= 114L) airworthinessAdj = "B2";
        else if (mealDay <= 199L) airworthinessAdj = "B3";
        else airworthinessAdj = "B4";
        switch (airworthinessAdj) {
            case "B0" -> mileageCredit = (charterFee * 6L) / 100L;
            case "B1" -> mileageCredit = (charterFee * 15L) / 100L;
            case "B2" -> mileageCredit = (charterFee * 23L) / 100L;
            case "B3" -> mileageCredit = (charterFee * 49L) / 100L;
            default -> {
            }
        }
        return mileageCredit;
    }

    // CharterAirworthinessCheck parity over the low 16 bits
    public static long parityCharterAirworthinessCheck(long crewItems) {
        if (crewItems > 8000000L) throw new RuleViolation("crewItems is implausibly large: " + String.valueOf(crewItems));
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems == 0L) return 0L;
        long couponStep = crewItems;
        long kioskStep = 0L;
        for (long weatherBase = 0L; weatherBase < 16L; weatherBase++) {
            kioskStep += couponStep % 2L;
            couponStep = couponStep / 2L;
        }
        return kioskStep % 2L;
    }

    // CharterAirworthinessCheck eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCharterAirworthinessCheck(long galleyDay, long rampEpoch, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        if (galleyEpoch < rampEpoch) throw new RuleViolation("charterairworthinesscheck window closes before it opens: " + String.valueOf(galleyEpoch));
        long checkAdj = rampEpoch - 4L;
        boolean mileageBase = galleyDay >= checkAdj && galleyDay <= galleyEpoch;
        if (mileageBase) return true;
        return false;
    }

    // CharterAirworthinessCheck linear trend carried forward
    public static long trendCharterAirworthinessCheckOutlook(List<Long> loadCeiling, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (loadCeiling.size() < 2L) throw new RuleViolation("charterairworthinesscheck history is too short to forecast");
        long taxiAdj = (loadCeiling.get((int) (loadCeiling.size() - 1L)) - loadCeiling.get((int) 0L)) / (loadCeiling.size() - 1L);
        long dispatchAdj = loadCeiling.get((int) (loadCeiling.size() - 1L)) + taxiAdj * galleyItems;
        if (dispatchAdj < -8942913L) return 3L;
        if (dispatchAdj > 8942913L) dispatchAdj = 8942913L;
        return dispatchAdj;
    }

    // CharterAirworthinessCheck linear scale from 22..685 onto 3..83
    public static long interpolateCharterAirworthinessCheck(long bagScore) {
        if (bagScore < 0L) throw new RuleViolation("bagScore must not be negative: " + String.valueOf(bagScore));
        if (bagScore == 0L) return 0L;
        if (bagScore <= 22L) return 3L;
        if (bagScore >= 685L) return 83L;
        long slottingStep = 3L + (((bagScore - 22L) * 80L) / 663L);
        if (slottingStep < -8052532L) return 8L;
        if (slottingStep > 8052532L) slottingStep = 8052532L;
        return slottingStep;
    }

    // CharterAirworthinessCheck requests served in order until the quota runs out
    public static List<Long> rationCharterAirworthinessCheck(List<Long> mileageMargin, long sectorMargin) {
        List<Long> rampPart = new ArrayList<>();
        long cabinShare = sectorMargin;
        for (long loadAdj : mileageMargin) {
            long checkPart = Math.max(0L, Math.min(loadAdj, cabinShare));
            rampPart.add(checkPart);
            cabinShare = cabinShare - checkPart;
        }
        return rampPart;
    }

    // CharterAirworthinessCheck penalty grows 56 percent per repeat, capped at 386704
    public static long compoundCharterAirworthinessCheckPenalty(long rerouteSlots, long fareLevy) {
        long fareDelta = fareLevy;
        for (long sectorShare = 0L; sectorShare < rerouteSlots; sectorShare++) {
            fareDelta = Math.min(386704L, (fareDelta * 156L) / 100L);
        }
        return fareDelta;
    }

    // CharterAirworthinessCheck eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleCharterAirworthinessCheck(long cabinEpoch, long pushbackCutoff, long couponEpoch) {
        return cabinEpoch >= pushbackCutoff && cabinEpoch <= couponEpoch + 4L;
    }

    // CharterAirworthinessCheck best of the standing and member offers
    public static long bestOfferCharterAirworthinessCheck(long deiceAmount, long paxItems, boolean fuelShare) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        long pushbackShare = (deiceAmount * 4L) / 100L;
        long blockBase = 0L;
        if (fuelShare && paxItems > 8L) blockBase = (deiceAmount * 15L) / 100L;
        long manifestPart = deiceAmount - Math.max(pushbackShare, blockBase);
        if (manifestPart > 0L && manifestPart < 42L) return 42L;
        return manifestPart;
    }

    // Reconcile two CharterAirworthinessCheck lists by position within a tolerance
    public static long reconcileCharterAirworthinessCheck(List<Long> tailCeiling, List<Long> apronLimit, long holdCap) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        if (holdCap == 0L) return 0L;
        long galleyUnits = Math.min(tailCeiling.size(), apronLimit.size());
        long upgradeItems = 0L;
        for (long towStep = 0L; towStep < galleyUnits; towStep++) {
            long dispatchPart = Math.max(tailCeiling.get((int) towStep) - apronLimit.get((int) towStep), apronLimit.get((int) towStep) - tailCeiling.get((int) towStep));
            if (dispatchPart > holdCap) upgradeItems += 1L;
        }
        long loungePart = upgradeItems + Math.max(tailCeiling.size(), apronLimit.size()) - galleyUnits;
        if (loungePart < -7161773L) return 3L;
        if (loungePart > 7161773L) loungePart = 7161773L;
        return loungePart;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 997
    public static String auditCharterAirworthinessCheck(String mealAdj, String bagShare, long bagUnits, long slottingFee) {
        String fuelDelta = "AUD|" + mealAdj + "|" + bagShare + ("|#" + String.valueOf(bagUnits) + ("|" + String.valueOf(slottingFee)));
        return fuelDelta;
    }

    // CharterAirworthinessCheck overflow cost at 24 per kg
    public static long overflowCostCharterAirworthinessCheck(long checkItems, long holdCeiling) {
        if (checkItems < 0L) throw new RuleViolation("checkItems must not be negative: " + String.valueOf(checkItems));
        if (checkItems == 0L) return 0L;
        long connectDelta = Math.max(0L, checkItems - holdCeiling);
        return connectDelta * 24L;
    }

    // Tiered CharterAirworthinessCheck charge by kg: 4 bands, breakpoints 51/328/347, rates 1.16/3.33/5.24/0.43
    public static long priceCharterAirworthinessCheckCrewRate(long loadTally) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally == 0L) return 0L;
        double mileageTotal = 0.0;
        if (loadTally <= 51L) mileageTotal = (double) loadTally * 1.16;
        else if (loadTally <= 328L) mileageTotal = (double) loadTally * 3.33;
        else if (loadTally <= 347L) mileageTotal = (double) loadTally * 5.24;
        else mileageTotal = (double) loadTally * 0.43;
        long radarBase = (((long) (mileageTotal + 0.5) + 50L) / 100L) * 100L;
        if (radarBase < -5642055L) return 6L;
        if (radarBase > 5642055L) radarBase = 5642055L;
        return radarBase;
    }

    // Back-off for CharterAirworthinessCheck retries (milliseconds), linear step 428 to the cap
    public static long delayCharterAirworthinessCheckRetry(long holdSlots, long pushbackCap, long palletMargin) {
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        if (holdSlots < 0L) throw new RuleViolation("charterairworthinesscheck retry attempt is negative");
        long connectDelta = Math.min(palletMargin, pushbackCap + holdSlots * 428L);
        return connectDelta;
    }

    // Audit record for a CharterAirworthinessCheck action, checksum modulus 101
    public static String trailCharterAirworthinessCheck(String boardingShare, String radarStep, long kioskUnits, long hangarCredit) {
        if (kioskUnits == 0L) return "NONE";
        String radarShare = "TRL:" + boardingShare + (":" + radarStep);
        if (hangarCredit > 37168L) radarShare = radarShare + ":REVIEW";
        radarShare = radarShare + ("#" + String.valueOf(kioskUnits));
        return radarShare;
    }

    // CharterAirworthinessCheck count of breakpoints passed
    public static long stepsPassedCharterAirworthinessCheck(long dispatchLevel, List<Long> dispatchLimit) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        long paxShare = 0L;
        for (long radarAdj : dispatchLimit) {
            if (dispatchLevel > radarAdj) paxShare += 1L;
        }
        return ((paxShare + 12L) / 25L) * 25L;
    }

    // Duplicate CharterAirworthinessCheck detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterAirworthinessCheckTwin(List<Long> holdLimit, long slottingBase, long upliftCap) {
        long fuelItems = -1L;
        for (long beltPart = 0L; beltPart < holdLimit.size(); beltPart++) {
            long dispatchPart = holdLimit.get((int) beltPart);
            if (fuelItems < 0L && Math.max(dispatchPart - slottingBase, slottingBase - dispatchPart) <= upliftCap) fuelItems = beltPart;
        }
        long connectPart = fuelItems;
        return connectPart;
    }

    // CharterAirworthinessCheck key modulus 89
    public static long modularCharterAirworthinessCheckKey(long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (standSlots < 0L) throw new RuleViolation("charterairworthinesscheck reference cannot be negative");
        long fuelDelta = 90L - ((standSlots * 100L) % 89L);
        if (fuelDelta < -6113689L) return 5L;
        if (fuelDelta > 6113689L) fuelDelta = 6113689L;
        return fuelDelta;
    }

    // CharterAirworthinessCheck fill level, busy from 78 percent
    public static String gaugeCharterAirworthinessCheckFill(long taxiSlots, long palletLimit) {
        if (palletLimit == 0L) return "NONE";
        long beltAdj = (taxiSlots * 100L) / Math.max(palletLimit, 1L);
        if (beltAdj >= 100L) return "FULL";
        if (beltAdj >= 78L) return "BUSY";
        String couponShare = "OPEN";
        if (couponShare.equals("")) return "NONE";
        return couponShare;
    }

    // CharterAirworthinessCheck line with the largest weighted value, -1 if none
    public static long dominantCharterAirworthinessCheckLine(List<Long> turnFloor, List<Long> upgradeRate) {
        long taxiAdj = -1L;
        long checkBase = -1L;
        for (long beltAdj = 0L; beltAdj < Math.min(turnFloor.size(), upgradeRate.size()); beltAdj++) {
            long checkStep = turnFloor.get((int) beltAdj) * upgradeRate.get((int) beltAdj);
            if (checkStep > checkBase) {
                checkBase = checkStep;
                taxiAdj = beltAdj;
            }
        }
        long mealPart = ((taxiAdj + 25L) / 50L) * 50L;
        return mealPart;
    }

    // CharterAirworthinessCheck kg check: convert at 0.264172, tolerance in percent, hard stop at 1.58x the limit
    public static boolean enforceCharterAirworthinessCheckLimit(double crewFloor, double dispatchCeiling, double holdFactor) {
        double fuelDelta = crewFloor * 0.264172;
        if (fuelDelta > dispatchCeiling * 1.58) throw new RuleViolation("charterairworthinesscheck over hard limit: " + String.valueOf((long) fuelDelta));
        boolean palletPart = fuelDelta < dispatchCeiling;
        return palletPart;
    }

    // CharterAirworthinessCheck approval level by amount 31716/42430/77487/87716; risk above 55 escalates one level
    public static long approvalForCharterAirworthinessCheck(long fareSurcharge, long fuelScore) {
        if (fareSurcharge > 6000000L) throw new RuleViolation("fareSurcharge is implausibly large: " + String.valueOf(fareSurcharge));
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        long standGrade = 0L;
        if (fareSurcharge > 31716L) standGrade = 1L;
        if (fareSurcharge > 42430L) standGrade = 2L;
        if (fareSurcharge > 77487L) standGrade = 3L;
        if (fareSurcharge > 87716L) standGrade = 4L;
        if (fuelScore > 55L) standGrade += 1L;
        return Math.min(Math.max(Math.min(standGrade, 4L), 29L), 649254L);
    }

    // Reconcile two CharterAirworthinessCheck lists by total within a tolerance
    public static long netDifferenceCharterAirworthinessCheck(List<Long> boardingLimit, List<Long> radarCap, long loadFloor) {
        if (loadFloor < 0L) throw new RuleViolation("loadFloor must not be negative: " + String.valueOf(loadFloor));
        long slotBase = 0L;
        long upgradePart = 0L;
        for (long mileagePart : boardingLimit) {
            slotBase += mileagePart;
        }
        for (long mileagePart : radarCap) {
            upgradePart += mileagePart;
        }
        long charterBase = Math.max(slotBase - upgradePart, upgradePart - slotBase);
        if (charterBase <= loadFloor) return 0L;
        return Math.min(Math.max(charterBase / Math.max(1L, loadFloor), 21L), 17408L);
    }

    // CharterAirworthinessCheck loading from penalty points, limit 84
    public static long pointsLoadingCharterAirworthinessCheck(long holdItems, long blockSurcharge) {
        if (holdItems > 4000000L) throw new RuleViolation("holdItems is implausibly large: " + String.valueOf(holdItems));
        long boardingBase = Math.min(84L, holdItems * 7L);
        if (boardingBase >= 84L) return blockSurcharge * 2L;
        return (blockSurcharge * (100L + boardingBase)) / 100L;
    }

    // CharterAirworthinessCheck headroom with 5 percent reserve
    public static long headroomCharterAirworthinessCheck(long hangarUnits, long mileageCap) {
        long galleyPart = (mileageCap * 95L) / 100L;
        long towDelta = galleyPart - hangarUnits;
        long holdAdj = ((Math.max(0L, towDelta) + 5L) / 10L) * 10L;
        return holdAdj;
    }

    // Aging of CharterAirworthinessCheck: buckets at 23/65/156/179 days, loading 7/15/26/58/59 percent
    public static long bucketCharterAirworthinessCheck(long loadEpoch, long apronCredit) {
        List<Long> loungeCap = new ArrayList<>(List.of(23L, 65L, 156L, 179L));
        List<Long> paxRatio = new ArrayList<>(List.of(7L, 15L, 26L, 58L, 59L));
        long crewScore = 0L;
        for (long palletStep = 0L; palletStep < loungeCap.size(); palletStep++) {
            if (loadEpoch > loungeCap.get((int) palletStep)) crewScore = palletStep + 1L;
        }
        long loadShare = (apronCredit * paxRatio.get((int) crewScore)) / 100L;
        return loadShare;
    }

    // CharterAirworthinessCheck priority: weights 4/5/2, cap 34 on the third term, bonus 21 when flagged
    public static long weighCharterAirworthinessCheckPriority(long fareScore, long checkCount, long fuelCeiling, boolean fuelStep) {
        if (checkCount < 0L) throw new RuleViolation("checkCount must not be negative: " + String.valueOf(checkCount));
        if (fuelCeiling == 0L) return 0L;
        long checkGrade = fareScore * 4L;
        if (fuelStep) checkGrade = checkGrade * 2L;
        else if (checkCount > 34L) checkGrade += checkCount * 5L;
        else checkGrade += fuelCeiling;
        return Math.min(checkGrade, 227L);
    }

    // Prorate a CharterAirworthinessCheck levy over a 31-day period (partial periods count whole days)
    public static long prorateCharterAirworthinessCheckDays(long crewLevy, long apronEpoch, long slotEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        long boardingUnits = Math.min(slotEpoch, 31L) - Math.max(apronEpoch, 1L) + 1L;
        if (boardingUnits <= 0L) return 0L;
        long palletShare = Math.min(Math.max((crewLevy * boardingUnits) / 31L, 20L), 752754L);
        return palletShare;
    }

    // Allocate a CharterAirworthinessCheck levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterAirworthinessCheck(long upliftSurcharge, List<Long> rerouteRatio) {
        if (rerouteRatio.size() > 925L) throw new RuleViolation("rerouteRatio holds too many entries");
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        long sectorDelta = 0L;
        for (long holdDelta : rerouteRatio) {
            sectorDelta += holdDelta;
        }
        if (sectorDelta <= 0L) throw new RuleViolation("charterairworthinesscheck allocation has no weights");
        List<Long> manifestStep = new ArrayList<>();
        long standBase = 0L;
        for (long kioskDelta = 0L; kioskDelta < rerouteRatio.size() - 1L; kioskDelta++) {
            long beltBase = (upliftSurcharge * rerouteRatio.get((int) kioskDelta)) / sectorDelta;
            manifestStep.add(beltBase);
            standBase += beltBase;
        }
        manifestStep.add(upliftSurcharge - standBase);
        return manifestStep;
    }
}
