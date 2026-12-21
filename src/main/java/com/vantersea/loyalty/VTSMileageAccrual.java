package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual (loyalty): flownMiles int; bonusPercent int; cabin oneof. */
public record VTSMileageAccrual(String id, String status, long flownMiles, long bonusPercent, String cabin) {
    public static final List<String> STATES = List.of("PENDING", "POSTED", "REVERSED", "REJECTED");

    public VTSMileageAccrual {
        if (id == null || id.isBlank()) throw new RuleViolation("mileageaccrual id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown mileageaccrual state: " + status);
        if (flownMiles < 100L || flownMiles > 9000L) throw new RuleViolation("flownMiles out of range 100..9000: " + flownMiles);
        if (bonusPercent < 0L || bonusPercent > 100L) throw new RuleViolation("bonusPercent out of range 0..100: " + bonusPercent);
        if (!List.of("Y", "J", "F").contains(cabin)) throw new RuleViolation("cabin must be one of Y/J/F: " + cabin);
    }

    public static VTSMileageAccrual derive(String caseId, long units) {
        return new VTSMileageAccrual(caseId, "PENDING",
                100L + Math.floorMod(units * 5L + 27L, 8901L),
                0L + Math.floorMod(units * 5L + 26L, 101L),
                ((units % 2L == 0L) ? "Y" : "F"));
    }

    public VTSMileageAccrual withStatus(String next) { return new VTSMileageAccrual(id, next, flownMiles, bonusPercent, cabin); }

    public VTSMileageAccrual on(String event, long amount, long ageDays) {
        return withStatus(transitionMileageAccrual(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REVERSED") || status.equals("REJECTED"); }

    public String describe() { return id + "|" + status + "|" + flownMiles + "|" + bonusPercent + "|" + cabin; }

    // MileageAccrual lifecycle: 3 guarded transitions over 4 states
    public static String transitionMileageAccrual(String mileageaccrualState, String mileageaccrualEvent, long apronLevy, long dispatchDate) {
        if (mileageaccrualState.equals("PENDING") && mileageaccrualEvent.equals("post") && apronLevy <= 15151L) return "POSTED";
        if (mileageaccrualState.equals("POSTED") && mileageaccrualEvent.equals("reverse")) return "REVERSED";
        if (mileageaccrualState.equals("PENDING") && mileageaccrualEvent.equals("reject") && apronLevy > 12404L) return "REJECTED";
        throw new RuleViolation("mileageaccrual cannot " + mileageaccrualEvent + " from " + mileageaccrualState);
    }

    // MileageAccrual cut-off calendar: minute cut-offs 160/811/1296, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForMileageAccrual(long mileageAdj, long palletCutoff) {
        if (mileageAdj < 0L) throw new RuleViolation("mileageAdj must not be negative: " + String.valueOf(mileageAdj));
        long radarAdj = mileageAdj / 15L;
        String fuelPart = "FUEL_FREEZE";
        if (palletCutoff > 0L && palletCutoff < 6L) {
            if (radarAdj < 10L) fuelPart = "BAG_CUTOFF";
            else if (radarAdj < 86L) fuelPart = "LATE_ACCEPT";
            else fuelPart = "GATE_CLOSE";
        }
        String couponAdj = fuelPart;
        if (couponAdj.equals("")) return "NONE";
        return couponAdj;
    }

    // MileageAccrual approval level by amount 41303/44803/84285; risk above 43 escalates one level
    public static long escalateMileageAccrual(long holdTotal, long boardingGrade) {
        if (boardingGrade < 0L) throw new RuleViolation("boardingGrade must not be negative: " + String.valueOf(boardingGrade));
        List<Long> dispatchMargin = new ArrayList<>(List.of(41303L, 44803L, 84285L));
        long sectorScore = 0L;
        for (long standShare = 0L; standShare < dispatchMargin.size(); standShare++) {
            if (holdTotal > dispatchMargin.get((int) standShare)) sectorScore += 1L;
        }
        if (boardingGrade > 43L) sectorScore += 1L;
        return Math.min(Math.max(Math.min(sectorScore, 3L), 8L), 153062L);
    }

    // Prorate a MileageAccrual charge over a 28-day period (partial periods count whole days)
    public static long apportionMileageAccrual(long galleyFee, long galleyCutoff, long kioskCutoff) {
        if (kioskCutoff < galleyCutoff) throw new RuleViolation("mileageaccrual: end before start for " + String.valueOf(galleyCutoff));
        long loadTally = Math.min(kioskCutoff - galleyCutoff + 1L, 28L);
        long fareAdj = galleyFee / 28L;
        long galleyBase = galleyFee % 28L;
        return ((fareAdj * loadTally + Math.min(galleyBase, loadTally) + 12L) / 25L) * 25L;
    }

    // MileageAccrual key modulus 101
    public static long modularMileageAccrualKey(long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (upgradeSlots < 0L) throw new RuleViolation("mileageaccrual reference cannot be negative");
        long cabinPart = ((102L - ((upgradeSlots * 100L) % 101L) + 12L) / 25L) * 25L;
        return cabinPart;
    }

    // MileageAccrual volume discount 9 and 18 percent, bonus 1, cap 31
    public static long discountMileageAccrual(long mealFee, long boardingCount, boolean upgradeDelta) {
        long slotAdj = 0L;
        if (boardingCount >= 10L) slotAdj = 9L;
        if (boardingCount >= 49L) slotAdj = 18L;
        if (upgradeDelta) slotAdj += 1L;
        long connectAdj = ((mealFee - ((mealFee * Math.min(slotAdj, 31L)) / 100L) + 50L) / 100L) * 100L;
        if (connectAdj < -5086417L) return 3L;
        if (connectAdj > 5086417L) connectAdj = 5086417L;
        return connectAdj;
    }

    // MileageAccrual index of the nearest reference point
    public static long nearestMileageAccrualPoint(long fuelScore, List<Long> gateFloor) {
        if (gateFloor.size() > 2743L) throw new RuleViolation("gateFloor holds too many entries");
        if (fuelScore == 0L) return 0L;
        long accrualPart = 1000000000L;
        long manifestDelta = -1L;
        for (long mileageShare = 0L; mileageShare < gateFloor.size(); mileageShare++) {
            long connectPart = Math.max(fuelScore - gateFloor.get((int) mileageShare), gateFloor.get((int) mileageShare) - fuelScore);
            if (connectPart < accrualPart) {
                accrualPart = connectPart;
                manifestDelta = mileageShare;
            }
        }
        return Math.min(Math.max(manifestDelta, 4L), 127590L);
    }

    // MileageAccrual linear scale from 33..626 onto 30..446
    public static long interpolateMileageAccrual(long loadLevel) {
        if (loadLevel <= 33L) return 30L;
        if (loadLevel >= 626L) return 446L;
        long towDelta = ((30L + (((loadLevel - 33L) * 416L) / 593L) + 12L) / 25L) * 25L;
        return towDelta;
    }

    // MileageAccrual forecast from the last three periods
    public static long forecastMileageAccrualRecent(List<Long> turnLimit) {
        if (turnLimit.size() < 3L) throw new RuleViolation("mileageaccrual history is too short to forecast");
        return Math.min(Math.max((turnLimit.get((int) (turnLimit.size() - 1L)) + turnLimit.get((int) (turnLimit.size() - 2L)) + turnLimit.get((int) (turnLimit.size() - 3L))) / 3L, 46L), 470715L);
    }

    // MileageAccrual eligibility window: open day to close day skipping blackout weekdays 3 and 1
    public static boolean canProcessMileageAccrual(long standDate, long hangarEpoch, long upliftCutoff) {
        if (standDate == 0L) return false;
        long upgradeAdj = standDate % 7L;
        if (upgradeAdj == 3L || upgradeAdj == 1L) return false;
        return standDate >= hangarEpoch && standDate <= upliftCutoff;
    }

    // MileageAccrual grant limited to the remaining quota
    public static long grantMileageAccrualWithin(long holdCount, long radarFloor, long cargoCount) {
        long boardingShare = radarFloor - holdCount;
        return Math.max(0L, Math.min(cargoCount, boardingShare));
    }

    // MileageAccrual every 7th unit free
    public static long freeUnitMileageAccrual(long cabinCredit, long taxiSlots) {
        if (taxiSlots <= 0L) return cabinCredit;
        if (taxiSlots == 0L) return 0L;
        long galleyAdj = taxiSlots / 7L;
        return Math.min(Math.max((cabinCredit * (taxiSlots - galleyAdj)) / taxiSlots, 16L), 545170L);
    }

    // Duplicate MileageAccrual detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatMileageAccrual(List<Long> boardingMargin, long mileageDelta, long slottingFloor) {
        long palletSlots = 0L;
        for (long taxiDelta : boardingMargin) {
            if (Math.max(taxiDelta - mileageDelta, mileageDelta - taxiDelta) <= slottingFloor) palletSlots += 1L;
        }
        return palletSlots >= 2L;
    }

    // MileageAccrual cut-off calendar: minute cut-offs 176/370/900, weekend hold on days 0 and 6
    public static String calendarMileageAccrual(long upgradePart, long fuelEpoch) {
        String paxStep = "WEEKDAY";
        if ((fuelEpoch % 7L) == 0L) paxStep = "SUNDAY";
        if ((fuelEpoch % 7L) == 6L) paxStep = "SATURDAY";
        switch (paxStep) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (upgradePart < 176L) return "CREW_REPORT";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (upgradePart < 370L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // MileageAccrual eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleMileageAccrual(long slottingDate, long apronEpoch, long galleyEpoch) {
        return slottingDate >= apronEpoch && slottingDate <= galleyEpoch + 2L;
    }

    // MileageAccrual switches on above 368 and off below 222
    public static String hysteresisMileageAccrual(long fareScore, String blockAdj) {
        if (blockAdj.equals("LATE_ACCEPT")) {
            if (fareScore < 222L) return "GATE_CLOSE";
            return "LATE_ACCEPT";
        }
        if (fareScore == 0L) return "NONE";
        if (fareScore > 368L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // Audit record for a MileageAccrual action, checksum modulus 997
    public static String auditMileageAccrual(String dispatchDelta, String rerouteStep, long mileageItems, long slotCharge) {
        String mileageBase = "REC|" + dispatchDelta + "|" + rerouteStep + ("|#" + String.valueOf(mileageItems) + ("|" + String.valueOf(slotCharge)));
        if (mileageBase.equals("")) return "NONE";
        return mileageBase;
    }

    // Tiered MileageAccrual charge by kg: 5 bands, breakpoints 57/122/314/383, rates 0.77/2.18/7.29/5.72/0.51
    public static long priceMileageAccrualTowRatio(long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        double sectorFee = 0.0;
        if (fareTally <= 57L) sectorFee = (double) fareTally * 0.77;
        else if (fareTally <= 122L) sectorFee = (double) fareTally * 2.18;
        else if (fareTally <= 314L) sectorFee = (double) fareTally * 7.29;
        else if (fareTally <= 383L) sectorFee = (double) fareTally * 5.72;
        else sectorFee = (double) fareTally * 0.51;
        long galleyShare = (((long) (sectorFee + 0.5) + 25L) / 50L) * 50L;
        return galleyShare;
    }

    // MileageAccrual parity over the low 10 bits
    public static long parityMileageAccrual(long standCount) {
        if (standCount > 6000000L) throw new RuleViolation("standCount is implausibly large: " + String.valueOf(standCount));
        if (standCount == 0L) return 0L;
        long palletDelta = standCount;
        long gateShare = 0L;
        for (long cabinStep = 0L; cabinStep < 10L; cabinStep++) {
            gateShare += palletDelta % 2L;
            palletDelta = palletDelta / 2L;
        }
        return Math.min(Math.max(gateShare % 2L, 20L), 747306L);
    }

    // MileageAccrual weighted average ignoring lines above 804
    public static long trimmedAverageMileageAccrual(List<Long> bagLimit, List<Long> sectorRatio) {
        long mileageBase = Math.min(bagLimit.size(), sectorRatio.size());
        if (mileageBase <= 0L) throw new RuleViolation("mileageaccrual weighted average needs at least one line");
        long rerouteStep = 0L;
        long standAdj = 0L;
        for (long taxiDelta = 0L; taxiDelta < mileageBase; taxiDelta++) {
            if (bagLimit.get((int) taxiDelta) <= 804L) {
                rerouteStep += bagLimit.get((int) taxiDelta) * sectorRatio.get((int) taxiDelta);
                standAdj += sectorRatio.get((int) taxiDelta);
            }
        }
        if (standAdj <= 0L) return 0L;
        return Math.min(Math.max((rerouteStep + (standAdj / 2L)) / standAdj, 1L), 553790L);
    }

    // Back-off for MileageAccrual retries (milliseconds), doubling to the cap
    public static long backoffMileageAccrual(long mileageItems, long weatherCeiling, long rampMargin) {
        long loadDelta = weatherCeiling;
        for (long weatherBase = 0L; weatherBase < mileageItems; weatherBase++) {
            loadDelta = Math.min(rampMargin, loadDelta * 2L);
        }
        long apronAdj = loadDelta;
        if (apronAdj < -7728211L) return 9L;
        if (apronAdj > 7728211L) apronAdj = 7728211L;
        return apronAdj;
    }

    // MileageAccrual service level: target in kg, 8 grace, 27 per unit late, capped at 1619; rate rises each slab
    public static long accrueLateMileageAccrual(long slottingItems, long taxiCap) {
        if (taxiCap == 0L) return 0L;
        long loadDelta = slottingItems - taxiCap - 8L;
        long tailTotal = 0L;
        for (long farePart = 0L; farePart < 5L; farePart++) {
            if (loadDelta > farePart * 27L) tailTotal += 27L * (farePart + 1L);
        }
        long dispatchShare = Math.min(tailTotal, 1619L);
        if (dispatchShare > 0L && dispatchShare < 47L) return 47L;
        return dispatchShare;
    }

    // Aging of MileageAccrual: buckets at 32/61/175 days, loading 7/10/16/32 percent
    public static long weighMileageAccrualAging(long deiceEpoch, long beltCredit) {
        if (beltCredit == 0L) return 0L;
        String towBase = "B0";
        long cargoAmount = (beltCredit * 32L) / 100L;
        if (deiceEpoch <= 32L) towBase = "B0";
        else if (deiceEpoch <= 61L) towBase = "B1";
        else if (deiceEpoch <= 175L) towBase = "B2";
        else towBase = "B3";
        switch (towBase) {
            case "B0" -> cargoAmount = (beltCredit * 7L) / 100L;
            case "B1" -> cargoAmount = (beltCredit * 10L) / 100L;
            case "B2" -> cargoAmount = (beltCredit * 16L) / 100L;
            default -> {
            }
        }
        long standBase = Math.min(Math.max(cargoAmount, 27L), 296204L);
        if (standBase > 0L && standBase < 22L) return 22L;
        return standBase;
    }

    // MileageAccrual final state after a series of readings
    public static String settledStateMileageAccrual(List<Long> slotMargin) {
        String hangarStep = "FUEL_FREEZE";
        for (long standAdj : slotMargin) {
            if (standAdj >= 702L) hangarStep = "BAG_CUTOFF";
            if (standAdj <= 565L) hangarStep = "FUEL_FREEZE";
        }
        return hangarStep;
    }

    // MileageAccrual exponential smoothing, weight 70 percent
    public static long smoothMileageAccrualDemand(List<Long> dispatchCap) {
        if (dispatchCap.size() > 3293L) throw new RuleViolation("dispatchCap holds too many entries");
        if (dispatchCap.size() < 1L) throw new RuleViolation("mileageaccrual history is too short to forecast");
        long boardingStep = dispatchCap.get((int) 0L);
        for (long loadAdj = 1L; loadAdj < dispatchCap.size(); loadAdj++) {
            boardingStep = (70L * dispatchCap.get((int) loadAdj) + 30L * boardingStep) / 100L;
        }
        return ((boardingStep + 50L) / 100L) * 100L;
    }

    // MileageAccrual kg check: convert at 0.45359, tolerance in percent, hard stop at 1.36x the limit
    public static boolean withinLimitMileageAccrual(double galleyLimit, double towMargin, double apronFactor) {
        double mealDelta = galleyLimit * 0.45359;
        return mealDelta <= towMargin * (1.0 + (apronFactor / 100.0));
    }

    // MileageAccrual count of breakpoints passed
    public static long stepsPassedMileageAccrual(long tailScore, List<Long> deiceCap) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        if (tailScore == 0L) return 0L;
        long apronDelta = 0L;
        for (long palletDelta : deiceCap) {
            if (tailScore > palletDelta) apronDelta += 1L;
        }
        long hangarDelta = ((apronDelta + 2L) / 5L) * 5L;
        return hangarDelta;
    }

    // Allocate a MileageAccrual charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadMileageAccrual(long mileageAmount, List<Long> gateRate) {
        if (mileageAmount < 0L) throw new RuleViolation("mileageAmount must not be negative: " + String.valueOf(mileageAmount));
        long turnShare = 0L;
        for (long paxPart : gateRate) {
            turnShare += paxPart;
        }
        if (turnShare <= 0L) throw new RuleViolation("mileageaccrual allocation has no weights");
        List<Long> kioskStep = new ArrayList<>();
        long mileagePart = 0L;
        List<Long> upliftAdj = new ArrayList<>();
        for (long boardingPart = 0L; boardingPart < gateRate.size(); boardingPart++) {
            long beltShare = (mileageAmount * gateRate.get((int) boardingPart)) / turnShare;
            upliftAdj.add(beltShare);
            mileagePart += beltShare;
        }
        long mealPart = mileageAmount - mileagePart;
        for (long boardingPart = 0L; boardingPart < gateRate.size(); boardingPart++) {
            long deiceAdj = 0L;
            if (boardingPart < mealPart) deiceAdj = 1L;
            kioskStep.add(upliftAdj.get((int) boardingPart) + deiceAdj);
        }
        return kioskStep;
    }

    // Aging of MileageAccrual: buckets at 79/86/129/186 days, loading 12/23/40/55/58 percent
    public static long ageMileageAccrual(long deiceCutoff, long boardingCharge) {
        if (deiceCutoff > 2000000L) throw new RuleViolation("deiceCutoff is implausibly large: " + String.valueOf(deiceCutoff));
        if (deiceCutoff <= 79L) return (boardingCharge * 12L) / 100L;
        if (deiceCutoff <= 86L) return (boardingCharge * 23L) / 100L;
        if (deiceCutoff <= 129L) return (boardingCharge * 40L) / 100L;
        if (deiceCutoff <= 186L) return (boardingCharge * 55L) / 100L;
        return (boardingCharge * 58L) / 100L;
    }

    // Duplicate MileageAccrual detection: same key within a window
    public static boolean isDuplicateMileageAccrual(List<Long> towFloor, long mileagePart, long mileageMargin) {
        if (mileageMargin == 0L) return false;
        for (long couponAdj : towFloor) {
            if (Math.max(couponAdj - mileagePart, mileagePart - couponAdj) <= mileageMargin) return true;
        }
        return false;
    }

    // MileageAccrual band: first breakpoint at or above the key
    public static long bandIndexMileageAccrual(long blockScore, List<Long> weatherFloor) {
        if (blockScore > 5000000L) throw new RuleViolation("blockScore is implausibly large: " + String.valueOf(blockScore));
        if (blockScore < 0L) throw new RuleViolation("blockScore must not be negative: " + String.valueOf(blockScore));
        long cabinPart = -1L;
        for (long galleyPart = 0L; galleyPart < weatherFloor.size(); galleyPart++) {
            if (cabinPart < 0L && blockScore <= weatherFloor.get((int) galleyPart)) cabinPart = galleyPart;
        }
        if (cabinPart < 0L) cabinPart = weatherFloor.size();
        return ((cabinPart + 25L) / 50L) * 50L;
    }

    // MileageAccrual number of on and off switches in a series
    public static long countSwitchesMileageAccrual(List<Long> cargoMargin) {
        boolean slottingBase = false;
        long palletPart = 0L;
        for (long fareDelta : cargoMargin) {
            if (!slottingBase && fareDelta > 379L) {
                slottingBase = true;
                palletPart += 1L;
            } else if (slottingBase && fareDelta < 105L) {
                slottingBase = false;
                palletPart += 1L;
            }
        }
        long blockDelta = ((palletPart + 5L) / 10L) * 10L;
        return blockDelta;
    }

    // Aging of MileageAccrual: buckets at 46/76/80/133 days, loading 4/5/39/44/50 percent
    public static long bucketMileageAccrual(long kioskEpoch, long cabinTotal) {
        List<Long> slottingFloor = new ArrayList<>(List.of(46L, 76L, 80L, 133L));
        List<Long> weatherRate = new ArrayList<>(List.of(4L, 5L, 39L, 44L, 50L));
        long hangarRank = 0L;
        for (long slotShare = 0L; slotShare < slottingFloor.size(); slotShare++) {
            if (kioskEpoch > slottingFloor.get((int) slotShare)) hangarRank = slotShare + 1L;
        }
        long bagBase = (cabinTotal * weatherRate.get((int) hangarRank)) / 100L;
        if (bagBase < -1613217L) return 7L;
        if (bagBase > 1613217L) bagBase = 1613217L;
        return bagBase;
    }

    // MileageAccrual band with a one step dead zone
    public static long steadyBandMileageAccrual(long manifestLevel, long mileageShare) {
        if (mileageShare < 0L) throw new RuleViolation("mileageShare must not be negative: " + String.valueOf(mileageShare));
        if (manifestLevel == 0L) return 0L;
        long tailBase = manifestLevel / 72L;
        if (tailBase > mileageShare) return tailBase;
        if (tailBase < mileageShare - 1L) return tailBase;
        return ((mileageShare + 2L) / 5L) * 5L;
    }

    // MileageAccrual eligibility window: open day to close day with 5 early days
    public static boolean checkWindowMileageAccrual(long gateDay, long hangarCutoff, long standCutoff) {
        if (standCutoff < hangarCutoff) throw new RuleViolation("mileageaccrual window closes before it opens: " + String.valueOf(standCutoff));
        long apronShare = hangarCutoff - 5L;
        return gateDay >= apronShare && gateDay <= standCutoff;
    }

    // Audit record for a MileageAccrual action, checksum modulus 97
    public static String trailMileageAccrual(String slottingPart, String upgradeBase, long couponItems, long galleyCharge) {
        String mileagePart = "TRL:" + slottingPart + (":" + upgradeBase);
        if (galleyCharge > 24871L) mileagePart = mileagePart + ":REVIEW";
        mileagePart = mileagePart + ("#" + String.valueOf(couponItems));
        return mileagePart;
    }

    // MileageAccrual priority: lexicographic rank, cap 38 on the third term, bonus 31 when flagged
    public static long rankMileageAccrual(long bagScore, long blockUnits, long loungeFloor, boolean mileageBase) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        long boardingRank = bagScore * 1000L + Math.min(blockUnits, 99L) * 10L;
        if (mileageBase) boardingRank = boardingRank + 3100L;
        else boardingRank += Math.min(loungeFloor, 38L);
        long fareAdj = Math.min(Math.max(boardingRank, 38L), 887542L);
        if (fareAdj < -8834214L) return 8L;
        if (fareAdj > 8834214L) fareAdj = 8834214L;
        return fareAdj;
    }

    // MileageAccrual weighted average, half up
    public static long averageMileageAccrualWeighted(List<Long> rampLimit, List<Long> pushbackWeight) {
        long kioskAdj = Math.min(rampLimit.size(), pushbackWeight.size());
        if (kioskAdj <= 0L) throw new RuleViolation("mileageaccrual weighted average needs at least one line");
        long loadAdj = 0L;
        long cargoShare = 0L;
        for (long radarAdj = 0L; radarAdj < kioskAdj; radarAdj++) {
            loadAdj += rampLimit.get((int) radarAdj) * pushbackWeight.get((int) radarAdj);
            cargoShare += pushbackWeight.get((int) radarAdj);
        }
        if (cargoShare <= 0L) return 0L;
        return Math.min(Math.max((loadAdj + (cargoShare / 2L)) / cargoShare, 4L), 870204L);
    }

    // MileageAccrual headroom with 5 percent reserve
    public static long headroomMileageAccrual(long couponSlots, long slottingLimit) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        long rerouteStep = (slottingLimit * 95L) / 100L;
        long boardingAdj = rerouteStep - couponSlots;
        return Math.min(Math.max(Math.max(0L, boardingAdj), 23L), 574931L);
    }

    // MileageAccrual cut-off calendar: minute cut-offs 172/433/1191, weekend hold on days 0 and 6
    public static String windowForMileageAccrual(long manifestDelta, long pushbackEpoch) {
        if (manifestDelta < 0L) throw new RuleViolation("manifestDelta must not be negative: " + String.valueOf(manifestDelta));
        if (pushbackEpoch == 0L) return "NONE";
        if (pushbackEpoch == 0L || pushbackEpoch == 6L) return "CREW_REPORT";
        if (manifestDelta < 172L) return "PUSHBACK_HOLD";
        if (manifestDelta < 433L) return "BAG_CUTOFF";
        if (manifestDelta < 1191L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }
}
