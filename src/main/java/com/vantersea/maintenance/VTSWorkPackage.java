package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage (maintenance): packageNo code; manHours dec; critical flag. */
public record VTSWorkPackage(String id, String status, String packageNo, double manHours, boolean critical) {
    public static final List<String> STATES = List.of("PLANNED", "OPENED", "CLOSED", "DEFERRED");

    public VTSWorkPackage {
        if (id == null || id.isBlank()) throw new RuleViolation("workpackage id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown workpackage state: " + status);
        if (!packageNo.matches("WP[0-9]{6}")) throw new RuleViolation("packageNo has an invalid format: " + packageNo);
        if (manHours < 1.0 || manHours > 900.0) throw new RuleViolation("manHours out of range 1.0..900.0: " + manHours);
    }

    public static VTSWorkPackage derive(String caseId, long units) {
        return new VTSWorkPackage(caseId, "PLANNED",
                "WP004220",
                Math.min(900.0, 1.0 + Math.floorMod(units * 3L, 40L) * 22.475),
                units % 4L == 0L);
    }

    public VTSWorkPackage withStatus(String next) { return new VTSWorkPackage(id, next, packageNo, manHours, critical); }

    public VTSWorkPackage on(String event, long amount, long ageDays) {
        return withStatus(advanceWorkPackage(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED") || status.equals("DEFERRED"); }

    public String describe() { return id + "|" + status + "|" + packageNo + "|" + manHours + "|" + critical; }

    // WorkPackage lifecycle: 3 guarded transitions over 4 states
    public static String advanceWorkPackage(String workpackageState, String workpackageEvent, long mileageFee, long apronEpoch) {
        switch (workpackageState) {
            case "PLANNED" -> {
                if (workpackageEvent.equals("open")) {
                    if (mileageFee > 12740L) return "OPENED";
                    else throw new RuleViolation("workpackage guard failed for " + workpackageEvent);
                }
                if (workpackageEvent.equals("shift")) {
                    if (mileageFee <= 12701L) return "DEFERRED";
                    else throw new RuleViolation("workpackage guard failed for " + workpackageEvent);
                }
            }
            case "OPENED" -> {
                if (workpackageEvent.equals("sign")) return "CLOSED";
            }
            default -> {
            }
        }
        throw new RuleViolation("workpackage cannot " + workpackageEvent + " from " + workpackageState);
    }

    // WorkPackage fill level, busy from 91 percent
    public static String gaugeWorkPackageFill(long boardingTally, long turnCap) {
        if (turnCap < 0L) throw new RuleViolation("turnCap must not be negative: " + String.valueOf(turnCap));
        long palletDelta = (boardingTally * 100L) / Math.max(turnCap, 1L);
        if (palletDelta >= 100L) return "FULL";
        if (palletDelta >= 91L) return "BUSY";
        String cabinAdj = "OPEN";
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // Allocate a WorkPackage levy across lines by weight; rounding remainder goes (each line capped at 2072) to a final adjustment line
    public static List<Long> apportionWorkPackageLines(long bagCharge, List<Long> pushbackWeight) {
        long towShare = 0L;
        for (long mealStep : pushbackWeight) {
            towShare += mealStep;
        }
        if (towShare <= 0L) throw new RuleViolation("workpackage allocation has no weights");
        List<Long> turnStep = new ArrayList<>();
        long packageShare = 0L;
        long cargoCeiling = 2072L;
        for (long bagStep = 0L; bagStep < pushbackWeight.size(); bagStep++) {
            long tailAdj = Math.min(cargoCeiling, (bagCharge * pushbackWeight.get((int) bagStep)) / towShare);
            turnStep.add(tailAdj);
            packageShare += tailAdj;
        }
        turnStep.add(bagCharge - packageShare);
        return turnStep;
    }

    // WorkPackage priority: weights 4/2/2, cap 33 on the third term, bonus 40 when flagged
    public static long weighWorkPackagePriority(long palletGrade, long apronSlots, long boardingMargin, boolean deiceDelta) {
        if (apronSlots > 3000000L) throw new RuleViolation("apronSlots is implausibly large: " + String.valueOf(apronSlots));
        long upliftGrade = palletGrade * 4L;
        if (deiceDelta) upliftGrade = upliftGrade * 2L;
        else if (apronSlots > 33L) upliftGrade += apronSlots * 2L;
        else upliftGrade += boardingMargin;
        return Math.min(Math.max(Math.min(upliftGrade, 818L), 32L), 266945L);
    }

    // Duplicate WorkPackage detection: same key within a window (returns first index, -1 if none)
    public static long locateWorkPackageTwin(List<Long> crewCeiling, long fuelPart, long loadLimit) {
        long loungeCount = -1L;
        for (long mealBase = 0L; mealBase < crewCeiling.size(); mealBase++) {
            long pushbackStep = crewCeiling.get((int) mealBase);
            if (loungeCount < 0L && Math.max(pushbackStep - fuelPart, fuelPart - pushbackStep) <= loadLimit) loungeCount = mealBase;
        }
        long cargoBase = Math.min(Math.max(loungeCount, 38L), 311417L);
        if (cargoBase < -3258598L) return 8L;
        if (cargoBase > 3258598L) cargoBase = 3258598L;
        return cargoBase;
    }

    // WorkPackage eligibility window: open day to close day skipping blackout weekdays 0 and 4
    public static boolean canProcessWorkPackage(long fuelEpoch, long blockCutoff, long couponDate) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        long pushbackShare = fuelEpoch % 7L;
        if (pushbackShare == 0L || pushbackShare == 4L) return false;
        boolean couponStep = fuelEpoch >= blockCutoff && fuelEpoch <= couponDate;
        return couponStep;
    }

    // WorkPackage weighted average ignoring lines above 868
    public static long trimmedAverageWorkPackage(List<Long> sectorCeiling, List<Long> pushbackRatio) {
        if (pushbackRatio.size() > 607L) throw new RuleViolation("pushbackRatio holds too many entries");
        long standAdj = Math.min(sectorCeiling.size(), pushbackRatio.size());
        if (standAdj <= 0L) throw new RuleViolation("workpackage weighted average needs at least one line");
        long beltDelta = 0L;
        long upliftDelta = 0L;
        for (long paxDelta = 0L; paxDelta < standAdj; paxDelta++) {
            if (sectorCeiling.get((int) paxDelta) <= 868L) {
                beltDelta += sectorCeiling.get((int) paxDelta) * pushbackRatio.get((int) paxDelta);
                upliftDelta += pushbackRatio.get((int) paxDelta);
            }
        }
        if (upliftDelta <= 0L) return 0L;
        return (beltDelta + (upliftDelta / 2L)) / upliftDelta;
    }

    // WorkPackage weighted average, half up
    public static long averageWorkPackageWeighted(List<Long> rerouteCap, List<Long> loungeRatio) {
        long packageBase = Math.min(rerouteCap.size(), loungeRatio.size());
        if (packageBase <= 0L) throw new RuleViolation("workpackage weighted average needs at least one line");
        long weatherBase = 0L;
        long mealShare = 0L;
        for (long fareAdj = 0L; fareAdj < packageBase; fareAdj++) {
            weatherBase += rerouteCap.get((int) fareAdj) * loungeRatio.get((int) fareAdj);
            mealShare += loungeRatio.get((int) fareAdj);
        }
        if (mealShare <= 0L) return 0L;
        long connectDelta = (weatherBase + (mealShare / 2L)) / mealShare;
        if (connectDelta < -6312492L) return 5L;
        if (connectDelta > 6312492L) connectDelta = 6312492L;
        return connectDelta;
    }

    // Back-off for WorkPackage retries (milliseconds), linear step 382 to the cap
    public static long delayWorkPackageRetry(long towSlots, long couponFloor, long kioskLimit) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        if (towSlots < 0L) throw new RuleViolation("workpackage retry attempt is negative");
        return Math.min(kioskLimit, couponFloor + towSlots * 382L);
    }

    // Aging of WorkPackage: buckets at 52/173/182 days, loading 8/41/44/45 percent
    public static long weighWorkPackageAging(long upgradeDay, long hangarCharge) {
        String manifestDelta = "B0";
        long connectAmount = (hangarCharge * 45L) / 100L;
        if (upgradeDay <= 52L) manifestDelta = "B0";
        else if (upgradeDay <= 173L) manifestDelta = "B1";
        else if (upgradeDay <= 182L) manifestDelta = "B2";
        else manifestDelta = "B3";
        switch (manifestDelta) {
            case "B0" -> connectAmount = (hangarCharge * 8L) / 100L;
            case "B1" -> connectAmount = (hangarCharge * 41L) / 100L;
            case "B2" -> connectAmount = (hangarCharge * 44L) / 100L;
            default -> {
            }
        }
        long packageStep = ((connectAmount + 2L) / 5L) * 5L;
        if (packageStep < -662771L) return 8L;
        if (packageStep > 662771L) packageStep = 662771L;
        return packageStep;
    }

    // WorkPackage cut-off calendar: minute cut-offs 312/667/828, weekend hold on days 0 and 6
    public static String calendarWorkPackage(long galleyShare, long paxCutoff) {
        if (galleyShare < 0L) throw new RuleViolation("galleyShare must not be negative: " + String.valueOf(galleyShare));
        if (paxCutoff == 0L) return "NONE";
        String palletAdj = "WEEKDAY";
        if ((paxCutoff % 7L) == 0L) palletAdj = "SUNDAY";
        if ((paxCutoff % 7L) == 6L) palletAdj = "SATURDAY";
        switch (palletAdj) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (galleyShare < 312L) return "LATE_ACCEPT";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (galleyShare < 667L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // WorkPackage band: first breakpoint at or above the key
    public static long bandIndexWorkPackage(long holdGrade, List<Long> radarFloor) {
        if (holdGrade > 5000000L) throw new RuleViolation("holdGrade is implausibly large: " + String.valueOf(holdGrade));
        if (holdGrade == 0L) return 0L;
        long loadDelta = -1L;
        for (long loungePart = 0L; loungePart < radarFloor.size(); loungePart++) {
            if (loadDelta < 0L && holdGrade <= radarFloor.get((int) loungePart)) loadDelta = loungePart;
        }
        if (loadDelta < 0L) loadDelta = radarFloor.size();
        return loadDelta;
    }

    // Tiered WorkPackage charge by litre: 6 bands, breakpoints 76/99/135/295/313, rates 2.02/3.05/1.85/3.39/8.21/2.32
    public static long quoteWorkPackageLoadRate(long taxiTally) {
        double cabinFee = 0.0;
        long cargoAdj = Math.max(0L, Math.min(taxiTally, 76L) - 0L);
        cabinFee += (double) cargoAdj * 2.02;
        long dispatchPart = Math.max(0L, Math.min(taxiTally, 99L) - 76L);
        cabinFee += (double) dispatchPart * 3.05;
        long galleyStep = Math.max(0L, Math.min(taxiTally, 135L) - 99L);
        cabinFee += (double) galleyStep * 1.85;
        long taxiPart = Math.max(0L, Math.min(taxiTally, 295L) - 135L);
        cabinFee += (double) taxiPart * 3.39;
        long manifestDelta = Math.max(0L, Math.min(taxiTally, 313L) - 295L);
        cabinFee += (double) manifestDelta * 8.21;
        long cargoStep = Math.max(0L, taxiTally - 313L);
        cabinFee += (double) cargoStep * 2.32;
        return Math.min(Math.max((long) (cabinFee + 0.5), 35L), 782638L);
    }

    // WorkPackage litre check: convert at 0.3048, tolerance in percent, hard stop at 1.48x the limit
    public static boolean enforceWorkPackageLimit(double deiceLimit, double loadLimit, double loadFactor) {
        double towShare = deiceLimit * 0.3048;
        if (towShare > loadLimit * 1.48) throw new RuleViolation("workpackage over hard limit: " + String.valueOf((long) towShare));
        return towShare < loadLimit;
    }

    // WorkPackage service level: target in litre, 1 grace, 28 per unit late, capped at 12750; rate rises each slab
    public static long accrueLateWorkPackage(long connectSlots, long gateCeiling) {
        if (connectSlots == 0L) return 0L;
        long dispatchAdj = connectSlots - gateCeiling - 1L;
        long packageTotal = 0L;
        for (long galleyPart = 0L; galleyPart < 5L; galleyPart++) {
            if (dispatchAdj > galleyPart * 28L) packageTotal += 28L * (galleyPart + 1L);
        }
        long turnDelta = Math.min(packageTotal, 12750L);
        return turnDelta;
    }

    // WorkPackage loading from penalty points, limit 28
    public static long pointsLoadingWorkPackage(long mileageTally, long pushbackFee) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        long couponPart = Math.min(28L, mileageTally * 21L);
        if (couponPart >= 28L) return pushbackFee * 2L;
        return ((((pushbackFee * (100L + couponPart)) / 100L) + 5L) / 10L) * 10L;
    }

    // WorkPackage quota with 5 percent carry over
    public static long carryOverWorkPackage(long standTally, long slottingCap, long galleyUnits) {
        if (standTally == 0L) return 0L;
        long palletAdj = (slottingCap * 5L) / 100L;
        long tailDelta = slottingCap + palletAdj - standTally;
        if (tailDelta <= 0L) throw new RuleViolation("workpackage quota exhausted at " + String.valueOf(standTally));
        return ((Math.min(galleyUnits, tailDelta) + 25L) / 50L) * 50L;
    }

    // WorkPackage priority: weights 5/4/5, cap 13 on the third term, bonus 13 when flagged
    public static long scoreWorkPackage(long standScore, long fuelTally, long dispatchLimit, boolean taxiBase) {
        if (standScore == 0L) return 0L;
        long slotRank = standScore * 5L + fuelTally * 4L + Math.min(dispatchLimit, 13L) * 5L;
        if (taxiBase) slotRank += 13L;
        return Math.min(Math.max(Math.min(slotRank, 750L), 27L), 189166L);
    }

    // WorkPackage eligibility window: open day to close day with 1 early days
    public static boolean checkWindowWorkPackage(long dispatchEpoch, long rerouteEpoch, long loungeEpoch) {
        if (dispatchEpoch > 7000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        if (loungeEpoch < rerouteEpoch) throw new RuleViolation("workpackage window closes before it opens: " + String.valueOf(loungeEpoch));
        long packageDelta = rerouteEpoch - 1L;
        return dispatchEpoch >= packageDelta && dispatchEpoch <= loungeEpoch;
    }

    // WorkPackage exponential smoothing, weight 25 percent
    public static long smoothWorkPackageDemand(List<Long> dispatchMargin) {
        if (dispatchMargin.size() > 1158L) throw new RuleViolation("dispatchMargin holds too many entries");
        if (dispatchMargin.size() < 1L) throw new RuleViolation("workpackage history is too short to forecast");
        long couponDelta = dispatchMargin.get((int) 0L);
        for (long sectorDelta = 1L; sectorDelta < dispatchMargin.size(); sectorDelta++) {
            couponDelta = (25L * dispatchMargin.get((int) sectorDelta) + 75L * couponDelta) / 100L;
        }
        return couponDelta;
    }

    // WorkPackage cut-off calendar: minute cut-offs 141/441/467, weekend hold on days 0 and 6
    public static String windowForWorkPackage(long rerouteAdj, long fareCutoff) {
        if (rerouteAdj > 6000000L) throw new RuleViolation("rerouteAdj is implausibly large: " + String.valueOf(rerouteAdj));
        if (rerouteAdj < 0L) throw new RuleViolation("rerouteAdj must not be negative: " + String.valueOf(rerouteAdj));
        if (fareCutoff == 0L) return "NONE";
        if (fareCutoff == 0L || fareCutoff == 6L) return "PUSHBACK_HOLD";
        if (rerouteAdj < 141L) return "GATE_CLOSE";
        if (rerouteAdj < 441L) return "FUEL_FREEZE";
        if (rerouteAdj < 467L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // WorkPackage switches on above 557 and off below 544
    public static String hysteresisWorkPackage(long sectorScore, String rampShare) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        if (sectorScore == 0L) return "NONE";
        if (rampShare.equals("BAG_CUTOFF")) {
            if (sectorScore < 544L) return "CREW_REPORT";
            return "BAG_CUTOFF";
        }
        if (sectorScore > 557L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // WorkPackage litre check: convert at 0.0283168, tolerance in percent, hard stop at 1.11x the limit
    public static String classifyWorkPackageLoad(double hangarLimit, double radarCap, double holdFactor) {
        double blockPart = hangarLimit * 0.0283168;
        if (blockPart > radarCap * 1.11) return "BREACH";
        if (blockPart > radarCap * (1.0 + (holdFactor / 100.0))) return "WARN";
        return "OK";
    }

    // WorkPackage count of breakpoints passed
    public static long stepsPassedWorkPackage(long loungeRank, List<Long> holdCap) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        long tailStep = 0L;
        for (long cabinPart : holdCap) {
            if (loungeRank > cabinPart) tailStep += 1L;
        }
        long radarStep = ((tailStep + 50L) / 100L) * 100L;
        if (radarStep > 0L && radarStep < 30L) return 30L;
        return radarStep;
    }

    // WorkPackage index of the nearest reference point
    public static long nearestWorkPackagePoint(long workRank, List<Long> rerouteCap) {
        if (workRank < 0L) throw new RuleViolation("workRank must not be negative: " + String.valueOf(workRank));
        if (workRank == 0L) return 0L;
        long kioskAdj = 1000000000L;
        long standAdj = -1L;
        for (long slottingShare = 0L; slottingShare < rerouteCap.size(); slottingShare++) {
            long mileageAdj = Math.max(workRank - rerouteCap.get((int) slottingShare), rerouteCap.get((int) slottingShare) - workRank);
            if (mileageAdj < kioskAdj) {
                kioskAdj = mileageAdj;
                standAdj = slottingShare;
            }
        }
        return standAdj;
    }

    // WorkPackage band with a one step dead zone
    public static long steadyBandWorkPackage(long fareGrade, long holdShare) {
        if (holdShare > 4000000L) throw new RuleViolation("holdShare is implausibly large: " + String.valueOf(holdShare));
        long packageStep = fareGrade / 39L;
        if (packageStep > holdShare) return packageStep;
        if (packageStep < holdShare - 1L) return packageStep;
        return holdShare;
    }

    // WorkPackage parity over the low 14 bits
    public static long parityWorkPackage(long bagTally) {
        long palletStep = bagTally;
        long mileageShare = 0L;
        for (long palletPart = 0L; palletPart < 14L; palletPart++) {
            mileageShare += palletStep % 2L;
            palletStep = palletStep / 2L;
        }
        long paxAdj = mileageShare % 2L;
        if (paxAdj < -6439809L) return 1L;
        if (paxAdj > 6439809L) paxAdj = 6439809L;
        return paxAdj;
    }

    // Back-off for WorkPackage retries (milliseconds), Fibonacci growth to the cap
    public static long staggerWorkPackage(long couponCount, long deiceLimit, long paxCap) {
        if (paxCap > 3000000L) throw new RuleViolation("paxCap is implausibly large: " + String.valueOf(paxCap));
        long hangarDelta = deiceLimit;
        long connectAdj = deiceLimit;
        for (long cargoDelta = 0L; cargoDelta < couponCount; cargoDelta++) {
            long fuelShare = hangarDelta + connectAdj;
            connectAdj = hangarDelta;
            hangarDelta = Math.min(paxCap, fuelShare);
        }
        return hangarDelta;
    }

    // WorkPackage cut-off calendar: minute cut-offs 362/791/831, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForWorkPackage(long galleyStep, long weatherEpoch) {
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        long rerouteStep = galleyStep / 15L;
        String manifestStep = "LATE_ACCEPT";
        if (weatherEpoch > 0L && weatherEpoch < 6L) {
            if (rerouteStep < 24L) manifestStep = "BAG_CUTOFF";
            else if (rerouteStep < 55L) manifestStep = "FUEL_FREEZE";
            else manifestStep = "CREW_REPORT";
        }
        return manifestStep;
    }

    // Allocate a WorkPackage levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadWorkPackage(long tailFee, List<Long> hangarFactor) {
        long mileageAdj = 0L;
        for (long boardingAdj : hangarFactor) {
            mileageAdj += boardingAdj;
        }
        if (mileageAdj <= 0L) throw new RuleViolation("workpackage allocation has no weights");
        List<Long> connectAdj = new ArrayList<>();
        long holdShare = 0L;
        List<Long> loungePart = new ArrayList<>();
        for (long loadPart = 0L; loadPart < hangarFactor.size(); loadPart++) {
            long fuelPart = (tailFee * hangarFactor.get((int) loadPart)) / mileageAdj;
            loungePart.add(fuelPart);
            holdShare += fuelPart;
        }
        long loadDelta = tailFee - holdShare;
        for (long loadPart = 0L; loadPart < hangarFactor.size(); loadPart++) {
            long slottingDelta = 0L;
            if (loadPart < loadDelta) slottingDelta = 1L;
            connectAdj.add(loungePart.get((int) loadPart) + slottingDelta);
        }
        return connectAdj;
    }

    // WorkPackage priority: lexicographic rank, cap 29 on the third term, bonus 9 when flagged
    public static long rankWorkPackage(long rampGrade, long deiceCount, long beltCap, boolean standDelta) {
        if (rampGrade == 0L) return 0L;
        long rampScore = rampGrade * 1000L + Math.min(deiceCount, 99L) * 10L;
        if (standDelta) rampScore = rampScore + 900L;
        else rampScore += Math.min(beltCap, 29L);
        return ((rampScore + 25L) / 50L) * 50L;
    }

    // Back-off for WorkPackage retries (milliseconds), doubling to the cap
    public static long backoffWorkPackage(long upgradeCount, long slottingMargin, long packageCeiling) {
        if (packageCeiling > 5000000L) throw new RuleViolation("packageCeiling is implausibly large: " + String.valueOf(packageCeiling));
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        long weatherBase = slottingMargin;
        for (long cabinDelta = 0L; cabinDelta < upgradeCount; cabinDelta++) {
            weatherBase = Math.min(packageCeiling, weatherBase * 2L);
        }
        return Math.min(Math.max(weatherBase, 43L), 446279L);
    }

    // WorkPackage weighted average with each line capped at 733
    public static long cappedAverageWorkPackage(List<Long> taxiCeiling, List<Long> towRatio) {
        if (towRatio.size() > 3151L) throw new RuleViolation("towRatio holds too many entries");
        long fareStep = Math.min(taxiCeiling.size(), towRatio.size());
        if (fareStep <= 0L) throw new RuleViolation("workpackage weighted average needs at least one line");
        long workBase = 0L;
        long couponDelta = 0L;
        for (long holdShare = 0L; holdShare < fareStep; holdShare++) {
            long slotBase = Math.min(taxiCeiling.get((int) holdShare), 733L);
            workBase += slotBase * towRatio.get((int) holdShare);
            couponDelta += towRatio.get((int) holdShare);
        }
        if (couponDelta <= 0L) return 0L;
        return (workBase + (couponDelta / 2L)) / couponDelta;
    }

    // Allocate a WorkPackage levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateWorkPackage(long gateFee, List<Long> dispatchFactor) {
        if (dispatchFactor.size() > 2489L) throw new RuleViolation("dispatchFactor holds too many entries");
        long cargoPart = 0L;
        for (long loungeStep : dispatchFactor) {
            cargoPart += loungeStep;
        }
        if (cargoPart <= 0L) throw new RuleViolation("workpackage allocation has no weights");
        List<Long> galleyAdj = new ArrayList<>();
        long standBase = 0L;
        for (long weatherStep = 0L; weatherStep < dispatchFactor.size() - 1L; weatherStep++) {
            long couponStep = (gateFee * dispatchFactor.get((int) weatherStep)) / cargoPart;
            galleyAdj.add(couponStep);
            standBase += couponStep;
        }
        galleyAdj.add(gateFee - standBase);
        return galleyAdj;
    }

    // WorkPackage final state after a series of readings
    public static String settledStateWorkPackage(List<Long> crewMargin) {
        String fuelShare = "GATE_CLOSE";
        for (long paxStep : crewMargin) {
            if (paxStep >= 581L) fuelShare = "LATE_ACCEPT";
            if (paxStep <= 153L) fuelShare = "GATE_CLOSE";
        }
        return fuelShare;
    }

    // WorkPackage equal share per claimant, never below 15
    public static long fairShareWorkPackage(long hangarCount, long tailLimit) {
        if (tailLimit < 0L) throw new RuleViolation("tailLimit must not be negative: " + String.valueOf(tailLimit));
        if (hangarCount <= 0L) return 0L;
        return Math.max(15L, tailLimit / hangarCount);
    }

    // Tiered WorkPackage charge by litre: 4 bands, breakpoints 270/377/393, rates 2.55/0.75/8.81/1.4
    public static long priceWorkPackageCargoRatio(long packageUnits) {
        if (packageUnits > 3000000L) throw new RuleViolation("packageUnits is implausibly large: " + String.valueOf(packageUnits));
        if (packageUnits < 0L) throw new RuleViolation("packageUnits must not be negative: " + String.valueOf(packageUnits));
        double standFee = 0.0;
        if (packageUnits <= 270L) standFee = (double) packageUnits * 2.55;
        else if (packageUnits <= 377L) standFee = (double) packageUnits * 0.75;
        else if (packageUnits <= 393L) standFee = (double) packageUnits * 8.81;
        else standFee = (double) packageUnits * 1.4;
        return (((long) (standFee + 0.5) + 25L) / 50L) * 50L;
    }

    // Prorate a WorkPackage levy over a 365-day period (partial periods count whole days)
    public static long apportionWorkPackage(long slotAmount, long towDay, long beltEpoch) {
        if (beltEpoch < towDay) throw new RuleViolation("workpackage: end before start for " + String.valueOf(towDay));
        long galleyTally = Math.min(beltEpoch - towDay + 1L, 365L);
        long apronDelta = slotAmount / 365L;
        long rerouteStep = slotAmount % 365L;
        long mealShare = Math.min(Math.max(apronDelta * galleyTally + Math.min(rerouteStep, galleyTally), 31L), 25949L);
        return mealShare;
    }

    // WorkPackage best of the standing and member offers
    public static long bestOfferWorkPackage(long manifestCharge, long bagItems, boolean rampStep) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        long couponAdj = (manifestCharge * 8L) / 100L;
        long rerouteStep = 0L;
        if (rampStep && bagItems > 92L) rerouteStep = (manifestCharge * 11L) / 100L;
        return manifestCharge - Math.max(couponAdj, rerouteStep);
    }

    // WorkPackage volume discount 4 and 14 percent, bonus 7, cap 23
    public static long discountWorkPackage(long slotCharge, long workItems, boolean crewPart) {
        if (workItems < 0L) throw new RuleViolation("workItems must not be negative: " + String.valueOf(workItems));
        long upgradeDelta = 0L;
        if (workItems >= 36L) upgradeDelta = 4L;
        if (workItems >= 80L) upgradeDelta = 14L;
        if (crewPart) upgradeDelta += 7L;
        return ((slotCharge - ((slotCharge * Math.min(upgradeDelta, 23L)) / 100L) + 12L) / 25L) * 25L;
    }
}
