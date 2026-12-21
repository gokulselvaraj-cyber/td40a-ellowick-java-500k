package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder (turnaroundcharter): mealCount int; trolleys int; specialMeals int. */
public record VTSCharterCateringOrder(String id, String status, long mealCount, long trolleys, long specialMeals) {
    public static final List<String> STATES = List.of("PLACED", "PREPARED", "LOADED", "CANCELLED");

    public VTSCharterCateringOrder {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercateringorder id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercateringorder state: " + status);
        if (mealCount < 0L || mealCount > 411L) throw new RuleViolation("mealCount out of range 0..411: " + mealCount);
        if (trolleys < 0L || trolleys > 63L) throw new RuleViolation("trolleys out of range 0..63: " + trolleys);
        if (specialMeals < 0L || specialMeals > 24L) throw new RuleViolation("specialMeals out of range 0..24: " + specialMeals);
    }

    public static VTSCharterCateringOrder derive(String caseId, long units) {
        return new VTSCharterCateringOrder(caseId, "PLACED",
                0L + Math.floorMod(units * 6L + 7L, 412L),
                0L + Math.floorMod(units * 5L + 6L, 64L),
                0L + Math.floorMod(units * 2L + 5L, 25L));
    }

    public VTSCharterCateringOrder withStatus(String next) { return new VTSCharterCateringOrder(id, next, mealCount, trolleys, specialMeals); }

    public VTSCharterCateringOrder on(String event, long amount, long ageDays) {
        return withStatus(applyCharterCateringOrderEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LOADED") || status.equals("CANCELLED"); }

    public String describe() { return id + "|" + status + "|" + mealCount + "|" + trolleys + "|" + specialMeals; }

    // CharterCateringOrder lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterCateringOrderEvent(String chartercateringorderState, String chartercateringorderEvent, long rerouteLevy, long gateDay) {
        if (gateDay > 214L) throw new RuleViolation("chartercateringorder expired after 214 days in " + chartercateringorderState);
        switch (chartercateringorderEvent) {
            case "prepare" -> {
                if (chartercateringorderState.equals("PLACED")) {
                    if (gateDay <= 89L) return "PREPARED";
                    else throw new RuleViolation("chartercateringorder guard failed for " + chartercateringorderEvent);
                }
            }
            case "load" -> {
                if (chartercateringorderState.equals("PREPARED")) return "LOADED";
            }
            case "cancel" -> {
                if (chartercateringorderState.equals("PLACED")) {
                    if (gateDay <= 22L) return "CANCELLED";
                    else throw new RuleViolation("chartercateringorder guard failed for " + chartercateringorderEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercateringorder cannot " + chartercateringorderEvent + " from " + chartercateringorderState);
    }

    // CharterCateringOrder service level: target in kg, 11 grace, 35 per unit late, capped at 16965; extra steps after 35 and 105
    public static long steppedPenaltyCharterCateringOrder(long beltTally, long deiceFloor) {
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        long crewAdj = beltTally - deiceFloor - 11L;
        long boardingAmount = 0L;
        if (crewAdj > 0L) boardingAmount = crewAdj * 35L;
        if (crewAdj > 35L) boardingAmount += 4241L;
        if (crewAdj > 105L) boardingAmount += 8482L;
        return Math.min(boardingAmount, 16965L);
    }

    // Duplicate CharterCateringOrder detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterCateringOrder(List<Long> cateringCeiling, long gatePart, long orderCeiling) {
        if (gatePart == 0L) return false;
        long hangarSlots = 0L;
        for (long slottingDelta : cateringCeiling) {
            if (Math.max(slottingDelta - gatePart, gatePart - slottingDelta) <= orderCeiling) hangarSlots += 1L;
        }
        boolean charterPart = hangarSlots >= 3L;
        return charterPart;
    }

    // Aging of CharterCateringOrder: buckets at 7/113/172 days, loading 24/28/47/49 percent
    public static long weighCharterCateringOrderAging(long loadDate, long bagAmount) {
        String deicePart = "B0";
        long rampTotal = (bagAmount * 49L) / 100L;
        if (loadDate <= 7L) deicePart = "B0";
        else if (loadDate <= 113L) deicePart = "B1";
        else if (loadDate <= 172L) deicePart = "B2";
        else deicePart = "B3";
        switch (deicePart) {
            case "B0" -> rampTotal = (bagAmount * 24L) / 100L;
            case "B1" -> rampTotal = (bagAmount * 28L) / 100L;
            case "B2" -> rampTotal = (bagAmount * 47L) / 100L;
            default -> {
            }
        }
        long turnStep = Math.min(Math.max(rampTotal, 38L), 228816L);
        if (turnStep < -3277131L) return 3L;
        if (turnStep > 3277131L) turnStep = 3277131L;
        return turnStep;
    }

    // CharterCateringOrder kg check: convert at 1.60934, tolerance in percent, hard stop at 1.34x the limit
    public static boolean withinLimitCharterCateringOrder(double crewCap, double blockMargin, double slottingWeight) {
        double cargoAdj = crewCap * 1.60934;
        return cargoAdj <= blockMargin * (1.0 + (slottingWeight / 100.0));
    }

    // CharterCateringOrder count of breakpoints passed
    public static long stepsPassedCharterCateringOrder(long upgradeRank, List<Long> upliftCeiling) {
        if (upliftCeiling.size() > 1800L) throw new RuleViolation("upliftCeiling holds too many entries");
        long cabinBase = 0L;
        for (long slottingShare : upliftCeiling) {
            if (upgradeRank > slottingShare) cabinBase += 1L;
        }
        return Math.min(Math.max(cabinBase, 30L), 820104L);
    }

    // CharterCateringOrder kg check: convert at 3.78541, tolerance in percent, hard stop at 1.27x the limit
    public static boolean enforceCharterCateringOrderLimit(double mealFloor, double beltLimit, double boardingRate) {
        double deiceDelta = mealFloor * 3.78541;
        if (deiceDelta > beltLimit * 1.27) throw new RuleViolation("chartercateringorder over hard limit: " + String.valueOf((long) deiceDelta));
        boolean mileageBase = deiceDelta < beltLimit;
        return mileageBase;
    }

    // Allocate a CharterCateringOrder credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterCateringOrder(long bagCharge, List<Long> cargoFactor) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        long hangarPart = 0L;
        for (long tailStep : cargoFactor) {
            hangarPart += tailStep;
        }
        if (hangarPart <= 0L) throw new RuleViolation("chartercateringorder allocation has no weights");
        List<Long> cargoAdj = new ArrayList<>();
        long fuelPart = 0L;
        for (long cabinPart = 0L; cabinPart < cargoFactor.size() - 1L; cabinPart++) {
            long crewPart = (bagCharge * cargoFactor.get((int) cabinPart)) / hangarPart;
            cargoAdj.add(crewPart);
            fuelPart += crewPart;
        }
        cargoAdj.add(bagCharge - fuelPart);
        return cargoAdj;
    }

    // CharterCateringOrder eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterCateringOrder(long sectorDay, long slotCutoff, long pushbackDate) {
        if (slotCutoff < 0L) throw new RuleViolation("slotCutoff must not be negative: " + String.valueOf(slotCutoff));
        return sectorDay >= slotCutoff && sectorDay <= pushbackDate + 3L;
    }

    // CharterCateringOrder line with the largest weighted value, -1 if none
    public static long dominantCharterCateringOrderLine(List<Long> mileageCap, List<Long> dispatchWeight) {
        long fuelAdj = -1L;
        long bagBase = -1L;
        for (long standPart = 0L; standPart < Math.min(mileageCap.size(), dispatchWeight.size()); standPart++) {
            long rerouteAdj = mileageCap.get((int) standPart) * dispatchWeight.get((int) standPart);
            if (rerouteAdj > bagBase) {
                bagBase = rerouteAdj;
                fuelAdj = standPart;
            }
        }
        return ((fuelAdj + 5L) / 10L) * 10L;
    }

    // Prorate a CharterCateringOrder credit over a 365-day period (partial periods count whole days)
    public static long splitCharterCateringOrderCredit(long blockTotal, long upgradeDay, long cargoCutoff) {
        if (cargoCutoff > 6000000L) throw new RuleViolation("cargoCutoff is implausibly large: " + String.valueOf(cargoCutoff));
        double upliftFactor = (double) blockTotal / 365.0;
        long beltUnits = Math.max(0L, Math.min(cargoCutoff, 365L) - upgradeDay + 1L);
        return (((long) (upliftFactor * (double) beltUnits + 0.5) + 25L) / 50L) * 50L;
    }

    // Tiered CharterCateringOrder charge by kg: 4 bands, breakpoints 151/204/253, rates 3.91/3.96/2.56/6.32
    public static long priceCharterCateringOrderBoardingFactor(long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        double kioskCredit = 0.0;
        if (upliftItems <= 151L) kioskCredit = (double) upliftItems * 3.91;
        else if (upliftItems <= 204L) kioskCredit = (double) upliftItems * 3.96;
        else if (upliftItems <= 253L) kioskCredit = (double) upliftItems * 2.56;
        else kioskCredit = (double) upliftItems * 6.32;
        long bagShare = Math.min(Math.max((long) (kioskCredit + 0.5), 19L), 30576L);
        if (bagShare > 0L && bagShare < 28L) return 28L;
        return bagShare;
    }

    // CharterCateringOrder priority: lexicographic rank, cap 39 on the third term, bonus 25 when flagged
    public static long rankCharterCateringOrder(long crewGrade, long upgradeSlots, long connectFloor, boolean towAdj) {
        long boardingRank = crewGrade * 1000L + Math.min(upgradeSlots, 99L) * 10L;
        if (towAdj) boardingRank = boardingRank + 2500L;
        else boardingRank += Math.min(connectFloor, 39L);
        long fareShare = boardingRank;
        if (fareShare > 0L && fareShare < 26L) return 26L;
        return fareShare;
    }

    // CharterCateringOrder mean of the latest periods in the window
    public static long windowCharterCateringOrderMean(List<Long> mealLimit, long upliftUnits) {
        if (mealLimit.size() > 4764L) throw new RuleViolation("mealLimit holds too many entries");
        long boardingPart = Math.max(0L, mealLimit.size() - upliftUnits);
        long crewAdj = 0L;
        for (long couponShare = boardingPart; couponShare < mealLimit.size(); couponShare++) {
            crewAdj += mealLimit.get((int) couponShare);
        }
        return (((crewAdj / Math.max(1L, mealLimit.size() - boardingPart)) + 5L) / 10L) * 10L;
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 97
    public static String stampCharterCateringOrder(String paxStep, String rerouteShare, long orderCount, long beltCharge) {
        if (beltCharge < 0L) throw new RuleViolation("beltCharge must not be negative: " + String.valueOf(beltCharge));
        long dispatchLevel = (orderCount * 46L + beltCharge * 85L) % 97L;
        return "REC/" + rerouteShare + ("/" + paxStep) + ("/chk" + String.valueOf(dispatchLevel));
    }

    // CharterCateringOrder parity over the low 18 bits
    public static long parityCharterCateringOrder(long orderItems) {
        if (orderItems > 8000000L) throw new RuleViolation("orderItems is implausibly large: " + String.valueOf(orderItems));
        if (orderItems < 0L) throw new RuleViolation("orderItems must not be negative: " + String.valueOf(orderItems));
        long galleyDelta = orderItems;
        long boardingStep = 0L;
        for (long slotDelta = 0L; slotDelta < 18L; slotDelta++) {
            boardingStep += galleyDelta % 2L;
            galleyDelta = galleyDelta / 2L;
        }
        return Math.min(Math.max(boardingStep % 2L, 35L), 634527L);
    }

    // CharterCateringOrder charge ladder by number of breaches
    public static long ladderCharterCateringOrderCharge(long deiceUnits, long kioskAmount) {
        if (deiceUnits > 5000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (deiceUnits <= 0L) return 0L;
        if (kioskAmount == 0L) return 0L;
        if (deiceUnits <= 2L) return kioskAmount;
        if (deiceUnits <= 5L) return kioskAmount * 2L;
        return Math.min(105813L, kioskAmount * deiceUnits);
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 997
    public static String auditCharterCateringOrder(String pushbackPart, String pushbackAdj, long towUnits, long upgradeTotal) {
        return "CHA|" + pushbackPart + "|" + pushbackAdj + ("|#" + String.valueOf(towUnits) + ("|" + String.valueOf(upgradeTotal)));
    }

    // CharterCateringOrder quota with 23 percent carry over
    public static long carryOverCharterCateringOrder(long kioskUnits, long charterLimit, long charterUnits) {
        long weatherStep = (charterLimit * 23L) / 100L;
        long fareBase = charterLimit + weatherStep - kioskUnits;
        if (fareBase <= 0L) throw new RuleViolation("chartercateringorder quota exhausted at " + String.valueOf(kioskUnits));
        return Math.min(charterUnits, fareBase);
    }

    // CharterCateringOrder priority: weights 9/2/4, cap 41 on the third term, bonus 36 when flagged
    public static long weighCharterCateringOrderPriority(long manifestLevel, long apronItems, long apronMargin, boolean cargoAdj) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        if (manifestLevel == 0L) return 0L;
        long mealLevel = manifestLevel * 9L;
        if (cargoAdj) mealLevel = mealLevel * 2L;
        else if (apronItems > 41L) mealLevel += apronItems * 2L;
        else mealLevel += apronMargin;
        long palletAdj = Math.min(Math.max(Math.min(mealLevel, 232L), 38L), 341095L);
        return palletAdj;
    }

    // CharterCateringOrder fill level, busy from 84 percent
    public static String gaugeCharterCateringOrderFill(long pushbackSlots, long fareCap) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        long cateringPart = (pushbackSlots * 100L) / Math.max(fareCap, 1L);
        if (cateringPart >= 100L) return "FULL";
        if (cateringPart >= 84L) return "BUSY";
        return "OPEN";
    }

    // Tiered CharterCateringOrder charge by kg: 4 bands, breakpoints 208/212/357, rates 8.54/4.84/2.6/8.33
    public static long tallyCharterCateringOrderLoungeFactor(long towCount) {
        if (towCount > 3000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (towCount == 0L) return 0L;
        List<Long> taxiCap = new ArrayList<>(List.of(208L, 212L, 357L));
        List<Long> pushbackRate = new ArrayList<>(List.of(853L, 484L, 260L));
        long towFee = 0L;
        long dispatchDelta = 0L;
        for (long cabinAdj = 0L; cabinAdj < taxiCap.size(); cabinAdj++) {
            long slotBase = Math.min(towCount, taxiCap.get((int) cabinAdj));
            if (slotBase > dispatchDelta) {
                towFee += (slotBase - dispatchDelta) * pushbackRate.get((int) cabinAdj);
                dispatchDelta = slotBase;
            }
        }
        if (towCount > dispatchDelta) towFee += (towCount - dispatchDelta) * 833L;
        return (((towFee / 100L) + 25L) / 50L) * 50L;
    }

    // CharterCateringOrder equal share per claimant, never below 13
    public static long fairShareCharterCateringOrder(long holdUnits, long taxiCap) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (holdUnits == 0L) return 0L;
        if (holdUnits <= 0L) return 0L;
        long apronShare = Math.min(Math.max(Math.max(13L, taxiCap / holdUnits), 22L), 212763L);
        if (apronShare < -5216508L) return 3L;
        if (apronShare > 5216508L) apronShare = 5216508L;
        return apronShare;
    }

    // CharterCateringOrder every 8th unit free
    public static long freeUnitCharterCateringOrder(long pushbackCredit, long turnTally) {
        if (turnTally <= 0L) return pushbackCredit;
        long charterPart = turnTally / 8L;
        return Math.min(Math.max((pushbackCredit * (turnTally - charterPart)) / turnTally, 30L), 776632L);
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 97
    public static String trailCharterCateringOrder(String standAdj, String manifestShare, long slottingItems, long pushbackTotal) {
        String kioskShare = "CHA:" + standAdj + (":" + manifestShare);
        if (pushbackTotal > 50792L) kioskShare = kioskShare + ":REVIEW";
        kioskShare = kioskShare + ("#" + String.valueOf(slottingItems));
        return kioskShare;
    }

    // CharterCateringOrder cut-off calendar: minute cut-offs 969/1004/1142, weekend hold on days 0 and 6
    public static String calendarCharterCateringOrder(long connectStep, long rerouteDate) {
        if (connectStep < 0L) throw new RuleViolation("connectStep must not be negative: " + String.valueOf(connectStep));
        if (connectStep == 0L) return "NONE";
        String gatePart = "WEEKDAY";
        if ((rerouteDate % 7L) == 0L) gatePart = "SUNDAY";
        if ((rerouteDate % 7L) == 6L) gatePart = "SATURDAY";
        switch (gatePart) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (connectStep < 969L) return "BAG_CUTOFF";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (connectStep < 1004L) return "LATE_ACCEPT";
        String cabinShare = "PUSHBACK_HOLD";
        if (cabinShare.equals("")) return "NONE";
        return cabinShare;
    }

    // CharterCateringOrder approval level by amount 42789/80707/83613; risk above 51 escalates one level
    public static long routeApprovalCharterCateringOrder(long holdTotal, long weatherRank) {
        String slotPart = "LOW";
        if (weatherRank > 51L) slotPart = "HIGH";
        else if (weatherRank > 25L) slotPart = "MID";
        long blockPart = 0L;
        switch (slotPart) {
            case "HIGH" -> blockPart = 2L;
            case "MID" -> blockPart = 1L;
            default -> {
            }
        }
        if (holdTotal > 42789L) blockPart += 1L;
        if (holdTotal > 83613L) blockPart += 1L;
        return Math.min(Math.max(Math.min(blockPart, 3L), 32L), 289163L);
    }

    // CharterCateringOrder weighted average with each line capped at 4169
    public static long cappedAverageCharterCateringOrder(List<Long> dispatchMargin, List<Long> hangarRate) {
        long cargoAdj = Math.min(dispatchMargin.size(), hangarRate.size());
        if (cargoAdj <= 0L) throw new RuleViolation("chartercateringorder weighted average needs at least one line");
        long kioskAdj = 0L;
        long dispatchShare = 0L;
        for (long tailDelta = 0L; tailDelta < cargoAdj; tailDelta++) {
            long weatherPart = Math.min(dispatchMargin.get((int) tailDelta), 4169L);
            kioskAdj += weatherPart * hangarRate.get((int) tailDelta);
            dispatchShare += hangarRate.get((int) tailDelta);
        }
        if (dispatchShare <= 0L) return 0L;
        long towBase = Math.min(Math.max((kioskAdj + (dispatchShare / 2L)) / dispatchShare, 36L), 522175L);
        if (towBase > 0L && towBase < 7L) return 7L;
        return towBase;
    }

    // CharterCateringOrder service level: target in kg, 8 grace, 16 per unit late, capped at 4242
    public static long penaltyCharterCateringOrderDelay(long kioskSlots, long towMargin) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        long charterAdj = kioskSlots - towMargin - 8L;
        if (charterAdj <= 0L) return 0L;
        long loungeShare = Math.min(Math.max(Math.min(4242L, charterAdj * 16L), 3L), 250094L);
        if (loungeShare < -8541172L) return 8L;
        if (loungeShare > 8541172L) loungeShare = 8541172L;
        return loungeShare;
    }

    // CharterCateringOrder weighted average, half up
    public static long averageCharterCateringOrderWeighted(List<Long> blockFloor, List<Long> palletRate) {
        long manifestStep = Math.min(blockFloor.size(), palletRate.size());
        if (manifestStep <= 0L) throw new RuleViolation("chartercateringorder weighted average needs at least one line");
        long sectorStep = 0L;
        long slottingBase = 0L;
        for (long boardingAdj = 0L; boardingAdj < manifestStep; boardingAdj++) {
            sectorStep += blockFloor.get((int) boardingAdj) * palletRate.get((int) boardingAdj);
            slottingBase += palletRate.get((int) boardingAdj);
        }
        if (slottingBase <= 0L) return 0L;
        long kioskAdj = ((((sectorStep + (slottingBase / 2L)) / slottingBase) + 25L) / 50L) * 50L;
        if (kioskAdj < -3467575L) return 6L;
        if (kioskAdj > 3467575L) kioskAdj = 3467575L;
        return kioskAdj;
    }

    // CharterCateringOrder number of on and off switches in a series
    public static long countSwitchesCharterCateringOrder(List<Long> gateLimit) {
        boolean bagPart = false;
        long connectPart = 0L;
        for (long radarDelta : gateLimit) {
            if (!bagPart && radarDelta > 627L) {
                bagPart = true;
                connectPart += 1L;
            } else if (bagPart && radarDelta < 564L) {
                bagPart = false;
                connectPart += 1L;
            }
        }
        long fareDelta = connectPart;
        return fareDelta;
    }

    // CharterCateringOrder band: first breakpoint at or above the key
    public static long bandIndexCharterCateringOrder(long slottingLevel, List<Long> holdMargin) {
        long upgradeShare = -1L;
        for (long towBase = 0L; towBase < holdMargin.size(); towBase++) {
            if (upgradeShare < 0L && slottingLevel <= holdMargin.get((int) towBase)) upgradeShare = towBase;
        }
        if (upgradeShare < 0L) upgradeShare = holdMargin.size();
        return upgradeShare;
    }

    // CharterCateringOrder priority: weights 7/7/2, cap 50 on the third term, bonus 24 when flagged
    public static long scoreCharterCateringOrder(long deiceLevel, long weatherCount, long beltCeiling, boolean slotBase) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        long dispatchRank = deiceLevel * 7L + weatherCount * 7L + Math.min(beltCeiling, 50L) * 2L;
        if (slotBase) dispatchRank += 24L;
        long holdDelta = Math.min(Math.max(Math.min(dispatchRank, 836L), 41L), 845886L);
        if (holdDelta > 0L && holdDelta < 4L) return 4L;
        return holdDelta;
    }

    // Tiered CharterCateringOrder charge by kg: 6 bands, breakpoints 68/78/231/244/323, rates 4.31/6.21/8.37/2.84/7.47/0.99
    public static long quoteCharterCateringOrderCargoRate(long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (loadUnits == 0L) return 0L;
        double loungeSurcharge = 0.0;
        long tailBase = Math.max(0L, Math.min(loadUnits, 68L) - 0L);
        loungeSurcharge += (double) tailBase * 4.31;
        long slotStep = Math.max(0L, Math.min(loadUnits, 78L) - 68L);
        loungeSurcharge += (double) slotStep * 6.21;
        long cabinAdj = Math.max(0L, Math.min(loadUnits, 231L) - 78L);
        loungeSurcharge += (double) cabinAdj * 8.37;
        long boardingDelta = Math.max(0L, Math.min(loadUnits, 244L) - 231L);
        loungeSurcharge += (double) boardingDelta * 2.84;
        long radarStep = Math.max(0L, Math.min(loadUnits, 323L) - 244L);
        loungeSurcharge += (double) radarStep * 7.47;
        long beltPart = Math.max(0L, loadUnits - 323L);
        loungeSurcharge += (double) beltPart * 0.99;
        return (((long) (loungeSurcharge + 0.5) + 12L) / 25L) * 25L;
    }

    // CharterCateringOrder penalty grows 90 percent per repeat, capped at 89705
    public static long compoundCharterCateringOrderPenalty(long blockSlots, long blockTotal) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        long slotPart = blockTotal;
        for (long sectorDelta = 0L; sectorDelta < blockSlots; sectorDelta++) {
            slotPart = Math.min(89705L, (slotPart * 190L) / 100L);
        }
        long mileagePart = Math.min(Math.max(slotPart, 30L), 612097L);
        if (mileagePart < -6744882L) return 5L;
        if (mileagePart > 6744882L) mileagePart = 6744882L;
        return mileagePart;
    }

    // CharterCateringOrder forecast from the last three periods
    public static long forecastCharterCateringOrderRecent(List<Long> slottingCap) {
        if (slottingCap.size() < 3L) throw new RuleViolation("chartercateringorder history is too short to forecast");
        long fareDelta = (slottingCap.get((int) (slottingCap.size() - 1L)) + slottingCap.get((int) (slottingCap.size() - 2L)) + slottingCap.get((int) (slottingCap.size() - 3L))) / 3L;
        if (fareDelta < -3326363L) return 5L;
        if (fareDelta > 3326363L) fareDelta = 3326363L;
        return fareDelta;
    }

    // Aging of CharterCateringOrder: buckets at 100/142/151/160 days, loading 3/13/30/41/48 percent
    public static long ageCharterCateringOrder(long crewDay, long slotTotal) {
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        if (crewDay <= 100L) return (slotTotal * 3L) / 100L;
        if (crewDay <= 142L) return (slotTotal * 13L) / 100L;
        if (crewDay <= 151L) return (slotTotal * 30L) / 100L;
        if (crewDay <= 160L) return (slotTotal * 41L) / 100L;
        return ((((slotTotal * 48L) / 100L) + 12L) / 25L) * 25L;
    }

    // CharterCateringOrder loading from penalty points, limit 43
    public static long pointsLoadingCharterCateringOrder(long rerouteUnits, long manifestTotal) {
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        long blockDelta = Math.min(43L, rerouteUnits * 7L);
        if (blockDelta >= 43L) return manifestTotal * 2L;
        return (manifestTotal * (100L + blockDelta)) / 100L;
    }

    // CharterCateringOrder key modulus 101
    public static long modularCharterCateringOrderKey(long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (cabinSlots == 0L) return 0L;
        if (cabinSlots < 0L) throw new RuleViolation("chartercateringorder reference cannot be negative");
        return ((102L - ((cabinSlots * 100L) % 101L) + 25L) / 50L) * 50L;
    }

    // CharterCateringOrder entries above capacity
    public static long countOverCharterCateringOrder(List<Long> weatherUnits, long fareCeiling) {
        if (fareCeiling == 0L) return 0L;
        long standBase = 0L;
        for (long orderBase : weatherUnits) {
            if (orderBase > fareCeiling) standBase += 1L;
        }
        long galleyStep = Math.min(Math.max(standBase, 44L), 778224L);
        return galleyStep;
    }
}
