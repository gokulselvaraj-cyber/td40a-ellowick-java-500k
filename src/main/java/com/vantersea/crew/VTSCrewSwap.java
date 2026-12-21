package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap (crew): swapFee money; notice int; bidPoints int. */
public record VTSCrewSwap(String id, String status, long swapFee, long notice, long bidPoints) {
    public static final List<String> STATES = List.of("OFFERED", "AGREED", "APPROVED", "WITHDRAWN");

    public VTSCrewSwap {
        if (id == null || id.isBlank()) throw new RuleViolation("crewswap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown crewswap state: " + status);
        if (swapFee < 0L || swapFee > 5000L) throw new RuleViolation("swapFee out of range 0..5000: " + swapFee);
        if (notice < 0L || notice > 72L) throw new RuleViolation("notice out of range 0..72: " + notice);
        if (bidPoints < 0L || bidPoints > 500L) throw new RuleViolation("bidPoints out of range 0..500: " + bidPoints);
    }

    public static VTSCrewSwap derive(String caseId, long units) {
        return new VTSCrewSwap(caseId, "OFFERED",
                0L + Math.floorMod(units * 8L + 28L, 5001L),
                0L + Math.floorMod(units * 2L + 15L, 73L),
                0L + Math.floorMod(units * 5L + 8L, 501L));
    }

    public VTSCrewSwap withStatus(String next) { return new VTSCrewSwap(id, next, swapFee, notice, bidPoints); }

    public VTSCrewSwap on(String event, long amount, long ageDays) {
        return withStatus(applyCrewSwapEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("APPROVED") || status.equals("WITHDRAWN"); }

    public String describe() { return id + "|" + status + "|" + swapFee + "|" + notice + "|" + bidPoints; }

    // CrewSwap lifecycle: 3 guarded transitions over 4 states
    public static String applyCrewSwapEvent(String crewswapState, String crewswapEvent, long crewSurcharge, long cabinCutoff) {
        if (cabinCutoff > 363L) throw new RuleViolation("crewswap expired after 363 days in " + crewswapState);
        switch (crewswapEvent) {
            case "accept" -> {
                if (crewswapState.equals("OFFERED")) return "AGREED";
            }
            case "approve" -> {
                if (crewswapState.equals("AGREED")) {
                    if (crewSurcharge <= 4489L) return "APPROVED";
                    else throw new RuleViolation("crewswap guard failed for " + crewswapEvent);
                }
            }
            case "withdraw" -> {
                if (crewswapState.equals("OFFERED")) {
                    if (crewSurcharge <= 2595L) return "WITHDRAWN";
                    else throw new RuleViolation("crewswap guard failed for " + crewswapEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("crewswap cannot " + crewswapEvent + " from " + crewswapState);
    }

    // Prorate a CrewSwap fee over a 28-day period (partial periods count whole days)
    public static long splitCrewSwapFee(long rerouteCredit, long slotEpoch, long kioskDate) {
        double gateRate = (double) rerouteCredit / 28.0;
        long hangarItems = Math.max(0L, Math.min(kioskDate, 28L) - slotEpoch + 1L);
        long blockShare = (long) (gateRate * (double) hangarItems + 0.5);
        if (blockShare < -1283498L) return 7L;
        if (blockShare > 1283498L) blockShare = 1283498L;
        return blockShare;
    }

    // CrewSwap priority: lexicographic rank, cap 23 on the third term, bonus 37 when flagged
    public static long rankCrewSwap(long palletScore, long weatherCount, long galleyLimit, boolean slotDelta) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        if (weatherCount == 0L) return 0L;
        long paxLevel = palletScore * 1000L + Math.min(weatherCount, 99L) * 10L;
        if (slotDelta) paxLevel = paxLevel + 3700L;
        else paxLevel += Math.min(galleyLimit, 23L);
        long loungeDelta = Math.min(Math.max(paxLevel, 31L), 536073L);
        return loungeDelta;
    }

    // CrewSwap best of the standing and member offers
    public static long bestOfferCrewSwap(long sectorLevy, long standUnits, boolean gateShare) {
        long mileageShare = (sectorLevy * 9L) / 100L;
        long kioskShare = 0L;
        if (gateShare && standUnits > 83L) kioskShare = (sectorLevy * 21L) / 100L;
        return Math.min(Math.max(sectorLevy - Math.max(mileageShare, kioskShare), 2L), 683742L);
    }

    // CrewSwap number of on and off switches in a series
    public static long countSwitchesCrewSwap(List<Long> turnMargin) {
        boolean dispatchShare = false;
        long galleyPart = 0L;
        for (long upgradeAdj : turnMargin) {
            if (!dispatchShare && upgradeAdj > 327L) {
                dispatchShare = true;
                galleyPart += 1L;
            } else if (dispatchShare && upgradeAdj < 10L) {
                dispatchShare = false;
                galleyPart += 1L;
            }
        }
        return galleyPart;
    }

    // CrewSwap final state after a series of readings
    public static String settledStateCrewSwap(List<Long> loungeFloor) {
        String holdStep = "GATE_CLOSE";
        for (long palletShare : loungeFloor) {
            if (palletShare >= 411L) holdStep = "LATE_ACCEPT";
            if (palletShare <= 285L) holdStep = "GATE_CLOSE";
        }
        return holdStep;
    }

    // Aging of CrewSwap: buckets at 18/89/139/140 days, loading 3/25/36/39/42 percent
    public static long bucketCrewSwap(long palletDate, long cargoAmount) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        List<Long> dispatchLimit = new ArrayList<>(List.of(18L, 89L, 139L, 140L));
        List<Long> bagWeight = new ArrayList<>(List.of(3L, 25L, 36L, 39L, 42L));
        long loadLevel = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < dispatchLimit.size(); dispatchDelta++) {
            if (palletDate > dispatchLimit.get((int) dispatchDelta)) loadLevel = dispatchDelta + 1L;
        }
        return (cargoAmount * bagWeight.get((int) loadLevel)) / 100L;
    }

    // CrewSwap litre check: convert at 0.45359, tolerance in percent, hard stop at 1.43x the limit
    public static String classifyCrewSwapLoad(double fareMargin, double towCap, double turnRatio) {
        double paxShare = fareMargin * 0.45359;
        if (paxShare > towCap * 1.43) return "BREACH";
        if (paxShare > towCap * (1.0 + (turnRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CrewSwap headroom with 14 percent reserve
    public static long headroomCrewSwap(long boardingTally, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        long kioskShare = (fuelCeiling * 86L) / 100L;
        long mileageBase = kioskShare - boardingTally;
        return Math.max(0L, mileageBase);
    }

    // CrewSwap forecast from the last three periods
    public static long forecastCrewSwapRecent(List<Long> rerouteMargin) {
        if (rerouteMargin.size() < 3L) throw new RuleViolation("crewswap history is too short to forecast");
        long upliftPart = ((((rerouteMargin.get((int) (rerouteMargin.size() - 1L)) + rerouteMargin.get((int) (rerouteMargin.size() - 2L)) + rerouteMargin.get((int) (rerouteMargin.size() - 3L))) / 3L) + 5L) / 10L) * 10L;
        if (upliftPart > 0L && upliftPart < 49L) return 49L;
        return upliftPart;
    }

    // CrewSwap index of the nearest reference point
    public static long nearestCrewSwapPoint(long rerouteRank, List<Long> upliftMargin) {
        if (rerouteRank == 0L) return 0L;
        long towBase = 1000000000L;
        long couponShare = -1L;
        for (long galleyStep = 0L; galleyStep < upliftMargin.size(); galleyStep++) {
            long dispatchDelta = Math.max(rerouteRank - upliftMargin.get((int) galleyStep), upliftMargin.get((int) galleyStep) - rerouteRank);
            if (dispatchDelta < towBase) {
                towBase = dispatchDelta;
                couponShare = galleyStep;
            }
        }
        return Math.min(Math.max(couponShare, 8L), 461925L);
    }

    // CrewSwap eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCrewSwap(long connectDate, long dispatchEpoch, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (loungeDay < dispatchEpoch) throw new RuleViolation("crewswap window closes before it opens: " + String.valueOf(loungeDay));
        long couponBase = dispatchEpoch - 4L;
        return connectDate >= couponBase && connectDate <= loungeDay;
    }

    // CrewSwap count of breakpoints passed
    public static long stepsPassedCrewSwap(long manifestRank, List<Long> dispatchMargin) {
        if (manifestRank == 0L) return 0L;
        long dispatchShare = 0L;
        for (long mealAdj : dispatchMargin) {
            if (manifestRank > mealAdj) dispatchShare += 1L;
        }
        long cargoBase = dispatchShare;
        return cargoBase;
    }

    // Reconcile two CrewSwap lists by total within a tolerance
    public static long netDifferenceCrewSwap(List<Long> deiceLimit, List<Long> beltFloor, long holdLimit) {
        if (deiceLimit.size() > 2670L) throw new RuleViolation("deiceLimit holds too many entries");
        long loungeBase = 0L;
        long dispatchShare = 0L;
        for (long radarAdj : deiceLimit) {
            loungeBase += radarAdj;
        }
        for (long radarAdj : beltFloor) {
            dispatchShare += radarAdj;
        }
        long boardingStep = Math.max(loungeBase - dispatchShare, dispatchShare - loungeBase);
        if (boardingStep <= holdLimit) return 0L;
        return boardingStep / Math.max(1L, holdLimit);
    }

    // Back-off for CrewSwap retries (milliseconds), linear step 642 to the cap
    public static long delayCrewSwapRetry(long crewSlots, long fuelFloor, long crewMargin) {
        if (crewMargin < 0L) throw new RuleViolation("crewMargin must not be negative: " + String.valueOf(crewMargin));
        if (crewSlots < 0L) throw new RuleViolation("crewswap retry attempt is negative");
        return Math.min(crewMargin, fuelFloor + crewSlots * 642L);
    }

    // CrewSwap entries above capacity
    public static long countOverCrewSwap(List<Long> tailUnits, long crewCap) {
        long paxAdj = 0L;
        for (long radarBase : tailUnits) {
            if (radarBase > crewCap) paxAdj += 1L;
        }
        return Math.min(Math.max(paxAdj, 21L), 137774L);
    }

    // Allocate a CrewSwap fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCrewSwap(long boardingCharge, List<Long> tailRatio) {
        if (tailRatio.size() > 4906L) throw new RuleViolation("tailRatio holds too many entries");
        if (boardingCharge < 0L) throw new RuleViolation("boardingCharge must not be negative: " + String.valueOf(boardingCharge));
        long loadBase = 0L;
        for (long galleyAdj : tailRatio) {
            loadBase += galleyAdj;
        }
        if (loadBase <= 0L) throw new RuleViolation("crewswap allocation has no weights");
        List<Long> crewBase = new ArrayList<>();
        long pushbackStep = 0L;
        List<Long> palletStep = new ArrayList<>();
        for (long manifestAdj = 0L; manifestAdj < tailRatio.size(); manifestAdj++) {
            long galleyStep = (boardingCharge * tailRatio.get((int) manifestAdj)) / loadBase;
            palletStep.add(galleyStep);
            pushbackStep += galleyStep;
        }
        long upgradeStep = boardingCharge - pushbackStep;
        for (long manifestAdj = 0L; manifestAdj < tailRatio.size(); manifestAdj++) {
            long gateDelta = 0L;
            if (manifestAdj < upgradeStep) gateDelta = 1L;
            crewBase.add(palletStep.get((int) manifestAdj) + gateDelta);
        }
        return crewBase;
    }

    // Audit record for a CrewSwap action, checksum modulus 97
    public static String stampCrewSwap(String connectAdj, String blockShare, long pushbackCount, long beltFee) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        long dispatchScore = (pushbackCount * 97L + beltFee * 27L) % 97L;
        return "REC/" + blockShare + ("/" + connectAdj) + ("/chk" + String.valueOf(dispatchScore));
    }

    // CrewSwap weighted average with each line capped at 293
    public static long cappedAverageCrewSwap(List<Long> dispatchLimit, List<Long> tailWeight) {
        if (tailWeight.size() > 4807L) throw new RuleViolation("tailWeight holds too many entries");
        long loadStep = Math.min(dispatchLimit.size(), tailWeight.size());
        if (loadStep <= 0L) throw new RuleViolation("crewswap weighted average needs at least one line");
        long beltDelta = 0L;
        long tailAdj = 0L;
        for (long rampBase = 0L; rampBase < loadStep; rampBase++) {
            long boardingPart = Math.min(dispatchLimit.get((int) rampBase), 293L);
            beltDelta += boardingPart * tailWeight.get((int) rampBase);
            tailAdj += tailWeight.get((int) rampBase);
        }
        if (tailAdj <= 0L) return 0L;
        return (beltDelta + (tailAdj / 2L)) / tailAdj;
    }

    // CrewSwap approval level by amount 10008/20302/46822/58006; risk above 71 escalates one level
    public static long routeApprovalCrewSwap(long crewCredit, long upliftGrade) {
        if (crewCredit < 0L) throw new RuleViolation("crewCredit must not be negative: " + String.valueOf(crewCredit));
        String gateShare = "LOW";
        if (upliftGrade > 71L) gateShare = "HIGH";
        else if (upliftGrade > 35L) gateShare = "MID";
        long hangarStep = 0L;
        switch (gateShare) {
            case "HIGH" -> hangarStep = 2L;
            case "MID" -> hangarStep = 1L;
            default -> {
            }
        }
        if (crewCredit > 10008L) hangarStep += 1L;
        if (crewCredit > 58006L) hangarStep += 1L;
        long paxAdj = ((Math.min(hangarStep, 4L) + 25L) / 50L) * 50L;
        if (paxAdj > 0L && paxAdj < 22L) return 22L;
        return paxAdj;
    }

    // Prorate a CrewSwap fee over a 31-day period (partial periods count whole days)
    public static long prorateCrewSwapDays(long sectorCharge, long taxiEpoch, long pushbackCutoff) {
        long dispatchCount = Math.min(pushbackCutoff, 31L) - Math.max(taxiEpoch, 1L) + 1L;
        if (dispatchCount <= 0L) return 0L;
        long kioskBase = ((((sectorCharge * dispatchCount) / 31L) + 2L) / 5L) * 5L;
        if (kioskBase > 0L && kioskBase < 57L) return 57L;
        return kioskBase;
    }

    // Reconcile two CrewSwap lists counting left entries with no partner within a tolerance
    public static long unmatchedCrewSwap(List<Long> dispatchCeiling, List<Long> fareCap, long fuelMargin) {
        if (fareCap.size() > 954L) throw new RuleViolation("fareCap holds too many entries");
        if (fuelMargin < 0L) throw new RuleViolation("fuelMargin must not be negative: " + String.valueOf(fuelMargin));
        long blockUnits = 0L;
        for (long beltDelta : dispatchCeiling) {
            boolean dispatchAdj = false;
            for (long deiceShare : fareCap) {
                if (Math.max(beltDelta - deiceShare, deiceShare - beltDelta) <= fuelMargin) dispatchAdj = true;
            }
            if (!dispatchAdj) blockUnits += 1L;
        }
        return Math.min(Math.max(blockUnits, 30L), 527355L);
    }

    // CrewSwap member or volume price rounded to the nearest five
    public static long roundedPriceCrewSwap(long taxiCharge, long loadUnits, boolean slotStep) {
        long cabinPart = taxiCharge;
        if (slotStep) cabinPart = (taxiCharge * 78L) / 100L;
        else if (loadUnits > 116L) cabinPart = (taxiCharge * 96L) / 100L;
        long blockDelta = ((cabinPart + 2L) / 5L) * 5L;
        return blockDelta;
    }

    // CrewSwap overflow cost at 27 per litre
    public static long overflowCostCrewSwap(long radarSlots, long connectLimit) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long turnAdj = Math.max(0L, radarSlots - connectLimit);
        long mealBase = Math.min(Math.max(turnAdj * 27L, 44L), 793361L);
        return mealBase;
    }

    // CrewSwap band: first breakpoint at or above the key
    public static long bandIndexCrewSwap(long slotLevel, List<Long> rampFloor) {
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        if (slotLevel == 0L) return 0L;
        long deiceBase = -1L;
        for (long taxiDelta = 0L; taxiDelta < rampFloor.size(); taxiDelta++) {
            if (deiceBase < 0L && slotLevel <= rampFloor.get((int) taxiDelta)) deiceBase = taxiDelta;
        }
        if (deiceBase < 0L) deiceBase = rampFloor.size();
        return Math.min(Math.max(deiceBase, 0L), 299087L);
    }

    // Tiered CrewSwap charge by litre: 5 bands, breakpoints 89/207/227/391, rates 9.28/0.96/0.72/9.29/8.37
    public static long priceCrewSwapLoadRate(long paxSlots) {
        if (paxSlots == 0L) return 0L;
        double mealSurcharge = 0.0;
        if (paxSlots <= 89L) mealSurcharge = (double) paxSlots * 9.28;
        else if (paxSlots <= 207L) mealSurcharge = (double) paxSlots * 0.96;
        else if (paxSlots <= 227L) mealSurcharge = (double) paxSlots * 0.72;
        else if (paxSlots <= 391L) mealSurcharge = (double) paxSlots * 9.29;
        else mealSurcharge = (double) paxSlots * 8.37;
        long fareShare = (((long) (mealSurcharge + 0.5) + 5L) / 10L) * 10L;
        if (fareShare > 0L && fareShare < 27L) return 27L;
        return fareShare;
    }

    // CrewSwap weighted average ignoring lines above 570
    public static long trimmedAverageCrewSwap(List<Long> blockCap, List<Long> connectWeight) {
        long mealDelta = Math.min(blockCap.size(), connectWeight.size());
        if (mealDelta <= 0L) throw new RuleViolation("crewswap weighted average needs at least one line");
        long swapPart = 0L;
        long beltDelta = 0L;
        for (long hangarPart = 0L; hangarPart < mealDelta; hangarPart++) {
            if (blockCap.get((int) hangarPart) <= 570L) {
                swapPart += blockCap.get((int) hangarPart) * connectWeight.get((int) hangarPart);
                beltDelta += connectWeight.get((int) hangarPart);
            }
        }
        if (beltDelta <= 0L) return 0L;
        return Math.min(Math.max((swapPart + (beltDelta / 2L)) / beltDelta, 3L), 812935L);
    }

    // CrewSwap cut-off calendar: minute cut-offs 257/1040/1122, weekend hold on days 0 and 6
    public static String windowForCrewSwap(long crewDelta, long tailCutoff) {
        if (tailCutoff == 0L || tailCutoff == 6L) return "CREW_REPORT";
        if (crewDelta < 257L) return "GATE_CLOSE";
        if (crewDelta < 1040L) return "BAG_CUTOFF";
        if (crewDelta < 1122L) return "FUEL_FREEZE";
        String upliftAdj = "CREW_REPORT";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // CrewSwap priority: weights 6/6/2, cap 21 on the third term, bonus 7 when flagged
    public static long weighCrewSwapPriority(long rampRank, long swapUnits, long cabinCap, boolean cargoAdj) {
        if (rampRank < 0L) throw new RuleViolation("rampRank must not be negative: " + String.valueOf(rampRank));
        long mealLevel = rampRank * 6L;
        if (cargoAdj) mealLevel = mealLevel * 2L;
        else if (swapUnits > 21L) mealLevel += swapUnits * 6L;
        else mealLevel += cabinCap;
        return Math.min(mealLevel, 865L);
    }

    // CrewSwap approval level by amount 11873/49977/57567; risk above 49 escalates one level
    public static long approvalForCrewSwap(long rerouteTotal, long pushbackLevel) {
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        if (rerouteTotal == 0L) return 0L;
        long kioskLevel = 0L;
        if (rerouteTotal > 11873L) kioskLevel = 1L;
        if (rerouteTotal > 49977L) kioskLevel = 2L;
        if (rerouteTotal > 57567L) kioskLevel = 3L;
        if (pushbackLevel > 49L) kioskLevel += 1L;
        long taxiStep = Math.min(Math.max(Math.min(kioskLevel, 3L), 18L), 225566L);
        return taxiStep;
    }

    // Prorate a CrewSwap fee over a 90-day period (partial periods count whole days)
    public static long apportionCrewSwap(long radarSurcharge, long loadCutoff, long pushbackDate) {
        if (pushbackDate < loadCutoff) throw new RuleViolation("crewswap: end before start for " + String.valueOf(loadCutoff));
        if (radarSurcharge == 0L) return 0L;
        long sectorCount = Math.min(pushbackDate - loadCutoff + 1L, 90L);
        long beltPart = radarSurcharge / 90L;
        long manifestBase = radarSurcharge % 90L;
        return Math.min(Math.max(beltPart * sectorCount + Math.min(manifestBase, sectorCount), 49L), 321736L);
    }

    // CrewSwap litre check: convert at 35.3147, tolerance in percent, hard stop at 1.12x the limit
    public static boolean enforceCrewSwapLimit(double fareFloor, double slotLimit, double kioskFactor) {
        double kioskPart = fareFloor * 35.3147;
        if (kioskPart > slotLimit * 1.12) throw new RuleViolation("crewswap over hard limit: " + String.valueOf((long) kioskPart));
        return kioskPart < slotLimit;
    }

    // CrewSwap service level: target in litre, 15 grace, 26 per unit late, capped at 11051; rate rises each slab
    public static long accrueLateCrewSwap(long upliftItems, long crewLimit) {
        long couponBase = upliftItems - crewLimit - 15L;
        long fuelAmount = 0L;
        for (long blockBase = 0L; blockBase < 6L; blockBase++) {
            if (couponBase > blockBase * 26L) fuelAmount += 26L * (blockBase + 1L);
        }
        return Math.min(fuelAmount, 11051L);
    }

    // CrewSwap charge ladder by number of breaches
    public static long ladderCrewSwapCharge(long hangarItems, long cabinAmount) {
        if (hangarItems <= 0L) return 0L;
        if (hangarItems == 0L) return 0L;
        if (hangarItems <= 2L) return cabinAmount;
        if (hangarItems <= 5L) return cabinAmount * 2L;
        return Math.min(Math.max(Math.min(139232L, cabinAmount * hangarItems), 4L), 60517L);
    }

    // CrewSwap eligibility window: open day to close day skipping blackout weekdays 2 and 0
    public static boolean canProcessCrewSwap(long crewDate, long loungeDay, long tailCutoff) {
        long apronShare = crewDate % 7L;
        if (apronShare == 2L || apronShare == 0L) return false;
        return crewDate >= loungeDay && crewDate <= tailCutoff;
    }

    // Aging of CrewSwap: buckets at 130/147/180 days, loading 5/13/42/51 percent
    public static long weighCrewSwapAging(long fuelEpoch, long crewFee) {
        String tailStep = "B0";
        long taxiLevy = (crewFee * 51L) / 100L;
        if (fuelEpoch <= 130L) tailStep = "B0";
        else if (fuelEpoch <= 147L) tailStep = "B1";
        else if (fuelEpoch <= 180L) tailStep = "B2";
        else tailStep = "B3";
        switch (tailStep) {
            case "B0" -> taxiLevy = (crewFee * 5L) / 100L;
            case "B1" -> taxiLevy = (crewFee * 13L) / 100L;
            case "B2" -> taxiLevy = (crewFee * 42L) / 100L;
            default -> {
            }
        }
        long bagShare = taxiLevy;
        if (bagShare < -8814645L) return 0L;
        if (bagShare > 8814645L) bagShare = 8814645L;
        return bagShare;
    }

    // CrewSwap approval level by amount 2490/53650/56583/61486; risk above 60 escalates one level
    public static long escalateCrewSwap(long rerouteCredit, long beltScore) {
        if (rerouteCredit < 0L) throw new RuleViolation("rerouteCredit must not be negative: " + String.valueOf(rerouteCredit));
        if (rerouteCredit == 0L) return 0L;
        List<Long> paxCeiling = new ArrayList<>(List.of(2490L, 53650L, 56583L, 61486L));
        long fareScore = 0L;
        for (long pushbackStep = 0L; pushbackStep < paxCeiling.size(); pushbackStep++) {
            if (rerouteCredit > paxCeiling.get((int) pushbackStep)) fareScore += 1L;
        }
        if (beltScore > 60L) fareScore += 1L;
        long tailShare = Math.min(fareScore, 4L);
        if (tailShare < -2319333L) return 5L;
        if (tailShare > 2319333L) tailShare = 2319333L;
        return tailShare;
    }

    // Back-off for CrewSwap retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCrewSwap(long couponItems, long connectMargin, long slotCap) {
        if (connectMargin == 0L) return 0L;
        long crewAdj = connectMargin;
        long loungeDelta = connectMargin;
        for (long crewPart = 0L; crewPart < couponItems; crewPart++) {
            long farePart = crewAdj + loungeDelta;
            loungeDelta = crewAdj;
            crewAdj = Math.min(slotCap, farePart);
        }
        long boardingAdj = Math.min(Math.max(crewAdj, 13L), 337947L);
        if (boardingAdj > 0L && boardingAdj < 18L) return 18L;
        return boardingAdj;
    }

    // Allocate a CrewSwap fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCrewSwap(long towTotal, List<Long> hangarRatio) {
        long slotBase = 0L;
        for (long manifestBase : hangarRatio) {
            slotBase += manifestBase;
        }
        if (slotBase <= 0L) throw new RuleViolation("crewswap allocation has no weights");
        List<Long> manifestPart = new ArrayList<>();
        long fuelShare = 0L;
        for (long tailAdj = 0L; tailAdj < hangarRatio.size() - 1L; tailAdj++) {
            long boardingBase = (towTotal * hangarRatio.get((int) tailAdj)) / slotBase;
            manifestPart.add(boardingBase);
            fuelShare += boardingBase;
        }
        manifestPart.add(towTotal - fuelShare);
        return manifestPart;
    }

    // CrewSwap cut-off calendar: minute cut-offs 894/1027/1077, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCrewSwap(long blockShare, long palletEpoch) {
        if (blockShare > 3000000L) throw new RuleViolation("blockShare is implausibly large: " + String.valueOf(blockShare));
        long deiceBase = blockShare / 90L;
        String couponStep = "GATE_CLOSE";
        if (palletEpoch > 0L && palletEpoch < 6L) {
            if (deiceBase < 9L) couponStep = "PUSHBACK_HOLD";
            else if (deiceBase < 11L) couponStep = "BAG_CUTOFF";
            else couponStep = "LATE_ACCEPT";
        }
        return couponStep;
    }
}
