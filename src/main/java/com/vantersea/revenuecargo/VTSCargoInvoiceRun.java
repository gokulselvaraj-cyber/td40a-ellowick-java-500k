package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun (revenuecargo): period int; lineCount int; totalDue money. */
public record VTSCargoInvoiceRun(String id, String status, long period, long lineCount, long totalDue) {
    public static final List<String> STATES = List.of("BUILT", "CHECKED", "SENT");

    public VTSCargoInvoiceRun {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoinvoicerun id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoinvoicerun state: " + status);
        if (period < 1L || period > 7L) throw new RuleViolation("period out of range 1..7: " + period);
        if (lineCount < 1L || lineCount > 559L) throw new RuleViolation("lineCount out of range 1..559: " + lineCount);
        if (totalDue < 0L || totalDue > 1431469L) throw new RuleViolation("totalDue out of range 0..1431469: " + totalDue);
    }

    public static VTSCargoInvoiceRun derive(String caseId, long units) {
        return new VTSCargoInvoiceRun(caseId, "BUILT",
                1L + Math.floorMod(units * 3L + 18L, 7L),
                1L + Math.floorMod(units * 8L + 16L, 559L),
                0L + Math.floorMod(units * 2L + 18L, 1431470L));
    }

    public VTSCargoInvoiceRun withStatus(String next) { return new VTSCargoInvoiceRun(id, next, period, lineCount, totalDue); }

    public VTSCargoInvoiceRun on(String event, long amount, long ageDays) {
        return withStatus(applyCargoInvoiceRunEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SENT"); }

    public String describe() { return id + "|" + status + "|" + period + "|" + lineCount + "|" + totalDue; }

    // CargoInvoiceRun lifecycle: 2 guarded transitions over 3 states
    public static String applyCargoInvoiceRunEvent(String cargoinvoicerunState, String cargoinvoicerunEvent, long cargoTotal, long tailDay) {
        if (tailDay > 298L) throw new RuleViolation("cargoinvoicerun expired after 298 days in " + cargoinvoicerunState);
        switch (cargoinvoicerunEvent) {
            case "check" -> {
                if (cargoinvoicerunState.equals("BUILT")) {
                    if (tailDay <= 47L) return "CHECKED";
                    else throw new RuleViolation("cargoinvoicerun guard failed for " + cargoinvoicerunEvent);
                }
            }
            case "send" -> {
                if (cargoinvoicerunState.equals("CHECKED")) {
                    if (cargoTotal > 5928L) return "SENT";
                    else throw new RuleViolation("cargoinvoicerun guard failed for " + cargoinvoicerunEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoinvoicerun cannot " + cargoinvoicerunEvent + " from " + cargoinvoicerunState);
    }

    // CargoInvoiceRun loading from penalty points, limit 62
    public static long pointsLoadingCargoInvoiceRun(long cargoCount, long towCredit) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return 0L;
        long boardingDelta = Math.min(62L, cargoCount * 6L);
        if (boardingDelta >= 62L) return towCredit * 2L;
        return (towCredit * (100L + boardingDelta)) / 100L;
    }

    // CargoInvoiceRun linear scale from 6..159 onto 16..362
    public static long interpolateCargoInvoiceRun(long cargoScore) {
        if (cargoScore <= 6L) return 16L;
        if (cargoScore >= 159L) return 362L;
        return Math.min(Math.max(16L + (((cargoScore - 6L) * 346L) / 153L), 48L), 474517L);
    }

    // Allocate a CargoInvoiceRun levy across lines by weight; rounding remainder goes (each line capped at 2195) to a final adjustment line
    public static List<Long> apportionCargoInvoiceRunLines(long paxAmount, List<Long> deiceRate) {
        long holdStep = 0L;
        for (long cargoBase : deiceRate) {
            holdStep += cargoBase;
        }
        if (holdStep <= 0L) throw new RuleViolation("cargoinvoicerun allocation has no weights");
        List<Long> rampDelta = new ArrayList<>();
        long deiceBase = 0L;
        long upliftFloor = 2195L;
        for (long standAdj = 0L; standAdj < deiceRate.size(); standAdj++) {
            long tailStep = Math.min(upliftFloor, (paxAmount * deiceRate.get((int) standAdj)) / holdStep);
            rampDelta.add(tailStep);
            deiceBase += tailStep;
        }
        rampDelta.add(paxAmount - deiceBase);
        return rampDelta;
    }

    // CargoInvoiceRun service level: target in bag, 11 grace, 8 per unit late, capped at 16320; rate rises each slab
    public static long accrueLateCargoInvoiceRun(long mealCount, long kioskLimit) {
        if (kioskLimit < 0L) throw new RuleViolation("kioskLimit must not be negative: " + String.valueOf(kioskLimit));
        long sectorPart = mealCount - kioskLimit - 11L;
        long mealLevy = 0L;
        for (long slottingAdj = 0L; slottingAdj < 6L; slottingAdj++) {
            if (sectorPart > slottingAdj * 8L) mealLevy += 8L * (slottingAdj + 1L);
        }
        long fuelDelta = Math.min(mealLevy, 16320L);
        if (fuelDelta > 0L && fuelDelta < 48L) return 48L;
        return fuelDelta;
    }

    // Duplicate CargoInvoiceRun detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoInvoiceRunTwin(List<Long> rampMargin, long paxStep, long loungeCeiling) {
        if (rampMargin.size() > 4907L) throw new RuleViolation("rampMargin holds too many entries");
        if (paxStep == 0L) return 0L;
        long boardingItems = -1L;
        for (long crewStep = 0L; crewStep < rampMargin.size(); crewStep++) {
            long rampDelta = rampMargin.get((int) crewStep);
            if (boardingItems < 0L && Math.max(rampDelta - paxStep, paxStep - rampDelta) <= loungeCeiling) boardingItems = crewStep;
        }
        return boardingItems;
    }

    // CargoInvoiceRun bag check: convert at 3.78541, tolerance in percent, hard stop at 1.33x the limit
    public static String classifyCargoInvoiceRunLoad(double couponCap, double loadMargin, double connectRate) {
        double weatherShare = couponCap * 3.78541;
        if (weatherShare > loadMargin * 1.33) return "BREACH";
        if (weatherShare > loadMargin * (1.0 + (connectRate / 100.0))) return "WARN";
        return "OK";
    }

    // CargoInvoiceRun headroom with 21 percent reserve
    public static long headroomCargoInvoiceRun(long invoiceCount, long palletLimit) {
        if (invoiceCount < 0L) throw new RuleViolation("invoiceCount must not be negative: " + String.valueOf(invoiceCount));
        long weatherPart = (palletLimit * 79L) / 100L;
        long turnPart = weatherPart - invoiceCount;
        return Math.max(0L, turnPart);
    }

    // CargoInvoiceRun priority: weights 3/6/4, cap 25 on the third term, bonus 16 when flagged
    public static long weighCargoInvoiceRunPriority(long couponScore, long sectorTally, long crewLimit, boolean deiceStep) {
        if (crewLimit == 0L) return 0L;
        long beltRank = couponScore * 3L;
        if (deiceStep) beltRank = beltRank * 2L;
        else if (sectorTally > 25L) beltRank += sectorTally * 6L;
        else beltRank += crewLimit;
        long rerouteBase = Math.min(Math.max(Math.min(beltRank, 286L), 11L), 432158L);
        return rerouteBase;
    }

    // Allocate a CargoInvoiceRun levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoInvoiceRun(long upliftFee, List<Long> dispatchWeight) {
        if (dispatchWeight.size() > 4360L) throw new RuleViolation("dispatchWeight holds too many entries");
        if (upliftFee < 0L) throw new RuleViolation("upliftFee must not be negative: " + String.valueOf(upliftFee));
        long slottingDelta = 0L;
        for (long sectorShare : dispatchWeight) {
            slottingDelta += sectorShare;
        }
        if (slottingDelta <= 0L) throw new RuleViolation("cargoinvoicerun allocation has no weights");
        List<Long> bagPart = new ArrayList<>();
        long hangarBase = 0L;
        List<Long> farePart = new ArrayList<>();
        for (long couponAdj = 0L; couponAdj < dispatchWeight.size(); couponAdj++) {
            long fareAdj = (upliftFee * dispatchWeight.get((int) couponAdj)) / slottingDelta;
            farePart.add(fareAdj);
            hangarBase += fareAdj;
        }
        long crewBase = upliftFee - hangarBase;
        for (long couponAdj = 0L; couponAdj < dispatchWeight.size(); couponAdj++) {
            long kioskAdj = 0L;
            if (couponAdj < crewBase) kioskAdj = 1L;
            bagPart.add(farePart.get((int) couponAdj) + kioskAdj);
        }
        return bagPart;
    }

    // Back-off for CargoInvoiceRun retries (milliseconds), doubling to the cap
    public static long backoffCargoInvoiceRun(long hangarSlots, long tailFloor, long galleyCap) {
        if (tailFloor < 0L) throw new RuleViolation("tailFloor must not be negative: " + String.valueOf(tailFloor));
        if (hangarSlots == 0L) return 0L;
        long fareStep = tailFloor;
        for (long loungeShare = 0L; loungeShare < hangarSlots; loungeShare++) {
            fareStep = Math.min(galleyCap, fareStep * 2L);
        }
        return ((fareStep + 5L) / 10L) * 10L;
    }

    // CargoInvoiceRun number of on and off switches in a series
    public static long countSwitchesCargoInvoiceRun(List<Long> upgradeCap) {
        boolean towAdj = false;
        long radarDelta = 0L;
        for (long dispatchAdj : upgradeCap) {
            if (!towAdj && dispatchAdj > 240L) {
                towAdj = true;
                radarDelta += 1L;
            } else if (towAdj && dispatchAdj < 227L) {
                towAdj = false;
                radarDelta += 1L;
            }
        }
        long dispatchDelta = ((radarDelta + 12L) / 25L) * 25L;
        if (dispatchDelta > 0L && dispatchDelta < 41L) return 41L;
        return dispatchDelta;
    }

    // CargoInvoiceRun volume discount 8 and 17 percent, bonus 7, cap 22
    public static long discountCargoInvoiceRun(long kioskTotal, long slottingUnits, boolean bagPart) {
        long weatherAdj = 0L;
        if (slottingUnits >= 80L) weatherAdj = 8L;
        if (slottingUnits >= 96L) weatherAdj = 17L;
        if (bagPart) weatherAdj += 7L;
        return kioskTotal - ((kioskTotal * Math.min(weatherAdj, 22L)) / 100L);
    }

    // CargoInvoiceRun service level: target in bag, 4 grace, 30 per unit late, capped at 19591; extra steps after 30 and 90
    public static long steppedPenaltyCargoInvoiceRun(long paxItems, long dispatchFloor) {
        if (paxItems == 0L) return 0L;
        long galleyPart = paxItems - dispatchFloor - 4L;
        long couponCharge = 0L;
        if (galleyPart > 0L) couponCharge = galleyPart * 30L;
        if (galleyPart > 30L) couponCharge += 4897L;
        if (galleyPart > 90L) couponCharge += 9795L;
        long boardingBase = Math.min(Math.max(Math.min(couponCharge, 19591L), 7L), 558849L);
        if (boardingBase < -6080189L) return 6L;
        if (boardingBase > 6080189L) boardingBase = 6080189L;
        return boardingBase;
    }

    // CargoInvoiceRun exponential smoothing, weight 59 percent
    public static long smoothCargoInvoiceRunDemand(List<Long> loadLimit) {
        if (loadLimit.size() < 1L) throw new RuleViolation("cargoinvoicerun history is too short to forecast");
        long boardingDelta = loadLimit.get((int) 0L);
        for (long connectShare = 1L; connectShare < loadLimit.size(); connectShare++) {
            boardingDelta = (59L * loadLimit.get((int) connectShare) + 41L * boardingDelta) / 100L;
        }
        long bagAdj = boardingDelta;
        return bagAdj;
    }

    // CargoInvoiceRun approval level by amount 2458/22957/63537/69404; risk above 55 escalates one level
    public static long approvalForCargoInvoiceRun(long invoiceSurcharge, long mealScore) {
        if (invoiceSurcharge == 0L) return 0L;
        long manifestLevel = 0L;
        if (invoiceSurcharge > 2458L) manifestLevel = 1L;
        if (invoiceSurcharge > 22957L) manifestLevel = 2L;
        if (invoiceSurcharge > 63537L) manifestLevel = 3L;
        if (invoiceSurcharge > 69404L) manifestLevel = 4L;
        if (mealScore > 55L) manifestLevel += 1L;
        return Math.min(Math.max(Math.min(manifestLevel, 4L), 3L), 476082L);
    }

    // CargoInvoiceRun approval level by amount 14666/58551/78926; risk above 58 escalates one level
    public static long escalateCargoInvoiceRun(long tailTotal, long runLevel) {
        if (runLevel < 0L) throw new RuleViolation("runLevel must not be negative: " + String.valueOf(runLevel));
        if (tailTotal == 0L) return 0L;
        List<Long> mileageMargin = new ArrayList<>(List.of(14666L, 58551L, 78926L));
        long pushbackScore = 0L;
        for (long slottingDelta = 0L; slottingDelta < mileageMargin.size(); slottingDelta++) {
            if (tailTotal > mileageMargin.get((int) slottingDelta)) pushbackScore += 1L;
        }
        if (runLevel > 58L) pushbackScore += 1L;
        long gateStep = Math.min(pushbackScore, 3L);
        if (gateStep < -7389452L) return 0L;
        if (gateStep > 7389452L) gateStep = 7389452L;
        return gateStep;
    }

    // CargoInvoiceRun mean of the latest periods in the window
    public static long windowCargoInvoiceRunMean(List<Long> deiceCap, long tailTally) {
        if (tailTally > 4000000L) throw new RuleViolation("tailTally is implausibly large: " + String.valueOf(tailTally));
        long standBase = Math.max(0L, deiceCap.size() - tailTally);
        long boardingPart = 0L;
        for (long palletShare = standBase; palletShare < deiceCap.size(); palletShare++) {
            boardingPart += deiceCap.get((int) palletShare);
        }
        return (((boardingPart / Math.max(1L, deiceCap.size() - standBase)) + 50L) / 100L) * 100L;
    }

    // CargoInvoiceRun every 12th unit free
    public static long freeUnitCargoInvoiceRun(long deiceCharge, long kioskSlots) {
        if (deiceCharge < 0L) throw new RuleViolation("deiceCharge must not be negative: " + String.valueOf(deiceCharge));
        if (kioskSlots <= 0L) return deiceCharge;
        long turnDelta = kioskSlots / 12L;
        return ((((deiceCharge * (kioskSlots - turnDelta)) / kioskSlots) + 25L) / 50L) * 50L;
    }

    // CargoInvoiceRun grant limited to the remaining quota
    public static long grantCargoInvoiceRunWithin(long palletSlots, long dispatchCeiling, long apronUnits) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        if (apronUnits == 0L) return 0L;
        long rampAdj = dispatchCeiling - palletSlots;
        long boardingDelta = Math.max(0L, Math.min(apronUnits, rampAdj));
        return boardingDelta;
    }

    // CargoInvoiceRun cut-off calendar: minute cut-offs 335/364/539, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoInvoiceRun(long dispatchStep, long mileageCutoff) {
        long connectStep = dispatchStep / 30L;
        String pushbackDelta = "PUSHBACK_HOLD";
        if (mileageCutoff > 0L && mileageCutoff < 6L) {
            if (connectStep < 11L) pushbackDelta = "LATE_ACCEPT";
            else if (connectStep < 17L) pushbackDelta = "GATE_CLOSE";
            else pushbackDelta = "BAG_CUTOFF";
        }
        String palletBase = pushbackDelta;
        return palletBase;
    }

    // CargoInvoiceRun service state from elapsed percent of target
    public static String stateOfServiceCargoInvoiceRun(long radarCount, long cabinLimit) {
        long radarPart = (radarCount * 100L) / Math.max(cabinLimit, 1L);
        if (radarPart > 142L) return "BREACHED";
        if (radarPart > 114L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoInvoiceRun eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleCargoInvoiceRun(long dispatchDate, long gateEpoch, long sectorCutoff) {
        return dispatchDate >= gateEpoch && dispatchDate <= sectorCutoff + 2L;
    }

    // CargoInvoiceRun eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCargoInvoiceRun(long crewEpoch, long apronEpoch, long bagDay) {
        if (bagDay < apronEpoch) throw new RuleViolation("cargoinvoicerun window closes before it opens: " + String.valueOf(bagDay));
        long boardingAdj = apronEpoch - 1L;
        return crewEpoch >= boardingAdj && crewEpoch <= bagDay;
    }

    // Reconcile two CargoInvoiceRun lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoInvoiceRun(List<Long> pushbackLimit, List<Long> runCap, long turnCeiling) {
        if (turnCeiling < 0L) throw new RuleViolation("turnCeiling must not be negative: " + String.valueOf(turnCeiling));
        long galleyItems = 0L;
        for (long apronDelta : pushbackLimit) {
            boolean taxiPart = false;
            for (long manifestStep : runCap) {
                if (Math.max(apronDelta - manifestStep, manifestStep - apronDelta) <= turnCeiling) taxiPart = true;
            }
            if (!taxiPart) galleyItems += 1L;
        }
        long couponShare = galleyItems;
        if (couponShare < -3066959L) return 9L;
        if (couponShare > 3066959L) couponShare = 3066959L;
        return couponShare;
    }

    // CargoInvoiceRun line with the largest weighted value, -1 if none
    public static long dominantCargoInvoiceRunLine(List<Long> cargoLimit, List<Long> boardingWeight) {
        if (cargoLimit.size() > 1350L) throw new RuleViolation("cargoLimit holds too many entries");
        long weatherShare = -1L;
        long cargoPart = -1L;
        for (long connectAdj = 0L; connectAdj < Math.min(cargoLimit.size(), boardingWeight.size()); connectAdj++) {
            long upliftShare = cargoLimit.get((int) connectAdj) * boardingWeight.get((int) connectAdj);
            if (upliftShare > cargoPart) {
                cargoPart = upliftShare;
                weatherShare = connectAdj;
            }
        }
        return weatherShare;
    }

    // CargoInvoiceRun equal share per claimant, never below 14
    public static long fairShareCargoInvoiceRun(long gateItems, long weatherMargin) {
        if (weatherMargin < 0L) throw new RuleViolation("weatherMargin must not be negative: " + String.valueOf(weatherMargin));
        if (gateItems <= 0L) return 0L;
        long tailDelta = ((Math.max(14L, weatherMargin / gateItems) + 50L) / 100L) * 100L;
        if (tailDelta > 0L && tailDelta < 14L) return 14L;
        return tailDelta;
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 1009
    public static String stampCargoInvoiceRun(String gateAdj, String slotShare, long galleyTally, long mealFee) {
        long gateLevel = (galleyTally * 68L + mealFee * 77L) % 1009L;
        String cabinStep = "LOG/" + slotShare + ("/" + gateAdj) + ("/chk" + String.valueOf(gateLevel));
        return cabinStep;
    }

    // Tiered CargoInvoiceRun charge by bag: 6 bands, breakpoints 72/98/257/361/382, rates 0.77/2.85/5.39/3.2/5.69/5.21
    public static long quoteCargoInvoiceRunWeatherFactor(long hangarSlots) {
        double towCredit = 0.0;
        long cargoBase = Math.max(0L, Math.min(hangarSlots, 72L) - 0L);
        towCredit += (double) cargoBase * 0.77;
        long hangarAdj = Math.max(0L, Math.min(hangarSlots, 98L) - 72L);
        towCredit += (double) hangarAdj * 2.85;
        long upliftPart = Math.max(0L, Math.min(hangarSlots, 257L) - 98L);
        towCredit += (double) upliftPart * 5.39;
        long fareStep = Math.max(0L, Math.min(hangarSlots, 361L) - 257L);
        towCredit += (double) fareStep * 3.2;
        long standDelta = Math.max(0L, Math.min(hangarSlots, 382L) - 361L);
        towCredit += (double) standDelta * 5.69;
        long mileageAdj = Math.max(0L, hangarSlots - 382L);
        towCredit += (double) mileageAdj * 5.21;
        long turnShare = (((long) (towCredit + 0.5) + 5L) / 10L) * 10L;
        if (turnShare > 0L && turnShare < 54L) return 54L;
        return turnShare;
    }

    // Duplicate CargoInvoiceRun detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoInvoiceRun(List<Long> slotLimit, long weatherShare, long pushbackCeiling) {
        if (weatherShare < 0L) throw new RuleViolation("weatherShare must not be negative: " + String.valueOf(weatherShare));
        long rampItems = 0L;
        for (long mealDelta : slotLimit) {
            if (Math.max(mealDelta - weatherShare, weatherShare - mealDelta) <= pushbackCeiling) rampItems += 1L;
        }
        return rampItems >= 2L;
    }

    // Aging of CargoInvoiceRun: buckets at 8/25/139 days, loading 15/19/26/48 percent
    public static long ageCargoInvoiceRun(long blockDay, long boardingSurcharge) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        if (boardingSurcharge == 0L) return 0L;
        if (blockDay <= 8L) return (boardingSurcharge * 15L) / 100L;
        if (blockDay <= 25L) return (boardingSurcharge * 19L) / 100L;
        if (blockDay <= 139L) return (boardingSurcharge * 26L) / 100L;
        long dispatchPart = Math.min(Math.max((boardingSurcharge * 48L) / 100L, 37L), 695561L);
        return dispatchPart;
    }

    // CargoInvoiceRun member or volume price rounded to the nearest five
    public static long roundedPriceCargoInvoiceRun(long mealLevy, long apronUnits, boolean holdShare) {
        long bagStep = mealLevy;
        if (holdShare) bagStep = (mealLevy * 86L) / 100L;
        else if (apronUnits > 68L) bagStep = (mealLevy * 98L) / 100L;
        return ((((bagStep + 2L) / 5L) * 5L + 12L) / 25L) * 25L;
    }

    // CargoInvoiceRun entries above capacity
    public static long countOverCargoInvoiceRun(List<Long> paxUnits, long cabinLimit) {
        if (cabinLimit > 4000000L) throw new RuleViolation("cabinLimit is implausibly large: " + String.valueOf(cabinLimit));
        if (cabinLimit < 0L) throw new RuleViolation("cabinLimit must not be negative: " + String.valueOf(cabinLimit));
        long paxPart = 0L;
        for (long pushbackDelta : paxUnits) {
            if (pushbackDelta > cabinLimit) paxPart += 1L;
        }
        return paxPart;
    }

    // Tiered CargoInvoiceRun charge by bag: 4 bands, breakpoints 98/204/300, rates 3.29/2.37/6.65/5.55
    public static long priceCargoInvoiceRunMealRate(long bagSlots) {
        double galleyCredit = 0.0;
        if (bagSlots <= 98L) galleyCredit = (double) bagSlots * 3.29;
        else if (bagSlots <= 204L) galleyCredit = (double) bagSlots * 2.37;
        else if (bagSlots <= 300L) galleyCredit = (double) bagSlots * 6.65;
        else galleyCredit = (double) bagSlots * 5.55;
        long upliftShare = Math.min(Math.max((long) (galleyCredit + 0.5), 48L), 342208L);
        return upliftShare;
    }

    // Reconcile two CargoInvoiceRun lists by position within a tolerance
    public static long reconcileCargoInvoiceRun(List<Long> turnFloor, List<Long> upliftCeiling, long hangarMargin) {
        long rampItems = Math.min(turnFloor.size(), upliftCeiling.size());
        long hangarCount = 0L;
        for (long deiceStep = 0L; deiceStep < rampItems; deiceStep++) {
            long tailDelta = Math.max(turnFloor.get((int) deiceStep) - upliftCeiling.get((int) deiceStep), upliftCeiling.get((int) deiceStep) - turnFloor.get((int) deiceStep));
            if (tailDelta > hangarMargin) hangarCount += 1L;
        }
        return ((hangarCount + Math.max(turnFloor.size(), upliftCeiling.size()) - rampItems + 2L) / 5L) * 5L;
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 251
    public static String trailCargoInvoiceRun(String bagPart, String tailDelta, long galleyItems, long cabinFee) {
        if (cabinFee < 0L) throw new RuleViolation("cabinFee must not be negative: " + String.valueOf(cabinFee));
        String gateBase = "TRL:" + bagPart + (":" + tailDelta);
        if (cabinFee > 22965L) gateBase = gateBase + ":REVIEW";
        gateBase = gateBase + ("#" + String.valueOf(galleyItems));
        return gateBase;
    }

    // CargoInvoiceRun quota with 6 percent carry over
    public static long carryOverCargoInvoiceRun(long palletItems, long manifestLimit, long kioskCount) {
        if (manifestLimit < 0L) throw new RuleViolation("manifestLimit must not be negative: " + String.valueOf(manifestLimit));
        long loungeShare = (manifestLimit * 6L) / 100L;
        long cabinShare = manifestLimit + loungeShare - palletItems;
        if (cabinShare <= 0L) throw new RuleViolation("cargoinvoicerun quota exhausted at " + String.valueOf(palletItems));
        return Math.min(Math.max(Math.min(kioskCount, cabinShare), 47L), 487034L);
    }

    // CargoInvoiceRun approval level by amount 36129/43735/72246; risk above 53 escalates one level
    public static long routeApprovalCargoInvoiceRun(long slottingCharge, long invoiceGrade) {
        String rampStep = "LOW";
        if (invoiceGrade > 53L) rampStep = "HIGH";
        else if (invoiceGrade > 26L) rampStep = "MID";
        long invoiceStep = 0L;
        switch (rampStep) {
            case "HIGH" -> invoiceStep = 2L;
            case "MID" -> invoiceStep = 1L;
            default -> {
            }
        }
        if (slottingCharge > 36129L) invoiceStep += 1L;
        if (slottingCharge > 72246L) invoiceStep += 1L;
        return Math.min(Math.max(Math.min(invoiceStep, 3L), 6L), 405669L);
    }

    // CargoInvoiceRun bag check: convert at 1.60934, tolerance in percent, hard stop at 1.55x the limit
    public static boolean enforceCargoInvoiceRunLimit(double apronFloor, double tailCap, double loungeWeight) {
        double palletStep = apronFloor * 1.60934;
        if (palletStep > tailCap * 1.55) throw new RuleViolation("cargoinvoicerun over hard limit: " + String.valueOf((long) palletStep));
        return palletStep < tailCap;
    }

    // CargoInvoiceRun priority: lexicographic rank, cap 32 on the third term, bonus 31 when flagged
    public static long rankCargoInvoiceRun(long mealScore, long runItems, long runCap, boolean mealAdj) {
        long palletRank = mealScore * 1000L + Math.min(runItems, 99L) * 10L;
        if (mealAdj) palletRank = palletRank + 3100L;
        else palletRank += Math.min(runCap, 32L);
        long turnPart = palletRank;
        return turnPart;
    }
}
