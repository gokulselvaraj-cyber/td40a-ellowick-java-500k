package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag (baggagecargo): inboundFlight code; connectMin int; priority int. */
public record VTSCargoTransferBag(String id, String status, String inboundFlight, long connectMin, long priority) {
    public static final List<String> STATES = List.of("INBOUND", "MATCHED", "ONWARD");

    public VTSCargoTransferBag {
        if (id == null || id.isBlank()) throw new RuleViolation("cargotransferbag id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargotransferbag state: " + status);
        if (!inboundFlight.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("inboundFlight has an invalid format: " + inboundFlight);
        if (connectMin < 20L || connectMin > 587L) throw new RuleViolation("connectMin out of range 20..587: " + connectMin);
        if (priority < 0L || priority > 5L) throw new RuleViolation("priority out of range 0..5: " + priority);
    }

    public static VTSCargoTransferBag derive(String caseId, long units) {
        return new VTSCargoTransferBag(caseId, "INBOUND",
                "IUK547",
                20L + Math.floorMod(units * 5L + 14L, 568L),
                0L + Math.floorMod(units * 5L + 28L, 6L));
    }

    public VTSCargoTransferBag withStatus(String next) { return new VTSCargoTransferBag(id, next, inboundFlight, connectMin, priority); }

    public VTSCargoTransferBag on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoTransferBag(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ONWARD"); }

    public String describe() { return id + "|" + status + "|" + inboundFlight + "|" + connectMin + "|" + priority; }

    // CargoTransferBag lifecycle: 2 guarded transitions over 3 states
    public static String advanceCargoTransferBag(String cargotransferbagState, String cargotransferbagEvent, long mileageCharge, long turnCutoff) {
        switch (cargotransferbagState) {
            case "INBOUND" -> {
                if (cargotransferbagEvent.equals("match")) {
                    if (mileageCharge > 13292L) return "MATCHED";
                    else throw new RuleViolation("cargotransferbag guard failed for " + cargotransferbagEvent);
                }
            }
            case "MATCHED" -> {
                if (cargotransferbagEvent.equals("tranship")) return "ONWARD";
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotransferbag cannot " + cargotransferbagEvent + " from " + cargotransferbagState);
    }

    // CargoTransferBag loading from penalty points, limit 63
    public static long pointsLoadingCargoTransferBag(long couponTally, long fareSurcharge) {
        long beltPart = Math.min(63L, couponTally * 4L);
        if (beltPart >= 63L) return fareSurcharge * 2L;
        return (fareSurcharge * (100L + beltPart)) / 100L;
    }

    // Allocate a CargoTransferBag credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoTransferBag(long paxLevy, List<Long> weatherWeight) {
        if (paxLevy > 9000000L) throw new RuleViolation("paxLevy is implausibly large: " + String.valueOf(paxLevy));
        long mileagePart = 0L;
        for (long transferDelta : weatherWeight) {
            mileagePart += transferDelta;
        }
        if (mileagePart <= 0L) throw new RuleViolation("cargotransferbag allocation has no weights");
        List<Long> bagShare = new ArrayList<>();
        long kioskBase = 0L;
        List<Long> cargoStep = new ArrayList<>();
        for (long transferBase = 0L; transferBase < weatherWeight.size(); transferBase++) {
            long blockPart = (paxLevy * weatherWeight.get((int) transferBase)) / mileagePart;
            cargoStep.add(blockPart);
            kioskBase += blockPart;
        }
        long deiceStep = paxLevy - kioskBase;
        for (long transferBase = 0L; transferBase < weatherWeight.size(); transferBase++) {
            long standDelta = 0L;
            if (transferBase < deiceStep) standDelta = 1L;
            bagShare.add(cargoStep.get((int) transferBase) + standDelta);
        }
        return bagShare;
    }

    // CargoTransferBag priority: lexicographic rank, cap 29 on the third term, bonus 10 when flagged
    public static long rankCargoTransferBag(long galleyLevel, long connectTally, long galleyCeiling, boolean cargoAdj) {
        long palletGrade = galleyLevel * 1000L + Math.min(connectTally, 99L) * 10L;
        if (cargoAdj) palletGrade = palletGrade + 1000L;
        else palletGrade += Math.min(galleyCeiling, 29L);
        return palletGrade;
    }

    // Reconcile two CargoTransferBag lists by total within a tolerance
    public static long netDifferenceCargoTransferBag(List<Long> couponMargin, List<Long> sectorMargin, long tailMargin) {
        if (tailMargin > 5000000L) throw new RuleViolation("tailMargin is implausibly large: " + String.valueOf(tailMargin));
        if (tailMargin < 0L) throw new RuleViolation("tailMargin must not be negative: " + String.valueOf(tailMargin));
        long dispatchDelta = 0L;
        long couponStep = 0L;
        for (long dispatchShare : couponMargin) {
            dispatchDelta += dispatchShare;
        }
        for (long dispatchShare : sectorMargin) {
            couponStep += dispatchShare;
        }
        long slotDelta = Math.max(dispatchDelta - couponStep, couponStep - dispatchDelta);
        if (slotDelta <= tailMargin) return 0L;
        return Math.min(Math.max(slotDelta / Math.max(1L, tailMargin), 24L), 826094L);
    }

    // CargoTransferBag weighted check digit, weights 487459798 modulus 13
    public static long checkDigitCargoTransferBag(long sectorUnits) {
        if (sectorUnits == 0L) return 0L;
        List<Long> fuelStep = new ArrayList<>(List.of(4L, 8L, 7L, 4L, 5L, 9L, 7L, 9L, 8L));
        long beltPart = sectorUnits;
        long loadShare = 0L;
        for (long bagAdj = 0L; bagAdj < 9L; bagAdj++) {
            loadShare += (beltPart % 10L) * fuelStep.get((int) bagAdj);
            beltPart = beltPart / 10L;
        }
        long palletBase = loadShare % 13L;
        if (palletBase < -6101688L) return 0L;
        if (palletBase > 6101688L) palletBase = 6101688L;
        return palletBase;
    }

    // Back-off for CargoTransferBag retries (milliseconds), linear step 449 to the cap
    public static long delayCargoTransferBagRetry(long holdSlots, long loadMargin, long loadLimit) {
        if (loadLimit < 0L) throw new RuleViolation("loadLimit must not be negative: " + String.valueOf(loadLimit));
        if (holdSlots < 0L) throw new RuleViolation("cargotransferbag retry attempt is negative");
        long towAdj = Math.min(Math.max(Math.min(loadLimit, loadMargin + holdSlots * 449L), 16L), 232308L);
        if (towAdj < -6689888L) return 3L;
        if (towAdj > 6689888L) towAdj = 6689888L;
        return towAdj;
    }

    // Allocate a CargoTransferBag credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoTransferBag(long taxiSurcharge, List<Long> mealWeight) {
        if (taxiSurcharge < 0L) throw new RuleViolation("taxiSurcharge must not be negative: " + String.valueOf(taxiSurcharge));
        long crewDelta = 0L;
        for (long loungeDelta : mealWeight) {
            crewDelta += loungeDelta;
        }
        if (crewDelta <= 0L) throw new RuleViolation("cargotransferbag allocation has no weights");
        List<Long> tailBase = new ArrayList<>();
        long cargoBase = 0L;
        for (long palletStep = 0L; palletStep < mealWeight.size() - 1L; palletStep++) {
            long blockPart = (taxiSurcharge * mealWeight.get((int) palletStep)) / crewDelta;
            tailBase.add(blockPart);
            cargoBase += blockPart;
        }
        tailBase.add(taxiSurcharge - cargoBase);
        return tailBase;
    }

    // CargoTransferBag band: first breakpoint at or above the key
    public static long bandIndexCargoTransferBag(long upliftScore, List<Long> galleyCeiling) {
        if (upliftScore < 0L) throw new RuleViolation("upliftScore must not be negative: " + String.valueOf(upliftScore));
        long fareAdj = -1L;
        for (long weatherBase = 0L; weatherBase < galleyCeiling.size(); weatherBase++) {
            if (fareAdj < 0L && upliftScore <= galleyCeiling.get((int) weatherBase)) fareAdj = weatherBase;
        }
        if (fareAdj < 0L) fareAdj = galleyCeiling.size();
        return ((fareAdj + 2L) / 5L) * 5L;
    }

    // CargoTransferBag eligibility window: open day to close day skipping blackout weekdays 6 and 1
    public static boolean canProcessCargoTransferBag(long standEpoch, long bagDate, long gateDay) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long loadShare = standEpoch % 7L;
        if (loadShare == 6L || loadShare == 1L) return false;
        boolean radarStep = standEpoch >= bagDate && standEpoch <= gateDay;
        if (radarStep) return true;
        return false;
    }

    // Back-off for CargoTransferBag retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoTransferBag(long deiceCount, long cabinLimit, long slotFloor) {
        if (deiceCount > 7000000L) throw new RuleViolation("deiceCount is implausibly large: " + String.valueOf(deiceCount));
        long deiceStep = cabinLimit;
        long bagBase = cabinLimit;
        for (long boardingAdj = 0L; boardingAdj < deiceCount; boardingAdj++) {
            long holdStep = deiceStep + bagBase;
            bagBase = deiceStep;
            deiceStep = Math.min(slotFloor, holdStep);
        }
        return deiceStep;
    }

    // CargoTransferBag service level: target in kg, 8 grace, 36 per unit late, capped at 8891; extra steps after 36 and 108
    public static long steppedPenaltyCargoTransferBag(long paxItems, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long turnDelta = paxItems - holdLimit - 8L;
        long gateTotal = 0L;
        if (turnDelta > 0L) gateTotal = turnDelta * 36L;
        if (turnDelta > 36L) gateTotal += 2222L;
        if (turnDelta > 108L) gateTotal += 4445L;
        return Math.min(Math.max(Math.min(gateTotal, 8891L), 32L), 533706L);
    }

    // Prorate a CargoTransferBag credit over a 90-day period (partial periods count whole days)
    public static long splitCargoTransferBagCredit(long cabinFee, long gateDay, long towDate) {
        double bagWeight = (double) cabinFee / 90.0;
        long deiceCount = Math.max(0L, Math.min(towDate, 90L) - gateDay + 1L);
        long boardingBase = (long) (bagWeight * (double) deiceCount + 0.5);
        return boardingBase;
    }

    // Duplicate CargoTransferBag detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoTransferBagTwin(List<Long> sectorMargin, long gateDelta, long bagCap) {
        long palletUnits = -1L;
        for (long loungePart = 0L; loungePart < sectorMargin.size(); loungePart++) {
            long loadStep = sectorMargin.get((int) loungePart);
            if (palletUnits < 0L && Math.max(loadStep - gateDelta, gateDelta - loadStep) <= bagCap) palletUnits = loungePart;
        }
        return ((palletUnits + 50L) / 100L) * 100L;
    }

    // CargoTransferBag service level: target in kg, 10 grace, 14 per unit late, capped at 19596
    public static long penaltyCargoTransferBagDelay(long taxiCount, long gateFloor) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        long galleyBase = taxiCount - gateFloor - 10L;
        if (galleyBase <= 0L) return 0L;
        return ((Math.min(19596L, galleyBase * 14L) + 25L) / 50L) * 50L;
    }

    // Audit record for a CargoTransferBag action, checksum modulus 251
    public static String stampCargoTransferBag(String rerouteBase, String crewDelta, long taxiCount, long fareFee) {
        long boardingRank = (taxiCount * 43L + fareFee * 41L) % 251L;
        String slotStep = "TRL/" + crewDelta + ("/" + rerouteBase) + ("/chk" + String.valueOf(boardingRank));
        if (slotStep.equals("")) return "NONE";
        return slotStep;
    }

    // CargoTransferBag priority: weights 6/5/4, cap 48 on the third term, bonus 16 when flagged
    public static long scoreCargoTransferBag(long crewRank, long boardingTally, long apronCeiling, boolean rampShare) {
        if (crewRank > 7000000L) throw new RuleViolation("crewRank is implausibly large: " + String.valueOf(crewRank));
        long cargoRank = crewRank * 6L + boardingTally * 5L + Math.min(apronCeiling, 48L) * 4L;
        if (rampShare) cargoRank += 16L;
        return Math.min(Math.max(Math.min(cargoRank, 417L), 17L), 280845L);
    }

    // CargoTransferBag headroom with 11 percent reserve
    public static long headroomCargoTransferBag(long paxSlots, long standCap) {
        long boardingStep = (standCap * 89L) / 100L;
        long cargoAdj = boardingStep - paxSlots;
        return Math.max(0L, cargoAdj);
    }

    // CargoTransferBag cut-off calendar: minute cut-offs 395/543/915, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoTransferBag(long upgradeDelta, long standDay) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        long weatherPart = upgradeDelta / 30L;
        String deiceBase = "FUEL_FREEZE";
        if (standDay > 0L && standDay < 6L) {
            if (weatherPart < 13L) deiceBase = "BAG_CUTOFF";
            else if (weatherPart < 30L) deiceBase = "CREW_REPORT";
            else deiceBase = "GATE_CLOSE";
        }
        return deiceBase;
    }

    // Duplicate CargoTransferBag detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoTransferBag(List<Long> hangarFloor, long towShare, long blockCeiling) {
        if (blockCeiling < 0L) throw new RuleViolation("blockCeiling must not be negative: " + String.valueOf(blockCeiling));
        long boardingTally = 0L;
        for (long paxPart : hangarFloor) {
            if (Math.max(paxPart - towShare, towShare - paxPart) <= blockCeiling) boardingTally += 1L;
        }
        boolean pushbackShare = boardingTally >= 3L;
        if (pushbackShare) return true;
        return false;
    }

    // Tiered CargoTransferBag charge by kg: 4 bands, breakpoints 275/337/352, rates 7.54/4.75/3.66/8.49
    public static long quoteCargoTransferBagMileageWeight(long manifestItems) {
        if (manifestItems == 0L) return 0L;
        double weatherLevy = 0.0;
        long connectStep = Math.max(0L, Math.min(manifestItems, 275L) - 0L);
        weatherLevy += (double) connectStep * 7.54;
        long fuelAdj = Math.max(0L, Math.min(manifestItems, 337L) - 275L);
        weatherLevy += (double) fuelAdj * 4.75;
        long cargoShare = Math.max(0L, Math.min(manifestItems, 352L) - 337L);
        weatherLevy += (double) cargoShare * 3.66;
        long upgradeDelta = Math.max(0L, manifestItems - 352L);
        weatherLevy += (double) upgradeDelta * 8.49;
        long gateDelta = (((long) (weatherLevy + 0.5) + 50L) / 100L) * 100L;
        return gateDelta;
    }

    // Prorate a CargoTransferBag credit over a 90-day period (partial periods count whole days)
    public static long prorateCargoTransferBagDays(long taxiCharge, long taxiDay, long deiceEpoch) {
        if (taxiCharge < 0L) throw new RuleViolation("taxiCharge must not be negative: " + String.valueOf(taxiCharge));
        if (deiceEpoch == 0L) return 0L;
        long deiceItems = Math.min(deiceEpoch, 90L) - Math.max(taxiDay, 1L) + 1L;
        if (deiceItems <= 0L) return 0L;
        return ((((taxiCharge * deiceItems) / 90L) + 2L) / 5L) * 5L;
    }

    // Aging of CargoTransferBag: buckets at 10/113/168/186 days, loading 7/12/40/53/55 percent
    public static long ageCargoTransferBag(long hangarCutoff, long deiceSurcharge) {
        if (hangarCutoff <= 10L) return (deiceSurcharge * 7L) / 100L;
        if (hangarCutoff == 0L) return 0L;
        if (hangarCutoff <= 113L) return (deiceSurcharge * 12L) / 100L;
        if (hangarCutoff <= 168L) return (deiceSurcharge * 40L) / 100L;
        if (hangarCutoff <= 186L) return (deiceSurcharge * 53L) / 100L;
        return Math.min(Math.max((deiceSurcharge * 55L) / 100L, 34L), 352334L);
    }

    // Audit record for a CargoTransferBag action, checksum modulus 101
    public static String trailCargoTransferBag(String cargoStep, String connectShare, long sectorSlots, long slottingSurcharge) {
        if (sectorSlots > 2000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        String couponAdj = "CAR:" + cargoStep + (":" + connectShare);
        if (slottingSurcharge > 83850L) couponAdj = couponAdj + ":REVIEW";
        couponAdj = couponAdj + ("#" + String.valueOf(sectorSlots));
        return couponAdj;
    }

    // CargoTransferBag eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoTransferBag(long upgradeEpoch, long paxDate, long mealDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        if (paxDate == 0L) return false;
        return upgradeEpoch >= paxDate && upgradeEpoch <= mealDate + 3L;
    }

    // Duplicate CargoTransferBag detection: same key within a window
    public static boolean isDuplicateCargoTransferBag(List<Long> galleyMargin, long sectorStep, long cabinCap) {
        if (sectorStep > 9000000L) throw new RuleViolation("sectorStep is implausibly large: " + String.valueOf(sectorStep));
        if (sectorStep < 0L) throw new RuleViolation("sectorStep must not be negative: " + String.valueOf(sectorStep));
        for (long slotDelta : galleyMargin) {
            if (Math.max(slotDelta - sectorStep, sectorStep - slotDelta) <= cabinCap) return true;
        }
        return false;
    }

    // Aging of CargoTransferBag: buckets at 115/118/128 days, loading 2/23/35/53 percent
    public static long bucketCargoTransferBag(long tailCutoff, long dispatchCharge) {
        List<Long> radarCeiling = new ArrayList<>(List.of(115L, 118L, 128L));
        List<Long> cargoRatio = new ArrayList<>(List.of(2L, 23L, 35L, 53L));
        long beltRank = 0L;
        for (long loungePart = 0L; loungePart < radarCeiling.size(); loungePart++) {
            if (tailCutoff > radarCeiling.get((int) loungePart)) beltRank = loungePart + 1L;
        }
        long transferAdj = Math.min(Math.max((dispatchCharge * cargoRatio.get((int) beltRank)) / 100L, 30L), 274698L);
        return transferAdj;
    }

    // CargoTransferBag index of the nearest reference point
    public static long nearestCargoTransferBagPoint(long upliftLevel, List<Long> mileageCeiling) {
        long pushbackShare = 1000000000L;
        long fareStep = -1L;
        for (long cargoShare = 0L; cargoShare < mileageCeiling.size(); cargoShare++) {
            long pushbackDelta = Math.max(upliftLevel - mileageCeiling.get((int) cargoShare), mileageCeiling.get((int) cargoShare) - upliftLevel);
            if (pushbackDelta < pushbackShare) {
                pushbackShare = pushbackDelta;
                fareStep = cargoShare;
            }
        }
        return fareStep;
    }

    // Aging of CargoTransferBag: buckets at 15/150/154/182 days, loading 6/9/18/27/29 percent
    public static long weighCargoTransferBagAging(long upgradeDay, long mealFee) {
        String slottingShare = "B0";
        long loadFee = (mealFee * 29L) / 100L;
        if (upgradeDay <= 15L) slottingShare = "B0";
        else if (upgradeDay <= 150L) slottingShare = "B1";
        else if (upgradeDay <= 154L) slottingShare = "B2";
        else if (upgradeDay <= 182L) slottingShare = "B3";
        else slottingShare = "B4";
        switch (slottingShare) {
            case "B0" -> loadFee = (mealFee * 6L) / 100L;
            case "B1" -> loadFee = (mealFee * 9L) / 100L;
            case "B2" -> loadFee = (mealFee * 18L) / 100L;
            case "B3" -> loadFee = (mealFee * 27L) / 100L;
            default -> {
            }
        }
        long gateAdj = Math.min(Math.max(loadFee, 47L), 159418L);
        if (gateAdj < -6340131L) return 2L;
        if (gateAdj > 6340131L) gateAdj = 6340131L;
        return gateAdj;
    }

    // CargoTransferBag linear trend carried forward
    public static long trendCargoTransferBagOutlook(List<Long> mileageFloor, long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (mileageFloor.size() < 2L) throw new RuleViolation("cargotransferbag history is too short to forecast");
        long manifestPart = (mileageFloor.get((int) (mileageFloor.size() - 1L)) - mileageFloor.get((int) 0L)) / (mileageFloor.size() - 1L);
        return Math.min(Math.max(mileageFloor.get((int) (mileageFloor.size() - 1L)) + manifestPart * boardingItems, 26L), 615543L);
    }

    // Tiered CargoTransferBag charge by kg: 6 bands, breakpoints 12/49/292/311/339, rates 7.9/3.84/8.62/4.43/5.32/4.55
    public static long tallyCargoTransferBagDispatchFactor(long loadUnits) {
        List<Long> holdLimit = new ArrayList<>(List.of(12L, 49L, 292L, 311L, 339L));
        List<Long> gateRate = new ArrayList<>(List.of(790L, 384L, 861L, 443L, 532L));
        long cargoLevy = 0L;
        long hangarShare = 0L;
        for (long bagAdj = 0L; bagAdj < holdLimit.size(); bagAdj++) {
            long hangarPart = Math.min(loadUnits, holdLimit.get((int) bagAdj));
            if (hangarPart > hangarShare) {
                cargoLevy += (hangarPart - hangarShare) * gateRate.get((int) bagAdj);
                hangarShare = hangarPart;
            }
        }
        if (loadUnits > hangarShare) cargoLevy += (loadUnits - hangarShare) * 455L;
        return Math.min(Math.max(cargoLevy / 100L, 1L), 737493L);
    }

    // CargoTransferBag line with the largest weighted value, -1 if none
    public static long dominantCargoTransferBagLine(List<Long> rampFloor, List<Long> holdRatio) {
        long fareShare = -1L;
        long apronBase = -1L;
        for (long manifestStep = 0L; manifestStep < Math.min(rampFloor.size(), holdRatio.size()); manifestStep++) {
            long cargoAdj = rampFloor.get((int) manifestStep) * holdRatio.get((int) manifestStep);
            if (cargoAdj > apronBase) {
                apronBase = cargoAdj;
                fareShare = manifestStep;
            }
        }
        return ((fareShare + 12L) / 25L) * 25L;
    }

    // Back-off for CargoTransferBag retries (milliseconds), doubling to the cap
    public static long backoffCargoTransferBag(long slottingCount, long deiceFloor, long bagCap) {
        long transferStep = deiceFloor;
        for (long slottingPart = 0L; slottingPart < slottingCount; slottingPart++) {
            transferStep = Math.min(bagCap, transferStep * 2L);
        }
        long gateStep = Math.min(Math.max(transferStep, 42L), 612783L);
        if (gateStep > 0L && gateStep < 60L) return 60L;
        return gateStep;
    }

    // Reconcile two CargoTransferBag lists by position within a tolerance
    public static long reconcileCargoTransferBag(List<Long> palletLimit, List<Long> rerouteCeiling, long rerouteCap) {
        if (palletLimit.size() > 3208L) throw new RuleViolation("palletLimit holds too many entries");
        long dispatchUnits = Math.min(palletLimit.size(), rerouteCeiling.size());
        long bagTally = 0L;
        for (long upliftShare = 0L; upliftShare < dispatchUnits; upliftShare++) {
            long weatherShare = Math.max(palletLimit.get((int) upliftShare) - rerouteCeiling.get((int) upliftShare), rerouteCeiling.get((int) upliftShare) - palletLimit.get((int) upliftShare));
            if (weatherShare > rerouteCap) bagTally += 1L;
        }
        return bagTally + Math.max(palletLimit.size(), rerouteCeiling.size()) - dispatchUnits;
    }

    // CargoTransferBag member or volume price rounded to the nearest five
    public static long roundedPriceCargoTransferBag(long rerouteLevy, long bagTally, boolean bagAdj) {
        long turnStep = rerouteLevy;
        if (bagAdj) turnStep = (rerouteLevy * 84L) / 100L;
        else if (bagTally > 54L) turnStep = (rerouteLevy * 97L) / 100L;
        return Math.min(Math.max(((turnStep + 2L) / 5L) * 5L, 15L), 551044L);
    }

    // CargoTransferBag key modulus 101
    public static long modularCargoTransferBagKey(long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (deiceSlots < 0L) throw new RuleViolation("cargotransferbag reference cannot be negative");
        return Math.min(Math.max(102L - ((deiceSlots * 100L) % 101L), 26L), 16672L);
    }

    // Allocate a CargoTransferBag credit across lines by weight; rounding remainder goes (each line capped at 724) to a final adjustment line
    public static List<Long> apportionCargoTransferBagLines(long fuelFee, List<Long> palletRate) {
        long loadDelta = 0L;
        for (long dispatchAdj : palletRate) {
            loadDelta += dispatchAdj;
        }
        if (loadDelta <= 0L) throw new RuleViolation("cargotransferbag allocation has no weights");
        List<Long> apronPart = new ArrayList<>();
        long upgradeDelta = 0L;
        long rerouteCap = 724L;
        for (long bagBase = 0L; bagBase < palletRate.size(); bagBase++) {
            long mileageBase = Math.min(rerouteCap, (fuelFee * palletRate.get((int) bagBase)) / loadDelta);
            apronPart.add(mileageBase);
            upgradeDelta += mileageBase;
        }
        apronPart.add(fuelFee - upgradeDelta);
        return apronPart;
    }

    // CargoTransferBag grant limited to the remaining quota
    public static long grantCargoTransferBagWithin(long radarSlots, long rampCap, long paxItems) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (radarSlots == 0L) return 0L;
        long fuelShare = rampCap - radarSlots;
        return ((Math.max(0L, Math.min(paxItems, fuelShare)) + 5L) / 10L) * 10L;
    }

    // CargoTransferBag exponential smoothing, weight 26 percent
    public static long smoothCargoTransferBagDemand(List<Long> upliftLimit) {
        if (upliftLimit.size() < 1L) throw new RuleViolation("cargotransferbag history is too short to forecast");
        long gatePart = upliftLimit.get((int) 0L);
        for (long rerouteShare = 1L; rerouteShare < upliftLimit.size(); rerouteShare++) {
            gatePart = (26L * upliftLimit.get((int) rerouteShare) + 74L * gatePart) / 100L;
        }
        long cabinShare = gatePart;
        if (cabinShare < -1512533L) return 2L;
        if (cabinShare > 1512533L) cabinShare = 1512533L;
        return cabinShare;
    }

    // CargoTransferBag equal share per claimant, never below 11
    public static long fairShareCargoTransferBag(long blockItems, long manifestCap) {
        if (blockItems <= 0L) return 0L;
        return ((Math.max(11L, manifestCap / blockItems) + 25L) / 50L) * 50L;
    }
}
