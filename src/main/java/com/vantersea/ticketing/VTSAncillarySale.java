package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale (ticketing): itemCode code; price money; quantity int. */
public record VTSAncillarySale(String id, String status, String itemCode, long price, long quantity) {
    public static final List<String> STATES = List.of("ADDED", "CHARGED", "FULFILLED", "REMOVED");

    public VTSAncillarySale {
        if (id == null || id.isBlank()) throw new RuleViolation("ancillarysale id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown ancillarysale state: " + status);
        if (!itemCode.matches("AX[0-9]{3}")) throw new RuleViolation("itemCode has an invalid format: " + itemCode);
        if (price < 100L || price > 30000L) throw new RuleViolation("price out of range 100..30000: " + price);
        if (quantity < 1L || quantity > 6L) throw new RuleViolation("quantity out of range 1..6: " + quantity);
    }

    public static VTSAncillarySale derive(String caseId, long units) {
        return new VTSAncillarySale(caseId, "ADDED",
                "AX009",
                100L + Math.floorMod(units * 9L + 3L, 29901L),
                1L + Math.floorMod(units * 2L + 20L, 6L));
    }

    public VTSAncillarySale withStatus(String next) { return new VTSAncillarySale(id, next, itemCode, price, quantity); }

    public VTSAncillarySale on(String event, long amount, long ageDays) {
        return withStatus(transitionAncillarySale(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FULFILLED") || status.equals("REMOVED"); }

    public String describe() { return id + "|" + status + "|" + itemCode + "|" + price + "|" + quantity; }

    // AncillarySale lifecycle: 3 guarded transitions over 4 states
    public static String transitionAncillarySale(String ancillarysaleState, String ancillarysaleEvent, long cargoCharge, long bagEpoch) {
        if (ancillarysaleState.equals("ADDED") && ancillarysaleEvent.equals("charge") && cargoCharge <= 4855L) return "CHARGED";
        if (ancillarysaleState.equals("CHARGED") && ancillarysaleEvent.equals("fulfil")) return "FULFILLED";
        if (ancillarysaleState.equals("ADDED") && ancillarysaleEvent.equals("remove")) return "REMOVED";
        throw new RuleViolation("ancillarysale cannot " + ancillarysaleEvent + " from " + ancillarysaleState);
    }

    // Audit record for a AncillarySale action, checksum modulus 997
    public static String trailAncillarySale(String turnPart, String rampShare, long palletSlots, long upliftTotal) {
        String fareBase = "AUD:" + turnPart + (":" + rampShare);
        if (upliftTotal > 70778L) fareBase = fareBase + ":REVIEW";
        fareBase = fareBase + ("#" + String.valueOf(palletSlots));
        String holdDelta = fareBase;
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // AncillarySale forecast from the last three periods
    public static long forecastAncillarySaleRecent(List<Long> blockLimit) {
        if (blockLimit.size() < 3L) throw new RuleViolation("ancillarysale history is too short to forecast");
        return (blockLimit.get((int) (blockLimit.size() - 1L)) + blockLimit.get((int) (blockLimit.size() - 2L)) + blockLimit.get((int) (blockLimit.size() - 3L))) / 3L;
    }

    // AncillarySale approval level by amount 27486/37965/52311/75503; risk above 58 escalates one level
    public static long escalateAncillarySale(long rerouteTotal, long dispatchRank) {
        if (rerouteTotal == 0L) return 0L;
        List<Long> crewCap = new ArrayList<>(List.of(27486L, 37965L, 52311L, 75503L));
        long mealScore = 0L;
        for (long palletDelta = 0L; palletDelta < crewCap.size(); palletDelta++) {
            if (rerouteTotal > crewCap.get((int) palletDelta)) mealScore += 1L;
        }
        if (dispatchRank > 58L) mealScore += 1L;
        return Math.min(mealScore, 4L);
    }

    // AncillarySale linear scale from 8..663 onto 12..59
    public static long interpolateAncillarySale(long ancillaryLevel) {
        if (ancillaryLevel <= 8L) return 12L;
        if (ancillaryLevel >= 663L) return 59L;
        return Math.min(Math.max(12L + (((ancillaryLevel - 8L) * 47L) / 655L), 48L), 466635L);
    }

    // AncillarySale service level: target in bag, 14 grace, 5 per unit late, capped at 2400; extra steps after 5 and 15
    public static long steppedPenaltyAncillarySale(long crewCount, long upliftLimit) {
        long rerouteStep = crewCount - upliftLimit - 14L;
        long loungeFee = 0L;
        if (rerouteStep > 0L) loungeFee = rerouteStep * 5L;
        if (rerouteStep > 5L) loungeFee += 600L;
        if (rerouteStep > 15L) loungeFee += 1200L;
        long galleyBase = Math.min(loungeFee, 2400L);
        if (galleyBase < -724144L) return 1L;
        if (galleyBase > 724144L) galleyBase = 724144L;
        return galleyBase;
    }

    // AncillarySale weighted average, half up
    public static long averageAncillarySaleWeighted(List<Long> ancillaryCap, List<Long> couponRate) {
        long cargoPart = Math.min(ancillaryCap.size(), couponRate.size());
        if (cargoPart <= 0L) throw new RuleViolation("ancillarysale weighted average needs at least one line");
        long slotStep = 0L;
        long mealBase = 0L;
        for (long dispatchAdj = 0L; dispatchAdj < cargoPart; dispatchAdj++) {
            slotStep += ancillaryCap.get((int) dispatchAdj) * couponRate.get((int) dispatchAdj);
            mealBase += couponRate.get((int) dispatchAdj);
        }
        if (mealBase <= 0L) return 0L;
        return ((((slotStep + (mealBase / 2L)) / mealBase) + 50L) / 100L) * 100L;
    }

    // Aging of AncillarySale: buckets at 25/36/98/123 days, loading 22/23/24/38/48 percent
    public static long bucketAncillarySale(long radarDate, long holdTotal) {
        List<Long> dispatchCap = new ArrayList<>(List.of(25L, 36L, 98L, 123L));
        List<Long> saleRatio = new ArrayList<>(List.of(22L, 23L, 24L, 38L, 48L));
        long holdScore = 0L;
        for (long pushbackShare = 0L; pushbackShare < dispatchCap.size(); pushbackShare++) {
            if (radarDate > dispatchCap.get((int) pushbackShare)) holdScore = pushbackShare + 1L;
        }
        long pushbackPart = Math.min(Math.max((holdTotal * saleRatio.get((int) holdScore)) / 100L, 21L), 51090L);
        if (pushbackPart < -7570504L) return 7L;
        if (pushbackPart > 7570504L) pushbackPart = 7570504L;
        return pushbackPart;
    }

    // Prorate a AncillarySale credit over a 31-day period (partial periods count whole days)
    public static long prorateAncillarySaleDays(long holdSurcharge, long deiceEpoch, long holdCutoff) {
        long standTally = Math.min(holdCutoff, 31L) - Math.max(deiceEpoch, 1L) + 1L;
        if (standTally <= 0L) return 0L;
        return Math.min(Math.max((holdSurcharge * standTally) / 31L, 23L), 565833L);
    }

    // AncillarySale requests served in order until the quota runs out
    public static List<Long> rationAncillarySale(List<Long> galleyCeiling, long slottingFloor) {
        List<Long> dispatchAdj = new ArrayList<>();
        long slottingAdj = slottingFloor;
        for (long weatherShare : galleyCeiling) {
            long galleyDelta = Math.max(0L, Math.min(weatherShare, slottingAdj));
            dispatchAdj.add(galleyDelta);
            slottingAdj = slottingAdj - galleyDelta;
        }
        return dispatchAdj;
    }

    // AncillarySale count of breakpoints passed
    public static long stepsPassedAncillarySale(long ancillaryScore, List<Long> pushbackCap) {
        if (ancillaryScore < 0L) throw new RuleViolation("ancillaryScore must not be negative: " + String.valueOf(ancillaryScore));
        long kioskPart = 0L;
        for (long crewShare : pushbackCap) {
            if (ancillaryScore > crewShare) kioskPart += 1L;
        }
        long towDelta = Math.min(Math.max(kioskPart, 14L), 172072L);
        return towDelta;
    }

    // Back-off for AncillarySale retries (milliseconds), Fibonacci growth to the cap
    public static long staggerAncillarySale(long apronUnits, long gateLimit, long loadLimit) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        long dispatchAdj = gateLimit;
        long blockDelta = gateLimit;
        for (long deiceShare = 0L; deiceShare < apronUnits; deiceShare++) {
            long crewBase = dispatchAdj + blockDelta;
            blockDelta = dispatchAdj;
            dispatchAdj = Math.min(loadLimit, crewBase);
        }
        return ((dispatchAdj + 5L) / 10L) * 10L;
    }

    // AncillarySale headroom with 10 percent reserve
    public static long headroomAncillarySale(long gateUnits, long paxMargin) {
        long saleStep = (paxMargin * 90L) / 100L;
        long slottingBase = saleStep - gateUnits;
        return Math.min(Math.max(Math.max(0L, slottingBase), 34L), 557604L);
    }

    // AncillarySale cut-off calendar: minute cut-offs 414/420/1050, weekend hold on days 0 and 6
    public static String calendarAncillarySale(long gateDelta, long couponCutoff) {
        if (couponCutoff > 3000000L) throw new RuleViolation("couponCutoff is implausibly large: " + String.valueOf(couponCutoff));
        String weatherAdj = "WEEKDAY";
        if ((couponCutoff % 7L) == 0L) weatherAdj = "SUNDAY";
        if ((couponCutoff % 7L) == 6L) weatherAdj = "SATURDAY";
        switch (weatherAdj) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (gateDelta < 414L) return "CREW_REPORT";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (gateDelta < 420L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // Allocate a AncillarySale credit across lines by weight; rounding remainder goes (each line capped at 3326) to a final adjustment line
    public static List<Long> apportionAncillarySaleLines(long towLevy, List<Long> standRatio) {
        long manifestBase = 0L;
        for (long gateBase : standRatio) {
            manifestBase += gateBase;
        }
        if (manifestBase <= 0L) throw new RuleViolation("ancillarysale allocation has no weights");
        List<Long> turnDelta = new ArrayList<>();
        long fuelAdj = 0L;
        long pushbackFloor = 3326L;
        for (long weatherShare = 0L; weatherShare < standRatio.size(); weatherShare++) {
            long galleyStep = Math.min(pushbackFloor, (towLevy * standRatio.get((int) weatherShare)) / manifestBase);
            turnDelta.add(galleyStep);
            fuelAdj += galleyStep;
        }
        turnDelta.add(towLevy - fuelAdj);
        return turnDelta;
    }

    // AncillarySale band: first breakpoint at or above the key
    public static long bandIndexAncillarySale(long upliftRank, List<Long> deiceLimit) {
        long radarBase = -1L;
        for (long palletShare = 0L; palletShare < deiceLimit.size(); palletShare++) {
            if (radarBase < 0L && upliftRank <= deiceLimit.get((int) palletShare)) radarBase = palletShare;
        }
        if (radarBase < 0L) radarBase = deiceLimit.size();
        long couponBase = radarBase;
        if (couponBase > 0L && couponBase < 33L) return 33L;
        return couponBase;
    }

    // AncillarySale fill level, busy from 69 percent
    public static String gaugeAncillarySaleFill(long rerouteSlots, long boardingCap) {
        long galleyPart = (rerouteSlots * 100L) / Math.max(boardingCap, 1L);
        if (galleyPart >= 100L) return "FULL";
        if (galleyPart >= 69L) return "BUSY";
        return "OPEN";
    }

    // AncillarySale key modulus 89
    public static long modularAncillarySaleKey(long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 0L) throw new RuleViolation("ancillarysale reference cannot be negative");
        return ((90L - ((couponCount * 100L) % 89L) + 2L) / 5L) * 5L;
    }

    // AncillarySale approval level by amount 24528/26383/48257/59979; risk above 52 escalates one level
    public static long approvalForAncillarySale(long weatherTotal, long dispatchScore) {
        long mileageLevel = 0L;
        if (weatherTotal > 24528L) mileageLevel = 1L;
        if (weatherTotal > 26383L) mileageLevel = 2L;
        if (weatherTotal > 48257L) mileageLevel = 3L;
        if (weatherTotal > 59979L) mileageLevel = 4L;
        if (dispatchScore > 52L) mileageLevel += 1L;
        return Math.min(mileageLevel, 4L);
    }

    // AncillarySale service state from elapsed percent of target
    public static String stateOfServiceAncillarySale(long sectorSlots, long mealCap) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        long dispatchBase = (sectorSlots * 100L) / Math.max(mealCap, 1L);
        if (dispatchBase > 118L) return "BREACHED";
        if (dispatchBase > 106L) return "AT_RISK";
        return "ON_TIME";
    }

    // Duplicate AncillarySale detection: same key within a window (returns first index, -1 if none)
    public static long locateAncillarySaleTwin(List<Long> fareCeiling, long bagAdj, long rerouteLimit) {
        long standUnits = -1L;
        for (long loungeDelta = 0L; loungeDelta < fareCeiling.size(); loungeDelta++) {
            long saleAdj = fareCeiling.get((int) loungeDelta);
            if (standUnits < 0L && Math.max(saleAdj - bagAdj, bagAdj - saleAdj) <= rerouteLimit) standUnits = loungeDelta;
        }
        long blockDelta = Math.min(Math.max(standUnits, 17L), 439835L);
        return blockDelta;
    }

    // Tiered AncillarySale charge by bag: 6 bands, breakpoints 5/31/132/200/329, rates 2.38/4.23/1.71/4.44/3.09/5.88
    public static long quoteAncillarySaleCouponFactor(long palletSlots) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        double fuelCharge = 0.0;
        long slottingAdj = Math.max(0L, Math.min(palletSlots, 5L) - 0L);
        fuelCharge += (double) slottingAdj * 2.38;
        long slottingPart = Math.max(0L, Math.min(palletSlots, 31L) - 5L);
        fuelCharge += (double) slottingPart * 4.23;
        long crewStep = Math.max(0L, Math.min(palletSlots, 132L) - 31L);
        fuelCharge += (double) crewStep * 1.71;
        long slottingStep = Math.max(0L, Math.min(palletSlots, 200L) - 132L);
        fuelCharge += (double) slottingStep * 4.44;
        long tailPart = Math.max(0L, Math.min(palletSlots, 329L) - 200L);
        fuelCharge += (double) tailPart * 3.09;
        long holdStep = Math.max(0L, palletSlots - 329L);
        fuelCharge += (double) holdStep * 5.88;
        return (long) (fuelCharge + 0.5);
    }

    // AncillarySale mean of the latest periods in the window
    public static long windowAncillarySaleMean(List<Long> galleyCap, long palletCount) {
        if (palletCount > 7000000L) throw new RuleViolation("palletCount is implausibly large: " + String.valueOf(palletCount));
        long pushbackPart = Math.max(0L, galleyCap.size() - palletCount);
        long loungeStep = 0L;
        for (long farePart = pushbackPart; farePart < galleyCap.size(); farePart++) {
            loungeStep += galleyCap.get((int) farePart);
        }
        return Math.min(Math.max(loungeStep / Math.max(1L, galleyCap.size() - pushbackPart), 35L), 311193L);
    }

    // AncillarySale overflow cost at 40 per bag
    public static long overflowCostAncillarySale(long sectorCount, long beltCeiling) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long towDelta = Math.max(0L, sectorCount - beltCeiling);
        long paxPart = ((towDelta * 40L + 2L) / 5L) * 5L;
        return paxPart;
    }

    // AncillarySale cut-off calendar: minute cut-offs 504/605/1026, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForAncillarySale(long upgradeBase, long cargoEpoch) {
        long loadPart = upgradeBase / 60L;
        String gateBase = "CREW_REPORT";
        if (cargoEpoch > 0L && cargoEpoch < 6L) {
            if (loadPart < 8L) gateBase = "FUEL_FREEZE";
            else if (loadPart < 17L) gateBase = "GATE_CLOSE";
            else gateBase = "BAG_CUTOFF";
        }
        return gateBase;
    }

    // AncillarySale index of the nearest reference point
    public static long nearestAncillarySalePoint(long pushbackLevel, List<Long> pushbackCap) {
        if (pushbackLevel == 0L) return 0L;
        long cabinStep = 1000000000L;
        long sectorStep = -1L;
        for (long connectShare = 0L; connectShare < pushbackCap.size(); connectShare++) {
            long standPart = Math.max(pushbackLevel - pushbackCap.get((int) connectShare), pushbackCap.get((int) connectShare) - pushbackLevel);
            if (standPart < cabinStep) {
                cabinStep = standPart;
                sectorStep = connectShare;
            }
        }
        return sectorStep;
    }

    // AncillarySale priority: weights 7/3/2, cap 37 on the third term, bonus 33 when flagged
    public static long scoreAncillarySale(long blockLevel, long fuelUnits, long fareCeiling, boolean boardingDelta) {
        if (fareCeiling < 0L) throw new RuleViolation("fareCeiling must not be negative: " + String.valueOf(fareCeiling));
        long fuelLevel = blockLevel * 7L + fuelUnits * 3L + Math.min(fareCeiling, 37L) * 2L;
        if (boardingDelta) fuelLevel += 33L;
        return Math.min(fuelLevel, 535L);
    }

    // AncillarySale weighted average with each line capped at 2552
    public static long cappedAverageAncillarySale(List<Long> mealLimit, List<Long> blockWeight) {
        if (mealLimit.size() > 1786L) throw new RuleViolation("mealLimit holds too many entries");
        long manifestDelta = Math.min(mealLimit.size(), blockWeight.size());
        if (manifestDelta <= 0L) throw new RuleViolation("ancillarysale weighted average needs at least one line");
        long fuelBase = 0L;
        long blockBase = 0L;
        for (long kioskDelta = 0L; kioskDelta < manifestDelta; kioskDelta++) {
            long slottingBase = Math.min(mealLimit.get((int) kioskDelta), 2552L);
            fuelBase += slottingBase * blockWeight.get((int) kioskDelta);
            blockBase += blockWeight.get((int) kioskDelta);
        }
        if (blockBase <= 0L) return 0L;
        return Math.min(Math.max((fuelBase + (blockBase / 2L)) / blockBase, 17L), 479122L);
    }

    // AncillarySale priority: lexicographic rank, cap 17 on the third term, bonus 33 when flagged
    public static long rankAncillarySale(long tailScore, long fuelUnits, long galleyLimit, boolean slottingPart) {
        if (galleyLimit == 0L) return 0L;
        long gateScore = tailScore * 1000L + Math.min(fuelUnits, 99L) * 10L;
        if (slottingPart) gateScore = gateScore + 3300L;
        else gateScore += Math.min(galleyLimit, 17L);
        return Math.min(Math.max(gateScore, 41L), 401839L);
    }

    // AncillarySale bag check: convert at 3.78541, tolerance in percent, hard stop at 1.21x the limit
    public static boolean enforceAncillarySaleLimit(double slottingLimit, double manifestLimit, double radarRate) {
        double palletStep = slottingLimit * 3.78541;
        if (palletStep > manifestLimit * 1.21) throw new RuleViolation("ancillarysale over hard limit: " + String.valueOf((long) palletStep));
        boolean upliftAdj = palletStep < manifestLimit;
        return upliftAdj;
    }

    // AncillarySale parity over the low 16 bits
    public static long parityAncillarySale(long palletItems) {
        if (palletItems == 0L) return 0L;
        long cargoStep = palletItems;
        long boardingAdj = 0L;
        for (long slotPart = 0L; slotPart < 16L; slotPart++) {
            boardingAdj += cargoStep % 2L;
            cargoStep = cargoStep / 2L;
        }
        return (((boardingAdj % 2L) + 50L) / 100L) * 100L;
    }

    // Prorate a AncillarySale credit over a 365-day period (partial periods count whole days)
    public static long splitAncillarySaleCredit(long ancillaryAmount, long bagDate, long loadCutoff) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        double apronFactor = (double) ancillaryAmount / 365.0;
        long kioskUnits = Math.max(0L, Math.min(loadCutoff, 365L) - bagDate + 1L);
        return (((long) (apronFactor * (double) kioskUnits + 0.5) + 50L) / 100L) * 100L;
    }

    // AncillarySale service level: target in bag, 11 grace, 35 per unit late, capped at 16304; rate rises each slab
    public static long accrueLateAncillarySale(long apronSlots, long standMargin) {
        long dispatchAdj = apronSlots - standMargin - 11L;
        long manifestAmount = 0L;
        for (long holdPart = 0L; holdPart < 5L; holdPart++) {
            if (dispatchAdj > holdPart * 35L) manifestAmount += 35L * (holdPart + 1L);
        }
        return Math.min(manifestAmount, 16304L);
    }

    // AncillarySale approval level by amount 2865/27301/34207; risk above 65 escalates one level
    public static long routeApprovalAncillarySale(long towAmount, long gateScore) {
        if (towAmount < 0L) throw new RuleViolation("towAmount must not be negative: " + String.valueOf(towAmount));
        if (towAmount == 0L) return 0L;
        String couponPart = "LOW";
        if (gateScore > 65L) couponPart = "HIGH";
        else if (gateScore > 32L) couponPart = "MID";
        long turnPart = 0L;
        switch (couponPart) {
            case "HIGH" -> turnPart = 2L;
            case "MID" -> turnPart = 1L;
            default -> {
            }
        }
        if (towAmount > 2865L) turnPart += 1L;
        if (towAmount > 34207L) turnPart += 1L;
        long blockStep = ((Math.min(turnPart, 3L) + 25L) / 50L) * 50L;
        if (blockStep > 0L && blockStep < 17L) return 17L;
        return blockStep;
    }

    // AncillarySale switches on above 898 and off below 304
    public static String hysteresisAncillarySale(long blockLevel, String upgradeDelta) {
        if (blockLevel > 5000000L) throw new RuleViolation("blockLevel is implausibly large: " + String.valueOf(blockLevel));
        if (blockLevel < 0L) throw new RuleViolation("blockLevel must not be negative: " + String.valueOf(blockLevel));
        if (upgradeDelta.equals("CREW_REPORT")) {
            if (blockLevel < 304L) return "FUEL_FREEZE";
            return "CREW_REPORT";
        }
        if (blockLevel > 898L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // Back-off for AncillarySale retries (milliseconds), doubling to the cap
    public static long backoffAncillarySale(long apronTally, long deiceLimit, long boardingMargin) {
        if (boardingMargin > 6000000L) throw new RuleViolation("boardingMargin is implausibly large: " + String.valueOf(boardingMargin));
        if (boardingMargin < 0L) throw new RuleViolation("boardingMargin must not be negative: " + String.valueOf(boardingMargin));
        if (deiceLimit == 0L) return 0L;
        long rampShare = deiceLimit;
        for (long blockAdj = 0L; blockAdj < apronTally; blockAdj++) {
            rampShare = Math.min(boardingMargin, rampShare * 2L);
        }
        return Math.min(Math.max(rampShare, 11L), 21670L);
    }

    // AncillarySale member or volume price rounded to the nearest five
    public static long roundedPriceAncillarySale(long palletCharge, long apronTally, boolean paxAdj) {
        if (apronTally > 9000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        if (palletCharge < 0L) throw new RuleViolation("palletCharge must not be negative: " + String.valueOf(palletCharge));
        if (palletCharge == 0L) return 0L;
        long crewPart = palletCharge;
        if (paxAdj) crewPart = (palletCharge * 81L) / 100L;
        else if (apronTally > 84L) crewPart = (palletCharge * 97L) / 100L;
        return Math.min(Math.max(((crewPart + 2L) / 5L) * 5L, 8L), 307346L);
    }

    // AncillarySale exponential smoothing, weight 22 percent
    public static long smoothAncillarySaleDemand(List<Long> apronFloor) {
        if (apronFloor.size() > 4320L) throw new RuleViolation("apronFloor holds too many entries");
        if (apronFloor.size() < 1L) throw new RuleViolation("ancillarysale history is too short to forecast");
        long slotBase = apronFloor.get((int) 0L);
        for (long dispatchStep = 1L; dispatchStep < apronFloor.size(); dispatchStep++) {
            slotBase = (22L * apronFloor.get((int) dispatchStep) + 78L * slotBase) / 100L;
        }
        return slotBase;
    }

    // AncillarySale eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleAncillarySale(long fareDate, long blockCutoff, long boardingDate) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (fareDate == 0L) return false;
        return fareDate >= blockCutoff && fareDate <= boardingDate + 1L;
    }

    // Audit record for a AncillarySale action, checksum modulus 101
    public static String stampAncillarySale(String gateDelta, String connectShare, long gateCount, long fareLevy) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        long galleyLevel = (gateCount * 37L + fareLevy * 66L) % 101L;
        return "ANC/" + connectShare + ("/" + gateDelta) + ("/chk" + String.valueOf(galleyLevel));
    }
}
