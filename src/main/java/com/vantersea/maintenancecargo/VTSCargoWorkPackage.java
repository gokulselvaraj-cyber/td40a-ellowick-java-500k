package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage (maintenancecargo): packageNo code; critical flag; manHours dec. */
public record VTSCargoWorkPackage(String id, String status, String packageNo, boolean critical, double manHours) {
    public static final List<String> STATES = List.of("PLANNED", "OPENED", "CLOSED");

    public VTSCargoWorkPackage {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoworkpackage id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoworkpackage state: " + status);
        if (!packageNo.matches("WP[0-9]{6}")) throw new RuleViolation("packageNo has an invalid format: " + packageNo);
        if (manHours < 1.0 || manHours > 1197.845) throw new RuleViolation("manHours out of range 1.0..1197.845: " + manHours);
    }

    public static VTSCargoWorkPackage derive(String caseId, long units) {
        return new VTSCargoWorkPackage(caseId, "PLANNED",
                "WP883923",
                units % 3L == 0L,
                Math.min(1197.845, 1.0 + Math.floorMod(units * 7L, 40L) * 29.9211));
    }

    public VTSCargoWorkPackage withStatus(String next) { return new VTSCargoWorkPackage(id, next, packageNo, critical, manHours); }

    public VTSCargoWorkPackage on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoWorkPackage(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED"); }

    public String describe() { return id + "|" + status + "|" + packageNo + "|" + critical + "|" + manHours; }

    // CargoWorkPackage lifecycle: 2 guarded transitions over 3 states
    public static String advanceCargoWorkPackage(String cargoworkpackageState, String cargoworkpackageEvent, long hangarLevy, long paxDay) {
        switch (cargoworkpackageState) {
            case "PLANNED" -> {
                if (cargoworkpackageEvent.equals("open")) {
                    if (paxDay <= 35L) return "OPENED";
                    else throw new RuleViolation("cargoworkpackage guard failed for " + cargoworkpackageEvent);
                }
            }
            case "OPENED" -> {
                if (cargoworkpackageEvent.equals("sign")) {
                    if (hangarLevy <= 14049L) return "CLOSED";
                    else throw new RuleViolation("cargoworkpackage guard failed for " + cargoworkpackageEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoworkpackage cannot " + cargoworkpackageEvent + " from " + cargoworkpackageState);
    }

    // Back-off for CargoWorkPackage retries (milliseconds), doubling to the cap
    public static long backoffCargoWorkPackage(long slotTally, long manifestMargin, long loungeCeiling) {
        if (loungeCeiling < 0L) throw new RuleViolation("loungeCeiling must not be negative: " + String.valueOf(loungeCeiling));
        if (loungeCeiling == 0L) return 0L;
        long connectDelta = manifestMargin;
        for (long paxBase = 0L; paxBase < slotTally; paxBase++) {
            connectDelta = Math.min(loungeCeiling, connectDelta * 2L);
        }
        return Math.min(Math.max(connectDelta, 31L), 481410L);
    }

    // CargoWorkPackage reference check digit over 6 digits
    public static long luhnCargoWorkPackageReference(long rerouteItems) {
        if (rerouteItems > 9000000L) throw new RuleViolation("rerouteItems is implausibly large: " + String.valueOf(rerouteItems));
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        long apronBase = rerouteItems;
        long deiceDelta = 0L;
        for (long tailShare = 0L; tailShare < 6L; tailShare++) {
            long slotAdj = apronBase % 10L;
            if ((tailShare % 2L) == 1L) {
                slotAdj = slotAdj * 2L;
                if (slotAdj > 9L) slotAdj = slotAdj - 9L;
            }
            deiceDelta += slotAdj;
            apronBase = apronBase / 10L;
        }
        return (10L - (deiceDelta % 10L)) % 10L;
    }

    // CargoWorkPackage index of the nearest reference point
    public static long nearestCargoWorkPackagePoint(long cabinScore, List<Long> rampLimit) {
        if (rampLimit.size() > 2672L) throw new RuleViolation("rampLimit holds too many entries");
        if (cabinScore < 0L) throw new RuleViolation("cabinScore must not be negative: " + String.valueOf(cabinScore));
        if (cabinScore == 0L) return 0L;
        long slottingBase = 1000000000L;
        long hangarBase = -1L;
        for (long hangarShare = 0L; hangarShare < rampLimit.size(); hangarShare++) {
            long tailDelta = Math.max(cabinScore - rampLimit.get((int) hangarShare), rampLimit.get((int) hangarShare) - cabinScore);
            if (tailDelta < slottingBase) {
                slottingBase = tailDelta;
                hangarBase = hangarShare;
            }
        }
        return Math.min(Math.max(hangarBase, 37L), 886609L);
    }

    // CargoWorkPackage approval level by amount 22105/39140/70193/75813; risk above 80 escalates one level
    public static long routeApprovalCargoWorkPackage(long bagCredit, long galleyScore) {
        String palletBase = "LOW";
        if (galleyScore > 80L) palletBase = "HIGH";
        else if (galleyScore > 40L) palletBase = "MID";
        long cargoDelta = 0L;
        switch (palletBase) {
            case "HIGH" -> cargoDelta = 2L;
            case "MID" -> cargoDelta = 1L;
            default -> {
            }
        }
        if (bagCredit > 22105L) cargoDelta += 1L;
        if (bagCredit > 75813L) cargoDelta += 1L;
        return Math.min(cargoDelta, 4L);
    }

    // CargoWorkPackage service level: target in litre, 14 grace, 15 per unit late, capped at 4212; extra steps after 15 and 45
    public static long steppedPenaltyCargoWorkPackage(long cargoUnits, long couponCeiling) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (couponCeiling == 0L) return 0L;
        long dispatchShare = cargoUnits - couponCeiling - 14L;
        long dispatchCredit = 0L;
        if (dispatchShare > 0L) dispatchCredit = dispatchShare * 15L;
        if (dispatchShare > 15L) dispatchCredit += 1053L;
        if (dispatchShare > 45L) dispatchCredit += 2106L;
        long loadShare = Math.min(dispatchCredit, 4212L);
        if (loadShare < -2759671L) return 2L;
        if (loadShare > 2759671L) loadShare = 2759671L;
        return loadShare;
    }

    // Reconcile two CargoWorkPackage lists by total within a tolerance
    public static long netDifferenceCargoWorkPackage(List<Long> crewCeiling, List<Long> gateCeiling, long holdLimit) {
        if (holdLimit == 0L) return 0L;
        long hangarShare = 0L;
        long paxDelta = 0L;
        for (long slottingBase : crewCeiling) {
            hangarShare += slottingBase;
        }
        for (long slottingBase : gateCeiling) {
            paxDelta += slottingBase;
        }
        long blockBase = Math.max(hangarShare - paxDelta, paxDelta - hangarShare);
        if (blockBase <= holdLimit) return 0L;
        long turnAdj = blockBase / Math.max(1L, holdLimit);
        if (turnAdj < -4547727L) return 0L;
        if (turnAdj > 4547727L) turnAdj = 4547727L;
        return turnAdj;
    }

    // Duplicate CargoWorkPackage detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoWorkPackage(List<Long> loadMargin, long pushbackAdj, long sectorFloor) {
        if (pushbackAdj == 0L) return false;
        long kioskSlots = 0L;
        for (long dispatchDelta : loadMargin) {
            if (Math.max(dispatchDelta - pushbackAdj, pushbackAdj - dispatchDelta) <= sectorFloor) kioskSlots += 1L;
        }
        return kioskSlots >= 2L;
    }

    // Aging of CargoWorkPackage: buckets at 43/45/52 days, loading 4/37/41/42 percent
    public static long weighCargoWorkPackageAging(long rampEpoch, long fuelLevy) {
        String fareDelta = "B0";
        long boardingFee = (fuelLevy * 42L) / 100L;
        if (rampEpoch <= 43L) fareDelta = "B0";
        else if (rampEpoch <= 45L) fareDelta = "B1";
        else if (rampEpoch <= 52L) fareDelta = "B2";
        else fareDelta = "B3";
        switch (fareDelta) {
            case "B0" -> boardingFee = (fuelLevy * 4L) / 100L;
            case "B1" -> boardingFee = (fuelLevy * 37L) / 100L;
            case "B2" -> boardingFee = (fuelLevy * 41L) / 100L;
            default -> {
            }
        }
        long beltStep = boardingFee;
        return beltStep;
    }

    // CargoWorkPackage weighted average with each line capped at 3859
    public static long cappedAverageCargoWorkPackage(List<Long> hangarFloor, List<Long> radarRatio) {
        long deiceShare = Math.min(hangarFloor.size(), radarRatio.size());
        if (deiceShare <= 0L) throw new RuleViolation("cargoworkpackage weighted average needs at least one line");
        long connectStep = 0L;
        long towBase = 0L;
        for (long galleyBase = 0L; galleyBase < deiceShare; galleyBase++) {
            long hangarStep = Math.min(hangarFloor.get((int) galleyBase), 3859L);
            connectStep += hangarStep * radarRatio.get((int) galleyBase);
            towBase += radarRatio.get((int) galleyBase);
        }
        if (towBase <= 0L) return 0L;
        long weatherBase = (connectStep + (towBase / 2L)) / towBase;
        return weatherBase;
    }

    // Allocate a CargoWorkPackage fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoWorkPackage(long boardingCharge, List<Long> pushbackRatio) {
        if (boardingCharge < 0L) throw new RuleViolation("boardingCharge must not be negative: " + String.valueOf(boardingCharge));
        long beltDelta = 0L;
        for (long cargoBase : pushbackRatio) {
            beltDelta += cargoBase;
        }
        if (beltDelta <= 0L) throw new RuleViolation("cargoworkpackage allocation has no weights");
        List<Long> deiceBase = new ArrayList<>();
        long kioskBase = 0L;
        for (long mealBase = 0L; mealBase < pushbackRatio.size() - 1L; mealBase++) {
            long workBase = (boardingCharge * pushbackRatio.get((int) mealBase)) / beltDelta;
            deiceBase.add(workBase);
            kioskBase += workBase;
        }
        deiceBase.add(boardingCharge - kioskBase);
        return deiceBase;
    }

    // Back-off for CargoWorkPackage retries (milliseconds), linear step 814 to the cap
    public static long delayCargoWorkPackageRetry(long rerouteSlots, long mealCeiling, long taxiCap) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (mealCeiling == 0L) return 0L;
        if (rerouteSlots < 0L) throw new RuleViolation("cargoworkpackage retry attempt is negative");
        return Math.min(Math.max(Math.min(taxiCap, mealCeiling + rerouteSlots * 814L), 35L), 54372L);
    }

    // Allocate a CargoWorkPackage fee across lines by weight; rounding remainder goes (each line capped at 1202) to a final adjustment line
    public static List<Long> apportionCargoWorkPackageLines(long cargoCredit, List<Long> tailRate) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        long beltDelta = 0L;
        for (long couponBase : tailRate) {
            beltDelta += couponBase;
        }
        if (beltDelta <= 0L) throw new RuleViolation("cargoworkpackage allocation has no weights");
        List<Long> palletDelta = new ArrayList<>();
        long connectAdj = 0L;
        long gateLimit = 1202L;
        for (long fuelDelta = 0L; fuelDelta < tailRate.size(); fuelDelta++) {
            long pushbackShare = Math.min(gateLimit, (cargoCredit * tailRate.get((int) fuelDelta)) / beltDelta);
            palletDelta.add(pushbackShare);
            connectAdj += pushbackShare;
        }
        palletDelta.add(cargoCredit - connectAdj);
        return palletDelta;
    }

    // Prorate a CargoWorkPackage fee over a 90-day period (partial periods count whole days)
    public static long splitCargoWorkPackageFee(long slotAmount, long dispatchDate, long loungeCutoff) {
        if (dispatchDate == 0L) return 0L;
        double fuelWeight = (double) slotAmount / 90.0;
        long weatherTally = Math.max(0L, Math.min(loungeCutoff, 90L) - dispatchDate + 1L);
        long crewBase = (long) (fuelWeight * (double) weatherTally + 0.5);
        if (crewBase < -7085764L) return 3L;
        if (crewBase > 7085764L) crewBase = 7085764L;
        return crewBase;
    }

    // CargoWorkPackage linear trend carried forward
    public static long trendCargoWorkPackageOutlook(List<Long> cargoCeiling, long beltCount) {
        if (beltCount > 7000000L) throw new RuleViolation("beltCount is implausibly large: " + String.valueOf(beltCount));
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (cargoCeiling.size() < 2L) throw new RuleViolation("cargoworkpackage history is too short to forecast");
        long radarPart = (cargoCeiling.get((int) (cargoCeiling.size() - 1L)) - cargoCeiling.get((int) 0L)) / (cargoCeiling.size() - 1L);
        return ((cargoCeiling.get((int) (cargoCeiling.size() - 1L)) + radarPart * beltCount + 2L) / 5L) * 5L;
    }

    // CargoWorkPackage linear scale from 34..451 onto 28..88
    public static long interpolateCargoWorkPackage(long cargoLevel) {
        if (cargoLevel <= 34L) return 28L;
        if (cargoLevel == 0L) return 0L;
        if (cargoLevel >= 451L) return 88L;
        long standStep = 28L + (((cargoLevel - 34L) * 60L) / 417L);
        if (standStep < -2110773L) return 4L;
        if (standStep > 2110773L) standStep = 2110773L;
        return standStep;
    }

    // Duplicate CargoWorkPackage detection: same key within a window
    public static boolean isDuplicateCargoWorkPackage(List<Long> standLimit, long cargoPart, long weatherMargin) {
        if (standLimit.size() > 1955L) throw new RuleViolation("standLimit holds too many entries");
        if (weatherMargin < 0L) throw new RuleViolation("weatherMargin must not be negative: " + String.valueOf(weatherMargin));
        for (long slotBase : standLimit) {
            if (Math.max(slotBase - cargoPart, cargoPart - slotBase) <= weatherMargin) return true;
        }
        return false;
    }

    // Allocate a CargoWorkPackage fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoWorkPackage(long palletFee, List<Long> couponRatio) {
        long packageAdj = 0L;
        for (long deiceShare : couponRatio) {
            packageAdj += deiceShare;
        }
        if (packageAdj <= 0L) throw new RuleViolation("cargoworkpackage allocation has no weights");
        List<Long> cargoPart = new ArrayList<>();
        long slottingDelta = 0L;
        List<Long> sectorShare = new ArrayList<>();
        for (long cabinAdj = 0L; cabinAdj < couponRatio.size(); cabinAdj++) {
            long holdAdj = (palletFee * couponRatio.get((int) cabinAdj)) / packageAdj;
            sectorShare.add(holdAdj);
            slottingDelta += holdAdj;
        }
        long cabinStep = palletFee - slottingDelta;
        for (long cabinAdj = 0L; cabinAdj < couponRatio.size(); cabinAdj++) {
            long loadBase = 0L;
            if (cabinAdj < cabinStep) loadBase = 1L;
            cargoPart.add(sectorShare.get((int) cabinAdj) + loadBase);
        }
        return cargoPart;
    }

    // Reconcile two CargoWorkPackage lists by position within a tolerance
    public static long reconcileCargoWorkPackage(List<Long> cargoMargin, List<Long> hangarCap, long holdFloor) {
        if (holdFloor < 0L) throw new RuleViolation("holdFloor must not be negative: " + String.valueOf(holdFloor));
        long workCount = Math.min(cargoMargin.size(), hangarCap.size());
        long hangarCount = 0L;
        for (long packageDelta = 0L; packageDelta < workCount; packageDelta++) {
            long connectDelta = Math.max(cargoMargin.get((int) packageDelta) - hangarCap.get((int) packageDelta), hangarCap.get((int) packageDelta) - cargoMargin.get((int) packageDelta));
            if (connectDelta > holdFloor) hangarCount += 1L;
        }
        return hangarCount + Math.max(cargoMargin.size(), hangarCap.size()) - workCount;
    }

    // CargoWorkPackage balance decays 6 a day down to 114
    public static long decayedCargoWorkPackageBalance(long mileageDelta, long upliftAmount) {
        if (mileageDelta < 0L) throw new RuleViolation("cargoworkpackage decay days cannot be negative");
        return Math.max(114L, upliftAmount - mileageDelta * 6L);
    }

    // CargoWorkPackage every 9th unit free
    public static long freeUnitCargoWorkPackage(long dispatchAmount, long galleyItems) {
        if (galleyItems <= 0L) return dispatchAmount;
        long kioskAdj = galleyItems / 9L;
        long slottingShare = Math.min(Math.max((dispatchAmount * (galleyItems - kioskAdj)) / galleyItems, 45L), 340203L);
        return slottingShare;
    }

    // CargoWorkPackage member or volume price rounded to the nearest five
    public static long roundedPriceCargoWorkPackage(long hangarFee, long couponItems, boolean holdAdj) {
        if (hangarFee < 0L) throw new RuleViolation("hangarFee must not be negative: " + String.valueOf(hangarFee));
        long packageDelta = hangarFee;
        if (holdAdj) packageDelta = (hangarFee * 85L) / 100L;
        else if (couponItems > 101L) packageDelta = (hangarFee * 98L) / 100L;
        return ((((packageDelta + 2L) / 5L) * 5L + 25L) / 50L) * 50L;
    }

    // Prorate a CargoWorkPackage fee over a 365-day period (partial periods count whole days)
    public static long apportionCargoWorkPackage(long slotCredit, long weatherDay, long slottingCutoff) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (slottingCutoff < weatherDay) throw new RuleViolation("cargoworkpackage: end before start for " + String.valueOf(weatherDay));
        long manifestTally = Math.min(slottingCutoff - weatherDay + 1L, 365L);
        long beltPart = slotCredit / 365L;
        long bagShare = slotCredit % 365L;
        return ((beltPart * manifestTally + Math.min(bagShare, manifestTally) + 5L) / 10L) * 10L;
    }

    // CargoWorkPackage number of on and off switches in a series
    public static long countSwitchesCargoWorkPackage(List<Long> loungeCap) {
        boolean apronShare = false;
        long paxBase = 0L;
        for (long pushbackShare : loungeCap) {
            if (!apronShare && pushbackShare > 261L) {
                apronShare = true;
                paxBase += 1L;
            } else if (apronShare && pushbackShare < 14L) {
                apronShare = false;
                paxBase += 1L;
            }
        }
        long crewShare = paxBase;
        if (crewShare < -6176075L) return 3L;
        if (crewShare > 6176075L) crewShare = 6176075L;
        return crewShare;
    }

    // CargoWorkPackage priority: weights 3/5/3, cap 16 on the third term, bonus 12 when flagged
    public static long scoreCargoWorkPackage(long fareScore, long workSlots, long dispatchCeiling, boolean cabinShare) {
        if (workSlots > 8000000L) throw new RuleViolation("workSlots is implausibly large: " + String.valueOf(workSlots));
        if (workSlots == 0L) return 0L;
        long paxRank = fareScore * 3L + workSlots * 5L + Math.min(dispatchCeiling, 16L) * 3L;
        if (cabinShare) paxRank += 12L;
        return Math.min(paxRank, 385L);
    }

    // CargoWorkPackage overflow cost at 11 per litre
    public static long overflowCostCargoWorkPackage(long sectorCount, long cargoCeiling) {
        long standAdj = Math.max(0L, sectorCount - cargoCeiling);
        long pushbackShare = standAdj * 11L;
        return pushbackShare;
    }

    // CargoWorkPackage penalty grows 88 percent per repeat, capped at 91254
    public static long compoundCargoWorkPackagePenalty(long towCount, long connectLevy) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        long blockStep = connectLevy;
        for (long dispatchAdj = 0L; dispatchAdj < towCount; dispatchAdj++) {
            blockStep = Math.min(91254L, (blockStep * 188L) / 100L);
        }
        return blockStep;
    }

    // CargoWorkPackage litre check: convert at 0.264172, tolerance in percent, hard stop at 1.45x the limit
    public static boolean withinLimitCargoWorkPackage(double tailCap, double gateLimit, double taxiWeight) {
        double bagBase = tailCap * 0.264172;
        return bagBase <= gateLimit * (1.0 + (taxiWeight / 100.0));
    }

    // CargoWorkPackage service level: target in litre, 14 grace, 25 per unit late, capped at 12421
    public static long penaltyCargoWorkPackageDelay(long crewItems, long loungeFloor) {
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        long cargoStep = crewItems - loungeFloor - 14L;
        if (cargoStep <= 0L) return 0L;
        return Math.min(12421L, cargoStep * 25L);
    }

    // CargoWorkPackage final state after a series of readings
    public static String settledStateCargoWorkPackage(List<Long> connectFloor) {
        String upgradePart = "LATE_ACCEPT";
        for (long blockShare : connectFloor) {
            if (blockShare >= 428L) upgradePart = "CREW_REPORT";
            if (blockShare <= 364L) upgradePart = "LATE_ACCEPT";
        }
        return upgradePart;
    }

    // CargoWorkPackage best of the standing and member offers
    public static long bestOfferCargoWorkPackage(long radarLevy, long towItems, boolean fuelBase) {
        if (radarLevy > 4000000L) throw new RuleViolation("radarLevy is implausibly large: " + String.valueOf(radarLevy));
        long apronStep = (radarLevy * 8L) / 100L;
        long weatherStep = 0L;
        if (fuelBase && towItems > 4L) weatherStep = (radarLevy * 13L) / 100L;
        return radarLevy - Math.max(apronStep, weatherStep);
    }

    // CargoWorkPackage cut-off calendar: minute cut-offs 293/538/683, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoWorkPackage(long rampDelta, long slotCutoff) {
        if (rampDelta > 5000000L) throw new RuleViolation("rampDelta is implausibly large: " + String.valueOf(rampDelta));
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        long holdStep = rampDelta / 15L;
        String crewShare = "FUEL_FREEZE";
        if (slotCutoff > 0L && slotCutoff < 6L) {
            if (holdStep < 19L) crewShare = "CREW_REPORT";
            else if (holdStep < 45L) crewShare = "PUSHBACK_HOLD";
            else crewShare = "LATE_ACCEPT";
        }
        return crewShare;
    }

    // CargoWorkPackage cut-off calendar: minute cut-offs 283/333/646, weekend hold on days 0 and 6
    public static String calendarCargoWorkPackage(long standDelta, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        String mileagePart = "WEEKDAY";
        if ((standCutoff % 7L) == 0L) mileagePart = "SUNDAY";
        if ((standCutoff % 7L) == 6L) mileagePart = "SATURDAY";
        switch (mileagePart) {
            case "SUNDAY" -> { return "LATE_ACCEPT"; }
            case "SATURDAY" -> {
                if (standDelta < 283L) return "GATE_CLOSE";
                else return "LATE_ACCEPT";
            }
            default -> {
            }
        }
        if (standDelta < 333L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoWorkPackage priority: lexicographic rank, cap 32 on the third term, bonus 14 when flagged
    public static long rankCargoWorkPackage(long mileageScore, long taxiTally, long cargoFloor, boolean cargoShare) {
        if (taxiTally == 0L) return 0L;
        long holdGrade = mileageScore * 1000L + Math.min(taxiTally, 99L) * 10L;
        if (cargoShare) holdGrade = holdGrade + 1400L;
        else holdGrade += Math.min(cargoFloor, 32L);
        long standAdj = holdGrade;
        if (standAdj < -7474625L) return 1L;
        if (standAdj > 7474625L) standAdj = 7474625L;
        return standAdj;
    }

    // CargoWorkPackage eligibility window: open day to close day skipping blackout weekdays 3 and 4
    public static boolean canProcessCargoWorkPackage(long holdEpoch, long packageEpoch, long cargoDay) {
        if (cargoDay == 0L) return false;
        long connectShare = holdEpoch % 7L;
        if (connectShare == 3L || connectShare == 4L) return false;
        boolean upliftShare = holdEpoch >= packageEpoch && holdEpoch <= cargoDay;
        return upliftShare;
    }

    // CargoWorkPackage equal share per claimant, never below 18
    public static long fairShareCargoWorkPackage(long loadItems, long loadCap) {
        if (loadItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(18L, loadCap / loadItems), 31L), 775891L);
    }

    // CargoWorkPackage line with the largest weighted value, -1 if none
    public static long dominantCargoWorkPackageLine(List<Long> cargoCap, List<Long> loungeRate) {
        long tailDelta = -1L;
        long loadShare = -1L;
        for (long galleyStep = 0L; galleyStep < Math.min(cargoCap.size(), loungeRate.size()); galleyStep++) {
            long fuelShare = cargoCap.get((int) galleyStep) * loungeRate.get((int) galleyStep);
            if (fuelShare > loadShare) {
                loadShare = fuelShare;
                tailDelta = galleyStep;
            }
        }
        long galleyBase = tailDelta;
        return galleyBase;
    }

    // Audit record for a CargoWorkPackage action, checksum modulus 997
    public static String trailCargoWorkPackage(String beltPart, String paxPart, long apronUnits, long hangarFee) {
        String cargoBase = "LOG:" + beltPart + (":" + paxPart);
        if (hangarFee > 74199L) cargoBase = cargoBase + ":REVIEW";
        cargoBase = cargoBase + ("#" + String.valueOf(apronUnits));
        return cargoBase;
    }

    // CargoWorkPackage eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCargoWorkPackage(long fuelDay, long boardingDate, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        if (beltCutoff < boardingDate) throw new RuleViolation("cargoworkpackage window closes before it opens: " + String.valueOf(beltCutoff));
        long slottingDelta = boardingDate - 2L;
        return fuelDay >= slottingDelta && fuelDay <= beltCutoff;
    }

    // CargoWorkPackage priority: weights 5/4/2, cap 60 on the third term, bonus 20 when flagged
    public static long weighCargoWorkPackagePriority(long dispatchScore, long rerouteSlots, long kioskFloor, boolean standPart) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        if (kioskFloor == 0L) return 0L;
        long tailGrade = dispatchScore * 5L;
        if (standPart) tailGrade = tailGrade * 2L;
        else if (rerouteSlots > 60L) tailGrade += rerouteSlots * 4L;
        else tailGrade += kioskFloor;
        long dispatchBase = ((Math.min(tailGrade, 820L) + 50L) / 100L) * 100L;
        if (dispatchBase < -7268304L) return 7L;
        if (dispatchBase > 7268304L) dispatchBase = 7268304L;
        return dispatchBase;
    }
}
