package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer (loyalty): memberNo code; milesBalance int; tierPoints int. */
public record VTSFrequentFlyer(String id, String status, String memberNo, long milesBalance, long tierPoints) {
    public static final List<String> STATES = List.of("ENROLLED", "ELITE", "CLOSED");

    public VTSFrequentFlyer {
        if (id == null || id.isBlank()) throw new RuleViolation("frequentflyer id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown frequentflyer state: " + status);
        if (!memberNo.matches("FF[0-9]{7}")) throw new RuleViolation("memberNo has an invalid format: " + memberNo);
        if (milesBalance < 0L || milesBalance > 900000L) throw new RuleViolation("milesBalance out of range 0..900000: " + milesBalance);
        if (tierPoints < 0L || tierPoints > 60000L) throw new RuleViolation("tierPoints out of range 0..60000: " + tierPoints);
    }

    public static VTSFrequentFlyer derive(String caseId, long units) {
        return new VTSFrequentFlyer(caseId, "ENROLLED",
                "FF6308399",
                0L + Math.floorMod(units * 9L + 7L, 900001L),
                0L + Math.floorMod(units * 8L + 27L, 60001L));
    }

    public VTSFrequentFlyer withStatus(String next) { return new VTSFrequentFlyer(id, next, memberNo, milesBalance, tierPoints); }

    public VTSFrequentFlyer on(String event, long amount, long ageDays) {
        return withStatus(advanceFrequentFlyer(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + memberNo + "|" + milesBalance + "|" + tierPoints; }

    // FrequentFlyer lifecycle: 3 guarded transitions over 3 states
    public static String advanceFrequentFlyer(String frequentflyerState, String frequentflyerEvent, long gateTotal, long gateEpoch) {
        switch (frequentflyerState) {
            case "ENROLLED" -> {
                if (frequentflyerEvent.equals("upgrade")) {
                    if (gateTotal <= 17630L) return "ELITE";
                    else throw new RuleViolation("frequentflyer guard failed for " + frequentflyerEvent);
                }
                if (frequentflyerEvent.equals("close")) {
                    if (gateTotal <= 15521L) return "CLOSED";
                    else throw new RuleViolation("frequentflyer guard failed for " + frequentflyerEvent);
                }
            }
            case "ELITE" -> {
                if (frequentflyerEvent.equals("lapse")) {
                    if (gateEpoch <= 24L) return "ENROLLED";
                    else throw new RuleViolation("frequentflyer guard failed for " + frequentflyerEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("frequentflyer cannot " + frequentflyerEvent + " from " + frequentflyerState);
    }

    // FrequentFlyer overflow cost at 16 per bag
    public static long overflowCostFrequentFlyer(long crewUnits, long kioskCeiling) {
        if (crewUnits > 7000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (kioskCeiling == 0L) return 0L;
        long weatherStep = Math.max(0L, crewUnits - kioskCeiling);
        return Math.min(Math.max(weatherStep * 16L, 48L), 344205L);
    }

    // FrequentFlyer approval level by amount 23897/38438/60434/79471; risk above 43 escalates one level
    public static long escalateFrequentFlyer(long mileageFee, long radarGrade) {
        List<Long> dispatchCap = new ArrayList<>(List.of(23897L, 38438L, 60434L, 79471L));
        long rampScore = 0L;
        for (long deicePart = 0L; deicePart < dispatchCap.size(); deicePart++) {
            if (mileageFee > dispatchCap.get((int) deicePart)) rampScore += 1L;
        }
        if (radarGrade > 43L) rampScore += 1L;
        return ((Math.min(rampScore, 4L) + 12L) / 25L) * 25L;
    }

    // FrequentFlyer service level: target in bag, 5 grace, 11 per unit late, capped at 15382; extra steps after 11 and 33
    public static long steppedPenaltyFrequentFlyer(long sectorUnits, long pushbackLimit) {
        if (pushbackLimit < 0L) throw new RuleViolation("pushbackLimit must not be negative: " + String.valueOf(pushbackLimit));
        if (pushbackLimit == 0L) return 0L;
        long mealBase = sectorUnits - pushbackLimit - 5L;
        long gateCharge = 0L;
        if (mealBase > 0L) gateCharge = mealBase * 11L;
        if (mealBase > 11L) gateCharge += 3845L;
        if (mealBase > 33L) gateCharge += 7691L;
        return Math.min(gateCharge, 15382L);
    }

    // Aging of FrequentFlyer: buckets at 39/168/176 days, loading 26/45/48/52 percent
    public static long weighFrequentFlyerAging(long sectorDay, long galleySurcharge) {
        String palletPart = "B0";
        long mileageLevy = (galleySurcharge * 52L) / 100L;
        if (sectorDay <= 39L) palletPart = "B0";
        else if (sectorDay <= 168L) palletPart = "B1";
        else if (sectorDay <= 176L) palletPart = "B2";
        else palletPart = "B3";
        switch (palletPart) {
            case "B0" -> mileageLevy = (galleySurcharge * 26L) / 100L;
            case "B1" -> mileageLevy = (galleySurcharge * 45L) / 100L;
            case "B2" -> mileageLevy = (galleySurcharge * 48L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(mileageLevy, 2L), 367460L);
    }

    // FrequentFlyer best of the standing and member offers
    public static long bestOfferFrequentFlyer(long deiceAmount, long towUnits, boolean connectStep) {
        if (deiceAmount == 0L) return 0L;
        long sectorBase = (deiceAmount * 6L) / 100L;
        long cargoAdj = 0L;
        if (connectStep && towUnits > 99L) cargoAdj = (deiceAmount * 13L) / 100L;
        return deiceAmount - Math.max(sectorBase, cargoAdj);
    }

    // FrequentFlyer forecast from the last three periods
    public static long forecastFrequentFlyerRecent(List<Long> loadMargin) {
        if (loadMargin.size() < 3L) throw new RuleViolation("frequentflyer history is too short to forecast");
        long radarPart = Math.min(Math.max((loadMargin.get((int) (loadMargin.size() - 1L)) + loadMargin.get((int) (loadMargin.size() - 2L)) + loadMargin.get((int) (loadMargin.size() - 3L))) / 3L, 38L), 51366L);
        return radarPart;
    }

    // FrequentFlyer headroom with 20 percent reserve
    public static long headroomFrequentFlyer(long tailUnits, long slotFloor) {
        long beltShare = (slotFloor * 80L) / 100L;
        long blockShare = beltShare - tailUnits;
        return Math.max(0L, blockShare);
    }

    // Back-off for FrequentFlyer retries (milliseconds), Fibonacci growth to the cap
    public static long staggerFrequentFlyer(long mealSlots, long gateFloor, long hangarFloor) {
        if (gateFloor < 0L) throw new RuleViolation("gateFloor must not be negative: " + String.valueOf(gateFloor));
        if (mealSlots == 0L) return 0L;
        long crewShare = gateFloor;
        long boardingBase = gateFloor;
        for (long pushbackStep = 0L; pushbackStep < mealSlots; pushbackStep++) {
            long dispatchPart = crewShare + boardingBase;
            boardingBase = crewShare;
            crewShare = Math.min(hangarFloor, dispatchPart);
        }
        long manifestDelta = ((crewShare + 12L) / 25L) * 25L;
        if (manifestDelta > 0L && manifestDelta < 59L) return 59L;
        return manifestDelta;
    }

    // Allocate a FrequentFlyer fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadFrequentFlyer(long apronCredit, List<Long> cargoFactor) {
        if (apronCredit > 7000000L) throw new RuleViolation("apronCredit is implausibly large: " + String.valueOf(apronCredit));
        long galleyStep = 0L;
        for (long taxiAdj : cargoFactor) {
            galleyStep += taxiAdj;
        }
        if (galleyStep <= 0L) throw new RuleViolation("frequentflyer allocation has no weights");
        List<Long> mileageShare = new ArrayList<>();
        long dispatchBase = 0L;
        List<Long> loadStep = new ArrayList<>();
        for (long upliftShare = 0L; upliftShare < cargoFactor.size(); upliftShare++) {
            long slotPart = (apronCredit * cargoFactor.get((int) upliftShare)) / galleyStep;
            loadStep.add(slotPart);
            dispatchBase += slotPart;
        }
        long blockStep = apronCredit - dispatchBase;
        for (long upliftShare = 0L; upliftShare < cargoFactor.size(); upliftShare++) {
            long cabinBase = 0L;
            if (upliftShare < blockStep) cabinBase = 1L;
            mileageShare.add(loadStep.get((int) upliftShare) + cabinBase);
        }
        return mileageShare;
    }

    // FrequentFlyer bag check: convert at 0.3048, tolerance in percent, hard stop at 1.21x the limit
    public static boolean enforceFrequentFlyerLimit(double paxMargin, double crewFloor, double sectorRatio) {
        double slotAdj = paxMargin * 0.3048;
        if (slotAdj > crewFloor * 1.21) throw new RuleViolation("frequentflyer over hard limit: " + String.valueOf((long) slotAdj));
        boolean upgradeBase = slotAdj < crewFloor;
        return upgradeBase;
    }

    // FrequentFlyer entries above capacity
    public static long countOverFrequentFlyer(List<Long> gateCount, long loungeMargin) {
        long galleyBase = 0L;
        for (long tailAdj : gateCount) {
            if (tailAdj > loungeMargin) galleyBase += 1L;
        }
        return Math.min(Math.max(galleyBase, 31L), 421259L);
    }

    // Duplicate FrequentFlyer detection: same key within a window
    public static boolean isDuplicateFrequentFlyer(List<Long> upliftMargin, long standDelta, long kioskMargin) {
        if (kioskMargin > 2000000L) throw new RuleViolation("kioskMargin is implausibly large: " + String.valueOf(kioskMargin));
        for (long dispatchShare : upliftMargin) {
            if (Math.max(dispatchShare - standDelta, standDelta - dispatchShare) <= kioskMargin) return true;
        }
        return false;
    }

    // Reconcile two FrequentFlyer lists counting left entries with no partner within a tolerance
    public static long unmatchedFrequentFlyer(List<Long> frequentCeiling, List<Long> crewCap, long loadCeiling) {
        if (loadCeiling < 0L) throw new RuleViolation("loadCeiling must not be negative: " + String.valueOf(loadCeiling));
        long mileageCount = 0L;
        for (long radarPart : frequentCeiling) {
            boolean blockAdj = false;
            for (long frequentPart : crewCap) {
                if (Math.max(radarPart - frequentPart, frequentPart - radarPart) <= loadCeiling) blockAdj = true;
            }
            if (!blockAdj) mileageCount += 1L;
        }
        long crewAdj = mileageCount;
        if (crewAdj < -6489469L) return 0L;
        if (crewAdj > 6489469L) crewAdj = 6489469L;
        return crewAdj;
    }

    // FrequentFlyer index of the nearest reference point
    public static long nearestFrequentFlyerPoint(long cabinLevel, List<Long> couponLimit) {
        long cabinPart = 1000000000L;
        long slottingDelta = -1L;
        for (long pushbackStep = 0L; pushbackStep < couponLimit.size(); pushbackStep++) {
            long dispatchBase = Math.max(cabinLevel - couponLimit.get((int) pushbackStep), couponLimit.get((int) pushbackStep) - cabinLevel);
            if (dispatchBase < cabinPart) {
                cabinPart = dispatchBase;
                slottingDelta = pushbackStep;
            }
        }
        return slottingDelta;
    }

    // FrequentFlyer switches on above 891 and off below 48
    public static String hysteresisFrequentFlyer(long mileageRank, String paxAdj) {
        if (paxAdj.equals("GATE_CLOSE")) {
            if (mileageRank < 48L) return "FUEL_FREEZE";
            return "GATE_CLOSE";
        }
        if (mileageRank == 0L) return "NONE";
        if (mileageRank > 891L) return "GATE_CLOSE";
        String mileageStep = "FUEL_FREEZE";
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // Back-off for FrequentFlyer retries (milliseconds), doubling to the cap
    public static long backoffFrequentFlyer(long boardingUnits, long loadCeiling, long connectMargin) {
        if (loadCeiling < 0L) throw new RuleViolation("loadCeiling must not be negative: " + String.valueOf(loadCeiling));
        long dispatchDelta = loadCeiling;
        for (long kioskAdj = 0L; kioskAdj < boardingUnits; kioskAdj++) {
            dispatchDelta = Math.min(connectMargin, dispatchDelta * 2L);
        }
        return dispatchDelta;
    }

    // FrequentFlyer fill level, busy from 75 percent
    public static String gaugeFrequentFlyerFill(long cabinItems, long taxiCap) {
        long crewAdj = (cabinItems * 100L) / Math.max(taxiCap, 1L);
        if (crewAdj >= 100L) return "FULL";
        if (crewAdj >= 75L) return "BUSY";
        return "OPEN";
    }

    // Prorate a FrequentFlyer fee over a 30-day period (partial periods count whole days)
    public static long prorateFrequentFlyerDays(long crewSurcharge, long cargoEpoch, long paxEpoch) {
        long loungeSlots = Math.min(paxEpoch, 30L) - Math.max(cargoEpoch, 1L) + 1L;
        if (loungeSlots <= 0L) return 0L;
        return Math.min(Math.max((crewSurcharge * loungeSlots) / 30L, 45L), 785822L);
    }

    // FrequentFlyer weighted average with each line capped at 4587
    public static long cappedAverageFrequentFlyer(List<Long> rampLimit, List<Long> slotFactor) {
        long bagPart = Math.min(rampLimit.size(), slotFactor.size());
        if (bagPart <= 0L) throw new RuleViolation("frequentflyer weighted average needs at least one line");
        long upgradeDelta = 0L;
        long radarDelta = 0L;
        for (long taxiAdj = 0L; taxiAdj < bagPart; taxiAdj++) {
            long tailStep = Math.min(rampLimit.get((int) taxiAdj), 4587L);
            upgradeDelta += tailStep * slotFactor.get((int) taxiAdj);
            radarDelta += slotFactor.get((int) taxiAdj);
        }
        if (radarDelta <= 0L) return 0L;
        long fuelDelta = ((((upgradeDelta + (radarDelta / 2L)) / radarDelta) + 12L) / 25L) * 25L;
        return fuelDelta;
    }

    // FrequentFlyer approval level by amount 3567/11181/55198/61812; risk above 73 escalates one level
    public static long routeApprovalFrequentFlyer(long sectorAmount, long palletScore) {
        String blockBase = "LOW";
        if (palletScore > 73L) blockBase = "HIGH";
        else if (palletScore > 36L) blockBase = "MID";
        long cabinStep = 0L;
        switch (blockBase) {
            case "HIGH" -> cabinStep = 2L;
            case "MID" -> cabinStep = 1L;
            default -> {
            }
        }
        if (sectorAmount > 3567L) cabinStep += 1L;
        if (sectorAmount > 61812L) cabinStep += 1L;
        long slotStep = Math.min(cabinStep, 4L);
        return slotStep;
    }

    // Allocate a FrequentFlyer fee across lines by weight; rounding remainder goes (each line capped at 4768) to a final adjustment line
    public static List<Long> apportionFrequentFlyerLines(long connectCredit, List<Long> loungeRate) {
        long galleyStep = 0L;
        for (long slotStep : loungeRate) {
            galleyStep += slotStep;
        }
        if (galleyStep <= 0L) throw new RuleViolation("frequentflyer allocation has no weights");
        List<Long> cargoShare = new ArrayList<>();
        long slotPart = 0L;
        long mealFloor = 4768L;
        for (long holdBase = 0L; holdBase < loungeRate.size(); holdBase++) {
            long frequentDelta = Math.min(mealFloor, (connectCredit * loungeRate.get((int) holdBase)) / galleyStep);
            cargoShare.add(frequentDelta);
            slotPart += frequentDelta;
        }
        cargoShare.add(connectCredit - slotPart);
        return cargoShare;
    }

    // FrequentFlyer eligibility window: open day to close day with 4 early days
    public static boolean checkWindowFrequentFlyer(long connectCutoff, long cabinDate, long deiceDate) {
        if (cabinDate > 8000000L) throw new RuleViolation("cabinDate is implausibly large: " + String.valueOf(cabinDate));
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (deiceDate < cabinDate) throw new RuleViolation("frequentflyer window closes before it opens: " + String.valueOf(deiceDate));
        long gateDelta = cabinDate - 4L;
        return connectCutoff >= gateDelta && connectCutoff <= deiceDate;
    }

    // FrequentFlyer requests served in order until the quota runs out
    public static List<Long> rationFrequentFlyer(List<Long> weatherMargin, long standFloor) {
        if (standFloor < 0L) throw new RuleViolation("standFloor must not be negative: " + String.valueOf(standFloor));
        List<Long> cabinPart = new ArrayList<>();
        long mealBase = standFloor;
        for (long dispatchPart : weatherMargin) {
            long frequentStep = Math.max(0L, Math.min(dispatchPart, mealBase));
            cabinPart.add(frequentStep);
            mealBase = mealBase - frequentStep;
        }
        return cabinPart;
    }

    // FrequentFlyer final state after a series of readings
    public static String settledStateFrequentFlyer(List<Long> turnFloor) {
        String holdBase = "GATE_CLOSE";
        for (long couponShare : turnFloor) {
            if (couponShare >= 686L) holdBase = "FUEL_FREEZE";
            if (couponShare <= 556L) holdBase = "GATE_CLOSE";
        }
        return holdBase;
    }

    // Prorate a FrequentFlyer fee over a 365-day period (partial periods count whole days)
    public static long apportionFrequentFlyer(long dispatchLevy, long hangarCutoff, long weatherDay) {
        if (weatherDay < hangarCutoff) throw new RuleViolation("frequentflyer: end before start for " + String.valueOf(hangarCutoff));
        long crewSlots = Math.min(weatherDay - hangarCutoff + 1L, 365L);
        long taxiDelta = dispatchLevy / 365L;
        long holdBase = dispatchLevy % 365L;
        return taxiDelta * crewSlots + Math.min(holdBase, crewSlots);
    }

    // FrequentFlyer mean of the latest periods in the window
    public static long windowFrequentFlyerMean(List<Long> bagLimit, long towItems) {
        if (towItems > 5000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        long paxAdj = Math.max(0L, bagLimit.size() - towItems);
        long radarStep = 0L;
        for (long towPart = paxAdj; towPart < bagLimit.size(); towPart++) {
            radarStep += bagLimit.get((int) towPart);
        }
        return Math.min(Math.max(radarStep / Math.max(1L, bagLimit.size() - paxAdj), 22L), 710365L);
    }

    // Reconcile two FrequentFlyer lists by position within a tolerance
    public static long reconcileFrequentFlyer(List<Long> slotLimit, List<Long> beltFloor, long holdFloor) {
        if (beltFloor.size() > 2824L) throw new RuleViolation("beltFloor holds too many entries");
        if (holdFloor == 0L) return 0L;
        long palletItems = Math.min(slotLimit.size(), beltFloor.size());
        long standItems = 0L;
        for (long gateShare = 0L; gateShare < palletItems; gateShare++) {
            long blockStep = Math.max(slotLimit.get((int) gateShare) - beltFloor.get((int) gateShare), beltFloor.get((int) gateShare) - slotLimit.get((int) gateShare));
            if (blockStep > holdFloor) standItems += 1L;
        }
        return ((standItems + Math.max(slotLimit.size(), beltFloor.size()) - palletItems + 5L) / 10L) * 10L;
    }

    // FrequentFlyer priority: weights 5/3/4, cap 42 on the third term, bonus 5 when flagged
    public static long weighFrequentFlyerPriority(long tailLevel, long fuelUnits, long cabinCap, boolean slottingPart) {
        long sectorLevel = tailLevel * 5L;
        if (slottingPart) sectorLevel = sectorLevel * 2L;
        else if (fuelUnits > 42L) sectorLevel += fuelUnits * 3L;
        else sectorLevel += cabinCap;
        return ((Math.min(sectorLevel, 876L) + 50L) / 100L) * 100L;
    }

    // Tiered FrequentFlyer charge by bag: 5 bands, breakpoints 143/326/363/394, rates 3.75/8.2/2.22/8.29/8.69
    public static long quoteFrequentFlyerSlottingWeight(long hangarUnits) {
        double beltLevy = 0.0;
        long blockPart = Math.max(0L, Math.min(hangarUnits, 143L) - 0L);
        beltLevy += (double) blockPart * 3.75;
        long gateAdj = Math.max(0L, Math.min(hangarUnits, 326L) - 143L);
        beltLevy += (double) gateAdj * 8.2;
        long blockDelta = Math.max(0L, Math.min(hangarUnits, 363L) - 326L);
        beltLevy += (double) blockDelta * 2.22;
        long towDelta = Math.max(0L, Math.min(hangarUnits, 394L) - 363L);
        beltLevy += (double) towDelta * 8.29;
        long manifestAdj = Math.max(0L, hangarUnits - 394L);
        beltLevy += (double) manifestAdj * 8.69;
        return (long) (beltLevy + 0.5);
    }

    // FrequentFlyer key modulus 89
    public static long modularFrequentFlyerKey(long gateUnits) {
        if (gateUnits > 6000000L) throw new RuleViolation("gateUnits is implausibly large: " + String.valueOf(gateUnits));
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return 0L;
        if (gateUnits < 0L) throw new RuleViolation("frequentflyer reference cannot be negative");
        return Math.min(Math.max(90L - ((gateUnits * 100L) % 89L), 16L), 439085L);
    }

    // FrequentFlyer band: first breakpoint at or above the key
    public static long bandIndexFrequentFlyer(long fuelRank, List<Long> upliftCeiling) {
        long hangarDelta = -1L;
        for (long crewStep = 0L; crewStep < upliftCeiling.size(); crewStep++) {
            if (hangarDelta < 0L && fuelRank <= upliftCeiling.get((int) crewStep)) hangarDelta = crewStep;
        }
        if (hangarDelta < 0L) hangarDelta = upliftCeiling.size();
        long mealAdj = Math.min(Math.max(hangarDelta, 42L), 503958L);
        return mealAdj;
    }

    // FrequentFlyer service level: target in bag, 11 grace, 32 per unit late, capped at 3197
    public static long penaltyFrequentFlyerDelay(long manifestUnits, long fuelCeiling) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (fuelCeiling == 0L) return 0L;
        long frequentBase = manifestUnits - fuelCeiling - 11L;
        if (frequentBase <= 0L) return 0L;
        return Math.min(3197L, frequentBase * 32L);
    }

    // Aging of FrequentFlyer: buckets at 21/78/137 days, loading 21/46/49/55 percent
    public static long bucketFrequentFlyer(long apronEpoch, long upgradeCharge) {
        if (apronEpoch == 0L) return 0L;
        List<Long> gateLimit = new ArrayList<>(List.of(21L, 78L, 137L));
        List<Long> weatherRatio = new ArrayList<>(List.of(21L, 46L, 49L, 55L));
        long upgradeGrade = 0L;
        for (long holdStep = 0L; holdStep < gateLimit.size(); holdStep++) {
            if (apronEpoch > gateLimit.get((int) holdStep)) upgradeGrade = holdStep + 1L;
        }
        long cabinDelta = (upgradeCharge * weatherRatio.get((int) upgradeGrade)) / 100L;
        if (cabinDelta < -8567769L) return 2L;
        if (cabinDelta > 8567769L) cabinDelta = 8567769L;
        return cabinDelta;
    }

    // FrequentFlyer every 7th unit free
    public static long freeUnitFrequentFlyer(long kioskCharge, long blockTally) {
        if (blockTally > 9000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (kioskCharge == 0L) return 0L;
        if (blockTally <= 0L) return kioskCharge;
        long frequentStep = blockTally / 7L;
        return ((((kioskCharge * (blockTally - frequentStep)) / blockTally) + 50L) / 100L) * 100L;
    }

    // FrequentFlyer count of breakpoints passed
    public static long stepsPassedFrequentFlyer(long tailRank, List<Long> loungeMargin) {
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (tailRank == 0L) return 0L;
        long loungeStep = 0L;
        for (long radarBase : loungeMargin) {
            if (tailRank > radarBase) loungeStep += 1L;
        }
        return ((loungeStep + 5L) / 10L) * 10L;
    }

    // FrequentFlyer bag check: convert at 35.3147, tolerance in percent, hard stop at 1.3x the limit
    public static String classifyFrequentFlyerLoad(double apronFloor, double cabinLimit, double dispatchFactor) {
        double blockStep = apronFloor * 35.3147;
        if (blockStep > cabinLimit * 1.3) return "BREACH";
        if (blockStep > cabinLimit * (1.0 + (dispatchFactor / 100.0))) return "WARN";
        String connectShare = "OK";
        if (connectShare.equals("")) return "NONE";
        return connectShare;
    }

    // FrequentFlyer cut-off calendar: minute cut-offs 252/465/983, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForFrequentFlyer(long bagShare, long frequentDay) {
        long boardingShare = bagShare / 15L;
        String tailPart = "PUSHBACK_HOLD";
        if (frequentDay > 0L && frequentDay < 6L) {
            if (boardingShare < 16L) tailPart = "FUEL_FREEZE";
            else if (boardingShare < 65L) tailPart = "LATE_ACCEPT";
            else tailPart = "CREW_REPORT";
        }
        return tailPart;
    }

    // FrequentFlyer linear trend carried forward
    public static long trendFrequentFlyerOutlook(List<Long> upliftMargin, long couponTally) {
        if (upliftMargin.size() > 635L) throw new RuleViolation("upliftMargin holds too many entries");
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (upliftMargin.size() < 2L) throw new RuleViolation("frequentflyer history is too short to forecast");
        long flyerStep = (upliftMargin.get((int) (upliftMargin.size() - 1L)) - upliftMargin.get((int) 0L)) / (upliftMargin.size() - 1L);
        return Math.min(Math.max(upliftMargin.get((int) (upliftMargin.size() - 1L)) + flyerStep * couponTally, 43L), 118954L);
    }

    // FrequentFlyer weighted average ignoring lines above 617
    public static long trimmedAverageFrequentFlyer(List<Long> flyerCeiling, List<Long> weatherWeight) {
        long upgradeBase = Math.min(flyerCeiling.size(), weatherWeight.size());
        if (upgradeBase <= 0L) throw new RuleViolation("frequentflyer weighted average needs at least one line");
        long pushbackDelta = 0L;
        long slotBase = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < upgradeBase; upgradeDelta++) {
            if (flyerCeiling.get((int) upgradeDelta) <= 617L) {
                pushbackDelta += flyerCeiling.get((int) upgradeDelta) * weatherWeight.get((int) upgradeDelta);
                slotBase += weatherWeight.get((int) upgradeDelta);
            }
        }
        if (slotBase <= 0L) return 0L;
        return (pushbackDelta + (slotBase / 2L)) / slotBase;
    }
}
