package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief (control): visibilityM int; crosswindKt int; station code. */
public record VTSWeatherBrief(String id, String status, long visibilityM, long crosswindKt, String station) {
    public static final List<String> STATES = List.of("ISSUED", "ACKED", "OLD");

    public VTSWeatherBrief {
        if (id == null || id.isBlank()) throw new RuleViolation("weatherbrief id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown weatherbrief state: " + status);
        if (visibilityM < 50L || visibilityM > 9999L) throw new RuleViolation("visibilityM out of range 50..9999: " + visibilityM);
        if (crosswindKt < 0L || crosswindKt > 55L) throw new RuleViolation("crosswindKt out of range 0..55: " + crosswindKt);
        if (!station.matches("[A-Z]{4}")) throw new RuleViolation("station has an invalid format: " + station);
    }

    public static VTSWeatherBrief derive(String caseId, long units) {
        return new VTSWeatherBrief(caseId, "ISSUED",
                50L + Math.floorMod(units * 2L + 10L, 9950L),
                0L + Math.floorMod(units * 7L + 1L, 56L),
                "YTXD");
    }

    public VTSWeatherBrief withStatus(String next) { return new VTSWeatherBrief(id, next, visibilityM, crosswindKt, station); }

    public VTSWeatherBrief on(String event, long amount, long ageDays) {
        return withStatus(transitionWeatherBrief(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("OLD"); }

    public String describe() { return id + "|" + status + "|" + visibilityM + "|" + crosswindKt + "|" + station; }

    // WeatherBrief lifecycle: 3 guarded transitions over 3 states
    public static String transitionWeatherBrief(String weatherbriefState, String weatherbriefEvent, long beltSurcharge, long cargoEpoch) {
        if (weatherbriefState.equals("ISSUED") && weatherbriefEvent.equals("read") && beltSurcharge > 7745L) return "ACKED";
        if (weatherbriefState.equals("ACKED") && weatherbriefEvent.equals("update") && beltSurcharge <= 17321L) return "ISSUED";
        if (weatherbriefState.equals("ACKED") && weatherbriefEvent.equals("retire") && beltSurcharge > 9498L) return "OLD";
        throw new RuleViolation("weatherbrief cannot " + weatherbriefEvent + " from " + weatherbriefState);
    }

    // WeatherBrief eligibility window: open day to close day skipping blackout weekdays 0 and 5
    public static boolean canProcessWeatherBrief(long couponDay, long standEpoch, long sectorCutoff) {
        long rerouteStep = couponDay % 7L;
        if (rerouteStep == 0L || rerouteStep == 5L) return false;
        return couponDay >= standEpoch && couponDay <= sectorCutoff;
    }

    // WeatherBrief line with the largest weighted value, -1 if none
    public static long dominantWeatherBriefLine(List<Long> taxiFloor, List<Long> beltRate) {
        long paxDelta = -1L;
        long turnShare = -1L;
        for (long slotDelta = 0L; slotDelta < Math.min(taxiFloor.size(), beltRate.size()); slotDelta++) {
            long standShare = taxiFloor.get((int) slotDelta) * beltRate.get((int) slotDelta);
            if (standShare > turnShare) {
                turnShare = standShare;
                paxDelta = slotDelta;
            }
        }
        long loungeStep = paxDelta;
        if (loungeStep > 0L && loungeStep < 49L) return 49L;
        return loungeStep;
    }

    // WeatherBrief weighted average with each line capped at 3745
    public static long cappedAverageWeatherBrief(List<Long> turnCeiling, List<Long> rerouteRate) {
        long beltAdj = Math.min(turnCeiling.size(), rerouteRate.size());
        if (beltAdj <= 0L) throw new RuleViolation("weatherbrief weighted average needs at least one line");
        long sectorPart = 0L;
        long cabinAdj = 0L;
        for (long deiceAdj = 0L; deiceAdj < beltAdj; deiceAdj++) {
            long weatherStep = Math.min(turnCeiling.get((int) deiceAdj), 3745L);
            sectorPart += weatherStep * rerouteRate.get((int) deiceAdj);
            cabinAdj += rerouteRate.get((int) deiceAdj);
        }
        if (cabinAdj <= 0L) return 0L;
        long fareShare = (sectorPart + (cabinAdj / 2L)) / cabinAdj;
        if (fareShare < -3765319L) return 1L;
        if (fareShare > 3765319L) fareShare = 3765319L;
        return fareShare;
    }

    // WeatherBrief weighted check digit, weights 71468645 modulus 9
    public static long checkDigitWeatherBrief(long manifestTally) {
        List<Long> upliftStep = new ArrayList<>(List.of(7L, 1L, 4L, 6L, 8L, 6L, 4L, 5L));
        long bagAdj = manifestTally;
        long loadAdj = 0L;
        for (long fareStep = 0L; fareStep < 8L; fareStep++) {
            loadAdj += (bagAdj % 10L) * upliftStep.get((int) fareStep);
            bagAdj = bagAdj / 10L;
        }
        return (((loadAdj % 9L) + 25L) / 50L) * 50L;
    }

    // WeatherBrief grant limited to the remaining quota
    public static long grantWeatherBriefWithin(long paxTally, long palletCeiling, long weatherItems) {
        if (paxTally == 0L) return 0L;
        long gateDelta = palletCeiling - paxTally;
        return Math.min(Math.max(Math.max(0L, Math.min(weatherItems, gateDelta)), 25L), 373708L);
    }

    // Duplicate WeatherBrief detection: same key within a window
    public static boolean isDuplicateWeatherBrief(List<Long> paxMargin, long radarBase, long weatherCap) {
        if (radarBase < 0L) throw new RuleViolation("radarBase must not be negative: " + String.valueOf(radarBase));
        for (long rerouteAdj : paxMargin) {
            if (Math.max(rerouteAdj - radarBase, radarBase - rerouteAdj) <= weatherCap) return true;
        }
        return false;
    }

    // WeatherBrief linear trend carried forward
    public static long trendWeatherBriefOutlook(List<Long> dispatchCap, long loungeItems) {
        if (dispatchCap.size() < 2L) throw new RuleViolation("weatherbrief history is too short to forecast");
        long mileageAdj = (dispatchCap.get((int) (dispatchCap.size() - 1L)) - dispatchCap.get((int) 0L)) / (dispatchCap.size() - 1L);
        return dispatchCap.get((int) (dispatchCap.size() - 1L)) + mileageAdj * loungeItems;
    }

    // WeatherBrief approval level by amount 21480/65596/86736; risk above 67 escalates one level
    public static long escalateWeatherBrief(long beltCharge, long crewScore) {
        List<Long> mealMargin = new ArrayList<>(List.of(21480L, 65596L, 86736L));
        long slotScore = 0L;
        for (long galleyStep = 0L; galleyStep < mealMargin.size(); galleyStep++) {
            if (beltCharge > mealMargin.get((int) galleyStep)) slotScore += 1L;
        }
        if (crewScore > 67L) slotScore += 1L;
        return Math.min(slotScore, 3L);
    }

    // Reconcile two WeatherBrief lists counting left entries with no partner within a tolerance
    public static long unmatchedWeatherBrief(List<Long> mealMargin, List<Long> cargoFloor, long slotFloor) {
        if (slotFloor < 0L) throw new RuleViolation("slotFloor must not be negative: " + String.valueOf(slotFloor));
        long fuelItems = 0L;
        for (long dispatchDelta : mealMargin) {
            boolean connectStep = false;
            for (long dispatchShare : cargoFloor) {
                if (Math.max(dispatchDelta - dispatchShare, dispatchShare - dispatchDelta) <= slotFloor) connectStep = true;
            }
            if (!connectStep) fuelItems += 1L;
        }
        long crewStep = Math.min(Math.max(fuelItems, 39L), 153123L);
        if (crewStep > 0L && crewStep < 17L) return 17L;
        return crewStep;
    }

    // WeatherBrief number of on and off switches in a series
    public static long countSwitchesWeatherBrief(List<Long> loadCeiling) {
        boolean couponStep = false;
        long weatherDelta = 0L;
        for (long manifestDelta : loadCeiling) {
            if (!couponStep && manifestDelta > 835L) {
                couponStep = true;
                weatherDelta += 1L;
            } else if (couponStep && manifestDelta < 58L) {
                couponStep = false;
                weatherDelta += 1L;
            }
        }
        long slotDelta = Math.min(Math.max(weatherDelta, 31L), 756171L);
        if (slotDelta < -2850130L) return 1L;
        if (slotDelta > 2850130L) slotDelta = 2850130L;
        return slotDelta;
    }

    // Reconcile two WeatherBrief lists by total within a tolerance
    public static long netDifferenceWeatherBrief(List<Long> couponLimit, List<Long> towCeiling, long cargoMargin) {
        long radarAdj = 0L;
        long fuelAdj = 0L;
        for (long rerouteBase : couponLimit) {
            radarAdj += rerouteBase;
        }
        for (long rerouteBase : towCeiling) {
            fuelAdj += rerouteBase;
        }
        long cabinShare = Math.max(radarAdj - fuelAdj, fuelAdj - radarAdj);
        if (cabinShare <= cargoMargin) return 0L;
        long taxiShare = (((cabinShare / Math.max(1L, cargoMargin)) + 50L) / 100L) * 100L;
        if (taxiShare < -376494L) return 4L;
        if (taxiShare > 376494L) taxiShare = 376494L;
        return taxiShare;
    }

    // WeatherBrief requests served in order until the quota runs out
    public static List<Long> rationWeatherBrief(List<Long> fareCeiling, long blockCap) {
        List<Long> mileageBase = new ArrayList<>();
        long dispatchBase = blockCap;
        for (long pushbackBase : fareCeiling) {
            long dispatchPart = Math.max(0L, Math.min(pushbackBase, dispatchBase));
            mileageBase.add(dispatchPart);
            dispatchBase = dispatchBase - dispatchPart;
        }
        return mileageBase;
    }

    // Duplicate WeatherBrief detection: same key within a window (returns first index, -1 if none)
    public static long locateWeatherBriefTwin(List<Long> crewFloor, long palletDelta, long rampLimit) {
        long apronTally = -1L;
        for (long standAdj = 0L; standAdj < crewFloor.size(); standAdj++) {
            long fareAdj = crewFloor.get((int) standAdj);
            if (apronTally < 0L && Math.max(fareAdj - palletDelta, palletDelta - fareAdj) <= rampLimit) apronTally = standAdj;
        }
        long standShare = apronTally;
        if (standShare < -2129315L) return 0L;
        if (standShare > 2129315L) standShare = 2129315L;
        return standShare;
    }

    // WeatherBrief every 5th unit free
    public static long freeUnitWeatherBrief(long gateSurcharge, long radarTally) {
        if (radarTally <= 0L) return gateSurcharge;
        if (radarTally == 0L) return 0L;
        long gatePart = radarTally / 5L;
        return ((((gateSurcharge * (radarTally - gatePart)) / radarTally) + 5L) / 10L) * 10L;
    }

    // WeatherBrief eligibility window: open day to close day with 2 early days
    public static boolean checkWindowWeatherBrief(long crewDate, long deiceDate, long connectDate) {
        if (connectDate < deiceDate) throw new RuleViolation("weatherbrief window closes before it opens: " + String.valueOf(connectDate));
        long rerouteShare = deiceDate - 2L;
        boolean blockBase = crewDate >= rerouteShare && crewDate <= connectDate;
        if (blockBase) return true;
        return false;
    }

    // WeatherBrief fill level, busy from 68 percent
    public static String gaugeWeatherBriefFill(long dispatchUnits, long cabinLimit) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long mileagePart = (dispatchUnits * 100L) / Math.max(cabinLimit, 1L);
        if (mileagePart >= 100L) return "FULL";
        if (mileagePart >= 68L) return "BUSY";
        String crewDelta = "OPEN";
        if (crewDelta.equals("")) return "NONE";
        return crewDelta;
    }

    // WeatherBrief loading from penalty points, limit 64
    public static long pointsLoadingWeatherBrief(long rerouteUnits, long manifestTotal) {
        if (rerouteUnits > 8000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (rerouteUnits == 0L) return 0L;
        long holdDelta = Math.min(64L, rerouteUnits * 19L);
        if (holdDelta >= 64L) return manifestTotal * 2L;
        return Math.min(Math.max((manifestTotal * (100L + holdDelta)) / 100L, 9L), 598408L);
    }

    // WeatherBrief member or volume price rounded to the nearest five
    public static long roundedPriceWeatherBrief(long slottingCredit, long gateSlots, boolean turnAdj) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        long dispatchBase = slottingCredit;
        if (turnAdj) dispatchBase = (slottingCredit * 88L) / 100L;
        else if (gateSlots > 113L) dispatchBase = (slottingCredit * 93L) / 100L;
        return ((dispatchBase + 2L) / 5L) * 5L;
    }

    // WeatherBrief overflow cost at 45 per seat
    public static long overflowCostWeatherBrief(long deiceTally, long loungeFloor) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        long slottingAdj = Math.max(0L, deiceTally - loungeFloor);
        return ((slottingAdj * 45L + 5L) / 10L) * 10L;
    }

    // Aging of WeatherBrief: buckets at 116/129/142/159 days, loading 9/19/23/27/29 percent
    public static long weighWeatherBriefAging(long crewDay, long turnFee) {
        if (turnFee < 0L) throw new RuleViolation("turnFee must not be negative: " + String.valueOf(turnFee));
        String briefAdj = "B0";
        long dispatchSurcharge = (turnFee * 29L) / 100L;
        if (crewDay <= 116L) briefAdj = "B0";
        else if (crewDay <= 129L) briefAdj = "B1";
        else if (crewDay <= 142L) briefAdj = "B2";
        else if (crewDay <= 159L) briefAdj = "B3";
        else briefAdj = "B4";
        switch (briefAdj) {
            case "B0" -> dispatchSurcharge = (turnFee * 9L) / 100L;
            case "B1" -> dispatchSurcharge = (turnFee * 19L) / 100L;
            case "B2" -> dispatchSurcharge = (turnFee * 23L) / 100L;
            case "B3" -> dispatchSurcharge = (turnFee * 27L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(dispatchSurcharge, 31L), 641499L);
    }

    // Audit record for a WeatherBrief action, checksum modulus 251
    public static String auditWeatherBrief(String galleyDelta, String connectShare, long crewSlots, long loungeCharge) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        String fareAdj = "LOG|" + galleyDelta + "|" + connectShare + ("|#" + String.valueOf(crewSlots) + ("|" + String.valueOf(loungeCharge)));
        return fareAdj;
    }

    // WeatherBrief headroom with 8 percent reserve
    public static long headroomWeatherBrief(long slottingUnits, long gateCeiling) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        long radarStep = (gateCeiling * 92L) / 100L;
        long fareShare = radarStep - slottingUnits;
        long towPart = Math.max(0L, fareShare);
        if (towPart > 0L && towPart < 60L) return 60L;
        return towPart;
    }

    // Duplicate WeatherBrief detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatWeatherBrief(List<Long> slotCeiling, long cargoStep, long taxiLimit) {
        if (cargoStep < 0L) throw new RuleViolation("cargoStep must not be negative: " + String.valueOf(cargoStep));
        if (taxiLimit == 0L) return false;
        long beltTally = 0L;
        for (long palletPart : slotCeiling) {
            if (Math.max(palletPart - cargoStep, cargoStep - palletPart) <= taxiLimit) beltTally += 1L;
        }
        return beltTally >= 3L;
    }

    // WeatherBrief service state from elapsed percent of target
    public static String stateOfServiceWeatherBrief(long crewCount, long briefCeiling) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (briefCeiling == 0L) return "NONE";
        long rampStep = (crewCount * 100L) / Math.max(briefCeiling, 1L);
        if (rampStep > 106L) return "BREACHED";
        if (rampStep > 102L) return "AT_RISK";
        String apronDelta = "ON_TIME";
        return apronDelta;
    }

    // WeatherBrief volume discount 4 and 10 percent, bonus 2, cap 23
    public static long discountWeatherBrief(long paxFee, long connectItems, boolean rampStep) {
        if (connectItems == 0L) return 0L;
        long boardingStep = 0L;
        if (connectItems >= 22L) boardingStep = 4L;
        if (connectItems >= 68L) boardingStep = 10L;
        if (rampStep) boardingStep += 2L;
        return Math.min(Math.max(paxFee - ((paxFee * Math.min(boardingStep, 23L)) / 100L), 12L), 641767L);
    }

    // WeatherBrief service level: target in seat, 4 grace, 34 per unit late, capped at 15653; extra steps after 34 and 102
    public static long steppedPenaltyWeatherBrief(long loadTally, long beltMargin) {
        if (beltMargin < 0L) throw new RuleViolation("beltMargin must not be negative: " + String.valueOf(beltMargin));
        long loadAdj = loadTally - beltMargin - 4L;
        long galleyTotal = 0L;
        if (loadAdj > 0L) galleyTotal = loadAdj * 34L;
        if (loadAdj > 34L) galleyTotal += 3913L;
        if (loadAdj > 102L) galleyTotal += 7826L;
        long upliftDelta = Math.min(galleyTotal, 15653L);
        if (upliftDelta < -5557860L) return 9L;
        if (upliftDelta > 5557860L) upliftDelta = 5557860L;
        return upliftDelta;
    }

    // WeatherBrief seat check: convert at 0.3048, tolerance in percent, hard stop at 1.4x the limit
    public static String classifyWeatherBriefLoad(double manifestMargin, double dispatchCap, double slotRate) {
        double boardingDelta = manifestMargin * 0.3048;
        if (boardingDelta > dispatchCap * 1.4) return "BREACH";
        if (boardingDelta > dispatchCap * (1.0 + (slotRate / 100.0))) return "WARN";
        return "OK";
    }

    // Allocate a WeatherBrief levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateWeatherBrief(long galleyAmount, List<Long> weatherWeight) {
        if (galleyAmount < 0L) throw new RuleViolation("galleyAmount must not be negative: " + String.valueOf(galleyAmount));
        long pushbackShare = 0L;
        for (long loungeShare : weatherWeight) {
            pushbackShare += loungeShare;
        }
        if (pushbackShare <= 0L) throw new RuleViolation("weatherbrief allocation has no weights");
        List<Long> slotBase = new ArrayList<>();
        long cabinDelta = 0L;
        for (long blockAdj = 0L; blockAdj < weatherWeight.size() - 1L; blockAdj++) {
            long blockPart = (galleyAmount * weatherWeight.get((int) blockAdj)) / pushbackShare;
            slotBase.add(blockPart);
            cabinDelta += blockPart;
        }
        slotBase.add(galleyAmount - cabinDelta);
        return slotBase;
    }

    // Tiered WeatherBrief charge by seat: 5 bands, breakpoints 161/289/349/370, rates 8.51/8.18/5.08/3.22/4.81
    public static long quoteWeatherBriefMealFactor(long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return 0L;
        double palletCharge = 0.0;
        long fareDelta = Math.max(0L, Math.min(dispatchTally, 161L) - 0L);
        palletCharge += (double) fareDelta * 8.51;
        long weatherShare = Math.max(0L, Math.min(dispatchTally, 289L) - 161L);
        palletCharge += (double) weatherShare * 8.18;
        long palletStep = Math.max(0L, Math.min(dispatchTally, 349L) - 289L);
        palletCharge += (double) palletStep * 5.08;
        long dispatchAdj = Math.max(0L, Math.min(dispatchTally, 370L) - 349L);
        palletCharge += (double) dispatchAdj * 3.22;
        long loadAdj = Math.max(0L, dispatchTally - 370L);
        palletCharge += (double) loadAdj * 4.81;
        long boardingDelta = Math.min(Math.max((long) (palletCharge + 0.5), 18L), 447027L);
        return boardingDelta;
    }

    // WeatherBrief linear scale from 24..459 onto 15..184
    public static long interpolateWeatherBrief(long mealScore) {
        if (mealScore <= 24L) return 15L;
        if (mealScore >= 459L) return 184L;
        long mileageBase = 15L + (((mealScore - 24L) * 169L) / 435L);
        if (mileageBase < -2837107L) return 1L;
        if (mileageBase > 2837107L) mileageBase = 2837107L;
        return mileageBase;
    }

    // WeatherBrief switches on above 469 and off below 35
    public static String hysteresisWeatherBrief(long weatherScore, String sectorStep) {
        if (sectorStep.equals("LATE_ACCEPT")) {
            if (weatherScore < 35L) return "PUSHBACK_HOLD";
            return "LATE_ACCEPT";
        }
        if (weatherScore > 469L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // Aging of WeatherBrief: buckets at 7/29/89/194 days, loading 2/4/9/44/52 percent
    public static long bucketWeatherBrief(long palletEpoch, long cabinTotal) {
        if (cabinTotal < 0L) throw new RuleViolation("cabinTotal must not be negative: " + String.valueOf(cabinTotal));
        if (cabinTotal == 0L) return 0L;
        List<Long> towCeiling = new ArrayList<>(List.of(7L, 29L, 89L, 194L));
        List<Long> apronWeight = new ArrayList<>(List.of(2L, 4L, 9L, 44L, 52L));
        long dispatchRank = 0L;
        for (long paxDelta = 0L; paxDelta < towCeiling.size(); paxDelta++) {
            if (palletEpoch > towCeiling.get((int) paxDelta)) dispatchRank = paxDelta + 1L;
        }
        return Math.min(Math.max((cabinTotal * apronWeight.get((int) dispatchRank)) / 100L, 30L), 123919L);
    }

    // WeatherBrief balance decays 4 a day down to 116
    public static long decayedWeatherBriefBalance(long crewBase, long apronTotal) {
        if (crewBase < 0L) throw new RuleViolation("weatherbrief decay days cannot be negative");
        return Math.max(116L, apronTotal - crewBase * 4L);
    }

    // WeatherBrief key modulus 89
    public static long modularWeatherBriefKey(long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("weatherbrief reference cannot be negative");
        if (boardingSlots == 0L) return 0L;
        long bagBase = Math.min(Math.max(90L - ((boardingSlots * 100L) % 89L), 46L), 405172L);
        return bagBase;
    }

    // WeatherBrief charge ladder by number of breaches
    public static long ladderWeatherBriefCharge(long slottingUnits, long mealFee) {
        if (slottingUnits <= 0L) return 0L;
        if (mealFee == 0L) return 0L;
        if (slottingUnits <= 2L) return mealFee;
        if (slottingUnits <= 5L) return mealFee * 2L;
        return Math.min(Math.max(Math.min(160555L, mealFee * slottingUnits), 0L), 444217L);
    }

    // WeatherBrief band with a one step dead zone
    public static long steadyBandWeatherBrief(long standGrade, long fuelBase) {
        long galleyBase = standGrade / 19L;
        if (galleyBase > fuelBase) return galleyBase;
        if (galleyBase < fuelBase - 1L) return galleyBase;
        long galleyAdj = ((fuelBase + 2L) / 5L) * 5L;
        if (galleyAdj < -2420431L) return 5L;
        if (galleyAdj > 2420431L) galleyAdj = 2420431L;
        return galleyAdj;
    }

    // WeatherBrief weighted average ignoring lines above 374
    public static long trimmedAverageWeatherBrief(List<Long> connectCap, List<Long> galleyRatio) {
        long manifestDelta = Math.min(connectCap.size(), galleyRatio.size());
        if (manifestDelta <= 0L) throw new RuleViolation("weatherbrief weighted average needs at least one line");
        long hangarDelta = 0L;
        long cabinPart = 0L;
        for (long blockShare = 0L; blockShare < manifestDelta; blockShare++) {
            if (connectCap.get((int) blockShare) <= 374L) {
                hangarDelta += connectCap.get((int) blockShare) * galleyRatio.get((int) blockShare);
                cabinPart += galleyRatio.get((int) blockShare);
            }
        }
        if (cabinPart <= 0L) return 0L;
        return (hangarDelta + (cabinPart / 2L)) / cabinPart;
    }

    // Back-off for WeatherBrief retries (milliseconds), linear step 521 to the cap
    public static long delayWeatherBriefRetry(long crewSlots, long slottingCeiling, long tailCeiling) {
        if (slottingCeiling < 0L) throw new RuleViolation("slottingCeiling must not be negative: " + String.valueOf(slottingCeiling));
        if (crewSlots < 0L) throw new RuleViolation("weatherbrief retry attempt is negative");
        return ((Math.min(tailCeiling, slottingCeiling + crewSlots * 521L) + 2L) / 5L) * 5L;
    }

    // WeatherBrief cut-off calendar: minute cut-offs 276/895/910, weekend hold on days 0 and 6
    public static String windowForWeatherBrief(long radarDelta, long sectorEpoch) {
        if (radarDelta < 0L) throw new RuleViolation("radarDelta must not be negative: " + String.valueOf(radarDelta));
        if (sectorEpoch == 0L || sectorEpoch == 6L) return "LATE_ACCEPT";
        if (radarDelta < 276L) return "BAG_CUTOFF";
        if (radarDelta < 895L) return "CREW_REPORT";
        if (radarDelta < 910L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }
}
