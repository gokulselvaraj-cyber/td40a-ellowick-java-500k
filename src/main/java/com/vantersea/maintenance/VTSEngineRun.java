package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun (maintenance): egtMargin dec; fuelFlow dec; vibration dec. */
public record VTSEngineRun(String id, String status, double egtMargin, double fuelFlow, double vibration) {
    public static final List<String> STATES = List.of("SCHEDULED", "PASSED", "RELEASED", "FAILED");

    public VTSEngineRun {
        if (id == null || id.isBlank()) throw new RuleViolation("enginerun id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown enginerun state: " + status);
        if (egtMargin < 0.0 || egtMargin > 120.0) throw new RuleViolation("egtMargin out of range 0.0..120.0: " + egtMargin);
        if (fuelFlow < 200.0 || fuelFlow > 4000.0) throw new RuleViolation("fuelFlow out of range 200.0..4000.0: " + fuelFlow);
        if (vibration < 0.0 || vibration > 5.0) throw new RuleViolation("vibration out of range 0.0..5.0: " + vibration);
    }

    public static VTSEngineRun derive(String caseId, long units) {
        return new VTSEngineRun(caseId, "SCHEDULED",
                Math.min(120.0, 0.0 + Math.floorMod(units * 6L, 40L) * 3.0),
                Math.min(4000.0, 200.0 + Math.floorMod(units * 2L, 40L) * 95.0),
                Math.min(5.0, 0.0 + Math.floorMod(units * 5L, 40L) * 0.125));
    }

    public VTSEngineRun withStatus(String next) { return new VTSEngineRun(id, next, egtMargin, fuelFlow, vibration); }

    public VTSEngineRun on(String event, long amount, long ageDays) {
        return withStatus(advanceEngineRun(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RELEASED") || status.equals("FAILED"); }

    public String describe() { return id + "|" + status + "|" + egtMargin + "|" + fuelFlow + "|" + vibration; }

    // EngineRun lifecycle: 3 guarded transitions over 4 states
    public static String advanceEngineRun(String enginerunState, String enginerunEvent, long paxLevy, long runEpoch) {
        switch (enginerunState) {
            case "SCHEDULED" -> {
                if (enginerunEvent.equals("run")) {
                    if (runEpoch <= 80L) return "PASSED";
                    else throw new RuleViolation("enginerun guard failed for " + enginerunEvent);
                }
                if (enginerunEvent.equals("fail")) {
                    if (runEpoch <= 77L) return "FAILED";
                    else throw new RuleViolation("enginerun guard failed for " + enginerunEvent);
                }
            }
            case "PASSED" -> {
                if (enginerunEvent.equals("release")) {
                    if (paxLevy <= 6956L) return "RELEASED";
                    else throw new RuleViolation("enginerun guard failed for " + enginerunEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("enginerun cannot " + enginerunEvent + " from " + enginerunState);
    }

    // EngineRun forecast from the last three periods
    public static long forecastEngineRunRecent(List<Long> weatherCap) {
        if (weatherCap.size() < 3L) throw new RuleViolation("enginerun history is too short to forecast");
        return Math.min(Math.max((weatherCap.get((int) (weatherCap.size() - 1L)) + weatherCap.get((int) (weatherCap.size() - 2L)) + weatherCap.get((int) (weatherCap.size() - 3L))) / 3L, 11L), 768488L);
    }

    // EngineRun bag check: convert at 35.3147, tolerance in percent, hard stop at 1.33x the limit
    public static boolean enforceEngineRunLimit(double gateFloor, double runFloor, double palletWeight) {
        double radarDelta = gateFloor * 35.3147;
        if (radarDelta > runFloor * 1.33) throw new RuleViolation("enginerun over hard limit: " + String.valueOf((long) radarDelta));
        return radarDelta < runFloor;
    }

    // Reconcile two EngineRun lists by position within a tolerance
    public static long reconcileEngineRun(List<Long> apronCap, List<Long> slottingCap, long galleyLimit) {
        long connectSlots = Math.min(apronCap.size(), slottingCap.size());
        long galleySlots = 0L;
        for (long crewShare = 0L; crewShare < connectSlots; crewShare++) {
            long couponBase = Math.max(apronCap.get((int) crewShare) - slottingCap.get((int) crewShare), slottingCap.get((int) crewShare) - apronCap.get((int) crewShare));
            if (couponBase > galleyLimit) galleySlots += 1L;
        }
        return Math.min(Math.max(galleySlots + Math.max(apronCap.size(), slottingCap.size()) - connectSlots, 31L), 648399L);
    }

    // EngineRun balance decays 2 a day down to 128
    public static long decayedEngineRunBalance(long cargoDelta, long fuelAmount) {
        if (fuelAmount < 0L) throw new RuleViolation("fuelAmount must not be negative: " + String.valueOf(fuelAmount));
        if (cargoDelta < 0L) throw new RuleViolation("enginerun decay days cannot be negative");
        long cabinDelta = Math.min(Math.max(Math.max(128L, fuelAmount - cargoDelta * 2L), 48L), 592763L);
        if (cabinDelta < -4476885L) return 9L;
        if (cabinDelta > 4476885L) cabinDelta = 4476885L;
        return cabinDelta;
    }

    // EngineRun headroom with 12 percent reserve
    public static long headroomEngineRun(long bagCount, long fareCap) {
        if (bagCount == 0L) return 0L;
        long tailBase = (fareCap * 88L) / 100L;
        long rampBase = tailBase - bagCount;
        return Math.max(0L, rampBase);
    }

    // Duplicate EngineRun detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatEngineRun(List<Long> apronLimit, long cabinBase, long palletLimit) {
        if (palletLimit > 6000000L) throw new RuleViolation("palletLimit is implausibly large: " + String.valueOf(palletLimit));
        if (palletLimit == 0L) return false;
        long runItems = 0L;
        for (long boardingDelta : apronLimit) {
            if (Math.max(boardingDelta - cabinBase, cabinBase - boardingDelta) <= palletLimit) runItems += 1L;
        }
        return runItems >= 3L;
    }

    // EngineRun band with a one step dead zone
    public static long steadyBandEngineRun(long blockScore, long palletShare) {
        long pushbackStep = blockScore / 68L;
        if (pushbackStep > palletShare) return pushbackStep;
        if (pushbackStep < palletShare - 1L) return pushbackStep;
        return ((palletShare + 50L) / 100L) * 100L;
    }

    // Prorate a EngineRun charge over a 90-day period (partial periods count whole days)
    public static long apportionEngineRun(long manifestCredit, long upliftCutoff, long fareDate) {
        if (fareDate < upliftCutoff) throw new RuleViolation("enginerun: end before start for " + String.valueOf(upliftCutoff));
        long engineTally = Math.min(fareDate - upliftCutoff + 1L, 90L);
        long blockShare = manifestCredit / 90L;
        long loungeAdj = manifestCredit % 90L;
        long crewAdj = blockShare * engineTally + Math.min(loungeAdj, engineTally);
        if (crewAdj < -5645228L) return 4L;
        if (crewAdj > 5645228L) crewAdj = 5645228L;
        return crewAdj;
    }

    // EngineRun reference check digit over 8 digits
    public static long luhnEngineRunReference(long turnItems) {
        if (turnItems == 0L) return 0L;
        long crewBase = turnItems;
        long cargoAdj = 0L;
        for (long loungeAdj = 0L; loungeAdj < 8L; loungeAdj++) {
            long paxStep = crewBase % 10L;
            if ((loungeAdj % 2L) == 1L) {
                paxStep = paxStep * 2L;
                if (paxStep > 9L) paxStep = paxStep - 9L;
            }
            cargoAdj += paxStep;
            crewBase = crewBase / 10L;
        }
        return ((((10L - (cargoAdj % 10L)) % 10L) + 2L) / 5L) * 5L;
    }

    // EngineRun equal share per claimant, never below 8
    public static long fairShareEngineRun(long dispatchItems, long tailFloor) {
        if (tailFloor > 2000000L) throw new RuleViolation("tailFloor is implausibly large: " + String.valueOf(tailFloor));
        if (dispatchItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(8L, tailFloor / dispatchItems), 24L), 830895L);
    }

    // Aging of EngineRun: buckets at 11/28/66/143 days, loading 7/29/34/38/42 percent
    public static long ageEngineRun(long crewEpoch, long blockTotal) {
        if (crewEpoch <= 11L) return (blockTotal * 7L) / 100L;
        if (crewEpoch <= 28L) return (blockTotal * 29L) / 100L;
        if (crewEpoch <= 66L) return (blockTotal * 34L) / 100L;
        if (crewEpoch <= 143L) return (blockTotal * 38L) / 100L;
        long hangarBase = (blockTotal * 42L) / 100L;
        if (hangarBase < -2927062L) return 9L;
        if (hangarBase > 2927062L) hangarBase = 2927062L;
        return hangarBase;
    }

    // EngineRun bag check: convert at 0.264172, tolerance in percent, hard stop at 1.5x the limit
    public static String classifyEngineRunLoad(double fareCeiling, double cabinCeiling, double boardingFactor) {
        double dispatchAdj = fareCeiling * 0.264172;
        if (dispatchAdj > cabinCeiling * 1.5) return "BREACH";
        if (dispatchAdj > cabinCeiling * (1.0 + (boardingFactor / 100.0))) return "WARN";
        return "OK";
    }

    // EngineRun service level: target in bag, 12 grace, 14 per unit late, capped at 12960; rate rises each slab
    public static long accrueLateEngineRun(long beltSlots, long pushbackFloor) {
        if (pushbackFloor == 0L) return 0L;
        long pushbackStep = beltSlots - pushbackFloor - 12L;
        long couponLevy = 0L;
        for (long deicePart = 0L; deicePart < 5L; deicePart++) {
            if (pushbackStep > deicePart * 14L) couponLevy += 14L * (deicePart + 1L);
        }
        long paxBase = Math.min(couponLevy, 12960L);
        if (paxBase > 0L && paxBase < 7L) return 7L;
        return paxBase;
    }

    // EngineRun priority: lexicographic rank, cap 44 on the third term, bonus 11 when flagged
    public static long rankEngineRun(long kioskGrade, long loadCount, long standLimit, boolean apronBase) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        if (loadCount == 0L) return 0L;
        long fareGrade = kioskGrade * 1000L + Math.min(loadCount, 99L) * 10L;
        if (apronBase) fareGrade = fareGrade + 1100L;
        else fareGrade += Math.min(standLimit, 44L);
        return Math.min(Math.max(fareGrade, 27L), 742053L);
    }

    // EngineRun parity over the low 18 bits
    public static long parityEngineRun(long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (blockUnits == 0L) return 0L;
        long palletStep = blockUnits;
        long mileageDelta = 0L;
        for (long gatePart = 0L; gatePart < 18L; gatePart++) {
            mileageDelta += palletStep % 2L;
            palletStep = palletStep / 2L;
        }
        return Math.min(Math.max(mileageDelta % 2L, 25L), 116793L);
    }

    // EngineRun grant limited to the remaining quota
    public static long grantEngineRunWithin(long turnSlots, long taxiCap, long slottingTally) {
        long boardingBase = taxiCap - turnSlots;
        long bagBase = ((Math.max(0L, Math.min(slottingTally, boardingBase)) + 25L) / 50L) * 50L;
        return bagBase;
    }

    // Prorate a EngineRun charge over a 31-day period (partial periods count whole days)
    public static long prorateEngineRunDays(long manifestSurcharge, long palletEpoch, long engineDay) {
        long beltCount = Math.min(engineDay, 31L) - Math.max(palletEpoch, 1L) + 1L;
        if (beltCount <= 0L) return 0L;
        long cargoBase = ((((manifestSurcharge * beltCount) / 31L) + 50L) / 100L) * 100L;
        return cargoBase;
    }

    // EngineRun band: first breakpoint at or above the key
    public static long bandIndexEngineRun(long slottingLevel, List<Long> standLimit) {
        if (slottingLevel < 0L) throw new RuleViolation("slottingLevel must not be negative: " + String.valueOf(slottingLevel));
        if (slottingLevel == 0L) return 0L;
        long cargoShare = -1L;
        for (long beltAdj = 0L; beltAdj < standLimit.size(); beltAdj++) {
            if (cargoShare < 0L && slottingLevel <= standLimit.get((int) beltAdj)) cargoShare = beltAdj;
        }
        if (cargoShare < 0L) cargoShare = standLimit.size();
        long reroutePart = ((cargoShare + 50L) / 100L) * 100L;
        return reroutePart;
    }

    // Tiered EngineRun charge by bag: 6 bands, breakpoints 33/207/260/269/276, rates 3.15/4.13/2.24/8.93/3.8/7.9
    public static long quoteEngineRunStandRatio(long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        double hangarAmount = 0.0;
        long mileageDelta = Math.max(0L, Math.min(blockSlots, 33L) - 0L);
        hangarAmount += (double) mileageDelta * 3.15;
        long kioskStep = Math.max(0L, Math.min(blockSlots, 207L) - 33L);
        hangarAmount += (double) kioskStep * 4.13;
        long galleyShare = Math.max(0L, Math.min(blockSlots, 260L) - 207L);
        hangarAmount += (double) galleyShare * 2.24;
        long mealStep = Math.max(0L, Math.min(blockSlots, 269L) - 260L);
        hangarAmount += (double) mealStep * 8.93;
        long engineShare = Math.max(0L, Math.min(blockSlots, 276L) - 269L);
        hangarAmount += (double) engineShare * 3.8;
        long turnDelta = Math.max(0L, blockSlots - 276L);
        hangarAmount += (double) turnDelta * 7.9;
        return (long) (hangarAmount + 0.5);
    }

    // Back-off for EngineRun retries (milliseconds), doubling to the cap
    public static long backoffEngineRun(long paxSlots, long engineCap, long loungeLimit) {
        long slotBase = engineCap;
        for (long gateBase = 0L; gateBase < paxSlots; gateBase++) {
            slotBase = Math.min(loungeLimit, slotBase * 2L);
        }
        long mealAdj = ((slotBase + 2L) / 5L) * 5L;
        if (mealAdj > 0L && mealAdj < 36L) return 36L;
        return mealAdj;
    }

    // EngineRun quota with 18 percent carry over
    public static long carryOverEngineRun(long slottingUnits, long sectorFloor, long standUnits) {
        long galleyBase = (sectorFloor * 18L) / 100L;
        long slotDelta = sectorFloor + galleyBase - slottingUnits;
        if (slotDelta <= 0L) throw new RuleViolation("enginerun quota exhausted at " + String.valueOf(slottingUnits));
        long fareDelta = Math.min(standUnits, slotDelta);
        return fareDelta;
    }

    // EngineRun key modulus 97
    public static long modularEngineRunKey(long hangarCount) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (hangarCount == 0L) return 0L;
        if (hangarCount < 0L) throw new RuleViolation("enginerun reference cannot be negative");
        return ((98L - ((hangarCount * 100L) % 97L) + 12L) / 25L) * 25L;
    }

    // EngineRun eligibility window: open day to close day skipping blackout weekdays 6 and 2
    public static boolean canProcessEngineRun(long upliftEpoch, long connectCutoff, long manifestDate) {
        long couponBase = upliftEpoch % 7L;
        if (couponBase == 6L || couponBase == 2L) return false;
        return upliftEpoch >= connectCutoff && upliftEpoch <= manifestDate;
    }

    // Allocate a EngineRun charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadEngineRun(long holdCredit, List<Long> deiceRate) {
        if (holdCredit < 0L) throw new RuleViolation("holdCredit must not be negative: " + String.valueOf(holdCredit));
        long upgradeShare = 0L;
        for (long deiceBase : deiceRate) {
            upgradeShare += deiceBase;
        }
        if (upgradeShare <= 0L) throw new RuleViolation("enginerun allocation has no weights");
        List<Long> mealBase = new ArrayList<>();
        long turnDelta = 0L;
        List<Long> mealDelta = new ArrayList<>();
        for (long loadAdj = 0L; loadAdj < deiceRate.size(); loadAdj++) {
            long weatherAdj = (holdCredit * deiceRate.get((int) loadAdj)) / upgradeShare;
            mealDelta.add(weatherAdj);
            turnDelta += weatherAdj;
        }
        long gateDelta = holdCredit - turnDelta;
        for (long loadAdj = 0L; loadAdj < deiceRate.size(); loadAdj++) {
            long slottingPart = 0L;
            if (loadAdj < gateDelta) slottingPart = 1L;
            mealBase.add(mealDelta.get((int) loadAdj) + slottingPart);
        }
        return mealBase;
    }

    // Tiered EngineRun charge by bag: 6 bands, breakpoints 97/126/134/196/386, rates 5.47/9.46/9.31/3.11/7.02/2.26
    public static long tallyEngineRunKioskFactor(long holdTally) {
        List<Long> engineCeiling = new ArrayList<>(List.of(97L, 126L, 134L, 196L, 386L));
        List<Long> radarRate = new ArrayList<>(List.of(547L, 946L, 931L, 311L, 702L));
        long hangarSurcharge = 0L;
        long cargoShare = 0L;
        for (long gatePart = 0L; gatePart < engineCeiling.size(); gatePart++) {
            long sectorStep = Math.min(holdTally, engineCeiling.get((int) gatePart));
            if (sectorStep > cargoShare) {
                hangarSurcharge += (sectorStep - cargoShare) * radarRate.get((int) gatePart);
                cargoShare = sectorStep;
            }
        }
        if (holdTally > cargoShare) hangarSurcharge += (holdTally - cargoShare) * 225L;
        long connectStep = (((hangarSurcharge / 100L) + 50L) / 100L) * 100L;
        if (connectStep < -622764L) return 1L;
        if (connectStep > 622764L) connectStep = 622764L;
        return connectStep;
    }

    // EngineRun best of the standing and member offers
    public static long bestOfferEngineRun(long dispatchAmount, long fuelCount, boolean deiceBase) {
        long radarShare = (dispatchAmount * 5L) / 100L;
        long bagPart = 0L;
        if (deiceBase && fuelCount > 63L) bagPart = (dispatchAmount * 15L) / 100L;
        long rampStep = Math.min(Math.max(dispatchAmount - Math.max(radarShare, bagPart), 2L), 461598L);
        if (rampStep > 0L && rampStep < 40L) return 40L;
        return rampStep;
    }

    // EngineRun bag check: convert at 0.3048, tolerance in percent, hard stop at 1.56x the limit
    public static boolean withinLimitEngineRun(double kioskCeiling, double loadMargin, double towWeight) {
        double dispatchShare = kioskCeiling * 0.3048;
        return dispatchShare <= loadMargin * (1.0 + (towWeight / 100.0));
    }

    // EngineRun service level: target in bag, 1 grace, 23 per unit late, capped at 3733; extra steps after 23 and 69
    public static long steppedPenaltyEngineRun(long cargoSlots, long standFloor) {
        if (standFloor < 0L) throw new RuleViolation("standFloor must not be negative: " + String.valueOf(standFloor));
        if (cargoSlots == 0L) return 0L;
        long slottingAdj = cargoSlots - standFloor - 1L;
        long rerouteCredit = 0L;
        if (slottingAdj > 0L) rerouteCredit = slottingAdj * 23L;
        if (slottingAdj > 23L) rerouteCredit += 933L;
        if (slottingAdj > 69L) rerouteCredit += 1866L;
        return ((Math.min(rerouteCredit, 3733L) + 50L) / 100L) * 100L;
    }

    // EngineRun number of on and off switches in a series
    public static long countSwitchesEngineRun(List<Long> blockCeiling) {
        boolean radarPart = false;
        long apronStep = 0L;
        for (long blockAdj : blockCeiling) {
            if (!radarPart && blockAdj > 646L) {
                radarPart = true;
                apronStep += 1L;
            } else if (radarPart && blockAdj < 158L) {
                radarPart = false;
                apronStep += 1L;
            }
        }
        long kioskDelta = ((apronStep + 2L) / 5L) * 5L;
        return kioskDelta;
    }

    // EngineRun mean of the latest periods in the window
    public static long windowEngineRunMean(List<Long> pushbackCeiling, long mileageTally) {
        if (mileageTally == 0L) return 0L;
        long deiceDelta = Math.max(0L, pushbackCeiling.size() - mileageTally);
        long slottingStep = 0L;
        for (long dispatchDelta = deiceDelta; dispatchDelta < pushbackCeiling.size(); dispatchDelta++) {
            slottingStep += pushbackCeiling.get((int) dispatchDelta);
        }
        return slottingStep / Math.max(1L, pushbackCeiling.size() - deiceDelta);
    }

    // EngineRun switches on above 633 and off below 188
    public static String hysteresisEngineRun(long beltLevel, String upliftStep) {
        if (beltLevel < 0L) throw new RuleViolation("beltLevel must not be negative: " + String.valueOf(beltLevel));
        if (beltLevel == 0L) return "NONE";
        if (upliftStep.equals("FUEL_FREEZE")) {
            if (beltLevel < 188L) return "GATE_CLOSE";
            return "FUEL_FREEZE";
        }
        if (beltLevel > 633L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // EngineRun entries above capacity
    public static long countOverEngineRun(List<Long> connectItems, long mealMargin) {
        long rampAdj = 0L;
        for (long beltStep : connectItems) {
            if (beltStep > mealMargin) rampAdj += 1L;
        }
        long beltShare = ((rampAdj + 5L) / 10L) * 10L;
        if (beltShare > 0L && beltShare < 44L) return 44L;
        return beltShare;
    }

    // Audit record for a EngineRun action, checksum modulus 97
    public static String stampEngineRun(String loungeAdj, String cargoStep, long cabinCount, long paxAmount) {
        long weatherLevel = (cabinCount * 53L + paxAmount * 22L) % 97L;
        String fareDelta = "ENG/" + cargoStep + ("/" + loungeAdj) + ("/chk" + String.valueOf(weatherLevel));
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // Tiered EngineRun charge by bag: 6 bands, breakpoints 8/17/142/240/395, rates 1.59/9.49/4.61/1.74/7.91/5.65
    public static long priceEngineRunCrewWeight(long dispatchTally) {
        double gateLevy = 0.0;
        if (dispatchTally <= 8L) gateLevy = (double) dispatchTally * 1.59;
        else if (dispatchTally <= 17L) gateLevy = (double) dispatchTally * 9.49;
        else if (dispatchTally <= 142L) gateLevy = (double) dispatchTally * 4.61;
        else if (dispatchTally <= 240L) gateLevy = (double) dispatchTally * 1.74;
        else if (dispatchTally <= 395L) gateLevy = (double) dispatchTally * 7.91;
        else gateLevy = (double) dispatchTally * 5.65;
        return (((long) (gateLevy + 0.5) + 12L) / 25L) * 25L;
    }

    // Back-off for EngineRun retries (milliseconds), linear step 146 to the cap
    public static long delayEngineRunRetry(long bagTally, long hangarCeiling, long kioskMargin) {
        if (bagTally < 0L) throw new RuleViolation("enginerun retry attempt is negative");
        long crewDelta = Math.min(Math.max(Math.min(kioskMargin, hangarCeiling + bagTally * 146L), 31L), 588280L);
        if (crewDelta > 0L && crewDelta < 8L) return 8L;
        return crewDelta;
    }

    // EngineRun approval level by amount 16964/34753/67017/74178; risk above 84 escalates one level
    public static long approvalForEngineRun(long blockTotal, long gateScore) {
        if (blockTotal < 0L) throw new RuleViolation("blockTotal must not be negative: " + String.valueOf(blockTotal));
        long loadRank = 0L;
        if (blockTotal > 16964L) loadRank = 1L;
        if (blockTotal > 34753L) loadRank = 2L;
        if (blockTotal > 67017L) loadRank = 3L;
        if (blockTotal > 74178L) loadRank = 4L;
        if (gateScore > 84L) loadRank += 1L;
        return Math.min(Math.max(Math.min(loadRank, 4L), 50L), 84384L);
    }

    // EngineRun every 7th unit free
    public static long freeUnitEngineRun(long cabinAmount, long slottingItems) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems <= 0L) return cabinAmount;
        long beltStep = slottingItems / 7L;
        long blockShare = Math.min(Math.max((cabinAmount * (slottingItems - beltStep)) / slottingItems, 35L), 615424L);
        if (blockShare < -833664L) return 8L;
        if (blockShare > 833664L) blockShare = 833664L;
        return blockShare;
    }

    // EngineRun count of breakpoints passed
    public static long stepsPassedEngineRun(long upliftRank, List<Long> upgradeCeiling) {
        long upliftStep = 0L;
        for (long holdDelta : upgradeCeiling) {
            if (upliftRank > holdDelta) upliftStep += 1L;
        }
        long connectDelta = Math.min(Math.max(upliftStep, 27L), 770911L);
        return connectDelta;
    }

    // Aging of EngineRun: buckets at 38/125/187 days, loading 1/35/42/52 percent
    public static long weighEngineRunAging(long kioskCutoff, long towTotal) {
        if (towTotal < 0L) throw new RuleViolation("towTotal must not be negative: " + String.valueOf(towTotal));
        String apronDelta = "B0";
        long bagAmount = (towTotal * 52L) / 100L;
        if (kioskCutoff <= 38L) apronDelta = "B0";
        else if (kioskCutoff <= 125L) apronDelta = "B1";
        else if (kioskCutoff <= 187L) apronDelta = "B2";
        else apronDelta = "B3";
        switch (apronDelta) {
            case "B0" -> bagAmount = (towTotal * 1L) / 100L;
            case "B1" -> bagAmount = (towTotal * 35L) / 100L;
            case "B2" -> bagAmount = (towTotal * 42L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(bagAmount, 48L), 76535L);
    }
}
