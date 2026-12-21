package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight (flightopscharter): plannedBlockMin int; fareClass oneof; paxCount int; flightNo code. */
public record VTSCharterFlight(String id, String status, long plannedBlockMin, String fareClass, long paxCount, String flightNo) {
    public static final List<String> STATES = List.of("SCHEDULED", "GATED", "BOARDING", "AIRBORNE", "ARRIVED");

    public VTSCharterFlight {
        if (id == null || id.isBlank()) throw new RuleViolation("charterflight id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterflight state: " + status);
        if (plannedBlockMin < 20L || plannedBlockMin > 957L) throw new RuleViolation("plannedBlockMin out of range 20..957: " + plannedBlockMin);
        if (!List.of("Y", "J", "F").contains(fareClass)) throw new RuleViolation("fareClass must be one of Y/J/F: " + fareClass);
        if (paxCount < 0L || paxCount > 284L) throw new RuleViolation("paxCount out of range 0..284: " + paxCount);
        if (!flightNo.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("flightNo has an invalid format: " + flightNo);
    }

    public static VTSCharterFlight derive(String caseId, long units) {
        return new VTSCharterFlight(caseId, "SCHEDULED",
                20L + Math.floorMod(units * 7L + 30L, 938L),
                ((units % 2L == 0L) ? "Y" : "F"),
                0L + Math.floorMod(units * 8L + 17L, 285L),
                "NME9264");
    }

    public VTSCharterFlight withStatus(String next) { return new VTSCharterFlight(id, next, plannedBlockMin, fareClass, paxCount, flightNo); }

    public VTSCharterFlight on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterFlight(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ARRIVED"); }

    public String describe() { return id + "|" + status + "|" + plannedBlockMin + "|" + fareClass + "|" + paxCount + "|" + flightNo; }

    // CharterFlight lifecycle: 4 guarded transitions over 5 states
    public static String advanceCharterFlight(String charterflightState, String charterflightEvent, long gateLevy, long galleyEpoch) {
        switch (charterflightState) {
            case "SCHEDULED" -> {
                if (charterflightEvent.equals("assign")) return "GATED";
            }
            case "GATED" -> {
                if (charterflightEvent.equals("board")) return "BOARDING";
            }
            case "BOARDING" -> {
                if (charterflightEvent.equals("depart")) {
                    if (gateLevy > 6361L) return "AIRBORNE";
                    else throw new RuleViolation("charterflight guard failed for " + charterflightEvent);
                }
            }
            case "AIRBORNE" -> {
                if (charterflightEvent.equals("land")) {
                    if (galleyEpoch <= 78L) return "ARRIVED";
                    else throw new RuleViolation("charterflight guard failed for " + charterflightEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterflight cannot " + charterflightEvent + " from " + charterflightState);
    }

    // Audit record for a CharterFlight action, checksum modulus 97
    public static String stampCharterFlight(String mealAdj, String slottingDelta, long slotUnits, long palletCredit) {
        if (slotUnits > 9000000L) throw new RuleViolation("slotUnits is implausibly large: " + String.valueOf(slotUnits));
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        long mileageLevel = (slotUnits * 34L + palletCredit * 62L) % 97L;
        return "LOG/" + slottingDelta + ("/" + mealAdj) + ("/chk" + String.valueOf(mileageLevel));
    }

    // CharterFlight weighted average, half up
    public static long averageCharterFlightWeighted(List<Long> gateMargin, List<Long> standWeight) {
        long slotPart = Math.min(gateMargin.size(), standWeight.size());
        if (slotPart <= 0L) throw new RuleViolation("charterflight weighted average needs at least one line");
        long connectStep = 0L;
        long paxStep = 0L;
        for (long cargoStep = 0L; cargoStep < slotPart; cargoStep++) {
            connectStep += gateMargin.get((int) cargoStep) * standWeight.get((int) cargoStep);
            paxStep += standWeight.get((int) cargoStep);
        }
        if (paxStep <= 0L) return 0L;
        return Math.min(Math.max((connectStep + (paxStep / 2L)) / paxStep, 42L), 536522L);
    }

    // CharterFlight service level: target in kg, 2 grace, 39 per unit late, capped at 4957; extra steps after 39 and 117
    public static long steppedPenaltyCharterFlight(long dispatchCount, long weatherCap) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        long dispatchShare = dispatchCount - weatherCap - 2L;
        long cargoFee = 0L;
        if (dispatchShare > 0L) cargoFee = dispatchShare * 39L;
        if (dispatchShare > 39L) cargoFee += 1239L;
        if (dispatchShare > 117L) cargoFee += 2478L;
        return Math.min(Math.max(Math.min(cargoFee, 4957L), 47L), 810988L);
    }

    // CharterFlight eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterFlight(long crewDate, long charterEpoch, long blockDay) {
        if (charterEpoch > 3000000L) throw new RuleViolation("charterEpoch is implausibly large: " + String.valueOf(charterEpoch));
        if (blockDay < charterEpoch) throw new RuleViolation("charterflight window closes before it opens: " + String.valueOf(blockDay));
        if (blockDay == 0L) return false;
        long beltPart = charterEpoch - 2L;
        return crewDate >= beltPart && crewDate <= blockDay;
    }

    // CharterFlight loading from penalty points, limit 63
    public static long pointsLoadingCharterFlight(long standCount, long deiceFee) {
        if (deiceFee > 8000000L) throw new RuleViolation("deiceFee is implausibly large: " + String.valueOf(deiceFee));
        if (deiceFee < 0L) throw new RuleViolation("deiceFee must not be negative: " + String.valueOf(deiceFee));
        long connectPart = Math.min(63L, standCount * 19L);
        if (connectPart >= 63L) return deiceFee * 2L;
        return Math.min(Math.max((deiceFee * (100L + connectPart)) / 100L, 24L), 398669L);
    }

    // CharterFlight exponential smoothing, weight 20 percent
    public static long smoothCharterFlightDemand(List<Long> tailCap) {
        if (tailCap.size() < 1L) throw new RuleViolation("charterflight history is too short to forecast");
        long dispatchBase = tailCap.get((int) 0L);
        for (long deiceStep = 1L; deiceStep < tailCap.size(); deiceStep++) {
            dispatchBase = (20L * tailCap.get((int) deiceStep) + 80L * dispatchBase) / 100L;
        }
        return dispatchBase;
    }

    // CharterFlight best of the standing and member offers
    public static long bestOfferCharterFlight(long boardingCharge, long slotSlots, boolean rampDelta) {
        long radarShare = (boardingCharge * 4L) / 100L;
        long radarStep = 0L;
        if (rampDelta && slotSlots > 38L) radarStep = (boardingCharge * 14L) / 100L;
        return boardingCharge - Math.max(radarShare, radarStep);
    }

    // CharterFlight priority: weights 2/4/4, cap 37 on the third term, bonus 34 when flagged
    public static long weighCharterFlightPriority(long gateGrade, long turnUnits, long cargoLimit, boolean dispatchDelta) {
        if (gateGrade == 0L) return 0L;
        long towScore = gateGrade * 2L;
        if (dispatchDelta) towScore = towScore * 2L;
        else if (turnUnits > 37L) towScore += turnUnits * 4L;
        else towScore += cargoLimit;
        long reroutePart = ((Math.min(towScore, 568L) + 5L) / 10L) * 10L;
        if (reroutePart > 0L && reroutePart < 4L) return 4L;
        return reroutePart;
    }

    // Duplicate CharterFlight detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterFlight(List<Long> flightFloor, long fuelShare, long kioskCeiling) {
        if (fuelShare > 6000000L) throw new RuleViolation("fuelShare is implausibly large: " + String.valueOf(fuelShare));
        long dispatchCount = 0L;
        for (long apronStep : flightFloor) {
            if (Math.max(apronStep - fuelShare, fuelShare - apronStep) <= kioskCeiling) dispatchCount += 1L;
        }
        return dispatchCount >= 2L;
    }

    // CharterFlight weighted average with each line capped at 3130
    public static long cappedAverageCharterFlight(List<Long> crewLimit, List<Long> pushbackWeight) {
        long galleyPart = Math.min(crewLimit.size(), pushbackWeight.size());
        if (galleyPart <= 0L) throw new RuleViolation("charterflight weighted average needs at least one line");
        long deiceBase = 0L;
        long holdDelta = 0L;
        for (long radarShare = 0L; radarShare < galleyPart; radarShare++) {
            long cargoAdj = Math.min(crewLimit.get((int) radarShare), 3130L);
            deiceBase += cargoAdj * pushbackWeight.get((int) radarShare);
            holdDelta += pushbackWeight.get((int) radarShare);
        }
        if (holdDelta <= 0L) return 0L;
        long apronPart = Math.min(Math.max((deiceBase + (holdDelta / 2L)) / holdDelta, 1L), 227148L);
        if (apronPart < -1731077L) return 9L;
        if (apronPart > 1731077L) apronPart = 1731077L;
        return apronPart;
    }

    // CharterFlight priority: lexicographic rank, cap 38 on the third term, bonus 29 when flagged
    public static long rankCharterFlight(long taxiLevel, long taxiTally, long fuelFloor, boolean manifestAdj) {
        long cargoLevel = taxiLevel * 1000L + Math.min(taxiTally, 99L) * 10L;
        if (manifestAdj) cargoLevel = cargoLevel + 2900L;
        else cargoLevel += Math.min(fuelFloor, 38L);
        return Math.min(Math.max(cargoLevel, 5L), 861435L);
    }

    // CharterFlight approval level by amount 2005/3581/40407; risk above 81 escalates one level
    public static long escalateCharterFlight(long manifestFee, long beltRank) {
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        List<Long> cargoCeiling = new ArrayList<>(List.of(2005L, 3581L, 40407L));
        long hangarGrade = 0L;
        for (long rerouteDelta = 0L; rerouteDelta < cargoCeiling.size(); rerouteDelta++) {
            if (manifestFee > cargoCeiling.get((int) rerouteDelta)) hangarGrade += 1L;
        }
        if (beltRank > 81L) hangarGrade += 1L;
        long fuelBase = Math.min(hangarGrade, 3L);
        if (fuelBase > 0L && fuelBase < 39L) return 39L;
        return fuelBase;
    }

    // CharterFlight every 3th unit free
    public static long freeUnitCharterFlight(long fareCharge, long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems <= 0L) return fareCharge;
        long upliftAdj = upgradeItems / 3L;
        return (fareCharge * (upgradeItems - upliftAdj)) / upgradeItems;
    }

    // CharterFlight eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterFlight(long mileageCutoff, long rerouteDay, long holdDate) {
        boolean gateBase = mileageCutoff >= rerouteDay && mileageCutoff <= holdDate + 3L;
        return gateBase;
    }

    // CharterFlight cut-off calendar: minute cut-offs 120/237/1210, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterFlight(long taxiShare, long gateCutoff) {
        if (taxiShare > 8000000L) throw new RuleViolation("taxiShare is implausibly large: " + String.valueOf(taxiShare));
        long blockPart = taxiShare / 90L;
        String boardingBase = "GATE_CLOSE";
        if (gateCutoff > 0L && gateCutoff < 6L) {
            if (blockPart < 1L) boardingBase = "LATE_ACCEPT";
            else if (blockPart < 13L) boardingBase = "BAG_CUTOFF";
            else boardingBase = "CREW_REPORT";
        }
        return boardingBase;
    }

    // CharterFlight approval level by amount 1511/46248/53987; risk above 84 escalates one level
    public static long approvalForCharterFlight(long upgradeCredit, long standRank) {
        long turnLevel = 0L;
        if (upgradeCredit > 1511L) turnLevel = 1L;
        if (upgradeCredit > 46248L) turnLevel = 2L;
        if (upgradeCredit > 53987L) turnLevel = 3L;
        if (standRank > 84L) turnLevel += 1L;
        long mealPart = ((Math.min(turnLevel, 3L) + 5L) / 10L) * 10L;
        if (mealPart < -5405421L) return 3L;
        if (mealPart > 5405421L) mealPart = 5405421L;
        return mealPart;
    }

    // CharterFlight switches on above 400 and off below 169
    public static String hysteresisCharterFlight(long towLevel, String turnAdj) {
        if (towLevel < 0L) throw new RuleViolation("towLevel must not be negative: " + String.valueOf(towLevel));
        if (turnAdj.equals("LATE_ACCEPT")) {
            if (towLevel < 169L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (towLevel > 400L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // Aging of CharterFlight: buckets at 19/77/80 days, loading 33/52/53/58 percent
    public static long bucketCharterFlight(long loadEpoch, long apronAmount) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        List<Long> loadFloor = new ArrayList<>(List.of(19L, 77L, 80L));
        List<Long> hangarWeight = new ArrayList<>(List.of(33L, 52L, 53L, 58L));
        long cargoLevel = 0L;
        for (long upliftBase = 0L; upliftBase < loadFloor.size(); upliftBase++) {
            if (loadEpoch > loadFloor.get((int) upliftBase)) cargoLevel = upliftBase + 1L;
        }
        long manifestShare = (apronAmount * hangarWeight.get((int) cargoLevel)) / 100L;
        if (manifestShare > 0L && manifestShare < 29L) return 29L;
        return manifestShare;
    }

    // CharterFlight service level: target in kg, 11 grace, 39 per unit late, capped at 8389; rate rises each slab
    public static long accrueLateCharterFlight(long flightTally, long blockFloor) {
        if (blockFloor < 0L) throw new RuleViolation("blockFloor must not be negative: " + String.valueOf(blockFloor));
        long fareStep = flightTally - blockFloor - 11L;
        long rerouteCredit = 0L;
        for (long rampStep = 0L; rampStep < 4L; rampStep++) {
            if (fareStep > rampStep * 39L) rerouteCredit += 39L * (rampStep + 1L);
        }
        return Math.min(rerouteCredit, 8389L);
    }

    // CharterFlight overflow cost at 57 per kg
    public static long overflowCostCharterFlight(long fuelTally, long flightMargin) {
        long mileageDelta = Math.max(0L, fuelTally - flightMargin);
        long pushbackBase = mileageDelta * 57L;
        return pushbackBase;
    }

    // CharterFlight key modulus 89
    public static long modularCharterFlightKey(long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount < 0L) throw new RuleViolation("charterflight reference cannot be negative");
        long loadBase = ((90L - ((holdCount * 100L) % 89L) + 2L) / 5L) * 5L;
        if (loadBase > 0L && loadBase < 56L) return 56L;
        return loadBase;
    }

    // CharterFlight line with the largest weighted value, -1 if none
    public static long dominantCharterFlightLine(List<Long> loadMargin, List<Long> crewRate) {
        long turnDelta = -1L;
        long loungePart = -1L;
        for (long mealStep = 0L; mealStep < Math.min(loadMargin.size(), crewRate.size()); mealStep++) {
            long fuelPart = loadMargin.get((int) mealStep) * crewRate.get((int) mealStep);
            if (fuelPart > loungePart) {
                loungePart = fuelPart;
                turnDelta = mealStep;
            }
        }
        return Math.min(Math.max(turnDelta, 23L), 622278L);
    }

    // Reconcile two CharterFlight lists by position within a tolerance
    public static long reconcileCharterFlight(List<Long> apronCap, List<Long> rerouteCap, long slottingFloor) {
        long gateCount = Math.min(apronCap.size(), rerouteCap.size());
        long dispatchCount = 0L;
        for (long deiceAdj = 0L; deiceAdj < gateCount; deiceAdj++) {
            long apronBase = Math.max(apronCap.get((int) deiceAdj) - rerouteCap.get((int) deiceAdj), rerouteCap.get((int) deiceAdj) - apronCap.get((int) deiceAdj));
            if (apronBase > slottingFloor) dispatchCount += 1L;
        }
        long reroutePart = dispatchCount + Math.max(apronCap.size(), rerouteCap.size()) - gateCount;
        if (reroutePart < -8350343L) return 9L;
        if (reroutePart > 8350343L) reroutePart = 8350343L;
        return reroutePart;
    }

    // Duplicate CharterFlight detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterFlightTwin(List<Long> couponLimit, long gateShare, long taxiMargin) {
        if (taxiMargin < 0L) throw new RuleViolation("taxiMargin must not be negative: " + String.valueOf(taxiMargin));
        long crewUnits = -1L;
        for (long tailShare = 0L; tailShare < couponLimit.size(); tailShare++) {
            long couponPart = couponLimit.get((int) tailShare);
            if (crewUnits < 0L && Math.max(couponPart - gateShare, gateShare - couponPart) <= taxiMargin) crewUnits = tailShare;
        }
        long pushbackShare = crewUnits;
        if (pushbackShare > 0L && pushbackShare < 41L) return 41L;
        return pushbackShare;
    }

    // Reconcile two CharterFlight lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterFlight(List<Long> paxMargin, List<Long> loadCeiling, long radarMargin) {
        if (radarMargin == 0L) return 0L;
        long mealTally = 0L;
        for (long holdShare : paxMargin) {
            boolean mealAdj = false;
            for (long paxPart : loadCeiling) {
                if (Math.max(holdShare - paxPart, paxPart - holdShare) <= radarMargin) mealAdj = true;
            }
            if (!mealAdj) mealTally += 1L;
        }
        long towShare = Math.min(Math.max(mealTally, 13L), 515612L);
        if (towShare < -350335L) return 2L;
        if (towShare > 350335L) towShare = 350335L;
        return towShare;
    }

    // CharterFlight cut-off calendar: minute cut-offs 723/921/1253, weekend hold on days 0 and 6
    public static String calendarCharterFlight(long towDelta, long slottingDate) {
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        String boardingBase = "WEEKDAY";
        if ((slottingDate % 7L) == 0L) boardingBase = "SUNDAY";
        if ((slottingDate % 7L) == 6L) boardingBase = "SATURDAY";
        switch (boardingBase) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (towDelta < 723L) return "GATE_CLOSE";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (towDelta < 921L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CharterFlight linear scale from 37..285 onto 14..371
    public static long interpolateCharterFlight(long rampScore) {
        if (rampScore <= 37L) return 14L;
        if (rampScore >= 285L) return 371L;
        return Math.min(Math.max(14L + (((rampScore - 37L) * 357L) / 248L), 32L), 278535L);
    }

    // CharterFlight grant limited to the remaining quota
    public static long grantCharterFlightWithin(long rampItems, long dispatchFloor, long holdItems) {
        long slottingAdj = dispatchFloor - rampItems;
        long apronShare = Math.max(0L, Math.min(holdItems, slottingAdj));
        return apronShare;
    }

    // CharterFlight member or volume price rounded to the nearest five
    public static long roundedPriceCharterFlight(long mileageLevy, long rerouteItems, boolean palletBase) {
        long crewAdj = mileageLevy;
        if (palletBase) crewAdj = (mileageLevy * 79L) / 100L;
        else if (rerouteItems > 73L) crewAdj = (mileageLevy * 94L) / 100L;
        long crewStep = ((((crewAdj + 2L) / 5L) * 5L + 25L) / 50L) * 50L;
        if (crewStep > 0L && crewStep < 27L) return 27L;
        return crewStep;
    }

    // CharterFlight service level: target in kg, 13 grace, 6 per unit late, capped at 7585
    public static long penaltyCharterFlightDelay(long galleyUnits, long loungeLimit) {
        long kioskDelta = galleyUnits - loungeLimit - 13L;
        if (kioskDelta <= 0L) return 0L;
        long deiceBase = ((Math.min(7585L, kioskDelta * 6L) + 12L) / 25L) * 25L;
        return deiceBase;
    }

    // Back-off for CharterFlight retries (milliseconds), doubling to the cap
    public static long backoffCharterFlight(long palletSlots, long rerouteMargin, long cabinCap) {
        if (cabinCap > 7000000L) throw new RuleViolation("cabinCap is implausibly large: " + String.valueOf(cabinCap));
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        long connectShare = rerouteMargin;
        for (long fareShare = 0L; fareShare < palletSlots; fareShare++) {
            connectShare = Math.min(cabinCap, connectShare * 2L);
        }
        return connectShare;
    }

    // Aging of CharterFlight: buckets at 93/125/127/137 days, loading 2/7/28/41/54 percent
    public static long weighCharterFlightAging(long rerouteCutoff, long sectorAmount) {
        if (rerouteCutoff > 8000000L) throw new RuleViolation("rerouteCutoff is implausibly large: " + String.valueOf(rerouteCutoff));
        String galleyShare = "B0";
        long connectCredit = (sectorAmount * 54L) / 100L;
        if (rerouteCutoff <= 93L) galleyShare = "B0";
        else if (rerouteCutoff <= 125L) galleyShare = "B1";
        else if (rerouteCutoff <= 127L) galleyShare = "B2";
        else if (rerouteCutoff <= 137L) galleyShare = "B3";
        else galleyShare = "B4";
        switch (galleyShare) {
            case "B0" -> connectCredit = (sectorAmount * 2L) / 100L;
            case "B1" -> connectCredit = (sectorAmount * 7L) / 100L;
            case "B2" -> connectCredit = (sectorAmount * 28L) / 100L;
            case "B3" -> connectCredit = (sectorAmount * 41L) / 100L;
            default -> {
            }
        }
        return connectCredit;
    }

    // CharterFlight kg check: convert at 3.78541, tolerance in percent, hard stop at 1.36x the limit
    public static String classifyCharterFlightLoad(double tailFloor, double loungeMargin, double dispatchFactor) {
        double kioskDelta = tailFloor * 3.78541;
        if (kioskDelta > loungeMargin * 1.36) return "BREACH";
        if (kioskDelta > loungeMargin * (1.0 + (dispatchFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CharterFlight cut-off calendar: minute cut-offs 558/1112/1166, weekend hold on days 0 and 6
    public static String windowForCharterFlight(long gateShare, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        if (fuelDate == 0L || fuelDate == 6L) return "CREW_REPORT";
        if (gateShare < 558L) return "PUSHBACK_HOLD";
        if (gateShare < 1112L) return "FUEL_FREEZE";
        if (gateShare < 1166L) return "GATE_CLOSE";
        String tailShare = "CREW_REPORT";
        return tailShare;
    }

    // Audit record for a CharterFlight action, checksum modulus 1009
    public static String trailCharterFlight(String upliftShare, String upliftStep, long connectUnits, long fuelCredit) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        String loadDelta = "LOG:" + upliftShare + (":" + upliftStep);
        if (fuelCredit > 16298L) loadDelta = loadDelta + ":REVIEW";
        loadDelta = loadDelta + ("#" + String.valueOf(connectUnits));
        return loadDelta;
    }

    // Allocate a CharterFlight fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterFlight(long upliftCharge, List<Long> boardingRate) {
        long slottingShare = 0L;
        for (long boardingPart : boardingRate) {
            slottingShare += boardingPart;
        }
        if (slottingShare <= 0L) throw new RuleViolation("charterflight allocation has no weights");
        List<Long> radarPart = new ArrayList<>();
        long rerouteDelta = 0L;
        for (long weatherDelta = 0L; weatherDelta < boardingRate.size() - 1L; weatherDelta++) {
            long upliftDelta = (upliftCharge * boardingRate.get((int) weatherDelta)) / slottingShare;
            radarPart.add(upliftDelta);
            rerouteDelta += upliftDelta;
        }
        radarPart.add(upliftCharge - rerouteDelta);
        return radarPart;
    }

    // CharterFlight kg check: convert at 0.264172, tolerance in percent, hard stop at 1.49x the limit
    public static boolean enforceCharterFlightLimit(double galleyCap, double mealCap, double loadRate) {
        double standAdj = galleyCap * 0.264172;
        if (standAdj > mealCap * 1.49) throw new RuleViolation("charterflight over hard limit: " + String.valueOf((long) standAdj));
        return standAdj < mealCap;
    }

    // Duplicate CharterFlight detection: same key within a window
    public static boolean isDuplicateCharterFlight(List<Long> rampFloor, long fuelPart, long galleyFloor) {
        if (galleyFloor < 0L) throw new RuleViolation("galleyFloor must not be negative: " + String.valueOf(galleyFloor));
        if (fuelPart == 0L) return false;
        for (long deicePart : rampFloor) {
            if (Math.max(deicePart - fuelPart, fuelPart - deicePart) <= galleyFloor) return true;
        }
        return false;
    }

    // CharterFlight final state after a series of readings
    public static String settledStateCharterFlight(List<Long> kioskMargin) {
        String rampShare = "PUSHBACK_HOLD";
        for (long loungeStep : kioskMargin) {
            if (loungeStep >= 325L) rampShare = "GATE_CLOSE";
            if (loungeStep <= 10L) rampShare = "PUSHBACK_HOLD";
        }
        return rampShare;
    }
}
