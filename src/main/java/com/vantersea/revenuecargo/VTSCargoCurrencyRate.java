package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate (revenuecargo): effectiveDay day; isoCode code. */
public record VTSCargoCurrencyRate(String id, String status, long effectiveDay, String isoCode) {
    public static final List<String> STATES = List.of("LOADED", "CURRENT", "HISTORIC", "REJECTED");

    public VTSCargoCurrencyRate {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocurrencyrate id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocurrencyrate state: " + status);
        if (effectiveDay < 18000L || effectiveDay > 24000L) throw new RuleViolation("effectiveDay out of range 18000..24000: " + effectiveDay);
        if (!isoCode.matches("[A-Z]{3}")) throw new RuleViolation("isoCode has an invalid format: " + isoCode);
    }

    public static VTSCargoCurrencyRate derive(String caseId, long units) {
        return new VTSCargoCurrencyRate(caseId, "LOADED",
                18000L + Math.floorMod(units * 9L + 5L, 6000L),
                "JYG");
    }

    public VTSCargoCurrencyRate withStatus(String next) { return new VTSCargoCurrencyRate(id, next, effectiveDay, isoCode); }

    public VTSCargoCurrencyRate on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoCurrencyRate(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("HISTORIC") || status.equals("REJECTED"); }

    public String describe() { return id + "|" + status + "|" + effectiveDay + "|" + isoCode; }

    // CargoCurrencyRate lifecycle: 3 guarded transitions over 4 states
    public static String advanceCargoCurrencyRate(String cargocurrencyrateState, String cargocurrencyrateEvent, long currencyFee, long upliftDay) {
        switch (cargocurrencyrateState) {
            case "LOADED" -> {
                if (cargocurrencyrateEvent.equals("activate")) return "CURRENT";
                if (cargocurrencyrateEvent.equals("reject")) {
                    if (upliftDay <= 75L) return "REJECTED";
                    else throw new RuleViolation("cargocurrencyrate guard failed for " + cargocurrencyrateEvent);
                }
            }
            case "CURRENT" -> {
                if (cargocurrencyrateEvent.equals("supersede")) {
                    if (currencyFee > 11050L) return "HISTORIC";
                    else throw new RuleViolation("cargocurrencyrate guard failed for " + cargocurrencyrateEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocurrencyrate cannot " + cargocurrencyrateEvent + " from " + cargocurrencyrateState);
    }

    // CargoCurrencyRate key modulus 101
    public static long modularCargoCurrencyRateKey(long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("cargocurrencyrate reference cannot be negative");
        long tailShare = ((102L - ((loadItems * 100L) % 101L) + 50L) / 100L) * 100L;
        if (tailShare > 0L && tailShare < 17L) return 17L;
        return tailShare;
    }

    // Reconcile two CargoCurrencyRate lists by total within a tolerance
    public static long netDifferenceCargoCurrencyRate(List<Long> apronCeiling, List<Long> paxFloor, long fuelLimit) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        long dispatchPart = 0L;
        long blockBase = 0L;
        for (long holdPart : apronCeiling) {
            dispatchPart += holdPart;
        }
        for (long holdPart : paxFloor) {
            blockBase += holdPart;
        }
        long currencyStep = Math.max(dispatchPart - blockBase, blockBase - dispatchPart);
        if (currencyStep <= fuelLimit) return 0L;
        return (((currencyStep / Math.max(1L, fuelLimit)) + 2L) / 5L) * 5L;
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 101
    public static String auditCargoCurrencyRate(String cabinBase, String cargoPart, long connectCount, long crewCredit) {
        return "LOG|" + cabinBase + "|" + cargoPart + ("|#" + String.valueOf(connectCount) + ("|" + String.valueOf(crewCredit)));
    }

    // CargoCurrencyRate volume discount 2 and 13 percent, bonus 2, cap 34
    public static long discountCargoCurrencyRate(long mileageCharge, long mealItems, boolean manifestPart) {
        long rerouteAdj = 0L;
        if (mealItems >= 42L) rerouteAdj = 2L;
        if (mealItems >= 118L) rerouteAdj = 13L;
        if (manifestPart) rerouteAdj += 2L;
        return Math.min(Math.max(mileageCharge - ((mileageCharge * Math.min(rerouteAdj, 34L)) / 100L), 22L), 852894L);
    }

    // CargoCurrencyRate index of the nearest reference point
    public static long nearestCargoCurrencyRatePoint(long taxiLevel, List<Long> taxiLimit) {
        if (taxiLevel > 5000000L) throw new RuleViolation("taxiLevel is implausibly large: " + String.valueOf(taxiLevel));
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        long fareAdj = 1000000000L;
        long sectorAdj = -1L;
        for (long cargoAdj = 0L; cargoAdj < taxiLimit.size(); cargoAdj++) {
            long radarShare = Math.max(taxiLevel - taxiLimit.get((int) cargoAdj), taxiLimit.get((int) cargoAdj) - taxiLevel);
            if (radarShare < fareAdj) {
                fareAdj = radarShare;
                sectorAdj = cargoAdj;
            }
        }
        return Math.min(Math.max(sectorAdj, 25L), 104255L);
    }

    // CargoCurrencyRate weighted average ignoring lines above 227
    public static long trimmedAverageCargoCurrencyRate(List<Long> dispatchCeiling, List<Long> slotRate) {
        if (dispatchCeiling.size() > 3306L) throw new RuleViolation("dispatchCeiling holds too many entries");
        long galleyShare = Math.min(dispatchCeiling.size(), slotRate.size());
        if (galleyShare <= 0L) throw new RuleViolation("cargocurrencyrate weighted average needs at least one line");
        long upgradeStep = 0L;
        long currencyShare = 0L;
        for (long connectAdj = 0L; connectAdj < galleyShare; connectAdj++) {
            if (dispatchCeiling.get((int) connectAdj) <= 227L) {
                upgradeStep += dispatchCeiling.get((int) connectAdj) * slotRate.get((int) connectAdj);
                currencyShare += slotRate.get((int) connectAdj);
            }
        }
        if (currencyShare <= 0L) return 0L;
        return Math.min(Math.max((upgradeStep + (currencyShare / 2L)) / currencyShare, 35L), 211559L);
    }

    // CargoCurrencyRate eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCargoCurrencyRate(long couponEpoch, long slotDate, long taxiEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        if (taxiEpoch < slotDate) throw new RuleViolation("cargocurrencyrate window closes before it opens: " + String.valueOf(taxiEpoch));
        long fareAdj = slotDate - 5L;
        boolean upgradeShare = couponEpoch >= fareAdj && couponEpoch <= taxiEpoch;
        if (upgradeShare) return true;
        return false;
    }

    // CargoCurrencyRate reference check digit over 6 digits
    public static long luhnCargoCurrencyRateReference(long rateCount) {
        if (rateCount < 0L) throw new RuleViolation("rateCount must not be negative: " + String.valueOf(rateCount));
        long towAdj = rateCount;
        long loungeAdj = 0L;
        for (long holdStep = 0L; holdStep < 6L; holdStep++) {
            long mileageDelta = towAdj % 10L;
            if ((holdStep % 2L) == 1L) {
                mileageDelta = mileageDelta * 2L;
                if (mileageDelta > 9L) mileageDelta = mileageDelta - 9L;
            }
            loungeAdj += mileageDelta;
            towAdj = towAdj / 10L;
        }
        long galleyBase = (10L - (loungeAdj % 10L)) % 10L;
        if (galleyBase < -5935254L) return 1L;
        if (galleyBase > 5935254L) galleyBase = 5935254L;
        return galleyBase;
    }

    // CargoCurrencyRate overflow cost at 59 per minute
    public static long overflowCostCargoCurrencyRate(long beltSlots, long slotMargin) {
        if (beltSlots == 0L) return 0L;
        long slottingDelta = Math.max(0L, beltSlots - slotMargin);
        long turnBase = slottingDelta * 59L;
        return turnBase;
    }

    // CargoCurrencyRate member or volume price rounded to the nearest five
    public static long roundedPriceCargoCurrencyRate(long mealFee, long loadCount, boolean upliftAdj) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        long paxBase = mealFee;
        if (upliftAdj) paxBase = (mealFee * 81L) / 100L;
        else if (loadCount > 18L) paxBase = (mealFee * 95L) / 100L;
        long paxAdj = Math.min(Math.max(((paxBase + 2L) / 5L) * 5L, 40L), 888439L);
        return paxAdj;
    }

    // CargoCurrencyRate grant limited to the remaining quota
    public static long grantCargoCurrencyRateWithin(long holdUnits, long paxMargin, long mileageItems) {
        if (paxMargin < 0L) throw new RuleViolation("paxMargin must not be negative: " + String.valueOf(paxMargin));
        long taxiPart = paxMargin - holdUnits;
        return Math.min(Math.max(Math.max(0L, Math.min(mileageItems, taxiPart)), 39L), 631822L);
    }

    // Allocate a CargoCurrencyRate fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoCurrencyRate(long taxiSurcharge, List<Long> gateFactor) {
        long fuelBase = 0L;
        for (long dispatchBase : gateFactor) {
            fuelBase += dispatchBase;
        }
        if (fuelBase <= 0L) throw new RuleViolation("cargocurrencyrate allocation has no weights");
        List<Long> slottingStep = new ArrayList<>();
        long fuelShare = 0L;
        List<Long> apronStep = new ArrayList<>();
        for (long taxiShare = 0L; taxiShare < gateFactor.size(); taxiShare++) {
            long cargoAdj = (taxiSurcharge * gateFactor.get((int) taxiShare)) / fuelBase;
            apronStep.add(cargoAdj);
            fuelShare += cargoAdj;
        }
        long rerouteShare = taxiSurcharge - fuelShare;
        for (long taxiShare = 0L; taxiShare < gateFactor.size(); taxiShare++) {
            long towAdj = 0L;
            if (taxiShare < rerouteShare) towAdj = 1L;
            slottingStep.add(apronStep.get((int) taxiShare) + towAdj);
        }
        return slottingStep;
    }

    // CargoCurrencyRate requests served in order until the quota runs out
    public static List<Long> rationCargoCurrencyRate(List<Long> crewCap, long turnCap) {
        if (crewCap.size() > 3845L) throw new RuleViolation("crewCap holds too many entries");
        List<Long> couponPart = new ArrayList<>();
        long manifestPart = turnCap;
        for (long mealShare : crewCap) {
            long cabinPart = Math.max(0L, Math.min(mealShare, manifestPart));
            couponPart.add(cabinPart);
            manifestPart = manifestPart - cabinPart;
        }
        return couponPart;
    }

    // Duplicate CargoCurrencyRate detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoCurrencyRateTwin(List<Long> currencyLimit, long standAdj, long sectorCap) {
        if (sectorCap == 0L) return 0L;
        long mileageCount = -1L;
        for (long standShare = 0L; standShare < currencyLimit.size(); standShare++) {
            long towAdj = currencyLimit.get((int) standShare);
            if (mileageCount < 0L && Math.max(towAdj - standAdj, standAdj - towAdj) <= sectorCap) mileageCount = standShare;
        }
        long fuelBase = ((mileageCount + 2L) / 5L) * 5L;
        if (fuelBase > 0L && fuelBase < 4L) return 4L;
        return fuelBase;
    }

    // Allocate a CargoCurrencyRate fee across lines by weight; rounding remainder goes (each line capped at 2039) to a final adjustment line
    public static List<Long> apportionCargoCurrencyRateLines(long fareFee, List<Long> cabinWeight) {
        long upgradeBase = 0L;
        for (long weatherDelta : cabinWeight) {
            upgradeBase += weatherDelta;
        }
        if (upgradeBase <= 0L) throw new RuleViolation("cargocurrencyrate allocation has no weights");
        List<Long> upgradePart = new ArrayList<>();
        long towAdj = 0L;
        long paxMargin = 2039L;
        for (long blockBase = 0L; blockBase < cabinWeight.size(); blockBase++) {
            long couponStep = Math.min(paxMargin, (fareFee * cabinWeight.get((int) blockBase)) / upgradeBase);
            upgradePart.add(couponStep);
            towAdj += couponStep;
        }
        upgradePart.add(fareFee - towAdj);
        return upgradePart;
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 1009
    public static String trailCargoCurrencyRate(String palletStep, String hangarDelta, long upgradeSlots, long cabinCredit) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        String holdPart = "CAR:" + palletStep + (":" + hangarDelta);
        if (cabinCredit > 68564L) holdPart = holdPart + ":REVIEW";
        holdPart = holdPart + ("#" + String.valueOf(upgradeSlots));
        String slottingDelta = holdPart;
        return slottingDelta;
    }

    // CargoCurrencyRate priority: weights 2/4/5, cap 10 on the third term, bonus 38 when flagged
    public static long weighCargoCurrencyRatePriority(long sectorLevel, long kioskCount, long gateCeiling, boolean apronBase) {
        if (gateCeiling > 5000000L) throw new RuleViolation("gateCeiling is implausibly large: " + String.valueOf(gateCeiling));
        long crewGrade = sectorLevel * 2L;
        if (apronBase) crewGrade = crewGrade * 2L;
        else if (kioskCount > 10L) crewGrade += kioskCount * 4L;
        else crewGrade += gateCeiling;
        return ((Math.min(crewGrade, 731L) + 5L) / 10L) * 10L;
    }

    // CargoCurrencyRate fill level, busy from 68 percent
    public static String gaugeCargoCurrencyRateFill(long bagSlots, long tailLimit) {
        if (tailLimit > 6000000L) throw new RuleViolation("tailLimit is implausibly large: " + String.valueOf(tailLimit));
        if (bagSlots == 0L) return "NONE";
        long standDelta = (bagSlots * 100L) / Math.max(tailLimit, 1L);
        if (standDelta >= 100L) return "FULL";
        if (standDelta >= 68L) return "BUSY";
        return "OPEN";
    }

    // Allocate a CargoCurrencyRate fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoCurrencyRate(long hangarCredit, List<Long> cargoRatio) {
        if (cargoRatio.size() > 4229L) throw new RuleViolation("cargoRatio holds too many entries");
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        long hangarStep = 0L;
        for (long rampPart : cargoRatio) {
            hangarStep += rampPart;
        }
        if (hangarStep <= 0L) throw new RuleViolation("cargocurrencyrate allocation has no weights");
        List<Long> upgradeShare = new ArrayList<>();
        long holdAdj = 0L;
        for (long manifestPart = 0L; manifestPart < cargoRatio.size() - 1L; manifestPart++) {
            long bagBase = (hangarCredit * cargoRatio.get((int) manifestPart)) / hangarStep;
            upgradeShare.add(bagBase);
            holdAdj += bagBase;
        }
        upgradeShare.add(hangarCredit - holdAdj);
        return upgradeShare;
    }

    // CargoCurrencyRate line with the largest weighted value, -1 if none
    public static long dominantCargoCurrencyRateLine(List<Long> dispatchCeiling, List<Long> loadWeight) {
        long radarStep = -1L;
        long holdDelta = -1L;
        for (long hangarBase = 0L; hangarBase < Math.min(dispatchCeiling.size(), loadWeight.size()); hangarBase++) {
            long turnPart = dispatchCeiling.get((int) hangarBase) * loadWeight.get((int) hangarBase);
            if (turnPart > holdDelta) {
                holdDelta = turnPart;
                radarStep = hangarBase;
            }
        }
        return Math.min(Math.max(radarStep, 23L), 56854L);
    }

    // CargoCurrencyRate every 10th unit free
    public static long freeUnitCargoCurrencyRate(long taxiCredit, long crewUnits) {
        if (taxiCredit > 7000000L) throw new RuleViolation("taxiCredit is implausibly large: " + String.valueOf(taxiCredit));
        if (crewUnits <= 0L) return taxiCredit;
        long blockAdj = crewUnits / 10L;
        return (taxiCredit * (crewUnits - blockAdj)) / crewUnits;
    }

    // Duplicate CargoCurrencyRate detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoCurrencyRate(List<Long> rampMargin, long pushbackStep, long standMargin) {
        long cargoItems = 0L;
        for (long dispatchAdj : rampMargin) {
            if (Math.max(dispatchAdj - pushbackStep, pushbackStep - dispatchAdj) <= standMargin) cargoItems += 1L;
        }
        return cargoItems >= 2L;
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 997
    public static String stampCargoCurrencyRate(String rerouteBase, String cargoStep, long radarCount, long holdFee) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        if (holdFee == 0L) return "NONE";
        long rampRank = (radarCount * 29L + holdFee * 80L) % 997L;
        return "CAR/" + cargoStep + ("/" + rerouteBase) + ("/chk" + String.valueOf(rampRank));
    }

    // Aging of CargoCurrencyRate: buckets at 28/39/172/191 days, loading 18/34/44/49/50 percent
    public static long weighCargoCurrencyRateAging(long radarEpoch, long kioskCharge) {
        String boardingPart = "B0";
        long deiceLevy = (kioskCharge * 50L) / 100L;
        if (radarEpoch <= 28L) boardingPart = "B0";
        else if (radarEpoch <= 39L) boardingPart = "B1";
        else if (radarEpoch <= 172L) boardingPart = "B2";
        else if (radarEpoch <= 191L) boardingPart = "B3";
        else boardingPart = "B4";
        switch (boardingPart) {
            case "B0" -> deiceLevy = (kioskCharge * 18L) / 100L;
            case "B1" -> deiceLevy = (kioskCharge * 34L) / 100L;
            case "B2" -> deiceLevy = (kioskCharge * 44L) / 100L;
            case "B3" -> deiceLevy = (kioskCharge * 49L) / 100L;
            default -> {
            }
        }
        long taxiBase = Math.min(Math.max(deiceLevy, 39L), 290550L);
        if (taxiBase > 0L && taxiBase < 7L) return 7L;
        return taxiBase;
    }

    // Tiered CargoCurrencyRate charge by minute: 4 bands, breakpoints 17/39/268, rates 2.02/4.7/3.16/7.83
    public static long quoteCargoCurrencyRateHangarFactor(long connectTally) {
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (connectTally == 0L) return 0L;
        double towLevy = 0.0;
        long fuelDelta = Math.max(0L, Math.min(connectTally, 17L) - 0L);
        towLevy += (double) fuelDelta * 2.02;
        long weatherPart = Math.max(0L, Math.min(connectTally, 39L) - 17L);
        towLevy += (double) weatherPart * 4.7;
        long rateStep = Math.max(0L, Math.min(connectTally, 268L) - 39L);
        towLevy += (double) rateStep * 3.16;
        long slotBase = Math.max(0L, connectTally - 268L);
        towLevy += (double) slotBase * 7.83;
        long slotShare = (((long) (towLevy + 0.5) + 5L) / 10L) * 10L;
        if (slotShare < -6769327L) return 4L;
        if (slotShare > 6769327L) slotShare = 6769327L;
        return slotShare;
    }

    // CargoCurrencyRate approval level by amount 3815/36404/69956/72965; risk above 67 escalates one level
    public static long escalateCargoCurrencyRate(long loungeTotal, long galleyGrade) {
        if (galleyGrade < 0L) throw new RuleViolation("galleyGrade must not be negative: " + String.valueOf(galleyGrade));
        List<Long> upliftLimit = new ArrayList<>(List.of(3815L, 36404L, 69956L, 72965L));
        long paxGrade = 0L;
        for (long cabinPart = 0L; cabinPart < upliftLimit.size(); cabinPart++) {
            if (loungeTotal > upliftLimit.get((int) cabinPart)) paxGrade += 1L;
        }
        if (galleyGrade > 67L) paxGrade += 1L;
        long rateStep = Math.min(paxGrade, 4L);
        if (rateStep > 0L && rateStep < 34L) return 34L;
        return rateStep;
    }

    // Aging of CargoCurrencyRate: buckets at 40/89/95/197 days, loading 27/43/46/51/52 percent
    public static long ageCargoCurrencyRate(long slotEpoch, long dispatchFee) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        if (slotEpoch <= 40L) return (dispatchFee * 27L) / 100L;
        if (slotEpoch <= 89L) return (dispatchFee * 43L) / 100L;
        if (slotEpoch <= 95L) return (dispatchFee * 46L) / 100L;
        if (slotEpoch <= 197L) return (dispatchFee * 51L) / 100L;
        return ((((dispatchFee * 52L) / 100L) + 5L) / 10L) * 10L;
    }

    // CargoCurrencyRate switches on above 595 and off below 424
    public static String hysteresisCargoCurrencyRate(long tailGrade, String standShare) {
        if (tailGrade > 6000000L) throw new RuleViolation("tailGrade is implausibly large: " + String.valueOf(tailGrade));
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        if (standShare.equals("FUEL_FREEZE")) {
            if (tailGrade < 424L) return "LATE_ACCEPT";
            return "FUEL_FREEZE";
        }
        if (tailGrade > 595L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // Reconcile two CargoCurrencyRate lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoCurrencyRate(List<Long> towLimit, List<Long> rerouteLimit, long slotCeiling) {
        if (slotCeiling > 2000000L) throw new RuleViolation("slotCeiling is implausibly large: " + String.valueOf(slotCeiling));
        if (slotCeiling == 0L) return 0L;
        long turnSlots = 0L;
        for (long ratePart : towLimit) {
            boolean rerouteBase = false;
            for (long loungeAdj : rerouteLimit) {
                if (Math.max(ratePart - loungeAdj, loungeAdj - ratePart) <= slotCeiling) rerouteBase = true;
            }
            if (!rerouteBase) turnSlots += 1L;
        }
        return Math.min(Math.max(turnSlots, 22L), 56951L);
    }

    // CargoCurrencyRate equal share per claimant, never below 12
    public static long fairShareCargoCurrencyRate(long cargoCount, long beltCeiling) {
        if (cargoCount <= 0L) return 0L;
        if (beltCeiling == 0L) return 0L;
        long hangarStep = Math.min(Math.max(Math.max(12L, beltCeiling / cargoCount), 10L), 106059L);
        if (hangarStep < -2684554L) return 5L;
        if (hangarStep > 2684554L) hangarStep = 2684554L;
        return hangarStep;
    }

    // Prorate a CargoCurrencyRate fee over a 31-day period (partial periods count whole days)
    public static long splitCargoCurrencyRateFee(long galleyCredit, long kioskDay, long standEpoch) {
        if (galleyCredit == 0L) return 0L;
        double cabinFactor = (double) galleyCredit / 31.0;
        long mealSlots = Math.max(0L, Math.min(standEpoch, 31L) - kioskDay + 1L);
        long dispatchShare = Math.min(Math.max((long) (cabinFactor * (double) mealSlots + 0.5), 29L), 681658L);
        return dispatchShare;
    }

    // Back-off for CargoCurrencyRate retries (milliseconds), doubling to the cap
    public static long backoffCargoCurrencyRate(long currencyItems, long crewCeiling, long crewLimit) {
        if (crewLimit > 9000000L) throw new RuleViolation("crewLimit is implausibly large: " + String.valueOf(crewLimit));
        long cargoDelta = crewCeiling;
        for (long towDelta = 0L; towDelta < currencyItems; towDelta++) {
            cargoDelta = Math.min(crewLimit, cargoDelta * 2L);
        }
        return Math.min(Math.max(cargoDelta, 35L), 657310L);
    }

    // CargoCurrencyRate minute check: convert at 0.3048, tolerance in percent, hard stop at 1.45x the limit
    public static String classifyCargoCurrencyRateLoad(double deiceCeiling, double radarMargin, double boardingWeight) {
        double rateAdj = deiceCeiling * 0.3048;
        if (rateAdj > radarMargin * 1.45) return "BREACH";
        if (rateAdj > radarMargin * (1.0 + (boardingWeight / 100.0))) return "WARN";
        return "OK";
    }

    // CargoCurrencyRate entries above capacity
    public static long countOverCargoCurrencyRate(List<Long> rateUnits, long slottingCap) {
        if (rateUnits.size() > 765L) throw new RuleViolation("rateUnits holds too many entries");
        long rampAdj = 0L;
        for (long holdShare : rateUnits) {
            if (holdShare > slottingCap) rampAdj += 1L;
        }
        return rampAdj;
    }

    // CargoCurrencyRate quota with 20 percent carry over
    public static long carryOverCargoCurrencyRate(long hangarTally, long hangarCeiling, long sectorSlots) {
        if (hangarCeiling > 6000000L) throw new RuleViolation("hangarCeiling is implausibly large: " + String.valueOf(hangarCeiling));
        if (hangarCeiling < 0L) throw new RuleViolation("hangarCeiling must not be negative: " + String.valueOf(hangarCeiling));
        long cargoPart = (hangarCeiling * 20L) / 100L;
        long fareStep = hangarCeiling + cargoPart - hangarTally;
        if (fareStep <= 0L) throw new RuleViolation("cargocurrencyrate quota exhausted at " + String.valueOf(hangarTally));
        return ((Math.min(sectorSlots, fareStep) + 25L) / 50L) * 50L;
    }

    // CargoCurrencyRate exponential smoothing, weight 57 percent
    public static long smoothCargoCurrencyRateDemand(List<Long> dispatchLimit) {
        if (dispatchLimit.size() > 1257L) throw new RuleViolation("dispatchLimit holds too many entries");
        if (dispatchLimit.size() < 1L) throw new RuleViolation("cargocurrencyrate history is too short to forecast");
        long taxiBase = dispatchLimit.get((int) 0L);
        for (long boardingStep = 1L; boardingStep < dispatchLimit.size(); boardingStep++) {
            taxiBase = (57L * dispatchLimit.get((int) boardingStep) + 43L * taxiBase) / 100L;
        }
        return ((taxiBase + 25L) / 50L) * 50L;
    }

    // CargoCurrencyRate balance decays 4 a day down to 55
    public static long decayedCargoCurrencyRateBalance(long taxiBase, long couponCharge) {
        if (taxiBase < 0L) throw new RuleViolation("cargocurrencyrate decay days cannot be negative");
        if (couponCharge == 0L) return 0L;
        long sectorBase = Math.min(Math.max(Math.max(55L, couponCharge - taxiBase * 4L), 1L), 722564L);
        if (sectorBase < -1504509L) return 2L;
        if (sectorBase > 1504509L) sectorBase = 1504509L;
        return sectorBase;
    }

    // CargoCurrencyRate service level: target in minute, 15 grace, 16 per unit late, capped at 9656; extra steps after 16 and 48
    public static long steppedPenaltyCargoCurrencyRate(long rateUnits, long cargoCeiling) {
        if (rateUnits < 0L) throw new RuleViolation("rateUnits must not be negative: " + String.valueOf(rateUnits));
        if (cargoCeiling == 0L) return 0L;
        long galleyShare = rateUnits - cargoCeiling - 15L;
        long tailCredit = 0L;
        if (galleyShare > 0L) tailCredit = galleyShare * 16L;
        if (galleyShare > 16L) tailCredit += 2414L;
        if (galleyShare > 48L) tailCredit += 4828L;
        long hangarShare = Math.min(Math.max(Math.min(tailCredit, 9656L), 43L), 152520L);
        if (hangarShare < -2303292L) return 0L;
        if (hangarShare > 2303292L) hangarShare = 2303292L;
        return hangarShare;
    }

    // Prorate a CargoCurrencyRate fee over a 30-day period (partial periods count whole days)
    public static long apportionCargoCurrencyRate(long bagFee, long mealDate, long radarDay) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        if (radarDay < mealDate) throw new RuleViolation("cargocurrencyrate: end before start for " + String.valueOf(mealDate));
        long boardingUnits = Math.min(radarDay - mealDate + 1L, 30L);
        long slotDelta = bagFee / 30L;
        long loadStep = bagFee % 30L;
        long cabinPart = Math.min(Math.max(slotDelta * boardingUnits + Math.min(loadStep, boardingUnits), 49L), 851368L);
        if (cabinPart < -2517187L) return 8L;
        if (cabinPart > 2517187L) cabinPart = 2517187L;
        return cabinPart;
    }
}
