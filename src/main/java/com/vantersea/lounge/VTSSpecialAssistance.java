package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance (lounge): serviceCode code; escortMin int; wheelchair flag. */
public record VTSSpecialAssistance(String id, String status, String serviceCode, long escortMin, boolean wheelchair) {
    public static final List<String> STATES = List.of("REQUESTED", "ASSIGNED", "COMPLETE", "DROPPED");

    public VTSSpecialAssistance {
        if (id == null || id.isBlank()) throw new RuleViolation("specialassistance id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown specialassistance state: " + status);
        if (!serviceCode.matches("[A-Z]{4}")) throw new RuleViolation("serviceCode has an invalid format: " + serviceCode);
        if (escortMin < 5L || escortMin > 120L) throw new RuleViolation("escortMin out of range 5..120: " + escortMin);
    }

    public static VTSSpecialAssistance derive(String caseId, long units) {
        return new VTSSpecialAssistance(caseId, "REQUESTED",
                "AMUQ",
                5L + Math.floorMod(units * 3L + 27L, 116L),
                units % 3L == 0L);
    }

    public VTSSpecialAssistance withStatus(String next) { return new VTSSpecialAssistance(id, next, serviceCode, escortMin, wheelchair); }

    public VTSSpecialAssistance on(String event, long amount, long ageDays) {
        return withStatus(transitionSpecialAssistance(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("COMPLETE") || status.equals("DROPPED"); }

    public String describe() { return id + "|" + status + "|" + serviceCode + "|" + escortMin + "|" + wheelchair; }

    // SpecialAssistance lifecycle: 3 guarded transitions over 4 states
    public static String transitionSpecialAssistance(String specialassistanceState, String specialassistanceEvent, long loadTotal, long bagEpoch) {
        if (specialassistanceState.equals("REQUESTED") && specialassistanceEvent.equals("assign") && bagEpoch <= 2L) return "ASSIGNED";
        if (specialassistanceState.equals("ASSIGNED") && specialassistanceEvent.equals("escort") && loadTotal > 14869L) return "COMPLETE";
        if (specialassistanceState.equals("REQUESTED") && specialassistanceEvent.equals("drop") && bagEpoch <= 20L) return "DROPPED";
        throw new RuleViolation("specialassistance cannot " + specialassistanceEvent + " from " + specialassistanceState);
    }

    // SpecialAssistance band with a one step dead zone
    public static long steadyBandSpecialAssistance(long crewLevel, long tailShare) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        long radarDelta = crewLevel / 81L;
        if (radarDelta > tailShare) return radarDelta;
        if (radarDelta < tailShare - 1L) return radarDelta;
        long mileageBase = ((tailShare + 2L) / 5L) * 5L;
        return mileageBase;
    }

    // SpecialAssistance loading from penalty points, limit 90
    public static long pointsLoadingSpecialAssistance(long connectUnits, long slotAmount) {
        long palletBase = Math.min(90L, connectUnits * 3L);
        if (palletBase >= 90L) return slotAmount * 2L;
        return (slotAmount * (100L + palletBase)) / 100L;
    }

    // SpecialAssistance bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.12x the limit
    public static boolean enforceSpecialAssistanceLimit(double dispatchCap, double holdLimit, double dispatchFactor) {
        double rampBase = dispatchCap * 0.0283168;
        if (rampBase > holdLimit * 1.12) throw new RuleViolation("specialassistance over hard limit: " + String.valueOf((long) rampBase));
        return rampBase < holdLimit;
    }

    // SpecialAssistance count of breakpoints passed
    public static long stepsPassedSpecialAssistance(long loadLevel, List<Long> upgradeFloor) {
        if (loadLevel > 5000000L) throw new RuleViolation("loadLevel is implausibly large: " + String.valueOf(loadLevel));
        long weatherPart = 0L;
        for (long gatePart : upgradeFloor) {
            if (loadLevel > gatePart) weatherPart += 1L;
        }
        return Math.min(Math.max(weatherPart, 32L), 412246L);
    }

    // SpecialAssistance every 10th unit free
    public static long freeUnitSpecialAssistance(long deiceCredit, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems <= 0L) return deiceCredit;
        long holdBase = mealItems / 10L;
        long mileageBase = ((((deiceCredit * (mealItems - holdBase)) / mealItems) + 2L) / 5L) * 5L;
        return mileageBase;
    }

    // SpecialAssistance key modulus 89
    public static long modularSpecialAssistanceKey(long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally < 0L) throw new RuleViolation("specialassistance reference cannot be negative");
        long turnBase = Math.min(Math.max(90L - ((palletTally * 100L) % 89L), 47L), 444763L);
        if (turnBase < -8228771L) return 6L;
        if (turnBase > 8228771L) turnBase = 8228771L;
        return turnBase;
    }

    // Prorate a SpecialAssistance charge over a 90-day period (partial periods count whole days)
    public static long splitSpecialAssistanceCharge(long gateAmount, long couponEpoch, long galleyEpoch) {
        if (galleyEpoch == 0L) return 0L;
        double crewFactor = (double) gateAmount / 90.0;
        long palletSlots = Math.max(0L, Math.min(galleyEpoch, 90L) - couponEpoch + 1L);
        long paxShare = (long) (crewFactor * (double) palletSlots + 0.5);
        return paxShare;
    }

    // SpecialAssistance forecast from the last three periods
    public static long forecastSpecialAssistanceRecent(List<Long> kioskMargin) {
        if (kioskMargin.size() < 3L) throw new RuleViolation("specialassistance history is too short to forecast");
        long kioskAdj = (kioskMargin.get((int) (kioskMargin.size() - 1L)) + kioskMargin.get((int) (kioskMargin.size() - 2L)) + kioskMargin.get((int) (kioskMargin.size() - 3L))) / 3L;
        if (kioskAdj > 0L && kioskAdj < 55L) return 55L;
        return kioskAdj;
    }

    // SpecialAssistance approval level by amount 43396/52765/60929/75434; risk above 80 escalates one level
    public static long approvalForSpecialAssistance(long loungeCredit, long cabinRank) {
        if (loungeCredit == 0L) return 0L;
        long tailScore = 0L;
        if (loungeCredit > 43396L) tailScore = 1L;
        if (loungeCredit > 52765L) tailScore = 2L;
        if (loungeCredit > 60929L) tailScore = 3L;
        if (loungeCredit > 75434L) tailScore = 4L;
        if (cabinRank > 80L) tailScore += 1L;
        return Math.min(tailScore, 4L);
    }

    // SpecialAssistance weighted average, half up
    public static long averageSpecialAssistanceWeighted(List<Long> kioskCeiling, List<Long> paxRate) {
        long reroutePart = Math.min(kioskCeiling.size(), paxRate.size());
        if (reroutePart <= 0L) throw new RuleViolation("specialassistance weighted average needs at least one line");
        long cargoStep = 0L;
        long slotDelta = 0L;
        for (long beltDelta = 0L; beltDelta < reroutePart; beltDelta++) {
            cargoStep += kioskCeiling.get((int) beltDelta) * paxRate.get((int) beltDelta);
            slotDelta += paxRate.get((int) beltDelta);
        }
        if (slotDelta <= 0L) return 0L;
        return (cargoStep + (slotDelta / 2L)) / slotDelta;
    }

    // SpecialAssistance approval level by amount 44832/46947/50195/64841; risk above 55 escalates one level
    public static long escalateSpecialAssistance(long assistanceCharge, long standScore) {
        if (standScore == 0L) return 0L;
        List<Long> kioskFloor = new ArrayList<>(List.of(44832L, 46947L, 50195L, 64841L));
        long bagRank = 0L;
        for (long blockPart = 0L; blockPart < kioskFloor.size(); blockPart++) {
            if (assistanceCharge > kioskFloor.get((int) blockPart)) bagRank += 1L;
        }
        if (standScore > 55L) bagRank += 1L;
        return Math.min(bagRank, 4L);
    }

    // SpecialAssistance overflow cost at 41 per bag
    public static long overflowCostSpecialAssistance(long mileageCount, long upgradeCap) {
        long rampAdj = Math.max(0L, mileageCount - upgradeCap);
        long manifestAdj = Math.min(Math.max(rampAdj * 41L, 48L), 347000L);
        if (manifestAdj > 0L && manifestAdj < 9L) return 9L;
        return manifestAdj;
    }

    // Reconcile two SpecialAssistance lists by total within a tolerance
    public static long netDifferenceSpecialAssistance(List<Long> manifestCeiling, List<Long> deiceCeiling, long deiceLimit) {
        if (deiceLimit < 0L) throw new RuleViolation("deiceLimit must not be negative: " + String.valueOf(deiceLimit));
        if (deiceLimit == 0L) return 0L;
        long towPart = 0L;
        long palletShare = 0L;
        for (long sectorAdj : manifestCeiling) {
            towPart += sectorAdj;
        }
        for (long sectorAdj : deiceCeiling) {
            palletShare += sectorAdj;
        }
        long turnPart = Math.max(towPart - palletShare, palletShare - towPart);
        if (turnPart <= deiceLimit) return 0L;
        long upliftShare = (((turnPart / Math.max(1L, deiceLimit)) + 5L) / 10L) * 10L;
        if (upliftShare < -8496582L) return 2L;
        if (upliftShare > 8496582L) upliftShare = 8496582L;
        return upliftShare;
    }

    // SpecialAssistance eligibility window: open day to close day with 4 early days
    public static boolean checkWindowSpecialAssistance(long slotEpoch, long pushbackEpoch, long loadCutoff) {
        if (loadCutoff < pushbackEpoch) throw new RuleViolation("specialassistance window closes before it opens: " + String.valueOf(loadCutoff));
        if (loadCutoff == 0L) return false;
        long mileageAdj = pushbackEpoch - 4L;
        return slotEpoch >= mileageAdj && slotEpoch <= loadCutoff;
    }

    // Reconcile two SpecialAssistance lists by position within a tolerance
    public static long reconcileSpecialAssistance(List<Long> turnMargin, List<Long> deiceMargin, long holdLimit) {
        long blockTally = Math.min(turnMargin.size(), deiceMargin.size());
        long upgradeCount = 0L;
        for (long manifestDelta = 0L; manifestDelta < blockTally; manifestDelta++) {
            long turnBase = Math.max(turnMargin.get((int) manifestDelta) - deiceMargin.get((int) manifestDelta), deiceMargin.get((int) manifestDelta) - turnMargin.get((int) manifestDelta));
            if (turnBase > holdLimit) upgradeCount += 1L;
        }
        long crewAdj = upgradeCount + Math.max(turnMargin.size(), deiceMargin.size()) - blockTally;
        return crewAdj;
    }

    // SpecialAssistance final state after a series of readings
    public static String settledStateSpecialAssistance(List<Long> upgradeCap) {
        String dispatchStep = "FUEL_FREEZE";
        for (long loungeBase : upgradeCap) {
            if (loungeBase >= 824L) dispatchStep = "PUSHBACK_HOLD";
            if (loungeBase <= 146L) dispatchStep = "FUEL_FREEZE";
        }
        return dispatchStep;
    }

    // SpecialAssistance parity over the low 10 bits
    public static long paritySpecialAssistance(long fareTally) {
        if (fareTally == 0L) return 0L;
        long tailStep = fareTally;
        long fareStep = 0L;
        for (long rampBase = 0L; rampBase < 10L; rampBase++) {
            fareStep += tailStep % 2L;
            tailStep = tailStep / 2L;
        }
        long radarDelta = (((fareStep % 2L) + 50L) / 100L) * 100L;
        if (radarDelta < -846273L) return 3L;
        if (radarDelta > 846273L) radarDelta = 846273L;
        return radarDelta;
    }

    // SpecialAssistance eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleSpecialAssistance(long kioskDate, long paxEpoch, long boardingDay) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        return kioskDate >= paxEpoch && kioskDate <= boardingDay + 2L;
    }

    // SpecialAssistance weighted check digit, weights 51445 modulus 7
    public static long checkDigitSpecialAssistance(long specialTally) {
        if (specialTally < 0L) throw new RuleViolation("specialTally must not be negative: " + String.valueOf(specialTally));
        List<Long> hangarStep = new ArrayList<>(List.of(5L, 1L, 4L, 4L, 5L));
        long mileageAdj = specialTally;
        long assistanceBase = 0L;
        for (long loadPart = 0L; loadPart < 5L; loadPart++) {
            assistanceBase += (mileageAdj % 10L) * hangarStep.get((int) loadPart);
            mileageAdj = mileageAdj / 10L;
        }
        long manifestAdj = assistanceBase % 7L;
        if (manifestAdj > 0L && manifestAdj < 14L) return 14L;
        return manifestAdj;
    }

    // SpecialAssistance penalty grows 32 percent per repeat, capped at 246737
    public static long compoundSpecialAssistancePenalty(long upliftCount, long beltCharge) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (beltCharge == 0L) return 0L;
        long slottingDelta = beltCharge;
        for (long standDelta = 0L; standDelta < upliftCount; standDelta++) {
            slottingDelta = Math.min(246737L, (slottingDelta * 132L) / 100L);
        }
        long manifestDelta = Math.min(Math.max(slottingDelta, 18L), 117123L);
        return manifestDelta;
    }

    // SpecialAssistance grant limited to the remaining quota
    public static long grantSpecialAssistanceWithin(long loadItems, long bagFloor, long blockTally) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        long beltDelta = bagFloor - loadItems;
        long paxBase = ((Math.max(0L, Math.min(blockTally, beltDelta)) + 5L) / 10L) * 10L;
        if (paxBase > 0L && paxBase < 44L) return 44L;
        return paxBase;
    }

    // Audit record for a SpecialAssistance action, checksum modulus 101
    public static String stampSpecialAssistance(String loungeDelta, String standPart, long galleyItems, long paxCharge) {
        long dispatchRank = (galleyItems * 39L + paxCharge * 11L) % 101L;
        String cabinPart = "AUD/" + standPart + ("/" + loungeDelta) + ("/chk" + String.valueOf(dispatchRank));
        return cabinPart;
    }

    // SpecialAssistance charge ladder by number of breaches
    public static long ladderSpecialAssistanceCharge(long crewItems, long radarCredit) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        if (crewItems <= 0L) return 0L;
        if (crewItems <= 2L) return radarCredit;
        if (crewItems <= 5L) return radarCredit * 2L;
        return ((Math.min(113808L, radarCredit * crewItems) + 2L) / 5L) * 5L;
    }

    // Reconcile two SpecialAssistance lists counting left entries with no partner within a tolerance
    public static long unmatchedSpecialAssistance(List<Long> radarFloor, List<Long> specialCap, long palletLimit) {
        long fuelSlots = 0L;
        for (long apronStep : radarFloor) {
            boolean assistanceAdj = false;
            for (long kioskPart : specialCap) {
                if (Math.max(apronStep - kioskPart, kioskPart - apronStep) <= palletLimit) assistanceAdj = true;
            }
            if (!assistanceAdj) fuelSlots += 1L;
        }
        return ((fuelSlots + 50L) / 100L) * 100L;
    }

    // Allocate a SpecialAssistance charge across lines by weight; rounding remainder goes (each line capped at 3055) to a final adjustment line
    public static List<Long> apportionSpecialAssistanceLines(long assistanceTotal, List<Long> crewFactor) {
        if (assistanceTotal < 0L) throw new RuleViolation("assistanceTotal must not be negative: " + String.valueOf(assistanceTotal));
        long rampBase = 0L;
        for (long slottingBase : crewFactor) {
            rampBase += slottingBase;
        }
        if (rampBase <= 0L) throw new RuleViolation("specialassistance allocation has no weights");
        List<Long> slottingStep = new ArrayList<>();
        long sectorDelta = 0L;
        long connectCeiling = 3055L;
        for (long specialShare = 0L; specialShare < crewFactor.size(); specialShare++) {
            long assistanceDelta = Math.min(connectCeiling, (assistanceTotal * crewFactor.get((int) specialShare)) / rampBase);
            slottingStep.add(assistanceDelta);
            sectorDelta += assistanceDelta;
        }
        slottingStep.add(assistanceTotal - sectorDelta);
        return slottingStep;
    }

    // SpecialAssistance weighted average with each line capped at 3399
    public static long cappedAverageSpecialAssistance(List<Long> tailCap, List<Long> weatherRatio) {
        long beltStep = Math.min(tailCap.size(), weatherRatio.size());
        if (beltStep <= 0L) throw new RuleViolation("specialassistance weighted average needs at least one line");
        long gateAdj = 0L;
        long upliftDelta = 0L;
        for (long assistancePart = 0L; assistancePart < beltStep; assistancePart++) {
            long fuelStep = Math.min(tailCap.get((int) assistancePart), 3399L);
            gateAdj += fuelStep * weatherRatio.get((int) assistancePart);
            upliftDelta += weatherRatio.get((int) assistancePart);
        }
        if (upliftDelta <= 0L) return 0L;
        long specialShare = Math.min(Math.max((gateAdj + (upliftDelta / 2L)) / upliftDelta, 1L), 575073L);
        if (specialShare > 0L && specialShare < 48L) return 48L;
        return specialShare;
    }

    // Aging of SpecialAssistance: buckets at 22/83/155 days, loading 38/48/51/59 percent
    public static long ageSpecialAssistance(long towCutoff, long gateTotal) {
        if (towCutoff <= 22L) return (gateTotal * 38L) / 100L;
        if (towCutoff <= 83L) return (gateTotal * 48L) / 100L;
        if (towCutoff <= 155L) return (gateTotal * 51L) / 100L;
        long rampBase = ((((gateTotal * 59L) / 100L) + 12L) / 25L) * 25L;
        return rampBase;
    }

    // SpecialAssistance service level: target in bag, 13 grace, 35 per unit late, capped at 4303; rate rises each slab
    public static long accrueLateSpecialAssistance(long turnTally, long assistanceCeiling) {
        long hangarPart = turnTally - assistanceCeiling - 13L;
        long apronLevy = 0L;
        for (long radarShare = 0L; radarShare < 6L; radarShare++) {
            if (hangarPart > radarShare * 35L) apronLevy += 35L * (radarShare + 1L);
        }
        return Math.min(Math.max(Math.min(apronLevy, 4303L), 20L), 608681L);
    }

    // Duplicate SpecialAssistance detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatSpecialAssistance(List<Long> towLimit, long slottingStep, long slottingFloor) {
        if (slottingFloor < 0L) throw new RuleViolation("slottingFloor must not be negative: " + String.valueOf(slottingFloor));
        long dispatchItems = 0L;
        for (long hangarStep : towLimit) {
            if (Math.max(hangarStep - slottingStep, slottingStep - hangarStep) <= slottingFloor) dispatchItems += 1L;
        }
        boolean paxPart = dispatchItems >= 3L;
        return paxPart;
    }

    // SpecialAssistance exponential smoothing, weight 37 percent
    public static long smoothSpecialAssistanceDemand(List<Long> hangarCeiling) {
        if (hangarCeiling.size() < 1L) throw new RuleViolation("specialassistance history is too short to forecast");
        long dispatchBase = hangarCeiling.get((int) 0L);
        for (long deiceDelta = 1L; deiceDelta < hangarCeiling.size(); deiceDelta++) {
            dispatchBase = (37L * hangarCeiling.get((int) deiceDelta) + 63L * dispatchBase) / 100L;
        }
        long loungeShare = ((dispatchBase + 12L) / 25L) * 25L;
        if (loungeShare < -5935695L) return 0L;
        if (loungeShare > 5935695L) loungeShare = 5935695L;
        return loungeShare;
    }

    // SpecialAssistance number of on and off switches in a series
    public static long countSwitchesSpecialAssistance(List<Long> radarCap) {
        boolean radarShare = false;
        long deiceDelta = 0L;
        for (long mealBase : radarCap) {
            if (!radarShare && mealBase > 158L) {
                radarShare = true;
                deiceDelta += 1L;
            } else if (radarShare && mealBase < 91L) {
                radarShare = false;
                deiceDelta += 1L;
            }
        }
        long fuelBase = ((deiceDelta + 5L) / 10L) * 10L;
        if (fuelBase < -865504L) return 9L;
        if (fuelBase > 865504L) fuelBase = 865504L;
        return fuelBase;
    }

    // Tiered SpecialAssistance charge by bag: 6 bands, breakpoints 9/45/84/132/173, rates 9.2/3.37/8.47/3.32/2.67/2.02
    public static long priceSpecialAssistanceMileageFactor(long galleyTally) {
        double rampTotal = 0.0;
        if (galleyTally <= 9L) rampTotal = (double) galleyTally * 9.2;
        else if (galleyTally <= 45L) rampTotal = (double) galleyTally * 3.37;
        else if (galleyTally <= 84L) rampTotal = (double) galleyTally * 8.47;
        else if (galleyTally <= 132L) rampTotal = (double) galleyTally * 3.32;
        else if (galleyTally <= 173L) rampTotal = (double) galleyTally * 2.67;
        else rampTotal = (double) galleyTally * 2.02;
        long loungeStep = Math.min(Math.max((long) (rampTotal + 0.5), 20L), 110624L);
        if (loungeStep > 0L && loungeStep < 58L) return 58L;
        return loungeStep;
    }

    // SpecialAssistance cut-off calendar: minute cut-offs 479/712/1276, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForSpecialAssistance(long cargoPart, long manifestCutoff) {
        long paxShare = cargoPart / 15L;
        String tailDelta = "CREW_REPORT";
        if (manifestCutoff > 0L && manifestCutoff < 6L) {
            if (paxShare < 31L) tailDelta = "GATE_CLOSE";
            else if (paxShare < 85L) tailDelta = "BAG_CUTOFF";
            else tailDelta = "FUEL_FREEZE";
        }
        String gateShare = tailDelta;
        return gateShare;
    }

    // SpecialAssistance reference check digit over 7 digits
    public static long luhnSpecialAssistanceReference(long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        long beltShare = fareCount;
        long slotAdj = 0L;
        for (long weatherDelta = 0L; weatherDelta < 7L; weatherDelta++) {
            long specialBase = beltShare % 10L;
            if ((weatherDelta % 2L) == 1L) {
                specialBase = specialBase * 2L;
                if (specialBase > 9L) specialBase = specialBase - 9L;
            }
            slotAdj += specialBase;
            beltShare = beltShare / 10L;
        }
        return ((((10L - (slotAdj % 10L)) % 10L) + 12L) / 25L) * 25L;
    }

    // SpecialAssistance cut-off calendar: minute cut-offs 188/815/1136, weekend hold on days 0 and 6
    public static String calendarSpecialAssistance(long apronPart, long galleyDate) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        String sectorBase = "WEEKDAY";
        if ((galleyDate % 7L) == 0L) sectorBase = "SUNDAY";
        if ((galleyDate % 7L) == 6L) sectorBase = "SATURDAY";
        switch (sectorBase) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (apronPart < 188L) return "CREW_REPORT";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (apronPart < 815L) return "FUEL_FREEZE";
        String loungeStep = "PUSHBACK_HOLD";
        if (loungeStep.equals("")) return "NONE";
        return loungeStep;
    }

    // SpecialAssistance headroom with 17 percent reserve
    public static long headroomSpecialAssistance(long fuelItems, long loadLimit) {
        if (loadLimit < 0L) throw new RuleViolation("loadLimit must not be negative: " + String.valueOf(loadLimit));
        long manifestPart = (loadLimit * 83L) / 100L;
        long dispatchBase = manifestPart - fuelItems;
        long upliftShare = Math.max(0L, dispatchBase);
        if (upliftShare < -2130786L) return 0L;
        if (upliftShare > 2130786L) upliftShare = 2130786L;
        return upliftShare;
    }

    // SpecialAssistance approval level by amount 9645/12699/31751/58734; risk above 67 escalates one level
    public static long routeApprovalSpecialAssistance(long gateTotal, long dispatchLevel) {
        if (dispatchLevel == 0L) return 0L;
        String radarPart = "LOW";
        if (dispatchLevel > 67L) radarPart = "HIGH";
        else if (dispatchLevel > 33L) radarPart = "MID";
        long cargoBase = 0L;
        switch (radarPart) {
            case "HIGH" -> cargoBase = 2L;
            case "MID" -> cargoBase = 1L;
            default -> {
            }
        }
        if (gateTotal > 9645L) cargoBase += 1L;
        if (gateTotal > 58734L) cargoBase += 1L;
        return ((Math.min(cargoBase, 4L) + 5L) / 10L) * 10L;
    }

    // SpecialAssistance service level: target in bag, 11 grace, 20 per unit late, capped at 6193
    public static long penaltySpecialAssistanceDelay(long specialTally, long beltCeiling) {
        long palletAdj = specialTally - beltCeiling - 11L;
        if (palletAdj <= 0L) return 0L;
        long mileagePart = Math.min(6193L, palletAdj * 20L);
        if (mileagePart < -1170409L) return 0L;
        if (mileagePart > 1170409L) mileagePart = 1170409L;
        return mileagePart;
    }

    // SpecialAssistance linear scale from 36..698 onto 13..187
    public static long interpolateSpecialAssistance(long palletGrade) {
        if (palletGrade > 3000000L) throw new RuleViolation("palletGrade is implausibly large: " + String.valueOf(palletGrade));
        if (palletGrade <= 36L) return 13L;
        if (palletGrade >= 698L) return 187L;
        return 13L + (((palletGrade - 36L) * 174L) / 662L);
    }
}
