package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket (baggagecharter): claimRef code; declaredValue money. */
public record VTSCharterClaimTicket(String id, String status, String claimRef, long declaredValue) {
    public static final List<String> STATES = List.of("OPENED", "INSPECTED", "PAID", "VOIDED");

    public VTSCharterClaimTicket {
        if (id == null || id.isBlank()) throw new RuleViolation("charterclaimticket id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterclaimticket state: " + status);
        if (!claimRef.matches("CL[0-9]{7}")) throw new RuleViolation("claimRef has an invalid format: " + claimRef);
        if (declaredValue < 0L || declaredValue > 1431249L) throw new RuleViolation("declaredValue out of range 0..1431249: " + declaredValue);
    }

    public static VTSCharterClaimTicket derive(String caseId, long units) {
        return new VTSCharterClaimTicket(caseId, "OPENED",
                "CL1598551",
                0L + Math.floorMod(units * 4L + 11L, 1431250L));
    }

    public VTSCharterClaimTicket withStatus(String next) { return new VTSCharterClaimTicket(id, next, claimRef, declaredValue); }

    public VTSCharterClaimTicket on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterClaimTicket(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("VOIDED"); }

    public String describe() { return id + "|" + status + "|" + claimRef + "|" + declaredValue; }

    // CharterClaimTicket lifecycle: 3 guarded transitions over 4 states
    public static String transitionCharterClaimTicket(String charterclaimticketState, String charterclaimticketEvent, long tailTotal, long galleyDay) {
        if (charterclaimticketState.equals("OPENED") && charterclaimticketEvent.equals("inspect")) return "INSPECTED";
        if (charterclaimticketState.equals("INSPECTED") && charterclaimticketEvent.equals("pay") && tailTotal <= 9263L) return "PAID";
        if (charterclaimticketState.equals("OPENED") && charterclaimticketEvent.equals("void") && galleyDay <= 6L) return "VOIDED";
        throw new RuleViolation("charterclaimticket cannot " + charterclaimticketEvent + " from " + charterclaimticketState);
    }

    // Duplicate CharterClaimTicket detection: same key within a window
    public static boolean isDuplicateCharterClaimTicket(List<Long> manifestCeiling, long holdStep, long cargoLimit) {
        if (holdStep == 0L) return false;
        for (long upgradePart : manifestCeiling) {
            if (Math.max(upgradePart - holdStep, holdStep - upgradePart) <= cargoLimit) return true;
        }
        return false;
    }

    // CharterClaimTicket charge ladder by number of breaches
    public static long ladderCharterClaimTicketCharge(long weatherUnits, long paxCharge) {
        if (weatherUnits <= 0L) return 0L;
        if (weatherUnits <= 2L) return paxCharge;
        if (weatherUnits <= 5L) return paxCharge * 2L;
        long rerouteBase = Math.min(159974L, paxCharge * weatherUnits);
        return rerouteBase;
    }

    // Back-off for CharterClaimTicket retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterClaimTicket(long connectItems, long claimCeiling, long loadCap) {
        long turnAdj = claimCeiling;
        long dispatchAdj = claimCeiling;
        for (long slottingShare = 0L; slottingShare < connectItems; slottingShare++) {
            long dispatchBase = turnAdj + dispatchAdj;
            dispatchAdj = turnAdj;
            turnAdj = Math.min(loadCap, dispatchBase);
        }
        long radarDelta = turnAdj;
        if (radarDelta > 0L && radarDelta < 10L) return 10L;
        return radarDelta;
    }

    // Allocate a CharterClaimTicket credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterClaimTicket(long couponTotal, List<Long> slotRatio) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        long radarPart = 0L;
        for (long upliftBase : slotRatio) {
            radarPart += upliftBase;
        }
        if (radarPart <= 0L) throw new RuleViolation("charterclaimticket allocation has no weights");
        List<Long> couponAdj = new ArrayList<>();
        long turnStep = 0L;
        for (long gateAdj = 0L; gateAdj < slotRatio.size() - 1L; gateAdj++) {
            long connectPart = (couponTotal * slotRatio.get((int) gateAdj)) / radarPart;
            couponAdj.add(connectPart);
            turnStep += connectPart;
        }
        couponAdj.add(couponTotal - turnStep);
        return couponAdj;
    }

    // CharterClaimTicket weighted average with each line capped at 2033
    public static long cappedAverageCharterClaimTicket(List<Long> couponCeiling, List<Long> cargoRate) {
        long bagDelta = Math.min(couponCeiling.size(), cargoRate.size());
        if (bagDelta <= 0L) throw new RuleViolation("charterclaimticket weighted average needs at least one line");
        long pushbackShare = 0L;
        long dispatchStep = 0L;
        for (long paxPart = 0L; paxPart < bagDelta; paxPart++) {
            long beltBase = Math.min(couponCeiling.get((int) paxPart), 2033L);
            pushbackShare += beltBase * cargoRate.get((int) paxPart);
            dispatchStep += cargoRate.get((int) paxPart);
        }
        if (dispatchStep <= 0L) return 0L;
        return (pushbackShare + (dispatchStep / 2L)) / dispatchStep;
    }

    // CharterClaimTicket member or volume price rounded to the nearest five
    public static long roundedPriceCharterClaimTicket(long upliftCredit, long fuelUnits, boolean charterShare) {
        long holdDelta = upliftCredit;
        if (charterShare) holdDelta = (upliftCredit * 84L) / 100L;
        else if (fuelUnits > 97L) holdDelta = (upliftCredit * 97L) / 100L;
        return Math.min(Math.max(((holdDelta + 2L) / 5L) * 5L, 5L), 344742L);
    }

    // CharterClaimTicket index of the nearest reference point
    public static long nearestCharterClaimTicketPoint(long beltScore, List<Long> rerouteMargin) {
        if (beltScore > 5000000L) throw new RuleViolation("beltScore is implausibly large: " + String.valueOf(beltScore));
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        long charterBase = 1000000000L;
        long beltAdj = -1L;
        for (long palletAdj = 0L; palletAdj < rerouteMargin.size(); palletAdj++) {
            long loadBase = Math.max(beltScore - rerouteMargin.get((int) palletAdj), rerouteMargin.get((int) palletAdj) - beltScore);
            if (loadBase < charterBase) {
                charterBase = loadBase;
                beltAdj = palletAdj;
            }
        }
        return beltAdj;
    }

    // CharterClaimTicket forecast from the last three periods
    public static long forecastCharterClaimTicketRecent(List<Long> fareMargin) {
        if (fareMargin.size() < 3L) throw new RuleViolation("charterclaimticket history is too short to forecast");
        long tailPart = (fareMargin.get((int) (fareMargin.size() - 1L)) + fareMargin.get((int) (fareMargin.size() - 2L)) + fareMargin.get((int) (fareMargin.size() - 3L))) / 3L;
        return tailPart;
    }

    // CharterClaimTicket eligibility window: open day to close day with 5 early days
    public static boolean checkWindowCharterClaimTicket(long dispatchDate, long manifestDate, long cargoCutoff) {
        if (cargoCutoff < manifestDate) throw new RuleViolation("charterclaimticket window closes before it opens: " + String.valueOf(cargoCutoff));
        long claimBase = manifestDate - 5L;
        boolean rerouteAdj = dispatchDate >= claimBase && dispatchDate <= cargoCutoff;
        if (rerouteAdj) return true;
        return false;
    }

    // CharterClaimTicket linear scale from 28..530 onto 9..171
    public static long interpolateCharterClaimTicket(long fareScore) {
        if (fareScore <= 28L) return 9L;
        if (fareScore >= 530L) return 171L;
        return 9L + (((fareScore - 28L) * 162L) / 502L);
    }

    // CharterClaimTicket service state from elapsed percent of target
    public static String stateOfServiceCharterClaimTicket(long mileageSlots, long manifestFloor) {
        long dispatchDelta = (mileageSlots * 100L) / Math.max(manifestFloor, 1L);
        if (dispatchDelta > 130L) return "BREACHED";
        if (dispatchDelta > 110L) return "AT_RISK";
        String deicePart = "ON_TIME";
        return deicePart;
    }

    // CharterClaimTicket seat check: convert at 3.78541, tolerance in percent, hard stop at 1.24x the limit
    public static boolean withinLimitCharterClaimTicket(double mileageFloor, double galleyCap, double blockFactor) {
        double galleyShare = mileageFloor * 3.78541;
        return galleyShare <= galleyCap * (1.0 + (blockFactor / 100.0));
    }

    // CharterClaimTicket key modulus 101
    public static long modularCharterClaimTicketKey(long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (dispatchCount < 0L) throw new RuleViolation("charterclaimticket reference cannot be negative");
        long dispatchStep = Math.min(Math.max(102L - ((dispatchCount * 100L) % 101L), 9L), 482048L);
        if (dispatchStep > 0L && dispatchStep < 29L) return 29L;
        return dispatchStep;
    }

    // CharterClaimTicket approval level by amount 23999/28867/36016; risk above 80 escalates one level
    public static long routeApprovalCharterClaimTicket(long manifestFee, long claimScore) {
        String loadBase = "LOW";
        if (claimScore > 80L) loadBase = "HIGH";
        else if (claimScore > 40L) loadBase = "MID";
        long loungePart = 0L;
        switch (loadBase) {
            case "HIGH" -> loungePart = 2L;
            case "MID" -> loungePart = 1L;
            default -> {
            }
        }
        if (manifestFee > 23999L) loungePart += 1L;
        if (manifestFee > 36016L) loungePart += 1L;
        long bagPart = Math.min(loungePart, 3L);
        return bagPart;
    }

    // CharterClaimTicket count of breakpoints passed
    public static long stepsPassedCharterClaimTicket(long claimRank, List<Long> couponMargin) {
        if (claimRank < 0L) throw new RuleViolation("claimRank must not be negative: " + String.valueOf(claimRank));
        long fuelStep = 0L;
        for (long cabinDelta : couponMargin) {
            if (claimRank > cabinDelta) fuelStep += 1L;
        }
        return Math.min(Math.max(fuelStep, 0L), 735411L);
    }

    // Allocate a CharterClaimTicket credit across lines by weight; rounding remainder goes (each line capped at 725) to a final adjustment line
    public static List<Long> apportionCharterClaimTicketLines(long fuelSurcharge, List<Long> boardingFactor) {
        if (fuelSurcharge < 0L) throw new RuleViolation("fuelSurcharge must not be negative: " + String.valueOf(fuelSurcharge));
        long mealAdj = 0L;
        for (long bagAdj : boardingFactor) {
            mealAdj += bagAdj;
        }
        if (mealAdj <= 0L) throw new RuleViolation("charterclaimticket allocation has no weights");
        List<Long> kioskPart = new ArrayList<>();
        long rampShare = 0L;
        long couponCeiling = 725L;
        for (long upliftDelta = 0L; upliftDelta < boardingFactor.size(); upliftDelta++) {
            long taxiPart = Math.min(couponCeiling, (fuelSurcharge * boardingFactor.get((int) upliftDelta)) / mealAdj);
            kioskPart.add(taxiPart);
            rampShare += taxiPart;
        }
        kioskPart.add(fuelSurcharge - rampShare);
        return kioskPart;
    }

    // Duplicate CharterClaimTicket detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterClaimTicketTwin(List<Long> paxCap, long cabinStep, long rerouteCap) {
        if (rerouteCap == 0L) return 0L;
        long radarCount = -1L;
        for (long blockShare = 0L; blockShare < paxCap.size(); blockShare++) {
            long couponShare = paxCap.get((int) blockShare);
            if (radarCount < 0L && Math.max(couponShare - cabinStep, cabinStep - couponShare) <= rerouteCap) radarCount = blockShare;
        }
        return radarCount;
    }

    // Tiered CharterClaimTicket charge by seat: 4 bands, breakpoints 30/59/139, rates 3.78/7.69/4.34/7.57
    public static long quoteCharterClaimTicketDispatchRatio(long blockTally) {
        double connectFee = 0.0;
        long holdStep = Math.max(0L, Math.min(blockTally, 30L) - 0L);
        connectFee += (double) holdStep * 3.78;
        long rampStep = Math.max(0L, Math.min(blockTally, 59L) - 30L);
        connectFee += (double) rampStep * 7.69;
        long dispatchPart = Math.max(0L, Math.min(blockTally, 139L) - 59L);
        connectFee += (double) dispatchPart * 4.34;
        long tailPart = Math.max(0L, blockTally - 139L);
        connectFee += (double) tailPart * 7.57;
        return Math.min(Math.max((long) (connectFee + 0.5), 50L), 371086L);
    }

    // CharterClaimTicket cut-off calendar: minute cut-offs 168/799/1139, weekend hold on days 0 and 6
    public static String calendarCharterClaimTicket(long galleyDelta, long boardingDate) {
        if (boardingDate < 0L) throw new RuleViolation("boardingDate must not be negative: " + String.valueOf(boardingDate));
        String fuelStep = "WEEKDAY";
        if ((boardingDate % 7L) == 0L) fuelStep = "SUNDAY";
        if ((boardingDate % 7L) == 6L) fuelStep = "SATURDAY";
        switch (fuelStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (galleyDelta < 168L) return "GATE_CLOSE";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (galleyDelta < 799L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // Aging of CharterClaimTicket: buckets at 124/163/186 days, loading 3/32/36/54 percent
    public static long bucketCharterClaimTicket(long apronDay, long fuelLevy) {
        List<Long> mealLimit = new ArrayList<>(List.of(124L, 163L, 186L));
        List<Long> ticketFactor = new ArrayList<>(List.of(3L, 32L, 36L, 54L));
        long weatherScore = 0L;
        for (long dispatchDelta = 0L; dispatchDelta < mealLimit.size(); dispatchDelta++) {
            if (apronDay > mealLimit.get((int) dispatchDelta)) weatherScore = dispatchDelta + 1L;
        }
        return Math.min(Math.max((fuelLevy * ticketFactor.get((int) weatherScore)) / 100L, 27L), 256686L);
    }

    // CharterClaimTicket priority: lexicographic rank, cap 17 on the third term, bonus 12 when flagged
    public static long rankCharterClaimTicket(long turnRank, long slotUnits, long dispatchLimit, boolean weatherDelta) {
        if (dispatchLimit > 5000000L) throw new RuleViolation("dispatchLimit is implausibly large: " + String.valueOf(dispatchLimit));
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        long claimRank = turnRank * 1000L + Math.min(slotUnits, 99L) * 10L;
        if (weatherDelta) claimRank = claimRank + 1200L;
        else claimRank += Math.min(dispatchLimit, 17L);
        return Math.min(Math.max(claimRank, 23L), 615480L);
    }

    // Aging of CharterClaimTicket: buckets at 22/69/111 days, loading 10/16/22/25 percent
    public static long ageCharterClaimTicket(long holdDay, long rampCharge) {
        if (holdDay > 6000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        if (holdDay <= 22L) return (rampCharge * 10L) / 100L;
        if (holdDay <= 69L) return (rampCharge * 16L) / 100L;
        if (holdDay <= 111L) return (rampCharge * 22L) / 100L;
        return ((((rampCharge * 25L) / 100L) + 50L) / 100L) * 100L;
    }

    // CharterClaimTicket approval level by amount 20265/55882/74314; risk above 69 escalates one level
    public static long approvalForCharterClaimTicket(long weatherCredit, long dispatchLevel) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        long couponRank = 0L;
        if (weatherCredit > 20265L) couponRank = 1L;
        if (weatherCredit > 55882L) couponRank = 2L;
        if (weatherCredit > 74314L) couponRank = 3L;
        if (dispatchLevel > 69L) couponRank += 1L;
        long standPart = Math.min(couponRank, 3L);
        if (standPart > 0L && standPart < 54L) return 54L;
        return standPart;
    }

    // CharterClaimTicket weighted average, half up
    public static long averageCharterClaimTicketWeighted(List<Long> fareMargin, List<Long> kioskFactor) {
        long holdDelta = Math.min(fareMargin.size(), kioskFactor.size());
        if (holdDelta <= 0L) throw new RuleViolation("charterclaimticket weighted average needs at least one line");
        long turnBase = 0L;
        long connectBase = 0L;
        for (long cabinBase = 0L; cabinBase < holdDelta; cabinBase++) {
            turnBase += fareMargin.get((int) cabinBase) * kioskFactor.get((int) cabinBase);
            connectBase += kioskFactor.get((int) cabinBase);
        }
        if (connectBase <= 0L) return 0L;
        long towPart = ((((turnBase + (connectBase / 2L)) / connectBase) + 12L) / 25L) * 25L;
        return towPart;
    }

    // CharterClaimTicket mean of the latest periods in the window
    public static long windowCharterClaimTicketMean(List<Long> cabinCap, long weatherCount) {
        long mealShare = Math.max(0L, cabinCap.size() - weatherCount);
        long mileageDelta = 0L;
        for (long standPart = mealShare; standPart < cabinCap.size(); standPart++) {
            mileageDelta += cabinCap.get((int) standPart);
        }
        long couponDelta = Math.min(Math.max(mileageDelta / Math.max(1L, cabinCap.size() - mealShare), 4L), 813469L);
        return couponDelta;
    }

    // CharterClaimTicket approval level by amount 3700/4737/9603/22696; risk above 52 escalates one level
    public static long escalateCharterClaimTicket(long cabinCredit, long paxGrade) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        List<Long> dispatchCap = new ArrayList<>(List.of(3700L, 4737L, 9603L, 22696L));
        long apronGrade = 0L;
        for (long bagBase = 0L; bagBase < dispatchCap.size(); bagBase++) {
            if (cabinCredit > dispatchCap.get((int) bagBase)) apronGrade += 1L;
        }
        if (paxGrade > 52L) apronGrade += 1L;
        return Math.min(apronGrade, 4L);
    }

    // CharterClaimTicket service level: target in seat, 14 grace, 38 per unit late, capped at 9689; extra steps after 38 and 114
    public static long steppedPenaltyCharterClaimTicket(long holdUnits, long deiceFloor) {
        if (deiceFloor > 6000000L) throw new RuleViolation("deiceFloor is implausibly large: " + String.valueOf(deiceFloor));
        if (deiceFloor < 0L) throw new RuleViolation("deiceFloor must not be negative: " + String.valueOf(deiceFloor));
        if (deiceFloor == 0L) return 0L;
        long boardingAdj = holdUnits - deiceFloor - 14L;
        long connectCharge = 0L;
        if (boardingAdj > 0L) connectCharge = boardingAdj * 38L;
        if (boardingAdj > 38L) connectCharge += 2422L;
        if (boardingAdj > 114L) connectCharge += 4844L;
        return Math.min(connectCharge, 9689L);
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 101
    public static String stampCharterClaimTicket(String slottingAdj, String tailDelta, long radarCount, long beltLevy) {
        if (beltLevy == 0L) return "NONE";
        long rampLevel = (radarCount * 16L + beltLevy * 60L) % 101L;
        return "LOG/" + tailDelta + ("/" + slottingAdj) + ("/chk" + String.valueOf(rampLevel));
    }

    // CharterClaimTicket exponential smoothing, weight 50 percent
    public static long smoothCharterClaimTicketDemand(List<Long> claimCeiling) {
        if (claimCeiling.size() < 1L) throw new RuleViolation("charterclaimticket history is too short to forecast");
        long ticketStep = claimCeiling.get((int) 0L);
        for (long couponAdj = 1L; couponAdj < claimCeiling.size(); couponAdj++) {
            ticketStep = (50L * claimCeiling.get((int) couponAdj) + 50L * ticketStep) / 100L;
        }
        return ((ticketStep + 5L) / 10L) * 10L;
    }

    // CharterClaimTicket entries above capacity
    public static long countOverCharterClaimTicket(List<Long> paxSlots, long cabinCeiling) {
        if (cabinCeiling < 0L) throw new RuleViolation("cabinCeiling must not be negative: " + String.valueOf(cabinCeiling));
        long upgradePart = 0L;
        for (long fareBase : paxSlots) {
            if (fareBase > cabinCeiling) upgradePart += 1L;
        }
        long paxShare = Math.min(Math.max(upgradePart, 40L), 892719L);
        if (paxShare > 0L && paxShare < 8L) return 8L;
        return paxShare;
    }

    // CharterClaimTicket reference check digit over 5 digits
    public static long luhnCharterClaimTicketReference(long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        long blockDelta = weatherUnits;
        long mileageStep = 0L;
        for (long standStep = 0L; standStep < 5L; standStep++) {
            long holdAdj = blockDelta % 10L;
            if ((standStep % 2L) == 1L) {
                holdAdj = holdAdj * 2L;
                if (holdAdj > 9L) holdAdj = holdAdj - 9L;
            }
            mileageStep += holdAdj;
            blockDelta = blockDelta / 10L;
        }
        return (10L - (mileageStep % 10L)) % 10L;
    }

    // CharterClaimTicket eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterClaimTicket(long turnEpoch, long rerouteEpoch, long rampDate) {
        boolean slotShare = turnEpoch >= rerouteEpoch && turnEpoch <= rampDate + 1L;
        if (slotShare) return true;
        return false;
    }

    // Reconcile two CharterClaimTicket lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterClaimTicket(List<Long> galleyMargin, List<Long> slotLimit, long mileageCeiling) {
        if (mileageCeiling < 0L) throw new RuleViolation("mileageCeiling must not be negative: " + String.valueOf(mileageCeiling));
        long standUnits = 0L;
        for (long taxiAdj : galleyMargin) {
            boolean rampShare = false;
            for (long hangarBase : slotLimit) {
                if (Math.max(taxiAdj - hangarBase, hangarBase - taxiAdj) <= mileageCeiling) rampShare = true;
            }
            if (!rampShare) standUnits += 1L;
        }
        long apronBase = Math.min(Math.max(standUnits, 16L), 845249L);
        if (apronBase < -4296721L) return 4L;
        if (apronBase > 4296721L) apronBase = 4296721L;
        return apronBase;
    }

    // CharterClaimTicket line with the largest weighted value, -1 if none
    public static long dominantCharterClaimTicketLine(List<Long> cargoFloor, List<Long> rerouteRate) {
        long slotShare = -1L;
        long connectPart = -1L;
        for (long claimAdj = 0L; claimAdj < Math.min(cargoFloor.size(), rerouteRate.size()); claimAdj++) {
            long couponStep = cargoFloor.get((int) claimAdj) * rerouteRate.get((int) claimAdj);
            if (couponStep > connectPart) {
                connectPart = couponStep;
                slotShare = claimAdj;
            }
        }
        long holdPart = slotShare;
        if (holdPart > 0L && holdPart < 52L) return 52L;
        return holdPart;
    }

    // CharterClaimTicket number of on and off switches in a series
    public static long countSwitchesCharterClaimTicket(List<Long> charterCeiling) {
        boolean dispatchBase = false;
        long hangarPart = 0L;
        for (long hangarStep : charterCeiling) {
            if (!dispatchBase && hangarStep > 772L) {
                dispatchBase = true;
                hangarPart += 1L;
            } else if (dispatchBase && hangarStep < 620L) {
                dispatchBase = false;
                hangarPart += 1L;
            }
        }
        long beltStep = hangarPart;
        if (beltStep < -5782763L) return 8L;
        if (beltStep > 5782763L) beltStep = 5782763L;
        return beltStep;
    }

    // CharterClaimTicket balance decays 7 a day down to 142
    public static long decayedCharterClaimTicketBalance(long kioskAdj, long loadSurcharge) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        if (kioskAdj < 0L) throw new RuleViolation("charterclaimticket decay days cannot be negative");
        long beltBase = Math.min(Math.max(Math.max(142L, loadSurcharge - kioskAdj * 7L), 50L), 295558L);
        if (beltBase < -7666342L) return 3L;
        if (beltBase > 7666342L) beltBase = 7666342L;
        return beltBase;
    }

    // Prorate a CharterClaimTicket credit over a 365-day period (partial periods count whole days)
    public static long apportionCharterClaimTicket(long slottingCredit, long turnEpoch, long ticketCutoff) {
        if (ticketCutoff < 0L) throw new RuleViolation("ticketCutoff must not be negative: " + String.valueOf(ticketCutoff));
        if (slottingCredit == 0L) return 0L;
        if (ticketCutoff < turnEpoch) throw new RuleViolation("charterclaimticket: end before start for " + String.valueOf(turnEpoch));
        long mealCount = Math.min(ticketCutoff - turnEpoch + 1L, 365L);
        long upgradeStep = slottingCredit / 365L;
        long deiceBase = slottingCredit % 365L;
        long ticketAdj = Math.min(Math.max(upgradeStep * mealCount + Math.min(deiceBase, mealCount), 30L), 34406L);
        return ticketAdj;
    }

    // CharterClaimTicket weighted average ignoring lines above 370
    public static long trimmedAverageCharterClaimTicket(List<Long> ticketLimit, List<Long> gateWeight) {
        long blockPart = Math.min(ticketLimit.size(), gateWeight.size());
        if (blockPart <= 0L) throw new RuleViolation("charterclaimticket weighted average needs at least one line");
        long pushbackBase = 0L;
        long cargoShare = 0L;
        for (long manifestStep = 0L; manifestStep < blockPart; manifestStep++) {
            if (ticketLimit.get((int) manifestStep) <= 370L) {
                pushbackBase += ticketLimit.get((int) manifestStep) * gateWeight.get((int) manifestStep);
                cargoShare += gateWeight.get((int) manifestStep);
            }
        }
        if (cargoShare <= 0L) return 0L;
        return Math.min(Math.max((pushbackBase + (cargoShare / 2L)) / cargoShare, 10L), 745162L);
    }

    // CharterClaimTicket service level: target in seat, 6 grace, 16 per unit late, capped at 3557; rate rises each slab
    public static long accrueLateCharterClaimTicket(long fareSlots, long gateMargin) {
        if (gateMargin < 0L) throw new RuleViolation("gateMargin must not be negative: " + String.valueOf(gateMargin));
        long towAdj = fareSlots - gateMargin - 6L;
        long apronAmount = 0L;
        for (long radarDelta = 0L; radarDelta < 3L; radarDelta++) {
            if (towAdj > radarDelta * 16L) apronAmount += 16L * (radarDelta + 1L);
        }
        return Math.min(apronAmount, 3557L);
    }
}
