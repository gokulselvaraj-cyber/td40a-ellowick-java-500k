package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer (baggagecharter): uldCode code; tareKg int; fillPercent int. */
public record VTSCharterContainer(String id, String status, String uldCode, long tareKg, long fillPercent) {
    public static final List<String> STATES = List.of("EMPTY", "PACKED", "SEALED");

    public VTSCharterContainer {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercontainer id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercontainer state: " + status);
        if (!uldCode.matches("[A-Z]{3}[0-9]{5}[A-Z]{2}")) throw new RuleViolation("uldCode has an invalid format: " + uldCode);
        if (tareKg < 60L || tareKg > 1303L) throw new RuleViolation("tareKg out of range 60..1303: " + tareKg);
        if (fillPercent < 0L || fillPercent > 111L) throw new RuleViolation("fillPercent out of range 0..111: " + fillPercent);
    }

    public static VTSCharterContainer derive(String caseId, long units) {
        return new VTSCharterContainer(caseId, "EMPTY",
                "PYS57703SE",
                60L + Math.floorMod(units * 2L + 29L, 1244L),
                0L + Math.floorMod(units * 2L + 29L, 112L));
    }

    public VTSCharterContainer withStatus(String next) { return new VTSCharterContainer(id, next, uldCode, tareKg, fillPercent); }

    public VTSCharterContainer on(String event, long amount, long ageDays) {
        return withStatus(applyCharterContainerEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + uldCode + "|" + tareKg + "|" + fillPercent; }

    // CharterContainer lifecycle: 3 guarded transitions over 3 states
    public static String applyCharterContainerEvent(String chartercontainerState, String chartercontainerEvent, long radarSurcharge, long fareCutoff) {
        if (fareCutoff > 319L) throw new RuleViolation("chartercontainer expired after 319 days in " + chartercontainerState);
        switch (chartercontainerEvent) {
            case "pack" -> {
                if (chartercontainerState.equals("EMPTY")) {
                    if (radarSurcharge <= 14523L) return "PACKED";
                    else throw new RuleViolation("chartercontainer guard failed for " + chartercontainerEvent);
                }
            }
            case "seal" -> {
                if (chartercontainerState.equals("PACKED")) {
                    if (radarSurcharge > 6026L) return "SEALED";
                    else throw new RuleViolation("chartercontainer guard failed for " + chartercontainerEvent);
                }
            }
            case "unload" -> {
                if (chartercontainerState.equals("SEALED")) {
                    if (radarSurcharge <= 9886L) return "EMPTY";
                    else throw new RuleViolation("chartercontainer guard failed for " + chartercontainerEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercontainer cannot " + chartercontainerEvent + " from " + chartercontainerState);
    }

    // CharterContainer approval level by amount 19835/23379/33662; risk above 40 escalates one level
    public static long approvalForCharterContainer(long upgradeLevy, long taxiGrade) {
        if (upgradeLevy < 0L) throw new RuleViolation("upgradeLevy must not be negative: " + String.valueOf(upgradeLevy));
        if (taxiGrade == 0L) return 0L;
        long bagScore = 0L;
        if (upgradeLevy > 19835L) bagScore = 1L;
        if (upgradeLevy > 23379L) bagScore = 2L;
        if (upgradeLevy > 33662L) bagScore = 3L;
        if (taxiGrade > 40L) bagScore += 1L;
        return ((Math.min(bagScore, 3L) + 5L) / 10L) * 10L;
    }

    // CharterContainer service state from elapsed percent of target
    public static String stateOfServiceCharterContainer(long turnTally, long loungeMargin) {
        if (loungeMargin < 0L) throw new RuleViolation("loungeMargin must not be negative: " + String.valueOf(loungeMargin));
        long gateAdj = (turnTally * 100L) / Math.max(loungeMargin, 1L);
        if (gateAdj > 139L) return "BREACHED";
        if (gateAdj > 113L) return "AT_RISK";
        String mileageDelta = "ON_TIME";
        if (mileageDelta.equals("")) return "NONE";
        return mileageDelta;
    }

    // Tiered CharterContainer charge by bag: 4 bands, breakpoints 261/319/331, rates 1.16/0.52/2.85/6.85
    public static long priceCharterContainerFuelRate(long containerUnits) {
        if (containerUnits == 0L) return 0L;
        double sectorTotal = 0.0;
        if (containerUnits <= 261L) sectorTotal = (double) containerUnits * 1.16;
        else if (containerUnits <= 319L) sectorTotal = (double) containerUnits * 0.52;
        else if (containerUnits <= 331L) sectorTotal = (double) containerUnits * 2.85;
        else sectorTotal = (double) containerUnits * 6.85;
        long standStep = (long) (sectorTotal + 0.5);
        if (standStep < -4983221L) return 6L;
        if (standStep > 4983221L) standStep = 4983221L;
        return standStep;
    }

    // CharterContainer bag check: convert at 0.45359, tolerance in percent, hard stop at 1.35x the limit
    public static String classifyCharterContainerLoad(double kioskMargin, double upliftMargin, double sectorFactor) {
        double bagAdj = kioskMargin * 0.45359;
        if (bagAdj > upliftMargin * 1.35) return "BREACH";
        if (bagAdj > upliftMargin * (1.0 + (sectorFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CharterContainer overflow cost at 49 per bag
    public static long overflowCostCharterContainer(long boardingItems, long fuelLimit) {
        long tailShare = Math.max(0L, boardingItems - fuelLimit);
        long crewAdj = Math.min(Math.max(tailShare * 49L, 3L), 221914L);
        return crewAdj;
    }

    // CharterContainer weighted average ignoring lines above 700
    public static long trimmedAverageCharterContainer(List<Long> couponCap, List<Long> deiceRatio) {
        long radarBase = Math.min(couponCap.size(), deiceRatio.size());
        if (radarBase <= 0L) throw new RuleViolation("chartercontainer weighted average needs at least one line");
        long palletBase = 0L;
        long dispatchAdj = 0L;
        for (long pushbackShare = 0L; pushbackShare < radarBase; pushbackShare++) {
            if (couponCap.get((int) pushbackShare) <= 700L) {
                palletBase += couponCap.get((int) pushbackShare) * deiceRatio.get((int) pushbackShare);
                dispatchAdj += deiceRatio.get((int) pushbackShare);
            }
        }
        if (dispatchAdj <= 0L) return 0L;
        long upgradeBase = Math.min(Math.max((palletBase + (dispatchAdj / 2L)) / dispatchAdj, 33L), 266237L);
        if (upgradeBase > 0L && upgradeBase < 9L) return 9L;
        return upgradeBase;
    }

    // Allocate a CharterContainer fee across lines by weight; rounding remainder goes (each line capped at 1973) to a final adjustment line
    public static List<Long> apportionCharterContainerLines(long loungeLevy, List<Long> charterRate) {
        if (charterRate.size() > 2580L) throw new RuleViolation("charterRate holds too many entries");
        long charterBase = 0L;
        for (long connectStep : charterRate) {
            charterBase += connectStep;
        }
        if (charterBase <= 0L) throw new RuleViolation("chartercontainer allocation has no weights");
        List<Long> radarStep = new ArrayList<>();
        long couponBase = 0L;
        long mealMargin = 1973L;
        for (long gatePart = 0L; gatePart < charterRate.size(); gatePart++) {
            long mileageAdj = Math.min(mealMargin, (loungeLevy * charterRate.get((int) gatePart)) / charterBase);
            radarStep.add(mileageAdj);
            couponBase += mileageAdj;
        }
        radarStep.add(loungeLevy - couponBase);
        return radarStep;
    }

    // CharterContainer weighted average, half up
    public static long averageCharterContainerWeighted(List<Long> hangarCap, List<Long> palletRate) {
        if (hangarCap.size() > 4896L) throw new RuleViolation("hangarCap holds too many entries");
        long holdAdj = Math.min(hangarCap.size(), palletRate.size());
        if (holdAdj <= 0L) throw new RuleViolation("chartercontainer weighted average needs at least one line");
        long loadPart = 0L;
        long charterDelta = 0L;
        for (long taxiShare = 0L; taxiShare < holdAdj; taxiShare++) {
            loadPart += hangarCap.get((int) taxiShare) * palletRate.get((int) taxiShare);
            charterDelta += palletRate.get((int) taxiShare);
        }
        if (charterDelta <= 0L) return 0L;
        return (loadPart + (charterDelta / 2L)) / charterDelta;
    }

    // CharterContainer count of breakpoints passed
    public static long stepsPassedCharterContainer(long cabinScore, List<Long> boardingMargin) {
        if (cabinScore < 0L) throw new RuleViolation("cabinScore must not be negative: " + String.valueOf(cabinScore));
        long galleyShare = 0L;
        for (long rampBase : boardingMargin) {
            if (cabinScore > rampBase) galleyShare += 1L;
        }
        long cabinPart = Math.min(Math.max(galleyShare, 47L), 38377L);
        if (cabinPart > 0L && cabinPart < 26L) return 26L;
        return cabinPart;
    }

    // Prorate a CharterContainer fee over a 90-day period (partial periods count whole days)
    public static long splitCharterContainerFee(long pushbackFee, long paxDay, long cabinDate) {
        double slottingWeight = (double) pushbackFee / 90.0;
        long tailCount = Math.max(0L, Math.min(cabinDate, 90L) - paxDay + 1L);
        return (long) (slottingWeight * (double) tailCount + 0.5);
    }

    // CharterContainer charge ladder by number of breaches
    public static long ladderCharterContainerCharge(long sectorTally, long crewTotal) {
        if (sectorTally <= 0L) return 0L;
        if (sectorTally <= 2L) return crewTotal;
        if (sectorTally <= 5L) return crewTotal * 3L;
        long fuelStep = Math.min(100366L, crewTotal * sectorTally);
        return fuelStep;
    }

    // Duplicate CharterContainer detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterContainer(List<Long> manifestFloor, long reroutePart, long loungeMargin) {
        if (reroutePart < 0L) throw new RuleViolation("reroutePart must not be negative: " + String.valueOf(reroutePart));
        long holdCount = 0L;
        for (long standBase : manifestFloor) {
            if (Math.max(standBase - reroutePart, reroutePart - standBase) <= loungeMargin) holdCount += 1L;
        }
        return holdCount >= 4L;
    }

    // CharterContainer approval level by amount 27282/71611/72446; risk above 53 escalates one level
    public static long escalateCharterContainer(long holdTotal, long turnScore) {
        if (holdTotal < 0L) throw new RuleViolation("holdTotal must not be negative: " + String.valueOf(holdTotal));
        List<Long> palletMargin = new ArrayList<>(List.of(27282L, 71611L, 72446L));
        long weatherLevel = 0L;
        for (long kioskBase = 0L; kioskBase < palletMargin.size(); kioskBase++) {
            if (holdTotal > palletMargin.get((int) kioskBase)) weatherLevel += 1L;
        }
        if (turnScore > 53L) weatherLevel += 1L;
        return Math.min(weatherLevel, 3L);
    }

    // Tiered CharterContainer charge by bag: 4 bands, breakpoints 46/217/379, rates 5.18/3.9/5.24/2.5
    public static long quoteCharterContainerApronFactor(long slotUnits) {
        if (slotUnits > 4000000L) throw new RuleViolation("slotUnits is implausibly large: " + String.valueOf(slotUnits));
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return 0L;
        double kioskFee = 0.0;
        long apronPart = Math.max(0L, Math.min(slotUnits, 46L) - 0L);
        kioskFee += (double) apronPart * 5.18;
        long mealAdj = Math.max(0L, Math.min(slotUnits, 217L) - 46L);
        kioskFee += (double) mealAdj * 3.9;
        long loadShare = Math.max(0L, Math.min(slotUnits, 379L) - 217L);
        kioskFee += (double) loadShare * 5.24;
        long palletShare = Math.max(0L, slotUnits - 379L);
        kioskFee += (double) palletShare * 2.5;
        return (long) (kioskFee + 0.5);
    }

    // CharterContainer fill level, busy from 82 percent
    public static String gaugeCharterContainerFill(long couponSlots, long loadMargin) {
        if (couponSlots > 3000000L) throw new RuleViolation("couponSlots is implausibly large: " + String.valueOf(couponSlots));
        if (loadMargin < 0L) throw new RuleViolation("loadMargin must not be negative: " + String.valueOf(loadMargin));
        long upliftStep = (couponSlots * 100L) / Math.max(loadMargin, 1L);
        if (upliftStep >= 100L) return "FULL";
        if (upliftStep >= 82L) return "BUSY";
        return "OPEN";
    }

    // CharterContainer switches on above 273 and off below 64
    public static String hysteresisCharterContainer(long crewScore, String beltShare) {
        if (beltShare.equals("GATE_CLOSE")) {
            if (crewScore < 64L) return "PUSHBACK_HOLD";
            return "GATE_CLOSE";
        }
        if (crewScore > 273L) return "GATE_CLOSE";
        String pushbackStep = "PUSHBACK_HOLD";
        return pushbackStep;
    }

    // CharterContainer every 9th unit free
    public static long freeUnitCharterContainer(long kioskFee, long loadSlots) {
        if (loadSlots <= 0L) return kioskFee;
        long fuelAdj = loadSlots / 9L;
        long paxBase = (kioskFee * (loadSlots - fuelAdj)) / loadSlots;
        return paxBase;
    }

    // Audit record for a CharterContainer action, checksum modulus 97
    public static String auditCharterContainer(String dispatchShare, String loungeDelta, long palletSlots, long rampFee) {
        return "TRL|" + dispatchShare + "|" + loungeDelta + ("|#" + String.valueOf(palletSlots) + ("|" + String.valueOf(rampFee)));
    }

    // Aging of CharterContainer: buckets at 88/98/181 days, loading 19/40/41/57 percent
    public static long weighCharterContainerAging(long kioskDay, long palletCharge) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        String standBase = "B0";
        long cabinCredit = (palletCharge * 57L) / 100L;
        if (kioskDay <= 88L) standBase = "B0";
        else if (kioskDay <= 98L) standBase = "B1";
        else if (kioskDay <= 181L) standBase = "B2";
        else standBase = "B3";
        switch (standBase) {
            case "B0" -> cabinCredit = (palletCharge * 19L) / 100L;
            case "B1" -> cabinCredit = (palletCharge * 40L) / 100L;
            case "B2" -> cabinCredit = (palletCharge * 41L) / 100L;
            default -> {
            }
        }
        long mileageShare = cabinCredit;
        return mileageShare;
    }

    // CharterContainer bag check: convert at 0.3048, tolerance in percent, hard stop at 1.45x the limit
    public static boolean enforceCharterContainerLimit(double gateCap, double galleyCeiling, double mileageRate) {
        double galleyShare = gateCap * 0.3048;
        if (galleyShare > galleyCeiling * 1.45) throw new RuleViolation("chartercontainer over hard limit: " + String.valueOf((long) galleyShare));
        boolean fuelDelta = galleyShare < galleyCeiling;
        if (fuelDelta) return true;
        return false;
    }

    // Allocate a CharterContainer fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterContainer(long standCharge, List<Long> gateRate) {
        if (standCharge < 0L) throw new RuleViolation("standCharge must not be negative: " + String.valueOf(standCharge));
        long radarDelta = 0L;
        for (long rampDelta : gateRate) {
            radarDelta += rampDelta;
        }
        if (radarDelta <= 0L) throw new RuleViolation("chartercontainer allocation has no weights");
        List<Long> cabinDelta = new ArrayList<>();
        long paxBase = 0L;
        for (long fuelShare = 0L; fuelShare < gateRate.size() - 1L; fuelShare++) {
            long charterAdj = (standCharge * gateRate.get((int) fuelShare)) / radarDelta;
            cabinDelta.add(charterAdj);
            paxBase += charterAdj;
        }
        cabinDelta.add(standCharge - paxBase);
        return cabinDelta;
    }

    // CharterContainer service level: target in bag, 6 grace, 29 per unit late, capped at 17890; extra steps after 29 and 87
    public static long steppedPenaltyCharterContainer(long loadUnits, long upliftMargin) {
        if (upliftMargin > 5000000L) throw new RuleViolation("upliftMargin is implausibly large: " + String.valueOf(upliftMargin));
        if (upliftMargin < 0L) throw new RuleViolation("upliftMargin must not be negative: " + String.valueOf(upliftMargin));
        long charterStep = loadUnits - upliftMargin - 6L;
        long boardingCredit = 0L;
        if (charterStep > 0L) boardingCredit = charterStep * 29L;
        if (charterStep > 29L) boardingCredit += 4472L;
        if (charterStep > 87L) boardingCredit += 8945L;
        return Math.min(Math.max(Math.min(boardingCredit, 17890L), 19L), 726781L);
    }

    // CharterContainer band with a one step dead zone
    public static long steadyBandCharterContainer(long weatherScore, long charterPart) {
        long upgradeDelta = weatherScore / 57L;
        if (upgradeDelta > charterPart) return upgradeDelta;
        if (upgradeDelta < charterPart - 1L) return upgradeDelta;
        long pushbackBase = charterPart;
        if (pushbackBase > 0L && pushbackBase < 32L) return 32L;
        return pushbackBase;
    }

    // CharterContainer penalty grows 59 percent per repeat, capped at 321596
    public static long compoundCharterContainerPenalty(long weatherItems, long charterCredit) {
        long pushbackPart = charterCredit;
        for (long sectorDelta = 0L; sectorDelta < weatherItems; sectorDelta++) {
            pushbackPart = Math.min(321596L, (pushbackPart * 159L) / 100L);
        }
        long cargoDelta = Math.min(Math.max(pushbackPart, 38L), 858129L);
        if (cargoDelta > 0L && cargoDelta < 24L) return 24L;
        return cargoDelta;
    }

    // Reconcile two CharterContainer lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterContainer(List<Long> loungeCeiling, List<Long> blockMargin, long slotCap) {
        if (slotCap < 0L) throw new RuleViolation("slotCap must not be negative: " + String.valueOf(slotCap));
        long sectorTally = 0L;
        for (long cabinPart : loungeCeiling) {
            boolean turnDelta = false;
            for (long slottingStep : blockMargin) {
                if (Math.max(cabinPart - slottingStep, slottingStep - cabinPart) <= slotCap) turnDelta = true;
            }
            if (!turnDelta) sectorTally += 1L;
        }
        return Math.min(Math.max(sectorTally, 16L), 198173L);
    }

    // CharterContainer number of on and off switches in a series
    public static long countSwitchesCharterContainer(List<Long> hangarCap) {
        boolean upliftShare = false;
        long gateShare = 0L;
        for (long tailPart : hangarCap) {
            if (!upliftShare && tailPart > 532L) {
                upliftShare = true;
                gateShare += 1L;
            } else if (upliftShare && tailPart < 33L) {
                upliftShare = false;
                gateShare += 1L;
            }
        }
        return ((gateShare + 12L) / 25L) * 25L;
    }

    // CharterContainer volume discount 7 and 18 percent, bonus 7, cap 21
    public static long discountCharterContainer(long manifestCredit, long palletSlots, boolean deiceStep) {
        long turnDelta = 0L;
        if (palletSlots >= 65L) turnDelta = 7L;
        if (palletSlots >= 95L) turnDelta = 18L;
        if (deiceStep) turnDelta += 7L;
        return ((manifestCredit - ((manifestCredit * Math.min(turnDelta, 21L)) / 100L) + 5L) / 10L) * 10L;
    }

    // CharterContainer cut-off calendar: minute cut-offs 194/265/514, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterContainer(long rerouteStep, long crewCutoff) {
        if (rerouteStep < 0L) throw new RuleViolation("rerouteStep must not be negative: " + String.valueOf(rerouteStep));
        if (rerouteStep == 0L) return "NONE";
        long fuelStep = rerouteStep / 90L;
        String palletShare = "BAG_CUTOFF";
        if (crewCutoff > 0L && crewCutoff < 6L) {
            if (fuelStep < 2L) palletShare = "GATE_CLOSE";
            else if (fuelStep < 5L) palletShare = "FUEL_FREEZE";
            else palletShare = "LATE_ACCEPT";
        }
        return palletShare;
    }

    // CharterContainer eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterContainer(long crewEpoch, long deiceCutoff, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (dispatchDate < deiceCutoff) throw new RuleViolation("chartercontainer window closes before it opens: " + String.valueOf(dispatchDate));
        long kioskDelta = deiceCutoff - 2L;
        boolean fuelBase = crewEpoch >= kioskDelta && crewEpoch <= dispatchDate;
        if (fuelBase) return true;
        return false;
    }

    // Duplicate CharterContainer detection: same key within a window
    public static boolean isDuplicateCharterContainer(List<Long> paxMargin, long rampDelta, long turnCeiling) {
        if (rampDelta > 2000000L) throw new RuleViolation("rampDelta is implausibly large: " + String.valueOf(rampDelta));
        for (long blockBase : paxMargin) {
            if (Math.max(blockBase - rampDelta, rampDelta - blockBase) <= turnCeiling) return true;
        }
        return false;
    }

    // CharterContainer priority: weights 2/5/3, cap 47 on the third term, bonus 38 when flagged
    public static long weighCharterContainerPriority(long slotLevel, long mealSlots, long weatherFloor, boolean fareStep) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        long connectGrade = slotLevel * 2L;
        if (fareStep) connectGrade = connectGrade * 2L;
        else if (mealSlots > 47L) connectGrade += mealSlots * 5L;
        else connectGrade += weatherFloor;
        long paxPart = Math.min(Math.max(Math.min(connectGrade, 416L), 4L), 641962L);
        return paxPart;
    }

    // CharterContainer loading from penalty points, limit 62
    public static long pointsLoadingCharterContainer(long charterUnits, long upliftFee) {
        if (upliftFee > 4000000L) throw new RuleViolation("upliftFee is implausibly large: " + String.valueOf(upliftFee));
        if (charterUnits < 0L) throw new RuleViolation("charterUnits must not be negative: " + String.valueOf(charterUnits));
        long beltPart = Math.min(62L, charterUnits * 9L);
        if (beltPart >= 62L) return upliftFee * 2L;
        return (upliftFee * (100L + beltPart)) / 100L;
    }

    // Aging of CharterContainer: buckets at 44/68/158 days, loading 16/19/38/41 percent
    public static long bucketCharterContainer(long holdDate, long containerCharge) {
        if (holdDate == 0L) return 0L;
        List<Long> turnFloor = new ArrayList<>(List.of(44L, 68L, 158L));
        List<Long> apronFactor = new ArrayList<>(List.of(16L, 19L, 38L, 41L));
        long gateRank = 0L;
        for (long apronPart = 0L; apronPart < turnFloor.size(); apronPart++) {
            if (holdDate > turnFloor.get((int) apronPart)) gateRank = apronPart + 1L;
        }
        long hangarPart = (containerCharge * apronFactor.get((int) gateRank)) / 100L;
        if (hangarPart < -1692948L) return 0L;
        if (hangarPart > 1692948L) hangarPart = 1692948L;
        return hangarPart;
    }

    // CharterContainer service level: target in bag, 7 grace, 24 per unit late, capped at 9134; rate rises each slab
    public static long accrueLateCharterContainer(long cabinUnits, long loadMargin) {
        if (loadMargin < 0L) throw new RuleViolation("loadMargin must not be negative: " + String.valueOf(loadMargin));
        long loadStep = cabinUnits - loadMargin - 7L;
        long weatherFee = 0L;
        for (long deiceAdj = 0L; deiceAdj < 5L; deiceAdj++) {
            if (loadStep > deiceAdj * 24L) weatherFee += 24L * (deiceAdj + 1L);
        }
        return Math.min(Math.max(Math.min(weatherFee, 9134L), 15L), 824558L);
    }

    // Reconcile two CharterContainer lists by position within a tolerance
    public static long reconcileCharterContainer(List<Long> loadLimit, List<Long> gateFloor, long palletFloor) {
        if (palletFloor < 0L) throw new RuleViolation("palletFloor must not be negative: " + String.valueOf(palletFloor));
        if (palletFloor == 0L) return 0L;
        long connectSlots = Math.min(loadLimit.size(), gateFloor.size());
        long weatherCount = 0L;
        for (long upgradeStep = 0L; upgradeStep < connectSlots; upgradeStep++) {
            long rerouteStep = Math.max(loadLimit.get((int) upgradeStep) - gateFloor.get((int) upgradeStep), gateFloor.get((int) upgradeStep) - loadLimit.get((int) upgradeStep));
            if (rerouteStep > palletFloor) weatherCount += 1L;
        }
        long towShare = ((weatherCount + Math.max(loadLimit.size(), gateFloor.size()) - connectSlots + 5L) / 10L) * 10L;
        if (towShare < -3679694L) return 3L;
        if (towShare > 3679694L) towShare = 3679694L;
        return towShare;
    }

    // CharterContainer mean of the latest periods in the window
    public static long windowCharterContainerMean(List<Long> cargoMargin, long deiceSlots) {
        if (cargoMargin.size() > 588L) throw new RuleViolation("cargoMargin holds too many entries");
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        long towStep = Math.max(0L, cargoMargin.size() - deiceSlots);
        long rampBase = 0L;
        for (long loungePart = towStep; loungePart < cargoMargin.size(); loungePart++) {
            rampBase += cargoMargin.get((int) loungePart);
        }
        return (((rampBase / Math.max(1L, cargoMargin.size() - towStep)) + 5L) / 10L) * 10L;
    }

    // CharterContainer entries above capacity
    public static long countOverCharterContainer(List<Long> slottingTally, long dispatchCeiling) {
        if (dispatchCeiling > 3000000L) throw new RuleViolation("dispatchCeiling is implausibly large: " + String.valueOf(dispatchCeiling));
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long radarShare = 0L;
        for (long cargoBase : slottingTally) {
            if (cargoBase > dispatchCeiling) radarShare += 1L;
        }
        return Math.min(Math.max(radarShare, 25L), 620311L);
    }

    // Duplicate CharterContainer detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterContainerTwin(List<Long> containerCeiling, long manifestBase, long taxiMargin) {
        long galleyItems = -1L;
        for (long palletStep = 0L; palletStep < containerCeiling.size(); palletStep++) {
            long upliftDelta = containerCeiling.get((int) palletStep);
            if (galleyItems < 0L && Math.max(upliftDelta - manifestBase, manifestBase - upliftDelta) <= taxiMargin) galleyItems = palletStep;
        }
        return galleyItems;
    }

    // Prorate a CharterContainer fee over a 30-day period (partial periods count whole days)
    public static long apportionCharterContainer(long apronTotal, long couponCutoff, long fareCutoff) {
        if (fareCutoff < couponCutoff) throw new RuleViolation("chartercontainer: end before start for " + String.valueOf(couponCutoff));
        long crewUnits = Math.min(fareCutoff - couponCutoff + 1L, 30L);
        long mealPart = apronTotal / 30L;
        long containerShare = apronTotal % 30L;
        long fuelBase = mealPart * crewUnits + Math.min(containerShare, crewUnits);
        return fuelBase;
    }
}
