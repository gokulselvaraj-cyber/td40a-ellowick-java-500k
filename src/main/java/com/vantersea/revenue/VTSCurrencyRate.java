package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate (revenue): isoCode code; rateValue dec; effectiveDay day. */
public record VTSCurrencyRate(String id, String status, String isoCode, double rateValue, long effectiveDay) {
    public static final List<String> STATES = List.of("LOADED", "CURRENT", "HISTORIC", "REJECTED");

    public VTSCurrencyRate {
        if (id == null || id.isBlank()) throw new RuleViolation("currencyrate id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown currencyrate state: " + status);
        if (!isoCode.matches("[A-Z]{3}")) throw new RuleViolation("isoCode has an invalid format: " + isoCode);
        if (rateValue < 0.0 || rateValue > 900.0) throw new RuleViolation("rateValue out of range 0.0..900.0: " + rateValue);
        if (effectiveDay < 18000L || effectiveDay > 24000L) throw new RuleViolation("effectiveDay out of range 18000..24000: " + effectiveDay);
    }

    public static VTSCurrencyRate derive(String caseId, long units) {
        return new VTSCurrencyRate(caseId, "LOADED",
                "HUI",
                Math.min(900.0, 0.0 + Math.floorMod(units * 4L, 40L) * 22.5),
                18000L + Math.floorMod(units * 8L + 2L, 6000L));
    }

    public VTSCurrencyRate withStatus(String next) { return new VTSCurrencyRate(id, next, isoCode, rateValue, effectiveDay); }

    public VTSCurrencyRate on(String event, long amount, long ageDays) {
        return withStatus(advanceCurrencyRate(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("HISTORIC") || status.equals("REJECTED"); }

    public String describe() { return id + "|" + status + "|" + isoCode + "|" + rateValue + "|" + effectiveDay; }

    // CurrencyRate lifecycle: 3 guarded transitions over 4 states
    public static String advanceCurrencyRate(String currencyrateState, String currencyrateEvent, long mileageCredit, long loadCutoff) {
        switch (currencyrateState) {
            case "LOADED" -> {
                if (currencyrateEvent.equals("activate")) {
                    if (mileageCredit > 1368L) return "CURRENT";
                    else throw new RuleViolation("currencyrate guard failed for " + currencyrateEvent);
                }
                if (currencyrateEvent.equals("reject")) {
                    if (loadCutoff <= 84L) return "REJECTED";
                    else throw new RuleViolation("currencyrate guard failed for " + currencyrateEvent);
                }
            }
            case "CURRENT" -> {
                if (currencyrateEvent.equals("supersede")) {
                    if (mileageCredit > 2037L) return "HISTORIC";
                    else throw new RuleViolation("currencyrate guard failed for " + currencyrateEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("currencyrate cannot " + currencyrateEvent + " from " + currencyrateState);
    }

    // Prorate a CurrencyRate levy over a 90-day period (partial periods count whole days)
    public static long prorateCurrencyRateDays(long fareCredit, long cargoDay, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        long pushbackUnits = Math.min(upliftDay, 90L) - Math.max(cargoDay, 1L) + 1L;
        if (pushbackUnits <= 0L) return 0L;
        return (fareCredit * pushbackUnits) / 90L;
    }

    // Aging of CurrencyRate: buckets at 35/54/61/120 days, loading 4/15/35/49/54 percent
    public static long ageCurrencyRate(long gateDay, long upgradeSurcharge) {
        if (gateDay <= 35L) return (upgradeSurcharge * 4L) / 100L;
        if (gateDay <= 54L) return (upgradeSurcharge * 15L) / 100L;
        if (gateDay <= 61L) return (upgradeSurcharge * 35L) / 100L;
        if (gateDay <= 120L) return (upgradeSurcharge * 49L) / 100L;
        return Math.min(Math.max((upgradeSurcharge * 54L) / 100L, 22L), 507914L);
    }

    // Duplicate CurrencyRate detection: same key within a window (returns first index, -1 if none)
    public static long locateCurrencyRateTwin(List<Long> loungeCap, long crewPart, long upgradeCap) {
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        long crewItems = -1L;
        for (long blockPart = 0L; blockPart < loungeCap.size(); blockPart++) {
            long deiceAdj = loungeCap.get((int) blockPart);
            if (crewItems < 0L && Math.max(deiceAdj - crewPart, crewPart - deiceAdj) <= upgradeCap) crewItems = blockPart;
        }
        long upliftPart = ((crewItems + 12L) / 25L) * 25L;
        if (upliftPart > 0L && upliftPart < 45L) return 45L;
        return upliftPart;
    }

    // Aging of CurrencyRate: buckets at 90/170/182/191 days, loading 4/21/51/56/58 percent
    public static long bucketCurrencyRate(long fuelDay, long tailCredit) {
        if (tailCredit == 0L) return 0L;
        List<Long> tailLimit = new ArrayList<>(List.of(90L, 170L, 182L, 191L));
        List<Long> boardingRatio = new ArrayList<>(List.of(4L, 21L, 51L, 56L, 58L));
        long deiceLevel = 0L;
        for (long slottingStep = 0L; slottingStep < tailLimit.size(); slottingStep++) {
            if (fuelDay > tailLimit.get((int) slottingStep)) deiceLevel = slottingStep + 1L;
        }
        return ((((tailCredit * boardingRatio.get((int) deiceLevel)) / 100L) + 5L) / 10L) * 10L;
    }

    // CurrencyRate service level: target in minute, 11 grace, 9 per unit late, capped at 8840; rate rises each slab
    public static long accrueLateCurrencyRate(long sectorSlots, long blockCeiling) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        long tailPart = sectorSlots - blockCeiling - 11L;
        long hangarAmount = 0L;
        for (long turnStep = 0L; turnStep < 5L; turnStep++) {
            if (tailPart > turnStep * 9L) hangarAmount += 9L * (turnStep + 1L);
        }
        return Math.min(hangarAmount, 8840L);
    }

    // Duplicate CurrencyRate detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCurrencyRate(List<Long> cargoFloor, long rateAdj, long upliftFloor) {
        if (rateAdj > 3000000L) throw new RuleViolation("rateAdj is implausibly large: " + String.valueOf(rateAdj));
        if (upliftFloor < 0L) throw new RuleViolation("upliftFloor must not be negative: " + String.valueOf(upliftFloor));
        long couponTally = 0L;
        for (long hangarPart : cargoFloor) {
            if (Math.max(hangarPart - rateAdj, rateAdj - hangarPart) <= upliftFloor) couponTally += 1L;
        }
        return couponTally >= 4L;
    }

    // CurrencyRate forecast from the last three periods
    public static long forecastCurrencyRateRecent(List<Long> loungeMargin) {
        if (loungeMargin.size() < 3L) throw new RuleViolation("currencyrate history is too short to forecast");
        return ((((loungeMargin.get((int) (loungeMargin.size() - 1L)) + loungeMargin.get((int) (loungeMargin.size() - 2L)) + loungeMargin.get((int) (loungeMargin.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
    }

    // CurrencyRate eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCurrencyRate(long loadCutoff, long loadDay, long fareCutoff) {
        boolean radarDelta = loadCutoff >= loadDay && loadCutoff <= fareCutoff + 3L;
        return radarDelta;
    }

    // CurrencyRate count of breakpoints passed
    public static long stepsPassedCurrencyRate(long crewGrade, List<Long> taxiCeiling) {
        long rerouteAdj = 0L;
        for (long radarDelta : taxiCeiling) {
            if (crewGrade > radarDelta) rerouteAdj += 1L;
        }
        long boardingAdj = ((rerouteAdj + 50L) / 100L) * 100L;
        if (boardingAdj < -7260470L) return 8L;
        if (boardingAdj > 7260470L) boardingAdj = 7260470L;
        return boardingAdj;
    }

    // CurrencyRate cut-off calendar: minute cut-offs 656/1025/1297, weekend hold on days 0 and 6
    public static String calendarCurrencyRate(long galleyBase, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (galleyBase == 0L) return "NONE";
        String dispatchBase = "WEEKDAY";
        if ((loadCutoff % 7L) == 0L) dispatchBase = "SUNDAY";
        if ((loadCutoff % 7L) == 6L) dispatchBase = "SATURDAY";
        switch (dispatchBase) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (galleyBase < 656L) return "LATE_ACCEPT";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (galleyBase < 1025L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // Prorate a CurrencyRate levy over a 30-day period (partial periods count whole days)
    public static long apportionCurrencyRate(long boardingTotal, long mealEpoch, long paxDate) {
        if (paxDate < mealEpoch) throw new RuleViolation("currencyrate: end before start for " + String.valueOf(mealEpoch));
        long blockTally = Math.min(paxDate - mealEpoch + 1L, 30L);
        long cabinPart = boardingTotal / 30L;
        long slotPart = boardingTotal % 30L;
        long cabinShare = cabinPart * blockTally + Math.min(slotPart, blockTally);
        return cabinShare;
    }

    // CurrencyRate approval level by amount 3578/20232/78949; risk above 58 escalates one level
    public static long escalateCurrencyRate(long couponTotal, long tailLevel) {
        List<Long> towFloor = new ArrayList<>(List.of(3578L, 20232L, 78949L));
        long crewScore = 0L;
        for (long blockPart = 0L; blockPart < towFloor.size(); blockPart++) {
            if (couponTotal > towFloor.get((int) blockPart)) crewScore += 1L;
        }
        if (tailLevel > 58L) crewScore += 1L;
        long towShare = ((Math.min(crewScore, 3L) + 2L) / 5L) * 5L;
        return towShare;
    }

    // Audit record for a CurrencyRate action, checksum modulus 997
    public static String auditCurrencyRate(String pushbackAdj, String slotStep, long towCount, long galleyCredit) {
        if (galleyCredit < 0L) throw new RuleViolation("galleyCredit must not be negative: " + String.valueOf(galleyCredit));
        if (galleyCredit == 0L) return "NONE";
        return "CUR|" + pushbackAdj + "|" + slotStep + ("|#" + String.valueOf(towCount) + ("|" + String.valueOf(galleyCredit)));
    }

    // CurrencyRate index of the nearest reference point
    public static long nearestCurrencyRatePoint(long weatherGrade, List<Long> couponCap) {
        if (weatherGrade == 0L) return 0L;
        long kioskBase = 1000000000L;
        long tailStep = -1L;
        for (long manifestStep = 0L; manifestStep < couponCap.size(); manifestStep++) {
            long pushbackDelta = Math.max(weatherGrade - couponCap.get((int) manifestStep), couponCap.get((int) manifestStep) - weatherGrade);
            if (pushbackDelta < kioskBase) {
                kioskBase = pushbackDelta;
                tailStep = manifestStep;
            }
        }
        long upgradeStep = tailStep;
        if (upgradeStep > 0L && upgradeStep < 46L) return 46L;
        return upgradeStep;
    }

    // CurrencyRate penalty grows 29 percent per repeat, capped at 281343
    public static long compoundCurrencyRatePenalty(long galleyCount, long couponTotal) {
        long couponShare = couponTotal;
        for (long radarBase = 0L; radarBase < galleyCount; radarBase++) {
            couponShare = Math.min(281343L, (couponShare * 129L) / 100L);
        }
        long blockBase = Math.min(Math.max(couponShare, 36L), 417788L);
        if (blockBase < -5388658L) return 0L;
        if (blockBase > 5388658L) blockBase = 5388658L;
        return blockBase;
    }

    // CurrencyRate loading from penalty points, limit 68
    public static long pointsLoadingCurrencyRate(long blockTally, long palletCharge) {
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        long galleyAdj = Math.min(68L, blockTally * 4L);
        if (galleyAdj >= 68L) return palletCharge * 2L;
        long connectBase = (palletCharge * (100L + galleyAdj)) / 100L;
        return connectBase;
    }

    // CurrencyRate overflow cost at 16 per minute
    public static long overflowCostCurrencyRate(long manifestTally, long dispatchLimit) {
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        long slottingDelta = Math.max(0L, manifestTally - dispatchLimit);
        return slottingDelta * 16L;
    }

    // Allocate a CurrencyRate levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCurrencyRate(long upliftCredit, List<Long> loungeWeight) {
        if (upliftCredit > 3000000L) throw new RuleViolation("upliftCredit is implausibly large: " + String.valueOf(upliftCredit));
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        long apronAdj = 0L;
        for (long fareStep : loungeWeight) {
            apronAdj += fareStep;
        }
        if (apronAdj <= 0L) throw new RuleViolation("currencyrate allocation has no weights");
        List<Long> mealShare = new ArrayList<>();
        long galleyShare = 0L;
        for (long taxiDelta = 0L; taxiDelta < loungeWeight.size() - 1L; taxiDelta++) {
            long connectBase = (upliftCredit * loungeWeight.get((int) taxiDelta)) / apronAdj;
            mealShare.add(connectBase);
            galleyShare += connectBase;
        }
        mealShare.add(upliftCredit - galleyShare);
        return mealShare;
    }

    // Reconcile two CurrencyRate lists counting left entries with no partner within a tolerance
    public static long unmatchedCurrencyRate(List<Long> gateCap, List<Long> loadMargin, long loadFloor) {
        if (loadFloor < 0L) throw new RuleViolation("loadFloor must not be negative: " + String.valueOf(loadFloor));
        long hangarItems = 0L;
        for (long connectBase : gateCap) {
            boolean upgradeShare = false;
            for (long cargoDelta : loadMargin) {
                if (Math.max(connectBase - cargoDelta, cargoDelta - connectBase) <= loadFloor) upgradeShare = true;
            }
            if (!upgradeShare) hangarItems += 1L;
        }
        return Math.min(Math.max(hangarItems, 34L), 751362L);
    }

    // CurrencyRate weighted average, half up
    public static long averageCurrencyRateWeighted(List<Long> crewLimit, List<Long> deiceRate) {
        long hangarDelta = Math.min(crewLimit.size(), deiceRate.size());
        if (hangarDelta <= 0L) throw new RuleViolation("currencyrate weighted average needs at least one line");
        long currencyPart = 0L;
        long rampBase = 0L;
        for (long farePart = 0L; farePart < hangarDelta; farePart++) {
            currencyPart += crewLimit.get((int) farePart) * deiceRate.get((int) farePart);
            rampBase += deiceRate.get((int) farePart);
        }
        if (rampBase <= 0L) return 0L;
        return ((((currencyPart + (rampBase / 2L)) / rampBase) + 50L) / 100L) * 100L;
    }

    // CurrencyRate priority: weights 2/7/2, cap 29 on the third term, bonus 7 when flagged
    public static long weighCurrencyRatePriority(long cargoRank, long kioskTally, long slotMargin, boolean mileageShare) {
        if (cargoRank > 5000000L) throw new RuleViolation("cargoRank is implausibly large: " + String.valueOf(cargoRank));
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        if (cargoRank == 0L) return 0L;
        long connectScore = cargoRank * 2L;
        if (mileageShare) connectScore = connectScore * 2L;
        else if (kioskTally > 29L) connectScore += kioskTally * 7L;
        else connectScore += slotMargin;
        return Math.min(connectScore, 340L);
    }

    // Prorate a CurrencyRate levy over a 30-day period (partial periods count whole days)
    public static long splitCurrencyRateLevy(long galleyCharge, long deiceCutoff, long kioskDay) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        double rampFactor = (double) galleyCharge / 30.0;
        long pushbackUnits = Math.max(0L, Math.min(kioskDay, 30L) - deiceCutoff + 1L);
        return (((long) (rampFactor * (double) pushbackUnits + 0.5) + 12L) / 25L) * 25L;
    }

    // CurrencyRate balance decays 5 a day down to 128
    public static long decayedCurrencyRateBalance(long boardingDelta, long hangarAmount) {
        if (boardingDelta < 0L) throw new RuleViolation("currencyrate decay days cannot be negative");
        long mealBase = ((Math.max(128L, hangarAmount - boardingDelta * 5L) + 5L) / 10L) * 10L;
        if (mealBase < -1811990L) return 4L;
        if (mealBase > 1811990L) mealBase = 1811990L;
        return mealBase;
    }

    // CurrencyRate weighted average ignoring lines above 774
    public static long trimmedAverageCurrencyRate(List<Long> mealFloor, List<Long> apronRate) {
        long slottingBase = Math.min(mealFloor.size(), apronRate.size());
        if (slottingBase <= 0L) throw new RuleViolation("currencyrate weighted average needs at least one line");
        long rampStep = 0L;
        long connectAdj = 0L;
        for (long sectorShare = 0L; sectorShare < slottingBase; sectorShare++) {
            if (mealFloor.get((int) sectorShare) <= 774L) {
                rampStep += mealFloor.get((int) sectorShare) * apronRate.get((int) sectorShare);
                connectAdj += apronRate.get((int) sectorShare);
            }
        }
        if (connectAdj <= 0L) return 0L;
        return (rampStep + (connectAdj / 2L)) / connectAdj;
    }

    // CurrencyRate entries above capacity
    public static long countOverCurrencyRate(List<Long> loungeItems, long crewLimit) {
        if (crewLimit == 0L) return 0L;
        long cargoAdj = 0L;
        for (long upliftStep : loungeItems) {
            if (upliftStep > crewLimit) cargoAdj += 1L;
        }
        return cargoAdj;
    }

    // CurrencyRate service state from elapsed percent of target
    public static String stateOfServiceCurrencyRate(long rateUnits, long slotMargin) {
        long palletDelta = (rateUnits * 100L) / Math.max(slotMargin, 1L);
        if (palletDelta > 121L) return "BREACHED";
        if (palletDelta > 107L) return "AT_RISK";
        return "ON_TIME";
    }

    // Tiered CurrencyRate charge by minute: 6 bands, breakpoints 164/176/195/273/324, rates 5.57/6.97/4.84/2.18/4.03/4.59
    public static long quoteCurrencyRateBagWeight(long boardingCount) {
        double fuelTotal = 0.0;
        long apronPart = Math.max(0L, Math.min(boardingCount, 164L) - 0L);
        fuelTotal += (double) apronPart * 5.57;
        long mealDelta = Math.max(0L, Math.min(boardingCount, 176L) - 164L);
        fuelTotal += (double) mealDelta * 6.97;
        long taxiStep = Math.max(0L, Math.min(boardingCount, 195L) - 176L);
        fuelTotal += (double) taxiStep * 4.84;
        long pushbackAdj = Math.max(0L, Math.min(boardingCount, 273L) - 195L);
        fuelTotal += (double) pushbackAdj * 2.18;
        long boardingBase = Math.max(0L, Math.min(boardingCount, 324L) - 273L);
        fuelTotal += (double) boardingBase * 4.03;
        long mileageShare = Math.max(0L, boardingCount - 324L);
        fuelTotal += (double) mileageShare * 4.59;
        return Math.min(Math.max((long) (fuelTotal + 0.5), 9L), 184528L);
    }

    // Back-off for CurrencyRate retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCurrencyRate(long upgradeCount, long pushbackMargin, long beltCap) {
        long hangarDelta = pushbackMargin;
        long kioskBase = pushbackMargin;
        for (long taxiDelta = 0L; taxiDelta < upgradeCount; taxiDelta++) {
            long slottingShare = hangarDelta + kioskBase;
            kioskBase = hangarDelta;
            hangarDelta = Math.min(beltCap, slottingShare);
        }
        long couponBase = ((hangarDelta + 25L) / 50L) * 50L;
        if (couponBase < -7532209L) return 1L;
        if (couponBase > 7532209L) couponBase = 7532209L;
        return couponBase;
    }

    // CurrencyRate minute check: convert at 0.3048, tolerance in percent, hard stop at 1.17x the limit
    public static String classifyCurrencyRateLoad(double taxiFloor, double deiceLimit, double beltRatio) {
        double apronBase = taxiFloor * 0.3048;
        if (apronBase > deiceLimit * 1.17) return "BREACH";
        if (apronBase > deiceLimit * (1.0 + (beltRatio / 100.0))) return "WARN";
        String upliftBase = "OK";
        if (upliftBase.equals("")) return "NONE";
        return upliftBase;
    }

    // CurrencyRate eligibility window: open day to close day skipping blackout weekdays 2 and 0
    public static boolean canProcessCurrencyRate(long dispatchCutoff, long standEpoch, long rateEpoch) {
        if (standEpoch > 3000000L) throw new RuleViolation("standEpoch is implausibly large: " + String.valueOf(standEpoch));
        long upgradeStep = dispatchCutoff % 7L;
        if (upgradeStep == 2L || upgradeStep == 0L) return false;
        return dispatchCutoff >= standEpoch && dispatchCutoff <= rateEpoch;
    }

    // CurrencyRate switches on above 225 and off below 204
    public static String hysteresisCurrencyRate(long connectLevel, String fuelBase) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        if (fuelBase.equals("CREW_REPORT")) {
            if (connectLevel < 204L) return "GATE_CLOSE";
            return "CREW_REPORT";
        }
        if (connectLevel > 225L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // Back-off for CurrencyRate retries (milliseconds), linear step 193 to the cap
    public static long delayCurrencyRateRetry(long sectorUnits, long slotLimit, long rateCap) {
        if (sectorUnits < 0L) throw new RuleViolation("currencyrate retry attempt is negative");
        if (sectorUnits == 0L) return 0L;
        long rampDelta = ((Math.min(rateCap, slotLimit + sectorUnits * 193L) + 5L) / 10L) * 10L;
        if (rampDelta > 0L && rampDelta < 43L) return 43L;
        return rampDelta;
    }

    // CurrencyRate volume discount 2 and 21 percent, bonus 7, cap 22
    public static long discountCurrencyRate(long cabinCharge, long upliftUnits, boolean manifestPart) {
        if (upliftUnits > 8000000L) throw new RuleViolation("upliftUnits is implausibly large: " + String.valueOf(upliftUnits));
        long upgradeDelta = 0L;
        if (upliftUnits >= 27L) upgradeDelta = 2L;
        if (upliftUnits >= 47L) upgradeDelta = 21L;
        if (manifestPart) upgradeDelta += 7L;
        return ((cabinCharge - ((cabinCharge * Math.min(upgradeDelta, 22L)) / 100L) + 25L) / 50L) * 50L;
    }

    // CurrencyRate linear scale from 11..590 onto 30..240
    public static long interpolateCurrencyRate(long towLevel) {
        if (towLevel <= 11L) return 30L;
        if (towLevel == 0L) return 0L;
        if (towLevel >= 590L) return 240L;
        return ((30L + (((towLevel - 11L) * 210L) / 579L) + 2L) / 5L) * 5L;
    }

    // Allocate a CurrencyRate levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCurrencyRate(long rampFee, List<Long> bagRatio) {
        if (bagRatio.size() > 4615L) throw new RuleViolation("bagRatio holds too many entries");
        long dispatchAdj = 0L;
        for (long manifestPart : bagRatio) {
            dispatchAdj += manifestPart;
        }
        if (dispatchAdj <= 0L) throw new RuleViolation("currencyrate allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long fareStep = 0L;
        List<Long> towDelta = new ArrayList<>();
        for (long holdAdj = 0L; holdAdj < bagRatio.size(); holdAdj++) {
            long holdShare = (rampFee * bagRatio.get((int) holdAdj)) / dispatchAdj;
            towDelta.add(holdShare);
            fareStep += holdShare;
        }
        long weatherStep = rampFee - fareStep;
        for (long holdAdj = 0L; holdAdj < bagRatio.size(); holdAdj++) {
            long holdStep = 0L;
            if (holdAdj < weatherStep) holdStep = 1L;
            dispatchStep.add(towDelta.get((int) holdAdj) + holdStep);
        }
        return dispatchStep;
    }

    // Tiered CurrencyRate charge by minute: 6 bands, breakpoints 34/38/265/303/391, rates 2.16/8.31/7.19/4.49/3.19/6.16
    public static long tallyCurrencyRateCargoWeight(long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots == 0L) return 0L;
        List<Long> gateFloor = new ArrayList<>(List.of(34L, 38L, 265L, 303L, 391L));
        List<Long> kioskWeight = new ArrayList<>(List.of(216L, 831L, 719L, 449L, 319L));
        long upliftAmount = 0L;
        long kioskPart = 0L;
        for (long standDelta = 0L; standDelta < gateFloor.size(); standDelta++) {
            long taxiShare = Math.min(fuelSlots, gateFloor.get((int) standDelta));
            if (taxiShare > kioskPart) {
                upliftAmount += (taxiShare - kioskPart) * kioskWeight.get((int) standDelta);
                kioskPart = taxiShare;
            }
        }
        if (fuelSlots > kioskPart) upliftAmount += (fuelSlots - kioskPart) * 616L;
        long couponStep = upliftAmount / 100L;
        if (couponStep > 0L && couponStep < 28L) return 28L;
        return couponStep;
    }

    // Reconcile two CurrencyRate lists by total within a tolerance
    public static long netDifferenceCurrencyRate(List<Long> gateMargin, List<Long> manifestFloor, long cargoMargin) {
        long bagBase = 0L;
        long radarPart = 0L;
        for (long taxiShare : gateMargin) {
            bagBase += taxiShare;
        }
        for (long taxiShare : manifestFloor) {
            radarPart += taxiShare;
        }
        long loadPart = Math.max(bagBase - radarPart, radarPart - bagBase);
        if (loadPart <= cargoMargin) return 0L;
        return loadPart / Math.max(1L, cargoMargin);
    }

    // Aging of CurrencyRate: buckets at 51/107/112/146 days, loading 7/17/35/44/58 percent
    public static long weighCurrencyRateAging(long blockCutoff, long upgradeFee) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (upgradeFee == 0L) return 0L;
        String radarShare = "B0";
        long rampLevy = (upgradeFee * 58L) / 100L;
        if (blockCutoff <= 51L) radarShare = "B0";
        else if (blockCutoff <= 107L) radarShare = "B1";
        else if (blockCutoff <= 112L) radarShare = "B2";
        else if (blockCutoff <= 146L) radarShare = "B3";
        else radarShare = "B4";
        switch (radarShare) {
            case "B0" -> rampLevy = (upgradeFee * 7L) / 100L;
            case "B1" -> rampLevy = (upgradeFee * 17L) / 100L;
            case "B2" -> rampLevy = (upgradeFee * 35L) / 100L;
            case "B3" -> rampLevy = (upgradeFee * 44L) / 100L;
            default -> {
            }
        }
        return rampLevy;
    }

    // CurrencyRate fill level, busy from 91 percent
    public static String gaugeCurrencyRateFill(long sectorItems, long slottingFloor) {
        long slotDelta = (sectorItems * 100L) / Math.max(slottingFloor, 1L);
        if (slotDelta >= 100L) return "FULL";
        if (slotDelta >= 91L) return "BUSY";
        return "OPEN";
    }
}
