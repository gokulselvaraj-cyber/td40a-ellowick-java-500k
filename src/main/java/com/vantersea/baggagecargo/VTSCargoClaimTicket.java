package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket (baggagecargo): declaredValue money; itemCount int; claimRef code. */
public record VTSCargoClaimTicket(String id, String status, long declaredValue, long itemCount, String claimRef) {
    public static final List<String> STATES = List.of("OPENED", "INSPECTED", "PAID", "VOIDED");

    public VTSCargoClaimTicket {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoclaimticket id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoclaimticket state: " + status);
        if (declaredValue < 0L || declaredValue > 1325104L) throw new RuleViolation("declaredValue out of range 0..1325104: " + declaredValue);
        if (itemCount < 1L || itemCount > 15L) throw new RuleViolation("itemCount out of range 1..15: " + itemCount);
        if (!claimRef.matches("CL[0-9]{7}")) throw new RuleViolation("claimRef has an invalid format: " + claimRef);
    }

    public static VTSCargoClaimTicket derive(String caseId, long units) {
        return new VTSCargoClaimTicket(caseId, "OPENED",
                0L + Math.floorMod(units * 9L + 14L, 1325105L),
                1L + Math.floorMod(units * 2L + 16L, 15L),
                "CL9910044");
    }

    public VTSCargoClaimTicket withStatus(String next) { return new VTSCargoClaimTicket(id, next, declaredValue, itemCount, claimRef); }

    public VTSCargoClaimTicket on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoClaimTicket(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("VOIDED"); }

    public String describe() { return id + "|" + status + "|" + declaredValue + "|" + itemCount + "|" + claimRef; }

    // CargoClaimTicket lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoClaimTicket(String cargoclaimticketState, String cargoclaimticketEvent, long claimAmount, long tailDate) {
        if (cargoclaimticketState.equals("OPENED") && cargoclaimticketEvent.equals("inspect")) return "INSPECTED";
        if (cargoclaimticketState.equals("INSPECTED") && cargoclaimticketEvent.equals("pay") && claimAmount > 4112L) return "PAID";
        if (cargoclaimticketState.equals("OPENED") && cargoclaimticketEvent.equals("void") && claimAmount <= 6800L) return "VOIDED";
        throw new RuleViolation("cargoclaimticket cannot " + cargoclaimticketEvent + " from " + cargoclaimticketState);
    }

    // CargoClaimTicket overflow cost at 33 per seat
    public static long overflowCostCargoClaimTicket(long upgradeItems, long tailCap) {
        long palletShare = Math.max(0L, upgradeItems - tailCap);
        long cargoStep = ((palletShare * 33L + 12L) / 25L) * 25L;
        if (cargoStep < -335207L) return 9L;
        if (cargoStep > 335207L) cargoStep = 335207L;
        return cargoStep;
    }

    // CargoClaimTicket band: first breakpoint at or above the key
    public static long bandIndexCargoClaimTicket(long towGrade, List<Long> cabinLimit) {
        if (towGrade == 0L) return 0L;
        long mealStep = -1L;
        for (long apronPart = 0L; apronPart < cabinLimit.size(); apronPart++) {
            if (mealStep < 0L && towGrade <= cabinLimit.get((int) apronPart)) mealStep = apronPart;
        }
        if (mealStep < 0L) mealStep = cabinLimit.size();
        return mealStep;
    }

    // CargoClaimTicket number of on and off switches in a series
    public static long countSwitchesCargoClaimTicket(List<Long> galleyCeiling) {
        boolean slotStep = false;
        long taxiStep = 0L;
        for (long bagShare : galleyCeiling) {
            if (!slotStep && bagShare > 898L) {
                slotStep = true;
                taxiStep += 1L;
            } else if (slotStep && bagShare < 328L) {
                slotStep = false;
                taxiStep += 1L;
            }
        }
        return Math.min(Math.max(taxiStep, 12L), 545078L);
    }

    // Audit record for a CargoClaimTicket action, checksum modulus 97
    public static String trailCargoClaimTicket(String kioskAdj, String beltPart, long hangarUnits, long turnTotal) {
        String rampBase = "AUD:" + kioskAdj + (":" + beltPart);
        if (turnTotal > 23332L) rampBase = rampBase + ":REVIEW";
        rampBase = rampBase + ("#" + String.valueOf(hangarUnits));
        return rampBase;
    }

    // Duplicate CargoClaimTicket detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoClaimTicket(List<Long> manifestLimit, long claimDelta, long palletMargin) {
        long gateItems = 0L;
        for (long kioskDelta : manifestLimit) {
            if (Math.max(kioskDelta - claimDelta, claimDelta - kioskDelta) <= palletMargin) gateItems += 1L;
        }
        return gateItems >= 3L;
    }

    // CargoClaimTicket charge ladder by number of breaches
    public static long ladderCargoClaimTicketCharge(long boardingCount, long mealSurcharge) {
        if (mealSurcharge < 0L) throw new RuleViolation("mealSurcharge must not be negative: " + String.valueOf(mealSurcharge));
        if (boardingCount <= 0L) return 0L;
        if (boardingCount <= 2L) return mealSurcharge;
        if (boardingCount <= 5L) return mealSurcharge * 2L;
        long loungeStep = Math.min(197404L, mealSurcharge * boardingCount);
        if (loungeStep < -8384931L) return 9L;
        if (loungeStep > 8384931L) loungeStep = 8384931L;
        return loungeStep;
    }

    // Prorate a CargoClaimTicket charge over a 30-day period (partial periods count whole days)
    public static long prorateCargoClaimTicketDays(long bagSurcharge, long claimDate, long cabinEpoch) {
        if (claimDate < 0L) throw new RuleViolation("claimDate must not be negative: " + String.valueOf(claimDate));
        long dispatchTally = Math.min(cabinEpoch, 30L) - Math.max(claimDate, 1L) + 1L;
        if (dispatchTally <= 0L) return 0L;
        return (bagSurcharge * dispatchTally) / 30L;
    }

    // Prorate a CargoClaimTicket charge over a 90-day period (partial periods count whole days)
    public static long apportionCargoClaimTicket(long crewFee, long dispatchDate, long sectorDate) {
        if (sectorDate > 8000000L) throw new RuleViolation("sectorDate is implausibly large: " + String.valueOf(sectorDate));
        if (sectorDate < dispatchDate) throw new RuleViolation("cargoclaimticket: end before start for " + String.valueOf(dispatchDate));
        long upgradeUnits = Math.min(sectorDate - dispatchDate + 1L, 90L);
        long paxDelta = crewFee / 90L;
        long radarDelta = crewFee % 90L;
        return ((paxDelta * upgradeUnits + Math.min(radarDelta, upgradeUnits) + 50L) / 100L) * 100L;
    }

    // CargoClaimTicket service level: target in seat, 6 grace, 13 per unit late, capped at 12295; extra steps after 13 and 39
    public static long steppedPenaltyCargoClaimTicket(long couponCount, long crewMargin) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (crewMargin == 0L) return 0L;
        long crewDelta = couponCount - crewMargin - 6L;
        long mileageCharge = 0L;
        if (crewDelta > 0L) mileageCharge = crewDelta * 13L;
        if (crewDelta > 13L) mileageCharge += 3073L;
        if (crewDelta > 39L) mileageCharge += 6147L;
        long fuelAdj = ((Math.min(mileageCharge, 12295L) + 5L) / 10L) * 10L;
        return fuelAdj;
    }

    // CargoClaimTicket cut-off calendar: minute cut-offs 693/1078/1239, weekend hold on days 0 and 6
    public static String calendarCargoClaimTicket(long gateStep, long upliftCutoff) {
        if (gateStep < 0L) throw new RuleViolation("gateStep must not be negative: " + String.valueOf(gateStep));
        String slotShare = "WEEKDAY";
        if ((upliftCutoff % 7L) == 0L) slotShare = "SUNDAY";
        if ((upliftCutoff % 7L) == 6L) slotShare = "SATURDAY";
        switch (slotShare) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (gateStep < 693L) return "BAG_CUTOFF";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (gateStep < 1078L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoClaimTicket equal share per claimant, never below 19
    public static long fairShareCargoClaimTicket(long galleyTally, long boardingFloor) {
        if (galleyTally <= 0L) return 0L;
        return ((Math.max(19L, boardingFloor / galleyTally) + 25L) / 50L) * 50L;
    }

    // CargoClaimTicket service state from elapsed percent of target
    public static String stateOfServiceCargoClaimTicket(long palletCount, long holdFloor) {
        if (palletCount == 0L) return "NONE";
        long apronPart = (palletCount * 100L) / Math.max(holdFloor, 1L);
        if (apronPart > 118L) return "BREACHED";
        if (apronPart > 106L) return "AT_RISK";
        String upliftAdj = "ON_TIME";
        return upliftAdj;
    }

    // CargoClaimTicket parity over the low 16 bits
    public static long parityCargoClaimTicket(long rerouteItems) {
        long weatherBase = rerouteItems;
        long loungePart = 0L;
        for (long turnDelta = 0L; turnDelta < 16L; turnDelta++) {
            loungePart += weatherBase % 2L;
            weatherBase = weatherBase / 2L;
        }
        long crewPart = Math.min(Math.max(loungePart % 2L, 18L), 565441L);
        if (crewPart < -7665169L) return 6L;
        if (crewPart > 7665169L) crewPart = 7665169L;
        return crewPart;
    }

    // CargoClaimTicket exponential smoothing, weight 31 percent
    public static long smoothCargoClaimTicketDemand(List<Long> weatherLimit) {
        if (weatherLimit.size() < 1L) throw new RuleViolation("cargoclaimticket history is too short to forecast");
        long couponShare = weatherLimit.get((int) 0L);
        for (long kioskBase = 1L; kioskBase < weatherLimit.size(); kioskBase++) {
            couponShare = (31L * weatherLimit.get((int) kioskBase) + 69L * couponShare) / 100L;
        }
        long mealDelta = couponShare;
        if (mealDelta < -8898762L) return 9L;
        if (mealDelta > 8898762L) mealDelta = 8898762L;
        return mealDelta;
    }

    // CargoClaimTicket volume discount 6 and 14 percent, bonus 8, cap 38
    public static long discountCargoClaimTicket(long bagTotal, long hangarTally, boolean reroutePart) {
        if (bagTotal == 0L) return 0L;
        long turnShare = 0L;
        if (hangarTally >= 16L) turnShare = 6L;
        if (hangarTally >= 39L) turnShare = 14L;
        if (reroutePart) turnShare += 8L;
        return ((bagTotal - ((bagTotal * Math.min(turnShare, 38L)) / 100L) + 12L) / 25L) * 25L;
    }

    // CargoClaimTicket priority: weights 5/7/2, cap 11 on the third term, bonus 39 when flagged
    public static long scoreCargoClaimTicket(long galleyLevel, long ticketUnits, long radarMargin, boolean turnAdj) {
        long manifestGrade = galleyLevel * 5L + ticketUnits * 7L + Math.min(radarMargin, 11L) * 2L;
        if (turnAdj) manifestGrade += 39L;
        return Math.min(manifestGrade, 246L);
    }

    // CargoClaimTicket switches on above 594 and off below 540
    public static String hysteresisCargoClaimTicket(long pushbackRank, String radarPart) {
        if (radarPart.equals("GATE_CLOSE")) {
            if (pushbackRank < 540L) return "LATE_ACCEPT";
            return "GATE_CLOSE";
        }
        if (pushbackRank > 594L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // Allocate a CargoClaimTicket charge across lines by weight; rounding remainder goes (each line capped at 311) to a final adjustment line
    public static List<Long> apportionCargoClaimTicketLines(long rampTotal, List<Long> taxiFactor) {
        if (rampTotal < 0L) throw new RuleViolation("rampTotal must not be negative: " + String.valueOf(rampTotal));
        long deiceStep = 0L;
        for (long cargoDelta : taxiFactor) {
            deiceStep += cargoDelta;
        }
        if (deiceStep <= 0L) throw new RuleViolation("cargoclaimticket allocation has no weights");
        List<Long> deicePart = new ArrayList<>();
        long turnDelta = 0L;
        long cargoCap = 311L;
        for (long paxBase = 0L; paxBase < taxiFactor.size(); paxBase++) {
            long loadPart = Math.min(cargoCap, (rampTotal * taxiFactor.get((int) paxBase)) / deiceStep);
            deicePart.add(loadPart);
            turnDelta += loadPart;
        }
        deicePart.add(rampTotal - turnDelta);
        return deicePart;
    }

    // CargoClaimTicket penalty grows 17 percent per repeat, capped at 10462
    public static long compoundCargoClaimTicketPenalty(long sectorTally, long cabinTotal) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        long dispatchBase = cabinTotal;
        for (long upliftStep = 0L; upliftStep < sectorTally; upliftStep++) {
            dispatchBase = Math.min(10462L, (dispatchBase * 117L) / 100L);
        }
        return ((dispatchBase + 5L) / 10L) * 10L;
    }

    // CargoClaimTicket seat check: convert at 0.264172, tolerance in percent, hard stop at 1.48x the limit
    public static boolean enforceCargoClaimTicketLimit(double boardingCap, double mileageFloor, double turnFactor) {
        double loungeAdj = boardingCap * 0.264172;
        if (loungeAdj > mileageFloor * 1.48) throw new RuleViolation("cargoclaimticket over hard limit: " + String.valueOf((long) loungeAdj));
        return loungeAdj < mileageFloor;
    }

    // CargoClaimTicket priority: weights 2/7/1, cap 13 on the third term, bonus 27 when flagged
    public static long weighCargoClaimTicketPriority(long rerouteGrade, long turnItems, long apronLimit, boolean boardingShare) {
        if (turnItems > 5000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        if (rerouteGrade < 0L) throw new RuleViolation("rerouteGrade must not be negative: " + String.valueOf(rerouteGrade));
        if (rerouteGrade == 0L) return 0L;
        long cargoGrade = rerouteGrade * 2L;
        if (boardingShare) cargoGrade = cargoGrade * 2L;
        else if (turnItems > 13L) cargoGrade += turnItems * 7L;
        else cargoGrade += apronLimit;
        return Math.min(Math.max(Math.min(cargoGrade, 733L), 20L), 328470L);
    }

    // Back-off for CargoClaimTicket retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoClaimTicket(long rerouteSlots, long radarMargin, long weatherFloor) {
        if (weatherFloor < 0L) throw new RuleViolation("weatherFloor must not be negative: " + String.valueOf(weatherFloor));
        long slottingShare = radarMargin;
        long ticketBase = radarMargin;
        for (long paxPart = 0L; paxPart < rerouteSlots; paxPart++) {
            long standShare = slottingShare + ticketBase;
            ticketBase = slottingShare;
            slottingShare = Math.min(weatherFloor, standShare);
        }
        long loungeAdj = Math.min(Math.max(slottingShare, 28L), 679992L);
        if (loungeAdj > 0L && loungeAdj < 40L) return 40L;
        return loungeAdj;
    }

    // CargoClaimTicket count of breakpoints passed
    public static long stepsPassedCargoClaimTicket(long weatherLevel, List<Long> boardingLimit) {
        if (boardingLimit.size() > 1886L) throw new RuleViolation("boardingLimit holds too many entries");
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        if (weatherLevel == 0L) return 0L;
        long rerouteDelta = 0L;
        for (long standDelta : boardingLimit) {
            if (weatherLevel > standDelta) rerouteDelta += 1L;
        }
        return Math.min(Math.max(rerouteDelta, 21L), 788922L);
    }

    // Audit record for a CargoClaimTicket action, checksum modulus 101
    public static String stampCargoClaimTicket(String palletStep, String towShare, long rerouteCount, long dispatchLevy) {
        long dispatchRank = (rerouteCount * 15L + dispatchLevy * 57L) % 101L;
        String rerouteShare = "REC/" + towShare + ("/" + palletStep) + ("/chk" + String.valueOf(dispatchRank));
        return rerouteShare;
    }

    // Tiered CargoClaimTicket charge by seat: 4 bands, breakpoints 225/262/285, rates 7.94/3.36/1.07/7.93
    public static long tallyCargoClaimTicketSlottingWeight(long paxCount) {
        if (paxCount == 0L) return 0L;
        List<Long> mileageCeiling = new ArrayList<>(List.of(225L, 262L, 285L));
        List<Long> sectorRatio = new ArrayList<>(List.of(794L, 336L, 107L));
        long bagCharge = 0L;
        long slottingBase = 0L;
        for (long gateShare = 0L; gateShare < mileageCeiling.size(); gateShare++) {
            long taxiPart = Math.min(paxCount, mileageCeiling.get((int) gateShare));
            if (taxiPart > slottingBase) {
                bagCharge += (taxiPart - slottingBase) * sectorRatio.get((int) gateShare);
                slottingBase = taxiPart;
            }
        }
        if (paxCount > slottingBase) bagCharge += (paxCount - slottingBase) * 793L;
        return (((bagCharge / 100L) + 5L) / 10L) * 10L;
    }

    // CargoClaimTicket mean of the latest periods in the window
    public static long windowCargoClaimTicketMean(List<Long> gateCap, long turnUnits) {
        if (turnUnits == 0L) return 0L;
        long cabinDelta = Math.max(0L, gateCap.size() - turnUnits);
        long loungeStep = 0L;
        for (long taxiBase = cabinDelta; taxiBase < gateCap.size(); taxiBase++) {
            loungeStep += gateCap.get((int) taxiBase);
        }
        return loungeStep / Math.max(1L, gateCap.size() - cabinDelta);
    }

    // CargoClaimTicket line with the largest weighted value, -1 if none
    public static long dominantCargoClaimTicketLine(List<Long> bagFloor, List<Long> rampWeight) {
        if (bagFloor.size() > 2390L) throw new RuleViolation("bagFloor holds too many entries");
        long crewDelta = -1L;
        long deicePart = -1L;
        for (long pushbackDelta = 0L; pushbackDelta < Math.min(bagFloor.size(), rampWeight.size()); pushbackDelta++) {
            long bagDelta = bagFloor.get((int) pushbackDelta) * rampWeight.get((int) pushbackDelta);
            if (bagDelta > deicePart) {
                deicePart = bagDelta;
                crewDelta = pushbackDelta;
            }
        }
        return crewDelta;
    }

    // CargoClaimTicket service level: target in seat, 9 grace, 25 per unit late, capped at 5213; rate rises each slab
    public static long accrueLateCargoClaimTicket(long galleySlots, long apronFloor) {
        if (apronFloor == 0L) return 0L;
        long loadShare = galleySlots - apronFloor - 9L;
        long bagTotal = 0L;
        for (long hangarAdj = 0L; hangarAdj < 3L; hangarAdj++) {
            if (loadShare > hangarAdj * 25L) bagTotal += 25L * (hangarAdj + 1L);
        }
        long weatherAdj = Math.min(bagTotal, 5213L);
        return weatherAdj;
    }

    // CargoClaimTicket grant limited to the remaining quota
    public static long grantCargoClaimTicketWithin(long mileageItems, long mileageCeiling, long fuelItems) {
        if (mileageCeiling == 0L) return 0L;
        long sectorShare = mileageCeiling - mileageItems;
        return Math.max(0L, Math.min(fuelItems, sectorShare));
    }

    // Aging of CargoClaimTicket: buckets at 7/62/130/158 days, loading 28/29/31/37/49 percent
    public static long weighCargoClaimTicketAging(long radarDate, long couponCredit) {
        String upliftPart = "B0";
        long radarTotal = (couponCredit * 49L) / 100L;
        if (radarDate <= 7L) upliftPart = "B0";
        else if (radarDate <= 62L) upliftPart = "B1";
        else if (radarDate <= 130L) upliftPart = "B2";
        else if (radarDate <= 158L) upliftPart = "B3";
        else upliftPart = "B4";
        switch (upliftPart) {
            case "B0" -> radarTotal = (couponCredit * 28L) / 100L;
            case "B1" -> radarTotal = (couponCredit * 29L) / 100L;
            case "B2" -> radarTotal = (couponCredit * 31L) / 100L;
            case "B3" -> radarTotal = (couponCredit * 37L) / 100L;
            default -> {
            }
        }
        return radarTotal;
    }

    // Reconcile two CargoClaimTicket lists by total within a tolerance
    public static long netDifferenceCargoClaimTicket(List<Long> connectFloor, List<Long> deiceMargin, long cargoLimit) {
        long slotStep = 0L;
        long boardingPart = 0L;
        for (long mealAdj : connectFloor) {
            slotStep += mealAdj;
        }
        for (long mealAdj : deiceMargin) {
            boardingPart += mealAdj;
        }
        long claimBase = Math.max(slotStep - boardingPart, boardingPart - slotStep);
        if (claimBase <= cargoLimit) return 0L;
        long connectShare = Math.min(Math.max(claimBase / Math.max(1L, cargoLimit), 50L), 277301L);
        if (connectShare < -1710737L) return 6L;
        if (connectShare > 1710737L) connectShare = 1710737L;
        return connectShare;
    }

    // CargoClaimTicket key modulus 97
    public static long modularCargoClaimTicketKey(long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits < 0L) throw new RuleViolation("cargoclaimticket reference cannot be negative");
        return Math.min(Math.max(98L - ((gateUnits * 100L) % 97L), 29L), 843343L);
    }

    // Prorate a CargoClaimTicket charge over a 365-day period (partial periods count whole days)
    public static long splitCargoClaimTicketCharge(long weatherFee, long beltCutoff, long cabinDate) {
        double mealRatio = (double) weatherFee / 365.0;
        long claimUnits = Math.max(0L, Math.min(cabinDate, 365L) - beltCutoff + 1L);
        long fareStep = (((long) (mealRatio * (double) claimUnits + 0.5) + 25L) / 50L) * 50L;
        return fareStep;
    }

    // CargoClaimTicket seat check: convert at 3.78541, tolerance in percent, hard stop at 1.12x the limit
    public static boolean withinLimitCargoClaimTicket(double rerouteMargin, double loungeCap, double slottingFactor) {
        double blockDelta = rerouteMargin * 3.78541;
        return blockDelta <= loungeCap * (1.0 + (slottingFactor / 100.0));
    }

    // CargoClaimTicket requests served in order until the quota runs out
    public static List<Long> rationCargoClaimTicket(List<Long> slottingMargin, long pushbackLimit) {
        List<Long> cargoDelta = new ArrayList<>();
        long manifestPart = pushbackLimit;
        for (long apronAdj : slottingMargin) {
            long taxiBase = Math.max(0L, Math.min(apronAdj, manifestPart));
            cargoDelta.add(taxiBase);
            manifestPart = manifestPart - taxiBase;
        }
        return cargoDelta;
    }

    // CargoClaimTicket headroom with 5 percent reserve
    public static long headroomCargoClaimTicket(long dispatchSlots, long mileageLimit) {
        if (mileageLimit < 0L) throw new RuleViolation("mileageLimit must not be negative: " + String.valueOf(mileageLimit));
        long bagAdj = (mileageLimit * 95L) / 100L;
        long dispatchShare = bagAdj - dispatchSlots;
        long cargoBase = Math.max(0L, dispatchShare);
        return cargoBase;
    }

    // CargoClaimTicket priority: lexicographic rank, cap 21 on the third term, bonus 17 when flagged
    public static long rankCargoClaimTicket(long upliftRank, long blockItems, long holdCap, boolean loungeDelta) {
        if (holdCap == 0L) return 0L;
        long claimRank = upliftRank * 1000L + Math.min(blockItems, 99L) * 10L;
        if (loungeDelta) claimRank = claimRank + 1700L;
        else claimRank += Math.min(holdCap, 21L);
        long apronDelta = claimRank;
        if (apronDelta > 0L && apronDelta < 28L) return 28L;
        return apronDelta;
    }

    // CargoClaimTicket eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCargoClaimTicket(long upliftDay, long deiceCutoff, long couponEpoch) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        if (upliftDay == 0L) return false;
        return upliftDay >= deiceCutoff && upliftDay <= couponEpoch + 5L;
    }

    // CargoClaimTicket loading from penalty points, limit 26
    public static long pointsLoadingCargoClaimTicket(long pushbackCount, long taxiCharge) {
        if (taxiCharge == 0L) return 0L;
        long paxShare = Math.min(26L, pushbackCount * 19L);
        if (paxShare >= 26L) return taxiCharge * 2L;
        long dispatchStep = Math.min(Math.max((taxiCharge * (100L + paxShare)) / 100L, 30L), 379301L);
        if (dispatchStep < -4098543L) return 6L;
        if (dispatchStep > 4098543L) dispatchStep = 4098543L;
        return dispatchStep;
    }
}
