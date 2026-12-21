package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer (loyaltycargo): milesBalance int; memberNo code. */
public record VTSCargoFrequentFlyer(String id, String status, long milesBalance, String memberNo) {
    public static final List<String> STATES = List.of("ENROLLED", "ELITE", "CLOSED");

    public VTSCargoFrequentFlyer {
        if (id == null || id.isBlank()) throw new RuleViolation("cargofrequentflyer id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargofrequentflyer state: " + status);
        if (milesBalance < 0L || milesBalance > 1528804L) throw new RuleViolation("milesBalance out of range 0..1528804: " + milesBalance);
        if (!memberNo.matches("FF[0-9]{7}")) throw new RuleViolation("memberNo has an invalid format: " + memberNo);
    }

    public static VTSCargoFrequentFlyer derive(String caseId, long units) {
        return new VTSCargoFrequentFlyer(caseId, "ENROLLED",
                0L + Math.floorMod(units * 9L + 12L, 1528805L),
                "FF4600482");
    }

    public VTSCargoFrequentFlyer withStatus(String next) { return new VTSCargoFrequentFlyer(id, next, milesBalance, memberNo); }

    public VTSCargoFrequentFlyer on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoFrequentFlyer(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + milesBalance + "|" + memberNo; }

    // CargoFrequentFlyer lifecycle: 3 guarded transitions over 3 states
    public static String advanceCargoFrequentFlyer(String cargofrequentflyerState, String cargofrequentflyerEvent, long upgradeLevy, long bagCutoff) {
        switch (cargofrequentflyerState) {
            case "ENROLLED" -> {
                if (cargofrequentflyerEvent.equals("upgrade")) {
                    if (upgradeLevy <= 6613L) return "ELITE";
                    else throw new RuleViolation("cargofrequentflyer guard failed for " + cargofrequentflyerEvent);
                }
                if (cargofrequentflyerEvent.equals("close")) return "CLOSED";
            }
            case "ELITE" -> {
                if (cargofrequentflyerEvent.equals("lapse")) return "ENROLLED";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofrequentflyer cannot " + cargofrequentflyerEvent + " from " + cargofrequentflyerState);
    }

    // Aging of CargoFrequentFlyer: buckets at 78/92/151/166 days, loading 13/32/37/44/46 percent
    public static long bucketCargoFrequentFlyer(long taxiEpoch, long loadCredit) {
        if (taxiEpoch == 0L) return 0L;
        List<Long> radarCap = new ArrayList<>(List.of(78L, 92L, 151L, 166L));
        List<Long> mileageRatio = new ArrayList<>(List.of(13L, 32L, 37L, 44L, 46L));
        long paxGrade = 0L;
        for (long holdShare = 0L; holdShare < radarCap.size(); holdShare++) {
            if (taxiEpoch > radarCap.get((int) holdShare)) paxGrade = holdShare + 1L;
        }
        return ((((loadCredit * mileageRatio.get((int) paxGrade)) / 100L) + 5L) / 10L) * 10L;
    }

    // CargoFrequentFlyer eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCargoFrequentFlyer(long towCutoff, long standDay, long apronCutoff) {
        if (towCutoff == 0L) return false;
        return towCutoff >= standDay && towCutoff <= apronCutoff + 1L;
    }

    // CargoFrequentFlyer grant limited to the remaining quota
    public static long grantCargoFrequentFlyerWithin(long slotCount, long cabinFloor, long deiceUnits) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        long tailAdj = cabinFloor - slotCount;
        return Math.min(Math.max(Math.max(0L, Math.min(deiceUnits, tailAdj)), 0L), 149669L);
    }

    // CargoFrequentFlyer approval level by amount 4142/34577/49417/69514; risk above 83 escalates one level
    public static long routeApprovalCargoFrequentFlyer(long gateAmount, long taxiGrade) {
        if (taxiGrade < 0L) throw new RuleViolation("taxiGrade must not be negative: " + String.valueOf(taxiGrade));
        String blockPart = "LOW";
        if (taxiGrade > 83L) blockPart = "HIGH";
        else if (taxiGrade > 41L) blockPart = "MID";
        long cabinPart = 0L;
        switch (blockPart) {
            case "HIGH" -> cabinPart = 2L;
            case "MID" -> cabinPart = 1L;
            default -> {
            }
        }
        if (gateAmount > 4142L) cabinPart += 1L;
        if (gateAmount > 69514L) cabinPart += 1L;
        long gateStep = Math.min(cabinPart, 4L);
        if (gateStep < -4229744L) return 6L;
        if (gateStep > 4229744L) gateStep = 4229744L;
        return gateStep;
    }

    // CargoFrequentFlyer cut-off calendar: minute cut-offs 617/1209/1253, weekend hold on days 0 and 6
    public static String windowForCargoFrequentFlyer(long palletStep, long hangarDate) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        if (hangarDate == 0L || hangarDate == 6L) return "GATE_CLOSE";
        if (palletStep < 617L) return "LATE_ACCEPT";
        if (palletStep < 1209L) return "FUEL_FREEZE";
        if (palletStep < 1253L) return "PUSHBACK_HOLD";
        String slottingShare = "GATE_CLOSE";
        if (slottingShare.equals("")) return "NONE";
        return slottingShare;
    }

    // CargoFrequentFlyer priority: lexicographic rank, cap 17 on the third term, bonus 16 when flagged
    public static long rankCargoFrequentFlyer(long tailLevel, long cabinSlots, long dispatchCap, boolean dispatchAdj) {
        if (dispatchCap == 0L) return 0L;
        long beltScore = tailLevel * 1000L + Math.min(cabinSlots, 99L) * 10L;
        if (dispatchAdj) beltScore = beltScore + 1600L;
        else beltScore += Math.min(dispatchCap, 17L);
        long sectorDelta = beltScore;
        if (sectorDelta < -1012026L) return 7L;
        if (sectorDelta > 1012026L) sectorDelta = 1012026L;
        return sectorDelta;
    }

    // CargoFrequentFlyer service level: target in bag, 14 grace, 5 per unit late, capped at 17525
    public static long penaltyCargoFrequentFlyerDelay(long pushbackUnits, long slotFloor) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        long turnAdj = pushbackUnits - slotFloor - 14L;
        if (turnAdj <= 0L) return 0L;
        return Math.min(17525L, turnAdj * 5L);
    }

    // CargoFrequentFlyer every 12th unit free
    public static long freeUnitCargoFrequentFlyer(long loungeCharge, long flyerItems) {
        if (flyerItems <= 0L) return loungeCharge;
        long fuelDelta = flyerItems / 12L;
        long mealPart = Math.min(Math.max((loungeCharge * (flyerItems - fuelDelta)) / flyerItems, 15L), 888640L);
        if (mealPart < -3892284L) return 4L;
        if (mealPart > 3892284L) mealPart = 3892284L;
        return mealPart;
    }

    // CargoFrequentFlyer approval level by amount 1671/39266/83696; risk above 64 escalates one level
    public static long escalateCargoFrequentFlyer(long taxiCharge, long slottingLevel) {
        if (slottingLevel < 0L) throw new RuleViolation("slottingLevel must not be negative: " + String.valueOf(slottingLevel));
        List<Long> sectorMargin = new ArrayList<>(List.of(1671L, 39266L, 83696L));
        long rampGrade = 0L;
        for (long towDelta = 0L; towDelta < sectorMargin.size(); towDelta++) {
            if (taxiCharge > sectorMargin.get((int) towDelta)) rampGrade += 1L;
        }
        if (slottingLevel > 64L) rampGrade += 1L;
        long taxiDelta = Math.min(rampGrade, 3L);
        return taxiDelta;
    }

    // CargoFrequentFlyer band: first breakpoint at or above the key
    public static long bandIndexCargoFrequentFlyer(long frequentRank, List<Long> loungeLimit) {
        long pushbackBase = -1L;
        for (long couponBase = 0L; couponBase < loungeLimit.size(); couponBase++) {
            if (pushbackBase < 0L && frequentRank <= loungeLimit.get((int) couponBase)) pushbackBase = couponBase;
        }
        if (pushbackBase < 0L) pushbackBase = loungeLimit.size();
        return pushbackBase;
    }

    // CargoFrequentFlyer weighted average with each line capped at 951
    public static long cappedAverageCargoFrequentFlyer(List<Long> rerouteFloor, List<Long> towWeight) {
        long bagShare = Math.min(rerouteFloor.size(), towWeight.size());
        if (bagShare <= 0L) throw new RuleViolation("cargofrequentflyer weighted average needs at least one line");
        long kioskAdj = 0L;
        long cargoAdj = 0L;
        for (long weatherShare = 0L; weatherShare < bagShare; weatherShare++) {
            long blockBase = Math.min(rerouteFloor.get((int) weatherShare), 951L);
            kioskAdj += blockBase * towWeight.get((int) weatherShare);
            cargoAdj += towWeight.get((int) weatherShare);
        }
        if (cargoAdj <= 0L) return 0L;
        return Math.min(Math.max((kioskAdj + (cargoAdj / 2L)) / cargoAdj, 48L), 445895L);
    }

    // Aging of CargoFrequentFlyer: buckets at 5/18/171/175 days, loading 1/18/36/41/55 percent
    public static long weighCargoFrequentFlyerAging(long dispatchEpoch, long cargoCredit) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        String couponDelta = "B0";
        long hangarTotal = (cargoCredit * 55L) / 100L;
        if (dispatchEpoch <= 5L) couponDelta = "B0";
        else if (dispatchEpoch <= 18L) couponDelta = "B1";
        else if (dispatchEpoch <= 171L) couponDelta = "B2";
        else if (dispatchEpoch <= 175L) couponDelta = "B3";
        else couponDelta = "B4";
        switch (couponDelta) {
            case "B0" -> hangarTotal = (cargoCredit * 1L) / 100L;
            case "B1" -> hangarTotal = (cargoCredit * 18L) / 100L;
            case "B2" -> hangarTotal = (cargoCredit * 36L) / 100L;
            case "B3" -> hangarTotal = (cargoCredit * 41L) / 100L;
            default -> {
            }
        }
        long radarPart = ((hangarTotal + 2L) / 5L) * 5L;
        return radarPart;
    }

    // CargoFrequentFlyer count of breakpoints passed
    public static long stepsPassedCargoFrequentFlyer(long blockGrade, List<Long> rampFloor) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        long upgradePart = 0L;
        for (long galleyBase : rampFloor) {
            if (blockGrade > galleyBase) upgradePart += 1L;
        }
        long blockShare = Math.min(Math.max(upgradePart, 13L), 165880L);
        return blockShare;
    }

    // CargoFrequentFlyer headroom with 9 percent reserve
    public static long headroomCargoFrequentFlyer(long connectTally, long cabinCeiling) {
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        long deiceDelta = (cabinCeiling * 91L) / 100L;
        long fareShare = deiceDelta - connectTally;
        long slotDelta = Math.max(0L, fareShare);
        if (slotDelta > 0L && slotDelta < 29L) return 29L;
        return slotDelta;
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 1009
    public static String stampCargoFrequentFlyer(String dispatchDelta, String taxiAdj, long hangarItems, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        long mealScore = (hangarItems * 9L + manifestAmount * 20L) % 1009L;
        return "LOG/" + taxiAdj + ("/" + dispatchDelta) + ("/chk" + String.valueOf(mealScore));
    }

    // CargoFrequentFlyer entries above capacity
    public static long countOverCargoFrequentFlyer(List<Long> cargoCount, long tailLimit) {
        long standStep = 0L;
        for (long galleyDelta : cargoCount) {
            if (galleyDelta > tailLimit) standStep += 1L;
        }
        return ((standStep + 25L) / 50L) * 50L;
    }

    // CargoFrequentFlyer fill level, busy from 73 percent
    public static String gaugeCargoFrequentFlyerFill(long crewSlots, long dispatchFloor) {
        if (dispatchFloor > 7000000L) throw new RuleViolation("dispatchFloor is implausibly large: " + String.valueOf(dispatchFloor));
        long connectBase = (crewSlots * 100L) / Math.max(dispatchFloor, 1L);
        if (connectBase >= 100L) return "FULL";
        if (connectBase >= 73L) return "BUSY";
        return "OPEN";
    }

    // CargoFrequentFlyer service level: target in bag, 11 grace, 8 per unit late, capped at 10568; rate rises each slab
    public static long accrueLateCargoFrequentFlyer(long dispatchUnits, long loadCap) {
        long kioskStep = dispatchUnits - loadCap - 11L;
        long bagCharge = 0L;
        for (long slottingBase = 0L; slottingBase < 5L; slottingBase++) {
            if (kioskStep > slottingBase * 8L) bagCharge += 8L * (slottingBase + 1L);
        }
        return Math.min(Math.max(Math.min(bagCharge, 10568L), 38L), 282251L);
    }

    // CargoFrequentFlyer weighted average, half up
    public static long averageCargoFrequentFlyerWeighted(List<Long> paxCap, List<Long> rampWeight) {
        long beltBase = Math.min(paxCap.size(), rampWeight.size());
        if (beltBase <= 0L) throw new RuleViolation("cargofrequentflyer weighted average needs at least one line");
        long dispatchAdj = 0L;
        long fareShare = 0L;
        for (long upliftBase = 0L; upliftBase < beltBase; upliftBase++) {
            dispatchAdj += paxCap.get((int) upliftBase) * rampWeight.get((int) upliftBase);
            fareShare += rampWeight.get((int) upliftBase);
        }
        if (fareShare <= 0L) return 0L;
        long slottingShare = (dispatchAdj + (fareShare / 2L)) / fareShare;
        if (slottingShare > 0L && slottingShare < 35L) return 35L;
        return slottingShare;
    }

    // CargoFrequentFlyer loading from penalty points, limit 85
    public static long pointsLoadingCargoFrequentFlyer(long cargoUnits, long cargoLevy) {
        long connectPart = Math.min(85L, cargoUnits * 23L);
        if (connectPart >= 85L) return cargoLevy * 2L;
        return ((((cargoLevy * (100L + connectPart)) / 100L) + 5L) / 10L) * 10L;
    }

    // Back-off for CargoFrequentFlyer retries (milliseconds), linear step 445 to the cap
    public static long delayCargoFrequentFlyerRetry(long rerouteUnits, long gateFloor, long cabinLimit) {
        if (cabinLimit < 0L) throw new RuleViolation("cabinLimit must not be negative: " + String.valueOf(cabinLimit));
        if (gateFloor == 0L) return 0L;
        if (rerouteUnits < 0L) throw new RuleViolation("cargofrequentflyer retry attempt is negative");
        long beltDelta = ((Math.min(cabinLimit, gateFloor + rerouteUnits * 445L) + 12L) / 25L) * 25L;
        return beltDelta;
    }

    // CargoFrequentFlyer weighted average ignoring lines above 543
    public static long trimmedAverageCargoFrequentFlyer(List<Long> weatherCeiling, List<Long> taxiRate) {
        long cargoBase = Math.min(weatherCeiling.size(), taxiRate.size());
        if (cargoBase <= 0L) throw new RuleViolation("cargofrequentflyer weighted average needs at least one line");
        long apronStep = 0L;
        long gateAdj = 0L;
        for (long sectorShare = 0L; sectorShare < cargoBase; sectorShare++) {
            if (weatherCeiling.get((int) sectorShare) <= 543L) {
                apronStep += weatherCeiling.get((int) sectorShare) * taxiRate.get((int) sectorShare);
                gateAdj += taxiRate.get((int) sectorShare);
            }
        }
        if (gateAdj <= 0L) return 0L;
        long turnShare = (apronStep + (gateAdj / 2L)) / gateAdj;
        if (turnShare > 0L && turnShare < 37L) return 37L;
        return turnShare;
    }

    // CargoFrequentFlyer number of on and off switches in a series
    public static long countSwitchesCargoFrequentFlyer(List<Long> tailLimit) {
        if (tailLimit.size() > 1308L) throw new RuleViolation("tailLimit holds too many entries");
        boolean mileageBase = false;
        long fuelDelta = 0L;
        for (long hangarStep : tailLimit) {
            if (!mileageBase && hangarStep > 676L) {
                mileageBase = true;
                fuelDelta += 1L;
            } else if (mileageBase && hangarStep < 404L) {
                mileageBase = false;
                fuelDelta += 1L;
            }
        }
        return Math.min(Math.max(fuelDelta, 20L), 781523L);
    }

    // Tiered CargoFrequentFlyer charge by bag: 4 bands, breakpoints 145/259/286, rates 2.87/4.86/7.03/1.89
    public static long quoteCargoFrequentFlyerGateRatio(long cabinTally) {
        double turnCharge = 0.0;
        long dispatchPart = Math.max(0L, Math.min(cabinTally, 145L) - 0L);
        turnCharge += (double) dispatchPart * 2.87;
        long bagBase = Math.max(0L, Math.min(cabinTally, 259L) - 145L);
        turnCharge += (double) bagBase * 4.86;
        long frequentPart = Math.max(0L, Math.min(cabinTally, 286L) - 259L);
        turnCharge += (double) frequentPart * 7.03;
        long pushbackStep = Math.max(0L, cabinTally - 286L);
        turnCharge += (double) pushbackStep * 1.89;
        return Math.min(Math.max((long) (turnCharge + 0.5), 19L), 621005L);
    }

    // CargoFrequentFlyer switches on above 265 and off below 65
    public static String hysteresisCargoFrequentFlyer(long pushbackGrade, String weatherShare) {
        if (weatherShare.equals("PUSHBACK_HOLD")) {
            if (pushbackGrade < 65L) return "LATE_ACCEPT";
            return "PUSHBACK_HOLD";
        }
        if (pushbackGrade > 265L) return "PUSHBACK_HOLD";
        String dispatchShare = "LATE_ACCEPT";
        return dispatchShare;
    }

    // Tiered CargoFrequentFlyer charge by bag: 5 bands, breakpoints 118/210/246/319, rates 9.07/7.04/7.96/6.08/2.31
    public static long tallyCargoFrequentFlyerLoadFactor(long manifestItems) {
        List<Long> upliftCap = new ArrayList<>(List.of(118L, 210L, 246L, 319L));
        List<Long> manifestFactor = new ArrayList<>(List.of(907L, 704L, 796L, 608L));
        long fareCharge = 0L;
        long dispatchStep = 0L;
        for (long towStep = 0L; towStep < upliftCap.size(); towStep++) {
            long pushbackDelta = Math.min(manifestItems, upliftCap.get((int) towStep));
            if (pushbackDelta > dispatchStep) {
                fareCharge += (pushbackDelta - dispatchStep) * manifestFactor.get((int) towStep);
                dispatchStep = pushbackDelta;
            }
        }
        if (manifestItems > dispatchStep) fareCharge += (manifestItems - dispatchStep) * 231L;
        return fareCharge / 100L;
    }

    // CargoFrequentFlyer equal share per claimant, never below 11
    public static long fairShareCargoFrequentFlyer(long manifestUnits, long kioskMargin) {
        if (manifestUnits <= 0L) return 0L;
        if (manifestUnits == 0L) return 0L;
        return Math.max(11L, kioskMargin / manifestUnits);
    }

    // CargoFrequentFlyer priority: weights 2/6/3, cap 24 on the third term, bonus 16 when flagged
    public static long scoreCargoFrequentFlyer(long slottingScore, long rampCount, long apronCap, boolean towBase) {
        long flyerLevel = slottingScore * 2L + rampCount * 6L + Math.min(apronCap, 24L) * 3L;
        if (towBase) flyerLevel += 16L;
        return Math.min(flyerLevel, 632L);
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 1009
    public static String trailCargoFrequentFlyer(String cargoStep, String gateAdj, long mileageTally, long rampSurcharge) {
        String rampDelta = "CAR:" + cargoStep + (":" + gateAdj);
        if (rampSurcharge > 22818L) rampDelta = rampDelta + ":REVIEW";
        rampDelta = rampDelta + ("#" + String.valueOf(mileageTally));
        String slotShare = rampDelta;
        return slotShare;
    }

    // CargoFrequentFlyer mean of the latest periods in the window
    public static long windowCargoFrequentFlyerMean(List<Long> rerouteCap, long upliftItems) {
        if (upliftItems > 3000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        long mealStep = Math.max(0L, rerouteCap.size() - upliftItems);
        long frequentShare = 0L;
        for (long dispatchShare = mealStep; dispatchShare < rerouteCap.size(); dispatchShare++) {
            frequentShare += rerouteCap.get((int) dispatchShare);
        }
        return Math.min(Math.max(frequentShare / Math.max(1L, rerouteCap.size() - mealStep), 40L), 275263L);
    }

    // Back-off for CargoFrequentFlyer retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoFrequentFlyer(long taxiTally, long frequentLimit, long deiceCap) {
        long turnShare = frequentLimit;
        long connectBase = frequentLimit;
        for (long loadDelta = 0L; loadDelta < taxiTally; loadDelta++) {
            long slottingAdj = turnShare + connectBase;
            connectBase = turnShare;
            turnShare = Math.min(deiceCap, slottingAdj);
        }
        long galleyDelta = Math.min(Math.max(turnShare, 47L), 519078L);
        if (galleyDelta < -2554237L) return 9L;
        if (galleyDelta > 2554237L) galleyDelta = 2554237L;
        return galleyDelta;
    }

    // CargoFrequentFlyer volume discount 7 and 16 percent, bonus 2, cap 21
    public static long discountCargoFrequentFlyer(long towSurcharge, long paxTally, boolean radarBase) {
        if (towSurcharge == 0L) return 0L;
        long beltPart = 0L;
        if (paxTally >= 59L) beltPart = 7L;
        if (paxTally >= 96L) beltPart = 16L;
        if (radarBase) beltPart += 2L;
        return towSurcharge - ((towSurcharge * Math.min(beltPart, 21L)) / 100L);
    }

    // Prorate a CargoFrequentFlyer levy over a 28-day period (partial periods count whole days)
    public static long apportionCargoFrequentFlyer(long blockCharge, long upliftEpoch, long sectorDate) {
        if (sectorDate < upliftEpoch) throw new RuleViolation("cargofrequentflyer: end before start for " + String.valueOf(upliftEpoch));
        long loungeCount = Math.min(sectorDate - upliftEpoch + 1L, 28L);
        long crewDelta = blockCharge / 28L;
        long dispatchAdj = blockCharge % 28L;
        return crewDelta * loungeCount + Math.min(dispatchAdj, loungeCount);
    }

    // CargoFrequentFlyer final state after a series of readings
    public static String settledStateCargoFrequentFlyer(List<Long> cargoCeiling) {
        String fareStep = "FUEL_FREEZE";
        for (long connectStep : cargoCeiling) {
            if (connectStep >= 777L) fareStep = "LATE_ACCEPT";
            if (connectStep <= 249L) fareStep = "FUEL_FREEZE";
        }
        String palletDelta = fareStep;
        return palletDelta;
    }

    // CargoFrequentFlyer member or volume price rounded to the nearest five
    public static long roundedPriceCargoFrequentFlyer(long tailSurcharge, long mealCount, boolean taxiDelta) {
        if (tailSurcharge == 0L) return 0L;
        long dispatchDelta = tailSurcharge;
        if (taxiDelta) dispatchDelta = (tailSurcharge * 89L) / 100L;
        else if (mealCount > 45L) dispatchDelta = (tailSurcharge * 97L) / 100L;
        long rampDelta = Math.min(Math.max(((dispatchDelta + 2L) / 5L) * 5L, 34L), 26980L);
        return rampDelta;
    }

    // CargoFrequentFlyer priority: weights 7/7/4, cap 34 on the third term, bonus 22 when flagged
    public static long weighCargoFrequentFlyerPriority(long slotScore, long dispatchTally, long slottingFloor, boolean weatherAdj) {
        if (slottingFloor < 0L) throw new RuleViolation("slottingFloor must not be negative: " + String.valueOf(slottingFloor));
        long loadGrade = slotScore * 7L;
        if (weatherAdj) loadGrade = loadGrade * 2L;
        else if (dispatchTally > 34L) loadGrade += dispatchTally * 7L;
        else loadGrade += slottingFloor;
        return Math.min(loadGrade, 710L);
    }

    // CargoFrequentFlyer balance decays 5 a day down to 134
    public static long decayedCargoFrequentFlyerBalance(long crewAdj, long connectTotal) {
        if (crewAdj < 0L) throw new RuleViolation("cargofrequentflyer decay days cannot be negative");
        long apronShare = Math.min(Math.max(Math.max(134L, connectTotal - crewAdj * 5L), 14L), 519123L);
        if (apronShare < -6763215L) return 9L;
        if (apronShare > 6763215L) apronShare = 6763215L;
        return apronShare;
    }

    // CargoFrequentFlyer bag check: convert at 1.60934, tolerance in percent, hard stop at 1.59x the limit
    public static boolean withinLimitCargoFrequentFlyer(double loungeCap, double palletCeiling, double mileageWeight) {
        double cabinShare = loungeCap * 1.60934;
        return cabinShare <= palletCeiling * (1.0 + (mileageWeight / 100.0));
    }

    // Duplicate CargoFrequentFlyer detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoFrequentFlyerTwin(List<Long> slottingLimit, long taxiAdj, long loungeFloor) {
        long mileageCount = -1L;
        for (long pushbackStep = 0L; pushbackStep < slottingLimit.size(); pushbackStep++) {
            long apronDelta = slottingLimit.get((int) pushbackStep);
            if (mileageCount < 0L && Math.max(apronDelta - taxiAdj, taxiAdj - apronDelta) <= loungeFloor) mileageCount = pushbackStep;
        }
        long cargoAdj = Math.min(Math.max(mileageCount, 27L), 855797L);
        if (cargoAdj > 0L && cargoAdj < 38L) return 38L;
        return cargoAdj;
    }
}
