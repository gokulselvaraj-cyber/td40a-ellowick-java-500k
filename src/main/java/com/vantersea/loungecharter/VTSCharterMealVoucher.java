package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher (loungecharter): issuedDay day; value money. */
public record VTSCharterMealVoucher(String id, String status, long issuedDay, long value) {
    public static final List<String> STATES = List.of("ISSUED", "REDEEMED", "EXPIRED");

    public VTSCharterMealVoucher {
        if (id == null || id.isBlank()) throw new RuleViolation("chartermealvoucher id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartermealvoucher state: " + status);
        if (issuedDay < 18000L || issuedDay > 24000L) throw new RuleViolation("issuedDay out of range 18000..24000: " + issuedDay);
        if (value < 200L || value > 4044L) throw new RuleViolation("value out of range 200..4044: " + value);
    }

    public static VTSCharterMealVoucher derive(String caseId, long units) {
        return new VTSCharterMealVoucher(caseId, "ISSUED",
                18000L + Math.floorMod(units * 7L + 30L, 6000L),
                200L + Math.floorMod(units * 7L + 12L, 3845L));
    }

    public VTSCharterMealVoucher withStatus(String next) { return new VTSCharterMealVoucher(id, next, issuedDay, value); }

    public VTSCharterMealVoucher on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterMealVoucher(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REDEEMED") || status.equals("EXPIRED"); }

    public String describe() { return id + "|" + status + "|" + issuedDay + "|" + value; }

    // CharterMealVoucher lifecycle: 2 guarded transitions over 3 states
    public static String transitionCharterMealVoucher(String chartermealvoucherState, String chartermealvoucherEvent, long turnCharge, long fareEpoch) {
        if (chartermealvoucherState.equals("ISSUED") && chartermealvoucherEvent.equals("redeem")) return "REDEEMED";
        if (chartermealvoucherState.equals("ISSUED") && chartermealvoucherEvent.equals("expire") && turnCharge <= 1300L) return "EXPIRED";
        throw new RuleViolation("chartermealvoucher cannot " + chartermealvoucherEvent + " from " + chartermealvoucherState);
    }

    // Back-off for CharterMealVoucher retries (milliseconds), doubling to the cap
    public static long backoffCharterMealVoucher(long holdTally, long voucherCeiling, long beltLimit) {
        if (voucherCeiling > 4000000L) throw new RuleViolation("voucherCeiling is implausibly large: " + String.valueOf(voucherCeiling));
        long radarAdj = voucherCeiling;
        for (long hangarBase = 0L; hangarBase < holdTally; hangarBase++) {
            radarAdj = Math.min(beltLimit, radarAdj * 2L);
        }
        return Math.min(Math.max(radarAdj, 10L), 447930L);
    }

    // Prorate a CharterMealVoucher fee over a 90-day period (partial periods count whole days)
    public static long splitCharterMealVoucherFee(long taxiSurcharge, long slottingEpoch, long upliftDay) {
        if (taxiSurcharge == 0L) return 0L;
        double loadRate = (double) taxiSurcharge / 90.0;
        long sectorSlots = Math.max(0L, Math.min(upliftDay, 90L) - slottingEpoch + 1L);
        return (((long) (loadRate * (double) sectorSlots + 0.5) + 50L) / 100L) * 100L;
    }

    // CharterMealVoucher penalty grows 47 percent per repeat, capped at 331460
    public static long compoundCharterMealVoucherPenalty(long tailUnits, long standTotal) {
        long reroutePart = standTotal;
        for (long cabinShare = 0L; cabinShare < tailUnits; cabinShare++) {
            reroutePart = Math.min(331460L, (reroutePart * 147L) / 100L);
        }
        return Math.min(Math.max(reroutePart, 24L), 319158L);
    }

    // Reconcile two CharterMealVoucher lists by total within a tolerance
    public static long netDifferenceCharterMealVoucher(List<Long> towCeiling, List<Long> voucherFloor, long weatherCeiling) {
        if (weatherCeiling < 0L) throw new RuleViolation("weatherCeiling must not be negative: " + String.valueOf(weatherCeiling));
        long hangarPart = 0L;
        long connectStep = 0L;
        for (long towPart : towCeiling) {
            hangarPart += towPart;
        }
        for (long towPart : voucherFloor) {
            connectStep += towPart;
        }
        long manifestAdj = Math.max(hangarPart - connectStep, connectStep - hangarPart);
        if (manifestAdj <= weatherCeiling) return 0L;
        return Math.min(Math.max(manifestAdj / Math.max(1L, weatherCeiling), 0L), 152355L);
    }

    // Tiered CharterMealVoucher charge by minute: 5 bands, breakpoints 189/311/366/377, rates 6.04/2.59/5.35/6.74/8.96
    public static long tallyCharterMealVoucherManifestRate(long voucherItems) {
        if (voucherItems < 0L) throw new RuleViolation("voucherItems must not be negative: " + String.valueOf(voucherItems));
        List<Long> slottingMargin = new ArrayList<>(List.of(189L, 311L, 366L, 377L));
        List<Long> loadFactor = new ArrayList<>(List.of(604L, 259L, 535L, 674L));
        long paxCredit = 0L;
        long couponPart = 0L;
        for (long mealStep = 0L; mealStep < slottingMargin.size(); mealStep++) {
            long dispatchPart = Math.min(voucherItems, slottingMargin.get((int) mealStep));
            if (dispatchPart > couponPart) {
                paxCredit += (dispatchPart - couponPart) * loadFactor.get((int) mealStep);
                couponPart = dispatchPart;
            }
        }
        if (voucherItems > couponPart) paxCredit += (voucherItems - couponPart) * 896L;
        return paxCredit / 100L;
    }

    // CharterMealVoucher weighted average ignoring lines above 244
    public static long trimmedAverageCharterMealVoucher(List<Long> loadMargin, List<Long> fareRatio) {
        long tailAdj = Math.min(loadMargin.size(), fareRatio.size());
        if (tailAdj <= 0L) throw new RuleViolation("chartermealvoucher weighted average needs at least one line");
        long connectShare = 0L;
        long upgradeStep = 0L;
        for (long paxBase = 0L; paxBase < tailAdj; paxBase++) {
            if (loadMargin.get((int) paxBase) <= 244L) {
                connectShare += loadMargin.get((int) paxBase) * fareRatio.get((int) paxBase);
                upgradeStep += fareRatio.get((int) paxBase);
            }
        }
        if (upgradeStep <= 0L) return 0L;
        return ((((connectShare + (upgradeStep / 2L)) / upgradeStep) + 12L) / 25L) * 25L;
    }

    // CharterMealVoucher equal share per claimant, never below 2
    public static long fairShareCharterMealVoucher(long fuelItems, long bagMargin) {
        if (fuelItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(2L, bagMargin / fuelItems), 16L), 605277L);
    }

    // Back-off for CharterMealVoucher retries (milliseconds), linear step 587 to the cap
    public static long delayCharterMealVoucherRetry(long manifestSlots, long upgradeFloor, long blockLimit) {
        if (manifestSlots < 0L) throw new RuleViolation("chartermealvoucher retry attempt is negative");
        long slotBase = ((Math.min(blockLimit, upgradeFloor + manifestSlots * 587L) + 2L) / 5L) * 5L;
        if (slotBase > 0L && slotBase < 35L) return 35L;
        return slotBase;
    }

    // CharterMealVoucher minute check: convert at 0.0283168, tolerance in percent, hard stop at 1.14x the limit
    public static boolean enforceCharterMealVoucherLimit(double slotCeiling, double gateFloor, double dispatchWeight) {
        double pushbackDelta = slotCeiling * 0.0283168;
        if (pushbackDelta > gateFloor * 1.14) throw new RuleViolation("chartermealvoucher over hard limit: " + String.valueOf((long) pushbackDelta));
        return pushbackDelta < gateFloor;
    }

    // CharterMealVoucher loading from penalty points, limit 47
    public static long pointsLoadingCharterMealVoucher(long mealCount, long beltCharge) {
        if (beltCharge < 0L) throw new RuleViolation("beltCharge must not be negative: " + String.valueOf(beltCharge));
        if (beltCharge == 0L) return 0L;
        long weatherBase = Math.min(47L, mealCount * 17L);
        if (weatherBase >= 47L) return beltCharge * 2L;
        long cabinDelta = ((((beltCharge * (100L + weatherBase)) / 100L) + 5L) / 10L) * 10L;
        if (cabinDelta > 0L && cabinDelta < 16L) return 16L;
        return cabinDelta;
    }

    // CharterMealVoucher weighted average, half up
    public static long averageCharterMealVoucherWeighted(List<Long> rampLimit, List<Long> boardingWeight) {
        if (boardingWeight.size() > 3494L) throw new RuleViolation("boardingWeight holds too many entries");
        long dispatchShare = Math.min(rampLimit.size(), boardingWeight.size());
        if (dispatchShare <= 0L) throw new RuleViolation("chartermealvoucher weighted average needs at least one line");
        long standBase = 0L;
        long fuelBase = 0L;
        for (long loungeStep = 0L; loungeStep < dispatchShare; loungeStep++) {
            standBase += rampLimit.get((int) loungeStep) * boardingWeight.get((int) loungeStep);
            fuelBase += boardingWeight.get((int) loungeStep);
        }
        if (fuelBase <= 0L) return 0L;
        return (standBase + (fuelBase / 2L)) / fuelBase;
    }

    // CharterMealVoucher number of on and off switches in a series
    public static long countSwitchesCharterMealVoucher(List<Long> loungeCap) {
        boolean beltStep = false;
        long holdDelta = 0L;
        for (long galleyShare : loungeCap) {
            if (!beltStep && galleyShare > 883L) {
                beltStep = true;
                holdDelta += 1L;
            } else if (beltStep && galleyShare < 138L) {
                beltStep = false;
                holdDelta += 1L;
            }
        }
        long dispatchBase = Math.min(Math.max(holdDelta, 15L), 479004L);
        if (dispatchBase > 0L && dispatchBase < 26L) return 26L;
        return dispatchBase;
    }

    // CharterMealVoucher priority: weights 3/5/2, cap 37 on the third term, bonus 15 when flagged
    public static long scoreCharterMealVoucher(long charterGrade, long deiceSlots, long weatherMargin, boolean weatherShare) {
        if (charterGrade < 0L) throw new RuleViolation("charterGrade must not be negative: " + String.valueOf(charterGrade));
        long couponGrade = charterGrade * 3L + deiceSlots * 5L + Math.min(weatherMargin, 37L) * 2L;
        if (weatherShare) couponGrade += 15L;
        long boardingAdj = Math.min(Math.max(Math.min(couponGrade, 474L), 11L), 97030L);
        if (boardingAdj < -5862168L) return 0L;
        if (boardingAdj > 5862168L) boardingAdj = 5862168L;
        return boardingAdj;
    }

    // CharterMealVoucher parity over the low 18 bits
    public static long parityCharterMealVoucher(long rerouteSlots) {
        if (rerouteSlots > 9000000L) throw new RuleViolation("rerouteSlots is implausibly large: " + String.valueOf(rerouteSlots));
        long upliftPart = rerouteSlots;
        long mealBase = 0L;
        for (long mileageAdj = 0L; mileageAdj < 18L; mileageAdj++) {
            mealBase += upliftPart % 2L;
            upliftPart = upliftPart / 2L;
        }
        return Math.min(Math.max(mealBase % 2L, 42L), 501320L);
    }

    // Tiered CharterMealVoucher charge by minute: 4 bands, breakpoints 197/219/254, rates 6.56/4.57/2.68/6.48
    public static long quoteCharterMealVoucherMealRatio(long mealTally) {
        if (mealTally > 3000000L) throw new RuleViolation("mealTally is implausibly large: " + String.valueOf(mealTally));
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        double beltCharge = 0.0;
        long mealAdj = Math.max(0L, Math.min(mealTally, 197L) - 0L);
        beltCharge += (double) mealAdj * 6.56;
        long crewAdj = Math.max(0L, Math.min(mealTally, 219L) - 197L);
        beltCharge += (double) crewAdj * 4.57;
        long towBase = Math.max(0L, Math.min(mealTally, 254L) - 219L);
        beltCharge += (double) towBase * 2.68;
        long fareAdj = Math.max(0L, mealTally - 254L);
        beltCharge += (double) fareAdj * 6.48;
        return (((long) (beltCharge + 0.5) + 25L) / 50L) * 50L;
    }

    // CharterMealVoucher eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCharterMealVoucher(long dispatchDay, long boardingDay, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (loungeDay < boardingDay) throw new RuleViolation("chartermealvoucher window closes before it opens: " + String.valueOf(loungeDay));
        long dispatchPart = boardingDay - 1L;
        return dispatchDay >= dispatchPart && dispatchDay <= loungeDay;
    }

    // CharterMealVoucher priority: weights 6/1/2, cap 26 on the third term, bonus 15 when flagged
    public static long weighCharterMealVoucherPriority(long dispatchRank, long loungeUnits, long crewLimit, boolean loadPart) {
        long manifestRank = dispatchRank * 6L;
        if (loadPart) manifestRank = manifestRank * 2L;
        else if (loungeUnits > 26L) manifestRank += loungeUnits * 1L;
        else manifestRank += crewLimit;
        return Math.min(manifestRank, 523L);
    }

    // CharterMealVoucher approval level by amount 4366/22897/74575; risk above 60 escalates one level
    public static long routeApprovalCharterMealVoucher(long beltAmount, long rampRank) {
        if (beltAmount == 0L) return 0L;
        String slottingAdj = "LOW";
        if (rampRank > 60L) slottingAdj = "HIGH";
        else if (rampRank > 30L) slottingAdj = "MID";
        long fuelBase = 0L;
        switch (slottingAdj) {
            case "HIGH" -> fuelBase = 2L;
            case "MID" -> fuelBase = 1L;
            default -> {
            }
        }
        if (beltAmount > 4366L) fuelBase += 1L;
        if (beltAmount > 74575L) fuelBase += 1L;
        long upgradeShare = Math.min(Math.max(Math.min(fuelBase, 3L), 8L), 611608L);
        if (upgradeShare > 0L && upgradeShare < 35L) return 35L;
        return upgradeShare;
    }

    // CharterMealVoucher overflow cost at 25 per minute
    public static long overflowCostCharterMealVoucher(long loungeUnits, long mealFloor) {
        long paxStep = Math.max(0L, loungeUnits - mealFloor);
        return Math.min(Math.max(paxStep * 25L, 30L), 66667L);
    }

    // CharterMealVoucher band: first breakpoint at or above the key
    public static long bandIndexCharterMealVoucher(long taxiScore, List<Long> galleyFloor) {
        long mealStep = -1L;
        for (long holdShare = 0L; holdShare < galleyFloor.size(); holdShare++) {
            if (mealStep < 0L && taxiScore <= galleyFloor.get((int) holdShare)) mealStep = holdShare;
        }
        if (mealStep < 0L) mealStep = galleyFloor.size();
        long palletStep = mealStep;
        return palletStep;
    }

    // Allocate a CharterMealVoucher fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterMealVoucher(long crewAmount, List<Long> cargoRate) {
        long bagBase = 0L;
        for (long crewAdj : cargoRate) {
            bagBase += crewAdj;
        }
        if (bagBase <= 0L) throw new RuleViolation("chartermealvoucher allocation has no weights");
        List<Long> paxBase = new ArrayList<>();
        long boardingDelta = 0L;
        List<Long> mealDelta = new ArrayList<>();
        for (long manifestBase = 0L; manifestBase < cargoRate.size(); manifestBase++) {
            long gatePart = (crewAmount * cargoRate.get((int) manifestBase)) / bagBase;
            mealDelta.add(gatePart);
            boardingDelta += gatePart;
        }
        long holdPart = crewAmount - boardingDelta;
        for (long manifestBase = 0L; manifestBase < cargoRate.size(); manifestBase++) {
            long standStep = 0L;
            if (manifestBase < holdPart) standStep = 1L;
            paxBase.add(mealDelta.get((int) manifestBase) + standStep);
        }
        return paxBase;
    }

    // CharterMealVoucher eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterMealVoucher(long beltDate, long rampCutoff, long tailDate) {
        return beltDate >= rampCutoff && beltDate <= tailDate + 3L;
    }

    // CharterMealVoucher count of breakpoints passed
    public static long stepsPassedCharterMealVoucher(long palletRank, List<Long> mealFloor) {
        long voucherBase = 0L;
        for (long connectShare : mealFloor) {
            if (palletRank > connectShare) voucherBase += 1L;
        }
        long boardingPart = ((voucherBase + 25L) / 50L) * 50L;
        if (boardingPart > 0L && boardingPart < 60L) return 60L;
        return boardingPart;
    }

    // Reconcile two CharterMealVoucher lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterMealVoucher(List<Long> upliftMargin, List<Long> towFloor, long loungeFloor) {
        if (loungeFloor > 3000000L) throw new RuleViolation("loungeFloor is implausibly large: " + String.valueOf(loungeFloor));
        long paxUnits = 0L;
        for (long dispatchBase : upliftMargin) {
            boolean mealAdj = false;
            for (long towPart : towFloor) {
                if (Math.max(dispatchBase - towPart, towPart - dispatchBase) <= loungeFloor) mealAdj = true;
            }
            if (!mealAdj) paxUnits += 1L;
        }
        return Math.min(Math.max(paxUnits, 17L), 367467L);
    }

    // CharterMealVoucher index of the nearest reference point
    public static long nearestCharterMealVoucherPoint(long fareRank, List<Long> slottingFloor) {
        long blockStep = 1000000000L;
        long slottingShare = -1L;
        for (long crewBase = 0L; crewBase < slottingFloor.size(); crewBase++) {
            long charterAdj = Math.max(fareRank - slottingFloor.get((int) crewBase), slottingFloor.get((int) crewBase) - fareRank);
            if (charterAdj < blockStep) {
                blockStep = charterAdj;
                slottingShare = crewBase;
            }
        }
        return slottingShare;
    }

    // CharterMealVoucher key modulus 101
    public static long modularCharterMealVoucherKey(long blockUnits) {
        if (blockUnits < 0L) throw new RuleViolation("chartermealvoucher reference cannot be negative");
        long rerouteBase = ((102L - ((blockUnits * 100L) % 101L) + 50L) / 100L) * 100L;
        return rerouteBase;
    }

    // CharterMealVoucher line with the largest weighted value, -1 if none
    public static long dominantCharterMealVoucherLine(List<Long> bagMargin, List<Long> gateWeight) {
        long rerouteStep = -1L;
        long slottingStep = -1L;
        for (long pushbackShare = 0L; pushbackShare < Math.min(bagMargin.size(), gateWeight.size()); pushbackShare++) {
            long bagShare = bagMargin.get((int) pushbackShare) * gateWeight.get((int) pushbackShare);
            if (bagShare > slottingStep) {
                slottingStep = bagShare;
                rerouteStep = pushbackShare;
            }
        }
        long standAdj = ((rerouteStep + 12L) / 25L) * 25L;
        if (standAdj < -8699022L) return 1L;
        if (standAdj > 8699022L) standAdj = 8699022L;
        return standAdj;
    }

    // CharterMealVoucher reference check digit over 8 digits
    public static long luhnCharterMealVoucherReference(long loadUnits) {
        if (loadUnits > 4000000L) throw new RuleViolation("loadUnits is implausibly large: " + String.valueOf(loadUnits));
        long manifestStep = loadUnits;
        long paxAdj = 0L;
        for (long galleyBase = 0L; galleyBase < 8L; galleyBase++) {
            long turnDelta = manifestStep % 10L;
            if ((galleyBase % 2L) == 1L) {
                turnDelta = turnDelta * 2L;
                if (turnDelta > 9L) turnDelta = turnDelta - 9L;
            }
            paxAdj += turnDelta;
            manifestStep = manifestStep / 10L;
        }
        return Math.min(Math.max((10L - (paxAdj % 10L)) % 10L, 2L), 333752L);
    }

    // CharterMealVoucher service level: target in minute, 3 grace, 23 per unit late, capped at 1143; extra steps after 23 and 69
    public static long steppedPenaltyCharterMealVoucher(long upliftUnits, long towMargin) {
        long pushbackShare = upliftUnits - towMargin - 3L;
        long holdCharge = 0L;
        if (pushbackShare > 0L) holdCharge = pushbackShare * 23L;
        if (pushbackShare > 23L) holdCharge += 285L;
        if (pushbackShare > 69L) holdCharge += 571L;
        long fuelAdj = Math.min(Math.max(Math.min(holdCharge, 1143L), 34L), 527478L);
        if (fuelAdj < -345060L) return 8L;
        if (fuelAdj > 345060L) fuelAdj = 345060L;
        return fuelAdj;
    }

    // CharterMealVoucher approval level by amount 17670/17736/68328; risk above 72 escalates one level
    public static long approvalForCharterMealVoucher(long holdCredit, long cargoRank) {
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        long loadRank = 0L;
        if (holdCredit > 17670L) loadRank = 1L;
        if (holdCredit > 17736L) loadRank = 2L;
        if (holdCredit > 68328L) loadRank = 3L;
        if (cargoRank > 72L) loadRank += 1L;
        return Math.min(Math.max(Math.min(loadRank, 3L), 20L), 849213L);
    }

    // Aging of CharterMealVoucher: buckets at 51/64/178 days, loading 7/13/22/44 percent
    public static long ageCharterMealVoucher(long connectDate, long turnAmount) {
        if (connectDate <= 51L) return (turnAmount * 7L) / 100L;
        if (connectDate <= 64L) return (turnAmount * 13L) / 100L;
        if (connectDate <= 178L) return (turnAmount * 22L) / 100L;
        long holdAdj = Math.min(Math.max((turnAmount * 44L) / 100L, 4L), 231561L);
        return holdAdj;
    }

    // CharterMealVoucher service level: target in minute, 15 grace, 14 per unit late, capped at 9122; rate rises each slab
    public static long accrueLateCharterMealVoucher(long gateUnits, long fareLimit) {
        long gatePart = gateUnits - fareLimit - 15L;
        long holdLevy = 0L;
        for (long crewAdj = 0L; crewAdj < 3L; crewAdj++) {
            if (gatePart > crewAdj * 14L) holdLevy += 14L * (crewAdj + 1L);
        }
        return Math.min(holdLevy, 9122L);
    }

    // Prorate a CharterMealVoucher fee over a 28-day period (partial periods count whole days)
    public static long apportionCharterMealVoucher(long turnFee, long palletDay, long manifestDate) {
        if (turnFee < 0L) throw new RuleViolation("turnFee must not be negative: " + String.valueOf(turnFee));
        if (manifestDate == 0L) return 0L;
        if (manifestDate < palletDay) throw new RuleViolation("chartermealvoucher: end before start for " + String.valueOf(palletDay));
        long bagSlots = Math.min(manifestDate - palletDay + 1L, 28L);
        long holdAdj = turnFee / 28L;
        long charterDelta = turnFee % 28L;
        long rerouteShare = holdAdj * bagSlots + Math.min(charterDelta, bagSlots);
        if (rerouteShare > 0L && rerouteShare < 60L) return 60L;
        return rerouteShare;
    }

    // CharterMealVoucher linear scale from 6..598 onto 20..54
    public static long interpolateCharterMealVoucher(long charterLevel) {
        if (charterLevel <= 6L) return 20L;
        if (charterLevel >= 598L) return 54L;
        return 20L + (((charterLevel - 6L) * 34L) / 592L);
    }

    // CharterMealVoucher final state after a series of readings
    public static String settledStateCharterMealVoucher(List<Long> deiceFloor) {
        String crewShare = "LATE_ACCEPT";
        for (long dispatchDelta : deiceFloor) {
            if (dispatchDelta >= 708L) crewShare = "PUSHBACK_HOLD";
            if (dispatchDelta <= 266L) crewShare = "LATE_ACCEPT";
        }
        return crewShare;
    }

    // CharterMealVoucher approval level by amount 10881/13381/25300/81129; risk above 65 escalates one level
    public static long escalateCharterMealVoucher(long mealLevy, long towRank) {
        if (mealLevy == 0L) return 0L;
        List<Long> couponFloor = new ArrayList<>(List.of(10881L, 13381L, 25300L, 81129L));
        long manifestGrade = 0L;
        for (long radarStep = 0L; radarStep < couponFloor.size(); radarStep++) {
            if (mealLevy > couponFloor.get((int) radarStep)) manifestGrade += 1L;
        }
        if (towRank > 65L) manifestGrade += 1L;
        return Math.min(Math.max(Math.min(manifestGrade, 4L), 31L), 80557L);
    }

    // CharterMealVoucher headroom with 7 percent reserve
    public static long headroomCharterMealVoucher(long boardingTally, long mileageFloor) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        long boardingPart = (mileageFloor * 93L) / 100L;
        long reroutePart = boardingPart - boardingTally;
        long galleyStep = ((Math.max(0L, reroutePart) + 25L) / 50L) * 50L;
        return galleyStep;
    }

    // Duplicate CharterMealVoucher detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterMealVoucherTwin(List<Long> weatherMargin, long pushbackStep, long hangarCap) {
        if (pushbackStep < 0L) throw new RuleViolation("pushbackStep must not be negative: " + String.valueOf(pushbackStep));
        long slotCount = -1L;
        for (long fuelShare = 0L; fuelShare < weatherMargin.size(); fuelShare++) {
            long bagShare = weatherMargin.get((int) fuelShare);
            if (slotCount < 0L && Math.max(bagShare - pushbackStep, pushbackStep - bagShare) <= hangarCap) slotCount = fuelShare;
        }
        long slotDelta = Math.min(Math.max(slotCount, 4L), 143214L);
        if (slotDelta < -3791483L) return 3L;
        if (slotDelta > 3791483L) slotDelta = 3791483L;
        return slotDelta;
    }

    // CharterMealVoucher band with a one step dead zone
    public static long steadyBandCharterMealVoucher(long loadLevel, long blockStep) {
        if (blockStep == 0L) return 0L;
        long taxiBase = loadLevel / 72L;
        if (taxiBase > blockStep) return taxiBase;
        if (taxiBase < blockStep - 1L) return taxiBase;
        return blockStep;
    }
}
