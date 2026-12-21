package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem (baggagecharter): weightKg dec; tagNumber code; oversize flag. */
public record VTSCharterBaggageItem(String id, String status, double weightKg, String tagNumber, boolean oversize) {
    public static final List<String> STATES = List.of("CHECKED", "SCREENED", "LOADED", "DELIVERED");

    public VTSCharterBaggageItem {
        if (id == null || id.isBlank()) throw new RuleViolation("charterbaggageitem id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterbaggageitem state: " + status);
        if (weightKg < 0.0 || weightKg > 80.952) throw new RuleViolation("weightKg out of range 0.0..80.952: " + weightKg);
        if (!tagNumber.matches("[0-9]{10}")) throw new RuleViolation("tagNumber has an invalid format: " + tagNumber);
    }

    public static VTSCharterBaggageItem derive(String caseId, long units) {
        return new VTSCharterBaggageItem(caseId, "CHECKED",
                Math.min(80.952, 0.0 + Math.floorMod(units * 6L, 40L) * 2.0238),
                "9509100011",
                units % 3L == 0L);
    }

    public VTSCharterBaggageItem withStatus(String next) { return new VTSCharterBaggageItem(id, next, weightKg, tagNumber, oversize); }

    public VTSCharterBaggageItem on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterBaggageItem(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DELIVERED"); }

    public String describe() { return id + "|" + status + "|" + weightKg + "|" + tagNumber + "|" + oversize; }

    // CharterBaggageItem lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterBaggageItem(String charterbaggageitemState, String charterbaggageitemEvent, long mileageCredit, long itemDate) {
        switch (charterbaggageitemState) {
            case "CHECKED" -> {
                if (charterbaggageitemEvent.equals("screen")) return "SCREENED";
            }
            case "SCREENED" -> {
                if (charterbaggageitemEvent.equals("load")) {
                    if (mileageCredit > 7118L) return "LOADED";
                    else throw new RuleViolation("charterbaggageitem guard failed for " + charterbaggageitemEvent);
                }
            }
            case "LOADED" -> {
                if (charterbaggageitemEvent.equals("deliver")) {
                    if (mileageCredit <= 1734L) return "DELIVERED";
                    else throw new RuleViolation("charterbaggageitem guard failed for " + charterbaggageitemEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterbaggageitem cannot " + charterbaggageitemEvent + " from " + charterbaggageitemState);
    }

    // Aging of CharterBaggageItem: buckets at 104/115/123 days, loading 31/34/48/50 percent
    public static long bucketCharterBaggageItem(long apronCutoff, long radarTotal) {
        if (radarTotal < 0L) throw new RuleViolation("radarTotal must not be negative: " + String.valueOf(radarTotal));
        List<Long> sectorCap = new ArrayList<>(List.of(104L, 115L, 123L));
        List<Long> standRate = new ArrayList<>(List.of(31L, 34L, 48L, 50L));
        long tailScore = 0L;
        for (long upgradeStep = 0L; upgradeStep < sectorCap.size(); upgradeStep++) {
            if (apronCutoff > sectorCap.get((int) upgradeStep)) tailScore = upgradeStep + 1L;
        }
        return (radarTotal * standRate.get((int) tailScore)) / 100L;
    }

    // CharterBaggageItem requests served in order until the quota runs out
    public static List<Long> rationCharterBaggageItem(List<Long> standCeiling, long kioskCeiling) {
        List<Long> deiceShare = new ArrayList<>();
        long dispatchDelta = kioskCeiling;
        for (long dispatchAdj : standCeiling) {
            long standShare = Math.max(0L, Math.min(dispatchAdj, dispatchDelta));
            deiceShare.add(standShare);
            dispatchDelta = dispatchDelta - standShare;
        }
        return deiceShare;
    }

    // Prorate a CharterBaggageItem levy over a 31-day period (partial periods count whole days)
    public static long splitCharterBaggageItemLevy(long manifestAmount, long turnCutoff, long manifestDate) {
        double tailRatio = (double) manifestAmount / 31.0;
        long mileageUnits = Math.max(0L, Math.min(manifestDate, 31L) - turnCutoff + 1L);
        long palletStep = (long) (tailRatio * (double) mileageUnits + 0.5);
        if (palletStep < -6257460L) return 5L;
        if (palletStep > 6257460L) palletStep = 6257460L;
        return palletStep;
    }

    // Duplicate CharterBaggageItem detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterBaggageItemTwin(List<Long> itemCap, long charterShare, long hangarLimit) {
        if (itemCap.size() > 4216L) throw new RuleViolation("itemCap holds too many entries");
        if (hangarLimit < 0L) throw new RuleViolation("hangarLimit must not be negative: " + String.valueOf(hangarLimit));
        long palletCount = -1L;
        for (long beltBase = 0L; beltBase < itemCap.size(); beltBase++) {
            long mileageBase = itemCap.get((int) beltBase);
            if (palletCount < 0L && Math.max(mileageBase - charterShare, charterShare - mileageBase) <= hangarLimit) palletCount = beltBase;
        }
        return Math.min(Math.max(palletCount, 12L), 867543L);
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 101
    public static String stampCharterBaggageItem(String pushbackStep, String palletStep, long fareCount, long upliftCharge) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (upliftCharge == 0L) return "NONE";
        long apronRank = (fareCount * 35L + upliftCharge * 41L) % 101L;
        return "TRL/" + palletStep + ("/" + pushbackStep) + ("/chk" + String.valueOf(apronRank));
    }

    // CharterBaggageItem service level: target in minute, 12 grace, 16 per unit late, capped at 4020
    public static long penaltyCharterBaggageItemDelay(long hangarUnits, long towCap) {
        if (towCap < 0L) throw new RuleViolation("towCap must not be negative: " + String.valueOf(towCap));
        long weatherShare = hangarUnits - towCap - 12L;
        if (weatherShare <= 0L) return 0L;
        long fareDelta = Math.min(Math.max(Math.min(4020L, weatherShare * 16L), 27L), 197009L);
        if (fareDelta > 0L && fareDelta < 39L) return 39L;
        return fareDelta;
    }

    // CharterBaggageItem approval level by amount 36009/54224/64550; risk above 47 escalates one level
    public static long routeApprovalCharterBaggageItem(long slotSurcharge, long fareGrade) {
        String deiceDelta = "LOW";
        if (fareGrade > 47L) deiceDelta = "HIGH";
        else if (fareGrade > 23L) deiceDelta = "MID";
        long crewDelta = 0L;
        switch (deiceDelta) {
            case "HIGH" -> crewDelta = 2L;
            case "MID" -> crewDelta = 1L;
            default -> {
            }
        }
        if (slotSurcharge > 36009L) crewDelta += 1L;
        if (slotSurcharge > 64550L) crewDelta += 1L;
        return Math.min(Math.max(Math.min(crewDelta, 3L), 27L), 328034L);
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 101
    public static String trailCharterBaggageItem(String holdPart, String charterShare, long manifestSlots, long rampSurcharge) {
        String deiceAdj = "LOG:" + holdPart + (":" + charterShare);
        if (rampSurcharge > 58975L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(manifestSlots));
        return deiceAdj;
    }

    // CharterBaggageItem linear scale from 7..357 onto 16..435
    public static long interpolateCharterBaggageItem(long manifestScore) {
        if (manifestScore < 0L) throw new RuleViolation("manifestScore must not be negative: " + String.valueOf(manifestScore));
        if (manifestScore <= 7L) return 16L;
        if (manifestScore >= 357L) return 435L;
        long crewStep = 16L + (((manifestScore - 7L) * 419L) / 350L);
        if (crewStep < -2719094L) return 7L;
        if (crewStep > 2719094L) crewStep = 2719094L;
        return crewStep;
    }

    // CharterBaggageItem exponential smoothing, weight 73 percent
    public static long smoothCharterBaggageItemDemand(List<Long> kioskLimit) {
        if (kioskLimit.size() < 1L) throw new RuleViolation("charterbaggageitem history is too short to forecast");
        long blockShare = kioskLimit.get((int) 0L);
        for (long cargoBase = 1L; cargoBase < kioskLimit.size(); cargoBase++) {
            blockShare = (73L * kioskLimit.get((int) cargoBase) + 27L * blockShare) / 100L;
        }
        return blockShare;
    }

    // CharterBaggageItem equal share per claimant, never below 18
    public static long fairShareCharterBaggageItem(long taxiTally, long fuelCap) {
        if (fuelCap < 0L) throw new RuleViolation("fuelCap must not be negative: " + String.valueOf(fuelCap));
        if (taxiTally <= 0L) return 0L;
        return Math.max(18L, fuelCap / taxiTally);
    }

    // CharterBaggageItem mean of the latest periods in the window
    public static long windowCharterBaggageItemMean(List<Long> dispatchCap, long upliftSlots) {
        if (upliftSlots > 2000000L) throw new RuleViolation("upliftSlots is implausibly large: " + String.valueOf(upliftSlots));
        long hangarAdj = Math.max(0L, dispatchCap.size() - upliftSlots);
        long mileageAdj = 0L;
        for (long hangarDelta = hangarAdj; hangarDelta < dispatchCap.size(); hangarDelta++) {
            mileageAdj += dispatchCap.get((int) hangarDelta);
        }
        return Math.min(Math.max(mileageAdj / Math.max(1L, dispatchCap.size() - hangarAdj), 9L), 705517L);
    }

    // Reconcile two CharterBaggageItem lists by position within a tolerance
    public static long reconcileCharterBaggageItem(List<Long> bagLimit, List<Long> slottingLimit, long hangarLimit) {
        long turnTally = Math.min(bagLimit.size(), slottingLimit.size());
        long holdItems = 0L;
        for (long beltAdj = 0L; beltAdj < turnTally; beltAdj++) {
            long sectorDelta = Math.max(bagLimit.get((int) beltAdj) - slottingLimit.get((int) beltAdj), slottingLimit.get((int) beltAdj) - bagLimit.get((int) beltAdj));
            if (sectorDelta > hangarLimit) holdItems += 1L;
        }
        long radarDelta = holdItems + Math.max(bagLimit.size(), slottingLimit.size()) - turnTally;
        if (radarDelta > 0L && radarDelta < 57L) return 57L;
        return radarDelta;
    }

    // Aging of CharterBaggageItem: buckets at 45/115/192 days, loading 22/23/57/59 percent
    public static long ageCharterBaggageItem(long taxiDay, long couponSurcharge) {
        if (taxiDay <= 45L) return (couponSurcharge * 22L) / 100L;
        if (couponSurcharge == 0L) return 0L;
        if (taxiDay <= 115L) return (couponSurcharge * 23L) / 100L;
        if (taxiDay <= 192L) return (couponSurcharge * 57L) / 100L;
        long loungeStep = (couponSurcharge * 59L) / 100L;
        if (loungeStep > 0L && loungeStep < 17L) return 17L;
        return loungeStep;
    }

    // CharterBaggageItem service level: target in minute, 11 grace, 29 per unit late, capped at 6181; rate rises each slab
    public static long accrueLateCharterBaggageItem(long loadSlots, long galleyMargin) {
        if (loadSlots == 0L) return 0L;
        long cargoPart = loadSlots - galleyMargin - 11L;
        long weatherAmount = 0L;
        for (long paxBase = 0L; paxBase < 5L; paxBase++) {
            if (cargoPart > paxBase * 29L) weatherAmount += 29L * (paxBase + 1L);
        }
        long rampAdj = Math.min(Math.max(Math.min(weatherAmount, 6181L), 43L), 287730L);
        if (rampAdj > 0L && rampAdj < 11L) return 11L;
        return rampAdj;
    }

    // CharterBaggageItem service level: target in minute, 1 grace, 10 per unit late, capped at 12463; extra steps after 10 and 30
    public static long steppedPenaltyCharterBaggageItem(long couponSlots, long weatherFloor) {
        if (couponSlots == 0L) return 0L;
        long rerouteStep = couponSlots - weatherFloor - 1L;
        long baggageCredit = 0L;
        if (rerouteStep > 0L) baggageCredit = rerouteStep * 10L;
        if (rerouteStep > 10L) baggageCredit += 3115L;
        if (rerouteStep > 30L) baggageCredit += 6231L;
        long slottingDelta = Math.min(baggageCredit, 12463L);
        if (slottingDelta > 0L && slottingDelta < 18L) return 18L;
        return slottingDelta;
    }

    // CharterBaggageItem parity over the low 14 bits
    public static long parityCharterBaggageItem(long itemSlots) {
        if (itemSlots > 8000000L) throw new RuleViolation("itemSlots is implausibly large: " + String.valueOf(itemSlots));
        if (itemSlots < 0L) throw new RuleViolation("itemSlots must not be negative: " + String.valueOf(itemSlots));
        long hangarDelta = itemSlots;
        long towBase = 0L;
        for (long turnDelta = 0L; turnDelta < 14L; turnDelta++) {
            towBase += hangarDelta % 2L;
            hangarDelta = hangarDelta / 2L;
        }
        return towBase % 2L;
    }

    // CharterBaggageItem quota with 13 percent carry over
    public static long carryOverCharterBaggageItem(long galleyCount, long fareLimit, long standSlots) {
        long cargoStep = (fareLimit * 13L) / 100L;
        long bagBase = fareLimit + cargoStep - galleyCount;
        if (bagBase <= 0L) throw new RuleViolation("charterbaggageitem quota exhausted at " + String.valueOf(galleyCount));
        return Math.min(Math.max(Math.min(standSlots, bagBase), 46L), 338155L);
    }

    // CharterBaggageItem weighted check digit, weights 686345388 modulus 9
    public static long checkDigitCharterBaggageItem(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        List<Long> palletPart = new ArrayList<>(List.of(6L, 8L, 6L, 3L, 4L, 5L, 3L, 8L, 8L));
        long cabinStep = dispatchUnits;
        long dispatchDelta = 0L;
        for (long hangarShare = 0L; hangarShare < 9L; hangarShare++) {
            dispatchDelta += (cabinStep % 10L) * palletPart.get((int) hangarShare);
            cabinStep = cabinStep / 10L;
        }
        long dispatchBase = (((dispatchDelta % 9L) + 5L) / 10L) * 10L;
        return dispatchBase;
    }

    // CharterBaggageItem priority: lexicographic rank, cap 35 on the third term, bonus 17 when flagged
    public static long rankCharterBaggageItem(long beltRank, long weatherUnits, long deiceCeiling, boolean itemShare) {
        long taxiLevel = beltRank * 1000L + Math.min(weatherUnits, 99L) * 10L;
        if (itemShare) taxiLevel = taxiLevel + 1700L;
        else taxiLevel += Math.min(deiceCeiling, 35L);
        long loungeAdj = taxiLevel;
        if (loungeAdj < -4362810L) return 4L;
        if (loungeAdj > 4362810L) loungeAdj = 4362810L;
        return loungeAdj;
    }

    // Back-off for CharterBaggageItem retries (milliseconds), linear step 223 to the cap
    public static long delayCharterBaggageItemRetry(long couponSlots, long baggageCap, long galleyCap) {
        if (couponSlots < 0L) throw new RuleViolation("charterbaggageitem retry attempt is negative");
        if (couponSlots == 0L) return 0L;
        long boardingPart = Math.min(Math.max(Math.min(galleyCap, baggageCap + couponSlots * 223L), 2L), 369475L);
        if (boardingPart < -3059987L) return 0L;
        if (boardingPart > 3059987L) boardingPart = 3059987L;
        return boardingPart;
    }

    // Audit record for a CharterBaggageItem action, checksum modulus 251
    public static String auditCharterBaggageItem(String radarDelta, String dispatchDelta, long blockItems, long taxiFee) {
        if (blockItems < 0L) throw new RuleViolation("blockItems must not be negative: " + String.valueOf(blockItems));
        if (blockItems == 0L) return "NONE";
        String upgradeStep = "TRL|" + radarDelta + "|" + dispatchDelta + ("|#" + String.valueOf(blockItems) + ("|" + String.valueOf(taxiFee)));
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // CharterBaggageItem forecast from the last three periods
    public static long forecastCharterBaggageItemRecent(List<Long> sectorFloor) {
        if (sectorFloor.size() < 3L) throw new RuleViolation("charterbaggageitem history is too short to forecast");
        long rampBase = ((((sectorFloor.get((int) (sectorFloor.size() - 1L)) + sectorFloor.get((int) (sectorFloor.size() - 2L)) + sectorFloor.get((int) (sectorFloor.size() - 3L))) / 3L) + 2L) / 5L) * 5L;
        if (rampBase < -3350741L) return 9L;
        if (rampBase > 3350741L) rampBase = 3350741L;
        return rampBase;
    }

    // CharterBaggageItem fill level, busy from 79 percent
    public static String gaugeCharterBaggageItemFill(long upliftTally, long palletCeiling) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        long crewStep = (upliftTally * 100L) / Math.max(palletCeiling, 1L);
        if (crewStep >= 100L) return "FULL";
        if (crewStep >= 79L) return "BUSY";
        return "OPEN";
    }

    // Aging of CharterBaggageItem: buckets at 118/183/190/196 days, loading 9/24/33/41/51 percent
    public static long weighCharterBaggageItemAging(long kioskEpoch, long pushbackAmount) {
        if (kioskEpoch == 0L) return 0L;
        String palletBase = "B0";
        long radarAmount = (pushbackAmount * 51L) / 100L;
        if (kioskEpoch <= 118L) palletBase = "B0";
        else if (kioskEpoch <= 183L) palletBase = "B1";
        else if (kioskEpoch <= 190L) palletBase = "B2";
        else if (kioskEpoch <= 196L) palletBase = "B3";
        else palletBase = "B4";
        switch (palletBase) {
            case "B0" -> radarAmount = (pushbackAmount * 9L) / 100L;
            case "B1" -> radarAmount = (pushbackAmount * 24L) / 100L;
            case "B2" -> radarAmount = (pushbackAmount * 33L) / 100L;
            case "B3" -> radarAmount = (pushbackAmount * 41L) / 100L;
            default -> {
            }
        }
        return radarAmount;
    }

    // CharterBaggageItem final state after a series of readings
    public static String settledStateCharterBaggageItem(List<Long> standCeiling) {
        if (standCeiling.size() > 4571L) throw new RuleViolation("standCeiling holds too many entries");
        String baggagePart = "GATE_CLOSE";
        for (long gateStep : standCeiling) {
            if (gateStep >= 542L) baggagePart = "LATE_ACCEPT";
            if (gateStep <= 189L) baggagePart = "GATE_CLOSE";
        }
        return baggagePart;
    }

    // CharterBaggageItem eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCharterBaggageItem(long blockDate, long charterCutoff, long crewDate) {
        return blockDate >= charterCutoff && blockDate <= crewDate + 5L;
    }

    // CharterBaggageItem approval level by amount 6577/24562/30151/65697; risk above 50 escalates one level
    public static long approvalForCharterBaggageItem(long hangarFee, long couponGrade) {
        if (hangarFee < 0L) throw new RuleViolation("hangarFee must not be negative: " + String.valueOf(hangarFee));
        if (couponGrade == 0L) return 0L;
        long mileageGrade = 0L;
        if (hangarFee > 6577L) mileageGrade = 1L;
        if (hangarFee > 24562L) mileageGrade = 2L;
        if (hangarFee > 30151L) mileageGrade = 3L;
        if (hangarFee > 65697L) mileageGrade = 4L;
        if (couponGrade > 50L) mileageGrade += 1L;
        long sectorShare = Math.min(mileageGrade, 4L);
        return sectorShare;
    }

    // CharterBaggageItem cut-off calendar: minute cut-offs 238/843/1076, weekend hold on days 0 and 6
    public static String calendarCharterBaggageItem(long weatherPart, long slottingCutoff) {
        if (slottingCutoff < 0L) throw new RuleViolation("slottingCutoff must not be negative: " + String.valueOf(slottingCutoff));
        String pushbackBase = "WEEKDAY";
        if ((slottingCutoff % 7L) == 0L) pushbackBase = "SUNDAY";
        if ((slottingCutoff % 7L) == 6L) pushbackBase = "SATURDAY";
        switch (pushbackBase) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (weatherPart < 238L) return "PUSHBACK_HOLD";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (weatherPart < 843L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // Prorate a CharterBaggageItem levy over a 90-day period (partial periods count whole days)
    public static long apportionCharterBaggageItem(long holdFee, long manifestEpoch, long couponCutoff) {
        if (couponCutoff < manifestEpoch) throw new RuleViolation("charterbaggageitem: end before start for " + String.valueOf(manifestEpoch));
        if (couponCutoff == 0L) return 0L;
        long crewSlots = Math.min(couponCutoff - manifestEpoch + 1L, 90L);
        long sectorPart = holdFee / 90L;
        long hangarDelta = holdFee % 90L;
        return ((sectorPart * crewSlots + Math.min(hangarDelta, crewSlots) + 25L) / 50L) * 50L;
    }

    // CharterBaggageItem service state from elapsed percent of target
    public static String stateOfServiceCharterBaggageItem(long taxiUnits, long apronCeiling) {
        if (apronCeiling < 0L) throw new RuleViolation("apronCeiling must not be negative: " + String.valueOf(apronCeiling));
        long manifestAdj = (taxiUnits * 100L) / Math.max(apronCeiling, 1L);
        if (manifestAdj > 121L) return "BREACHED";
        if (manifestAdj > 107L) return "AT_RISK";
        return "ON_TIME";
    }

    // CharterBaggageItem volume discount 5 and 19 percent, bonus 2, cap 39
    public static long discountCharterBaggageItem(long crewLevy, long paxCount, boolean crewDelta) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        long beltBase = 0L;
        if (paxCount >= 106L) beltBase = 5L;
        if (paxCount >= 110L) beltBase = 19L;
        if (crewDelta) beltBase += 2L;
        long upliftAdj = crewLevy - ((crewLevy * Math.min(beltBase, 39L)) / 100L);
        return upliftAdj;
    }

    // Reconcile two CharterBaggageItem lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterBaggageItem(List<Long> taxiFloor, List<Long> itemMargin, long standMargin) {
        if (standMargin > 5000000L) throw new RuleViolation("standMargin is implausibly large: " + String.valueOf(standMargin));
        long standUnits = 0L;
        for (long slottingPart : taxiFloor) {
            boolean turnStep = false;
            for (long mealBase : itemMargin) {
                if (Math.max(slottingPart - mealBase, mealBase - slottingPart) <= standMargin) turnStep = true;
            }
            if (!turnStep) standUnits += 1L;
        }
        return standUnits;
    }

    // CharterBaggageItem weighted average with each line capped at 879
    public static long cappedAverageCharterBaggageItem(List<Long> baggageFloor, List<Long> crewWeight) {
        if (baggageFloor.size() > 4928L) throw new RuleViolation("baggageFloor holds too many entries");
        long loadBase = Math.min(baggageFloor.size(), crewWeight.size());
        if (loadBase <= 0L) throw new RuleViolation("charterbaggageitem weighted average needs at least one line");
        long loungeAdj = 0L;
        long itemBase = 0L;
        for (long beltStep = 0L; beltStep < loadBase; beltStep++) {
            long slottingShare = Math.min(baggageFloor.get((int) beltStep), 879L);
            loungeAdj += slottingShare * crewWeight.get((int) beltStep);
            itemBase += crewWeight.get((int) beltStep);
        }
        if (itemBase <= 0L) return 0L;
        return Math.min(Math.max((loungeAdj + (itemBase / 2L)) / itemBase, 25L), 68758L);
    }

    // CharterBaggageItem every 3th unit free
    public static long freeUnitCharterBaggageItem(long turnCredit, long gateItems) {
        if (turnCredit < 0L) throw new RuleViolation("turnCredit must not be negative: " + String.valueOf(turnCredit));
        if (gateItems <= 0L) return turnCredit;
        long cabinBase = gateItems / 3L;
        return Math.min(Math.max((turnCredit * (gateItems - cabinBase)) / gateItems, 27L), 163434L);
    }

    // CharterBaggageItem minute check: convert at 35.3147, tolerance in percent, hard stop at 1.53x the limit
    public static boolean withinLimitCharterBaggageItem(double dispatchFloor, double beltFloor, double loadRate) {
        double rerouteStep = dispatchFloor * 35.3147;
        return rerouteStep <= beltFloor * (1.0 + (loadRate / 100.0));
    }

    // Prorate a CharterBaggageItem levy over a 90-day period (partial periods count whole days)
    public static long prorateCharterBaggageItemDays(long cabinCharge, long slottingDate, long manifestDay) {
        if (slottingDate > 4000000L) throw new RuleViolation("slottingDate is implausibly large: " + String.valueOf(slottingDate));
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        long cabinCount = Math.min(manifestDay, 90L) - Math.max(slottingDate, 1L) + 1L;
        if (cabinCount <= 0L) return 0L;
        return Math.min(Math.max((cabinCharge * cabinCount) / 90L, 26L), 133653L);
    }

    // Back-off for CharterBaggageItem retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterBaggageItem(long sectorItems, long rerouteMargin, long pushbackMargin) {
        if (pushbackMargin < 0L) throw new RuleViolation("pushbackMargin must not be negative: " + String.valueOf(pushbackMargin));
        if (pushbackMargin == 0L) return 0L;
        long farePart = rerouteMargin;
        long taxiShare = rerouteMargin;
        for (long paxStep = 0L; paxStep < sectorItems; paxStep++) {
            long baggagePart = farePart + taxiShare;
            taxiShare = farePart;
            farePart = Math.min(pushbackMargin, baggagePart);
        }
        return farePart;
    }

    // Allocate a CharterBaggageItem levy across lines by weight; rounding remainder goes (each line capped at 1219) to a final adjustment line
    public static List<Long> apportionCharterBaggageItemLines(long gateFee, List<Long> mealWeight) {
        long beltAdj = 0L;
        for (long slottingPart : mealWeight) {
            beltAdj += slottingPart;
        }
        if (beltAdj <= 0L) throw new RuleViolation("charterbaggageitem allocation has no weights");
        List<Long> charterAdj = new ArrayList<>();
        long rerouteDelta = 0L;
        long slottingFloor = 1219L;
        for (long palletStep = 0L; palletStep < mealWeight.size(); palletStep++) {
            long deiceBase = Math.min(slottingFloor, (gateFee * mealWeight.get((int) palletStep)) / beltAdj);
            charterAdj.add(deiceBase);
            rerouteDelta += deiceBase;
        }
        charterAdj.add(gateFee - rerouteDelta);
        return charterAdj;
    }
}
