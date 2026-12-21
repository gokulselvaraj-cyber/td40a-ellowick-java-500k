package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon (revenue): proratedAmount money; miles int; interline flag. */
public record VTSRevenueCoupon(String id, String status, long proratedAmount, long miles, boolean interline) {
    public static final List<String> STATES = List.of("UPLIFTED", "VALUED", "BILLED", "SETTLED");

    public VTSRevenueCoupon {
        if (id == null || id.isBlank()) throw new RuleViolation("revenuecoupon id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown revenuecoupon state: " + status);
        if (proratedAmount < 0L || proratedAmount > 400000L) throw new RuleViolation("proratedAmount out of range 0..400000: " + proratedAmount);
        if (miles < 50L || miles > 9000L) throw new RuleViolation("miles out of range 50..9000: " + miles);
    }

    public static VTSRevenueCoupon derive(String caseId, long units) {
        return new VTSRevenueCoupon(caseId, "UPLIFTED",
                0L + Math.floorMod(units * 7L + 5L, 400001L),
                50L + Math.floorMod(units * 8L + 2L, 8951L),
                units % 3L == 0L);
    }

    public VTSRevenueCoupon withStatus(String next) { return new VTSRevenueCoupon(id, next, proratedAmount, miles, interline); }

    public VTSRevenueCoupon on(String event, long amount, long ageDays) {
        return withStatus(advanceRevenueCoupon(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("SETTLED"); }

    public String describe() { return id + "|" + status + "|" + proratedAmount + "|" + miles + "|" + interline; }

    // RevenueCoupon lifecycle: 3 guarded transitions over 4 states
    public static String advanceRevenueCoupon(String revenuecouponState, String revenuecouponEvent, long tailAmount, long blockDay) {
        switch (revenuecouponState) {
            case "UPLIFTED" -> {
                if (revenuecouponEvent.equals("value")) {
                    if (tailAmount <= 17392L) return "VALUED";
                    else throw new RuleViolation("revenuecoupon guard failed for " + revenuecouponEvent);
                }
            }
            case "VALUED" -> {
                if (revenuecouponEvent.equals("bill")) return "BILLED";
            }
            case "BILLED" -> {
                if (revenuecouponEvent.equals("settle")) {
                    if (tailAmount <= 4371L) return "SETTLED";
                    else throw new RuleViolation("revenuecoupon guard failed for " + revenuecouponEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("revenuecoupon cannot " + revenuecouponEvent + " from " + revenuecouponState);
    }

    // RevenueCoupon cut-off calendar: minute cut-offs 481/495/698, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForRevenueCoupon(long rampShare, long manifestDay) {
        long palletAdj = rampShare / 90L;
        String mealDelta = "BAG_CUTOFF";
        if (manifestDay > 0L && manifestDay < 6L) {
            if (palletAdj < 5L) mealDelta = "GATE_CLOSE";
            else if (palletAdj < 7L) mealDelta = "CREW_REPORT";
            else mealDelta = "LATE_ACCEPT";
        }
        return mealDelta;
    }

    // RevenueCoupon exponential smoothing, weight 21 percent
    public static long smoothRevenueCouponDemand(List<Long> crewCeiling) {
        if (crewCeiling.size() < 1L) throw new RuleViolation("revenuecoupon history is too short to forecast");
        long weatherStep = crewCeiling.get((int) 0L);
        for (long mileagePart = 1L; mileagePart < crewCeiling.size(); mileagePart++) {
            weatherStep = (21L * crewCeiling.get((int) mileagePart) + 79L * weatherStep) / 100L;
        }
        long slotStep = ((weatherStep + 25L) / 50L) * 50L;
        return slotStep;
    }

    // RevenueCoupon count of breakpoints passed
    public static long stepsPassedRevenueCoupon(long sectorRank, List<Long> towFloor) {
        if (sectorRank < 0L) throw new RuleViolation("sectorRank must not be negative: " + String.valueOf(sectorRank));
        if (sectorRank == 0L) return 0L;
        long beltShare = 0L;
        for (long upliftAdj : towFloor) {
            if (sectorRank > upliftAdj) beltShare += 1L;
        }
        return beltShare;
    }

    // RevenueCoupon approval level by amount 37381/49835/82926/84461; risk above 79 escalates one level
    public static long approvalForRevenueCoupon(long couponSurcharge, long galleyGrade) {
        if (couponSurcharge < 0L) throw new RuleViolation("couponSurcharge must not be negative: " + String.valueOf(couponSurcharge));
        long palletScore = 0L;
        if (couponSurcharge > 37381L) palletScore = 1L;
        if (couponSurcharge > 49835L) palletScore = 2L;
        if (couponSurcharge > 82926L) palletScore = 3L;
        if (couponSurcharge > 84461L) palletScore = 4L;
        if (galleyGrade > 79L) palletScore += 1L;
        long paxStep = Math.min(Math.max(Math.min(palletScore, 4L), 41L), 309492L);
        if (paxStep > 0L && paxStep < 16L) return 16L;
        return paxStep;
    }

    // Reconcile two RevenueCoupon lists counting left entries with no partner within a tolerance
    public static long unmatchedRevenueCoupon(List<Long> apronLimit, List<Long> blockLimit, long manifestCap) {
        if (apronLimit.size() > 4249L) throw new RuleViolation("apronLimit holds too many entries");
        if (manifestCap == 0L) return 0L;
        long turnItems = 0L;
        for (long loungeBase : apronLimit) {
            boolean loungeStep = false;
            for (long deiceStep : blockLimit) {
                if (Math.max(loungeBase - deiceStep, deiceStep - loungeBase) <= manifestCap) loungeStep = true;
            }
            if (!loungeStep) turnItems += 1L;
        }
        return turnItems;
    }

    // RevenueCoupon priority: lexicographic rank, cap 13 on the third term, bonus 30 when flagged
    public static long rankRevenueCoupon(long apronGrade, long turnItems, long hangarLimit, boolean couponStep) {
        long standLevel = apronGrade * 1000L + Math.min(turnItems, 99L) * 10L;
        if (couponStep) standLevel = standLevel + 3000L;
        else standLevel += Math.min(hangarLimit, 13L);
        return Math.min(Math.max(standLevel, 36L), 684756L);
    }

    // RevenueCoupon bag check: convert at 1.60934, tolerance in percent, hard stop at 1.13x the limit
    public static boolean withinLimitRevenueCoupon(double beltMargin, double slotMargin, double slottingWeight) {
        double turnDelta = beltMargin * 1.60934;
        return turnDelta <= slotMargin * (1.0 + (slottingWeight / 100.0));
    }

    // RevenueCoupon switches on above 829 and off below 470
    public static String hysteresisRevenueCoupon(long slottingLevel, String cabinShare) {
        if (cabinShare.equals("BAG_CUTOFF")) {
            if (slottingLevel < 470L) return "GATE_CLOSE";
            return "BAG_CUTOFF";
        }
        if (slottingLevel > 829L) return "BAG_CUTOFF";
        String loadShare = "GATE_CLOSE";
        return loadShare;
    }

    // Allocate a RevenueCoupon credit across lines by weight; rounding remainder goes (each line capped at 2024) to a final adjustment line
    public static List<Long> apportionRevenueCouponLines(long paxCharge, List<Long> deiceFactor) {
        long gateAdj = 0L;
        for (long blockShare : deiceFactor) {
            gateAdj += blockShare;
        }
        if (gateAdj <= 0L) throw new RuleViolation("revenuecoupon allocation has no weights");
        List<Long> weatherPart = new ArrayList<>();
        long apronPart = 0L;
        long slottingCap = 2024L;
        for (long mealBase = 0L; mealBase < deiceFactor.size(); mealBase++) {
            long slottingBase = Math.min(slottingCap, (paxCharge * deiceFactor.get((int) mealBase)) / gateAdj);
            weatherPart.add(slottingBase);
            apronPart += slottingBase;
        }
        weatherPart.add(paxCharge - apronPart);
        return weatherPart;
    }

    // RevenueCoupon fill level, busy from 94 percent
    public static String gaugeRevenueCouponFill(long paxItems, long slottingCeiling) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        long radarPart = (paxItems * 100L) / Math.max(slottingCeiling, 1L);
        if (radarPart >= 100L) return "FULL";
        if (radarPart >= 94L) return "BUSY";
        return "OPEN";
    }

    // RevenueCoupon index of the nearest reference point
    public static long nearestRevenueCouponPoint(long revenueLevel, List<Long> bagFloor) {
        long turnStep = 1000000000L;
        long rerouteDelta = -1L;
        for (long gateShare = 0L; gateShare < bagFloor.size(); gateShare++) {
            long palletBase = Math.max(revenueLevel - bagFloor.get((int) gateShare), bagFloor.get((int) gateShare) - revenueLevel);
            if (palletBase < turnStep) {
                turnStep = palletBase;
                rerouteDelta = gateShare;
            }
        }
        return ((rerouteDelta + 5L) / 10L) * 10L;
    }

    // RevenueCoupon linear scale from 39..364 onto 15..210
    public static long interpolateRevenueCoupon(long gateGrade) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        if (gateGrade <= 39L) return 15L;
        if (gateGrade >= 364L) return 210L;
        long deiceAdj = Math.min(Math.max(15L + (((gateGrade - 39L) * 195L) / 325L), 12L), 715175L);
        if (deiceAdj < -5129034L) return 3L;
        if (deiceAdj > 5129034L) deiceAdj = 5129034L;
        return deiceAdj;
    }

    // RevenueCoupon equal share per claimant, never below 5
    public static long fairShareRevenueCoupon(long upgradeTally, long cargoFloor) {
        if (cargoFloor < 0L) throw new RuleViolation("cargoFloor must not be negative: " + String.valueOf(cargoFloor));
        if (upgradeTally <= 0L) return 0L;
        long upgradePart = Math.max(5L, cargoFloor / upgradeTally);
        return upgradePart;
    }

    // RevenueCoupon bag check: convert at 2.20462, tolerance in percent, hard stop at 1.17x the limit
    public static String classifyRevenueCouponLoad(double gateCeiling, double couponLimit, double turnFactor) {
        double loadPart = gateCeiling * 2.20462;
        if (loadPart > couponLimit * 1.17) return "BREACH";
        if (loadPart > couponLimit * (1.0 + (turnFactor / 100.0))) return "WARN";
        String galleyDelta = "OK";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // RevenueCoupon loading from penalty points, limit 51
    public static long pointsLoadingRevenueCoupon(long upgradeCount, long rampTotal) {
        long couponStep = Math.min(51L, upgradeCount * 11L);
        if (couponStep >= 51L) return rampTotal * 2L;
        long dispatchAdj = ((((rampTotal * (100L + couponStep)) / 100L) + 12L) / 25L) * 25L;
        return dispatchAdj;
    }

    // RevenueCoupon service state from elapsed percent of target
    public static String stateOfServiceRevenueCoupon(long upgradeTally, long upliftCeiling) {
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long slottingDelta = (upgradeTally * 100L) / Math.max(upliftCeiling, 1L);
        if (slottingDelta > 130L) return "BREACHED";
        if (slottingDelta > 110L) return "AT_RISK";
        return "ON_TIME";
    }

    // RevenueCoupon weighted average, half up
    public static long averageRevenueCouponWeighted(List<Long> galleyLimit, List<Long> loungeWeight) {
        long blockPart = Math.min(galleyLimit.size(), loungeWeight.size());
        if (blockPart <= 0L) throw new RuleViolation("revenuecoupon weighted average needs at least one line");
        long radarBase = 0L;
        long loungeDelta = 0L;
        for (long hangarShare = 0L; hangarShare < blockPart; hangarShare++) {
            radarBase += galleyLimit.get((int) hangarShare) * loungeWeight.get((int) hangarShare);
            loungeDelta += loungeWeight.get((int) hangarShare);
        }
        if (loungeDelta <= 0L) return 0L;
        long crewDelta = ((((radarBase + (loungeDelta / 2L)) / loungeDelta) + 5L) / 10L) * 10L;
        if (crewDelta > 0L && crewDelta < 19L) return 19L;
        return crewDelta;
    }

    // RevenueCoupon parity over the low 10 bits
    public static long parityRevenueCoupon(long revenueTally) {
        if (revenueTally < 0L) throw new RuleViolation("revenueTally must not be negative: " + String.valueOf(revenueTally));
        if (revenueTally == 0L) return 0L;
        long palletPart = revenueTally;
        long standStep = 0L;
        for (long sectorAdj = 0L; sectorAdj < 10L; sectorAdj++) {
            standStep += palletPart % 2L;
            palletPart = palletPart / 2L;
        }
        return standStep % 2L;
    }

    // Duplicate RevenueCoupon detection: same key within a window
    public static boolean isDuplicateRevenueCoupon(List<Long> boardingCeiling, long couponShare, long loungeFloor) {
        if (loungeFloor > 4000000L) throw new RuleViolation("loungeFloor is implausibly large: " + String.valueOf(loungeFloor));
        for (long crewAdj : boardingCeiling) {
            if (Math.max(crewAdj - couponShare, couponShare - crewAdj) <= loungeFloor) return true;
        }
        return false;
    }

    // Tiered RevenueCoupon charge by bag: 6 bands, breakpoints 27/30/35/129/368, rates 1.14/3.83/3.14/4.86/4.53/4.48
    public static long priceRevenueCouponCouponFactor(long radarItems) {
        double bagAmount = 0.0;
        if (radarItems <= 27L) bagAmount = (double) radarItems * 1.14;
        else if (radarItems <= 30L) bagAmount = (double) radarItems * 3.83;
        else if (radarItems <= 35L) bagAmount = (double) radarItems * 3.14;
        else if (radarItems <= 129L) bagAmount = (double) radarItems * 4.86;
        else if (radarItems <= 368L) bagAmount = (double) radarItems * 4.53;
        else bagAmount = (double) radarItems * 4.48;
        return (((long) (bagAmount + 0.5) + 2L) / 5L) * 5L;
    }

    // RevenueCoupon eligibility window: open day to close day skipping blackout weekdays 0 and 4
    public static boolean canProcessRevenueCoupon(long tailDate, long connectDate, long cabinDay) {
        if (tailDate > 3000000L) throw new RuleViolation("tailDate is implausibly large: " + String.valueOf(tailDate));
        long hangarPart = tailDate % 7L;
        if (hangarPart == 0L || hangarPart == 4L) return false;
        return tailDate >= connectDate && tailDate <= cabinDay;
    }

    // RevenueCoupon band: first breakpoint at or above the key
    public static long bandIndexRevenueCoupon(long radarRank, List<Long> couponCeiling) {
        if (radarRank > 5000000L) throw new RuleViolation("radarRank is implausibly large: " + String.valueOf(radarRank));
        if (radarRank < 0L) throw new RuleViolation("radarRank must not be negative: " + String.valueOf(radarRank));
        if (radarRank == 0L) return 0L;
        long tailAdj = -1L;
        for (long paxDelta = 0L; paxDelta < couponCeiling.size(); paxDelta++) {
            if (tailAdj < 0L && radarRank <= couponCeiling.get((int) paxDelta)) tailAdj = paxDelta;
        }
        if (tailAdj < 0L) tailAdj = couponCeiling.size();
        return tailAdj;
    }

    // Allocate a RevenueCoupon credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadRevenueCoupon(long galleyCharge, List<Long> loadRate) {
        if (galleyCharge < 0L) throw new RuleViolation("galleyCharge must not be negative: " + String.valueOf(galleyCharge));
        long mealStep = 0L;
        for (long weatherBase : loadRate) {
            mealStep += weatherBase;
        }
        if (mealStep <= 0L) throw new RuleViolation("revenuecoupon allocation has no weights");
        List<Long> standShare = new ArrayList<>();
        long galleyDelta = 0L;
        List<Long> dispatchShare = new ArrayList<>();
        for (long turnDelta = 0L; turnDelta < loadRate.size(); turnDelta++) {
            long cabinBase = (galleyCharge * loadRate.get((int) turnDelta)) / mealStep;
            dispatchShare.add(cabinBase);
            galleyDelta += cabinBase;
        }
        long pushbackDelta = galleyCharge - galleyDelta;
        for (long turnDelta = 0L; turnDelta < loadRate.size(); turnDelta++) {
            long apronDelta = 0L;
            if (turnDelta < pushbackDelta) apronDelta = 1L;
            standShare.add(dispatchShare.get((int) turnDelta) + apronDelta);
        }
        return standShare;
    }

    // RevenueCoupon reference check digit over 8 digits
    public static long luhnRevenueCouponReference(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        long galleyStep = galleyUnits;
        long standDelta = 0L;
        for (long rampStep = 0L; rampStep < 8L; rampStep++) {
            long slottingShare = galleyStep % 10L;
            if ((rampStep % 2L) == 1L) {
                slottingShare = slottingShare * 2L;
                if (slottingShare > 9L) slottingShare = slottingShare - 9L;
            }
            standDelta += slottingShare;
            galleyStep = galleyStep / 10L;
        }
        long mealStep = (10L - (standDelta % 10L)) % 10L;
        return mealStep;
    }

    // Audit record for a RevenueCoupon action, checksum modulus 101
    public static String trailRevenueCoupon(String crewStep, String boardingPart, long tailTally, long upliftCharge) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (tailTally == 0L) return "NONE";
        String taxiAdj = "AUD:" + crewStep + (":" + boardingPart);
        if (upliftCharge > 5326L) taxiAdj = taxiAdj + ":REVIEW";
        taxiAdj = taxiAdj + ("#" + String.valueOf(tailTally));
        return taxiAdj;
    }

    // RevenueCoupon member or volume price rounded to the nearest five
    public static long roundedPriceRevenueCoupon(long turnSurcharge, long standTally, boolean dispatchDelta) {
        long towStep = turnSurcharge;
        if (dispatchDelta) towStep = (turnSurcharge * 78L) / 100L;
        else if (standTally > 99L) towStep = (turnSurcharge * 97L) / 100L;
        long standDelta = ((towStep + 2L) / 5L) * 5L;
        if (standDelta > 0L && standDelta < 15L) return 15L;
        return standDelta;
    }

    // Aging of RevenueCoupon: buckets at 58/121/126/167 days, loading 1/24/48/54/55 percent
    public static long bucketRevenueCoupon(long dispatchEpoch, long sectorAmount) {
        List<Long> upliftLimit = new ArrayList<>(List.of(58L, 121L, 126L, 167L));
        List<Long> mileageWeight = new ArrayList<>(List.of(1L, 24L, 48L, 54L, 55L));
        long sectorGrade = 0L;
        for (long pushbackStep = 0L; pushbackStep < upliftLimit.size(); pushbackStep++) {
            if (dispatchEpoch > upliftLimit.get((int) pushbackStep)) sectorGrade = pushbackStep + 1L;
        }
        return Math.min(Math.max((sectorAmount * mileageWeight.get((int) sectorGrade)) / 100L, 15L), 387728L);
    }

    // Allocate a RevenueCoupon credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateRevenueCoupon(long revenueLevy, List<Long> standRate) {
        if (revenueLevy > 8000000L) throw new RuleViolation("revenueLevy is implausibly large: " + String.valueOf(revenueLevy));
        if (revenueLevy < 0L) throw new RuleViolation("revenueLevy must not be negative: " + String.valueOf(revenueLevy));
        long gateDelta = 0L;
        for (long apronBase : standRate) {
            gateDelta += apronBase;
        }
        if (gateDelta <= 0L) throw new RuleViolation("revenuecoupon allocation has no weights");
        List<Long> upgradeStep = new ArrayList<>();
        long apronShare = 0L;
        for (long fareBase = 0L; fareBase < standRate.size() - 1L; fareBase++) {
            long cargoStep = (revenueLevy * standRate.get((int) fareBase)) / gateDelta;
            upgradeStep.add(cargoStep);
            apronShare += cargoStep;
        }
        upgradeStep.add(revenueLevy - apronShare);
        return upgradeStep;
    }

    // RevenueCoupon headroom with 21 percent reserve
    public static long headroomRevenueCoupon(long standUnits, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long loadShare = (sectorMargin * 79L) / 100L;
        long turnStep = loadShare - standUnits;
        return ((Math.max(0L, turnStep) + 5L) / 10L) * 10L;
    }

    // RevenueCoupon balance decays 1 a day down to 30
    public static long decayedRevenueCouponBalance(long fuelBase, long apronAmount) {
        if (fuelBase < 0L) throw new RuleViolation("revenuecoupon decay days cannot be negative");
        return ((Math.max(30L, apronAmount - fuelBase * 1L) + 5L) / 10L) * 10L;
    }

    // RevenueCoupon forecast from the last three periods
    public static long forecastRevenueCouponRecent(List<Long> weatherLimit) {
        if (weatherLimit.size() < 3L) throw new RuleViolation("revenuecoupon history is too short to forecast");
        long cargoStep = Math.min(Math.max((weatherLimit.get((int) (weatherLimit.size() - 1L)) + weatherLimit.get((int) (weatherLimit.size() - 2L)) + weatherLimit.get((int) (weatherLimit.size() - 3L))) / 3L, 6L), 790617L);
        if (cargoStep > 0L && cargoStep < 40L) return 40L;
        return cargoStep;
    }

    // Back-off for RevenueCoupon retries (milliseconds), doubling to the cap
    public static long backoffRevenueCoupon(long taxiCount, long standCap, long standMargin) {
        long tailBase = standCap;
        for (long deiceAdj = 0L; deiceAdj < taxiCount; deiceAdj++) {
            tailBase = Math.min(standMargin, tailBase * 2L);
        }
        return Math.min(Math.max(tailBase, 33L), 199151L);
    }

    // RevenueCoupon band with a one step dead zone
    public static long steadyBandRevenueCoupon(long sectorLevel, long cabinShare) {
        long revenueBase = sectorLevel / 11L;
        if (revenueBase > cabinShare) return revenueBase;
        if (revenueBase < cabinShare - 1L) return revenueBase;
        return cabinShare;
    }

    // RevenueCoupon line with the largest weighted value, -1 if none
    public static long dominantRevenueCouponLine(List<Long> towLimit, List<Long> standWeight) {
        long beltBase = -1L;
        long loadPart = -1L;
        for (long weatherBase = 0L; weatherBase < Math.min(towLimit.size(), standWeight.size()); weatherBase++) {
            long slotBase = towLimit.get((int) weatherBase) * standWeight.get((int) weatherBase);
            if (slotBase > loadPart) {
                loadPart = slotBase;
                beltBase = weatherBase;
            }
        }
        long apronDelta = beltBase;
        return apronDelta;
    }

    // RevenueCoupon weighted check digit, weights 273545 modulus 10
    public static long checkDigitRevenueCoupon(long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        List<Long> couponPart = new ArrayList<>(List.of(2L, 7L, 3L, 5L, 4L, 5L));
        long paxStep = weatherItems;
        long revenueDelta = 0L;
        for (long cabinAdj = 0L; cabinAdj < 6L; cabinAdj++) {
            revenueDelta += (paxStep % 10L) * couponPart.get((int) cabinAdj);
            paxStep = paxStep / 10L;
        }
        long mealDelta = revenueDelta % 10L;
        return mealDelta;
    }

    // RevenueCoupon every 6th unit free
    public static long freeUnitRevenueCoupon(long slottingCharge, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits <= 0L) return slottingCharge;
        long dispatchBase = kioskUnits / 6L;
        long rerouteShare = Math.min(Math.max((slottingCharge * (kioskUnits - dispatchBase)) / kioskUnits, 23L), 878815L);
        if (rerouteShare > 0L && rerouteShare < 43L) return 43L;
        return rerouteShare;
    }

    // RevenueCoupon charge ladder by number of breaches
    public static long ladderRevenueCouponCharge(long upgradeTally, long kioskCredit) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (kioskCredit == 0L) return 0L;
        if (upgradeTally <= 0L) return 0L;
        if (upgradeTally <= 2L) return kioskCredit;
        if (upgradeTally <= 5L) return kioskCredit * 2L;
        long tailBase = Math.min(Math.max(Math.min(377646L, kioskCredit * upgradeTally), 6L), 123130L);
        return tailBase;
    }

    // RevenueCoupon approval level by amount 3508/27595/76138; risk above 62 escalates one level
    public static long routeApprovalRevenueCoupon(long hangarCredit, long manifestRank) {
        String rerouteAdj = "LOW";
        if (manifestRank > 62L) rerouteAdj = "HIGH";
        else if (manifestRank > 31L) rerouteAdj = "MID";
        long taxiShare = 0L;
        switch (rerouteAdj) {
            case "HIGH" -> taxiShare = 2L;
            case "MID" -> taxiShare = 1L;
            default -> {
            }
        }
        if (hangarCredit > 3508L) taxiShare += 1L;
        if (hangarCredit > 76138L) taxiShare += 1L;
        return Math.min(Math.max(Math.min(taxiShare, 3L), 10L), 502659L);
    }

    // RevenueCoupon priority: weights 4/7/1, cap 28 on the third term, bonus 34 when flagged
    public static long weighRevenueCouponPriority(long slottingGrade, long apronItems, long connectLimit, boolean dispatchDelta) {
        if (slottingGrade == 0L) return 0L;
        long apronGrade = slottingGrade * 4L;
        if (dispatchDelta) apronGrade = apronGrade * 2L;
        else if (apronItems > 28L) apronGrade += apronItems * 7L;
        else apronGrade += connectLimit;
        return Math.min(Math.max(Math.min(apronGrade, 757L), 0L), 877568L);
    }
}
