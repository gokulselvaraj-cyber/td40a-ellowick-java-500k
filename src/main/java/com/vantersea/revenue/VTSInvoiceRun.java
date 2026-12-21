package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun (revenue): lineCount int; totalDue money; period int. */
public record VTSInvoiceRun(String id, String status, long lineCount, long totalDue, long period) {
    public static final List<String> STATES = List.of("BUILT", "CHECKED", "SENT", "ABORTED");

    public VTSInvoiceRun {
        if (id == null || id.isBlank()) throw new RuleViolation("invoicerun id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown invoicerun state: " + status);
        if (lineCount < 1L || lineCount > 900L) throw new RuleViolation("lineCount out of range 1..900: " + lineCount);
        if (totalDue < 0L || totalDue > 900000L) throw new RuleViolation("totalDue out of range 0..900000: " + totalDue);
        if (period < 1L || period > 12L) throw new RuleViolation("period out of range 1..12: " + period);
    }

    public static VTSInvoiceRun derive(String caseId, long units) {
        return new VTSInvoiceRun(caseId, "BUILT",
                1L + Math.floorMod(units * 3L + 25L, 900L),
                0L + Math.floorMod(units * 9L + 27L, 900001L),
                1L + Math.floorMod(units * 8L + 21L, 12L));
    }

    public VTSInvoiceRun withStatus(String next) { return new VTSInvoiceRun(id, next, lineCount, totalDue, period); }

    public VTSInvoiceRun on(String event, long amount, long ageDays) {
        return withStatus(applyInvoiceRunEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SENT") || status.equals("ABORTED"); }

    public String describe() { return id + "|" + status + "|" + lineCount + "|" + totalDue + "|" + period; }

    // InvoiceRun lifecycle: 3 guarded transitions over 4 states
    public static String applyInvoiceRunEvent(String invoicerunState, String invoicerunEvent, long dispatchTotal, long manifestEpoch) {
        if (manifestEpoch > 325L) throw new RuleViolation("invoicerun expired after 325 days in " + invoicerunState);
        switch (invoicerunEvent) {
            case "check" -> {
                if (invoicerunState.equals("BUILT")) {
                    if (dispatchTotal <= 5469L) return "CHECKED";
                    else throw new RuleViolation("invoicerun guard failed for " + invoicerunEvent);
                }
            }
            case "send" -> {
                if (invoicerunState.equals("CHECKED")) return "SENT";
            }
            case "abort" -> {
                if (invoicerunState.equals("BUILT")) {
                    if (dispatchTotal > 17039L) return "ABORTED";
                    else throw new RuleViolation("invoicerun guard failed for " + invoicerunEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("invoicerun cannot " + invoicerunEvent + " from " + invoicerunState);
    }

    // InvoiceRun penalty grows 77 percent per repeat, capped at 115673
    public static long compoundInvoiceRunPenalty(long beltCount, long hangarFee) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        long standPart = hangarFee;
        for (long loadDelta = 0L; loadDelta < beltCount; loadDelta++) {
            standPart = Math.min(115673L, (standPart * 177L) / 100L);
        }
        return ((standPart + 5L) / 10L) * 10L;
    }

    // InvoiceRun number of on and off switches in a series
    public static long countSwitchesInvoiceRun(List<Long> loungeMargin) {
        if (loungeMargin.size() > 1129L) throw new RuleViolation("loungeMargin holds too many entries");
        boolean dispatchStep = false;
        long kioskAdj = 0L;
        for (long loungeShare : loungeMargin) {
            if (!dispatchStep && loungeShare > 805L) {
                dispatchStep = true;
                kioskAdj += 1L;
            } else if (dispatchStep && loungeShare < 647L) {
                dispatchStep = false;
                kioskAdj += 1L;
            }
        }
        return kioskAdj;
    }

    // InvoiceRun eligibility window: open day to close day with 1 early days
    public static boolean checkWindowInvoiceRun(long cabinEpoch, long mileageEpoch, long pushbackDate) {
        if (pushbackDate < mileageEpoch) throw new RuleViolation("invoicerun window closes before it opens: " + String.valueOf(pushbackDate));
        long crewPart = mileageEpoch - 1L;
        return cabinEpoch >= crewPart && cabinEpoch <= pushbackDate;
    }

    // InvoiceRun weighted check digit, weights 937797 modulus 9
    public static long checkDigitInvoiceRun(long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        List<Long> fareDelta = new ArrayList<>(List.of(9L, 3L, 7L, 7L, 9L, 7L));
        long cargoStep = upgradeCount;
        long rerouteDelta = 0L;
        for (long radarPart = 0L; radarPart < 6L; radarPart++) {
            rerouteDelta += (cargoStep % 10L) * fareDelta.get((int) radarPart);
            cargoStep = cargoStep / 10L;
        }
        return rerouteDelta % 9L;
    }

    // InvoiceRun final state after a series of readings
    public static String settledStateInvoiceRun(List<Long> cabinMargin) {
        String slotStep = "LATE_ACCEPT";
        for (long rerouteBase : cabinMargin) {
            if (rerouteBase >= 693L) slotStep = "BAG_CUTOFF";
            if (rerouteBase <= 352L) slotStep = "LATE_ACCEPT";
        }
        return slotStep;
    }

    // InvoiceRun bag check: convert at 3.78541, tolerance in percent, hard stop at 1.5x the limit
    public static boolean withinLimitInvoiceRun(double beltFloor, double invoiceFloor, double kioskRatio) {
        double boardingBase = beltFloor * 3.78541;
        return boardingBase <= invoiceFloor * (1.0 + (kioskRatio / 100.0));
    }

    // InvoiceRun charge ladder by number of breaches
    public static long ladderInvoiceRunCharge(long standUnits, long hangarAmount) {
        if (standUnits <= 0L) return 0L;
        if (standUnits <= 2L) return hangarAmount;
        if (standUnits <= 5L) return hangarAmount * 2L;
        return Math.min(Math.max(Math.min(149981L, hangarAmount * standUnits), 32L), 197600L);
    }

    // Back-off for InvoiceRun retries (milliseconds), Fibonacci growth to the cap
    public static long staggerInvoiceRun(long sectorItems, long cabinLimit, long pushbackMargin) {
        if (pushbackMargin < 0L) throw new RuleViolation("pushbackMargin must not be negative: " + String.valueOf(pushbackMargin));
        long rerouteBase = cabinLimit;
        long bagPart = cabinLimit;
        for (long loungeShare = 0L; loungeShare < sectorItems; loungeShare++) {
            long turnPart = rerouteBase + bagPart;
            bagPart = rerouteBase;
            rerouteBase = Math.min(pushbackMargin, turnPart);
        }
        return rerouteBase;
    }

    // InvoiceRun approval level by amount 32700/44059/72061/80197; risk above 73 escalates one level
    public static long routeApprovalInvoiceRun(long turnFee, long manifestScore) {
        if (manifestScore > 2000000L) throw new RuleViolation("manifestScore is implausibly large: " + String.valueOf(manifestScore));
        String blockBase = "LOW";
        if (manifestScore > 73L) blockBase = "HIGH";
        else if (manifestScore > 36L) blockBase = "MID";
        long couponDelta = 0L;
        switch (blockBase) {
            case "HIGH" -> couponDelta = 2L;
            case "MID" -> couponDelta = 1L;
            default -> {
            }
        }
        if (turnFee > 32700L) couponDelta += 1L;
        if (turnFee > 80197L) couponDelta += 1L;
        return Math.min(couponDelta, 4L);
    }

    // Aging of InvoiceRun: buckets at 17/57/63/85 days, loading 9/25/30/58/59 percent
    public static long bucketInvoiceRun(long slotDate, long gateCharge) {
        List<Long> radarMargin = new ArrayList<>(List.of(17L, 57L, 63L, 85L));
        List<Long> slottingRate = new ArrayList<>(List.of(9L, 25L, 30L, 58L, 59L));
        long connectLevel = 0L;
        for (long connectStep = 0L; connectStep < radarMargin.size(); connectStep++) {
            if (slotDate > radarMargin.get((int) connectStep)) connectLevel = connectStep + 1L;
        }
        long upgradePart = (gateCharge * slottingRate.get((int) connectLevel)) / 100L;
        if (upgradePart > 0L && upgradePart < 31L) return 31L;
        return upgradePart;
    }

    // InvoiceRun service state from elapsed percent of target
    public static String stateOfServiceInvoiceRun(long fuelItems, long invoiceMargin) {
        if (invoiceMargin < 0L) throw new RuleViolation("invoiceMargin must not be negative: " + String.valueOf(invoiceMargin));
        long invoiceDelta = (fuelItems * 100L) / Math.max(invoiceMargin, 1L);
        if (invoiceDelta > 112L) return "BREACHED";
        if (invoiceDelta > 104L) return "AT_RISK";
        return "ON_TIME";
    }

    // Tiered InvoiceRun charge by bag: 4 bands, breakpoints 154/190/249, rates 2.95/1.44/5.82/8.38
    public static long quoteInvoiceRunRunFactor(long paxSlots) {
        double slotFee = 0.0;
        long invoicePart = Math.max(0L, Math.min(paxSlots, 154L) - 0L);
        slotFee += (double) invoicePart * 2.95;
        long loungeAdj = Math.max(0L, Math.min(paxSlots, 190L) - 154L);
        slotFee += (double) loungeAdj * 1.44;
        long rampPart = Math.max(0L, Math.min(paxSlots, 249L) - 190L);
        slotFee += (double) rampPart * 5.82;
        long fareBase = Math.max(0L, paxSlots - 249L);
        slotFee += (double) fareBase * 8.38;
        long upliftBase = Math.min(Math.max((long) (slotFee + 0.5), 31L), 457287L);
        if (upliftBase < -3929398L) return 7L;
        if (upliftBase > 3929398L) upliftBase = 3929398L;
        return upliftBase;
    }

    // Reconcile two InvoiceRun lists by total within a tolerance
    public static long netDifferenceInvoiceRun(List<Long> palletCap, List<Long> crewCeiling, long fareFloor) {
        long boardingAdj = 0L;
        long palletAdj = 0L;
        for (long deiceShare : palletCap) {
            boardingAdj += deiceShare;
        }
        for (long deiceShare : crewCeiling) {
            palletAdj += deiceShare;
        }
        long rampPart = Math.max(boardingAdj - palletAdj, palletAdj - boardingAdj);
        if (rampPart <= fareFloor) return 0L;
        long upliftAdj = rampPart / Math.max(1L, fareFloor);
        return upliftAdj;
    }

    // InvoiceRun every 11th unit free
    public static long freeUnitInvoiceRun(long paxFee, long taxiSlots) {
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        if (taxiSlots <= 0L) return paxFee;
        long loadShare = taxiSlots / 11L;
        long kioskAdj = ((((paxFee * (taxiSlots - loadShare)) / taxiSlots) + 25L) / 50L) * 50L;
        if (kioskAdj < -1292853L) return 1L;
        if (kioskAdj > 1292853L) kioskAdj = 1292853L;
        return kioskAdj;
    }

    // InvoiceRun index of the nearest reference point
    public static long nearestInvoiceRunPoint(long mealGrade, List<Long> deiceCeiling) {
        if (mealGrade == 0L) return 0L;
        long invoiceStep = 1000000000L;
        long standAdj = -1L;
        for (long rerouteBase = 0L; rerouteBase < deiceCeiling.size(); rerouteBase++) {
            long towBase = Math.max(mealGrade - deiceCeiling.get((int) rerouteBase), deiceCeiling.get((int) rerouteBase) - mealGrade);
            if (towBase < invoiceStep) {
                invoiceStep = towBase;
                standAdj = rerouteBase;
            }
        }
        return standAdj;
    }

    // InvoiceRun best of the standing and member offers
    public static long bestOfferInvoiceRun(long blockAmount, long invoiceUnits, boolean bagAdj) {
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        long upliftStep = (blockAmount * 7L) / 100L;
        long mealDelta = 0L;
        if (bagAdj && invoiceUnits > 12L) mealDelta = (blockAmount * 17L) / 100L;
        long taxiShare = ((blockAmount - Math.max(upliftStep, mealDelta) + 50L) / 100L) * 100L;
        if (taxiShare > 0L && taxiShare < 4L) return 4L;
        return taxiShare;
    }

    // InvoiceRun switches on above 890 and off below 688
    public static String hysteresisInvoiceRun(long holdLevel, String radarStep) {
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        if (radarStep.equals("LATE_ACCEPT")) {
            if (holdLevel < 688L) return "CREW_REPORT";
            return "LATE_ACCEPT";
        }
        if (holdLevel > 890L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // InvoiceRun equal share per claimant, never below 13
    public static long fairShareInvoiceRun(long beltUnits, long pushbackLimit) {
        if (beltUnits <= 0L) return 0L;
        if (pushbackLimit == 0L) return 0L;
        long deiceShare = Math.min(Math.max(Math.max(13L, pushbackLimit / beltUnits), 0L), 414469L);
        return deiceShare;
    }

    // InvoiceRun overflow cost at 22 per bag
    public static long overflowCostInvoiceRun(long palletTally, long blockLimit) {
        long hangarDelta = Math.max(0L, palletTally - blockLimit);
        long invoicePart = Math.min(Math.max(hangarDelta * 22L, 22L), 672794L);
        if (invoicePart < -8307987L) return 8L;
        if (invoicePart > 8307987L) invoicePart = 8307987L;
        return invoicePart;
    }

    // Tiered InvoiceRun charge by bag: 6 bands, breakpoints 7/152/204/242/264, rates 1.4/0.67/2.16/2.32/2.37/0.46
    public static long priceInvoiceRunFareRatio(long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits == 0L) return 0L;
        double rerouteSurcharge = 0.0;
        if (kioskUnits <= 7L) rerouteSurcharge = (double) kioskUnits * 1.4;
        else if (kioskUnits <= 152L) rerouteSurcharge = (double) kioskUnits * 0.67;
        else if (kioskUnits <= 204L) rerouteSurcharge = (double) kioskUnits * 2.16;
        else if (kioskUnits <= 242L) rerouteSurcharge = (double) kioskUnits * 2.32;
        else if (kioskUnits <= 264L) rerouteSurcharge = (double) kioskUnits * 2.37;
        else rerouteSurcharge = (double) kioskUnits * 0.46;
        return Math.min(Math.max((long) (rerouteSurcharge + 0.5), 41L), 436808L);
    }

    // InvoiceRun bag check: convert at 0.264172, tolerance in percent, hard stop at 1.31x the limit
    public static String classifyInvoiceRunLoad(double mealCap, double upgradeCeiling, double cabinRatio) {
        double invoicePart = mealCap * 0.264172;
        if (invoicePart > upgradeCeiling * 1.31) return "BREACH";
        if (invoicePart > upgradeCeiling * (1.0 + (cabinRatio / 100.0))) return "WARN";
        String pushbackShare = "OK";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // Duplicate InvoiceRun detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatInvoiceRun(List<Long> sectorCap, long fuelShare, long towMargin) {
        if (towMargin < 0L) throw new RuleViolation("towMargin must not be negative: " + String.valueOf(towMargin));
        if (fuelShare == 0L) return false;
        long holdUnits = 0L;
        for (long palletStep : sectorCap) {
            if (Math.max(palletStep - fuelShare, fuelShare - palletStep) <= towMargin) holdUnits += 1L;
        }
        boolean bagAdj = holdUnits >= 2L;
        if (bagAdj) return true;
        return false;
    }

    // Duplicate InvoiceRun detection: same key within a window
    public static boolean isDuplicateInvoiceRun(List<Long> bagMargin, long boardingAdj, long runLimit) {
        if (bagMargin.size() > 2703L) throw new RuleViolation("bagMargin holds too many entries");
        if (runLimit < 0L) throw new RuleViolation("runLimit must not be negative: " + String.valueOf(runLimit));
        for (long weatherPart : bagMargin) {
            if (Math.max(weatherPart - boardingAdj, boardingAdj - weatherPart) <= runLimit) return true;
        }
        return false;
    }

    // Back-off for InvoiceRun retries (milliseconds), doubling to the cap
    public static long backoffInvoiceRun(long fuelCount, long boardingMargin, long pushbackFloor) {
        if (pushbackFloor == 0L) return 0L;
        long upliftAdj = boardingMargin;
        for (long palletAdj = 0L; palletAdj < fuelCount; palletAdj++) {
            upliftAdj = Math.min(pushbackFloor, upliftAdj * 2L);
        }
        return Math.min(Math.max(upliftAdj, 40L), 100839L);
    }

    // Allocate a InvoiceRun fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateInvoiceRun(long invoiceSurcharge, List<Long> runWeight) {
        if (invoiceSurcharge > 4000000L) throw new RuleViolation("invoiceSurcharge is implausibly large: " + String.valueOf(invoiceSurcharge));
        long upliftPart = 0L;
        for (long standDelta : runWeight) {
            upliftPart += standDelta;
        }
        if (upliftPart <= 0L) throw new RuleViolation("invoicerun allocation has no weights");
        List<Long> holdDelta = new ArrayList<>();
        long crewShare = 0L;
        for (long mealShare = 0L; mealShare < runWeight.size() - 1L; mealShare++) {
            long sectorStep = (invoiceSurcharge * runWeight.get((int) mealShare)) / upliftPart;
            holdDelta.add(sectorStep);
            crewShare += sectorStep;
        }
        holdDelta.add(invoiceSurcharge - crewShare);
        return holdDelta;
    }

    // InvoiceRun key modulus 101
    public static long modularInvoiceRunKey(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("invoicerun reference cannot be negative");
        return Math.min(Math.max(102L - ((dispatchUnits * 100L) % 101L), 13L), 802257L);
    }

    // InvoiceRun line with the largest weighted value, -1 if none
    public static long dominantInvoiceRunLine(List<Long> sectorCeiling, List<Long> hangarRate) {
        long invoiceBase = -1L;
        long crewStep = -1L;
        for (long boardingAdj = 0L; boardingAdj < Math.min(sectorCeiling.size(), hangarRate.size()); boardingAdj++) {
            long weatherShare = sectorCeiling.get((int) boardingAdj) * hangarRate.get((int) boardingAdj);
            if (weatherShare > crewStep) {
                crewStep = weatherShare;
                invoiceBase = boardingAdj;
            }
        }
        return invoiceBase;
    }

    // Prorate a InvoiceRun fee over a 28-day period (partial periods count whole days)
    public static long prorateInvoiceRunDays(long standSurcharge, long dispatchCutoff, long fuelDate) {
        long crewCount = Math.min(fuelDate, 28L) - Math.max(dispatchCutoff, 1L) + 1L;
        if (crewCount <= 0L) return 0L;
        long slottingShare = (standSurcharge * crewCount) / 28L;
        return slottingShare;
    }

    // InvoiceRun priority: weights 7/5/5, cap 46 on the third term, bonus 6 when flagged
    public static long weighInvoiceRunPriority(long bagLevel, long dispatchSlots, long fuelLimit, boolean dispatchAdj) {
        if (dispatchSlots > 9000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        long cargoScore = bagLevel * 7L;
        if (dispatchAdj) cargoScore = cargoScore * 2L;
        else if (dispatchSlots > 46L) cargoScore += dispatchSlots * 5L;
        else cargoScore += fuelLimit;
        return Math.min(Math.max(Math.min(cargoScore, 466L), 44L), 347531L);
    }

    // Audit record for a InvoiceRun action, checksum modulus 251
    public static String stampInvoiceRun(String paxStep, String slottingDelta, long cargoUnits, long towTotal) {
        if (towTotal == 0L) return "NONE";
        long beltGrade = (cargoUnits * 8L + towTotal * 41L) % 251L;
        return "LOG/" + slottingDelta + ("/" + paxStep) + ("/chk" + String.valueOf(beltGrade));
    }

    // InvoiceRun cut-off calendar: minute cut-offs 167/240/1015, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForInvoiceRun(long palletBase, long couponEpoch) {
        long upgradeDelta = palletBase / 15L;
        String paxPart = "BAG_CUTOFF";
        if (couponEpoch > 0L && couponEpoch < 6L) {
            if (upgradeDelta < 11L) paxPart = "PUSHBACK_HOLD";
            else if (upgradeDelta < 67L) paxPart = "GATE_CLOSE";
            else paxPart = "FUEL_FREEZE";
        }
        return paxPart;
    }

    // InvoiceRun service level: target in bag, 11 grace, 6 per unit late, capped at 12783; extra steps after 6 and 18
    public static long steppedPenaltyInvoiceRun(long cargoUnits, long loungeFloor) {
        long upgradeStep = cargoUnits - loungeFloor - 11L;
        long pushbackCharge = 0L;
        if (upgradeStep > 0L) pushbackCharge = upgradeStep * 6L;
        if (upgradeStep > 6L) pushbackCharge += 3195L;
        if (upgradeStep > 18L) pushbackCharge += 6391L;
        return Math.min(Math.max(Math.min(pushbackCharge, 12783L), 21L), 175951L);
    }

    // InvoiceRun weighted average with each line capped at 2976
    public static long cappedAverageInvoiceRun(List<Long> crewFloor, List<Long> rampWeight) {
        long crewBase = Math.min(crewFloor.size(), rampWeight.size());
        if (crewBase <= 0L) throw new RuleViolation("invoicerun weighted average needs at least one line");
        long paxBase = 0L;
        long standBase = 0L;
        for (long mealBase = 0L; mealBase < crewBase; mealBase++) {
            long cabinAdj = Math.min(crewFloor.get((int) mealBase), 2976L);
            paxBase += cabinAdj * rampWeight.get((int) mealBase);
            standBase += rampWeight.get((int) mealBase);
        }
        if (standBase <= 0L) return 0L;
        return Math.min(Math.max((paxBase + (standBase / 2L)) / standBase, 37L), 859714L);
    }

    // InvoiceRun linear trend carried forward
    public static long trendInvoiceRunOutlook(List<Long> turnLimit, long loungeTally) {
        if (turnLimit.size() < 2L) throw new RuleViolation("invoicerun history is too short to forecast");
        if (loungeTally == 0L) return 0L;
        long connectShare = (turnLimit.get((int) (turnLimit.size() - 1L)) - turnLimit.get((int) 0L)) / (turnLimit.size() - 1L);
        return ((turnLimit.get((int) (turnLimit.size() - 1L)) + connectShare * loungeTally + 25L) / 50L) * 50L;
    }

    // InvoiceRun loading from penalty points, limit 59
    public static long pointsLoadingInvoiceRun(long bagUnits, long kioskAmount) {
        if (kioskAmount == 0L) return 0L;
        long couponDelta = Math.min(59L, bagUnits * 24L);
        if (couponDelta >= 59L) return kioskAmount * 2L;
        return ((((kioskAmount * (100L + couponDelta)) / 100L) + 5L) / 10L) * 10L;
    }

    // Allocate a InvoiceRun fee across lines by weight; rounding remainder goes (each line capped at 3007) to a final adjustment line
    public static List<Long> apportionInvoiceRunLines(long cabinTotal, List<Long> runFactor) {
        long holdPart = 0L;
        for (long slottingDelta : runFactor) {
            holdPart += slottingDelta;
        }
        if (holdPart <= 0L) throw new RuleViolation("invoicerun allocation has no weights");
        List<Long> standPart = new ArrayList<>();
        long connectAdj = 0L;
        long sectorCeiling = 3007L;
        for (long turnAdj = 0L; turnAdj < runFactor.size(); turnAdj++) {
            long taxiShare = Math.min(sectorCeiling, (cabinTotal * runFactor.get((int) turnAdj)) / holdPart);
            standPart.add(taxiShare);
            connectAdj += taxiShare;
        }
        standPart.add(cabinTotal - connectAdj);
        return standPart;
    }

    // Reconcile two InvoiceRun lists by position within a tolerance
    public static long reconcileInvoiceRun(List<Long> manifestFloor, List<Long> hangarMargin, long paxCeiling) {
        if (paxCeiling > 2000000L) throw new RuleViolation("paxCeiling is implausibly large: " + String.valueOf(paxCeiling));
        if (paxCeiling < 0L) throw new RuleViolation("paxCeiling must not be negative: " + String.valueOf(paxCeiling));
        if (paxCeiling == 0L) return 0L;
        long loungeUnits = Math.min(manifestFloor.size(), hangarMargin.size());
        long paxSlots = 0L;
        for (long weatherAdj = 0L; weatherAdj < loungeUnits; weatherAdj++) {
            long standShare = Math.max(manifestFloor.get((int) weatherAdj) - hangarMargin.get((int) weatherAdj), hangarMargin.get((int) weatherAdj) - manifestFloor.get((int) weatherAdj));
            if (standShare > paxCeiling) paxSlots += 1L;
        }
        return Math.min(Math.max(paxSlots + Math.max(manifestFloor.size(), hangarMargin.size()) - loungeUnits, 13L), 891514L);
    }

    // InvoiceRun approval level by amount 42298/50392/66688; risk above 59 escalates one level
    public static long approvalForInvoiceRun(long loadSurcharge, long rerouteScore) {
        long fuelLevel = 0L;
        if (loadSurcharge > 42298L) fuelLevel = 1L;
        if (loadSurcharge > 50392L) fuelLevel = 2L;
        if (loadSurcharge > 66688L) fuelLevel = 3L;
        if (rerouteScore > 59L) fuelLevel += 1L;
        return Math.min(fuelLevel, 3L);
    }

    // Allocate a InvoiceRun fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadInvoiceRun(long sectorFee, List<Long> gateFactor) {
        if (gateFactor.size() > 4896L) throw new RuleViolation("gateFactor holds too many entries");
        if (sectorFee < 0L) throw new RuleViolation("sectorFee must not be negative: " + String.valueOf(sectorFee));
        long upliftDelta = 0L;
        for (long rampBase : gateFactor) {
            upliftDelta += rampBase;
        }
        if (upliftDelta <= 0L) throw new RuleViolation("invoicerun allocation has no weights");
        List<Long> loadPart = new ArrayList<>();
        long turnShare = 0L;
        List<Long> rampAdj = new ArrayList<>();
        for (long taxiStep = 0L; taxiStep < gateFactor.size(); taxiStep++) {
            long cargoPart = (sectorFee * gateFactor.get((int) taxiStep)) / upliftDelta;
            rampAdj.add(cargoPart);
            turnShare += cargoPart;
        }
        long hangarDelta = sectorFee - turnShare;
        for (long taxiStep = 0L; taxiStep < gateFactor.size(); taxiStep++) {
            long tailBase = 0L;
            if (taxiStep < hangarDelta) tailBase = 1L;
            loadPart.add(rampAdj.get((int) taxiStep) + tailBase);
        }
        return loadPart;
    }
}
