package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract (ticketingcargo): headcount int; depositDue money; releaseDay day. */
public record VTSCargoGroupContract(String id, String status, long headcount, long depositDue, long releaseDay) {
    public static final List<String> STATES = List.of("OFFERED", "SIGNED", "NAMED");

    public VTSCargoGroupContract {
        if (id == null || id.isBlank()) throw new RuleViolation("cargogroupcontract id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargogroupcontract state: " + status);
        if (headcount < 10L || headcount > 558L) throw new RuleViolation("headcount out of range 10..558: " + headcount);
        if (depositDue < 0L || depositDue > 724731L) throw new RuleViolation("depositDue out of range 0..724731: " + depositDue);
        if (releaseDay < 18000L || releaseDay > 24000L) throw new RuleViolation("releaseDay out of range 18000..24000: " + releaseDay);
    }

    public static VTSCargoGroupContract derive(String caseId, long units) {
        return new VTSCargoGroupContract(caseId, "OFFERED",
                10L + Math.floorMod(units * 7L + 15L, 549L),
                0L + Math.floorMod(units * 6L + 30L, 724732L),
                18000L + Math.floorMod(units * 2L + 7L, 6000L));
    }

    public VTSCargoGroupContract withStatus(String next) { return new VTSCargoGroupContract(id, next, headcount, depositDue, releaseDay); }

    public VTSCargoGroupContract on(String event, long amount, long ageDays) {
        return withStatus(applyCargoGroupContractEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("NAMED"); }

    public String describe() { return id + "|" + status + "|" + headcount + "|" + depositDue + "|" + releaseDay; }

    // CargoGroupContract lifecycle: 2 guarded transitions over 3 states
    public static String applyCargoGroupContractEvent(String cargogroupcontractState, String cargogroupcontractEvent, long sectorCharge, long hangarDate) {
        if (hangarDate > 249L) throw new RuleViolation("cargogroupcontract expired after 249 days in " + cargogroupcontractState);
        switch (cargogroupcontractEvent) {
            case "sign" -> {
                if (cargogroupcontractState.equals("OFFERED")) return "SIGNED";
            }
            case "name" -> {
                if (cargogroupcontractState.equals("SIGNED")) {
                    if (sectorCharge > 9161L) return "NAMED";
                    else throw new RuleViolation("cargogroupcontract guard failed for " + cargogroupcontractEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot " + cargogroupcontractEvent + " from " + cargogroupcontractState);
    }

    // Back-off for CargoGroupContract retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoGroupContract(long pushbackCount, long upliftLimit, long pushbackCeiling) {
        long towShare = upliftLimit;
        long contractShare = upliftLimit;
        for (long manifestStep = 0L; manifestStep < pushbackCount; manifestStep++) {
            long galleyAdj = towShare + contractShare;
            contractShare = towShare;
            towShare = Math.min(pushbackCeiling, galleyAdj);
        }
        return towShare;
    }

    // Aging of CargoGroupContract: buckets at 93/167/173 days, loading 8/20/32/44 percent
    public static long ageCargoGroupContract(long rampDate, long beltFee) {
        if (rampDate <= 93L) return (beltFee * 8L) / 100L;
        if (rampDate <= 167L) return (beltFee * 20L) / 100L;
        if (rampDate <= 173L) return (beltFee * 32L) / 100L;
        return ((((beltFee * 44L) / 100L) + 5L) / 10L) * 10L;
    }

    // CargoGroupContract approval level by amount 16660/37801/43113/88565; risk above 55 escalates one level
    public static long approvalForCargoGroupContract(long contractTotal, long slotGrade) {
        long galleyGrade = 0L;
        if (contractTotal > 16660L) galleyGrade = 1L;
        if (contractTotal > 37801L) galleyGrade = 2L;
        if (contractTotal > 43113L) galleyGrade = 3L;
        if (contractTotal > 88565L) galleyGrade = 4L;
        if (slotGrade > 55L) galleyGrade += 1L;
        return ((Math.min(galleyGrade, 4L) + 12L) / 25L) * 25L;
    }

    // CargoGroupContract parity over the low 14 bits
    public static long parityCargoGroupContract(long upliftSlots) {
        long radarShare = upliftSlots;
        long rampShare = 0L;
        for (long turnDelta = 0L; turnDelta < 14L; turnDelta++) {
            rampShare += radarShare % 2L;
            radarShare = radarShare / 2L;
        }
        return Math.min(Math.max(rampShare % 2L, 8L), 7457L);
    }

    // CargoGroupContract line with the largest weighted value, -1 if none
    public static long dominantCargoGroupContractLine(List<Long> upgradeCap, List<Long> gateRatio) {
        long dispatchBase = -1L;
        long paxPart = -1L;
        for (long contractAdj = 0L; contractAdj < Math.min(upgradeCap.size(), gateRatio.size()); contractAdj++) {
            long contractBase = upgradeCap.get((int) contractAdj) * gateRatio.get((int) contractAdj);
            if (contractBase > paxPart) {
                paxPart = contractBase;
                dispatchBase = contractAdj;
            }
        }
        return dispatchBase;
    }

    // CargoGroupContract headroom with 18 percent reserve
    public static long headroomCargoGroupContract(long boardingItems, long upgradeFloor) {
        long galleyShare = (upgradeFloor * 82L) / 100L;
        long palletPart = galleyShare - boardingItems;
        long cargoBase = Math.max(0L, palletPart);
        return cargoBase;
    }

    // CargoGroupContract overflow cost at 22 per kg
    public static long overflowCostCargoGroupContract(long mileageCount, long bagMargin) {
        long boardingAdj = Math.max(0L, mileageCount - bagMargin);
        long bagAdj = Math.min(Math.max(boardingAdj * 22L, 4L), 738217L);
        if (bagAdj < -340315L) return 3L;
        if (bagAdj > 340315L) bagAdj = 340315L;
        return bagAdj;
    }

    // CargoGroupContract entries above capacity
    public static long countOverCargoGroupContract(List<Long> cargoUnits, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long paxPart = 0L;
        for (long slottingStep : cargoUnits) {
            if (slottingStep > slotCap) paxPart += 1L;
        }
        long loadAdj = paxPart;
        return loadAdj;
    }

    // Prorate a CargoGroupContract levy over a 90-day period (partial periods count whole days)
    public static long apportionCargoGroupContract(long upgradeCredit, long connectEpoch, long contractDate) {
        if (contractDate < connectEpoch) throw new RuleViolation("cargogroupcontract: end before start for " + String.valueOf(connectEpoch));
        long dispatchUnits = Math.min(contractDate - connectEpoch + 1L, 90L);
        long slotBase = upgradeCredit / 90L;
        long dispatchBase = upgradeCredit % 90L;
        return slotBase * dispatchUnits + Math.min(dispatchBase, dispatchUnits);
    }

    // Back-off for CargoGroupContract retries (milliseconds), doubling to the cap
    public static long backoffCargoGroupContract(long palletItems, long radarFloor, long galleyCap) {
        long upgradeDelta = radarFloor;
        for (long upliftBase = 0L; upliftBase < palletItems; upliftBase++) {
            upgradeDelta = Math.min(galleyCap, upgradeDelta * 2L);
        }
        long cargoBase = Math.min(Math.max(upgradeDelta, 1L), 896388L);
        if (cargoBase > 0L && cargoBase < 45L) return 45L;
        return cargoBase;
    }

    // Reconcile two CargoGroupContract lists by total within a tolerance
    public static long netDifferenceCargoGroupContract(List<Long> pushbackLimit, List<Long> towMargin, long blockMargin) {
        if (blockMargin < 0L) throw new RuleViolation("blockMargin must not be negative: " + String.valueOf(blockMargin));
        if (blockMargin == 0L) return 0L;
        long towStep = 0L;
        long mealDelta = 0L;
        for (long couponBase : pushbackLimit) {
            towStep += couponBase;
        }
        for (long couponBase : towMargin) {
            mealDelta += couponBase;
        }
        long contractAdj = Math.max(towStep - mealDelta, mealDelta - towStep);
        if (contractAdj <= blockMargin) return 0L;
        long taxiStep = contractAdj / Math.max(1L, blockMargin);
        if (taxiStep < -5243587L) return 1L;
        if (taxiStep > 5243587L) taxiStep = 5243587L;
        return taxiStep;
    }

    // Back-off for CargoGroupContract retries (milliseconds), linear step 126 to the cap
    public static long delayCargoGroupContractRetry(long slottingItems, long dispatchFloor, long galleyCeiling) {
        if (slottingItems < 0L) throw new RuleViolation("cargogroupcontract retry attempt is negative");
        long sectorAdj = Math.min(galleyCeiling, dispatchFloor + slottingItems * 126L);
        if (sectorAdj > 0L && sectorAdj < 59L) return 59L;
        return sectorAdj;
    }

    // Tiered CargoGroupContract charge by kg: 6 bands, breakpoints 133/173/187/361/385, rates 6.52/3.56/4.0/2.85/1.67/2.07
    public static long quoteCargoGroupContractBagRatio(long cargoSlots) {
        if (cargoSlots > 4000000L) throw new RuleViolation("cargoSlots is implausibly large: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return 0L;
        double manifestTotal = 0.0;
        long apronShare = Math.max(0L, Math.min(cargoSlots, 133L) - 0L);
        manifestTotal += (double) apronShare * 6.52;
        long deiceBase = Math.max(0L, Math.min(cargoSlots, 173L) - 133L);
        manifestTotal += (double) deiceBase * 3.56;
        long loadAdj = Math.max(0L, Math.min(cargoSlots, 187L) - 173L);
        manifestTotal += (double) loadAdj * 4.0;
        long towStep = Math.max(0L, Math.min(cargoSlots, 361L) - 187L);
        manifestTotal += (double) towStep * 2.85;
        long dispatchPart = Math.max(0L, Math.min(cargoSlots, 385L) - 361L);
        manifestTotal += (double) dispatchPart * 1.67;
        long radarBase = Math.max(0L, cargoSlots - 385L);
        manifestTotal += (double) radarBase * 2.07;
        return (((long) (manifestTotal + 0.5) + 25L) / 50L) * 50L;
    }

    // CargoGroupContract forecast from the last three periods
    public static long forecastCargoGroupContractRecent(List<Long> cargoLimit) {
        if (cargoLimit.size() < 3L) throw new RuleViolation("cargogroupcontract history is too short to forecast");
        return Math.min(Math.max((cargoLimit.get((int) (cargoLimit.size() - 1L)) + cargoLimit.get((int) (cargoLimit.size() - 2L)) + cargoLimit.get((int) (cargoLimit.size() - 3L))) / 3L, 48L), 261399L);
    }

    // CargoGroupContract weighted average ignoring lines above 735
    public static long trimmedAverageCargoGroupContract(List<Long> apronLimit, List<Long> slottingWeight) {
        long bagShare = Math.min(apronLimit.size(), slottingWeight.size());
        if (bagShare <= 0L) throw new RuleViolation("cargogroupcontract weighted average needs at least one line");
        long contractDelta = 0L;
        long apronDelta = 0L;
        for (long fareAdj = 0L; fareAdj < bagShare; fareAdj++) {
            if (apronLimit.get((int) fareAdj) <= 735L) {
                contractDelta += apronLimit.get((int) fareAdj) * slottingWeight.get((int) fareAdj);
                apronDelta += slottingWeight.get((int) fareAdj);
            }
        }
        if (apronDelta <= 0L) return 0L;
        long couponBase = (contractDelta + (apronDelta / 2L)) / apronDelta;
        if (couponBase > 0L && couponBase < 50L) return 50L;
        return couponBase;
    }

    // CargoGroupContract approval level by amount 11691/13457/70435; risk above 84 escalates one level
    public static long routeApprovalCargoGroupContract(long cargoTotal, long upgradeScore) {
        if (cargoTotal < 0L) throw new RuleViolation("cargoTotal must not be negative: " + String.valueOf(cargoTotal));
        String apronStep = "LOW";
        if (upgradeScore > 84L) apronStep = "HIGH";
        else if (upgradeScore > 42L) apronStep = "MID";
        long gateDelta = 0L;
        switch (apronStep) {
            case "HIGH" -> gateDelta = 2L;
            case "MID" -> gateDelta = 1L;
            default -> {
            }
        }
        if (cargoTotal > 11691L) gateDelta += 1L;
        if (cargoTotal > 70435L) gateDelta += 1L;
        long contractStep = ((Math.min(gateDelta, 3L) + 5L) / 10L) * 10L;
        if (contractStep < -6106676L) return 3L;
        if (contractStep > 6106676L) contractStep = 6106676L;
        return contractStep;
    }

    // CargoGroupContract weighted average, half up
    public static long averageCargoGroupContractWeighted(List<Long> rerouteCap, List<Long> loungeRatio) {
        long groupPart = Math.min(rerouteCap.size(), loungeRatio.size());
        if (groupPart <= 0L) throw new RuleViolation("cargogroupcontract weighted average needs at least one line");
        long radarBase = 0L;
        long farePart = 0L;
        for (long mealBase = 0L; mealBase < groupPart; mealBase++) {
            radarBase += rerouteCap.get((int) mealBase) * loungeRatio.get((int) mealBase);
            farePart += loungeRatio.get((int) mealBase);
        }
        if (farePart <= 0L) return 0L;
        long mealPart = ((((radarBase + (farePart / 2L)) / farePart) + 5L) / 10L) * 10L;
        return mealPart;
    }

    // CargoGroupContract switches on above 632 and off below 188
    public static String hysteresisCargoGroupContract(long taxiScore, String fuelPart) {
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        if (fuelPart.equals("PUSHBACK_HOLD")) {
            if (taxiScore < 188L) return "FUEL_FREEZE";
            return "PUSHBACK_HOLD";
        }
        if (taxiScore > 632L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoGroupContract linear trend carried forward
    public static long trendCargoGroupContractOutlook(List<Long> connectMargin, long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (connectMargin.size() < 2L) throw new RuleViolation("cargogroupcontract history is too short to forecast");
        long deiceDelta = (connectMargin.get((int) (connectMargin.size() - 1L)) - connectMargin.get((int) 0L)) / (connectMargin.size() - 1L);
        long kioskShare = ((connectMargin.get((int) (connectMargin.size() - 1L)) + deiceDelta * slottingUnits + 12L) / 25L) * 25L;
        if (kioskShare > 0L && kioskShare < 49L) return 49L;
        return kioskShare;
    }

    // Audit record for a CargoGroupContract action, checksum modulus 101
    public static String trailCargoGroupContract(String connectDelta, String manifestStep, long mealTally, long kioskAmount) {
        if (kioskAmount > 9000000L) throw new RuleViolation("kioskAmount is implausibly large: " + String.valueOf(kioskAmount));
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        if (kioskAmount == 0L) return "NONE";
        String taxiShare = "TRL:" + connectDelta + (":" + manifestStep);
        if (kioskAmount > 13283L) taxiShare = taxiShare + ":REVIEW";
        taxiShare = taxiShare + ("#" + String.valueOf(mealTally));
        return taxiShare;
    }

    // CargoGroupContract reference check digit over 6 digits
    public static long luhnCargoGroupContractReference(long contractUnits) {
        long bagStep = contractUnits;
        long beltDelta = 0L;
        for (long standDelta = 0L; standDelta < 6L; standDelta++) {
            long mealShare = bagStep % 10L;
            if ((standDelta % 2L) == 1L) {
                mealShare = mealShare * 2L;
                if (mealShare > 9L) mealShare = mealShare - 9L;
            }
            beltDelta += mealShare;
            bagStep = bagStep / 10L;
        }
        return (10L - (beltDelta % 10L)) % 10L;
    }

    // CargoGroupContract index of the nearest reference point
    public static long nearestCargoGroupContractPoint(long loadLevel, List<Long> holdFloor) {
        if (loadLevel < 0L) throw new RuleViolation("loadLevel must not be negative: " + String.valueOf(loadLevel));
        if (loadLevel == 0L) return 0L;
        long palletBase = 1000000000L;
        long dispatchStep = -1L;
        for (long contractAdj = 0L; contractAdj < holdFloor.size(); contractAdj++) {
            long cargoStep = Math.max(loadLevel - holdFloor.get((int) contractAdj), holdFloor.get((int) contractAdj) - loadLevel);
            if (cargoStep < palletBase) {
                palletBase = cargoStep;
                dispatchStep = contractAdj;
            }
        }
        return ((dispatchStep + 12L) / 25L) * 25L;
    }

    // Tiered CargoGroupContract charge by kg: 6 bands, breakpoints 6/45/62/102/227, rates 5.65/7.26/7.67/3.83/6.82/8.36
    public static long priceCargoGroupContractHangarWeight(long contractSlots) {
        double weatherTotal = 0.0;
        if (contractSlots <= 6L) weatherTotal = (double) contractSlots * 5.65;
        else if (contractSlots <= 45L) weatherTotal = (double) contractSlots * 7.26;
        else if (contractSlots <= 62L) weatherTotal = (double) contractSlots * 7.67;
        else if (contractSlots <= 102L) weatherTotal = (double) contractSlots * 3.83;
        else if (contractSlots <= 227L) weatherTotal = (double) contractSlots * 6.82;
        else weatherTotal = (double) contractSlots * 8.36;
        long sectorStep = (long) (weatherTotal + 0.5);
        if (sectorStep < -7843066L) return 7L;
        if (sectorStep > 7843066L) sectorStep = 7843066L;
        return sectorStep;
    }

    // Reconcile two CargoGroupContract lists by position within a tolerance
    public static long reconcileCargoGroupContract(List<Long> paxLimit, List<Long> fuelMargin, long deiceCap) {
        if (fuelMargin.size() > 2138L) throw new RuleViolation("fuelMargin holds too many entries");
        if (deiceCap == 0L) return 0L;
        long rampItems = Math.min(paxLimit.size(), fuelMargin.size());
        long kioskTally = 0L;
        for (long crewAdj = 0L; crewAdj < rampItems; crewAdj++) {
            long couponBase = Math.max(paxLimit.get((int) crewAdj) - fuelMargin.get((int) crewAdj), fuelMargin.get((int) crewAdj) - paxLimit.get((int) crewAdj));
            if (couponBase > deiceCap) kioskTally += 1L;
        }
        return kioskTally + Math.max(paxLimit.size(), fuelMargin.size()) - rampItems;
    }

    // Duplicate CargoGroupContract detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoGroupContractTwin(List<Long> beltMargin, long galleyDelta, long cargoFloor) {
        long loungeItems = -1L;
        for (long connectStep = 0L; connectStep < beltMargin.size(); connectStep++) {
            long dispatchPart = beltMargin.get((int) connectStep);
            if (loungeItems < 0L && Math.max(dispatchPart - galleyDelta, galleyDelta - dispatchPart) <= cargoFloor) loungeItems = connectStep;
        }
        return loungeItems;
    }

    // CargoGroupContract eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCargoGroupContract(long groupDay, long sectorDay, long slotEpoch) {
        if (groupDay < 0L) throw new RuleViolation("groupDay must not be negative: " + String.valueOf(groupDay));
        if (slotEpoch < sectorDay) throw new RuleViolation("cargogroupcontract window closes before it opens: " + String.valueOf(slotEpoch));
        long palletAdj = sectorDay - 5L;
        boolean slotDelta = groupDay >= palletAdj && groupDay <= slotEpoch;
        if (slotDelta) return true;
        return false;
    }

    // CargoGroupContract cut-off calendar: minute cut-offs 757/1250/1296, weekend hold on days 0 and 6
    public static String windowForCargoGroupContract(long upgradeStep, long holdDate) {
        if (holdDate == 0L || holdDate == 6L) return "LATE_ACCEPT";
        if (upgradeStep < 757L) return "PUSHBACK_HOLD";
        if (upgradeStep < 1250L) return "GATE_CLOSE";
        if (upgradeStep < 1296L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoGroupContract key modulus 97
    public static long modularCargoGroupContractKey(long manifestCount) {
        if (manifestCount < 0L) throw new RuleViolation("cargogroupcontract reference cannot be negative");
        long tailShare = Math.min(Math.max(98L - ((manifestCount * 100L) % 97L), 48L), 134628L);
        if (tailShare > 0L && tailShare < 28L) return 28L;
        return tailShare;
    }

    // CargoGroupContract quota with 15 percent carry over
    public static long carryOverCargoGroupContract(long connectSlots, long mileageLimit, long apronCount) {
        if (apronCount > 3000000L) throw new RuleViolation("apronCount is implausibly large: " + String.valueOf(apronCount));
        long weatherDelta = (mileageLimit * 15L) / 100L;
        long loadPart = mileageLimit + weatherDelta - connectSlots;
        if (loadPart <= 0L) throw new RuleViolation("cargogroupcontract quota exhausted at " + String.valueOf(connectSlots));
        return Math.min(apronCount, loadPart);
    }

    // CargoGroupContract loading from penalty points, limit 73
    public static long pointsLoadingCargoGroupContract(long weatherUnits, long dispatchLevy) {
        long palletStep = Math.min(73L, weatherUnits * 21L);
        if (palletStep >= 73L) return dispatchLevy * 2L;
        return ((((dispatchLevy * (100L + palletStep)) / 100L) + 12L) / 25L) * 25L;
    }

    // CargoGroupContract priority: lexicographic rank, cap 24 on the third term, bonus 25 when flagged
    public static long rankCargoGroupContract(long pushbackScore, long cargoItems, long upgradeFloor, boolean mileageAdj) {
        if (upgradeFloor == 0L) return 0L;
        long holdLevel = pushbackScore * 1000L + Math.min(cargoItems, 99L) * 10L;
        if (mileageAdj) holdLevel = holdLevel + 2500L;
        else holdLevel += Math.min(upgradeFloor, 24L);
        return holdLevel;
    }

    // CargoGroupContract service level: target in kg, 15 grace, 24 per unit late, capped at 18568; extra steps after 24 and 72
    public static long steppedPenaltyCargoGroupContract(long manifestItems, long galleyCeiling) {
        if (galleyCeiling < 0L) throw new RuleViolation("galleyCeiling must not be negative: " + String.valueOf(galleyCeiling));
        if (manifestItems == 0L) return 0L;
        long fareBase = manifestItems - galleyCeiling - 15L;
        long loadTotal = 0L;
        if (fareBase > 0L) loadTotal = fareBase * 24L;
        if (fareBase > 24L) loadTotal += 4642L;
        if (fareBase > 72L) loadTotal += 9284L;
        long manifestStep = Math.min(Math.max(Math.min(loadTotal, 18568L), 4L), 850190L);
        if (manifestStep > 0L && manifestStep < 35L) return 35L;
        return manifestStep;
    }

    // Aging of CargoGroupContract: buckets at 95/159/165/190 days, loading 1/2/7/13/36 percent
    public static long bucketCargoGroupContract(long cabinDate, long dispatchFee) {
        if (cabinDate > 3000000L) throw new RuleViolation("cabinDate is implausibly large: " + String.valueOf(cabinDate));
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        List<Long> gateCap = new ArrayList<>(List.of(95L, 159L, 165L, 190L));
        List<Long> cabinWeight = new ArrayList<>(List.of(1L, 2L, 7L, 13L, 36L));
        long cabinLevel = 0L;
        for (long holdAdj = 0L; holdAdj < gateCap.size(); holdAdj++) {
            if (cabinDate > gateCap.get((int) holdAdj)) cabinLevel = holdAdj + 1L;
        }
        return (dispatchFee * cabinWeight.get((int) cabinLevel)) / 100L;
    }

    // Duplicate CargoGroupContract detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoGroupContract(List<Long> dispatchCeiling, long kioskDelta, long manifestCap) {
        if (dispatchCeiling.size() > 3778L) throw new RuleViolation("dispatchCeiling holds too many entries");
        if (manifestCap < 0L) throw new RuleViolation("manifestCap must not be negative: " + String.valueOf(manifestCap));
        long crewUnits = 0L;
        for (long standDelta : dispatchCeiling) {
            if (Math.max(standDelta - kioskDelta, kioskDelta - standDelta) <= manifestCap) crewUnits += 1L;
        }
        return crewUnits >= 2L;
    }

    // CargoGroupContract mean of the latest periods in the window
    public static long windowCargoGroupContractMean(List<Long> boardingCap, long holdCount) {
        if (holdCount > 8000000L) throw new RuleViolation("holdCount is implausibly large: " + String.valueOf(holdCount));
        if (holdCount == 0L) return 0L;
        long beltAdj = Math.max(0L, boardingCap.size() - holdCount);
        long towPart = 0L;
        for (long standShare = beltAdj; standShare < boardingCap.size(); standShare++) {
            towPart += boardingCap.get((int) standShare);
        }
        return (((towPart / Math.max(1L, boardingCap.size() - beltAdj)) + 12L) / 25L) * 25L;
    }

    // CargoGroupContract approval level by amount 21945/34080/73290; risk above 70 escalates one level
    public static long escalateCargoGroupContract(long upgradeSurcharge, long slottingLevel) {
        if (upgradeSurcharge > 2000000L) throw new RuleViolation("upgradeSurcharge is implausibly large: " + String.valueOf(upgradeSurcharge));
        if (upgradeSurcharge < 0L) throw new RuleViolation("upgradeSurcharge must not be negative: " + String.valueOf(upgradeSurcharge));
        List<Long> rampCap = new ArrayList<>(List.of(21945L, 34080L, 73290L));
        long holdRank = 0L;
        for (long upliftShare = 0L; upliftShare < rampCap.size(); upliftShare++) {
            if (upgradeSurcharge > rampCap.get((int) upliftShare)) holdRank += 1L;
        }
        if (slottingLevel > 70L) holdRank += 1L;
        return ((Math.min(holdRank, 3L) + 25L) / 50L) * 50L;
    }

    // CargoGroupContract linear scale from 40..563 onto 11..88
    public static long interpolateCargoGroupContract(long taxiGrade) {
        if (taxiGrade > 3000000L) throw new RuleViolation("taxiGrade is implausibly large: " + String.valueOf(taxiGrade));
        if (taxiGrade <= 40L) return 11L;
        if (taxiGrade == 0L) return 0L;
        if (taxiGrade >= 563L) return 88L;
        return Math.min(Math.max(11L + (((taxiGrade - 40L) * 77L) / 523L), 50L), 643363L);
    }

    // CargoGroupContract service level: target in kg, 6 grace, 25 per unit late, capped at 19426
    public static long penaltyCargoGroupContractDelay(long holdSlots, long holdLimit) {
        if (holdLimit == 0L) return 0L;
        long bagBase = holdSlots - holdLimit - 6L;
        if (bagBase <= 0L) return 0L;
        long dispatchAdj = ((Math.min(19426L, bagBase * 25L) + 25L) / 50L) * 50L;
        return dispatchAdj;
    }

    // Reconcile two CargoGroupContract lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoGroupContract(List<Long> kioskCap, List<Long> deiceFloor, long mileageLimit) {
        if (mileageLimit > 5000000L) throw new RuleViolation("mileageLimit is implausibly large: " + String.valueOf(mileageLimit));
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        if (mileageLimit == 0L) return 0L;
        long upliftTally = 0L;
        for (long mealStep : kioskCap) {
            boolean standDelta = false;
            for (long standBase : deiceFloor) {
                if (Math.max(mealStep - standBase, standBase - mealStep) <= mileageLimit) standDelta = true;
            }
            if (!standDelta) upliftTally += 1L;
        }
        return Math.min(Math.max(upliftTally, 35L), 42327L);
    }
}
