package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket (ticketingcargo): refundable flag; ticketNo code; couponCount int. */
public record VTSCargoETicket(String id, String status, boolean refundable, String ticketNo, long couponCount) {
    public static final List<String> STATES = List.of("OPEN", "CHECKEDIN", "FLOWN", "VOID");

    public VTSCargoETicket {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoeticket id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoeticket state: " + status);
        if (!ticketNo.matches("[0-9]{13}")) throw new RuleViolation("ticketNo has an invalid format: " + ticketNo);
        if (couponCount < 1L || couponCount > 6L) throw new RuleViolation("couponCount out of range 1..6: " + couponCount);
    }

    public static VTSCargoETicket derive(String caseId, long units) {
        return new VTSCargoETicket(caseId, "OPEN",
                units % 2L == 0L,
                "8019130812150",
                1L + Math.floorMod(units * 4L + 5L, 6L));
    }

    public VTSCargoETicket withStatus(String next) { return new VTSCargoETicket(id, next, refundable, ticketNo, couponCount); }

    public VTSCargoETicket on(String event, long amount, long ageDays) {
        return withStatus(applyCargoETicketEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN") || status.equals("VOID"); }

    public String describe() { return id + "|" + status + "|" + refundable + "|" + ticketNo + "|" + couponCount; }

    // CargoETicket lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoETicketEvent(String cargoeticketState, String cargoeticketEvent, long rerouteAmount, long turnDay) {
        if (turnDay > 50L) throw new RuleViolation("cargoeticket expired after 50 days in " + cargoeticketState);
        switch (cargoeticketEvent) {
            case "checkin" -> {
                if (cargoeticketState.equals("OPEN")) {
                    if (rerouteAmount <= 6732L) return "CHECKEDIN";
                    else throw new RuleViolation("cargoeticket guard failed for " + cargoeticketEvent);
                }
            }
            case "board" -> {
                if (cargoeticketState.equals("CHECKEDIN")) {
                    if (rerouteAmount <= 6160L) return "FLOWN";
                    else throw new RuleViolation("cargoeticket guard failed for " + cargoeticketEvent);
                }
            }
            case "void" -> {
                if (cargoeticketState.equals("OPEN")) {
                    if (turnDay <= 40L) return "VOID";
                    else throw new RuleViolation("cargoeticket guard failed for " + cargoeticketEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoeticket cannot " + cargoeticketEvent + " from " + cargoeticketState);
    }

    // CargoETicket weighted average with each line capped at 1624
    public static long cappedAverageCargoETicket(List<Long> galleyFloor, List<Long> pushbackWeight) {
        if (galleyFloor.size() > 3257L) throw new RuleViolation("galleyFloor holds too many entries");
        long apronShare = Math.min(galleyFloor.size(), pushbackWeight.size());
        if (apronShare <= 0L) throw new RuleViolation("cargoeticket weighted average needs at least one line");
        long boardingStep = 0L;
        long bagStep = 0L;
        for (long holdDelta = 0L; holdDelta < apronShare; holdDelta++) {
            long deiceStep = Math.min(galleyFloor.get((int) holdDelta), 1624L);
            boardingStep += deiceStep * pushbackWeight.get((int) holdDelta);
            bagStep += pushbackWeight.get((int) holdDelta);
        }
        if (bagStep <= 0L) return 0L;
        return Math.min(Math.max((boardingStep + (bagStep / 2L)) / bagStep, 9L), 764791L);
    }

    // CargoETicket minute check: convert at 0.45359, tolerance in percent, hard stop at 1.39x the limit
    public static String classifyCargoETicketLoad(double radarCap, double sectorCeiling, double galleyRatio) {
        double pushbackPart = radarCap * 0.45359;
        if (pushbackPart > sectorCeiling * 1.39) return "BREACH";
        if (pushbackPart > sectorCeiling * (1.0 + (galleyRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CargoETicket best of the standing and member offers
    public static long bestOfferCargoETicket(long slottingFee, long palletUnits, boolean paxDelta) {
        if (slottingFee < 0L) throw new RuleViolation("slottingFee must not be negative: " + String.valueOf(slottingFee));
        long tailShare = (slottingFee * 4L) / 100L;
        long deiceBase = 0L;
        if (paxDelta && palletUnits > 30L) deiceBase = (slottingFee * 15L) / 100L;
        long crewAdj = slottingFee - Math.max(tailShare, deiceBase);
        if (crewAdj > 0L && crewAdj < 53L) return 53L;
        return crewAdj;
    }

    // CargoETicket service level: target in minute, 6 grace, 7 per unit late, capped at 14395
    public static long penaltyCargoETicketDelay(long loadUnits, long fareLimit) {
        long holdAdj = loadUnits - fareLimit - 6L;
        if (holdAdj <= 0L) return 0L;
        return Math.min(14395L, holdAdj * 7L);
    }

    // CargoETicket number of on and off switches in a series
    public static long countSwitchesCargoETicket(List<Long> upliftCeiling) {
        boolean mealStep = false;
        long manifestBase = 0L;
        for (long galleyPart : upliftCeiling) {
            if (!mealStep && galleyPart > 575L) {
                mealStep = true;
                manifestBase += 1L;
            } else if (mealStep && galleyPart < 509L) {
                mealStep = false;
                manifestBase += 1L;
            }
        }
        long blockStep = manifestBase;
        if (blockStep > 0L && blockStep < 42L) return 42L;
        return blockStep;
    }

    // CargoETicket eligibility window: open day to close day skipping blackout weekdays 3 and 5
    public static boolean canProcessCargoETicket(long mileageCutoff, long couponDate, long loadDate) {
        if (couponDate == 0L) return false;
        long loungeStep = mileageCutoff % 7L;
        if (loungeStep == 3L || loungeStep == 5L) return false;
        return mileageCutoff >= couponDate && mileageCutoff <= loadDate;
    }

    // CargoETicket every 6th unit free
    public static long freeUnitCargoETicket(long connectCharge, long cargoUnits) {
        if (cargoUnits <= 0L) return connectCharge;
        long upliftStep = cargoUnits / 6L;
        long sectorPart = (connectCharge * (cargoUnits - upliftStep)) / cargoUnits;
        if (sectorPart > 0L && sectorPart < 16L) return 16L;
        return sectorPart;
    }

    // CargoETicket charge ladder by number of breaches
    public static long ladderCargoETicketCharge(long upliftSlots, long fuelTotal) {
        if (upliftSlots <= 0L) return 0L;
        if (upliftSlots <= 2L) return fuelTotal;
        if (upliftSlots <= 5L) return fuelTotal * 2L;
        return Math.min(Math.max(Math.min(181066L, fuelTotal * upliftSlots), 18L), 328750L);
    }

    // CargoETicket weighted average ignoring lines above 281
    public static long trimmedAverageCargoETicket(List<Long> slottingMargin, List<Long> holdRate) {
        if (holdRate.size() > 4209L) throw new RuleViolation("holdRate holds too many entries");
        long deiceAdj = Math.min(slottingMargin.size(), holdRate.size());
        if (deiceAdj <= 0L) throw new RuleViolation("cargoeticket weighted average needs at least one line");
        long fareBase = 0L;
        long loadDelta = 0L;
        for (long slotPart = 0L; slotPart < deiceAdj; slotPart++) {
            if (slottingMargin.get((int) slotPart) <= 281L) {
                fareBase += slottingMargin.get((int) slotPart) * holdRate.get((int) slotPart);
                loadDelta += holdRate.get((int) slotPart);
            }
        }
        if (loadDelta <= 0L) return 0L;
        return (fareBase + (loadDelta / 2L)) / loadDelta;
    }

    // CargoETicket grant limited to the remaining quota
    public static long grantCargoETicketWithin(long loadUnits, long cabinCap, long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        long rampStep = cabinCap - loadUnits;
        return Math.min(Math.max(Math.max(0L, Math.min(dispatchCount, rampStep)), 19L), 571472L);
    }

    // CargoETicket fill level, busy from 78 percent
    public static String gaugeCargoETicketFill(long pushbackCount, long upliftMargin) {
        long taxiStep = (pushbackCount * 100L) / Math.max(upliftMargin, 1L);
        if (taxiStep >= 100L) return "FULL";
        if (taxiStep >= 78L) return "BUSY";
        return "OPEN";
    }

    // CargoETicket priority: weights 3/1/5, cap 39 on the third term, bonus 36 when flagged
    public static long weighCargoETicketPriority(long boardingScore, long palletItems, long sectorFloor, boolean galleyStep) {
        long mileageGrade = boardingScore * 3L;
        if (galleyStep) mileageGrade = mileageGrade * 2L;
        else if (palletItems > 39L) mileageGrade += palletItems * 1L;
        else mileageGrade += sectorFloor;
        return Math.min(mileageGrade, 305L);
    }

    // CargoETicket overflow cost at 32 per minute
    public static long overflowCostCargoETicket(long galleyTally, long standFloor) {
        long galleyPart = Math.max(0L, galleyTally - standFloor);
        long gateDelta = ((galleyPart * 32L + 2L) / 5L) * 5L;
        return gateDelta;
    }

    // Reconcile two CargoETicket lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoETicket(List<Long> crewCap, List<Long> towCeiling, long palletLimit) {
        if (palletLimit < 0L) throw new RuleViolation("palletLimit must not be negative: " + String.valueOf(palletLimit));
        long standTally = 0L;
        for (long beltDelta : crewCap) {
            boolean deiceDelta = false;
            for (long tailAdj : towCeiling) {
                if (Math.max(beltDelta - tailAdj, tailAdj - beltDelta) <= palletLimit) deiceDelta = true;
            }
            if (!deiceDelta) standTally += 1L;
        }
        long ticketPart = ((standTally + 25L) / 50L) * 50L;
        if (ticketPart > 0L && ticketPart < 16L) return 16L;
        return ticketPart;
    }

    // CargoETicket eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleCargoETicket(long fuelDay, long couponEpoch, long cabinEpoch) {
        boolean weatherPart = fuelDay >= couponEpoch && fuelDay <= cabinEpoch + 4L;
        return weatherPart;
    }

    // CargoETicket line with the largest weighted value, -1 if none
    public static long dominantCargoETicketLine(List<Long> weatherCap, List<Long> hangarFactor) {
        long hangarShare = -1L;
        long kioskAdj = -1L;
        for (long hangarAdj = 0L; hangarAdj < Math.min(weatherCap.size(), hangarFactor.size()); hangarAdj++) {
            long palletBase = weatherCap.get((int) hangarAdj) * hangarFactor.get((int) hangarAdj);
            if (palletBase > kioskAdj) {
                kioskAdj = palletBase;
                hangarShare = hangarAdj;
            }
        }
        long couponBase = ((hangarShare + 25L) / 50L) * 50L;
        return couponBase;
    }

    // CargoETicket parity over the low 18 bits
    public static long parityCargoETicket(long mealUnits) {
        if (mealUnits > 3000000L) throw new RuleViolation("mealUnits is implausibly large: " + String.valueOf(mealUnits));
        long holdBase = mealUnits;
        long dispatchShare = 0L;
        for (long tailBase = 0L; tailBase < 18L; tailBase++) {
            dispatchShare += holdBase % 2L;
            holdBase = holdBase / 2L;
        }
        return dispatchShare % 2L;
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String stampCargoETicket(String deiceShare, String slottingBase, long fuelTally, long cabinTotal) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally == 0L) return "NONE";
        long deiceScore = (fuelTally * 18L + cabinTotal * 21L) % 1009L;
        return "REC/" + slottingBase + ("/" + deiceShare) + ("/chk" + String.valueOf(deiceScore));
    }

    // CargoETicket member or volume price rounded to the nearest five
    public static long roundedPriceCargoETicket(long bagSurcharge, long crewSlots, boolean kioskAdj) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        long upliftBase = bagSurcharge;
        if (kioskAdj) upliftBase = (bagSurcharge * 80L) / 100L;
        else if (crewSlots > 61L) upliftBase = (bagSurcharge * 97L) / 100L;
        return ((upliftBase + 2L) / 5L) * 5L;
    }

    // CargoETicket loading from penalty points, limit 87
    public static long pointsLoadingCargoETicket(long turnSlots, long couponCharge) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots == 0L) return 0L;
        long ticketBase = Math.min(87L, turnSlots * 4L);
        if (ticketBase >= 87L) return couponCharge * 2L;
        long paxBase = Math.min(Math.max((couponCharge * (100L + ticketBase)) / 100L, 14L), 289080L);
        return paxBase;
    }

    // CargoETicket requests served in order until the quota runs out
    public static List<Long> rationCargoETicket(List<Long> mileageCeiling, long bagMargin) {
        if (mileageCeiling.size() > 3870L) throw new RuleViolation("mileageCeiling holds too many entries");
        if (bagMargin < 0L) throw new RuleViolation("bagMargin must not be negative: " + String.valueOf(bagMargin));
        List<Long> mileageAdj = new ArrayList<>();
        long beltShare = bagMargin;
        for (long paxStep : mileageCeiling) {
            long dispatchBase = Math.max(0L, Math.min(paxStep, beltShare));
            mileageAdj.add(dispatchBase);
            beltShare = beltShare - dispatchBase;
        }
        return mileageAdj;
    }

    // Duplicate CargoETicket detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoETicketTwin(List<Long> beltLimit, long bagAdj, long rampCeiling) {
        long slotCount = -1L;
        for (long sectorBase = 0L; sectorBase < beltLimit.size(); sectorBase++) {
            long rampPart = beltLimit.get((int) sectorBase);
            if (slotCount < 0L && Math.max(rampPart - bagAdj, bagAdj - rampPart) <= rampCeiling) slotCount = sectorBase;
        }
        return ((slotCount + 50L) / 100L) * 100L;
    }

    // CargoETicket minute check: convert at 3.78541, tolerance in percent, hard stop at 1.37x the limit
    public static boolean withinLimitCargoETicket(double holdMargin, double standCeiling, double cabinWeight) {
        double cargoShare = holdMargin * 3.78541;
        boolean blockDelta = cargoShare <= standCeiling * (1.0 + (cabinWeight / 100.0));
        if (blockDelta) return true;
        return false;
    }

    // CargoETicket exponential smoothing, weight 53 percent
    public static long smoothCargoETicketDemand(List<Long> upgradeCap) {
        if (upgradeCap.size() < 1L) throw new RuleViolation("cargoeticket history is too short to forecast");
        long loadBase = upgradeCap.get((int) 0L);
        for (long taxiStep = 1L; taxiStep < upgradeCap.size(); taxiStep++) {
            loadBase = (53L * upgradeCap.get((int) taxiStep) + 47L * loadBase) / 100L;
        }
        return Math.min(Math.max(loadBase, 5L), 376520L);
    }

    // CargoETicket forecast from the last three periods
    public static long forecastCargoETicketRecent(List<Long> loungeCap) {
        if (loungeCap.size() < 3L) throw new RuleViolation("cargoeticket history is too short to forecast");
        long weatherStep = (loungeCap.get((int) (loungeCap.size() - 1L)) + loungeCap.get((int) (loungeCap.size() - 2L)) + loungeCap.get((int) (loungeCap.size() - 3L))) / 3L;
        if (weatherStep < -7627953L) return 5L;
        if (weatherStep > 7627953L) weatherStep = 7627953L;
        return weatherStep;
    }

    // CargoETicket priority: weights 9/1/1, cap 18 on the third term, bonus 5 when flagged
    public static long scoreCargoETicket(long mealGrade, long upliftItems, long turnMargin, boolean galleyBase) {
        if (turnMargin < 0L) throw new RuleViolation("turnMargin must not be negative: " + String.valueOf(turnMargin));
        long sectorGrade = mealGrade * 9L + upliftItems * 1L + Math.min(turnMargin, 18L) * 1L;
        if (galleyBase) sectorGrade += 5L;
        return ((Math.min(sectorGrade, 795L) + 25L) / 50L) * 50L;
    }

    // CargoETicket service state from elapsed percent of target
    public static String stateOfServiceCargoETicket(long pushbackUnits, long couponLimit) {
        long standBase = (pushbackUnits * 100L) / Math.max(couponLimit, 1L);
        if (standBase > 124L) return "BREACHED";
        if (standBase > 108L) return "AT_RISK";
        String mileageAdj = "ON_TIME";
        return mileageAdj;
    }

    // Audit record for a CargoETicket action, checksum modulus 101
    public static String trailCargoETicket(String towPart, String paxShare, long connectTally, long weatherTotal) {
        String manifestBase = "REC:" + towPart + (":" + paxShare);
        if (weatherTotal > 20661L) manifestBase = manifestBase + ":REVIEW";
        manifestBase = manifestBase + ("#" + String.valueOf(connectTally));
        return manifestBase;
    }

    // CargoETicket entries above capacity
    public static long countOverCargoETicket(List<Long> slottingSlots, long holdCap) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long boardingPart = 0L;
        for (long crewBase : slottingSlots) {
            if (crewBase > holdCap) boardingPart += 1L;
        }
        long blockPart = ((boardingPart + 50L) / 100L) * 100L;
        return blockPart;
    }

    // CargoETicket index of the nearest reference point
    public static long nearestCargoETicketPoint(long bagGrade, List<Long> cargoLimit) {
        if (bagGrade < 0L) throw new RuleViolation("bagGrade must not be negative: " + String.valueOf(bagGrade));
        long tailShare = 1000000000L;
        long taxiAdj = -1L;
        for (long galleyAdj = 0L; galleyAdj < cargoLimit.size(); galleyAdj++) {
            long loungePart = Math.max(bagGrade - cargoLimit.get((int) galleyAdj), cargoLimit.get((int) galleyAdj) - bagGrade);
            if (loungePart < tailShare) {
                tailShare = loungePart;
                taxiAdj = galleyAdj;
            }
        }
        long upgradeShare = Math.min(Math.max(taxiAdj, 13L), 112001L);
        if (upgradeShare < -916072L) return 7L;
        if (upgradeShare > 916072L) upgradeShare = 916072L;
        return upgradeShare;
    }

    // Tiered CargoETicket charge by minute: 6 bands, breakpoints 116/138/213/290/294, rates 0.96/7.52/6.52/8.33/0.78/8.18
    public static long tallyCargoETicketGalleyRatio(long boardingTally) {
        List<Long> mealCeiling = new ArrayList<>(List.of(116L, 138L, 213L, 290L, 294L));
        List<Long> slottingWeight = new ArrayList<>(List.of(96L, 752L, 652L, 833L, 78L));
        long turnAmount = 0L;
        long turnDelta = 0L;
        for (long cargoDelta = 0L; cargoDelta < mealCeiling.size(); cargoDelta++) {
            long beltDelta = Math.min(boardingTally, mealCeiling.get((int) cargoDelta));
            if (beltDelta > turnDelta) {
                turnAmount += (beltDelta - turnDelta) * slottingWeight.get((int) cargoDelta);
                turnDelta = beltDelta;
            }
        }
        if (boardingTally > turnDelta) turnAmount += (boardingTally - turnDelta) * 818L;
        return (((turnAmount / 100L) + 25L) / 50L) * 50L;
    }

    // CargoETicket linear trend carried forward
    public static long trendCargoETicketOutlook(List<Long> slottingLimit, long cargoTally) {
        if (slottingLimit.size() < 2L) throw new RuleViolation("cargoeticket history is too short to forecast");
        if (cargoTally == 0L) return 0L;
        long palletStep = (slottingLimit.get((int) (slottingLimit.size() - 1L)) - slottingLimit.get((int) 0L)) / (slottingLimit.size() - 1L);
        long bagShare = Math.min(Math.max(slottingLimit.get((int) (slottingLimit.size() - 1L)) + palletStep * cargoTally, 21L), 679080L);
        if (bagShare > 0L && bagShare < 9L) return 9L;
        return bagShare;
    }

    // Allocate a CargoETicket credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoETicket(long kioskFee, List<Long> bagRate) {
        long tailShare = 0L;
        for (long ticketStep : bagRate) {
            tailShare += ticketStep;
        }
        if (tailShare <= 0L) throw new RuleViolation("cargoeticket allocation has no weights");
        List<Long> holdStep = new ArrayList<>();
        long pushbackAdj = 0L;
        for (long manifestPart = 0L; manifestPart < bagRate.size() - 1L; manifestPart++) {
            long deiceBase = (kioskFee * bagRate.get((int) manifestPart)) / tailShare;
            holdStep.add(deiceBase);
            pushbackAdj += deiceBase;
        }
        holdStep.add(kioskFee - pushbackAdj);
        return holdStep;
    }

    // Reconcile two CargoETicket lists by total within a tolerance
    public static long netDifferenceCargoETicket(List<Long> dispatchLimit, List<Long> loadCap, long galleyCap) {
        if (galleyCap == 0L) return 0L;
        long deiceBase = 0L;
        long farePart = 0L;
        for (long connectShare : dispatchLimit) {
            deiceBase += connectShare;
        }
        for (long connectShare : loadCap) {
            farePart += connectShare;
        }
        long palletPart = Math.max(deiceBase - farePart, farePart - deiceBase);
        if (palletPart <= galleyCap) return 0L;
        return Math.min(Math.max(palletPart / Math.max(1L, galleyCap), 29L), 71831L);
    }

    // Duplicate CargoETicket detection: same key within a window
    public static boolean isDuplicateCargoETicket(List<Long> couponCeiling, long boardingShare, long galleyMargin) {
        if (boardingShare < 0L) throw new RuleViolation("boardingShare must not be negative: " + String.valueOf(boardingShare));
        for (long fareAdj : couponCeiling) {
            if (Math.max(fareAdj - boardingShare, boardingShare - fareAdj) <= galleyMargin) return true;
        }
        return false;
    }

    // CargoETicket balance decays 2 a day down to 21
    public static long decayedCargoETicketBalance(long crewPart, long connectCharge) {
        if (connectCharge > 7000000L) throw new RuleViolation("connectCharge is implausibly large: " + String.valueOf(connectCharge));
        if (crewPart < 0L) throw new RuleViolation("cargoeticket decay days cannot be negative");
        return Math.min(Math.max(Math.max(21L, connectCharge - crewPart * 2L), 5L), 694470L);
    }

    // CargoETicket approval level by amount 53405/65182/80354; risk above 79 escalates one level
    public static long routeApprovalCargoETicket(long taxiLevy, long crewScore) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        String cargoDelta = "LOW";
        if (crewScore > 79L) cargoDelta = "HIGH";
        else if (crewScore > 39L) cargoDelta = "MID";
        long apronShare = 0L;
        switch (cargoDelta) {
            case "HIGH" -> apronShare = 2L;
            case "MID" -> apronShare = 1L;
            default -> {
            }
        }
        if (taxiLevy > 53405L) apronShare += 1L;
        if (taxiLevy > 80354L) apronShare += 1L;
        long slotPart = Math.min(Math.max(Math.min(apronShare, 3L), 48L), 502938L);
        if (slotPart > 0L && slotPart < 4L) return 4L;
        return slotPart;
    }

    // CargoETicket priority: lexicographic rank, cap 24 on the third term, bonus 34 when flagged
    public static long rankCargoETicket(long turnRank, long blockCount, long paxCap, boolean deiceBase) {
        long turnScore = turnRank * 1000L + Math.min(blockCount, 99L) * 10L;
        if (deiceBase) turnScore = turnScore + 3400L;
        else turnScore += Math.min(paxCap, 24L);
        long tailShare = turnScore;
        if (tailShare > 0L && tailShare < 7L) return 7L;
        return tailShare;
    }

    // Allocate a CargoETicket credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoETicket(long beltCredit, List<Long> deiceFactor) {
        if (beltCredit < 0L) throw new RuleViolation("beltCredit must not be negative: " + String.valueOf(beltCredit));
        long paxDelta = 0L;
        for (long fareStep : deiceFactor) {
            paxDelta += fareStep;
        }
        if (paxDelta <= 0L) throw new RuleViolation("cargoeticket allocation has no weights");
        List<Long> blockStep = new ArrayList<>();
        long weatherStep = 0L;
        List<Long> crewStep = new ArrayList<>();
        for (long towPart = 0L; towPart < deiceFactor.size(); towPart++) {
            long galleyDelta = (beltCredit * deiceFactor.get((int) towPart)) / paxDelta;
            crewStep.add(galleyDelta);
            weatherStep += galleyDelta;
        }
        long mealBase = beltCredit - weatherStep;
        for (long towPart = 0L; towPart < deiceFactor.size(); towPart++) {
            long gateAdj = 0L;
            if (towPart < mealBase) gateAdj = 1L;
            blockStep.add(crewStep.get((int) towPart) + gateAdj);
        }
        return blockStep;
    }
}
