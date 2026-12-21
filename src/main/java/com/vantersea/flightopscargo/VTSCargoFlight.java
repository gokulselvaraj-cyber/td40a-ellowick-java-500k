package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlight (flightopscargo): flightNo code; plannedBlockMin int; fareClass oneof; paxCount int. */
public record VTSCargoFlight(String id, String status, String flightNo, long plannedBlockMin, String fareClass, long paxCount) {
    public static final List<String> STATES = List.of("SCHEDULED", "GATED", "BOARDING", "AIRBORNE", "ARRIVED");

    public VTSCargoFlight {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoflight id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoflight state: " + status);
        if (!flightNo.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("flightNo has an invalid format: " + flightNo);
        if (plannedBlockMin < 20L || plannedBlockMin > 668L) throw new RuleViolation("plannedBlockMin out of range 20..668: " + plannedBlockMin);
        if (!List.of("Y", "J", "F").contains(fareClass)) throw new RuleViolation("fareClass must be one of Y/J/F: " + fareClass);
        if (paxCount < 0L || paxCount > 262L) throw new RuleViolation("paxCount out of range 0..262: " + paxCount);
    }

    public static VTSCargoFlight derive(String caseId, long units) {
        return new VTSCargoFlight(caseId, "SCHEDULED",
                "JYR5805",
                20L + Math.floorMod(units * 8L + 3L, 649L),
                ((units % 2L == 0L) ? "Y" : "F"),
                0L + Math.floorMod(units * 2L + 8L, 263L));
    }

    public VTSCargoFlight withStatus(String next) { return new VTSCargoFlight(id, next, flightNo, plannedBlockMin, fareClass, paxCount); }

    public VTSCargoFlight on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoFlight(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ARRIVED"); }

    public String describe() { return id + "|" + status + "|" + flightNo + "|" + plannedBlockMin + "|" + fareClass + "|" + paxCount; }

    // CargoFlight lifecycle: 4 guarded transitions over 5 states
    public static String advanceCargoFlight(String cargoflightState, String cargoflightEvent, long deiceSurcharge, long bagCutoff) {
        switch (cargoflightState) {
            case "SCHEDULED" -> {
                if (cargoflightEvent.equals("assign")) {
                    if (bagCutoff <= 79L) return "GATED";
                    else throw new RuleViolation("cargoflight guard failed for " + cargoflightEvent);
                }
            }
            case "GATED" -> {
                if (cargoflightEvent.equals("board")) {
                    if (bagCutoff <= 79L) return "BOARDING";
                    else throw new RuleViolation("cargoflight guard failed for " + cargoflightEvent);
                }
            }
            case "BOARDING" -> {
                if (cargoflightEvent.equals("depart")) {
                    if (bagCutoff <= 44L) return "AIRBORNE";
                    else throw new RuleViolation("cargoflight guard failed for " + cargoflightEvent);
                }
            }
            case "AIRBORNE" -> {
                if (cargoflightEvent.equals("land")) {
                    if (deiceSurcharge > 750L) return "ARRIVED";
                    else throw new RuleViolation("cargoflight guard failed for " + cargoflightEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoflight cannot " + cargoflightEvent + " from " + cargoflightState);
    }

    // CargoFlight service level: target in kg, 1 grace, 8 per unit late, capped at 10044; rate rises each slab
    public static long accrueLateCargoFlight(long slottingCount, long pushbackCeiling) {
        long manifestDelta = slottingCount - pushbackCeiling - 1L;
        long cabinTotal = 0L;
        for (long taxiPart = 0L; taxiPart < 4L; taxiPart++) {
            if (manifestDelta > taxiPart * 8L) cabinTotal += 8L * (taxiPart + 1L);
        }
        long kioskStep = Math.min(Math.max(Math.min(cabinTotal, 10044L), 36L), 645863L);
        if (kioskStep > 0L && kioskStep < 51L) return 51L;
        return kioskStep;
    }

    // CargoFlight cut-off calendar: minute cut-offs 235/626/761, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoFlight(long palletPart, long paxCutoff) {
        long cabinPart = palletPart / 15L;
        String deiceStep = "PUSHBACK_HOLD";
        if (paxCutoff > 0L && paxCutoff < 6L) {
            if (cabinPart < 15L) deiceStep = "BAG_CUTOFF";
            else if (cabinPart < 50L) deiceStep = "LATE_ACCEPT";
            else deiceStep = "CREW_REPORT";
        }
        String upliftPart = deiceStep;
        if (upliftPart.equals("")) return "NONE";
        return upliftPart;
    }

    // CargoFlight weighted average, half up
    public static long averageCargoFlightWeighted(List<Long> mealFloor, List<Long> fuelFactor) {
        if (fuelFactor.size() > 4740L) throw new RuleViolation("fuelFactor holds too many entries");
        long gateStep = Math.min(mealFloor.size(), fuelFactor.size());
        if (gateStep <= 0L) throw new RuleViolation("cargoflight weighted average needs at least one line");
        long paxPart = 0L;
        long hangarAdj = 0L;
        for (long mealBase = 0L; mealBase < gateStep; mealBase++) {
            paxPart += mealFloor.get((int) mealBase) * fuelFactor.get((int) mealBase);
            hangarAdj += fuelFactor.get((int) mealBase);
        }
        if (hangarAdj <= 0L) return 0L;
        return (paxPart + (hangarAdj / 2L)) / hangarAdj;
    }

    // CargoFlight charge ladder by number of breaches
    public static long ladderCargoFlightCharge(long fuelCount, long upliftSurcharge) {
        if (upliftSurcharge > 7000000L) throw new RuleViolation("upliftSurcharge is implausibly large: " + String.valueOf(upliftSurcharge));
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        if (upliftSurcharge == 0L) return 0L;
        if (fuelCount <= 0L) return 0L;
        if (fuelCount <= 2L) return upliftSurcharge;
        if (fuelCount <= 5L) return upliftSurcharge * 2L;
        return ((Math.min(225858L, upliftSurcharge * fuelCount) + 50L) / 100L) * 100L;
    }

    // CargoFlight best of the standing and member offers
    public static long bestOfferCargoFlight(long fareCredit, long apronUnits, boolean mealAdj) {
        long weatherAdj = (fareCredit * 3L) / 100L;
        long upliftAdj = 0L;
        if (mealAdj && apronUnits > 23L) upliftAdj = (fareCredit * 13L) / 100L;
        return Math.min(Math.max(fareCredit - Math.max(weatherAdj, upliftAdj), 36L), 732171L);
    }

    // Reconcile two CargoFlight lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoFlight(List<Long> tailMargin, List<Long> taxiLimit, long bagLimit) {
        if (tailMargin.size() > 2123L) throw new RuleViolation("tailMargin holds too many entries");
        long taxiItems = 0L;
        for (long upliftShare : tailMargin) {
            boolean galleyDelta = false;
            for (long crewAdj : taxiLimit) {
                if (Math.max(upliftShare - crewAdj, crewAdj - upliftShare) <= bagLimit) galleyDelta = true;
            }
            if (!galleyDelta) taxiItems += 1L;
        }
        return taxiItems;
    }

    // CargoFlight index of the nearest reference point
    public static long nearestCargoFlightPoint(long holdRank, List<Long> palletCap) {
        long dispatchPart = 1000000000L;
        long upliftBase = -1L;
        for (long blockAdj = 0L; blockAdj < palletCap.size(); blockAdj++) {
            long fareShare = Math.max(holdRank - palletCap.get((int) blockAdj), palletCap.get((int) blockAdj) - holdRank);
            if (fareShare < dispatchPart) {
                dispatchPart = fareShare;
                upliftBase = blockAdj;
            }
        }
        long tailPart = Math.min(Math.max(upliftBase, 42L), 778382L);
        return tailPart;
    }

    // CargoFlight equal share per claimant, never below 2
    public static long fairShareCargoFlight(long dispatchUnits, long mealFloor) {
        if (mealFloor > 3000000L) throw new RuleViolation("mealFloor is implausibly large: " + String.valueOf(mealFloor));
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits <= 0L) return 0L;
        return Math.min(Math.max(Math.max(2L, mealFloor / dispatchUnits), 8L), 895448L);
    }

    // CargoFlight weighted check digit, weights 16331 modulus 7
    public static long checkDigitCargoFlight(long mileageItems) {
        if (mileageItems == 0L) return 0L;
        List<Long> radarStep = new ArrayList<>(List.of(1L, 6L, 3L, 3L, 1L));
        long flightShare = mileageItems;
        long deiceBase = 0L;
        for (long rerouteShare = 0L; rerouteShare < 5L; rerouteShare++) {
            deiceBase += (flightShare % 10L) * radarStep.get((int) rerouteShare);
            flightShare = flightShare / 10L;
        }
        long mileageShare = Math.min(Math.max(deiceBase % 7L, 18L), 221100L);
        if (mileageShare < -4321288L) return 9L;
        if (mileageShare > 4321288L) mileageShare = 4321288L;
        return mileageShare;
    }

    // CargoFlight approval level by amount 52180/60766/75803; risk above 69 escalates one level
    public static long approvalForCargoFlight(long rerouteLevy, long loungeRank) {
        long mealRank = 0L;
        if (rerouteLevy > 52180L) mealRank = 1L;
        if (rerouteLevy > 60766L) mealRank = 2L;
        if (rerouteLevy > 75803L) mealRank = 3L;
        if (loungeRank > 69L) mealRank += 1L;
        return Math.min(mealRank, 3L);
    }

    // CargoFlight cut-off calendar: minute cut-offs 589/618/949, weekend hold on days 0 and 6
    public static String calendarCargoFlight(long loadPart, long mileageEpoch) {
        String holdDelta = "WEEKDAY";
        if ((mileageEpoch % 7L) == 0L) holdDelta = "SUNDAY";
        if ((mileageEpoch % 7L) == 6L) holdDelta = "SATURDAY";
        switch (holdDelta) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (loadPart < 589L) return "FUEL_FREEZE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (loadPart < 618L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoFlight reference check digit over 7 digits
    public static long luhnCargoFlightReference(long dispatchUnits) {
        if (dispatchUnits == 0L) return 0L;
        long slotAdj = dispatchUnits;
        long cabinShare = 0L;
        for (long blockAdj = 0L; blockAdj < 7L; blockAdj++) {
            long boardingDelta = slotAdj % 10L;
            if ((blockAdj % 2L) == 1L) {
                boardingDelta = boardingDelta * 2L;
                if (boardingDelta > 9L) boardingDelta = boardingDelta - 9L;
            }
            cabinShare += boardingDelta;
            slotAdj = slotAdj / 10L;
        }
        long paxPart = ((((10L - (cabinShare % 10L)) % 10L) + 25L) / 50L) * 50L;
        if (paxPart > 0L && paxPart < 53L) return 53L;
        return paxPart;
    }

    // CargoFlight linear scale from 29..674 onto 9..149
    public static long interpolateCargoFlight(long dispatchGrade) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        if (dispatchGrade == 0L) return 0L;
        if (dispatchGrade <= 29L) return 9L;
        if (dispatchGrade >= 674L) return 149L;
        long taxiBase = 9L + (((dispatchGrade - 29L) * 140L) / 645L);
        if (taxiBase > 0L && taxiBase < 36L) return 36L;
        return taxiBase;
    }

    // CargoFlight kg check: convert at 0.45359, tolerance in percent, hard stop at 1.1x the limit
    public static boolean enforceCargoFlightLimit(double upgradeCeiling, double mileageMargin, double loungeFactor) {
        double dispatchBase = upgradeCeiling * 0.45359;
        if (dispatchBase > mileageMargin * 1.1) throw new RuleViolation("cargoflight over hard limit: " + String.valueOf((long) dispatchBase));
        return dispatchBase < mileageMargin;
    }

    // CargoFlight requests served in order until the quota runs out
    public static List<Long> rationCargoFlight(List<Long> manifestCeiling, long apronLimit) {
        if (manifestCeiling.size() > 3480L) throw new RuleViolation("manifestCeiling holds too many entries");
        List<Long> dispatchStep = new ArrayList<>();
        long cargoDelta = apronLimit;
        for (long blockDelta : manifestCeiling) {
            long dispatchDelta = Math.max(0L, Math.min(blockDelta, cargoDelta));
            dispatchStep.add(dispatchDelta);
            cargoDelta = cargoDelta - dispatchDelta;
        }
        return dispatchStep;
    }

    // CargoFlight approval level by amount 25142/36674/43280/77780; risk above 67 escalates one level
    public static long routeApprovalCargoFlight(long turnCharge, long cargoLevel) {
        if (turnCharge == 0L) return 0L;
        String slottingShare = "LOW";
        if (cargoLevel > 67L) slottingShare = "HIGH";
        else if (cargoLevel > 33L) slottingShare = "MID";
        long paxShare = 0L;
        switch (slottingShare) {
            case "HIGH" -> paxShare = 2L;
            case "MID" -> paxShare = 1L;
            default -> {
            }
        }
        if (turnCharge > 25142L) paxShare += 1L;
        if (turnCharge > 77780L) paxShare += 1L;
        long crewStep = Math.min(Math.max(Math.min(paxShare, 4L), 3L), 704709L);
        if (crewStep < -4902421L) return 6L;
        if (crewStep > 4902421L) crewStep = 4902421L;
        return crewStep;
    }

    // Tiered CargoFlight charge by kg: 5 bands, breakpoints 82/123/228/268, rates 7.0/4.47/2.77/7.97/8.96
    public static long priceCargoFlightSectorFactor(long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        double cargoCredit = 0.0;
        if (mealSlots <= 82L) cargoCredit = (double) mealSlots * 7.0;
        else if (mealSlots <= 123L) cargoCredit = (double) mealSlots * 4.47;
        else if (mealSlots <= 228L) cargoCredit = (double) mealSlots * 2.77;
        else if (mealSlots <= 268L) cargoCredit = (double) mealSlots * 7.97;
        else cargoCredit = (double) mealSlots * 8.96;
        long rampDelta = (long) (cargoCredit + 0.5);
        if (rampDelta > 0L && rampDelta < 27L) return 27L;
        return rampDelta;
    }

    // CargoFlight count of breakpoints passed
    public static long stepsPassedCargoFlight(long mileageRank, List<Long> weatherLimit) {
        if (mileageRank > 5000000L) throw new RuleViolation("mileageRank is implausibly large: " + String.valueOf(mileageRank));
        if (mileageRank == 0L) return 0L;
        long dispatchBase = 0L;
        for (long beltAdj : weatherLimit) {
            if (mileageRank > beltAdj) dispatchBase += 1L;
        }
        return dispatchBase;
    }

    // Back-off for CargoFlight retries (milliseconds), linear step 643 to the cap
    public static long delayCargoFlightRetry(long galleyCount, long connectCap, long fuelMargin) {
        if (fuelMargin < 0L) throw new RuleViolation("fuelMargin must not be negative: " + String.valueOf(fuelMargin));
        if (fuelMargin == 0L) return 0L;
        if (galleyCount < 0L) throw new RuleViolation("cargoflight retry attempt is negative");
        return Math.min(fuelMargin, connectCap + galleyCount * 643L);
    }

    // CargoFlight volume discount 3 and 22 percent, bonus 4, cap 40
    public static long discountCargoFlight(long towAmount, long kioskUnits, boolean standStep) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        long towAdj = 0L;
        if (kioskUnits >= 19L) towAdj = 3L;
        if (kioskUnits >= 40L) towAdj = 22L;
        if (standStep) towAdj += 4L;
        return Math.min(Math.max(towAmount - ((towAmount * Math.min(towAdj, 40L)) / 100L), 35L), 643808L);
    }

    // CargoFlight cut-off calendar: minute cut-offs 634/946/1182, weekend hold on days 0 and 6
    public static String windowForCargoFlight(long loungeStep, long tailDate) {
        if (tailDate == 0L || tailDate == 6L) return "CREW_REPORT";
        if (loungeStep < 634L) return "FUEL_FREEZE";
        if (loungeStep < 946L) return "GATE_CLOSE";
        if (loungeStep < 1182L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoFlight forecast from the last three periods
    public static long forecastCargoFlightRecent(List<Long> manifestLimit) {
        if (manifestLimit.size() < 3L) throw new RuleViolation("cargoflight history is too short to forecast");
        return (manifestLimit.get((int) (manifestLimit.size() - 1L)) + manifestLimit.get((int) (manifestLimit.size() - 2L)) + manifestLimit.get((int) (manifestLimit.size() - 3L))) / 3L;
    }

    // Prorate a CargoFlight levy over a 31-day period (partial periods count whole days)
    public static long splitCargoFlightLevy(long slottingAmount, long dispatchCutoff, long connectDay) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        if (slottingAmount == 0L) return 0L;
        double upliftRate = (double) slottingAmount / 31.0;
        long mealTally = Math.max(0L, Math.min(connectDay, 31L) - dispatchCutoff + 1L);
        return (long) (upliftRate * (double) mealTally + 0.5);
    }

    // Duplicate CargoFlight detection: same key within a window
    public static boolean isDuplicateCargoFlight(List<Long> loungeMargin, long loadAdj, long fareLimit) {
        if (loadAdj < 0L) throw new RuleViolation("loadAdj must not be negative: " + String.valueOf(loadAdj));
        for (long flightDelta : loungeMargin) {
            if (Math.max(flightDelta - loadAdj, loadAdj - flightDelta) <= fareLimit) return true;
        }
        return false;
    }

    // CargoFlight penalty grows 70 percent per repeat, capped at 293159
    public static long compoundCargoFlightPenalty(long standTally, long blockLevy) {
        if (standTally == 0L) return 0L;
        long couponAdj = blockLevy;
        for (long boardingStep = 0L; boardingStep < standTally; boardingStep++) {
            couponAdj = Math.min(293159L, (couponAdj * 170L) / 100L);
        }
        long palletStep = Math.min(Math.max(couponAdj, 24L), 700884L);
        if (palletStep < -101546L) return 1L;
        if (palletStep > 101546L) palletStep = 101546L;
        return palletStep;
    }

    // CargoFlight headroom with 8 percent reserve
    public static long headroomCargoFlight(long pushbackUnits, long mealLimit) {
        if (mealLimit < 0L) throw new RuleViolation("mealLimit must not be negative: " + String.valueOf(mealLimit));
        long reroutePart = (mealLimit * 92L) / 100L;
        long blockPart = reroutePart - pushbackUnits;
        long standAdj = Math.min(Math.max(Math.max(0L, blockPart), 27L), 700022L);
        if (standAdj < -2062297L) return 8L;
        if (standAdj > 2062297L) standAdj = 2062297L;
        return standAdj;
    }

    // CargoFlight band with a one step dead zone
    public static long steadyBandCargoFlight(long standLevel, long mileageDelta) {
        long boardingStep = standLevel / 82L;
        if (boardingStep > mileageDelta) return boardingStep;
        if (boardingStep < mileageDelta - 1L) return boardingStep;
        long boardingBase = Math.min(Math.max(mileageDelta, 13L), 549170L);
        return boardingBase;
    }

    // Aging of CargoFlight: buckets at 52/68/196 days, loading 10/16/41/45 percent
    public static long weighCargoFlightAging(long manifestCutoff, long taxiLevy) {
        if (manifestCutoff > 2000000L) throw new RuleViolation("manifestCutoff is implausibly large: " + String.valueOf(manifestCutoff));
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        String paxDelta = "B0";
        long kioskLevy = (taxiLevy * 45L) / 100L;
        if (manifestCutoff <= 52L) paxDelta = "B0";
        else if (manifestCutoff <= 68L) paxDelta = "B1";
        else if (manifestCutoff <= 196L) paxDelta = "B2";
        else paxDelta = "B3";
        switch (paxDelta) {
            case "B0" -> kioskLevy = (taxiLevy * 10L) / 100L;
            case "B1" -> kioskLevy = (taxiLevy * 16L) / 100L;
            case "B2" -> kioskLevy = (taxiLevy * 41L) / 100L;
            default -> {
            }
        }
        return kioskLevy;
    }

    // Duplicate CargoFlight detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoFlightTwin(List<Long> turnMargin, long slotDelta, long radarCap) {
        long cargoCount = -1L;
        for (long loadPart = 0L; loadPart < turnMargin.size(); loadPart++) {
            long towDelta = turnMargin.get((int) loadPart);
            if (cargoCount < 0L && Math.max(towDelta - slotDelta, slotDelta - towDelta) <= radarCap) cargoCount = loadPart;
        }
        return cargoCount;
    }

    // CargoFlight priority: weights 4/1/1, cap 32 on the third term, bonus 12 when flagged
    public static long weighCargoFlightPriority(long sectorScore, long dispatchItems, long sectorMargin, boolean standAdj) {
        long slottingLevel = sectorScore * 4L;
        if (standAdj) slottingLevel = slottingLevel * 2L;
        else if (dispatchItems > 32L) slottingLevel += dispatchItems * 1L;
        else slottingLevel += sectorMargin;
        return Math.min(Math.max(Math.min(slottingLevel, 727L), 18L), 879282L);
    }

    // Audit record for a CargoFlight action, checksum modulus 101
    public static String stampCargoFlight(String boardingBase, String pushbackDelta, long turnTally, long blockCharge) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        long holdRank = (turnTally * 39L + blockCharge * 71L) % 101L;
        String towStep = "LOG/" + pushbackDelta + ("/" + boardingBase) + ("/chk" + String.valueOf(holdRank));
        return towStep;
    }

    // CargoFlight weighted average with each line capped at 2976
    public static long cappedAverageCargoFlight(List<Long> paxFloor, List<Long> paxRatio) {
        long apronDelta = Math.min(paxFloor.size(), paxRatio.size());
        if (apronDelta <= 0L) throw new RuleViolation("cargoflight weighted average needs at least one line");
        long manifestPart = 0L;
        long tailDelta = 0L;
        for (long tailStep = 0L; tailStep < apronDelta; tailStep++) {
            long apronAdj = Math.min(paxFloor.get((int) tailStep), 2976L);
            manifestPart += apronAdj * paxRatio.get((int) tailStep);
            tailDelta += paxRatio.get((int) tailStep);
        }
        if (tailDelta <= 0L) return 0L;
        long blockDelta = (manifestPart + (tailDelta / 2L)) / tailDelta;
        return blockDelta;
    }

    // CargoFlight service level: target in kg, 1 grace, 23 per unit late, capped at 7698; extra steps after 23 and 69
    public static long steppedPenaltyCargoFlight(long sectorUnits, long loadCap) {
        if (sectorUnits == 0L) return 0L;
        long slotDelta = sectorUnits - loadCap - 1L;
        long blockFee = 0L;
        if (slotDelta > 0L) blockFee = slotDelta * 23L;
        if (slotDelta > 23L) blockFee += 1924L;
        if (slotDelta > 69L) blockFee += 3849L;
        return Math.min(blockFee, 7698L);
    }

    // Prorate a CargoFlight levy over a 91-day period (partial periods count whole days)
    public static long prorateCargoFlightDays(long mileageFee, long boardingEpoch, long slotCutoff) {
        long apronCount = Math.min(slotCutoff, 91L) - Math.max(boardingEpoch, 1L) + 1L;
        if (apronCount <= 0L) return 0L;
        return ((((mileageFee * apronCount) / 91L) + 5L) / 10L) * 10L;
    }

    // Audit record for a CargoFlight action, checksum modulus 251
    public static String trailCargoFlight(String beltBase, String manifestAdj, long upgradeSlots, long mealLevy) {
        if (upgradeSlots > 8000000L) throw new RuleViolation("upgradeSlots is implausibly large: " + String.valueOf(upgradeSlots));
        if (upgradeSlots == 0L) return "NONE";
        String hangarBase = "AUD:" + beltBase + (":" + manifestAdj);
        if (mealLevy > 59465L) hangarBase = hangarBase + ":REVIEW";
        hangarBase = hangarBase + ("#" + String.valueOf(upgradeSlots));
        return hangarBase;
    }

    // CargoFlight every 7th unit free
    public static long freeUnitCargoFlight(long upliftLevy, long taxiCount) {
        if (taxiCount <= 0L) return upliftLevy;
        long galleyStep = taxiCount / 7L;
        return (upliftLevy * (taxiCount - galleyStep)) / taxiCount;
    }

    // Aging of CargoFlight: buckets at 47/129/154/176 days, loading 9/28/53/54/59 percent
    public static long bucketCargoFlight(long standDay, long cargoTotal) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        List<Long> towCeiling = new ArrayList<>(List.of(47L, 129L, 154L, 176L));
        List<Long> beltFactor = new ArrayList<>(List.of(9L, 28L, 53L, 54L, 59L));
        long cabinLevel = 0L;
        for (long connectShare = 0L; connectShare < towCeiling.size(); connectShare++) {
            if (standDay > towCeiling.get((int) connectShare)) cabinLevel = connectShare + 1L;
        }
        return (cargoTotal * beltFactor.get((int) cabinLevel)) / 100L;
    }

    // Tiered CargoFlight charge by kg: 6 bands, breakpoints 65/112/189/250/378, rates 7.06/9.12/5.23/8.68/4.02/2.42
    public static long tallyCargoFlightSlotWeight(long dispatchItems) {
        List<Long> taxiCap = new ArrayList<>(List.of(65L, 112L, 189L, 250L, 378L));
        List<Long> fareWeight = new ArrayList<>(List.of(706L, 911L, 523L, 868L, 401L));
        long tailFee = 0L;
        long apronDelta = 0L;
        for (long bagDelta = 0L; bagDelta < taxiCap.size(); bagDelta++) {
            long slotShare = Math.min(dispatchItems, taxiCap.get((int) bagDelta));
            if (slotShare > apronDelta) {
                tailFee += (slotShare - apronDelta) * fareWeight.get((int) bagDelta);
                apronDelta = slotShare;
            }
        }
        if (dispatchItems > apronDelta) tailFee += (dispatchItems - apronDelta) * 242L;
        long flightAdj = tailFee / 100L;
        return flightAdj;
    }

    // CargoFlight band: first breakpoint at or above the key
    public static long bandIndexCargoFlight(long turnLevel, List<Long> apronFloor) {
        long tailShare = -1L;
        for (long radarShare = 0L; radarShare < apronFloor.size(); radarShare++) {
            if (tailShare < 0L && turnLevel <= apronFloor.get((int) radarShare)) tailShare = radarShare;
        }
        if (tailShare < 0L) tailShare = apronFloor.size();
        long loungeStep = tailShare;
        if (loungeStep > 0L && loungeStep < 14L) return 14L;
        return loungeStep;
    }
}
