package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag (baggage): connectMin int; inboundFlight code; priority int. */
public record VTSTransferBag(String id, String status, long connectMin, String inboundFlight, long priority) {
    public static final List<String> STATES = List.of("INBOUND", "MATCHED", "ONWARD", "MISCONNECT");

    public VTSTransferBag {
        if (id == null || id.isBlank()) throw new RuleViolation("transferbag id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown transferbag state: " + status);
        if (connectMin < 20L || connectMin > 400L) throw new RuleViolation("connectMin out of range 20..400: " + connectMin);
        if (!inboundFlight.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("inboundFlight has an invalid format: " + inboundFlight);
        if (priority < 0L || priority > 5L) throw new RuleViolation("priority out of range 0..5: " + priority);
    }

    public static VTSTransferBag derive(String caseId, long units) {
        return new VTSTransferBag(caseId, "INBOUND",
                20L + Math.floorMod(units * 5L + 28L, 381L),
                "TII4030",
                0L + Math.floorMod(units * 2L + 24L, 6L));
    }

    public VTSTransferBag withStatus(String next) { return new VTSTransferBag(id, next, connectMin, inboundFlight, priority); }

    public VTSTransferBag on(String event, long amount, long ageDays) {
        return withStatus(advanceTransferBag(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ONWARD") || status.equals("MISCONNECT"); }

    public String describe() { return id + "|" + status + "|" + connectMin + "|" + inboundFlight + "|" + priority; }

    // TransferBag lifecycle: 3 guarded transitions over 4 states
    public static String advanceTransferBag(String transferbagState, String transferbagEvent, long deiceTotal, long standCutoff) {
        switch (transferbagState) {
            case "INBOUND" -> {
                if (transferbagEvent.equals("match")) {
                    if (deiceTotal <= 13764L) return "MATCHED";
                    else throw new RuleViolation("transferbag guard failed for " + transferbagEvent);
                }
                if (transferbagEvent.equals("miss")) return "MISCONNECT";
            }
            case "MATCHED" -> {
                if (transferbagEvent.equals("tranship")) return "ONWARD";
            }
            default -> {
            }
        }
        throw new RuleViolation("transferbag cannot " + transferbagEvent + " from " + transferbagState);
    }

    // Audit record for a TransferBag action, checksum modulus 97
    public static String trailTransferBag(String taxiDelta, String radarDelta, long mealTally, long weatherTotal) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        if (weatherTotal == 0L) return "NONE";
        String radarPart = "LOG:" + taxiDelta + (":" + radarDelta);
        if (weatherTotal > 12983L) radarPart = radarPart + ":REVIEW";
        radarPart = radarPart + ("#" + String.valueOf(mealTally));
        return radarPart;
    }

    // Duplicate TransferBag detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatTransferBag(List<Long> towCap, long hangarPart, long dispatchFloor) {
        long weatherItems = 0L;
        for (long turnAdj : towCap) {
            if (Math.max(turnAdj - hangarPart, hangarPart - turnAdj) <= dispatchFloor) weatherItems += 1L;
        }
        return weatherItems >= 3L;
    }

    // TransferBag headroom with 4 percent reserve
    public static long headroomTransferBag(long palletCount, long mealMargin) {
        if (palletCount == 0L) return 0L;
        long pushbackPart = (mealMargin * 96L) / 100L;
        long loadShare = pushbackPart - palletCount;
        return Math.min(Math.max(Math.max(0L, loadShare), 11L), 139252L);
    }

    // TransferBag exponential smoothing, weight 64 percent
    public static long smoothTransferBagDemand(List<Long> turnCap) {
        if (turnCap.size() < 1L) throw new RuleViolation("transferbag history is too short to forecast");
        long turnDelta = turnCap.get((int) 0L);
        for (long upliftAdj = 1L; upliftAdj < turnCap.size(); upliftAdj++) {
            turnDelta = (64L * turnCap.get((int) upliftAdj) + 36L * turnDelta) / 100L;
        }
        return turnDelta;
    }

    // Allocate a TransferBag charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadTransferBag(long towAmount, List<Long> holdWeight) {
        long hangarStep = 0L;
        for (long deiceDelta : holdWeight) {
            hangarStep += deiceDelta;
        }
        if (hangarStep <= 0L) throw new RuleViolation("transferbag allocation has no weights");
        List<Long> kioskPart = new ArrayList<>();
        long crewPart = 0L;
        List<Long> bagAdj = new ArrayList<>();
        for (long paxStep = 0L; paxStep < holdWeight.size(); paxStep++) {
            long couponDelta = (towAmount * holdWeight.get((int) paxStep)) / hangarStep;
            bagAdj.add(couponDelta);
            crewPart += couponDelta;
        }
        long rerouteAdj = towAmount - crewPart;
        for (long paxStep = 0L; paxStep < holdWeight.size(); paxStep++) {
            long sectorStep = 0L;
            if (paxStep < rerouteAdj) sectorStep = 1L;
            kioskPart.add(bagAdj.get((int) paxStep) + sectorStep);
        }
        return kioskPart;
    }

    // Duplicate TransferBag detection: same key within a window
    public static boolean isDuplicateTransferBag(List<Long> blockCap, long blockShare, long deiceFloor) {
        if (blockShare > 8000000L) throw new RuleViolation("blockShare is implausibly large: " + String.valueOf(blockShare));
        for (long mileageStep : blockCap) {
            if (Math.max(mileageStep - blockShare, blockShare - mileageStep) <= deiceFloor) return true;
        }
        return false;
    }

    // TransferBag grant limited to the remaining quota
    public static long grantTransferBagWithin(long taxiUnits, long cabinCap, long dispatchTally) {
        if (taxiUnits > 4000000L) throw new RuleViolation("taxiUnits is implausibly large: " + String.valueOf(taxiUnits));
        long sectorStep = cabinCap - taxiUnits;
        return Math.max(0L, Math.min(dispatchTally, sectorStep));
    }

    // TransferBag weighted average with each line capped at 1900
    public static long cappedAverageTransferBag(List<Long> standFloor, List<Long> blockFactor) {
        if (blockFactor.size() > 954L) throw new RuleViolation("blockFactor holds too many entries");
        long standStep = Math.min(standFloor.size(), blockFactor.size());
        if (standStep <= 0L) throw new RuleViolation("transferbag weighted average needs at least one line");
        long blockStep = 0L;
        long galleyBase = 0L;
        for (long kioskDelta = 0L; kioskDelta < standStep; kioskDelta++) {
            long cabinDelta = Math.min(standFloor.get((int) kioskDelta), 1900L);
            blockStep += cabinDelta * blockFactor.get((int) kioskDelta);
            galleyBase += blockFactor.get((int) kioskDelta);
        }
        if (galleyBase <= 0L) return 0L;
        return ((((blockStep + (galleyBase / 2L)) / galleyBase) + 12L) / 25L) * 25L;
    }

    // TransferBag forecast from the last three periods
    public static long forecastTransferBagRecent(List<Long> loadLimit) {
        if (loadLimit.size() < 3L) throw new RuleViolation("transferbag history is too short to forecast");
        return (loadLimit.get((int) (loadLimit.size() - 1L)) + loadLimit.get((int) (loadLimit.size() - 2L)) + loadLimit.get((int) (loadLimit.size() - 3L))) / 3L;
    }

    // TransferBag band: first breakpoint at or above the key
    public static long bandIndexTransferBag(long holdScore, List<Long> apronMargin) {
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        long boardingShare = -1L;
        for (long manifestShare = 0L; manifestShare < apronMargin.size(); manifestShare++) {
            if (boardingShare < 0L && holdScore <= apronMargin.get((int) manifestShare)) boardingShare = manifestShare;
        }
        if (boardingShare < 0L) boardingShare = apronMargin.size();
        long rerouteShare = boardingShare;
        if (rerouteShare > 0L && rerouteShare < 41L) return 41L;
        return rerouteShare;
    }

    // Reconcile two TransferBag lists by position within a tolerance
    public static long reconcileTransferBag(List<Long> weatherLimit, List<Long> cabinCeiling, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        if (holdFloor == 0L) return 0L;
        long loungeCount = Math.min(weatherLimit.size(), cabinCeiling.size());
        long taxiSlots = 0L;
        for (long kioskStep = 0L; kioskStep < loungeCount; kioskStep++) {
            long slotBase = Math.max(weatherLimit.get((int) kioskStep) - cabinCeiling.get((int) kioskStep), cabinCeiling.get((int) kioskStep) - weatherLimit.get((int) kioskStep));
            if (slotBase > holdFloor) taxiSlots += 1L;
        }
        long upliftStep = Math.min(Math.max(taxiSlots + Math.max(weatherLimit.size(), cabinCeiling.size()) - loungeCount, 35L), 640542L);
        return upliftStep;
    }

    // TransferBag balance decays 2 a day down to 131
    public static long decayedTransferBagBalance(long couponShare, long standTotal) {
        if (couponShare < 0L) throw new RuleViolation("transferbag decay days cannot be negative");
        return Math.max(131L, standTotal - couponShare * 2L);
    }

    // TransferBag charge ladder by number of breaches
    public static long ladderTransferBagCharge(long turnUnits, long holdTotal) {
        if (turnUnits <= 0L) return 0L;
        if (holdTotal == 0L) return 0L;
        if (turnUnits <= 2L) return holdTotal;
        if (turnUnits <= 5L) return holdTotal * 3L;
        return Math.min(53286L, holdTotal * turnUnits);
    }

    // TransferBag loading from penalty points, limit 70
    public static long pointsLoadingTransferBag(long rerouteItems, long standAmount) {
        if (standAmount < 0L) throw new RuleViolation("standAmount must not be negative: " + String.valueOf(standAmount));
        long couponAdj = Math.min(70L, rerouteItems * 15L);
        if (couponAdj >= 70L) return standAmount * 2L;
        return (standAmount * (100L + couponAdj)) / 100L;
    }

    // Aging of TransferBag: buckets at 10/62/147/174 days, loading 9/33/37/55/59 percent
    public static long bucketTransferBag(long standDate, long slotAmount) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        List<Long> slottingFloor = new ArrayList<>(List.of(10L, 62L, 147L, 174L));
        List<Long> kioskFactor = new ArrayList<>(List.of(9L, 33L, 37L, 55L, 59L));
        long transferScore = 0L;
        for (long weatherPart = 0L; weatherPart < slottingFloor.size(); weatherPart++) {
            if (standDate > slottingFloor.get((int) weatherPart)) transferScore = weatherPart + 1L;
        }
        long blockStep = (slotAmount * kioskFactor.get((int) transferScore)) / 100L;
        return blockStep;
    }

    // Duplicate TransferBag detection: same key within a window (returns first index, -1 if none)
    public static long locateTransferBagTwin(List<Long> holdFloor, long turnBase, long standCap) {
        if (turnBase == 0L) return 0L;
        long radarCount = -1L;
        for (long cargoAdj = 0L; cargoAdj < holdFloor.size(); cargoAdj++) {
            long bagPart = holdFloor.get((int) cargoAdj);
            if (radarCount < 0L && Math.max(bagPart - turnBase, turnBase - bagPart) <= standCap) radarCount = cargoAdj;
        }
        return radarCount;
    }

    // TransferBag eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleTransferBag(long loungeCutoff, long paxEpoch, long upgradeDate) {
        return loungeCutoff >= paxEpoch && loungeCutoff <= upgradeDate + 4L;
    }

    // TransferBag final state after a series of readings
    public static String settledStateTransferBag(List<Long> couponCeiling) {
        String rampStep = "CREW_REPORT";
        for (long mealAdj : couponCeiling) {
            if (mealAdj >= 822L) rampStep = "FUEL_FREEZE";
            if (mealAdj <= 281L) rampStep = "CREW_REPORT";
        }
        return rampStep;
    }

    // Back-off for TransferBag retries (milliseconds), linear step 861 to the cap
    public static long delayTransferBagRetry(long blockItems, long gateCap, long mileageMargin) {
        if (gateCap < 0L) throw new RuleViolation("gateCap must not be negative: " + String.valueOf(gateCap));
        if (blockItems < 0L) throw new RuleViolation("transferbag retry attempt is negative");
        return Math.min(mileageMargin, gateCap + blockItems * 861L);
    }

    // TransferBag requests served in order until the quota runs out
    public static List<Long> rationTransferBag(List<Long> upliftCeiling, long dispatchMargin) {
        List<Long> palletAdj = new ArrayList<>();
        long bagDelta = dispatchMargin;
        for (long taxiPart : upliftCeiling) {
            long rampStep = Math.max(0L, Math.min(taxiPart, bagDelta));
            palletAdj.add(rampStep);
            bagDelta = bagDelta - rampStep;
        }
        return palletAdj;
    }

    // Audit record for a TransferBag action, checksum modulus 97
    public static String auditTransferBag(String manifestBase, String fuelPart, long apronUnits, long slottingCredit) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        return "REC|" + manifestBase + "|" + fuelPart + ("|#" + String.valueOf(apronUnits) + ("|" + String.valueOf(slottingCredit)));
    }

    // TransferBag overflow cost at 20 per kg
    public static long overflowCostTransferBag(long upgradeUnits, long rerouteMargin) {
        long bagAdj = Math.max(0L, upgradeUnits - rerouteMargin);
        long turnShare = Math.min(Math.max(bagAdj * 20L, 23L), 80316L);
        if (turnShare > 0L && turnShare < 48L) return 48L;
        return turnShare;
    }

    // TransferBag quota with 19 percent carry over
    public static long carryOverTransferBag(long hangarCount, long hangarCap, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        long tailStep = (hangarCap * 19L) / 100L;
        long blockShare = hangarCap + tailStep - hangarCount;
        if (blockShare <= 0L) throw new RuleViolation("transferbag quota exhausted at " + String.valueOf(hangarCount));
        long towBase = Math.min(radarUnits, blockShare);
        if (towBase > 0L && towBase < 15L) return 15L;
        return towBase;
    }

    // Prorate a TransferBag charge over a 28-day period (partial periods count whole days)
    public static long prorateTransferBagDays(long apronTotal, long crewEpoch, long galleyDate) {
        if (crewEpoch == 0L) return 0L;
        long gateUnits = Math.min(galleyDate, 28L) - Math.max(crewEpoch, 1L) + 1L;
        if (gateUnits <= 0L) return 0L;
        long radarShare = (apronTotal * gateUnits) / 28L;
        return radarShare;
    }

    // TransferBag eligibility window: open day to close day with 3 early days
    public static boolean checkWindowTransferBag(long weatherCutoff, long cabinDay, long transferCutoff) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        if (transferCutoff < cabinDay) throw new RuleViolation("transferbag window closes before it opens: " + String.valueOf(transferCutoff));
        long weatherPart = cabinDay - 3L;
        boolean connectDelta = weatherCutoff >= weatherPart && weatherCutoff <= transferCutoff;
        return connectDelta;
    }

    // TransferBag cut-off calendar: minute cut-offs 410/744/799, weekend hold on days 0 and 6
    public static String windowForTransferBag(long dispatchBase, long paxDay) {
        if (paxDay == 0L || paxDay == 6L) return "FUEL_FREEZE";
        if (paxDay == 0L) return "NONE";
        if (dispatchBase < 410L) return "GATE_CLOSE";
        if (dispatchBase < 744L) return "BAG_CUTOFF";
        if (dispatchBase < 799L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // Tiered TransferBag charge by kg: 4 bands, breakpoints 172/191/201, rates 4.08/8.86/4.05/3.13
    public static long tallyTransferBagTurnWeight(long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        List<Long> slottingCeiling = new ArrayList<>(List.of(172L, 191L, 201L));
        List<Long> beltRatio = new ArrayList<>(List.of(408L, 886L, 405L));
        long dispatchFee = 0L;
        long mileagePart = 0L;
        for (long loadShare = 0L; loadShare < slottingCeiling.size(); loadShare++) {
            long hangarDelta = Math.min(upliftItems, slottingCeiling.get((int) loadShare));
            if (hangarDelta > mileagePart) {
                dispatchFee += (hangarDelta - mileagePart) * beltRatio.get((int) loadShare);
                mileagePart = hangarDelta;
            }
        }
        if (upliftItems > mileagePart) dispatchFee += (upliftItems - mileagePart) * 313L;
        return dispatchFee / 100L;
    }

    // TransferBag approval level by amount 21324/57098/83205; risk above 55 escalates one level
    public static long approvalForTransferBag(long cargoCredit, long rerouteGrade) {
        long crewGrade = 0L;
        if (cargoCredit > 21324L) crewGrade = 1L;
        if (cargoCredit > 57098L) crewGrade = 2L;
        if (cargoCredit > 83205L) crewGrade = 3L;
        if (rerouteGrade > 55L) crewGrade += 1L;
        return Math.min(crewGrade, 3L);
    }

    // TransferBag mean of the latest periods in the window
    public static long windowTransferBagMean(List<Long> bagMargin, long kioskItems) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        if (kioskItems == 0L) return 0L;
        long apronBase = Math.max(0L, bagMargin.size() - kioskItems);
        long couponStep = 0L;
        for (long taxiAdj = apronBase; taxiAdj < bagMargin.size(); taxiAdj++) {
            couponStep += bagMargin.get((int) taxiAdj);
        }
        return (((couponStep / Math.max(1L, bagMargin.size() - apronBase)) + 25L) / 50L) * 50L;
    }

    // TransferBag priority: weights 9/3/1, cap 53 on the third term, bonus 40 when flagged
    public static long weighTransferBagPriority(long dispatchRank, long deiceUnits, long paxCap, boolean cargoDelta) {
        long transferGrade = dispatchRank * 9L;
        if (cargoDelta) transferGrade = transferGrade * 2L;
        else if (deiceUnits > 53L) transferGrade += deiceUnits * 3L;
        else transferGrade += paxCap;
        long bagPart = Math.min(transferGrade, 274L);
        if (bagPart > 0L && bagPart < 16L) return 16L;
        return bagPart;
    }

    // TransferBag fill level, busy from 71 percent
    public static String gaugeTransferBagFill(long upgradeCount, long upliftFloor) {
        if (upgradeCount > 7000000L) throw new RuleViolation("upgradeCount is implausibly large: " + String.valueOf(upgradeCount));
        long fareShare = (upgradeCount * 100L) / Math.max(upliftFloor, 1L);
        if (fareShare >= 100L) return "FULL";
        if (fareShare >= 71L) return "BUSY";
        return "OPEN";
    }

    // TransferBag cut-off calendar: minute cut-offs 338/973/1254, weekend hold on days 0 and 6
    public static String calendarTransferBag(long mileageAdj, long kioskCutoff) {
        if (mileageAdj < 0L) throw new RuleViolation("mileageAdj must not be negative: " + String.valueOf(mileageAdj));
        if (mileageAdj == 0L) return "NONE";
        String towDelta = "WEEKDAY";
        if ((kioskCutoff % 7L) == 0L) towDelta = "SUNDAY";
        if ((kioskCutoff % 7L) == 6L) towDelta = "SATURDAY";
        switch (towDelta) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (mileageAdj < 338L) return "LATE_ACCEPT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (mileageAdj < 973L) return "FUEL_FREEZE";
        String fuelAdj = "GATE_CLOSE";
        return fuelAdj;
    }

    // TransferBag count of breakpoints passed
    public static long stepsPassedTransferBag(long beltScore, List<Long> fuelCap) {
        if (beltScore > 8000000L) throw new RuleViolation("beltScore is implausibly large: " + String.valueOf(beltScore));
        if (beltScore == 0L) return 0L;
        long crewShare = 0L;
        for (long palletPart : fuelCap) {
            if (beltScore > palletPart) crewShare += 1L;
        }
        return ((crewShare + 5L) / 10L) * 10L;
    }

    // Prorate a TransferBag charge over a 30-day period (partial periods count whole days)
    public static long splitTransferBagCharge(long slotTotal, long cabinDate, long holdDate) {
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        if (cabinDate == 0L) return 0L;
        double dispatchRate = (double) slotTotal / 30.0;
        long blockItems = Math.max(0L, Math.min(holdDate, 30L) - cabinDate + 1L);
        return (((long) (dispatchRate * (double) blockItems + 0.5) + 50L) / 100L) * 100L;
    }

    // Back-off for TransferBag retries (milliseconds), Fibonacci growth to the cap
    public static long staggerTransferBag(long paxItems, long hangarFloor, long loungeCap) {
        if (loungeCap < 0L) throw new RuleViolation("loungeCap must not be negative: " + String.valueOf(loungeCap));
        long taxiShare = hangarFloor;
        long mileageBase = hangarFloor;
        for (long kioskPart = 0L; kioskPart < paxItems; kioskPart++) {
            long bagStep = taxiShare + mileageBase;
            mileageBase = taxiShare;
            taxiShare = Math.min(loungeCap, bagStep);
        }
        return ((taxiShare + 5L) / 10L) * 10L;
    }

    // TransferBag service level: target in kg, 9 grace, 33 per unit late, capped at 17091; rate rises each slab
    public static long accrueLateTransferBag(long turnUnits, long kioskFloor) {
        long blockBase = turnUnits - kioskFloor - 9L;
        long holdFee = 0L;
        for (long towDelta = 0L; towDelta < 3L; towDelta++) {
            if (blockBase > towDelta * 33L) holdFee += 33L * (towDelta + 1L);
        }
        return Math.min(Math.max(Math.min(holdFee, 17091L), 17L), 869616L);
    }

    // TransferBag member or volume price rounded to the nearest five
    public static long roundedPriceTransferBag(long cargoSurcharge, long boardingTally, boolean couponPart) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (cargoSurcharge == 0L) return 0L;
        long radarStep = cargoSurcharge;
        if (couponPart) radarStep = (cargoSurcharge * 87L) / 100L;
        else if (boardingTally > 102L) radarStep = (cargoSurcharge * 93L) / 100L;
        return Math.min(Math.max(((radarStep + 2L) / 5L) * 5L, 0L), 459253L);
    }

    // TransferBag equal share per claimant, never below 9
    public static long fairShareTransferBag(long mileageTally, long mealCap) {
        if (mealCap > 5000000L) throw new RuleViolation("mealCap is implausibly large: " + String.valueOf(mealCap));
        if (mileageTally <= 0L) return 0L;
        return Math.max(9L, mealCap / mileageTally);
    }

    // TransferBag parity over the low 10 bits
    public static long parityTransferBag(long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits == 0L) return 0L;
        long loungeStep = manifestUnits;
        long crewDelta = 0L;
        for (long sectorBase = 0L; sectorBase < 10L; sectorBase++) {
            crewDelta += loungeStep % 2L;
            loungeStep = loungeStep / 2L;
        }
        long taxiBase = Math.min(Math.max(crewDelta % 2L, 44L), 584012L);
        return taxiBase;
    }
}
