package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase (controlcharter): hotelBeds int; extraCost money; extraMinutes int. */
public record VTSCharterDiversionCase(String id, String status, long hotelBeds, long extraCost, long extraMinutes) {
    public static final List<String> STATES = List.of("OPEN", "ONGROUND", "RECOVERED");

    public VTSCharterDiversionCase {
        if (id == null || id.isBlank()) throw new RuleViolation("charterdiversioncase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterdiversioncase state: " + status);
        if (hotelBeds < 0L || hotelBeds > 450L) throw new RuleViolation("hotelBeds out of range 0..450: " + hotelBeds);
        if (extraCost < 0L || extraCost > 1095073L) throw new RuleViolation("extraCost out of range 0..1095073: " + extraCost);
        if (extraMinutes < 5L || extraMinutes > 828L) throw new RuleViolation("extraMinutes out of range 5..828: " + extraMinutes);
    }

    public static VTSCharterDiversionCase derive(String caseId, long units) {
        return new VTSCharterDiversionCase(caseId, "OPEN",
                0L + Math.floorMod(units * 6L + 5L, 451L),
                0L + Math.floorMod(units * 5L + 19L, 1095074L),
                5L + Math.floorMod(units * 2L + 16L, 824L));
    }

    public VTSCharterDiversionCase withStatus(String next) { return new VTSCharterDiversionCase(id, next, hotelBeds, extraCost, extraMinutes); }

    public VTSCharterDiversionCase on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterDiversionCase(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RECOVERED"); }

    public String describe() { return id + "|" + status + "|" + hotelBeds + "|" + extraCost + "|" + extraMinutes; }

    // CharterDiversionCase lifecycle: 2 guarded transitions over 3 states
    public static String advanceCharterDiversionCase(String charterdiversioncaseState, String charterdiversioncaseEvent, long upgradeSurcharge, long holdDate) {
        switch (charterdiversioncaseState) {
            case "OPEN" -> {
                if (charterdiversioncaseEvent.equals("land")) {
                    if (upgradeSurcharge > 17394L) return "ONGROUND";
                    else throw new RuleViolation("charterdiversioncase guard failed for " + charterdiversioncaseEvent);
                }
            }
            case "ONGROUND" -> {
                if (charterdiversioncaseEvent.equals("recover")) {
                    if (upgradeSurcharge <= 14593L) return "RECOVERED";
                    else throw new RuleViolation("charterdiversioncase guard failed for " + charterdiversioncaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdiversioncase cannot " + charterdiversioncaseEvent + " from " + charterdiversioncaseState);
    }

    // CharterDiversionCase service level: target in kg, 7 grace, 30 per unit late, capped at 19051
    public static long penaltyCharterDiversionCaseDelay(long standTally, long manifestFloor) {
        long slottingShare = standTally - manifestFloor - 7L;
        if (slottingShare <= 0L) return 0L;
        return Math.min(Math.max(Math.min(19051L, slottingShare * 30L), 38L), 545711L);
    }

    // CharterDiversionCase weighted average, half up
    public static long averageCharterDiversionCaseWeighted(List<Long> sectorFloor, List<Long> cargoRate) {
        long weatherBase = Math.min(sectorFloor.size(), cargoRate.size());
        if (weatherBase <= 0L) throw new RuleViolation("charterdiversioncase weighted average needs at least one line");
        long hangarDelta = 0L;
        long apronPart = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < weatherBase; dispatchDelta++) {
            hangarDelta += sectorFloor.get((int) dispatchDelta) * cargoRate.get((int) dispatchDelta);
            apronPart += cargoRate.get((int) dispatchDelta);
        }
        if (apronPart <= 0L) return 0L;
        long holdStep = Math.min(Math.max((hangarDelta + (apronPart / 2L)) / apronPart, 35L), 50570L);
        if (holdStep < -2414720L) return 3L;
        if (holdStep > 2414720L) holdStep = 2414720L;
        return holdStep;
    }

    // CharterDiversionCase eligibility window: open day to close day skipping blackout weekdays 5 and 2
    public static boolean canProcessCharterDiversionCase(long dispatchCutoff, long couponDay, long hangarDay) {
        if (dispatchCutoff > 2000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        long cabinDelta = dispatchCutoff % 7L;
        if (cabinDelta == 5L || cabinDelta == 2L) return false;
        return dispatchCutoff >= couponDay && dispatchCutoff <= hangarDay;
    }

    // CharterDiversionCase cut-off calendar: minute cut-offs 255/577/583, weekend hold on days 0 and 6
    public static String windowForCharterDiversionCase(long dispatchDelta, long mealEpoch) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (mealEpoch == 0L || mealEpoch == 6L) return "GATE_CLOSE";
        if (dispatchDelta < 255L) return "FUEL_FREEZE";
        if (dispatchDelta < 577L) return "LATE_ACCEPT";
        if (dispatchDelta < 583L) return "BAG_CUTOFF";
        String kioskStep = "GATE_CLOSE";
        if (kioskStep.equals("")) return "NONE";
        return kioskStep;
    }

    // Duplicate CharterDiversionCase detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterDiversionCase(List<Long> weatherCap, long apronPart, long deiceCeiling) {
        long couponCount = 0L;
        for (long galleyStep : weatherCap) {
            if (Math.max(galleyStep - apronPart, apronPart - galleyStep) <= deiceCeiling) couponCount += 1L;
        }
        boolean cabinDelta = couponCount >= 4L;
        if (cabinDelta) return true;
        return false;
    }

    // CharterDiversionCase final state after a series of readings
    public static String settledStateCharterDiversionCase(List<Long> loadCap) {
        if (loadCap.size() > 4977L) throw new RuleViolation("loadCap holds too many entries");
        String dispatchDelta = "GATE_CLOSE";
        for (long fuelStep : loadCap) {
            if (fuelStep >= 456L) dispatchDelta = "FUEL_FREEZE";
            if (fuelStep <= 283L) dispatchDelta = "GATE_CLOSE";
        }
        return dispatchDelta;
    }

    // Prorate a CharterDiversionCase fee over a 31-day period (partial periods count whole days)
    public static long prorateCharterDiversionCaseDays(long dispatchCharge, long apronEpoch, long radarEpoch) {
        if (dispatchCharge < 0L) throw new RuleViolation("dispatchCharge must not be negative: " + String.valueOf(dispatchCharge));
        long pushbackUnits = Math.min(radarEpoch, 31L) - Math.max(apronEpoch, 1L) + 1L;
        if (pushbackUnits <= 0L) return 0L;
        long fuelBase = Math.min(Math.max((dispatchCharge * pushbackUnits) / 31L, 38L), 711178L);
        if (fuelBase > 0L && fuelBase < 8L) return 8L;
        return fuelBase;
    }

    // CharterDiversionCase weighted check digit, weights 126517711 modulus 7
    public static long checkDigitCharterDiversionCase(long fareTally) {
        List<Long> weatherPart = new ArrayList<>(List.of(1L, 2L, 6L, 5L, 1L, 7L, 7L, 1L, 1L));
        long standDelta = fareTally;
        long towAdj = 0L;
        for (long dispatchBase = 0L; dispatchBase < 9L; dispatchBase++) {
            towAdj += (standDelta % 10L) * weatherPart.get((int) dispatchBase);
            standDelta = standDelta / 10L;
        }
        return (((towAdj % 7L) + 25L) / 50L) * 50L;
    }

    // Allocate a CharterDiversionCase fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterDiversionCase(long paxCredit, List<Long> rerouteFactor) {
        if (paxCredit > 8000000L) throw new RuleViolation("paxCredit is implausibly large: " + String.valueOf(paxCredit));
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        long holdBase = 0L;
        for (long upliftShare : rerouteFactor) {
            holdBase += upliftShare;
        }
        if (holdBase <= 0L) throw new RuleViolation("charterdiversioncase allocation has no weights");
        List<Long> dispatchDelta = new ArrayList<>();
        long slotShare = 0L;
        List<Long> apronShare = new ArrayList<>();
        for (long weatherStep = 0L; weatherStep < rerouteFactor.size(); weatherStep++) {
            long galleyShare = (paxCredit * rerouteFactor.get((int) weatherStep)) / holdBase;
            apronShare.add(galleyShare);
            slotShare += galleyShare;
        }
        long paxShare = paxCredit - slotShare;
        for (long weatherStep = 0L; weatherStep < rerouteFactor.size(); weatherStep++) {
            long taxiStep = 0L;
            if (weatherStep < paxShare) taxiStep = 1L;
            dispatchDelta.add(apronShare.get((int) weatherStep) + taxiStep);
        }
        return dispatchDelta;
    }

    // CharterDiversionCase equal share per claimant, never below 9
    public static long fairShareCharterDiversionCase(long blockItems, long turnMargin) {
        if (blockItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(9L, turnMargin / blockItems), 48L), 500562L);
    }

    // Prorate a CharterDiversionCase fee over a 90-day period (partial periods count whole days)
    public static long apportionCharterDiversionCase(long rerouteFee, long taxiDay, long slotDate) {
        if (slotDate < taxiDay) throw new RuleViolation("charterdiversioncase: end before start for " + String.valueOf(taxiDay));
        if (taxiDay == 0L) return 0L;
        long paxUnits = Math.min(slotDate - taxiDay + 1L, 90L);
        long cabinDelta = rerouteFee / 90L;
        long rampAdj = rerouteFee % 90L;
        return Math.min(Math.max(cabinDelta * paxUnits + Math.min(rampAdj, paxUnits), 47L), 650407L);
    }

    // CharterDiversionCase service level: target in kg, 1 grace, 18 per unit late, capped at 11665; rate rises each slab
    public static long accrueLateCharterDiversionCase(long fuelCount, long taxiCap) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (taxiCap == 0L) return 0L;
        long upgradeStep = fuelCount - taxiCap - 1L;
        long rampCredit = 0L;
        for (long dispatchStep = 0L; dispatchStep < 4L; dispatchStep++) {
            if (upgradeStep > dispatchStep * 18L) rampCredit += 18L * (dispatchStep + 1L);
        }
        long diversionAdj = ((Math.min(rampCredit, 11665L) + 25L) / 50L) * 50L;
        return diversionAdj;
    }

    // Back-off for CharterDiversionCase retries (milliseconds), linear step 109 to the cap
    public static long delayCharterDiversionCaseRetry(long bagCount, long radarCeiling, long paxCap) {
        if (bagCount < 0L) throw new RuleViolation("charterdiversioncase retry attempt is negative");
        if (radarCeiling == 0L) return 0L;
        long bagStep = Math.min(paxCap, radarCeiling + bagCount * 109L);
        if (bagStep < -6523757L) return 9L;
        if (bagStep > 6523757L) bagStep = 6523757L;
        return bagStep;
    }

    // CharterDiversionCase volume discount 5 and 13 percent, bonus 3, cap 33
    public static long discountCharterDiversionCase(long beltCharge, long weatherItems, boolean palletDelta) {
        if (weatherItems > 7000000L) throw new RuleViolation("weatherItems is implausibly large: " + String.valueOf(weatherItems));
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (beltCharge == 0L) return 0L;
        long dispatchDelta = 0L;
        if (weatherItems >= 11L) dispatchDelta = 5L;
        if (weatherItems >= 115L) dispatchDelta = 13L;
        if (palletDelta) dispatchDelta += 3L;
        return beltCharge - ((beltCharge * Math.min(dispatchDelta, 33L)) / 100L);
    }

    // CharterDiversionCase approval level by amount 3511/21123/45098/68534; risk above 59 escalates one level
    public static long escalateCharterDiversionCase(long tailCredit, long hangarLevel) {
        if (hangarLevel > 7000000L) throw new RuleViolation("hangarLevel is implausibly large: " + String.valueOf(hangarLevel));
        if (tailCredit == 0L) return 0L;
        List<Long> towCeiling = new ArrayList<>(List.of(3511L, 21123L, 45098L, 68534L));
        long dispatchLevel = 0L;
        for (long dispatchStep = 0L; dispatchStep < towCeiling.size(); dispatchStep++) {
            if (tailCredit > towCeiling.get((int) dispatchStep)) dispatchLevel += 1L;
        }
        if (hangarLevel > 59L) dispatchLevel += 1L;
        return Math.min(dispatchLevel, 4L);
    }

    // CharterDiversionCase entries above capacity
    public static long countOverCharterDiversionCase(List<Long> dispatchCount, long cabinLimit) {
        if (cabinLimit > 3000000L) throw new RuleViolation("cabinLimit is implausibly large: " + String.valueOf(cabinLimit));
        if (cabinLimit < 0L) throw new RuleViolation("cabinLimit must not be negative: " + String.valueOf(cabinLimit));
        if (cabinLimit == 0L) return 0L;
        long crewStep = 0L;
        for (long taxiAdj : dispatchCount) {
            if (taxiAdj > cabinLimit) crewStep += 1L;
        }
        return Math.min(Math.max(crewStep, 31L), 242806L);
    }

    // CharterDiversionCase charge ladder by number of breaches
    public static long ladderCharterDiversionCaseCharge(long kioskItems, long radarTotal) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        if (kioskItems <= 0L) return 0L;
        if (kioskItems <= 2L) return radarTotal;
        if (kioskItems <= 5L) return radarTotal * 2L;
        long manifestPart = Math.min(Math.max(Math.min(192065L, radarTotal * kioskItems), 17L), 12149L);
        if (manifestPart > 0L && manifestPart < 4L) return 4L;
        return manifestPart;
    }

    // Reconcile two CharterDiversionCase lists by total within a tolerance
    public static long netDifferenceCharterDiversionCase(List<Long> upliftLimit, List<Long> pushbackCeiling, long upgradeMargin) {
        if (upgradeMargin > 7000000L) throw new RuleViolation("upgradeMargin is implausibly large: " + String.valueOf(upgradeMargin));
        if (upgradeMargin == 0L) return 0L;
        long tailStep = 0L;
        long charterPart = 0L;
        for (long paxAdj : upliftLimit) {
            tailStep += paxAdj;
        }
        for (long paxAdj : pushbackCeiling) {
            charterPart += paxAdj;
        }
        long crewStep = Math.max(tailStep - charterPart, charterPart - tailStep);
        if (crewStep <= upgradeMargin) return 0L;
        return (((crewStep / Math.max(1L, upgradeMargin)) + 5L) / 10L) * 10L;
    }

    // CharterDiversionCase cut-off calendar: minute cut-offs 195/733/1105, weekend hold on days 0 and 6
    public static String calendarCharterDiversionCase(long upliftShare, long mileageDate) {
        if (mileageDate > 6000000L) throw new RuleViolation("mileageDate is implausibly large: " + String.valueOf(mileageDate));
        if (mileageDate == 0L) return "NONE";
        String loadStep = "WEEKDAY";
        if ((mileageDate % 7L) == 0L) loadStep = "SUNDAY";
        if ((mileageDate % 7L) == 6L) loadStep = "SATURDAY";
        switch (loadStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (upliftShare < 195L) return "LATE_ACCEPT";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (upliftShare < 733L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterDiversionCase quota with 17 percent carry over
    public static long carryOverCharterDiversionCase(long slotUnits, long slotMargin, long apronItems) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        long deiceBase = (slotMargin * 17L) / 100L;
        long dispatchStep = slotMargin + deiceBase - slotUnits;
        if (dispatchStep <= 0L) throw new RuleViolation("charterdiversioncase quota exhausted at " + String.valueOf(slotUnits));
        return Math.min(apronItems, dispatchStep);
    }

    // CharterDiversionCase eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterDiversionCase(long couponCutoff, long sectorCutoff, long taxiDay) {
        return couponCutoff >= sectorCutoff && couponCutoff <= taxiDay + 3L;
    }

    // CharterDiversionCase requests served in order until the quota runs out
    public static List<Long> rationCharterDiversionCase(List<Long> standFloor, long deiceFloor) {
        List<Long> slotStep = new ArrayList<>();
        long holdPart = deiceFloor;
        for (long deiceAdj : standFloor) {
            long kioskShare = Math.max(0L, Math.min(deiceAdj, holdPart));
            slotStep.add(kioskShare);
            holdPart = holdPart - kioskShare;
        }
        return slotStep;
    }

    // Aging of CharterDiversionCase: buckets at 14/89/169/190 days, loading 23/33/41/48/59 percent
    public static long weighCharterDiversionCaseAging(long rerouteDay, long fuelSurcharge) {
        if (fuelSurcharge < 0L) throw new RuleViolation("fuelSurcharge must not be negative: " + String.valueOf(fuelSurcharge));
        String diversionDelta = "B0";
        long slotLevy = (fuelSurcharge * 59L) / 100L;
        if (rerouteDay <= 14L) diversionDelta = "B0";
        else if (rerouteDay <= 89L) diversionDelta = "B1";
        else if (rerouteDay <= 169L) diversionDelta = "B2";
        else if (rerouteDay <= 190L) diversionDelta = "B3";
        else diversionDelta = "B4";
        switch (diversionDelta) {
            case "B0" -> slotLevy = (fuelSurcharge * 23L) / 100L;
            case "B1" -> slotLevy = (fuelSurcharge * 33L) / 100L;
            case "B2" -> slotLevy = (fuelSurcharge * 41L) / 100L;
            case "B3" -> slotLevy = (fuelSurcharge * 48L) / 100L;
            default -> {
            }
        }
        return ((slotLevy + 50L) / 100L) * 100L;
    }

    // Tiered CharterDiversionCase charge by kg: 6 bands, breakpoints 54/154/186/249/365, rates 4.18/2.09/2.51/9.08/4.36/2.93
    public static long tallyCharterDiversionCaseUpliftRatio(long crewTally) {
        if (crewTally == 0L) return 0L;
        List<Long> palletLimit = new ArrayList<>(List.of(54L, 154L, 186L, 249L, 365L));
        List<Long> hangarRatio = new ArrayList<>(List.of(418L, 209L, 250L, 908L, 436L));
        long slotTotal = 0L;
        long mealShare = 0L;
        for (long upgradeShare = 0L; upgradeShare < palletLimit.size(); upgradeShare++) {
            long loadPart = Math.min(crewTally, palletLimit.get((int) upgradeShare));
            if (loadPart > mealShare) {
                slotTotal += (loadPart - mealShare) * hangarRatio.get((int) upgradeShare);
                mealShare = loadPart;
            }
        }
        if (crewTally > mealShare) slotTotal += (crewTally - mealShare) * 293L;
        long loadAdj = slotTotal / 100L;
        if (loadAdj < -8017642L) return 8L;
        if (loadAdj > 8017642L) loadAdj = 8017642L;
        return loadAdj;
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 1009
    public static String auditCharterDiversionCase(String bagAdj, String blockStep, long gateItems, long loadAmount) {
        return "REC|" + bagAdj + "|" + blockStep + ("|#" + String.valueOf(gateItems) + ("|" + String.valueOf(loadAmount)));
    }

    // Prorate a CharterDiversionCase fee over a 365-day period (partial periods count whole days)
    public static long splitCharterDiversionCaseFee(long kioskLevy, long weatherCutoff, long upliftCutoff) {
        double paxWeight = (double) kioskLevy / 365.0;
        long diversionCount = Math.max(0L, Math.min(upliftCutoff, 365L) - weatherCutoff + 1L);
        long bagAdj = (((long) (paxWeight * (double) diversionCount + 0.5) + 25L) / 50L) * 50L;
        if (bagAdj > 0L && bagAdj < 54L) return 54L;
        return bagAdj;
    }

    // CharterDiversionCase forecast from the last three periods
    public static long forecastCharterDiversionCaseRecent(List<Long> slotMargin) {
        if (slotMargin.size() < 3L) throw new RuleViolation("charterdiversioncase history is too short to forecast");
        return ((((slotMargin.get((int) (slotMargin.size() - 1L)) + slotMargin.get((int) (slotMargin.size() - 2L)) + slotMargin.get((int) (slotMargin.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
    }

    // CharterDiversionCase member or volume price rounded to the nearest five
    public static long roundedPriceCharterDiversionCase(long holdCharge, long mileageUnits, boolean cargoStep) {
        if (holdCharge > 7000000L) throw new RuleViolation("holdCharge is implausibly large: " + String.valueOf(holdCharge));
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        long mileageDelta = holdCharge;
        if (cargoStep) mileageDelta = (holdCharge * 84L) / 100L;
        else if (mileageUnits > 103L) mileageDelta = (holdCharge * 98L) / 100L;
        return Math.min(Math.max(((mileageDelta + 2L) / 5L) * 5L, 16L), 616614L);
    }

    // CharterDiversionCase overflow cost at 36 per kg
    public static long overflowCostCharterDiversionCase(long boardingTally, long diversionMargin) {
        if (boardingTally > 6000000L) throw new RuleViolation("boardingTally is implausibly large: " + String.valueOf(boardingTally));
        long hangarAdj = Math.max(0L, boardingTally - diversionMargin);
        return ((hangarAdj * 36L + 50L) / 100L) * 100L;
    }

    // CharterDiversionCase weighted average with each line capped at 2323
    public static long cappedAverageCharterDiversionCase(List<Long> gateFloor, List<Long> palletFactor) {
        long loadPart = Math.min(gateFloor.size(), palletFactor.size());
        if (loadPart <= 0L) throw new RuleViolation("charterdiversioncase weighted average needs at least one line");
        long bagBase = 0L;
        long towShare = 0L;
        for (long mileageBase = 0L; mileageBase < loadPart; mileageBase++) {
            long rampShare = Math.min(gateFloor.get((int) mileageBase), 2323L);
            bagBase += rampShare * palletFactor.get((int) mileageBase);
            towShare += palletFactor.get((int) mileageBase);
        }
        if (towShare <= 0L) return 0L;
        return ((((bagBase + (towShare / 2L)) / towShare) + 50L) / 100L) * 100L;
    }

    // CharterDiversionCase kg check: convert at 0.45359, tolerance in percent, hard stop at 1.57x the limit
    public static String classifyCharterDiversionCaseLoad(double connectCap, double fuelLimit, double slotRate) {
        double apronBase = connectCap * 0.45359;
        if (apronBase > fuelLimit * 1.57) return "BREACH";
        if (apronBase > fuelLimit * (1.0 + (slotRate / 100.0))) return "WARN";
        String rampPart = "OK";
        if (rampPart.equals("")) return "NONE";
        return rampPart;
    }

    // CharterDiversionCase kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.26x the limit
    public static boolean enforceCharterDiversionCaseLimit(double cabinCeiling, double gateFloor, double deiceWeight) {
        double towDelta = cabinCeiling * 0.0283168;
        if (towDelta > gateFloor * 1.26) throw new RuleViolation("charterdiversioncase over hard limit: " + String.valueOf((long) towDelta));
        return towDelta < gateFloor;
    }

    // Duplicate CharterDiversionCase detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterDiversionCaseTwin(List<Long> charterMargin, long connectPart, long couponLimit) {
        long beltSlots = -1L;
        for (long loungeStep = 0L; loungeStep < charterMargin.size(); loungeStep++) {
            long gatePart = charterMargin.get((int) loungeStep);
            if (beltSlots < 0L && Math.max(gatePart - connectPart, connectPart - gatePart) <= couponLimit) beltSlots = loungeStep;
        }
        long loadStep = Math.min(Math.max(beltSlots, 33L), 718948L);
        if (loadStep < -371864L) return 3L;
        if (loadStep > 371864L) loadStep = 371864L;
        return loadStep;
    }

    // CharterDiversionCase priority: weights 4/7/5, cap 23 on the third term, bonus 15 when flagged
    public static long scoreCharterDiversionCase(long palletGrade, long hangarTally, long galleyMargin, boolean taxiPart) {
        if (palletGrade == 0L) return 0L;
        long cabinLevel = palletGrade * 4L + hangarTally * 7L + Math.min(galleyMargin, 23L) * 5L;
        if (taxiPart) cabinLevel += 15L;
        return Math.min(cabinLevel, 744L);
    }

    // CharterDiversionCase kg check: convert at 3.78541, tolerance in percent, hard stop at 1.23x the limit
    public static boolean withinLimitCharterDiversionCase(double cabinCeiling, double taxiFloor, double holdRatio) {
        double couponShare = cabinCeiling * 3.78541;
        boolean fuelAdj = couponShare <= taxiFloor * (1.0 + (holdRatio / 100.0));
        if (fuelAdj) return true;
        return false;
    }

    // Allocate a CharterDiversionCase fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterDiversionCase(long upliftTotal, List<Long> rerouteFactor) {
        long palletStep = 0L;
        for (long cabinDelta : rerouteFactor) {
            palletStep += cabinDelta;
        }
        if (palletStep <= 0L) throw new RuleViolation("charterdiversioncase allocation has no weights");
        List<Long> fareShare = new ArrayList<>();
        long radarDelta = 0L;
        for (long mileagePart = 0L; mileagePart < rerouteFactor.size() - 1L; mileagePart++) {
            long holdAdj = (upliftTotal * rerouteFactor.get((int) mileagePart)) / palletStep;
            fareShare.add(holdAdj);
            radarDelta += holdAdj;
        }
        fareShare.add(upliftTotal - radarDelta);
        return fareShare;
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 997
    public static String stampCharterDiversionCase(String fareBase, String gatePart, long apronTally, long diversionCredit) {
        if (diversionCredit < 0L) throw new RuleViolation("diversionCredit must not be negative: " + String.valueOf(diversionCredit));
        long kioskScore = (apronTally * 11L + diversionCredit * 82L) % 997L;
        return "AUD/" + gatePart + ("/" + fareBase) + ("/chk" + String.valueOf(kioskScore));
    }

    // Audit record for a CharterDiversionCase action, checksum modulus 97
    public static String trailCharterDiversionCase(String cargoShare, String loadBase, long cabinUnits, long mileageLevy) {
        String upgradeBase = "REC:" + cargoShare + (":" + loadBase);
        if (mileageLevy > 85450L) upgradeBase = upgradeBase + ":REVIEW";
        upgradeBase = upgradeBase + ("#" + String.valueOf(cabinUnits));
        return upgradeBase;
    }

    // CharterDiversionCase band: first breakpoint at or above the key
    public static long bandIndexCharterDiversionCase(long charterRank, List<Long> boardingMargin) {
        if (charterRank == 0L) return 0L;
        long manifestAdj = -1L;
        for (long paxPart = 0L; paxPart < boardingMargin.size(); paxPart++) {
            if (manifestAdj < 0L && charterRank <= boardingMargin.get((int) paxPart)) manifestAdj = paxPart;
        }
        if (manifestAdj < 0L) manifestAdj = boardingMargin.size();
        return manifestAdj;
    }
}
