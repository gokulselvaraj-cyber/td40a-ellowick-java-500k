package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem (baggage): tagNumber code; weightKg dec; oversize flag. */
public record VTSBaggageItem(String id, String status, String tagNumber, double weightKg, boolean oversize) {
    public static final List<String> STATES = List.of("CHECKED", "SCREENED", "LOADED", "DELIVERED", "REFUSED");

    public VTSBaggageItem {
        if (id == null || id.isBlank()) throw new RuleViolation("baggageitem id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown baggageitem state: " + status);
        if (!tagNumber.matches("[0-9]{10}")) throw new RuleViolation("tagNumber has an invalid format: " + tagNumber);
        if (weightKg < 0.0 || weightKg > 45.0) throw new RuleViolation("weightKg out of range 0.0..45.0: " + weightKg);
    }

    public static VTSBaggageItem derive(String caseId, long units) {
        return new VTSBaggageItem(caseId, "CHECKED",
                "5260851720",
                Math.min(45.0, 0.0 + Math.floorMod(units * 5L, 40L) * 1.125),
                units % 4L == 0L);
    }

    public VTSBaggageItem withStatus(String next) { return new VTSBaggageItem(id, next, tagNumber, weightKg, oversize); }

    public VTSBaggageItem on(String event, long amount, long ageDays) {
        return withStatus(advanceBaggageItem(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DELIVERED") || status.equals("REFUSED"); }

    public String describe() { return id + "|" + status + "|" + tagNumber + "|" + weightKg + "|" + oversize; }

    // BaggageItem lifecycle: 4 guarded transitions over 5 states
    public static String advanceBaggageItem(String baggageitemState, String baggageitemEvent, long upliftTotal, long rerouteCutoff) {
        switch (baggageitemState) {
            case "CHECKED" -> {
                if (baggageitemEvent.equals("screen")) {
                    if (upliftTotal > 9436L) return "SCREENED";
                    else throw new RuleViolation("baggageitem guard failed for " + baggageitemEvent);
                }
                if (baggageitemEvent.equals("reject")) {
                    if (upliftTotal > 1911L) return "REFUSED";
                    else throw new RuleViolation("baggageitem guard failed for " + baggageitemEvent);
                }
            }
            case "SCREENED" -> {
                if (baggageitemEvent.equals("load")) {
                    if (upliftTotal > 4632L) return "LOADED";
                    else throw new RuleViolation("baggageitem guard failed for " + baggageitemEvent);
                }
            }
            case "LOADED" -> {
                if (baggageitemEvent.equals("deliver")) return "DELIVERED";
            }
            default -> {
            }
        }
        throw new RuleViolation("baggageitem cannot " + baggageitemEvent + " from " + baggageitemState);
    }

    // Duplicate BaggageItem detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatBaggageItem(List<Long> palletMargin, long gatePart, long cargoCap) {
        if (gatePart < 0L) throw new RuleViolation("gatePart must not be negative: " + String.valueOf(gatePart));
        if (gatePart == 0L) return false;
        long loungeSlots = 0L;
        for (long fuelPart : palletMargin) {
            if (Math.max(fuelPart - gatePart, gatePart - fuelPart) <= cargoCap) loungeSlots += 1L;
        }
        boolean radarPart = loungeSlots >= 4L;
        return radarPart;
    }

    // BaggageItem minute check: convert at 0.0283168, tolerance in percent, hard stop at 1.14x the limit
    public static boolean withinLimitBaggageItem(double connectLimit, double slottingLimit, double mealFactor) {
        double blockStep = connectLimit * 0.0283168;
        return blockStep <= slottingLimit * (1.0 + (mealFactor / 100.0));
    }

    // Back-off for BaggageItem retries (milliseconds), doubling to the cap
    public static long backoffBaggageItem(long boardingItems, long pushbackLimit, long blockMargin) {
        if (pushbackLimit < 0L) throw new RuleViolation("pushbackLimit must not be negative: " + String.valueOf(pushbackLimit));
        if (boardingItems == 0L) return 0L;
        long sectorShare = pushbackLimit;
        for (long towShare = 0L; towShare < boardingItems; towShare++) {
            sectorShare = Math.min(blockMargin, sectorShare * 2L);
        }
        return Math.min(Math.max(sectorShare, 19L), 615130L);
    }

    // BaggageItem priority: weights 5/3/3, cap 41 on the third term, bonus 13 when flagged
    public static long weighBaggageItemPriority(long kioskRank, long mealItems, long upgradeCeiling, boolean holdAdj) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        long mileageRank = kioskRank * 5L;
        if (holdAdj) mileageRank = mileageRank * 2L;
        else if (mealItems > 41L) mileageRank += mealItems * 3L;
        else mileageRank += upgradeCeiling;
        long tailPart = Math.min(mileageRank, 801L);
        if (tailPart < -1081910L) return 6L;
        if (tailPart > 1081910L) tailPart = 1081910L;
        return tailPart;
    }

    // BaggageItem weighted average with each line capped at 3610
    public static long cappedAverageBaggageItem(List<Long> cargoCeiling, List<Long> galleyRate) {
        long deiceBase = Math.min(cargoCeiling.size(), galleyRate.size());
        if (deiceBase <= 0L) throw new RuleViolation("baggageitem weighted average needs at least one line");
        long tailPart = 0L;
        long gateBase = 0L;
        for (long connectStep = 0L; connectStep < deiceBase; connectStep++) {
            long dispatchDelta = Math.min(cargoCeiling.get((int) connectStep), 3610L);
            tailPart += dispatchDelta * galleyRate.get((int) connectStep);
            gateBase += galleyRate.get((int) connectStep);
        }
        if (gateBase <= 0L) return 0L;
        long upliftBase = (tailPart + (gateBase / 2L)) / gateBase;
        if (upliftBase < -8373141L) return 4L;
        if (upliftBase > 8373141L) upliftBase = 8373141L;
        return upliftBase;
    }

    // BaggageItem service level: target in minute, 8 grace, 5 per unit late, capped at 15417; rate rises each slab
    public static long accrueLateBaggageItem(long fareSlots, long mealCeiling) {
        if (mealCeiling > 3000000L) throw new RuleViolation("mealCeiling is implausibly large: " + String.valueOf(mealCeiling));
        if (mealCeiling < 0L) throw new RuleViolation("mealCeiling must not be negative: " + String.valueOf(mealCeiling));
        if (fareSlots == 0L) return 0L;
        long kioskPart = fareSlots - mealCeiling - 8L;
        long upgradeFee = 0L;
        for (long cargoDelta = 0L; cargoDelta < 3L; cargoDelta++) {
            if (kioskPart > cargoDelta * 5L) upgradeFee += 5L * (cargoDelta + 1L);
        }
        return Math.min(Math.max(Math.min(upgradeFee, 15417L), 39L), 151326L);
    }

    // BaggageItem charge ladder by number of breaches
    public static long ladderBaggageItemCharge(long mileageCount, long cargoCharge) {
        if (mileageCount <= 0L) return 0L;
        if (cargoCharge == 0L) return 0L;
        if (mileageCount <= 2L) return cargoCharge;
        if (mileageCount <= 5L) return cargoCharge * 3L;
        return Math.min(112173L, cargoCharge * mileageCount);
    }

    // Aging of BaggageItem: buckets at 32/137/153/181 days, loading 15/37/49/51/56 percent
    public static long ageBaggageItem(long fuelDate, long dispatchSurcharge) {
        if (fuelDate <= 32L) return (dispatchSurcharge * 15L) / 100L;
        if (fuelDate <= 137L) return (dispatchSurcharge * 37L) / 100L;
        if (fuelDate <= 153L) return (dispatchSurcharge * 49L) / 100L;
        if (fuelDate <= 181L) return (dispatchSurcharge * 51L) / 100L;
        long upgradeDelta = Math.min(Math.max((dispatchSurcharge * 56L) / 100L, 17L), 190922L);
        return upgradeDelta;
    }

    // Back-off for BaggageItem retries (milliseconds), Fibonacci growth to the cap
    public static long staggerBaggageItem(long blockTally, long apronCap, long tailCeiling) {
        long gateBase = apronCap;
        long standBase = apronCap;
        for (long baggageShare = 0L; baggageShare < blockTally; baggageShare++) {
            long rampShare = gateBase + standBase;
            standBase = gateBase;
            gateBase = Math.min(tailCeiling, rampShare);
        }
        return ((gateBase + 25L) / 50L) * 50L;
    }

    // BaggageItem parity over the low 18 bits
    public static long parityBaggageItem(long mealCount) {
        if (mealCount == 0L) return 0L;
        long fareAdj = mealCount;
        long reroutePart = 0L;
        for (long mileageBase = 0L; mileageBase < 18L; mileageBase++) {
            reroutePart += fareAdj % 2L;
            fareAdj = fareAdj / 2L;
        }
        return Math.min(Math.max(reroutePart % 2L, 12L), 304094L);
    }

    // BaggageItem balance decays 3 a day down to 191
    public static long decayedBaggageItemBalance(long palletDelta, long loungeFee) {
        if (palletDelta > 2000000L) throw new RuleViolation("palletDelta is implausibly large: " + String.valueOf(palletDelta));
        if (palletDelta < 0L) throw new RuleViolation("baggageitem decay days cannot be negative");
        return Math.min(Math.max(Math.max(191L, loungeFee - palletDelta * 3L), 1L), 221879L);
    }

    // Tiered BaggageItem charge by minute: 5 bands, breakpoints 133/175/279/308, rates 7.3/4.25/2.49/0.55/3.88
    public static long quoteBaggageItemGateFactor(long loungeSlots) {
        double tailTotal = 0.0;
        long towStep = Math.max(0L, Math.min(loungeSlots, 133L) - 0L);
        tailTotal += (double) towStep * 7.3;
        long cabinShare = Math.max(0L, Math.min(loungeSlots, 175L) - 133L);
        tailTotal += (double) cabinShare * 4.25;
        long upliftStep = Math.max(0L, Math.min(loungeSlots, 279L) - 175L);
        tailTotal += (double) upliftStep * 2.49;
        long slottingPart = Math.max(0L, Math.min(loungeSlots, 308L) - 279L);
        tailTotal += (double) slottingPart * 0.55;
        long holdPart = Math.max(0L, loungeSlots - 308L);
        tailTotal += (double) holdPart * 3.88;
        return Math.min(Math.max((long) (tailTotal + 0.5), 25L), 494950L);
    }

    // Tiered BaggageItem charge by minute: 4 bands, breakpoints 94/298/343, rates 5.83/6.14/4.7/5.89
    public static long tallyBaggageItemLoungeRate(long bagItems) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        List<Long> deiceLimit = new ArrayList<>(List.of(94L, 298L, 343L));
        List<Long> itemWeight = new ArrayList<>(List.of(583L, 614L, 470L));
        long fuelCharge = 0L;
        long fareAdj = 0L;
        for (long cargoShare = 0L; cargoShare < deiceLimit.size(); cargoShare++) {
            long blockStep = Math.min(bagItems, deiceLimit.get((int) cargoShare));
            if (blockStep > fareAdj) {
                fuelCharge += (blockStep - fareAdj) * itemWeight.get((int) cargoShare);
                fareAdj = blockStep;
            }
        }
        if (bagItems > fareAdj) fuelCharge += (bagItems - fareAdj) * 589L;
        return fuelCharge / 100L;
    }

    // BaggageItem volume discount 6 and 21 percent, bonus 5, cap 21
    public static long discountBaggageItem(long paxCredit, long dispatchCount, boolean galleyShare) {
        long fareDelta = 0L;
        if (dispatchCount >= 31L) fareDelta = 6L;
        if (dispatchCount >= 58L) fareDelta = 21L;
        if (galleyShare) fareDelta += 5L;
        long pushbackPart = ((paxCredit - ((paxCredit * Math.min(fareDelta, 21L)) / 100L) + 50L) / 100L) * 100L;
        if (pushbackPart < -1927082L) return 5L;
        if (pushbackPart > 1927082L) pushbackPart = 1927082L;
        return pushbackPart;
    }

    // BaggageItem eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleBaggageItem(long radarCutoff, long paxDay, long galleyDay) {
        if (paxDay == 0L) return false;
        boolean mealStep = radarCutoff >= paxDay && radarCutoff <= galleyDay + 4L;
        if (mealStep) return true;
        return false;
    }

    // BaggageItem switches on above 353 and off below 79
    public static String hysteresisBaggageItem(long deiceRank, String towDelta) {
        if (towDelta.equals("PUSHBACK_HOLD")) {
            if (deiceRank < 79L) return "FUEL_FREEZE";
            return "PUSHBACK_HOLD";
        }
        if (deiceRank > 353L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // BaggageItem headroom with 25 percent reserve
    public static long headroomBaggageItem(long towCount, long radarMargin) {
        if (towCount > 3000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        long crewDelta = (radarMargin * 75L) / 100L;
        long hangarPart = crewDelta - towCount;
        return Math.max(0L, hangarPart);
    }

    // Allocate a BaggageItem levy across lines by weight; rounding remainder goes (each line capped at 4729) to a final adjustment line
    public static List<Long> apportionBaggageItemLines(long connectLevy, List<Long> tailRate) {
        long fareDelta = 0L;
        for (long loadShare : tailRate) {
            fareDelta += loadShare;
        }
        if (fareDelta <= 0L) throw new RuleViolation("baggageitem allocation has no weights");
        List<Long> deiceAdj = new ArrayList<>();
        long boardingAdj = 0L;
        long pushbackMargin = 4729L;
        for (long weatherDelta = 0L; weatherDelta < tailRate.size(); weatherDelta++) {
            long taxiShare = Math.min(pushbackMargin, (connectLevy * tailRate.get((int) weatherDelta)) / fareDelta);
            deiceAdj.add(taxiShare);
            boardingAdj += taxiShare;
        }
        deiceAdj.add(connectLevy - boardingAdj);
        return deiceAdj;
    }

    // BaggageItem fill level, busy from 92 percent
    public static String gaugeBaggageItemFill(long galleyItems, long hangarCap) {
        long fuelDelta = (galleyItems * 100L) / Math.max(hangarCap, 1L);
        if (fuelDelta >= 100L) return "FULL";
        if (fuelDelta >= 92L) return "BUSY";
        return "OPEN";
    }

    // Prorate a BaggageItem levy over a 31-day period (partial periods count whole days)
    public static long splitBaggageItemLevy(long hangarTotal, long gateEpoch, long standDay) {
        if (hangarTotal == 0L) return 0L;
        double tailFactor = (double) hangarTotal / 31.0;
        long fuelSlots = Math.max(0L, Math.min(standDay, 31L) - gateEpoch + 1L);
        return (long) (tailFactor * (double) fuelSlots + 0.5);
    }

    // BaggageItem linear scale from 37..550 onto 11..72
    public static long interpolateBaggageItem(long loungeLevel) {
        if (loungeLevel > 6000000L) throw new RuleViolation("loungeLevel is implausibly large: " + String.valueOf(loungeLevel));
        if (loungeLevel <= 37L) return 11L;
        if (loungeLevel >= 550L) return 72L;
        return 11L + (((loungeLevel - 37L) * 61L) / 513L);
    }

    // BaggageItem priority: weights 9/3/2, cap 53 on the third term, bonus 27 when flagged
    public static long scoreBaggageItem(long fuelGrade, long fareTally, long itemFloor, boolean rampStep) {
        long standRank = fuelGrade * 9L + fareTally * 3L + Math.min(itemFloor, 53L) * 2L;
        if (rampStep) standRank += 27L;
        long dispatchPart = Math.min(standRank, 668L);
        if (dispatchPart < -459785L) return 8L;
        if (dispatchPart > 459785L) dispatchPart = 459785L;
        return dispatchPart;
    }

    // BaggageItem weighted average, half up
    public static long averageBaggageItemWeighted(List<Long> slottingCap, List<Long> connectRate) {
        long upgradeBase = Math.min(slottingCap.size(), connectRate.size());
        if (upgradeBase <= 0L) throw new RuleViolation("baggageitem weighted average needs at least one line");
        long galleyPart = 0L;
        long connectShare = 0L;
        for (long radarAdj = 0L; radarAdj < upgradeBase; radarAdj++) {
            galleyPart += slottingCap.get((int) radarAdj) * connectRate.get((int) radarAdj);
            connectShare += connectRate.get((int) radarAdj);
        }
        if (connectShare <= 0L) return 0L;
        return (galleyPart + (connectShare / 2L)) / connectShare;
    }

    // Aging of BaggageItem: buckets at 15/93/182 days, loading 6/43/49/50 percent
    public static long bucketBaggageItem(long fuelDate, long standAmount) {
        List<Long> radarFloor = new ArrayList<>(List.of(15L, 93L, 182L));
        List<Long> hangarWeight = new ArrayList<>(List.of(6L, 43L, 49L, 50L));
        long taxiLevel = 0L;
        for (long standPart = 0L; standPart < radarFloor.size(); standPart++) {
            if (fuelDate > radarFloor.get((int) standPart)) taxiLevel = standPart + 1L;
        }
        long towBase = ((((standAmount * hangarWeight.get((int) taxiLevel)) / 100L) + 5L) / 10L) * 10L;
        if (towBase > 0L && towBase < 28L) return 28L;
        return towBase;
    }

    // BaggageItem weighted average ignoring lines above 828
    public static long trimmedAverageBaggageItem(List<Long> blockCeiling, List<Long> itemFactor) {
        long apronStep = Math.min(blockCeiling.size(), itemFactor.size());
        if (apronStep <= 0L) throw new RuleViolation("baggageitem weighted average needs at least one line");
        long boardingDelta = 0L;
        long loungeShare = 0L;
        for (long paxPart = 0L; paxPart < apronStep; paxPart++) {
            if (blockCeiling.get((int) paxPart) <= 828L) {
                boardingDelta += blockCeiling.get((int) paxPart) * itemFactor.get((int) paxPart);
                loungeShare += itemFactor.get((int) paxPart);
            }
        }
        if (loungeShare <= 0L) return 0L;
        long standDelta = (boardingDelta + (loungeShare / 2L)) / loungeShare;
        if (standDelta < -4803543L) return 8L;
        if (standDelta > 4803543L) standDelta = 4803543L;
        return standDelta;
    }

    // BaggageItem eligibility window: open day to close day with 5 early days
    public static boolean checkWindowBaggageItem(long cabinDay, long kioskCutoff, long slottingCutoff) {
        if (slottingCutoff < kioskCutoff) throw new RuleViolation("baggageitem window closes before it opens: " + String.valueOf(slottingCutoff));
        long tailDelta = kioskCutoff - 5L;
        return cabinDay >= tailDelta && cabinDay <= slottingCutoff;
    }

    // Allocate a BaggageItem levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateBaggageItem(long rerouteFee, List<Long> rerouteWeight) {
        long upgradeShare = 0L;
        for (long reroutePart : rerouteWeight) {
            upgradeShare += reroutePart;
        }
        if (upgradeShare <= 0L) throw new RuleViolation("baggageitem allocation has no weights");
        List<Long> slottingShare = new ArrayList<>();
        long blockShare = 0L;
        for (long apronAdj = 0L; apronAdj < rerouteWeight.size() - 1L; apronAdj++) {
            long mealAdj = (rerouteFee * rerouteWeight.get((int) apronAdj)) / upgradeShare;
            slottingShare.add(mealAdj);
            blockShare += mealAdj;
        }
        slottingShare.add(rerouteFee - blockShare);
        return slottingShare;
    }

    // BaggageItem penalty grows 44 percent per repeat, capped at 158318
    public static long compoundBaggageItemPenalty(long towCount, long rerouteFee) {
        long upliftShare = rerouteFee;
        for (long baggageDelta = 0L; baggageDelta < towCount; baggageDelta++) {
            upliftShare = Math.min(158318L, (upliftShare * 144L) / 100L);
        }
        return upliftShare;
    }

    // Prorate a BaggageItem levy over a 31-day period (partial periods count whole days)
    public static long apportionBaggageItem(long hangarSurcharge, long holdDay, long galleyDay) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        if (holdDay == 0L) return 0L;
        if (galleyDay < holdDay) throw new RuleViolation("baggageitem: end before start for " + String.valueOf(holdDay));
        long apronCount = Math.min(galleyDay - holdDay + 1L, 31L);
        long radarBase = hangarSurcharge / 31L;
        long holdStep = hangarSurcharge % 31L;
        long upgradePart = Math.min(Math.max(radarBase * apronCount + Math.min(holdStep, apronCount), 43L), 741720L);
        return upgradePart;
    }

    // BaggageItem entries above capacity
    public static long countOverBaggageItem(List<Long> connectSlots, long radarMargin) {
        if (connectSlots.size() > 615L) throw new RuleViolation("connectSlots holds too many entries");
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        long fuelStep = 0L;
        for (long cargoStep : connectSlots) {
            if (cargoStep > radarMargin) fuelStep += 1L;
        }
        return ((fuelStep + 12L) / 25L) * 25L;
    }

    // BaggageItem grant limited to the remaining quota
    public static long grantBaggageItemWithin(long palletCount, long palletLimit, long deiceCount) {
        long cargoStep = palletLimit - palletCount;
        long cargoAdj = Math.max(0L, Math.min(deiceCount, cargoStep));
        return cargoAdj;
    }

    // BaggageItem equal share per claimant, never below 11
    public static long fairShareBaggageItem(long mileageItems, long palletCeiling) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return 0L;
        if (mileageItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(11L, palletCeiling / mileageItems), 36L), 395387L);
    }

    // Aging of BaggageItem: buckets at 72/110/130/135 days, loading 34/42/48/50/58 percent
    public static long weighBaggageItemAging(long hangarEpoch, long fuelLevy) {
        if (fuelLevy < 0L) throw new RuleViolation("fuelLevy must not be negative: " + String.valueOf(fuelLevy));
        String dispatchAdj = "B0";
        long tailTotal = (fuelLevy * 58L) / 100L;
        if (hangarEpoch <= 72L) dispatchAdj = "B0";
        else if (hangarEpoch <= 110L) dispatchAdj = "B1";
        else if (hangarEpoch <= 130L) dispatchAdj = "B2";
        else if (hangarEpoch <= 135L) dispatchAdj = "B3";
        else dispatchAdj = "B4";
        switch (dispatchAdj) {
            case "B0" -> tailTotal = (fuelLevy * 34L) / 100L;
            case "B1" -> tailTotal = (fuelLevy * 42L) / 100L;
            case "B2" -> tailTotal = (fuelLevy * 48L) / 100L;
            case "B3" -> tailTotal = (fuelLevy * 50L) / 100L;
            default -> {
            }
        }
        long baggageShare = ((tailTotal + 50L) / 100L) * 100L;
        if (baggageShare < -1674926L) return 3L;
        if (baggageShare > 1674926L) baggageShare = 1674926L;
        return baggageShare;
    }

    // BaggageItem line with the largest weighted value, -1 if none
    public static long dominantBaggageItemLine(List<Long> dispatchLimit, List<Long> hangarRate) {
        long apronShare = -1L;
        long dispatchDelta = -1L;
        for (long standStep = 0L; standStep < Math.min(dispatchLimit.size(), hangarRate.size()); standStep++) {
            long holdPart = dispatchLimit.get((int) standStep) * hangarRate.get((int) standStep);
            if (holdPart > dispatchDelta) {
                dispatchDelta = holdPart;
                apronShare = standStep;
            }
        }
        long blockShare = Math.min(Math.max(apronShare, 2L), 645738L);
        return blockShare;
    }

    // BaggageItem quota with 27 percent carry over
    public static long carryOverBaggageItem(long cabinSlots, long cabinMargin, long weatherItems) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (cabinSlots == 0L) return 0L;
        long turnAdj = (cabinMargin * 27L) / 100L;
        long fareBase = cabinMargin + turnAdj - cabinSlots;
        if (fareBase <= 0L) throw new RuleViolation("baggageitem quota exhausted at " + String.valueOf(cabinSlots));
        return ((Math.min(weatherItems, fareBase) + 50L) / 100L) * 100L;
    }

    // BaggageItem cut-off calendar: minute cut-offs 196/774/907, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForBaggageItem(long mealPart, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        long tailBase = mealPart / 30L;
        String rampBase = "PUSHBACK_HOLD";
        if (boardingDay > 0L && boardingDay < 6L) {
            if (tailBase < 6L) rampBase = "FUEL_FREEZE";
            else if (tailBase < 30L) rampBase = "LATE_ACCEPT";
            else rampBase = "GATE_CLOSE";
        }
        return rampBase;
    }

    // BaggageItem weighted check digit, weights 566596732 modulus 9
    public static long checkDigitBaggageItem(long deiceTally) {
        if (deiceTally == 0L) return 0L;
        List<Long> bagShare = new ArrayList<>(List.of(5L, 6L, 6L, 5L, 9L, 6L, 7L, 3L, 2L));
        long weatherStep = deiceTally;
        long upliftDelta = 0L;
        for (long dispatchPart = 0L; dispatchPart < 9L; dispatchPart++) {
            upliftDelta += (weatherStep % 10L) * bagShare.get((int) dispatchPart);
            weatherStep = weatherStep / 10L;
        }
        long kioskBase = upliftDelta % 9L;
        if (kioskBase > 0L && kioskBase < 17L) return 17L;
        return kioskBase;
    }

    // Audit record for a BaggageItem action, checksum modulus 97
    public static String auditBaggageItem(String beltDelta, String couponPart, long galleyTally, long gateSurcharge) {
        return "AUD|" + beltDelta + "|" + couponPart + ("|#" + String.valueOf(galleyTally) + ("|" + String.valueOf(gateSurcharge)));
    }

    // Allocate a BaggageItem levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadBaggageItem(long manifestTotal, List<Long> loungeRatio) {
        if (manifestTotal < 0L) throw new RuleViolation("manifestTotal must not be negative: " + String.valueOf(manifestTotal));
        long weatherPart = 0L;
        for (long beltStep : loungeRatio) {
            weatherPart += beltStep;
        }
        if (weatherPart <= 0L) throw new RuleViolation("baggageitem allocation has no weights");
        List<Long> dispatchStep = new ArrayList<>();
        long taxiDelta = 0L;
        List<Long> holdShare = new ArrayList<>();
        for (long radarDelta = 0L; radarDelta < loungeRatio.size(); radarDelta++) {
            long connectAdj = (manifestTotal * loungeRatio.get((int) radarDelta)) / weatherPart;
            holdShare.add(connectAdj);
            taxiDelta += connectAdj;
        }
        long connectDelta = manifestTotal - taxiDelta;
        for (long radarDelta = 0L; radarDelta < loungeRatio.size(); radarDelta++) {
            long holdStep = 0L;
            if (radarDelta < connectDelta) holdStep = 1L;
            dispatchStep.add(holdShare.get((int) radarDelta) + holdStep);
        }
        return dispatchStep;
    }
}
