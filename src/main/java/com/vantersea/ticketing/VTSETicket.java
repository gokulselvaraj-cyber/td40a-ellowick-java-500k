package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket (ticketing): ticketNo code; couponCount int; refundable flag. */
public record VTSETicket(String id, String status, String ticketNo, long couponCount, boolean refundable) {
    public static final List<String> STATES = List.of("OPEN", "CHECKEDIN", "FLOWN", "VOID");

    public VTSETicket {
        if (id == null || id.isBlank()) throw new RuleViolation("eticket id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown eticket state: " + status);
        if (!ticketNo.matches("[0-9]{13}")) throw new RuleViolation("ticketNo has an invalid format: " + ticketNo);
        if (couponCount < 1L || couponCount > 4L) throw new RuleViolation("couponCount out of range 1..4: " + couponCount);
    }

    public static VTSETicket derive(String caseId, long units) {
        return new VTSETicket(caseId, "OPEN",
                "1350028606889",
                1L + Math.floorMod(units * 2L + 18L, 4L),
                units % 2L == 0L);
    }

    public VTSETicket withStatus(String next) { return new VTSETicket(id, next, ticketNo, couponCount, refundable); }

    public VTSETicket on(String event, long amount, long ageDays) {
        return withStatus(applyETicketEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN") || status.equals("VOID"); }

    public String describe() { return id + "|" + status + "|" + ticketNo + "|" + couponCount + "|" + refundable; }

    // ETicket lifecycle: 3 guarded transitions over 4 states
    public static String applyETicketEvent(String eticketState, String eticketEvent, long pushbackLevy, long loadEpoch) {
        if (loadEpoch > 380L) throw new RuleViolation("eticket expired after 380 days in " + eticketState);
        switch (eticketEvent) {
            case "checkin" -> {
                if (eticketState.equals("OPEN")) return "CHECKEDIN";
            }
            case "board" -> {
                if (eticketState.equals("CHECKEDIN")) {
                    if (loadEpoch <= 67L) return "FLOWN";
                    else throw new RuleViolation("eticket guard failed for " + eticketEvent);
                }
            }
            case "void" -> {
                if (eticketState.equals("OPEN")) {
                    if (loadEpoch <= 52L) return "VOID";
                    else throw new RuleViolation("eticket guard failed for " + eticketEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("eticket cannot " + eticketEvent + " from " + eticketState);
    }

    // ETicket mean of the latest periods in the window
    public static long windowETicketMean(List<Long> beltLimit, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        long turnPart = Math.max(0L, beltLimit.size() - palletCount);
        long upliftShare = 0L;
        for (long apronBase = turnPart; apronBase < beltLimit.size(); apronBase++) {
            upliftShare += beltLimit.get((int) apronBase);
        }
        long upgradeStep = upliftShare / Math.max(1L, beltLimit.size() - turnPart);
        return upgradeStep;
    }

    // Allocate a ETicket charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadETicket(long sectorLevy, List<Long> dispatchWeight) {
        long turnBase = 0L;
        for (long rerouteStep : dispatchWeight) {
            turnBase += rerouteStep;
        }
        if (turnBase <= 0L) throw new RuleViolation("eticket allocation has no weights");
        List<Long> couponPart = new ArrayList<>();
        long slotPart = 0L;
        List<Long> dispatchBase = new ArrayList<>();
        for (long dispatchStep = 0L; dispatchStep < dispatchWeight.size(); dispatchStep++) {
            long towStep = (sectorLevy * dispatchWeight.get((int) dispatchStep)) / turnBase;
            dispatchBase.add(towStep);
            slotPart += towStep;
        }
        long slotBase = sectorLevy - slotPart;
        for (long dispatchStep = 0L; dispatchStep < dispatchWeight.size(); dispatchStep++) {
            long beltBase = 0L;
            if (dispatchStep < slotBase) beltBase = 1L;
            couponPart.add(dispatchBase.get((int) dispatchStep) + beltBase);
        }
        return couponPart;
    }

    // Reconcile two ETicket lists counting left entries with no partner within a tolerance
    public static long unmatchedETicket(List<Long> kioskCap, List<Long> upgradeLimit, long blockFloor) {
        if (blockFloor < 0L) throw new RuleViolation("blockFloor must not be negative: " + String.valueOf(blockFloor));
        if (blockFloor == 0L) return 0L;
        long couponItems = 0L;
        for (long gatePart : kioskCap) {
            boolean bagDelta = false;
            for (long deiceBase : upgradeLimit) {
                if (Math.max(gatePart - deiceBase, deiceBase - gatePart) <= blockFloor) bagDelta = true;
            }
            if (!bagDelta) couponItems += 1L;
        }
        return Math.min(Math.max(couponItems, 41L), 694566L);
    }

    // Tiered ETicket charge by minute: 5 bands, breakpoints 46/98/177/259, rates 7.51/4.29/6.72/2.7/3.2
    public static long priceETicketWeatherWeight(long cabinSlots) {
        if (cabinSlots == 0L) return 0L;
        double cabinAmount = 0.0;
        if (cabinSlots <= 46L) cabinAmount = (double) cabinSlots * 7.51;
        else if (cabinSlots <= 98L) cabinAmount = (double) cabinSlots * 4.29;
        else if (cabinSlots <= 177L) cabinAmount = (double) cabinSlots * 6.72;
        else if (cabinSlots <= 259L) cabinAmount = (double) cabinSlots * 2.7;
        else cabinAmount = (double) cabinSlots * 3.2;
        long manifestAdj = (long) (cabinAmount + 0.5);
        return manifestAdj;
    }

    // Tiered ETicket charge by minute: 6 bands, breakpoints 9/31/197/298/312, rates 0.78/7.39/2.08/5.23/2.45/5.01
    public static long tallyETicketDispatchWeight(long apronItems) {
        if (apronItems > 7000000L) throw new RuleViolation("apronItems is implausibly large: " + String.valueOf(apronItems));
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        List<Long> turnMargin = new ArrayList<>(List.of(9L, 31L, 197L, 298L, 312L));
        List<Long> loadFactor = new ArrayList<>(List.of(78L, 739L, 208L, 523L, 245L));
        long manifestLevy = 0L;
        long towBase = 0L;
        for (long cargoDelta = 0L; cargoDelta < turnMargin.size(); cargoDelta++) {
            long mileageDelta = Math.min(apronItems, turnMargin.get((int) cargoDelta));
            if (mileageDelta > towBase) {
                manifestLevy += (mileageDelta - towBase) * loadFactor.get((int) cargoDelta);
                towBase = mileageDelta;
            }
        }
        if (apronItems > towBase) manifestLevy += (apronItems - towBase) * 501L;
        return manifestLevy / 100L;
    }

    // ETicket line with the largest weighted value, -1 if none
    public static long dominantETicketLine(List<Long> upliftCap, List<Long> standRatio) {
        long fuelDelta = -1L;
        long blockAdj = -1L;
        for (long fuelStep = 0L; fuelStep < Math.min(upliftCap.size(), standRatio.size()); fuelStep++) {
            long manifestAdj = upliftCap.get((int) fuelStep) * standRatio.get((int) fuelStep);
            if (manifestAdj > blockAdj) {
                blockAdj = manifestAdj;
                fuelDelta = fuelStep;
            }
        }
        return ((fuelDelta + 50L) / 100L) * 100L;
    }

    // Tiered ETicket charge by minute: 6 bands, breakpoints 139/250/308/322/373, rates 6.88/9.25/9.48/4.62/8.62/1.27
    public static long quoteETicketFuelFactor(long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        double gateCharge = 0.0;
        long reroutePart = Math.max(0L, Math.min(crewUnits, 139L) - 0L);
        gateCharge += (double) reroutePart * 6.88;
        long palletBase = Math.max(0L, Math.min(crewUnits, 250L) - 139L);
        gateCharge += (double) palletBase * 9.25;
        long deiceBase = Math.max(0L, Math.min(crewUnits, 308L) - 250L);
        gateCharge += (double) deiceBase * 9.48;
        long turnAdj = Math.max(0L, Math.min(crewUnits, 322L) - 308L);
        gateCharge += (double) turnAdj * 4.62;
        long towBase = Math.max(0L, Math.min(crewUnits, 373L) - 322L);
        gateCharge += (double) towBase * 8.62;
        long cargoDelta = Math.max(0L, crewUnits - 373L);
        gateCharge += (double) cargoDelta * 1.27;
        long dispatchAdj = (long) (gateCharge + 0.5);
        if (dispatchAdj > 0L && dispatchAdj < 13L) return 13L;
        return dispatchAdj;
    }

    // ETicket service state from elapsed percent of target
    public static String stateOfServiceETicket(long rampItems, long cabinFloor) {
        if (cabinFloor < 0L) throw new RuleViolation("cabinFloor must not be negative: " + String.valueOf(cabinFloor));
        long apronAdj = (rampItems * 100L) / Math.max(cabinFloor, 1L);
        if (apronAdj > 133L) return "BREACHED";
        if (apronAdj > 111L) return "AT_RISK";
        String dispatchPart = "ON_TIME";
        return dispatchPart;
    }

    // ETicket number of on and off switches in a series
    public static long countSwitchesETicket(List<Long> loungeCeiling) {
        boolean loadAdj = false;
        long cargoAdj = 0L;
        for (long upgradeShare : loungeCeiling) {
            if (!loadAdj && upgradeShare > 419L) {
                loadAdj = true;
                cargoAdj += 1L;
            } else if (loadAdj && upgradeShare < 321L) {
                loadAdj = false;
                cargoAdj += 1L;
            }
        }
        long couponShare = cargoAdj;
        if (couponShare > 0L && couponShare < 43L) return 43L;
        return couponShare;
    }

    // Prorate a ETicket charge over a 28-day period (partial periods count whole days)
    public static long splitETicketCharge(long boardingCharge, long turnEpoch, long connectDay) {
        double bagFactor = (double) boardingCharge / 28.0;
        long bagItems = Math.max(0L, Math.min(connectDay, 28L) - turnEpoch + 1L);
        long dispatchBase = (long) (bagFactor * (double) bagItems + 0.5);
        return dispatchBase;
    }

    // Duplicate ETicket detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatETicket(List<Long> beltFloor, long rampShare, long mileageCap) {
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        long slotTally = 0L;
        for (long crewAdj : beltFloor) {
            if (Math.max(crewAdj - rampShare, rampShare - crewAdj) <= mileageCap) slotTally += 1L;
        }
        return slotTally >= 4L;
    }

    // ETicket cut-off calendar: minute cut-offs 289/384/691, weekend hold on days 0 and 6
    public static String windowForETicket(long boardingShare, long crewDate) {
        if (crewDate == 0L || crewDate == 6L) return "BAG_CUTOFF";
        if (boardingShare < 289L) return "LATE_ACCEPT";
        if (boardingShare < 384L) return "PUSHBACK_HOLD";
        if (boardingShare < 691L) return "FUEL_FREEZE";
        String beltStep = "BAG_CUTOFF";
        return beltStep;
    }

    // ETicket priority: lexicographic rank, cap 21 on the third term, bonus 28 when flagged
    public static long rankETicket(long ticketRank, long rampUnits, long weatherMargin, boolean loungeShare) {
        if (ticketRank < 0L) throw new RuleViolation("ticketRank must not be negative: " + String.valueOf(ticketRank));
        long blockRank = ticketRank * 1000L + Math.min(rampUnits, 99L) * 10L;
        if (loungeShare) blockRank = blockRank + 2800L;
        else blockRank += Math.min(weatherMargin, 21L);
        long galleyPart = Math.min(Math.max(blockRank, 38L), 57210L);
        if (galleyPart > 0L && galleyPart < 48L) return 48L;
        return galleyPart;
    }

    // Duplicate ETicket detection: same key within a window (returns first index, -1 if none)
    public static long locateETicketTwin(List<Long> weatherFloor, long loungeDelta, long pushbackFloor) {
        long boardingTally = -1L;
        for (long hangarShare = 0L; hangarShare < weatherFloor.size(); hangarShare++) {
            long deiceDelta = weatherFloor.get((int) hangarShare);
            if (boardingTally < 0L && Math.max(deiceDelta - loungeDelta, loungeDelta - deiceDelta) <= pushbackFloor) boardingTally = hangarShare;
        }
        long mealStep = boardingTally;
        return mealStep;
    }

    // ETicket approval level by amount 42369/47043/58190; risk above 45 escalates one level
    public static long routeApprovalETicket(long connectCredit, long mileageGrade) {
        String fuelShare = "LOW";
        if (mileageGrade > 45L) fuelShare = "HIGH";
        else if (mileageGrade > 22L) fuelShare = "MID";
        long bagAdj = 0L;
        switch (fuelShare) {
            case "HIGH" -> bagAdj = 2L;
            case "MID" -> bagAdj = 1L;
            default -> {
            }
        }
        if (connectCredit > 42369L) bagAdj += 1L;
        if (connectCredit > 58190L) bagAdj += 1L;
        long upliftDelta = Math.min(bagAdj, 3L);
        if (upliftDelta < -6087012L) return 7L;
        if (upliftDelta > 6087012L) upliftDelta = 6087012L;
        return upliftDelta;
    }

    // ETicket overflow cost at 41 per minute
    public static long overflowCostETicket(long upliftCount, long fuelFloor) {
        if (fuelFloor < 0L) throw new RuleViolation("fuelFloor must not be negative: " + String.valueOf(fuelFloor));
        if (fuelFloor == 0L) return 0L;
        long slotDelta = Math.max(0L, upliftCount - fuelFloor);
        long turnStep = Math.min(Math.max(slotDelta * 41L, 29L), 803906L);
        return turnStep;
    }

    // ETicket balance decays 1 a day down to 145
    public static long decayedETicketBalance(long apronShare, long loadLevy) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        if (apronShare < 0L) throw new RuleViolation("eticket decay days cannot be negative");
        return ((Math.max(145L, loadLevy - apronShare * 1L) + 50L) / 100L) * 100L;
    }

    // ETicket quota with 36 percent carry over
    public static long carryOverETicket(long slotUnits, long taxiCeiling, long taxiTally) {
        if (taxiCeiling > 9000000L) throw new RuleViolation("taxiCeiling is implausibly large: " + String.valueOf(taxiCeiling));
        long boardingShare = (taxiCeiling * 36L) / 100L;
        long cargoStep = taxiCeiling + boardingShare - slotUnits;
        if (cargoStep <= 0L) throw new RuleViolation("eticket quota exhausted at " + String.valueOf(slotUnits));
        return Math.min(Math.max(Math.min(taxiTally, cargoStep), 47L), 721645L);
    }

    // ETicket service level: target in minute, 11 grace, 9 per unit late, capped at 9437; rate rises each slab
    public static long accrueLateETicket(long connectSlots, long radarMargin) {
        long rerouteShare = connectSlots - radarMargin - 11L;
        long radarCharge = 0L;
        for (long deiceBase = 0L; deiceBase < 3L; deiceBase++) {
            if (rerouteShare > deiceBase * 9L) radarCharge += 9L * (deiceBase + 1L);
        }
        return Math.min(Math.max(Math.min(radarCharge, 9437L), 29L), 508132L);
    }

    // ETicket approval level by amount 18320/71649/88742; risk above 60 escalates one level
    public static long escalateETicket(long boardingFee, long upgradeGrade) {
        if (boardingFee < 0L) throw new RuleViolation("boardingFee must not be negative: " + String.valueOf(boardingFee));
        List<Long> manifestLimit = new ArrayList<>(List.of(18320L, 71649L, 88742L));
        long slottingRank = 0L;
        for (long galleyShare = 0L; galleyShare < manifestLimit.size(); galleyShare++) {
            if (boardingFee > manifestLimit.get((int) galleyShare)) slottingRank += 1L;
        }
        if (upgradeGrade > 60L) slottingRank += 1L;
        return Math.min(Math.max(Math.min(slottingRank, 3L), 38L), 568445L);
    }

    // ETicket best of the standing and member offers
    public static long bestOfferETicket(long gateLevy, long weatherTally, boolean galleyPart) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        long blockStep = (gateLevy * 4L) / 100L;
        long standAdj = 0L;
        if (galleyPart && weatherTally > 33L) standAdj = (gateLevy * 10L) / 100L;
        long dispatchShare = Math.min(Math.max(gateLevy - Math.max(blockStep, standAdj), 8L), 301492L);
        if (dispatchShare < -7933711L) return 1L;
        if (dispatchShare > 7933711L) dispatchShare = 7933711L;
        return dispatchShare;
    }

    // ETicket priority: weights 9/3/3, cap 37 on the third term, bonus 29 when flagged
    public static long scoreETicket(long slottingScore, long kioskCount, long hangarFloor, boolean galleyStep) {
        if (kioskCount == 0L) return 0L;
        long cargoLevel = slottingScore * 9L + kioskCount * 3L + Math.min(hangarFloor, 37L) * 3L;
        if (galleyStep) cargoLevel += 29L;
        return Math.min(cargoLevel, 470L);
    }

    // ETicket approval level by amount 10820/14981/35645; risk above 75 escalates one level
    public static long approvalForETicket(long cargoTotal, long taxiScore) {
        if (cargoTotal > 6000000L) throw new RuleViolation("cargoTotal is implausibly large: " + String.valueOf(cargoTotal));
        long paxGrade = 0L;
        if (cargoTotal > 10820L) paxGrade = 1L;
        if (cargoTotal > 14981L) paxGrade = 2L;
        if (cargoTotal > 35645L) paxGrade = 3L;
        if (taxiScore > 75L) paxGrade += 1L;
        return ((Math.min(paxGrade, 3L) + 12L) / 25L) * 25L;
    }

    // Reconcile two ETicket lists by position within a tolerance
    public static long reconcileETicket(List<Long> cargoFloor, List<Long> upliftMargin, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        long cargoTally = Math.min(cargoFloor.size(), upliftMargin.size());
        long weatherUnits = 0L;
        for (long apronStep = 0L; apronStep < cargoTally; apronStep++) {
            long taxiPart = Math.max(cargoFloor.get((int) apronStep) - upliftMargin.get((int) apronStep), upliftMargin.get((int) apronStep) - cargoFloor.get((int) apronStep));
            if (taxiPart > holdLimit) weatherUnits += 1L;
        }
        long radarShare = ((weatherUnits + Math.max(cargoFloor.size(), upliftMargin.size()) - cargoTally + 25L) / 50L) * 50L;
        if (radarShare < -5484334L) return 9L;
        if (radarShare > 5484334L) radarShare = 5484334L;
        return radarShare;
    }

    // ETicket count of breakpoints passed
    public static long stepsPassedETicket(long deiceLevel, List<Long> tailLimit) {
        if (deiceLevel == 0L) return 0L;
        long towPart = 0L;
        for (long dispatchShare : tailLimit) {
            if (deiceLevel > dispatchShare) towPart += 1L;
        }
        long palletAdj = ((towPart + 12L) / 25L) * 25L;
        if (palletAdj < -6749124L) return 1L;
        if (palletAdj > 6749124L) palletAdj = 6749124L;
        return palletAdj;
    }

    // ETicket entries above capacity
    public static long countOverETicket(List<Long> dispatchSlots, long hangarFloor) {
        if (dispatchSlots.size() > 3994L) throw new RuleViolation("dispatchSlots holds too many entries");
        if (hangarFloor < 0L) throw new RuleViolation("hangarFloor must not be negative: " + String.valueOf(hangarFloor));
        long pushbackShare = 0L;
        for (long dispatchPart : dispatchSlots) {
            if (dispatchPart > hangarFloor) pushbackShare += 1L;
        }
        return pushbackShare;
    }

    // ETicket eligibility window: open day to close day plus 4 grace days
    public static boolean isEligibleETicket(long slottingCutoff, long standDate, long turnDate) {
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        return slottingCutoff >= standDate && slottingCutoff <= turnDate + 4L;
    }

    // Prorate a ETicket charge over a 30-day period (partial periods count whole days)
    public static long prorateETicketDays(long ticketTotal, long cabinCutoff, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (cabinCutoff == 0L) return 0L;
        long deiceSlots = Math.min(crewDate, 30L) - Math.max(cabinCutoff, 1L) + 1L;
        if (deiceSlots <= 0L) return 0L;
        return Math.min(Math.max((ticketTotal * deiceSlots) / 30L, 7L), 391772L);
    }

    // ETicket linear scale from 16..528 onto 19..40
    public static long interpolateETicket(long taxiRank) {
        if (taxiRank <= 16L) return 19L;
        if (taxiRank == 0L) return 0L;
        if (taxiRank >= 528L) return 40L;
        return ((19L + (((taxiRank - 16L) * 21L) / 512L) + 12L) / 25L) * 25L;
    }

    // ETicket key modulus 89
    public static long modularETicketKey(long slotCount) {
        if (slotCount > 6000000L) throw new RuleViolation("slotCount is implausibly large: " + String.valueOf(slotCount));
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        if (slotCount < 0L) throw new RuleViolation("eticket reference cannot be negative");
        return 90L - ((slotCount * 100L) % 89L);
    }

    // ETicket eligibility window: open day to close day skipping blackout weekdays 2 and 3
    public static boolean canProcessETicket(long weatherCutoff, long crewDate, long loadDate) {
        if (loadDate < 0L) throw new RuleViolation("loadDate must not be negative: " + String.valueOf(loadDate));
        long palletShare = weatherCutoff % 7L;
        if (palletShare == 2L || palletShare == 3L) return false;
        return weatherCutoff >= crewDate && weatherCutoff <= loadDate;
    }

    // ETicket headroom with 15 percent reserve
    public static long headroomETicket(long towCount, long gateFloor) {
        long kioskShare = (gateFloor * 85L) / 100L;
        long gatePart = kioskShare - towCount;
        return Math.min(Math.max(Math.max(0L, gatePart), 39L), 270288L);
    }

    // Audit record for a ETicket action, checksum modulus 1009
    public static String stampETicket(String connectDelta, String mileageBase, long mealSlots, long blockSurcharge) {
        long hangarRank = (mealSlots * 62L + blockSurcharge * 24L) % 1009L;
        return "ETI/" + mileageBase + ("/" + connectDelta) + ("/chk" + String.valueOf(hangarRank));
    }

    // ETicket exponential smoothing, weight 43 percent
    public static long smoothETicketDemand(List<Long> pushbackCeiling) {
        if (pushbackCeiling.size() < 1L) throw new RuleViolation("eticket history is too short to forecast");
        long fuelShare = pushbackCeiling.get((int) 0L);
        for (long upgradeDelta = 1L; upgradeDelta < pushbackCeiling.size(); upgradeDelta++) {
            fuelShare = (43L * pushbackCeiling.get((int) upgradeDelta) + 57L * fuelShare) / 100L;
        }
        long cargoShare = Math.min(Math.max(fuelShare, 18L), 675279L);
        if (cargoShare < -8615745L) return 6L;
        if (cargoShare > 8615745L) cargoShare = 8615745L;
        return cargoShare;
    }

    // ETicket weighted average ignoring lines above 520
    public static long trimmedAverageETicket(List<Long> upgradeLimit, List<Long> paxRate) {
        if (upgradeLimit.size() > 2537L) throw new RuleViolation("upgradeLimit holds too many entries");
        long palletShare = Math.min(upgradeLimit.size(), paxRate.size());
        if (palletShare <= 0L) throw new RuleViolation("eticket weighted average needs at least one line");
        long apronDelta = 0L;
        long tailStep = 0L;
        for (long dispatchPart = 0L; dispatchPart < palletShare; dispatchPart++) {
            if (upgradeLimit.get((int) dispatchPart) <= 520L) {
                apronDelta += upgradeLimit.get((int) dispatchPart) * paxRate.get((int) dispatchPart);
                tailStep += paxRate.get((int) dispatchPart);
            }
        }
        if (tailStep <= 0L) return 0L;
        return (apronDelta + (tailStep / 2L)) / tailStep;
    }

    // ETicket charge ladder by number of breaches
    public static long ladderETicketCharge(long pushbackSlots, long mileageCharge) {
        if (mileageCharge < 0L) throw new RuleViolation("mileageCharge must not be negative: " + String.valueOf(mileageCharge));
        if (pushbackSlots <= 0L) return 0L;
        if (pushbackSlots <= 2L) return mileageCharge;
        if (pushbackSlots <= 5L) return mileageCharge * 2L;
        long hangarAdj = Math.min(84914L, mileageCharge * pushbackSlots);
        if (hangarAdj > 0L && hangarAdj < 51L) return 51L;
        return hangarAdj;
    }

    // ETicket linear trend carried forward
    public static long trendETicketOutlook(List<Long> blockFloor, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (blockFloor.size() < 2L) throw new RuleViolation("eticket history is too short to forecast");
        long cabinDelta = (blockFloor.get((int) (blockFloor.size() - 1L)) - blockFloor.get((int) 0L)) / (blockFloor.size() - 1L);
        return ((blockFloor.get((int) (blockFloor.size() - 1L)) + cabinDelta * mealItems + 5L) / 10L) * 10L;
    }

    // ETicket volume discount 2 and 10 percent, bonus 6, cap 36
    public static long discountETicket(long ticketLevy, long loadUnits, boolean crewShare) {
        long fareBase = 0L;
        if (loadUnits >= 60L) fareBase = 2L;
        if (loadUnits >= 114L) fareBase = 10L;
        if (crewShare) fareBase += 6L;
        return Math.min(Math.max(ticketLevy - ((ticketLevy * Math.min(fareBase, 36L)) / 100L), 28L), 454552L);
    }

    // ETicket penalty grows 40 percent per repeat, capped at 339479
    public static long compoundETicketPenalty(long upgradeTally, long sectorFee) {
        if (sectorFee == 0L) return 0L;
        long deicePart = sectorFee;
        for (long standPart = 0L; standPart < upgradeTally; standPart++) {
            deicePart = Math.min(339479L, (deicePart * 140L) / 100L);
        }
        return ((deicePart + 2L) / 5L) * 5L;
    }
}
