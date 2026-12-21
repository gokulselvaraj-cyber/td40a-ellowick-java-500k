package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag (baggagecharter): inboundFlight code; priority int; connectMin int. */
public record VTSCharterTransferBag(String id, String status, String inboundFlight, long priority, long connectMin) {
    public static final List<String> STATES = List.of("INBOUND", "MATCHED", "ONWARD", "MISCONNECT");

    public VTSCharterTransferBag {
        if (id == null || id.isBlank()) throw new RuleViolation("chartertransferbag id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartertransferbag state: " + status);
        if (!inboundFlight.matches("[A-Z]{3}[0-9]{3,4}")) throw new RuleViolation("inboundFlight has an invalid format: " + inboundFlight);
        if (priority < 0L || priority > 8L) throw new RuleViolation("priority out of range 0..8: " + priority);
        if (connectMin < 20L || connectMin > 741L) throw new RuleViolation("connectMin out of range 20..741: " + connectMin);
    }

    public static VTSCharterTransferBag derive(String caseId, long units) {
        return new VTSCharterTransferBag(caseId, "INBOUND",
                "RJS3561",
                0L + Math.floorMod(units * 4L + 24L, 9L),
                20L + Math.floorMod(units * 8L + 20L, 722L));
    }

    public VTSCharterTransferBag withStatus(String next) { return new VTSCharterTransferBag(id, next, inboundFlight, priority, connectMin); }

    public VTSCharterTransferBag on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterTransferBag(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ONWARD") || status.equals("MISCONNECT"); }

    public String describe() { return id + "|" + status + "|" + inboundFlight + "|" + priority + "|" + connectMin; }

    // CharterTransferBag lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterTransferBag(String chartertransferbagState, String chartertransferbagEvent, long boardingLevy, long paxEpoch) {
        switch (chartertransferbagState) {
            case "INBOUND" -> {
                if (chartertransferbagEvent.equals("match")) {
                    if (boardingLevy > 15495L) return "MATCHED";
                    else throw new RuleViolation("chartertransferbag guard failed for " + chartertransferbagEvent);
                }
                if (chartertransferbagEvent.equals("miss")) {
                    if (boardingLevy > 13133L) return "MISCONNECT";
                    else throw new RuleViolation("chartertransferbag guard failed for " + chartertransferbagEvent);
                }
            }
            case "MATCHED" -> {
                if (chartertransferbagEvent.equals("tranship")) {
                    if (paxEpoch <= 40L) return "ONWARD";
                    else throw new RuleViolation("chartertransferbag guard failed for " + chartertransferbagEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartertransferbag cannot " + chartertransferbagEvent + " from " + chartertransferbagState);
    }

    // Tiered CharterTransferBag charge by kg: 4 bands, breakpoints 127/264/350, rates 5.22/1.48/1.23/5.75
    public static long quoteCharterTransferBagMileageFactor(long fareItems) {
        double beltCredit = 0.0;
        long kioskAdj = Math.max(0L, Math.min(fareItems, 127L) - 0L);
        beltCredit += (double) kioskAdj * 5.22;
        long mealPart = Math.max(0L, Math.min(fareItems, 264L) - 127L);
        beltCredit += (double) mealPart * 1.48;
        long pushbackShare = Math.max(0L, Math.min(fareItems, 350L) - 264L);
        beltCredit += (double) pushbackShare * 1.23;
        long upgradeShare = Math.max(0L, fareItems - 350L);
        beltCredit += (double) upgradeShare * 5.75;
        long holdAdj = Math.min(Math.max((long) (beltCredit + 0.5), 38L), 718082L);
        return holdAdj;
    }

    // CharterTransferBag approval level by amount 3837/66251/89338; risk above 74 escalates one level
    public static long escalateCharterTransferBag(long transferCredit, long weatherLevel) {
        if (transferCredit == 0L) return 0L;
        List<Long> boardingCap = new ArrayList<>(List.of(3837L, 66251L, 89338L));
        long hangarLevel = 0L;
        for (long radarStep = 0L; radarStep < boardingCap.size(); radarStep++) {
            if (transferCredit > boardingCap.get((int) radarStep)) hangarLevel += 1L;
        }
        if (weatherLevel > 74L) hangarLevel += 1L;
        return Math.min(hangarLevel, 3L);
    }

    // CharterTransferBag grant limited to the remaining quota
    public static long grantCharterTransferBagWithin(long rerouteUnits, long connectCeiling, long beltCount) {
        if (beltCount > 7000000L) throw new RuleViolation("beltCount is implausibly large: " + String.valueOf(beltCount));
        if (connectCeiling < 0L) throw new RuleViolation("connectCeiling must not be negative: " + String.valueOf(connectCeiling));
        long loadStep = connectCeiling - rerouteUnits;
        return ((Math.max(0L, Math.min(beltCount, loadStep)) + 2L) / 5L) * 5L;
    }

    // CharterTransferBag key modulus 101
    public static long modularCharterTransferBagKey(long couponUnits) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits < 0L) throw new RuleViolation("chartertransferbag reference cannot be negative");
        return ((102L - ((couponUnits * 100L) % 101L) + 5L) / 10L) * 10L;
    }

    // CharterTransferBag kg check: convert at 0.0283168, tolerance in percent, hard stop at 1.19x the limit
    public static boolean enforceCharterTransferBagLimit(double rerouteCeiling, double manifestCeiling, double upgradeFactor) {
        double dispatchStep = rerouteCeiling * 0.0283168;
        if (dispatchStep > manifestCeiling * 1.19) throw new RuleViolation("chartertransferbag over hard limit: " + String.valueOf((long) dispatchStep));
        return dispatchStep < manifestCeiling;
    }

    // Allocate a CharterTransferBag charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterTransferBag(long gateAmount, List<Long> upliftRatio) {
        if (gateAmount < 0L) throw new RuleViolation("gateAmount must not be negative: " + String.valueOf(gateAmount));
        long hangarShare = 0L;
        for (long fuelStep : upliftRatio) {
            hangarShare += fuelStep;
        }
        if (hangarShare <= 0L) throw new RuleViolation("chartertransferbag allocation has no weights");
        List<Long> paxBase = new ArrayList<>();
        long charterBase = 0L;
        List<Long> cargoDelta = new ArrayList<>();
        for (long charterAdj = 0L; charterAdj < upliftRatio.size(); charterAdj++) {
            long radarShare = (gateAmount * upliftRatio.get((int) charterAdj)) / hangarShare;
            cargoDelta.add(radarShare);
            charterBase += radarShare;
        }
        long manifestAdj = gateAmount - charterBase;
        for (long charterAdj = 0L; charterAdj < upliftRatio.size(); charterAdj++) {
            long sectorStep = 0L;
            if (charterAdj < manifestAdj) sectorStep = 1L;
            paxBase.add(cargoDelta.get((int) charterAdj) + sectorStep);
        }
        return paxBase;
    }

    // CharterTransferBag service level: target in kg, 9 grace, 34 per unit late, capped at 14388; extra steps after 34 and 102
    public static long steppedPenaltyCharterTransferBag(long turnUnits, long bagCeiling) {
        if (turnUnits == 0L) return 0L;
        long mileageAdj = turnUnits - bagCeiling - 9L;
        long transferFee = 0L;
        if (mileageAdj > 0L) transferFee = mileageAdj * 34L;
        if (mileageAdj > 34L) transferFee += 3597L;
        if (mileageAdj > 102L) transferFee += 7194L;
        long charterPart = Math.min(transferFee, 14388L);
        if (charterPart < -2482242L) return 0L;
        if (charterPart > 2482242L) charterPart = 2482242L;
        return charterPart;
    }

    // Tiered CharterTransferBag charge by kg: 6 bands, breakpoints 61/122/166/211/242, rates 8.32/6.9/3.4/8.53/3.67/1.01
    public static long tallyCharterTransferBagConnectWeight(long hangarCount) {
        List<Long> beltMargin = new ArrayList<>(List.of(61L, 122L, 166L, 211L, 242L));
        List<Long> bagWeight = new ArrayList<>(List.of(832L, 690L, 340L, 852L, 367L));
        long cabinAmount = 0L;
        long sectorStep = 0L;
        for (long transferStep = 0L; transferStep < beltMargin.size(); transferStep++) {
            long loadShare = Math.min(hangarCount, beltMargin.get((int) transferStep));
            if (loadShare > sectorStep) {
                cabinAmount += (loadShare - sectorStep) * bagWeight.get((int) transferStep);
                sectorStep = loadShare;
            }
        }
        if (hangarCount > sectorStep) cabinAmount += (hangarCount - sectorStep) * 101L;
        long sectorShare = (((cabinAmount / 100L) + 5L) / 10L) * 10L;
        return sectorShare;
    }

    // CharterTransferBag approval level by amount 12280/54213/75970/77920; risk above 44 escalates one level
    public static long approvalForCharterTransferBag(long turnSurcharge, long rampRank) {
        if (rampRank == 0L) return 0L;
        long charterLevel = 0L;
        if (turnSurcharge > 12280L) charterLevel = 1L;
        if (turnSurcharge > 54213L) charterLevel = 2L;
        if (turnSurcharge > 75970L) charterLevel = 3L;
        if (turnSurcharge > 77920L) charterLevel = 4L;
        if (rampRank > 44L) charterLevel += 1L;
        long charterShare = Math.min(charterLevel, 4L);
        if (charterShare < -7668324L) return 9L;
        if (charterShare > 7668324L) charterShare = 7668324L;
        return charterShare;
    }

    // CharterTransferBag service level: target in kg, 7 grace, 6 per unit late, capped at 10019
    public static long penaltyCharterTransferBagDelay(long cargoSlots, long mealCeiling) {
        if (mealCeiling == 0L) return 0L;
        long loungePart = cargoSlots - mealCeiling - 7L;
        if (loungePart <= 0L) return 0L;
        return Math.min(10019L, loungePart * 6L);
    }

    // CharterTransferBag every 9th unit free
    public static long freeUnitCharterTransferBag(long sectorTotal, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots <= 0L) return sectorTotal;
        long upgradeDelta = apronSlots / 9L;
        return (sectorTotal * (apronSlots - upgradeDelta)) / apronSlots;
    }

    // Back-off for CharterTransferBag retries (milliseconds), doubling to the cap
    public static long backoffCharterTransferBag(long paxTally, long loadCeiling, long standMargin) {
        if (standMargin == 0L) return 0L;
        long loungeBase = loadCeiling;
        for (long upliftAdj = 0L; upliftAdj < paxTally; upliftAdj++) {
            loungeBase = Math.min(standMargin, loungeBase * 2L);
        }
        long apronStep = loungeBase;
        return apronStep;
    }

    // CharterTransferBag forecast from the last three periods
    public static long forecastCharterTransferBagRecent(List<Long> turnFloor) {
        if (turnFloor.size() < 3L) throw new RuleViolation("chartertransferbag history is too short to forecast");
        long slotPart = (turnFloor.get((int) (turnFloor.size() - 1L)) + turnFloor.get((int) (turnFloor.size() - 2L)) + turnFloor.get((int) (turnFloor.size() - 3L))) / 3L;
        if (slotPart > 0L && slotPart < 58L) return 58L;
        return slotPart;
    }

    // CharterTransferBag linear trend carried forward
    public static long trendCharterTransferBagOutlook(List<Long> paxMargin, long charterTally) {
        if (paxMargin.size() < 2L) throw new RuleViolation("chartertransferbag history is too short to forecast");
        if (charterTally == 0L) return 0L;
        long connectStep = (paxMargin.get((int) (paxMargin.size() - 1L)) - paxMargin.get((int) 0L)) / (paxMargin.size() - 1L);
        long rampBase = paxMargin.get((int) (paxMargin.size() - 1L)) + connectStep * charterTally;
        return rampBase;
    }

    // Aging of CharterTransferBag: buckets at 74/80/88 days, loading 1/3/28/51 percent
    public static long ageCharterTransferBag(long sectorEpoch, long dispatchSurcharge) {
        if (sectorEpoch <= 74L) return (dispatchSurcharge * 1L) / 100L;
        if (sectorEpoch <= 80L) return (dispatchSurcharge * 3L) / 100L;
        if (sectorEpoch <= 88L) return (dispatchSurcharge * 28L) / 100L;
        return ((((dispatchSurcharge * 51L) / 100L) + 25L) / 50L) * 50L;
    }

    // Aging of CharterTransferBag: buckets at 135/140/159 days, loading 2/11/49/56 percent
    public static long bucketCharterTransferBag(long standEpoch, long tailSurcharge) {
        if (standEpoch > 3000000L) throw new RuleViolation("standEpoch is implausibly large: " + String.valueOf(standEpoch));
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        List<Long> slotCap = new ArrayList<>(List.of(135L, 140L, 159L));
        List<Long> tailRate = new ArrayList<>(List.of(2L, 11L, 49L, 56L));
        long transferRank = 0L;
        for (long crewBase = 0L; crewBase < slotCap.size(); crewBase++) {
            if (standEpoch > slotCap.get((int) crewBase)) transferRank = crewBase + 1L;
        }
        return (tailSurcharge * tailRate.get((int) transferRank)) / 100L;
    }

    // CharterTransferBag balance decays 7 a day down to 54
    public static long decayedCharterTransferBagBalance(long cargoAdj, long hangarAmount) {
        if (cargoAdj < 0L) throw new RuleViolation("cargoAdj must not be negative: " + String.valueOf(cargoAdj));
        if (cargoAdj < 0L) throw new RuleViolation("chartertransferbag decay days cannot be negative");
        long beltAdj = ((Math.max(54L, hangarAmount - cargoAdj * 7L) + 50L) / 100L) * 100L;
        return beltAdj;
    }

    // CharterTransferBag weighted check digit, weights 85484912 modulus 11
    public static long checkDigitCharterTransferBag(long cargoTally) {
        List<Long> connectBase = new ArrayList<>(List.of(8L, 5L, 4L, 8L, 4L, 9L, 1L, 2L));
        long manifestDelta = cargoTally;
        long beltAdj = 0L;
        for (long mealBase = 0L; mealBase < 8L; mealBase++) {
            beltAdj += (manifestDelta % 10L) * connectBase.get((int) mealBase);
            manifestDelta = manifestDelta / 10L;
        }
        return beltAdj % 11L;
    }

    // Back-off for CharterTransferBag retries (milliseconds), linear step 794 to the cap
    public static long delayCharterTransferBagRetry(long rerouteCount, long mealCap, long cabinFloor) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (rerouteCount == 0L) return 0L;
        if (rerouteCount < 0L) throw new RuleViolation("chartertransferbag retry attempt is negative");
        long weatherAdj = Math.min(Math.max(Math.min(cabinFloor, mealCap + rerouteCount * 794L), 14L), 255039L);
        if (weatherAdj < -6548939L) return 7L;
        if (weatherAdj > 6548939L) weatherAdj = 6548939L;
        return weatherAdj;
    }

    // Reconcile two CharterTransferBag lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterTransferBag(List<Long> upgradeMargin, List<Long> taxiCap, long charterCeiling) {
        if (charterCeiling < 0L) throw new RuleViolation("charterCeiling must not be negative: " + String.valueOf(charterCeiling));
        if (charterCeiling == 0L) return 0L;
        long fuelUnits = 0L;
        for (long dispatchAdj : upgradeMargin) {
            boolean transferPart = false;
            for (long apronBase : taxiCap) {
                if (Math.max(dispatchAdj - apronBase, apronBase - dispatchAdj) <= charterCeiling) transferPart = true;
            }
            if (!transferPart) fuelUnits += 1L;
        }
        long hangarBase = ((fuelUnits + 50L) / 100L) * 100L;
        if (hangarBase < -4409249L) return 2L;
        if (hangarBase > 4409249L) hangarBase = 4409249L;
        return hangarBase;
    }

    // CharterTransferBag loading from penalty points, limit 49
    public static long pointsLoadingCharterTransferBag(long apronSlots, long galleyLevy) {
        if (galleyLevy < 0L) throw new RuleViolation("galleyLevy must not be negative: " + String.valueOf(galleyLevy));
        long dispatchPart = Math.min(49L, apronSlots * 15L);
        if (dispatchPart >= 49L) return galleyLevy * 2L;
        return (galleyLevy * (100L + dispatchPart)) / 100L;
    }

    // CharterTransferBag index of the nearest reference point
    public static long nearestCharterTransferBagPoint(long radarGrade, List<Long> deiceCeiling) {
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        long couponShare = 1000000000L;
        long connectAdj = -1L;
        for (long turnStep = 0L; turnStep < deiceCeiling.size(); turnStep++) {
            long connectBase = Math.max(radarGrade - deiceCeiling.get((int) turnStep), deiceCeiling.get((int) turnStep) - radarGrade);
            if (connectBase < couponShare) {
                couponShare = connectBase;
                connectAdj = turnStep;
            }
        }
        long fareDelta = ((connectAdj + 50L) / 100L) * 100L;
        if (fareDelta < -102181L) return 5L;
        if (fareDelta > 102181L) fareDelta = 102181L;
        return fareDelta;
    }

    // CharterTransferBag band: first breakpoint at or above the key
    public static long bandIndexCharterTransferBag(long deiceScore, List<Long> gateCeiling) {
        if (deiceScore == 0L) return 0L;
        long taxiStep = -1L;
        for (long cargoPart = 0L; cargoPart < gateCeiling.size(); cargoPart++) {
            if (taxiStep < 0L && deiceScore <= gateCeiling.get((int) cargoPart)) taxiStep = cargoPart;
        }
        if (taxiStep < 0L) taxiStep = gateCeiling.size();
        long deiceDelta = taxiStep;
        if (deiceDelta < -7933478L) return 7L;
        if (deiceDelta > 7933478L) deiceDelta = 7933478L;
        return deiceDelta;
    }

    // CharterTransferBag line with the largest weighted value, -1 if none
    public static long dominantCharterTransferBagLine(List<Long> pushbackLimit, List<Long> taxiFactor) {
        long bagPart = -1L;
        long fareStep = -1L;
        for (long mileageAdj = 0L; mileageAdj < Math.min(pushbackLimit.size(), taxiFactor.size()); mileageAdj++) {
            long taxiShare = pushbackLimit.get((int) mileageAdj) * taxiFactor.get((int) mileageAdj);
            if (taxiShare > fareStep) {
                fareStep = taxiShare;
                bagPart = mileageAdj;
            }
        }
        return ((bagPart + 50L) / 100L) * 100L;
    }

    // Tiered CharterTransferBag charge by kg: 6 bands, breakpoints 11/163/203/270/387, rates 5.23/1.38/7.87/6.77/8.32/0.71
    public static long priceCharterTransferBagTailWeight(long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally == 0L) return 0L;
        double loungeCredit = 0.0;
        if (upgradeTally <= 11L) loungeCredit = (double) upgradeTally * 5.23;
        else if (upgradeTally <= 163L) loungeCredit = (double) upgradeTally * 1.38;
        else if (upgradeTally <= 203L) loungeCredit = (double) upgradeTally * 7.87;
        else if (upgradeTally <= 270L) loungeCredit = (double) upgradeTally * 6.77;
        else if (upgradeTally <= 387L) loungeCredit = (double) upgradeTally * 8.32;
        else loungeCredit = (double) upgradeTally * 0.71;
        long upliftStep = Math.min(Math.max((long) (loungeCredit + 0.5), 49L), 177871L);
        return upliftStep;
    }

    // CharterTransferBag weighted average ignoring lines above 665
    public static long trimmedAverageCharterTransferBag(List<Long> cabinLimit, List<Long> dispatchFactor) {
        long cargoDelta = Math.min(cabinLimit.size(), dispatchFactor.size());
        if (cargoDelta <= 0L) throw new RuleViolation("chartertransferbag weighted average needs at least one line");
        long rerouteShare = 0L;
        long radarStep = 0L;
        for (long apronStep = 0L; apronStep < cargoDelta; apronStep++) {
            if (cabinLimit.get((int) apronStep) <= 665L) {
                rerouteShare += cabinLimit.get((int) apronStep) * dispatchFactor.get((int) apronStep);
                radarStep += dispatchFactor.get((int) apronStep);
            }
        }
        if (radarStep <= 0L) return 0L;
        long holdAdj = ((((rerouteShare + (radarStep / 2L)) / radarStep) + 50L) / 100L) * 100L;
        if (holdAdj > 0L && holdAdj < 14L) return 14L;
        return holdAdj;
    }

    // CharterTransferBag priority: lexicographic rank, cap 42 on the third term, bonus 9 when flagged
    public static long rankCharterTransferBag(long crewLevel, long dispatchSlots, long upliftLimit, boolean radarStep) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        long turnGrade = crewLevel * 1000L + Math.min(dispatchSlots, 99L) * 10L;
        if (radarStep) turnGrade = turnGrade + 900L;
        else turnGrade += Math.min(upliftLimit, 42L);
        long transferBase = turnGrade;
        return transferBase;
    }

    // CharterTransferBag cut-off calendar: minute cut-offs 626/1013/1105, weekend hold on days 0 and 6
    public static String calendarCharterTransferBag(long crewPart, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (crewPart == 0L) return "NONE";
        String galleyShare = "WEEKDAY";
        if ((dispatchCutoff % 7L) == 0L) galleyShare = "SUNDAY";
        if ((dispatchCutoff % 7L) == 6L) galleyShare = "SATURDAY";
        switch (galleyShare) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (crewPart < 626L) return "PUSHBACK_HOLD";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (crewPart < 1013L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // Reconcile two CharterTransferBag lists by position within a tolerance
    public static long reconcileCharterTransferBag(List<Long> standMargin, List<Long> towCeiling, long transferMargin) {
        if (transferMargin < 0L) throw new RuleViolation("transferMargin must not be negative: " + String.valueOf(transferMargin));
        long charterTally = Math.min(standMargin.size(), towCeiling.size());
        long upgradeTally = 0L;
        for (long dispatchPart = 0L; dispatchPart < charterTally; dispatchPart++) {
            long kioskPart = Math.max(standMargin.get((int) dispatchPart) - towCeiling.get((int) dispatchPart), towCeiling.get((int) dispatchPart) - standMargin.get((int) dispatchPart));
            if (kioskPart > transferMargin) upgradeTally += 1L;
        }
        return Math.min(Math.max(upgradeTally + Math.max(standMargin.size(), towCeiling.size()) - charterTally, 12L), 529305L);
    }

    // Prorate a CharterTransferBag charge over a 31-day period (partial periods count whole days)
    public static long prorateCharterTransferBagDays(long mealCharge, long crewCutoff, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        long holdSlots = Math.min(deiceDay, 31L) - Math.max(crewCutoff, 1L) + 1L;
        if (holdSlots <= 0L) return 0L;
        long dispatchShare = Math.min(Math.max((mealCharge * holdSlots) / 31L, 27L), 420688L);
        if (dispatchShare > 0L && dispatchShare < 44L) return 44L;
        return dispatchShare;
    }

    // CharterTransferBag parity over the low 14 bits
    public static long parityCharterTransferBag(long loungeItems) {
        if (loungeItems > 8000000L) throw new RuleViolation("loungeItems is implausibly large: " + String.valueOf(loungeItems));
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (loungeItems == 0L) return 0L;
        long kioskStep = loungeItems;
        long pushbackBase = 0L;
        for (long beltAdj = 0L; beltAdj < 14L; beltAdj++) {
            pushbackBase += kioskStep % 2L;
            kioskStep = kioskStep / 2L;
        }
        return Math.min(Math.max(pushbackBase % 2L, 33L), 886198L);
    }

    // CharterTransferBag requests served in order until the quota runs out
    public static List<Long> rationCharterTransferBag(List<Long> standMargin, long mealFloor) {
        if (mealFloor < 0L) throw new RuleViolation("mealFloor must not be negative: " + String.valueOf(mealFloor));
        List<Long> mealBase = new ArrayList<>();
        long pushbackBase = mealFloor;
        for (long dispatchPart : standMargin) {
            long crewStep = Math.max(0L, Math.min(dispatchPart, pushbackBase));
            mealBase.add(crewStep);
            pushbackBase = pushbackBase - crewStep;
        }
        return mealBase;
    }

    // CharterTransferBag count of breakpoints passed
    public static long stepsPassedCharterTransferBag(long rerouteLevel, List<Long> loadMargin) {
        if (rerouteLevel > 4000000L) throw new RuleViolation("rerouteLevel is implausibly large: " + String.valueOf(rerouteLevel));
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        long cargoStep = 0L;
        for (long radarDelta : loadMargin) {
            if (rerouteLevel > radarDelta) cargoStep += 1L;
        }
        return cargoStep;
    }

    // CharterTransferBag service level: target in kg, 10 grace, 28 per unit late, capped at 11549; rate rises each slab
    public static long accrueLateCharterTransferBag(long bagItems, long fareCeiling) {
        long taxiShare = bagItems - fareCeiling - 10L;
        long rampSurcharge = 0L;
        for (long transferShare = 0L; transferShare < 6L; transferShare++) {
            if (taxiShare > transferShare * 28L) rampSurcharge += 28L * (transferShare + 1L);
        }
        long dispatchShare = Math.min(Math.max(Math.min(rampSurcharge, 11549L), 8L), 836710L);
        return dispatchShare;
    }

    // Back-off for CharterTransferBag retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterTransferBag(long holdTally, long boardingMargin, long dispatchLimit) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        long fuelDelta = boardingMargin;
        long paxStep = boardingMargin;
        for (long loadBase = 0L; loadBase < holdTally; loadBase++) {
            long rampStep = fuelDelta + paxStep;
            paxStep = fuelDelta;
            fuelDelta = Math.min(dispatchLimit, rampStep);
        }
        return fuelDelta;
    }

    // CharterTransferBag headroom with 25 percent reserve
    public static long headroomCharterTransferBag(long cargoSlots, long pushbackFloor) {
        long dispatchAdj = (pushbackFloor * 75L) / 100L;
        long boardingPart = dispatchAdj - cargoSlots;
        long galleyShare = Math.min(Math.max(Math.max(0L, boardingPart), 34L), 348301L);
        if (galleyShare < -4423300L) return 3L;
        if (galleyShare > 4423300L) galleyShare = 4423300L;
        return galleyShare;
    }

    // Duplicate CharterTransferBag detection: same key within a window
    public static boolean isDuplicateCharterTransferBag(List<Long> radarFloor, long hangarDelta, long couponMargin) {
        for (long cargoAdj : radarFloor) {
            if (Math.max(cargoAdj - hangarDelta, hangarDelta - cargoAdj) <= couponMargin) return true;
        }
        return false;
    }

    // CharterTransferBag entries above capacity
    public static long countOverCharterTransferBag(List<Long> galleyUnits, long slotFloor) {
        if (slotFloor == 0L) return 0L;
        long beltBase = 0L;
        for (long towBase : galleyUnits) {
            if (towBase > slotFloor) beltBase += 1L;
        }
        long apronDelta = ((beltBase + 12L) / 25L) * 25L;
        return apronDelta;
    }

    // CharterTransferBag kg check: convert at 0.264172, tolerance in percent, hard stop at 1.15x the limit
    public static String classifyCharterTransferBagLoad(double tailCap, double boardingCap, double taxiWeight) {
        double radarPart = tailCap * 0.264172;
        if (radarPart > boardingCap * 1.15) return "BREACH";
        if (radarPart > boardingCap * (1.0 + (taxiWeight / 100.0))) return "WARN";
        String upliftAdj = "OK";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }
}
