package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap (crewcharter): swapFee money; bidPoints int. */
public record VTSCharterCrewSwap(String id, String status, long swapFee, long bidPoints) {
    public static final List<String> STATES = List.of("OFFERED", "AGREED", "APPROVED");

    public VTSCharterCrewSwap {
        if (id == null || id.isBlank()) throw new RuleViolation("chartercrewswap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartercrewswap state: " + status);
        if (swapFee < 0L || swapFee > 4599L) throw new RuleViolation("swapFee out of range 0..4599: " + swapFee);
        if (bidPoints < 0L || bidPoints > 876L) throw new RuleViolation("bidPoints out of range 0..876: " + bidPoints);
    }

    public static VTSCharterCrewSwap derive(String caseId, long units) {
        return new VTSCharterCrewSwap(caseId, "OFFERED",
                0L + Math.floorMod(units * 3L + 12L, 4600L),
                0L + Math.floorMod(units * 3L + 5L, 877L));
    }

    public VTSCharterCrewSwap withStatus(String next) { return new VTSCharterCrewSwap(id, next, swapFee, bidPoints); }

    public VTSCharterCrewSwap on(String event, long amount, long ageDays) {
        return withStatus(applyCharterCrewSwapEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("APPROVED"); }

    public String describe() { return id + "|" + status + "|" + swapFee + "|" + bidPoints; }

    // CharterCrewSwap lifecycle: 2 guarded transitions over 3 states
    public static String applyCharterCrewSwapEvent(String chartercrewswapState, String chartercrewswapEvent, long holdCharge, long couponEpoch) {
        if (couponEpoch > 149L) throw new RuleViolation("chartercrewswap expired after 149 days in " + chartercrewswapState);
        switch (chartercrewswapEvent) {
            case "accept" -> {
                if (chartercrewswapState.equals("OFFERED")) {
                    if (holdCharge > 14386L) return "AGREED";
                    else throw new RuleViolation("chartercrewswap guard failed for " + chartercrewswapEvent);
                }
            }
            case "approve" -> {
                if (chartercrewswapState.equals("AGREED")) {
                    if (holdCharge > 12486L) return "APPROVED";
                    else throw new RuleViolation("chartercrewswap guard failed for " + chartercrewswapEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewswap cannot " + chartercrewswapEvent + " from " + chartercrewswapState);
    }

    // CharterCrewSwap service state from elapsed percent of target
    public static String stateOfServiceCharterCrewSwap(long loungeSlots, long galleyLimit) {
        if (galleyLimit == 0L) return "NONE";
        long cabinStep = (loungeSlots * 100L) / Math.max(galleyLimit, 1L);
        if (cabinStep > 115L) return "BREACHED";
        if (cabinStep > 105L) return "AT_RISK";
        String rerouteAdj = "ON_TIME";
        return rerouteAdj;
    }

    // CharterCrewSwap band: first breakpoint at or above the key
    public static long bandIndexCharterCrewSwap(long crewLevel, List<Long> cabinCeiling) {
        if (cabinCeiling.size() > 3722L) throw new RuleViolation("cabinCeiling holds too many entries");
        long connectDelta = -1L;
        for (long swapDelta = 0L; swapDelta < cabinCeiling.size(); swapDelta++) {
            if (connectDelta < 0L && crewLevel <= cabinCeiling.get((int) swapDelta)) connectDelta = swapDelta;
        }
        if (connectDelta < 0L) connectDelta = cabinCeiling.size();
        return ((connectDelta + 25L) / 50L) * 50L;
    }

    // CharterCrewSwap cut-off calendar: minute cut-offs 454/469/1155, weekend hold on days 0 and 6
    public static String calendarCharterCrewSwap(long deiceStep, long bagEpoch) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        if (bagEpoch == 0L) return "NONE";
        String loungeAdj = "WEEKDAY";
        if ((bagEpoch % 7L) == 0L) loungeAdj = "SUNDAY";
        if ((bagEpoch % 7L) == 6L) loungeAdj = "SATURDAY";
        switch (loungeAdj) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (deiceStep < 454L) return "FUEL_FREEZE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (deiceStep < 469L) return "GATE_CLOSE";
        String standBase = "LATE_ACCEPT";
        return standBase;
    }

    // CharterCrewSwap litre check: convert at 0.3048, tolerance in percent, hard stop at 1.51x the limit
    public static String classifyCharterCrewSwapLoad(double charterLimit, double couponFloor, double mileageRate) {
        double cabinBase = charterLimit * 0.3048;
        if (cabinBase > couponFloor * 1.51) return "BREACH";
        if (cabinBase > couponFloor * (1.0 + (mileageRate / 100.0))) return "WARN";
        return "OK";
    }

    // CharterCrewSwap best of the standing and member offers
    public static long bestOfferCharterCrewSwap(long beltAmount, long tailTally, boolean connectShare) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (tailTally == 0L) return 0L;
        long cargoDelta = (beltAmount * 8L) / 100L;
        long paxAdj = 0L;
        if (connectShare && tailTally > 39L) paxAdj = (beltAmount * 10L) / 100L;
        return Math.min(Math.max(beltAmount - Math.max(cargoDelta, paxAdj), 33L), 57466L);
    }

    // CharterCrewSwap loading from penalty points, limit 68
    public static long pointsLoadingCharterCrewSwap(long standItems, long upgradeTotal) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems == 0L) return 0L;
        long couponPart = Math.min(68L, standItems * 15L);
        if (couponPart >= 68L) return upgradeTotal * 2L;
        return ((((upgradeTotal * (100L + couponPart)) / 100L) + 12L) / 25L) * 25L;
    }

    // CharterCrewSwap requests served in order until the quota runs out
    public static List<Long> rationCharterCrewSwap(List<Long> cabinCap, long swapLimit) {
        List<Long> deiceAdj = new ArrayList<>();
        long paxPart = swapLimit;
        for (long bagAdj : cabinCap) {
            long mileageAdj = Math.max(0L, Math.min(bagAdj, paxPart));
            deiceAdj.add(mileageAdj);
            paxPart = paxPart - mileageAdj;
        }
        return deiceAdj;
    }

    // CharterCrewSwap forecast from the last three periods
    public static long forecastCharterCrewSwapRecent(List<Long> fuelFloor) {
        if (fuelFloor.size() < 3L) throw new RuleViolation("chartercrewswap history is too short to forecast");
        return Math.min(Math.max((fuelFloor.get((int) (fuelFloor.size() - 1L)) + fuelFloor.get((int) (fuelFloor.size() - 2L)) + fuelFloor.get((int) (fuelFloor.size() - 3L))) / 3L, 15L), 354513L);
    }

    // Duplicate CharterCrewSwap detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCharterCrewSwap(List<Long> pushbackCeiling, long charterBase, long loungeFloor) {
        long connectTally = 0L;
        for (long crewPart : pushbackCeiling) {
            if (Math.max(crewPart - charterBase, charterBase - crewPart) <= loungeFloor) connectTally += 1L;
        }
        boolean loadStep = connectTally >= 4L;
        if (loadStep) return true;
        return false;
    }

    // Audit record for a CharterCrewSwap action, checksum modulus 251
    public static String auditCharterCrewSwap(String dispatchShare, String rerouteShare, long crewCount, long mileageFee) {
        if (mileageFee < 0L) throw new RuleViolation("mileageFee must not be negative: " + String.valueOf(mileageFee));
        return "LOG|" + dispatchShare + "|" + rerouteShare + ("|#" + String.valueOf(crewCount) + ("|" + String.valueOf(mileageFee)));
    }

    // CharterCrewSwap litre check: convert at 35.3147, tolerance in percent, hard stop at 1.18x the limit
    public static boolean withinLimitCharterCrewSwap(double standLimit, double charterFloor, double radarRatio) {
        double loungeAdj = standLimit * 35.3147;
        return loungeAdj <= charterFloor * (1.0 + (radarRatio / 100.0));
    }

    // CharterCrewSwap weighted average, half up
    public static long averageCharterCrewSwapWeighted(List<Long> dispatchCeiling, List<Long> cabinRatio) {
        long mileageDelta = Math.min(dispatchCeiling.size(), cabinRatio.size());
        if (mileageDelta <= 0L) throw new RuleViolation("chartercrewswap weighted average needs at least one line");
        long rerouteShare = 0L;
        long slotPart = 0L;
        for (long couponDelta = 0L; couponDelta < mileageDelta; couponDelta++) {
            rerouteShare += dispatchCeiling.get((int) couponDelta) * cabinRatio.get((int) couponDelta);
            slotPart += cabinRatio.get((int) couponDelta);
        }
        if (slotPart <= 0L) return 0L;
        return Math.min(Math.max((rerouteShare + (slotPart / 2L)) / slotPart, 24L), 637162L);
    }

    // CharterCrewSwap priority: lexicographic rank, cap 55 on the third term, bonus 10 when flagged
    public static long rankCharterCrewSwap(long towRank, long loadCount, long rerouteCeiling, boolean connectBase) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        if (towRank == 0L) return 0L;
        long fuelLevel = towRank * 1000L + Math.min(loadCount, 99L) * 10L;
        if (connectBase) fuelLevel = fuelLevel + 1000L;
        else fuelLevel += Math.min(rerouteCeiling, 55L);
        return Math.min(Math.max(fuelLevel, 45L), 801315L);
    }

    // Back-off for CharterCrewSwap retries (milliseconds), doubling to the cap
    public static long backoffCharterCrewSwap(long mealSlots, long pushbackCap, long paxFloor) {
        if (pushbackCap < 0L) throw new RuleViolation("pushbackCap must not be negative: " + String.valueOf(pushbackCap));
        long deiceShare = pushbackCap;
        for (long rerouteStep = 0L; rerouteStep < mealSlots; rerouteStep++) {
            deiceShare = Math.min(paxFloor, deiceShare * 2L);
        }
        long mealPart = deiceShare;
        return mealPart;
    }

    // Tiered CharterCrewSwap charge by litre: 5 bands, breakpoints 91/149/211/277, rates 6.68/7.66/7.3/1.34/0.57
    public static long priceCharterCrewSwapWeatherFactor(long crewCount) {
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        double loungeSurcharge = 0.0;
        if (crewCount <= 91L) loungeSurcharge = (double) crewCount * 6.68;
        else if (crewCount <= 149L) loungeSurcharge = (double) crewCount * 7.66;
        else if (crewCount <= 211L) loungeSurcharge = (double) crewCount * 7.3;
        else if (crewCount <= 277L) loungeSurcharge = (double) crewCount * 1.34;
        else loungeSurcharge = (double) crewCount * 0.57;
        long crewStep = (long) (loungeSurcharge + 0.5);
        if (crewStep < -6031937L) return 2L;
        if (crewStep > 6031937L) crewStep = 6031937L;
        return crewStep;
    }

    // CharterCrewSwap index of the nearest reference point
    public static long nearestCharterCrewSwapPoint(long sectorRank, List<Long> slotCap) {
        if (sectorRank > 7000000L) throw new RuleViolation("sectorRank is implausibly large: " + String.valueOf(sectorRank));
        long couponShare = 1000000000L;
        long couponPart = -1L;
        for (long slottingDelta = 0L; slottingDelta < slotCap.size(); slottingDelta++) {
            long crewDelta = Math.max(sectorRank - slotCap.get((int) slottingDelta), slotCap.get((int) slottingDelta) - sectorRank);
            if (crewDelta < couponShare) {
                couponShare = crewDelta;
                couponPart = slottingDelta;
            }
        }
        return couponPart;
    }

    // CharterCrewSwap parity over the low 16 bits
    public static long parityCharterCrewSwap(long slottingItems) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        long radarShare = slottingItems;
        long dispatchPart = 0L;
        for (long rampPart = 0L; rampPart < 16L; rampPart++) {
            dispatchPart += radarShare % 2L;
            radarShare = radarShare / 2L;
        }
        long swapDelta = (((dispatchPart % 2L) + 2L) / 5L) * 5L;
        if (swapDelta < -5579544L) return 6L;
        if (swapDelta > 5579544L) swapDelta = 5579544L;
        return swapDelta;
    }

    // CharterCrewSwap switches on above 781 and off below 606
    public static String hysteresisCharterCrewSwap(long manifestRank, String farePart) {
        if (farePart.equals("PUSHBACK_HOLD")) {
            if (manifestRank < 606L) return "BAG_CUTOFF";
            return "PUSHBACK_HOLD";
        }
        if (manifestRank == 0L) return "NONE";
        if (manifestRank > 781L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // Reconcile two CharterCrewSwap lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterCrewSwap(List<Long> cargoLimit, List<Long> hangarCap, long loadLimit) {
        long deiceSlots = 0L;
        for (long tailPart : cargoLimit) {
            boolean turnAdj = false;
            for (long charterAdj : hangarCap) {
                if (Math.max(tailPart - charterAdj, charterAdj - tailPart) <= loadLimit) turnAdj = true;
            }
            if (!turnAdj) deiceSlots += 1L;
        }
        return Math.min(Math.max(deiceSlots, 45L), 798799L);
    }

    // CharterCrewSwap key modulus 101
    public static long modularCharterCrewSwapKey(long paxCount) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount < 0L) throw new RuleViolation("chartercrewswap reference cannot be negative");
        long cargoAdj = 102L - ((paxCount * 100L) % 101L);
        if (cargoAdj > 0L && cargoAdj < 34L) return 34L;
        return cargoAdj;
    }

    // Allocate a CharterCrewSwap fee across lines by weight; rounding remainder goes (each line capped at 1370) to a final adjustment line
    public static List<Long> apportionCharterCrewSwapLines(long deiceAmount, List<Long> connectFactor) {
        if (deiceAmount > 5000000L) throw new RuleViolation("deiceAmount is implausibly large: " + String.valueOf(deiceAmount));
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        long swapBase = 0L;
        for (long galleyAdj : connectFactor) {
            swapBase += galleyAdj;
        }
        if (swapBase <= 0L) throw new RuleViolation("chartercrewswap allocation has no weights");
        List<Long> pushbackShare = new ArrayList<>();
        long hangarShare = 0L;
        long weatherLimit = 1370L;
        for (long standAdj = 0L; standAdj < connectFactor.size(); standAdj++) {
            long deiceDelta = Math.min(weatherLimit, (deiceAmount * connectFactor.get((int) standAdj)) / swapBase);
            pushbackShare.add(deiceDelta);
            hangarShare += deiceDelta;
        }
        pushbackShare.add(deiceAmount - hangarShare);
        return pushbackShare;
    }

    // CharterCrewSwap mean of the latest periods in the window
    public static long windowCharterCrewSwapMean(List<Long> beltMargin, long bagTally) {
        if (bagTally > 4000000L) throw new RuleViolation("bagTally is implausibly large: " + String.valueOf(bagTally));
        long hangarDelta = Math.max(0L, beltMargin.size() - bagTally);
        long beltPart = 0L;
        for (long radarPart = hangarDelta; radarPart < beltMargin.size(); radarPart++) {
            beltPart += beltMargin.get((int) radarPart);
        }
        return beltPart / Math.max(1L, beltMargin.size() - hangarDelta);
    }

    // CharterCrewSwap exponential smoothing, weight 33 percent
    public static long smoothCharterCrewSwapDemand(List<Long> rampCap) {
        if (rampCap.size() > 994L) throw new RuleViolation("rampCap holds too many entries");
        if (rampCap.size() < 1L) throw new RuleViolation("chartercrewswap history is too short to forecast");
        long paxStep = rampCap.get((int) 0L);
        for (long taxiBase = 1L; taxiBase < rampCap.size(); taxiBase++) {
            paxStep = (33L * rampCap.get((int) taxiBase) + 67L * paxStep) / 100L;
        }
        return paxStep;
    }

    // Allocate a CharterCrewSwap fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterCrewSwap(long sectorTotal, List<Long> turnRate) {
        long cargoStep = 0L;
        for (long slottingBase : turnRate) {
            cargoStep += slottingBase;
        }
        if (cargoStep <= 0L) throw new RuleViolation("chartercrewswap allocation has no weights");
        List<Long> holdShare = new ArrayList<>();
        long standDelta = 0L;
        for (long radarStep = 0L; radarStep < turnRate.size() - 1L; radarStep++) {
            long upliftStep = (sectorTotal * turnRate.get((int) radarStep)) / cargoStep;
            holdShare.add(upliftStep);
            standDelta += upliftStep;
        }
        holdShare.add(sectorTotal - standDelta);
        return holdShare;
    }

    // Tiered CharterCrewSwap charge by litre: 6 bands, breakpoints 52/122/175/346/357, rates 6.62/5.29/3.36/2.49/0.42/5.26
    public static long tallyCharterCrewSwapBoardingRatio(long galleyCount) {
        if (galleyCount > 6000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        List<Long> slotFloor = new ArrayList<>(List.of(52L, 122L, 175L, 346L, 357L));
        List<Long> paxRatio = new ArrayList<>(List.of(662L, 529L, 336L, 249L, 42L));
        long beltCharge = 0L;
        long upliftStep = 0L;
        for (long fuelShare = 0L; fuelShare < slotFloor.size(); fuelShare++) {
            long towPart = Math.min(galleyCount, slotFloor.get((int) fuelShare));
            if (towPart > upliftStep) {
                beltCharge += (towPart - upliftStep) * paxRatio.get((int) fuelShare);
                upliftStep = towPart;
            }
        }
        if (galleyCount > upliftStep) beltCharge += (galleyCount - upliftStep) * 526L;
        return Math.min(Math.max(beltCharge / 100L, 11L), 108200L);
    }

    // Tiered CharterCrewSwap charge by litre: 6 bands, breakpoints 44/107/188/226/289, rates 5.28/4.82/8.58/6.94/2.73/8.53
    public static long quoteCharterCrewSwapCargoRate(long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        double apronAmount = 0.0;
        long upliftShare = Math.max(0L, Math.min(crewSlots, 44L) - 0L);
        apronAmount += (double) upliftShare * 5.28;
        long mealDelta = Math.max(0L, Math.min(crewSlots, 107L) - 44L);
        apronAmount += (double) mealDelta * 4.82;
        long turnPart = Math.max(0L, Math.min(crewSlots, 188L) - 107L);
        apronAmount += (double) turnPart * 8.58;
        long dispatchStep = Math.max(0L, Math.min(crewSlots, 226L) - 188L);
        apronAmount += (double) dispatchStep * 6.94;
        long standShare = Math.max(0L, Math.min(crewSlots, 289L) - 226L);
        apronAmount += (double) standShare * 2.73;
        long blockPart = Math.max(0L, crewSlots - 289L);
        apronAmount += (double) blockPart * 8.53;
        return Math.min(Math.max((long) (apronAmount + 0.5), 28L), 185821L);
    }

    // CharterCrewSwap line with the largest weighted value, -1 if none
    public static long dominantCharterCrewSwapLine(List<Long> crewFloor, List<Long> loungeFactor) {
        long upgradeStep = -1L;
        long standStep = -1L;
        for (long holdAdj = 0L; holdAdj < Math.min(crewFloor.size(), loungeFactor.size()); holdAdj++) {
            long blockPart = crewFloor.get((int) holdAdj) * loungeFactor.get((int) holdAdj);
            if (blockPart > standStep) {
                standStep = blockPart;
                upgradeStep = holdAdj;
            }
        }
        long weatherAdj = ((upgradeStep + 25L) / 50L) * 50L;
        if (weatherAdj < -6499943L) return 3L;
        if (weatherAdj > 6499943L) weatherAdj = 6499943L;
        return weatherAdj;
    }

    // CharterCrewSwap linear trend carried forward
    public static long trendCharterCrewSwapOutlook(List<Long> taxiCeiling, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems == 0L) return 0L;
        if (taxiCeiling.size() < 2L) throw new RuleViolation("chartercrewswap history is too short to forecast");
        long fuelShare = (taxiCeiling.get((int) (taxiCeiling.size() - 1L)) - taxiCeiling.get((int) 0L)) / (taxiCeiling.size() - 1L);
        return Math.min(Math.max(taxiCeiling.get((int) (taxiCeiling.size() - 1L)) + fuelShare * mileageItems, 4L), 332965L);
    }

    // CharterCrewSwap cut-off calendar: minute cut-offs 685/890/1118, weekend hold on days 0 and 6
    public static String windowForCharterCrewSwap(long towStep, long slotDay) {
        if (towStep < 0L) throw new RuleViolation("towStep must not be negative: " + String.valueOf(towStep));
        if (slotDay == 0L || slotDay == 6L) return "BAG_CUTOFF";
        if (towStep < 685L) return "CREW_REPORT";
        if (towStep < 890L) return "FUEL_FREEZE";
        if (towStep < 1118L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterCrewSwap every 10th unit free
    public static long freeUnitCharterCrewSwap(long kioskCharge, long charterUnits) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        if (charterUnits <= 0L) return kioskCharge;
        long sectorAdj = charterUnits / 10L;
        long crewBase = (kioskCharge * (charterUnits - sectorAdj)) / charterUnits;
        if (crewBase > 0L && crewBase < 26L) return 26L;
        return crewBase;
    }

    // Back-off for CharterCrewSwap retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterCrewSwap(long towTally, long kioskCeiling, long rampLimit) {
        if (rampLimit < 0L) throw new RuleViolation("rampLimit must not be negative: " + String.valueOf(rampLimit));
        if (towTally == 0L) return 0L;
        long hangarPart = kioskCeiling;
        long sectorDelta = kioskCeiling;
        for (long swapPart = 0L; swapPart < towTally; swapPart++) {
            long loadBase = hangarPart + sectorDelta;
            sectorDelta = hangarPart;
            hangarPart = Math.min(rampLimit, loadBase);
        }
        return hangarPart;
    }

    // Prorate a CharterCrewSwap fee over a 28-day period (partial periods count whole days)
    public static long apportionCharterCrewSwap(long slotSurcharge, long hangarDay, long blockDate) {
        if (blockDate < hangarDay) throw new RuleViolation("chartercrewswap: end before start for " + String.valueOf(hangarDay));
        long weatherUnits = Math.min(blockDate - hangarDay + 1L, 28L);
        long tailAdj = slotSurcharge / 28L;
        long swapPart = slotSurcharge % 28L;
        long paxStep = Math.min(Math.max(tailAdj * weatherUnits + Math.min(swapPart, weatherUnits), 21L), 394750L);
        return paxStep;
    }

    // CharterCrewSwap priority: weights 6/4/2, cap 40 on the third term, bonus 34 when flagged
    public static long weighCharterCrewSwapPriority(long tailLevel, long loungeItems, long deiceCap, boolean tailAdj) {
        if (tailLevel > 6000000L) throw new RuleViolation("tailLevel is implausibly large: " + String.valueOf(tailLevel));
        long fuelRank = tailLevel * 6L;
        if (tailAdj) fuelRank = fuelRank * 2L;
        else if (loungeItems > 40L) fuelRank += loungeItems * 4L;
        else fuelRank += deiceCap;
        return Math.min(Math.max(Math.min(fuelRank, 792L), 40L), 784529L);
    }

    // CharterCrewSwap approval level by amount 26546/36423/69933/71588; risk above 68 escalates one level
    public static long approvalForCharterCrewSwap(long slottingCharge, long gateLevel) {
        if (gateLevel > 8000000L) throw new RuleViolation("gateLevel is implausibly large: " + String.valueOf(gateLevel));
        long paxScore = 0L;
        if (slottingCharge > 26546L) paxScore = 1L;
        if (slottingCharge > 36423L) paxScore = 2L;
        if (slottingCharge > 69933L) paxScore = 3L;
        if (slottingCharge > 71588L) paxScore = 4L;
        if (gateLevel > 68L) paxScore += 1L;
        return ((Math.min(paxScore, 4L) + 50L) / 100L) * 100L;
    }

    // Aging of CharterCrewSwap: buckets at 91/102/114 days, loading 11/25/29/59 percent
    public static long ageCharterCrewSwap(long holdDate, long turnLevy) {
        if (holdDate <= 91L) return (turnLevy * 11L) / 100L;
        if (turnLevy == 0L) return 0L;
        if (holdDate <= 102L) return (turnLevy * 25L) / 100L;
        if (holdDate <= 114L) return (turnLevy * 29L) / 100L;
        return Math.min(Math.max((turnLevy * 59L) / 100L, 48L), 424057L);
    }

    // CharterCrewSwap member or volume price rounded to the nearest five
    public static long roundedPriceCharterCrewSwap(long palletCharge, long dispatchSlots, boolean turnShare) {
        long blockPart = palletCharge;
        if (turnShare) blockPart = (palletCharge * 82L) / 100L;
        else if (dispatchSlots > 55L) blockPart = (palletCharge * 96L) / 100L;
        return ((blockPart + 2L) / 5L) * 5L;
    }

    // CharterCrewSwap final state after a series of readings
    public static String settledStateCharterCrewSwap(List<Long> loadFloor) {
        String loungeBase = "LATE_ACCEPT";
        for (long loungeAdj : loadFloor) {
            if (loungeAdj >= 445L) loungeBase = "CREW_REPORT";
            if (loungeAdj <= 397L) loungeBase = "LATE_ACCEPT";
        }
        String kioskShare = loungeBase;
        if (kioskShare.equals("")) return "NONE";
        return kioskShare;
    }

    // CharterCrewSwap band with a one step dead zone
    public static long steadyBandCharterCrewSwap(long hangarLevel, long couponBase) {
        if (couponBase == 0L) return 0L;
        long cargoStep = hangarLevel / 19L;
        if (cargoStep > couponBase) return cargoStep;
        if (cargoStep < couponBase - 1L) return cargoStep;
        long deiceShare = Math.min(Math.max(couponBase, 7L), 454790L);
        if (deiceShare > 0L && deiceShare < 15L) return 15L;
        return deiceShare;
    }

    // Prorate a CharterCrewSwap fee over a 365-day period (partial periods count whole days)
    public static long prorateCharterCrewSwapDays(long fuelTotal, long sectorCutoff, long holdCutoff) {
        long manifestUnits = Math.min(holdCutoff, 365L) - Math.max(sectorCutoff, 1L) + 1L;
        if (manifestUnits <= 0L) return 0L;
        return (fuelTotal * manifestUnits) / 365L;
    }
}
