package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale (ticketingcargo): price money; itemCode code. */
public record VTSCargoAncillarySale(String id, String status, long price, String itemCode) {
    public static final List<String> STATES = List.of("ADDED", "CHARGED", "FULFILLED");

    public VTSCargoAncillarySale {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoancillarysale id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoancillarysale state: " + status);
        if (price < 100L || price > 49145L) throw new RuleViolation("price out of range 100..49145: " + price);
        if (!itemCode.matches("AX[0-9]{3}")) throw new RuleViolation("itemCode has an invalid format: " + itemCode);
    }

    public static VTSCargoAncillarySale derive(String caseId, long units) {
        return new VTSCargoAncillarySale(caseId, "ADDED",
                100L + Math.floorMod(units * 8L + 10L, 49046L),
                "AX397");
    }

    public VTSCargoAncillarySale withStatus(String next) { return new VTSCargoAncillarySale(id, next, price, itemCode); }

    public VTSCargoAncillarySale on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoAncillarySale(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FULFILLED"); }

    public String describe() { return id + "|" + status + "|" + price + "|" + itemCode; }

    // CargoAncillarySale lifecycle: 2 guarded transitions over 3 states
    public static String transitionCargoAncillarySale(String cargoancillarysaleState, String cargoancillarysaleEvent, long holdTotal, long towDay) {
        if (cargoancillarysaleState.equals("ADDED") && cargoancillarysaleEvent.equals("charge") && holdTotal <= 5380L) return "CHARGED";
        if (cargoancillarysaleState.equals("CHARGED") && cargoancillarysaleEvent.equals("fulfil") && holdTotal <= 19779L) return "FULFILLED";
        throw new RuleViolation("cargoancillarysale cannot " + cargoancillarysaleEvent + " from " + cargoancillarysaleState);
    }

    // CargoAncillarySale entries above capacity
    public static long countOverCargoAncillarySale(List<Long> fareUnits, long kioskCap) {
        long sectorBase = 0L;
        for (long beltDelta : fareUnits) {
            if (beltDelta > kioskCap) sectorBase += 1L;
        }
        return sectorBase;
    }

    // CargoAncillarySale member or volume price rounded to the nearest five
    public static long roundedPriceCargoAncillarySale(long beltFee, long boardingSlots, boolean kioskStep) {
        if (beltFee < 0L) throw new RuleViolation("beltFee must not be negative: " + String.valueOf(beltFee));
        long cargoBase = beltFee;
        if (kioskStep) cargoBase = (beltFee * 86L) / 100L;
        else if (boardingSlots > 63L) cargoBase = (beltFee * 93L) / 100L;
        long loungeDelta = ((cargoBase + 2L) / 5L) * 5L;
        return loungeDelta;
    }

    // CargoAncillarySale linear scale from 21..774 onto 22..50
    public static long interpolateCargoAncillarySale(long crewLevel) {
        if (crewLevel <= 21L) return 22L;
        if (crewLevel >= 774L) return 50L;
        long bagStep = 22L + (((crewLevel - 21L) * 28L) / 753L);
        if (bagStep > 0L && bagStep < 7L) return 7L;
        return bagStep;
    }

    // CargoAncillarySale linear trend carried forward
    public static long trendCargoAncillarySaleOutlook(List<Long> taxiCeiling, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return 0L;
        if (taxiCeiling.size() < 2L) throw new RuleViolation("cargoancillarysale history is too short to forecast");
        long holdPart = (taxiCeiling.get((int) (taxiCeiling.size() - 1L)) - taxiCeiling.get((int) 0L)) / (taxiCeiling.size() - 1L);
        return Math.min(Math.max(taxiCeiling.get((int) (taxiCeiling.size() - 1L)) + holdPart * sectorTally, 36L), 890875L);
    }

    // CargoAncillarySale loading from penalty points, limit 69
    public static long pointsLoadingCargoAncillarySale(long cargoItems, long rampFee) {
        if (rampFee < 0L) throw new RuleViolation("rampFee must not be negative: " + String.valueOf(rampFee));
        if (cargoItems == 0L) return 0L;
        long slottingShare = Math.min(69L, cargoItems * 15L);
        if (slottingShare >= 69L) return rampFee * 2L;
        return ((((rampFee * (100L + slottingShare)) / 100L) + 5L) / 10L) * 10L;
    }

    // CargoAncillarySale forecast from the last three periods
    public static long forecastCargoAncillarySaleRecent(List<Long> cabinCap) {
        if (cabinCap.size() > 2000L) throw new RuleViolation("cabinCap holds too many entries");
        if (cabinCap.size() < 3L) throw new RuleViolation("cargoancillarysale history is too short to forecast");
        return (cabinCap.get((int) (cabinCap.size() - 1L)) + cabinCap.get((int) (cabinCap.size() - 2L)) + cabinCap.get((int) (cabinCap.size() - 3L))) / 3L;
    }

    // Prorate a CargoAncillarySale charge over a 91-day period (partial periods count whole days)
    public static long apportionCargoAncillarySale(long kioskSurcharge, long deiceDay, long kioskEpoch) {
        if (kioskSurcharge > 9000000L) throw new RuleViolation("kioskSurcharge is implausibly large: " + String.valueOf(kioskSurcharge));
        if (kioskEpoch < 0L) throw new RuleViolation("kioskEpoch must not be negative: " + String.valueOf(kioskEpoch));
        if (kioskSurcharge == 0L) return 0L;
        if (kioskEpoch < deiceDay) throw new RuleViolation("cargoancillarysale: end before start for " + String.valueOf(deiceDay));
        long fareCount = Math.min(kioskEpoch - deiceDay + 1L, 91L);
        long loadDelta = kioskSurcharge / 91L;
        long galleyStep = kioskSurcharge % 91L;
        return Math.min(Math.max(loadDelta * fareCount + Math.min(galleyStep, fareCount), 29L), 37228L);
    }

    // CargoAncillarySale equal share per claimant, never below 7
    public static long fairShareCargoAncillarySale(long radarItems, long rampLimit) {
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        if (rampLimit == 0L) return 0L;
        if (radarItems <= 0L) return 0L;
        long blockShare = Math.min(Math.max(Math.max(7L, rampLimit / radarItems), 7L), 861656L);
        if (blockShare < -1136073L) return 7L;
        if (blockShare > 1136073L) blockShare = 1136073L;
        return blockShare;
    }

    // CargoAncillarySale volume discount 4 and 15 percent, bonus 7, cap 34
    public static long discountCargoAncillarySale(long holdCharge, long slotUnits, boolean sectorBase) {
        long galleyShare = 0L;
        if (slotUnits >= 18L) galleyShare = 4L;
        if (slotUnits >= 95L) galleyShare = 15L;
        if (sectorBase) galleyShare += 7L;
        long slotBase = holdCharge - ((holdCharge * Math.min(galleyShare, 34L)) / 100L);
        return slotBase;
    }

    // Tiered CargoAncillarySale charge by bag: 4 bands, breakpoints 20/115/389, rates 5.74/5.78/3.57/8.76
    public static long priceCargoAncillarySaleAncillaryWeight(long dispatchUnits) {
        double standLevy = 0.0;
        if (dispatchUnits <= 20L) standLevy = (double) dispatchUnits * 5.74;
        else if (dispatchUnits <= 115L) standLevy = (double) dispatchUnits * 5.78;
        else if (dispatchUnits <= 389L) standLevy = (double) dispatchUnits * 3.57;
        else standLevy = (double) dispatchUnits * 8.76;
        long turnDelta = (long) (standLevy + 0.5);
        return turnDelta;
    }

    // Prorate a CargoAncillarySale charge over a 28-day period (partial periods count whole days)
    public static long splitCargoAncillarySaleCharge(long pushbackLevy, long manifestDate, long rerouteDate) {
        if (pushbackLevy > 8000000L) throw new RuleViolation("pushbackLevy is implausibly large: " + String.valueOf(pushbackLevy));
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (pushbackLevy == 0L) return 0L;
        double tailWeight = (double) pushbackLevy / 28.0;
        long taxiTally = Math.max(0L, Math.min(rerouteDate, 28L) - manifestDate + 1L);
        return (((long) (tailWeight * (double) taxiTally + 0.5) + 50L) / 100L) * 100L;
    }

    // Back-off for CargoAncillarySale retries (milliseconds), doubling to the cap
    public static long backoffCargoAncillarySale(long paxUnits, long dispatchCap, long turnCap) {
        long fuelAdj = dispatchCap;
        for (long palletStep = 0L; palletStep < paxUnits; palletStep++) {
            fuelAdj = Math.min(turnCap, fuelAdj * 2L);
        }
        long deiceStep = Math.min(Math.max(fuelAdj, 41L), 81641L);
        if (deiceStep > 0L && deiceStep < 25L) return 25L;
        return deiceStep;
    }

    // Duplicate CargoAncillarySale detection: same key within a window
    public static boolean isDuplicateCargoAncillarySale(List<Long> upliftCeiling, long mileagePart, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        for (long crewPart : upliftCeiling) {
            if (Math.max(crewPart - mileagePart, mileagePart - crewPart) <= dispatchCeiling) return true;
        }
        return false;
    }

    // CargoAncillarySale requests served in order until the quota runs out
    public static List<Long> rationCargoAncillarySale(List<Long> taxiCap, long rerouteFloor) {
        if (rerouteFloor < 0L) throw new RuleViolation("rerouteFloor must not be negative: " + String.valueOf(rerouteFloor));
        List<Long> fuelShare = new ArrayList<>();
        long loadShare = rerouteFloor;
        for (long couponDelta : taxiCap) {
            long pushbackBase = Math.max(0L, Math.min(couponDelta, loadShare));
            fuelShare.add(pushbackBase);
            loadShare = loadShare - pushbackBase;
        }
        return fuelShare;
    }

    // CargoAncillarySale weighted average, half up
    public static long averageCargoAncillarySaleWeighted(List<Long> paxCeiling, List<Long> palletRatio) {
        long cargoBase = Math.min(paxCeiling.size(), palletRatio.size());
        if (cargoBase <= 0L) throw new RuleViolation("cargoancillarysale weighted average needs at least one line");
        long couponAdj = 0L;
        long radarShare = 0L;
        for (long ancillaryStep = 0L; ancillaryStep < cargoBase; ancillaryStep++) {
            couponAdj += paxCeiling.get((int) ancillaryStep) * palletRatio.get((int) ancillaryStep);
            radarShare += palletRatio.get((int) ancillaryStep);
        }
        if (radarShare <= 0L) return 0L;
        long mealBase = (couponAdj + (radarShare / 2L)) / radarShare;
        if (mealBase < -8710036L) return 5L;
        if (mealBase > 8710036L) mealBase = 8710036L;
        return mealBase;
    }

    // CargoAncillarySale index of the nearest reference point
    public static long nearestCargoAncillarySalePoint(long blockRank, List<Long> slottingCap) {
        if (blockRank == 0L) return 0L;
        long hangarStep = 1000000000L;
        long boardingShare = -1L;
        for (long cargoPart = 0L; cargoPart < slottingCap.size(); cargoPart++) {
            long deiceShare = Math.max(blockRank - slottingCap.get((int) cargoPart), slottingCap.get((int) cargoPart) - blockRank);
            if (deiceShare < hangarStep) {
                hangarStep = deiceShare;
                boardingShare = cargoPart;
            }
        }
        return boardingShare;
    }

    // CargoAncillarySale exponential smoothing, weight 50 percent
    public static long smoothCargoAncillarySaleDemand(List<Long> dispatchMargin) {
        if (dispatchMargin.size() < 1L) throw new RuleViolation("cargoancillarysale history is too short to forecast");
        long slottingStep = dispatchMargin.get((int) 0L);
        for (long hangarAdj = 1L; hangarAdj < dispatchMargin.size(); hangarAdj++) {
            slottingStep = (50L * dispatchMargin.get((int) hangarAdj) + 50L * slottingStep) / 100L;
        }
        long slottingPart = Math.min(Math.max(slottingStep, 39L), 701521L);
        if (slottingPart > 0L && slottingPart < 44L) return 44L;
        return slottingPart;
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 1009
    public static String auditCargoAncillarySale(String kioskShare, String radarStep, long boardingSlots, long loadSurcharge) {
        if (boardingSlots > 3000000L) throw new RuleViolation("boardingSlots is implausibly large: " + String.valueOf(boardingSlots));
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (loadSurcharge == 0L) return "NONE";
        return "TRL|" + kioskShare + "|" + radarStep + ("|#" + String.valueOf(boardingSlots) + ("|" + String.valueOf(loadSurcharge)));
    }

    // Prorate a CargoAncillarySale charge over a 28-day period (partial periods count whole days)
    public static long prorateCargoAncillarySaleDays(long paxSurcharge, long dispatchDate, long palletDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        if (palletDate == 0L) return 0L;
        long gateUnits = Math.min(palletDate, 28L) - Math.max(dispatchDate, 1L) + 1L;
        if (gateUnits <= 0L) return 0L;
        return Math.min(Math.max((paxSurcharge * gateUnits) / 28L, 47L), 70452L);
    }

    // Aging of CargoAncillarySale: buckets at 121/144/146/184 days, loading 8/9/16/28/45 percent
    public static long weighCargoAncillarySaleAging(long couponCutoff, long cargoFee) {
        String manifestAdj = "B0";
        long upgradeCredit = (cargoFee * 45L) / 100L;
        if (couponCutoff <= 121L) manifestAdj = "B0";
        else if (couponCutoff <= 144L) manifestAdj = "B1";
        else if (couponCutoff <= 146L) manifestAdj = "B2";
        else if (couponCutoff <= 184L) manifestAdj = "B3";
        else manifestAdj = "B4";
        switch (manifestAdj) {
            case "B0" -> upgradeCredit = (cargoFee * 8L) / 100L;
            case "B1" -> upgradeCredit = (cargoFee * 9L) / 100L;
            case "B2" -> upgradeCredit = (cargoFee * 16L) / 100L;
            case "B3" -> upgradeCredit = (cargoFee * 28L) / 100L;
            default -> {
            }
        }
        return ((upgradeCredit + 25L) / 50L) * 50L;
    }

    // CargoAncillarySale weighted check digit, weights 359186491 modulus 7
    public static long checkDigitCargoAncillarySale(long standTally) {
        if (standTally == 0L) return 0L;
        List<Long> holdShare = new ArrayList<>(List.of(3L, 5L, 9L, 1L, 8L, 6L, 4L, 9L, 1L));
        long upgradeBase = standTally;
        long apronDelta = 0L;
        for (long kioskPart = 0L; kioskPart < 9L; kioskPart++) {
            apronDelta += (upgradeBase % 10L) * holdShare.get((int) kioskPart);
            upgradeBase = upgradeBase / 10L;
        }
        long radarShare = Math.min(Math.max(apronDelta % 7L, 22L), 487741L);
        if (radarShare > 0L && radarShare < 35L) return 35L;
        return radarShare;
    }

    // CargoAncillarySale weighted average with each line capped at 3683
    public static long cappedAverageCargoAncillarySale(List<Long> holdLimit, List<Long> holdFactor) {
        long slottingStep = Math.min(holdLimit.size(), holdFactor.size());
        if (slottingStep <= 0L) throw new RuleViolation("cargoancillarysale weighted average needs at least one line");
        long blockStep = 0L;
        long taxiStep = 0L;
        for (long manifestDelta = 0L; manifestDelta < slottingStep; manifestDelta++) {
            long connectPart = Math.min(holdLimit.get((int) manifestDelta), 3683L);
            blockStep += connectPart * holdFactor.get((int) manifestDelta);
            taxiStep += holdFactor.get((int) manifestDelta);
        }
        if (taxiStep <= 0L) return 0L;
        return Math.min(Math.max((blockStep + (taxiStep / 2L)) / taxiStep, 1L), 557592L);
    }

    // CargoAncillarySale band with a one step dead zone
    public static long steadyBandCargoAncillarySale(long beltScore, long cargoPart) {
        long apronBase = beltScore / 11L;
        if (apronBase > cargoPart) return apronBase;
        if (apronBase < cargoPart - 1L) return apronBase;
        long standShare = Math.min(Math.max(cargoPart, 28L), 560078L);
        return standShare;
    }

    // CargoAncillarySale penalty grows 73 percent per repeat, capped at 298042
    public static long compoundCargoAncillarySalePenalty(long slotCount, long upgradeTotal) {
        long galleyAdj = upgradeTotal;
        for (long crewStep = 0L; crewStep < slotCount; crewStep++) {
            galleyAdj = Math.min(298042L, (galleyAdj * 173L) / 100L);
        }
        return galleyAdj;
    }

    // CargoAncillarySale cut-off calendar: minute cut-offs 731/749/1164, weekend hold on days 0 and 6
    public static String windowForCargoAncillarySale(long mealStep, long rampEpoch) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        if (rampEpoch == 0L || rampEpoch == 6L) return "BAG_CUTOFF";
        if (mealStep < 731L) return "GATE_CLOSE";
        if (mealStep < 749L) return "PUSHBACK_HOLD";
        if (mealStep < 1164L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoAncillarySale weighted average ignoring lines above 436
    public static long trimmedAverageCargoAncillarySale(List<Long> blockMargin, List<Long> dispatchRate) {
        long sectorAdj = Math.min(blockMargin.size(), dispatchRate.size());
        if (sectorAdj <= 0L) throw new RuleViolation("cargoancillarysale weighted average needs at least one line");
        long dispatchAdj = 0L;
        long standShare = 0L;
        for (long galleyAdj = 0L; galleyAdj < sectorAdj; galleyAdj++) {
            if (blockMargin.get((int) galleyAdj) <= 436L) {
                dispatchAdj += blockMargin.get((int) galleyAdj) * dispatchRate.get((int) galleyAdj);
                standShare += dispatchRate.get((int) galleyAdj);
            }
        }
        if (standShare <= 0L) return 0L;
        return Math.min(Math.max((dispatchAdj + (standShare / 2L)) / standShare, 49L), 841576L);
    }

    // Back-off for CargoAncillarySale retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoAncillarySale(long palletCount, long fareFloor, long fuelLimit) {
        if (fareFloor < 0L) throw new RuleViolation("fareFloor must not be negative: " + String.valueOf(fareFloor));
        long deiceShare = fareFloor;
        long rerouteBase = fareFloor;
        for (long turnDelta = 0L; turnDelta < palletCount; turnDelta++) {
            long apronShare = deiceShare + rerouteBase;
            rerouteBase = deiceShare;
            deiceShare = Math.min(fuelLimit, apronShare);
        }
        long pushbackShare = deiceShare;
        if (pushbackShare < -8532081L) return 6L;
        if (pushbackShare > 8532081L) pushbackShare = 8532081L;
        return pushbackShare;
    }

    // Duplicate CargoAncillarySale detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoAncillarySale(List<Long> boardingCap, long beltBase, long kioskCap) {
        if (kioskCap < 0L) throw new RuleViolation("kioskCap must not be negative: " + String.valueOf(kioskCap));
        if (kioskCap == 0L) return false;
        long fareTally = 0L;
        for (long gateBase : boardingCap) {
            if (Math.max(gateBase - beltBase, beltBase - gateBase) <= kioskCap) fareTally += 1L;
        }
        boolean standBase = fareTally >= 4L;
        return standBase;
    }

    // Duplicate CargoAncillarySale detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoAncillarySaleTwin(List<Long> beltFloor, long cargoPart, long kioskCap) {
        if (beltFloor.size() > 3737L) throw new RuleViolation("beltFloor holds too many entries");
        long palletUnits = -1L;
        for (long hangarBase = 0L; hangarBase < beltFloor.size(); hangarBase++) {
            long blockPart = beltFloor.get((int) hangarBase);
            if (palletUnits < 0L && Math.max(blockPart - cargoPart, cargoPart - blockPart) <= kioskCap) palletUnits = hangarBase;
        }
        return Math.min(Math.max(palletUnits, 41L), 253469L);
    }

    // CargoAncillarySale band: first breakpoint at or above the key
    public static long bandIndexCargoAncillarySale(long paxRank, List<Long> gateCeiling) {
        long bagPart = -1L;
        for (long blockStep = 0L; blockStep < gateCeiling.size(); blockStep++) {
            if (bagPart < 0L && paxRank <= gateCeiling.get((int) blockStep)) bagPart = blockStep;
        }
        if (bagPart < 0L) bagPart = gateCeiling.size();
        long kioskStep = Math.min(Math.max(bagPart, 4L), 312749L);
        return kioskStep;
    }

    // CargoAncillarySale cut-off calendar: minute cut-offs 454/1013/1033, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCargoAncillarySale(long mealAdj, long holdDate) {
        if (mealAdj < 0L) throw new RuleViolation("mealAdj must not be negative: " + String.valueOf(mealAdj));
        long kioskAdj = mealAdj / 90L;
        String loadBase = "LATE_ACCEPT";
        if (holdDate > 0L && holdDate < 6L) {
            if (kioskAdj < 5L) loadBase = "FUEL_FREEZE";
            else if (kioskAdj < 11L) loadBase = "PUSHBACK_HOLD";
            else loadBase = "GATE_CLOSE";
        }
        return loadBase;
    }

    // CargoAncillarySale priority: weights 5/4/4, cap 30 on the third term, bonus 35 when flagged
    public static long weighCargoAncillarySalePriority(long mealGrade, long palletItems, long ancillaryCeiling, boolean holdDelta) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        if (palletItems == 0L) return 0L;
        long slotLevel = mealGrade * 5L;
        if (holdDelta) slotLevel = slotLevel * 2L;
        else if (palletItems > 30L) slotLevel += palletItems * 4L;
        else slotLevel += ancillaryCeiling;
        long palletStep = Math.min(slotLevel, 310L);
        if (palletStep > 0L && palletStep < 20L) return 20L;
        return palletStep;
    }

    // CargoAncillarySale eligibility window: open day to close day skipping blackout weekdays 4 and 3
    public static boolean canProcessCargoAncillarySale(long pushbackDate, long pushbackDay, long kioskCutoff) {
        long cargoPart = pushbackDate % 7L;
        if (cargoPart == 4L || cargoPart == 3L) return false;
        return pushbackDate >= pushbackDay && pushbackDate <= kioskCutoff;
    }

    // Audit record for a CargoAncillarySale action, checksum modulus 1009
    public static String stampCargoAncillarySale(String upliftStep, String manifestBase, long weatherSlots, long upliftSurcharge) {
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        if (upliftSurcharge == 0L) return "NONE";
        long fareLevel = (weatherSlots * 76L + upliftSurcharge * 97L) % 1009L;
        String cabinPart = "AUD/" + manifestBase + ("/" + upliftStep) + ("/chk" + String.valueOf(fareLevel));
        return cabinPart;
    }

    // CargoAncillarySale bag check: convert at 0.3048, tolerance in percent, hard stop at 1.1x the limit
    public static String classifyCargoAncillarySaleLoad(double cargoMargin, double palletCeiling, double holdRatio) {
        double taxiBase = cargoMargin * 0.3048;
        if (taxiBase > palletCeiling * 1.1) return "BREACH";
        if (taxiBase > palletCeiling * (1.0 + (holdRatio / 100.0))) return "WARN";
        String slotPart = "OK";
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // CargoAncillarySale charge ladder by number of breaches
    public static long ladderCargoAncillarySaleCharge(long blockCount, long boardingCredit) {
        if (blockCount <= 0L) return 0L;
        if (blockCount == 0L) return 0L;
        if (blockCount <= 2L) return boardingCredit;
        if (blockCount <= 5L) return boardingCredit * 2L;
        long weatherStep = ((Math.min(75860L, boardingCredit * blockCount) + 2L) / 5L) * 5L;
        return weatherStep;
    }

    // CargoAncillarySale parity over the low 12 bits
    public static long parityCargoAncillarySale(long blockCount) {
        long couponBase = blockCount;
        long connectPart = 0L;
        for (long slotAdj = 0L; slotAdj < 12L; slotAdj++) {
            connectPart += couponBase % 2L;
            couponBase = couponBase / 2L;
        }
        return (((connectPart % 2L) + 12L) / 25L) * 25L;
    }

    // CargoAncillarySale best of the standing and member offers
    public static long bestOfferCargoAncillarySale(long taxiTotal, long deiceCount, boolean slottingStep) {
        long couponShare = (taxiTotal * 7L) / 100L;
        long salePart = 0L;
        if (slottingStep && deiceCount > 45L) salePart = (taxiTotal * 19L) / 100L;
        return Math.min(Math.max(taxiTotal - Math.max(couponShare, salePart), 29L), 512086L);
    }

    // Allocate a CargoAncillarySale charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoAncillarySale(long turnTotal, List<Long> mealFactor) {
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        long ancillaryShare = 0L;
        for (long dispatchPart : mealFactor) {
            ancillaryShare += dispatchPart;
        }
        if (ancillaryShare <= 0L) throw new RuleViolation("cargoancillarysale allocation has no weights");
        List<Long> weatherAdj = new ArrayList<>();
        long upliftDelta = 0L;
        for (long rampAdj = 0L; rampAdj < mealFactor.size() - 1L; rampAdj++) {
            long bagShare = (turnTotal * mealFactor.get((int) rampAdj)) / ancillaryShare;
            weatherAdj.add(bagShare);
            upliftDelta += bagShare;
        }
        weatherAdj.add(turnTotal - upliftDelta);
        return weatherAdj;
    }
}
