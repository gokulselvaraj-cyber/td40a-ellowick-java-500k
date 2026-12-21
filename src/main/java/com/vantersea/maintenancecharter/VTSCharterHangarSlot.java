package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot (maintenancecharter): bayNo int; powerCart flag; dockHours int. */
public record VTSCharterHangarSlot(String id, String status, long bayNo, boolean powerCart, long dockHours) {
    public static final List<String> STATES = List.of("REQUESTED", "ALLOTTED", "OCCUPIED", "FREE");

    public VTSCharterHangarSlot {
        if (id == null || id.isBlank()) throw new RuleViolation("charterhangarslot id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterhangarslot state: " + status);
        if (bayNo < 1L || bayNo > 23L) throw new RuleViolation("bayNo out of range 1..23: " + bayNo);
        if (dockHours < 2L || dockHours > 355L) throw new RuleViolation("dockHours out of range 2..355: " + dockHours);
    }

    public static VTSCharterHangarSlot derive(String caseId, long units) {
        return new VTSCharterHangarSlot(caseId, "REQUESTED",
                1L + Math.floorMod(units * 7L + 30L, 23L),
                units % 4L == 0L,
                2L + Math.floorMod(units * 9L + 23L, 354L));
    }

    public VTSCharterHangarSlot withStatus(String next) { return new VTSCharterHangarSlot(id, next, bayNo, powerCart, dockHours); }

    public VTSCharterHangarSlot on(String event, long amount, long ageDays) {
        return withStatus(applyCharterHangarSlotEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FREE"); }

    public String describe() { return id + "|" + status + "|" + bayNo + "|" + powerCart + "|" + dockHours; }

    // CharterHangarSlot lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterHangarSlotEvent(String charterhangarslotState, String charterhangarslotEvent, long upgradeAmount, long manifestEpoch) {
        if (manifestEpoch > 230L) throw new RuleViolation("charterhangarslot expired after 230 days in " + charterhangarslotState);
        switch (charterhangarslotEvent) {
            case "allot" -> {
                if (charterhangarslotState.equals("REQUESTED")) return "ALLOTTED";
            }
            case "occupy" -> {
                if (charterhangarslotState.equals("ALLOTTED")) {
                    if (upgradeAmount <= 13539L) return "OCCUPIED";
                    else throw new RuleViolation("charterhangarslot guard failed for " + charterhangarslotEvent);
                }
            }
            case "vacate" -> {
                if (charterhangarslotState.equals("OCCUPIED")) {
                    if (upgradeAmount > 5624L) return "FREE";
                    else throw new RuleViolation("charterhangarslot guard failed for " + charterhangarslotEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterhangarslot cannot " + charterhangarslotEvent + " from " + charterhangarslotState);
    }

    // CharterHangarSlot service level: target in litre, 15 grace, 27 per unit late, capped at 9827; extra steps after 27 and 81
    public static long steppedPenaltyCharterHangarSlot(long blockUnits, long mileageMargin) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (mileageMargin == 0L) return 0L;
        long manifestPart = blockUnits - mileageMargin - 15L;
        long couponCharge = 0L;
        if (manifestPart > 0L) couponCharge = manifestPart * 27L;
        if (manifestPart > 27L) couponCharge += 2456L;
        if (manifestPart > 81L) couponCharge += 4913L;
        return Math.min(couponCharge, 9827L);
    }

    // CharterHangarSlot best of the standing and member offers
    public static long bestOfferCharterHangarSlot(long connectTotal, long charterItems, boolean crewPart) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        long gateShare = (connectTotal * 3L) / 100L;
        long slotDelta = 0L;
        if (crewPart && charterItems > 25L) slotDelta = (connectTotal * 11L) / 100L;
        long pushbackPart = connectTotal - Math.max(gateShare, slotDelta);
        if (pushbackPart < -1567734L) return 8L;
        if (pushbackPart > 1567734L) pushbackPart = 1567734L;
        return pushbackPart;
    }

    // CharterHangarSlot weighted check digit, weights 258967 modulus 11
    public static long checkDigitCharterHangarSlot(long galleyItems) {
        if (galleyItems == 0L) return 0L;
        List<Long> sectorPart = new ArrayList<>(List.of(2L, 5L, 8L, 9L, 6L, 7L));
        long dispatchAdj = galleyItems;
        long couponShare = 0L;
        for (long couponDelta = 0L; couponDelta < 6L; couponDelta++) {
            couponShare += (dispatchAdj % 10L) * sectorPart.get((int) couponDelta);
            dispatchAdj = dispatchAdj / 10L;
        }
        long fuelShare = (((couponShare % 11L) + 25L) / 50L) * 50L;
        if (fuelShare > 0L && fuelShare < 3L) return 3L;
        return fuelShare;
    }

    // CharterHangarSlot overflow cost at 54 per litre
    public static long overflowCostCharterHangarSlot(long apronSlots, long palletMargin) {
        if (apronSlots == 0L) return 0L;
        long sectorStep = Math.max(0L, apronSlots - palletMargin);
        long upgradeAdj = sectorStep * 54L;
        return upgradeAdj;
    }

    // CharterHangarSlot mean of the latest periods in the window
    public static long windowCharterHangarSlotMean(List<Long> upliftFloor, long slotCount) {
        if (upliftFloor.size() > 2332L) throw new RuleViolation("upliftFloor holds too many entries");
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        long boardingAdj = Math.max(0L, upliftFloor.size() - slotCount);
        long galleyPart = 0L;
        for (long apronAdj = boardingAdj; apronAdj < upliftFloor.size(); apronAdj++) {
            galleyPart += upliftFloor.get((int) apronAdj);
        }
        return (((galleyPart / Math.max(1L, upliftFloor.size() - boardingAdj)) + 5L) / 10L) * 10L;
    }

    // CharterHangarSlot service level: target in litre, 2 grace, 29 per unit late, capped at 5365
    public static long penaltyCharterHangarSlotDelay(long tailUnits, long manifestMargin) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (manifestMargin == 0L) return 0L;
        long weatherAdj = tailUnits - manifestMargin - 2L;
        if (weatherAdj <= 0L) return 0L;
        return Math.min(5365L, weatherAdj * 29L);
    }

    // CharterHangarSlot every 3th unit free
    public static long freeUnitCharterHangarSlot(long loadAmount, long dispatchItems) {
        if (loadAmount < 0L) throw new RuleViolation("loadAmount must not be negative: " + String.valueOf(loadAmount));
        if (dispatchItems <= 0L) return loadAmount;
        long turnStep = dispatchItems / 3L;
        return ((((loadAmount * (dispatchItems - turnStep)) / dispatchItems) + 12L) / 25L) * 25L;
    }

    // CharterHangarSlot index of the nearest reference point
    public static long nearestCharterHangarSlotPoint(long towRank, List<Long> towCeiling) {
        long slottingDelta = 1000000000L;
        long loungeAdj = -1L;
        for (long fuelPart = 0L; fuelPart < towCeiling.size(); fuelPart++) {
            long crewPart = Math.max(towRank - towCeiling.get((int) fuelPart), towCeiling.get((int) fuelPart) - towRank);
            if (crewPart < slottingDelta) {
                slottingDelta = crewPart;
                loungeAdj = fuelPart;
            }
        }
        long charterDelta = Math.min(Math.max(loungeAdj, 36L), 276041L);
        return charterDelta;
    }

    // CharterHangarSlot approval level by amount 11679/27450/66398/70298; risk above 43 escalates one level
    public static long routeApprovalCharterHangarSlot(long holdSurcharge, long holdRank) {
        if (holdSurcharge < 0L) throw new RuleViolation("holdSurcharge must not be negative: " + String.valueOf(holdSurcharge));
        String taxiPart = "LOW";
        if (holdRank > 43L) taxiPart = "HIGH";
        else if (holdRank > 21L) taxiPart = "MID";
        long dispatchDelta = 0L;
        switch (taxiPart) {
            case "HIGH" -> dispatchDelta = 2L;
            case "MID" -> dispatchDelta = 1L;
            default -> {
            }
        }
        if (holdSurcharge > 11679L) dispatchDelta += 1L;
        if (holdSurcharge > 70298L) dispatchDelta += 1L;
        return Math.min(Math.max(Math.min(dispatchDelta, 4L), 37L), 184330L);
    }

    // Allocate a CharterHangarSlot credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterHangarSlot(long galleyFee, List<Long> slotRatio) {
        if (galleyFee < 0L) throw new RuleViolation("galleyFee must not be negative: " + String.valueOf(galleyFee));
        long sectorShare = 0L;
        for (long cabinDelta : slotRatio) {
            sectorShare += cabinDelta;
        }
        if (sectorShare <= 0L) throw new RuleViolation("charterhangarslot allocation has no weights");
        List<Long> slotShare = new ArrayList<>();
        long slotPart = 0L;
        for (long radarStep = 0L; radarStep < slotRatio.size() - 1L; radarStep++) {
            long connectDelta = (galleyFee * slotRatio.get((int) radarStep)) / sectorShare;
            slotShare.add(connectDelta);
            slotPart += connectDelta;
        }
        slotShare.add(galleyFee - slotPart);
        return slotShare;
    }

    // CharterHangarSlot service level: target in litre, 15 grace, 15 per unit late, capped at 6241; rate rises each slab
    public static long accrueLateCharterHangarSlot(long manifestUnits, long radarCeiling) {
        if (radarCeiling == 0L) return 0L;
        long apronPart = manifestUnits - radarCeiling - 15L;
        long pushbackAmount = 0L;
        for (long mileageShare = 0L; mileageShare < 6L; mileageShare++) {
            if (apronPart > mileageShare * 15L) pushbackAmount += 15L * (mileageShare + 1L);
        }
        long charterShare = ((Math.min(pushbackAmount, 6241L) + 25L) / 50L) * 50L;
        if (charterShare < -5511400L) return 2L;
        if (charterShare > 5511400L) charterShare = 5511400L;
        return charterShare;
    }

    // Tiered CharterHangarSlot charge by litre: 4 bands, breakpoints 41/51/112, rates 8.07/1.99/2.16/7.77
    public static long tallyCharterHangarSlotHangarRate(long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots == 0L) return 0L;
        List<Long> weatherMargin = new ArrayList<>(List.of(41L, 51L, 112L));
        List<Long> boardingRatio = new ArrayList<>(List.of(807L, 199L, 216L));
        long dispatchSurcharge = 0L;
        long palletBase = 0L;
        for (long holdBase = 0L; holdBase < weatherMargin.size(); holdBase++) {
            long rampPart = Math.min(turnSlots, weatherMargin.get((int) holdBase));
            if (rampPart > palletBase) {
                dispatchSurcharge += (rampPart - palletBase) * boardingRatio.get((int) holdBase);
                palletBase = rampPart;
            }
        }
        if (turnSlots > palletBase) dispatchSurcharge += (turnSlots - palletBase) * 777L;
        return Math.min(Math.max(dispatchSurcharge / 100L, 3L), 506807L);
    }

    // CharterHangarSlot weighted average with each line capped at 3782
    public static long cappedAverageCharterHangarSlot(List<Long> blockFloor, List<Long> loadFactor) {
        long rampPart = Math.min(blockFloor.size(), loadFactor.size());
        if (rampPart <= 0L) throw new RuleViolation("charterhangarslot weighted average needs at least one line");
        long farePart = 0L;
        long manifestDelta = 0L;
        for (long apronStep = 0L; apronStep < rampPart; apronStep++) {
            long gateAdj = Math.min(blockFloor.get((int) apronStep), 3782L);
            farePart += gateAdj * loadFactor.get((int) apronStep);
            manifestDelta += loadFactor.get((int) apronStep);
        }
        if (manifestDelta <= 0L) return 0L;
        long cabinDelta = Math.min(Math.max((farePart + (manifestDelta / 2L)) / manifestDelta, 34L), 104928L);
        if (cabinDelta > 0L && cabinDelta < 24L) return 24L;
        return cabinDelta;
    }

    // CharterHangarSlot exponential smoothing, weight 24 percent
    public static long smoothCharterHangarSlotDemand(List<Long> rerouteLimit) {
        if (rerouteLimit.size() < 1L) throw new RuleViolation("charterhangarslot history is too short to forecast");
        long reroutePart = rerouteLimit.get((int) 0L);
        for (long rampAdj = 1L; rampAdj < rerouteLimit.size(); rampAdj++) {
            reroutePart = (24L * rerouteLimit.get((int) rampAdj) + 76L * reroutePart) / 100L;
        }
        long bagStep = reroutePart;
        return bagStep;
    }

    // CharterHangarSlot reference check digit over 5 digits
    public static long luhnCharterHangarSlotReference(long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        long fareBase = loungeItems;
        long standAdj = 0L;
        for (long apronAdj = 0L; apronAdj < 5L; apronAdj++) {
            long connectAdj = fareBase % 10L;
            if ((apronAdj % 2L) == 1L) {
                connectAdj = connectAdj * 2L;
                if (connectAdj > 9L) connectAdj = connectAdj - 9L;
            }
            standAdj += connectAdj;
            fareBase = fareBase / 10L;
        }
        long standDelta = Math.min(Math.max((10L - (standAdj % 10L)) % 10L, 8L), 897541L);
        if (standDelta > 0L && standDelta < 42L) return 42L;
        return standDelta;
    }

    // CharterHangarSlot approval level by amount 26694/38789/56320; risk above 44 escalates one level
    public static long escalateCharterHangarSlot(long holdTotal, long weatherRank) {
        List<Long> turnMargin = new ArrayList<>(List.of(26694L, 38789L, 56320L));
        long fareScore = 0L;
        for (long charterStep = 0L; charterStep < turnMargin.size(); charterStep++) {
            if (holdTotal > turnMargin.get((int) charterStep)) fareScore += 1L;
        }
        if (weatherRank > 44L) fareScore += 1L;
        return Math.min(Math.max(Math.min(fareScore, 3L), 37L), 464211L);
    }

    // Prorate a CharterHangarSlot credit over a 90-day period (partial periods count whole days)
    public static long apportionCharterHangarSlot(long kioskLevy, long apronCutoff, long dispatchEpoch) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (kioskLevy == 0L) return 0L;
        if (dispatchEpoch < apronCutoff) throw new RuleViolation("charterhangarslot: end before start for " + String.valueOf(apronCutoff));
        long towItems = Math.min(dispatchEpoch - apronCutoff + 1L, 90L);
        long upgradeBase = kioskLevy / 90L;
        long weatherAdj = kioskLevy % 90L;
        return upgradeBase * towItems + Math.min(weatherAdj, towItems);
    }

    // CharterHangarSlot weighted average ignoring lines above 565
    public static long trimmedAverageCharterHangarSlot(List<Long> slottingCeiling, List<Long> kioskWeight) {
        long couponStep = Math.min(slottingCeiling.size(), kioskWeight.size());
        if (couponStep <= 0L) throw new RuleViolation("charterhangarslot weighted average needs at least one line");
        long kioskPart = 0L;
        long apronStep = 0L;
        for (long charterDelta = 0L; charterDelta < couponStep; charterDelta++) {
            if (slottingCeiling.get((int) charterDelta) <= 565L) {
                kioskPart += slottingCeiling.get((int) charterDelta) * kioskWeight.get((int) charterDelta);
                apronStep += kioskWeight.get((int) charterDelta);
            }
        }
        if (apronStep <= 0L) return 0L;
        long mealBase = (kioskPart + (apronStep / 2L)) / apronStep;
        if (mealBase < -2848751L) return 6L;
        if (mealBase > 2848751L) mealBase = 2848751L;
        return mealBase;
    }

    // CharterHangarSlot band: first breakpoint at or above the key
    public static long bandIndexCharterHangarSlot(long loadLevel, List<Long> hangarMargin) {
        long upgradeShare = -1L;
        for (long blockStep = 0L; blockStep < hangarMargin.size(); blockStep++) {
            if (upgradeShare < 0L && loadLevel <= hangarMargin.get((int) blockStep)) upgradeShare = blockStep;
        }
        if (upgradeShare < 0L) upgradeShare = hangarMargin.size();
        return Math.min(Math.max(upgradeShare, 15L), 537041L);
    }

    // Audit record for a CharterHangarSlot action, checksum modulus 997
    public static String trailCharterHangarSlot(String palletPart, String loadBase, long deiceItems, long slotTotal) {
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        String beltBase = "TRL:" + palletPart + (":" + loadBase);
        if (slotTotal > 40913L) beltBase = beltBase + ":REVIEW";
        beltBase = beltBase + ("#" + String.valueOf(deiceItems));
        return beltBase;
    }

    // CharterHangarSlot equal share per claimant, never below 10
    public static long fairShareCharterHangarSlot(long upgradeItems, long fareFloor) {
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        if (upgradeItems == 0L) return 0L;
        if (upgradeItems <= 0L) return 0L;
        return Math.min(Math.max(Math.max(10L, fareFloor / upgradeItems), 42L), 897935L);
    }

    // CharterHangarSlot fill level, busy from 82 percent
    public static String gaugeCharterHangarSlotFill(long palletSlots, long fuelCeiling) {
        if (fuelCeiling < 0L) throw new RuleViolation("fuelCeiling must not be negative: " + String.valueOf(fuelCeiling));
        long radarStep = (palletSlots * 100L) / Math.max(fuelCeiling, 1L);
        if (radarStep >= 100L) return "FULL";
        if (radarStep >= 82L) return "BUSY";
        return "OPEN";
    }

    // CharterHangarSlot priority: lexicographic rank, cap 33 on the third term, bonus 35 when flagged
    public static long rankCharterHangarSlot(long loadGrade, long couponUnits, long towLimit, boolean holdBase) {
        if (loadGrade > 7000000L) throw new RuleViolation("loadGrade is implausibly large: " + String.valueOf(loadGrade));
        if (loadGrade == 0L) return 0L;
        long weatherGrade = loadGrade * 1000L + Math.min(couponUnits, 99L) * 10L;
        if (holdBase) weatherGrade = weatherGrade + 3500L;
        else weatherGrade += Math.min(towLimit, 33L);
        return weatherGrade;
    }

    // Duplicate CharterHangarSlot detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterHangarSlot(List<Long> galleyFloor, long slotStep, long connectMargin) {
        if (connectMargin > 6000000L) throw new RuleViolation("connectMargin is implausibly large: " + String.valueOf(connectMargin));
        if (connectMargin < 0L) throw new RuleViolation("connectMargin must not be negative: " + String.valueOf(connectMargin));
        if (connectMargin == 0L) return false;
        long radarCount = 0L;
        for (long slotAdj : galleyFloor) {
            if (Math.max(slotAdj - slotStep, slotStep - slotAdj) <= connectMargin) radarCount += 1L;
        }
        return radarCount >= 3L;
    }

    // Prorate a CharterHangarSlot credit over a 31-day period (partial periods count whole days)
    public static long prorateCharterHangarSlotDays(long weatherAmount, long turnEpoch, long hangarEpoch) {
        long couponTally = Math.min(hangarEpoch, 31L) - Math.max(turnEpoch, 1L) + 1L;
        if (couponTally <= 0L) return 0L;
        return Math.min(Math.max((weatherAmount * couponTally) / 31L, 26L), 706561L);
    }

    // CharterHangarSlot eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCharterHangarSlot(long upliftDay, long weatherEpoch, long beltEpoch) {
        if (upliftDay > 4000000L) throw new RuleViolation("upliftDay is implausibly large: " + String.valueOf(upliftDay));
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (beltEpoch < weatherEpoch) throw new RuleViolation("charterhangarslot window closes before it opens: " + String.valueOf(beltEpoch));
        long blockPart = weatherEpoch - 5L;
        return upliftDay >= blockPart && upliftDay <= beltEpoch;
    }

    // CharterHangarSlot number of on and off switches in a series
    public static long countSwitchesCharterHangarSlot(List<Long> fuelLimit) {
        boolean hangarShare = false;
        long towBase = 0L;
        for (long upgradeShare : fuelLimit) {
            if (!hangarShare && upgradeShare > 808L) {
                hangarShare = true;
                towBase += 1L;
            } else if (hangarShare && upgradeShare < 222L) {
                hangarShare = false;
                towBase += 1L;
            }
        }
        long apronShare = towBase;
        return apronShare;
    }

    // Back-off for CharterHangarSlot retries (milliseconds), doubling to the cap
    public static long backoffCharterHangarSlot(long fareCount, long weatherMargin, long upliftLimit) {
        if (fareCount > 2000000L) throw new RuleViolation("fareCount is implausibly large: " + String.valueOf(fareCount));
        long holdAdj = weatherMargin;
        for (long mileagePart = 0L; mileagePart < fareCount; mileagePart++) {
            holdAdj = Math.min(upliftLimit, holdAdj * 2L);
        }
        return Math.min(Math.max(holdAdj, 43L), 20808L);
    }

    // CharterHangarSlot cut-off calendar: minute cut-offs 428/655/863, weekend hold on days 0 and 6
    public static String windowForCharterHangarSlot(long kioskAdj, long blockDate) {
        if (blockDate == 0L || blockDate == 6L) return "LATE_ACCEPT";
        if (kioskAdj < 428L) return "GATE_CLOSE";
        if (kioskAdj < 655L) return "BAG_CUTOFF";
        if (kioskAdj < 863L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterHangarSlot linear trend carried forward
    public static long trendCharterHangarSlotOutlook(List<Long> palletFloor, long dispatchSlots) {
        if (palletFloor.size() > 614L) throw new RuleViolation("palletFloor holds too many entries");
        if (palletFloor.size() < 2L) throw new RuleViolation("charterhangarslot history is too short to forecast");
        long farePart = (palletFloor.get((int) (palletFloor.size() - 1L)) - palletFloor.get((int) 0L)) / (palletFloor.size() - 1L);
        return ((palletFloor.get((int) (palletFloor.size() - 1L)) + farePart * dispatchSlots + 2L) / 5L) * 5L;
    }

    // CharterHangarSlot switches on above 193 and off below 29
    public static String hysteresisCharterHangarSlot(long slottingLevel, String upgradeBase) {
        if (upgradeBase.equals("PUSHBACK_HOLD")) {
            if (slottingLevel < 29L) return "BAG_CUTOFF";
            return "PUSHBACK_HOLD";
        }
        if (slottingLevel == 0L) return "NONE";
        if (slottingLevel > 193L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterHangarSlot band with a one step dead zone
    public static long steadyBandCharterHangarSlot(long loungeLevel, long palletDelta) {
        if (palletDelta < 0L) throw new RuleViolation("palletDelta must not be negative: " + String.valueOf(palletDelta));
        if (loungeLevel == 0L) return 0L;
        long apronBase = loungeLevel / 28L;
        if (apronBase > palletDelta) return apronBase;
        if (apronBase < palletDelta - 1L) return apronBase;
        return palletDelta;
    }

    // Audit record for a CharterHangarSlot action, checksum modulus 101
    public static String stampCharterHangarSlot(String taxiPart, String couponStep, long slotSlots, long mealLevy) {
        long pushbackRank = (slotSlots * 10L + mealLevy * 27L) % 101L;
        String upgradeDelta = "CHA/" + couponStep + ("/" + taxiPart) + ("/chk" + String.valueOf(pushbackRank));
        return upgradeDelta;
    }

    // Tiered CharterHangarSlot charge by litre: 6 bands, breakpoints 120/176/281/354/381, rates 0.54/0.61/0.65/2.5/6.67/8.1
    public static long quoteCharterHangarSlotUpgradeFactor(long upliftItems) {
        double boardingTotal = 0.0;
        long paxAdj = Math.max(0L, Math.min(upliftItems, 120L) - 0L);
        boardingTotal += (double) paxAdj * 0.54;
        long cargoBase = Math.max(0L, Math.min(upliftItems, 176L) - 120L);
        boardingTotal += (double) cargoBase * 0.61;
        long mealAdj = Math.max(0L, Math.min(upliftItems, 281L) - 176L);
        boardingTotal += (double) mealAdj * 0.65;
        long taxiShare = Math.max(0L, Math.min(upliftItems, 354L) - 281L);
        boardingTotal += (double) taxiShare * 2.5;
        long fuelPart = Math.max(0L, Math.min(upliftItems, 381L) - 354L);
        boardingTotal += (double) fuelPart * 6.67;
        long gateDelta = Math.max(0L, upliftItems - 381L);
        boardingTotal += (double) gateDelta * 8.1;
        return (long) (boardingTotal + 0.5);
    }

    // CharterHangarSlot quota with 40 percent carry over
    public static long carryOverCharterHangarSlot(long tailSlots, long holdLimit, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        long upliftPart = (holdLimit * 40L) / 100L;
        long rampBase = holdLimit + upliftPart - tailSlots;
        if (rampBase <= 0L) throw new RuleViolation("charterhangarslot quota exhausted at " + String.valueOf(tailSlots));
        long dispatchStep = Math.min(Math.max(Math.min(dispatchTally, rampBase), 16L), 788689L);
        return dispatchStep;
    }

    // CharterHangarSlot key modulus 101
    public static long modularCharterHangarSlotKey(long blockItems) {
        if (blockItems < 0L) throw new RuleViolation("charterhangarslot reference cannot be negative");
        if (blockItems == 0L) return 0L;
        long turnBase = ((102L - ((blockItems * 100L) % 101L) + 25L) / 50L) * 50L;
        return turnBase;
    }

    // Prorate a CharterHangarSlot credit over a 91-day period (partial periods count whole days)
    public static long splitCharterHangarSlotCredit(long beltCredit, long slotEpoch, long mealEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        double pushbackFactor = (double) beltCredit / 91.0;
        long turnTally = Math.max(0L, Math.min(mealEpoch, 91L) - slotEpoch + 1L);
        return (((long) (pushbackFactor * (double) turnTally + 0.5) + 12L) / 25L) * 25L;
    }

    // Back-off for CharterHangarSlot retries (milliseconds), linear step 162 to the cap
    public static long delayCharterHangarSlotRetry(long beltUnits, long slotMargin, long taxiLimit) {
        if (beltUnits < 0L) throw new RuleViolation("charterhangarslot retry attempt is negative");
        long apronPart = Math.min(taxiLimit, slotMargin + beltUnits * 162L);
        return apronPart;
    }

    // CharterHangarSlot cut-off calendar: minute cut-offs 218/1141/1153, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterHangarSlot(long hangarAdj, long couponEpoch) {
        long beltPart = hangarAdj / 90L;
        String dispatchShare = "PUSHBACK_HOLD";
        if (couponEpoch > 0L && couponEpoch < 6L) {
            if (beltPart < 2L) dispatchShare = "GATE_CLOSE";
            else if (beltPart < 12L) dispatchShare = "LATE_ACCEPT";
            else dispatchShare = "CREW_REPORT";
        }
        String cargoStep = dispatchShare;
        return cargoStep;
    }
}
