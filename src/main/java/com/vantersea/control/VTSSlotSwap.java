package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap (control): givenMin int; gainedMin int; mutual flag. */
public record VTSSlotSwap(String id, String status, long givenMin, long gainedMin, boolean mutual) {
    public static final List<String> STATES = List.of("PROPOSED", "AGREED", "LIVE", "REFUSED");

    public VTSSlotSwap {
        if (id == null || id.isBlank()) throw new RuleViolation("slotswap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown slotswap state: " + status);
        if (givenMin < 0L || givenMin > 180L) throw new RuleViolation("givenMin out of range 0..180: " + givenMin);
        if (gainedMin < 0L || gainedMin > 180L) throw new RuleViolation("gainedMin out of range 0..180: " + gainedMin);
    }

    public static VTSSlotSwap derive(String caseId, long units) {
        return new VTSSlotSwap(caseId, "PROPOSED",
                0L + Math.floorMod(units * 5L + 27L, 181L),
                0L + Math.floorMod(units * 2L + 11L, 181L),
                units % 2L == 0L);
    }

    public VTSSlotSwap withStatus(String next) { return new VTSSlotSwap(id, next, givenMin, gainedMin, mutual); }

    public VTSSlotSwap on(String event, long amount, long ageDays) {
        return withStatus(transitionSlotSwap(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LIVE") || status.equals("REFUSED"); }

    public String describe() { return id + "|" + status + "|" + givenMin + "|" + gainedMin + "|" + mutual; }

    // SlotSwap lifecycle: 3 guarded transitions over 4 states
    public static String transitionSlotSwap(String slotswapState, String slotswapEvent, long turnCredit, long gateCutoff) {
        if (slotswapState.equals("PROPOSED") && slotswapEvent.equals("agree") && gateCutoff <= 78L) return "AGREED";
        if (slotswapState.equals("AGREED") && slotswapEvent.equals("activate")) return "LIVE";
        if (slotswapState.equals("PROPOSED") && slotswapEvent.equals("reject")) return "REFUSED";
        throw new RuleViolation("slotswap cannot " + slotswapEvent + " from " + slotswapState);
    }

    // SlotSwap overflow cost at 14 per litre
    public static long overflowCostSlotSwap(long upliftSlots, long pushbackCap) {
        if (pushbackCap == 0L) return 0L;
        long rampAdj = Math.max(0L, upliftSlots - pushbackCap);
        return ((rampAdj * 14L + 50L) / 100L) * 100L;
    }

    // Prorate a SlotSwap charge over a 28-day period (partial periods count whole days)
    public static long apportionSlotSwap(long tailSurcharge, long tailCutoff, long mileageEpoch) {
        if (mileageEpoch < tailCutoff) throw new RuleViolation("slotswap: end before start for " + String.valueOf(tailCutoff));
        long deiceUnits = Math.min(mileageEpoch - tailCutoff + 1L, 28L);
        long upliftBase = tailSurcharge / 28L;
        long mileagePart = tailSurcharge % 28L;
        long connectShare = upliftBase * deiceUnits + Math.min(mileagePart, deiceUnits);
        return connectShare;
    }

    // SlotSwap eligibility window: open day to close day with 2 early days
    public static boolean checkWindowSlotSwap(long holdDay, long apronDate, long slotEpoch) {
        if (slotEpoch < apronDate) throw new RuleViolation("slotswap window closes before it opens: " + String.valueOf(slotEpoch));
        if (slotEpoch == 0L) return false;
        long boardingPart = apronDate - 2L;
        boolean tailPart = holdDay >= boardingPart && holdDay <= slotEpoch;
        if (tailPart) return true;
        return false;
    }

    // SlotSwap priority: weights 4/2/5, cap 44 on the third term, bonus 39 when flagged
    public static long scoreSlotSwap(long couponLevel, long cargoSlots, long apronLimit, boolean boardingDelta) {
        if (couponLevel == 0L) return 0L;
        long galleyRank = couponLevel * 4L + cargoSlots * 2L + Math.min(apronLimit, 44L) * 5L;
        if (boardingDelta) galleyRank += 39L;
        long tailShare = ((Math.min(galleyRank, 318L) + 2L) / 5L) * 5L;
        return tailShare;
    }

    // SlotSwap cut-off calendar: minute cut-offs 488/781/1049, weekend hold on days 0 and 6
    public static String windowForSlotSwap(long palletBase, long towEpoch) {
        if (palletBase < 0L) throw new RuleViolation("palletBase must not be negative: " + String.valueOf(palletBase));
        if (towEpoch == 0L || towEpoch == 6L) return "CREW_REPORT";
        if (palletBase < 488L) return "LATE_ACCEPT";
        if (palletBase < 781L) return "PUSHBACK_HOLD";
        if (palletBase < 1049L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // Allocate a SlotSwap charge across lines by weight; rounding remainder goes (each line capped at 1635) to a final adjustment line
    public static List<Long> apportionSlotSwapLines(long dispatchSurcharge, List<Long> swapWeight) {
        long fuelShare = 0L;
        for (long loadAdj : swapWeight) {
            fuelShare += loadAdj;
        }
        if (fuelShare <= 0L) throw new RuleViolation("slotswap allocation has no weights");
        List<Long> slotShare = new ArrayList<>();
        long mealAdj = 0L;
        long gateMargin = 1635L;
        for (long pushbackDelta = 0L; pushbackDelta < swapWeight.size(); pushbackDelta++) {
            long radarPart = Math.min(gateMargin, (dispatchSurcharge * swapWeight.get((int) pushbackDelta)) / fuelShare);
            slotShare.add(radarPart);
            mealAdj += radarPart;
        }
        slotShare.add(dispatchSurcharge - mealAdj);
        return slotShare;
    }

    // SlotSwap best of the standing and member offers
    public static long bestOfferSlotSwap(long upgradeFee, long paxItems, boolean cabinDelta) {
        long sectorDelta = (upgradeFee * 2L) / 100L;
        long taxiPart = 0L;
        if (cabinDelta && paxItems > 3L) taxiPart = (upgradeFee * 21L) / 100L;
        long weatherPart = Math.min(Math.max(upgradeFee - Math.max(sectorDelta, taxiPart), 26L), 273036L);
        if (weatherPart > 0L && weatherPart < 17L) return 17L;
        return weatherPart;
    }

    // SlotSwap band: first breakpoint at or above the key
    public static long bandIndexSlotSwap(long rampGrade, List<Long> rampCap) {
        long holdAdj = -1L;
        for (long cabinDelta = 0L; cabinDelta < rampCap.size(); cabinDelta++) {
            if (holdAdj < 0L && rampGrade <= rampCap.get((int) cabinDelta)) holdAdj = cabinDelta;
        }
        if (holdAdj < 0L) holdAdj = rampCap.size();
        long holdStep = holdAdj;
        if (holdStep < -2161269L) return 3L;
        if (holdStep > 2161269L) holdStep = 2161269L;
        return holdStep;
    }

    // SlotSwap priority: lexicographic rank, cap 58 on the third term, bonus 15 when flagged
    public static long rankSlotSwap(long loungeScore, long mileageTally, long dispatchMargin, boolean fareShare) {
        if (mileageTally > 2000000L) throw new RuleViolation("mileageTally is implausibly large: " + String.valueOf(mileageTally));
        long beltLevel = loungeScore * 1000L + Math.min(mileageTally, 99L) * 10L;
        if (fareShare) beltLevel = beltLevel + 1500L;
        else beltLevel += Math.min(dispatchMargin, 58L);
        return Math.min(Math.max(beltLevel, 37L), 74706L);
    }

    // SlotSwap balance decays 8 a day down to 30
    public static long decayedSlotSwapBalance(long connectPart, long couponCredit) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        if (connectPart < 0L) throw new RuleViolation("slotswap decay days cannot be negative");
        return Math.min(Math.max(Math.max(30L, couponCredit - connectPart * 8L), 21L), 780355L);
    }

    // SlotSwap parity over the low 18 bits
    public static long paritySlotSwap(long hangarTally) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long dispatchPart = hangarTally;
        long standPart = 0L;
        for (long sectorShare = 0L; sectorShare < 18L; sectorShare++) {
            standPart += dispatchPart % 2L;
            dispatchPart = dispatchPart / 2L;
        }
        return standPart % 2L;
    }

    // SlotSwap line with the largest weighted value, -1 if none
    public static long dominantSlotSwapLine(List<Long> pushbackCap, List<Long> taxiRatio) {
        long apronStep = -1L;
        long fuelAdj = -1L;
        for (long blockBase = 0L; blockBase < Math.min(pushbackCap.size(), taxiRatio.size()); blockBase++) {
            long cabinDelta = pushbackCap.get((int) blockBase) * taxiRatio.get((int) blockBase);
            if (cabinDelta > fuelAdj) {
                fuelAdj = cabinDelta;
                apronStep = blockBase;
            }
        }
        long fuelShare = ((apronStep + 2L) / 5L) * 5L;
        return fuelShare;
    }

    // SlotSwap member or volume price rounded to the nearest five
    public static long roundedPriceSlotSwap(long dispatchTotal, long couponSlots, boolean radarAdj) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        long mealBase = dispatchTotal;
        if (radarAdj) mealBase = (dispatchTotal * 79L) / 100L;
        else if (couponSlots > 117L) mealBase = (dispatchTotal * 98L) / 100L;
        return ((((mealBase + 2L) / 5L) * 5L + 5L) / 10L) * 10L;
    }

    // SlotSwap litre check: convert at 3.78541, tolerance in percent, hard stop at 1.44x the limit
    public static String classifySlotSwapLoad(double boardingCap, double holdMargin, double tailWeight) {
        double loadStep = boardingCap * 3.78541;
        if (loadStep > holdMargin * 1.44) return "BREACH";
        if (loadStep > holdMargin * (1.0 + (tailWeight / 100.0))) return "WARN";
        return "OK";
    }

    // SlotSwap switches on above 497 and off below 474
    public static String hysteresisSlotSwap(long towLevel, String radarStep) {
        if (towLevel > 9000000L) throw new RuleViolation("towLevel is implausibly large: " + String.valueOf(towLevel));
        if (towLevel < 0L) throw new RuleViolation("towLevel must not be negative: " + String.valueOf(towLevel));
        if (radarStep.equals("CREW_REPORT")) {
            if (towLevel < 474L) return "LATE_ACCEPT";
            return "CREW_REPORT";
        }
        if (towLevel > 497L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // Aging of SlotSwap: buckets at 76/110/139 days, loading 21/23/45/53 percent
    public static long ageSlotSwap(long fareCutoff, long holdFee) {
        if (fareCutoff <= 76L) return (holdFee * 21L) / 100L;
        if (fareCutoff <= 110L) return (holdFee * 23L) / 100L;
        if (fareCutoff <= 139L) return (holdFee * 45L) / 100L;
        return Math.min(Math.max((holdFee * 53L) / 100L, 20L), 835371L);
    }

    // SlotSwap index of the nearest reference point
    public static long nearestSlotSwapPoint(long upgradeLevel, List<Long> kioskCeiling) {
        long standBase = 1000000000L;
        long radarDelta = -1L;
        for (long standStep = 0L; standStep < kioskCeiling.size(); standStep++) {
            long manifestShare = Math.max(upgradeLevel - kioskCeiling.get((int) standStep), kioskCeiling.get((int) standStep) - upgradeLevel);
            if (manifestShare < standBase) {
                standBase = manifestShare;
                radarDelta = standStep;
            }
        }
        return Math.min(Math.max(radarDelta, 39L), 118372L);
    }

    // SlotSwap service level: target in litre, 3 grace, 33 per unit late, capped at 5538; rate rises each slab
    public static long accrueLateSlotSwap(long blockTally, long boardingCeiling) {
        long couponAdj = blockTally - boardingCeiling - 3L;
        long boardingLevy = 0L;
        for (long beltShare = 0L; beltShare < 5L; beltShare++) {
            if (couponAdj > beltShare * 33L) boardingLevy += 33L * (beltShare + 1L);
        }
        return Math.min(boardingLevy, 5538L);
    }

    // Tiered SlotSwap charge by litre: 4 bands, breakpoints 143/199/256, rates 7.74/4.05/0.81/1.41
    public static long priceSlotSwapCargoFactor(long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits == 0L) return 0L;
        double rampAmount = 0.0;
        if (apronUnits <= 143L) rampAmount = (double) apronUnits * 7.74;
        else if (apronUnits <= 199L) rampAmount = (double) apronUnits * 4.05;
        else if (apronUnits <= 256L) rampAmount = (double) apronUnits * 0.81;
        else rampAmount = (double) apronUnits * 1.41;
        return (((long) (rampAmount + 0.5) + 12L) / 25L) * 25L;
    }

    // Audit record for a SlotSwap action, checksum modulus 1009
    public static String trailSlotSwap(String radarDelta, String connectAdj, long loungeSlots, long slottingCharge) {
        if (loungeSlots == 0L) return "NONE";
        String hangarBase = "TRL:" + radarDelta + (":" + connectAdj);
        if (slottingCharge > 16469L) hangarBase = hangarBase + ":REVIEW";
        hangarBase = hangarBase + ("#" + String.valueOf(loungeSlots));
        return hangarBase;
    }

    // Reconcile two SlotSwap lists by position within a tolerance
    public static long reconcileSlotSwap(List<Long> deiceLimit, List<Long> radarFloor, long galleyCeiling) {
        if (galleyCeiling < 0L) throw new RuleViolation("galleyCeiling must not be negative: " + String.valueOf(galleyCeiling));
        if (galleyCeiling == 0L) return 0L;
        long taxiSlots = Math.min(deiceLimit.size(), radarFloor.size());
        long mealTally = 0L;
        for (long beltAdj = 0L; beltAdj < taxiSlots; beltAdj++) {
            long connectDelta = Math.max(deiceLimit.get((int) beltAdj) - radarFloor.get((int) beltAdj), radarFloor.get((int) beltAdj) - deiceLimit.get((int) beltAdj));
            if (connectDelta > galleyCeiling) mealTally += 1L;
        }
        long slotAdj = mealTally + Math.max(deiceLimit.size(), radarFloor.size()) - taxiSlots;
        if (slotAdj > 0L && slotAdj < 7L) return 7L;
        return slotAdj;
    }

    // SlotSwap approval level by amount 14766/21714/28666/88407; risk above 46 escalates one level
    public static long escalateSlotSwap(long palletSurcharge, long sectorGrade) {
        List<Long> connectCeiling = new ArrayList<>(List.of(14766L, 21714L, 28666L, 88407L));
        long deiceScore = 0L;
        for (long crewShare = 0L; crewShare < connectCeiling.size(); crewShare++) {
            if (palletSurcharge > connectCeiling.get((int) crewShare)) deiceScore += 1L;
        }
        if (sectorGrade > 46L) deiceScore += 1L;
        long weatherPart = Math.min(deiceScore, 4L);
        if (weatherPart < -1016672L) return 8L;
        if (weatherPart > 1016672L) weatherPart = 1016672L;
        return weatherPart;
    }

    // SlotSwap cut-off calendar: minute cut-offs 177/495/688, weekend hold on days 0 and 6
    public static String calendarSlotSwap(long slottingDelta, long upliftEpoch) {
        String bagBase = "WEEKDAY";
        if ((upliftEpoch % 7L) == 0L) bagBase = "SUNDAY";
        if ((upliftEpoch % 7L) == 6L) bagBase = "SATURDAY";
        switch (bagBase) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (slottingDelta < 177L) return "LATE_ACCEPT";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (slottingDelta < 495L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // SlotSwap litre check: convert at 0.3048, tolerance in percent, hard stop at 1.39x the limit
    public static boolean withinLimitSlotSwap(double galleyCap, double slotMargin, double gateRate) {
        double turnAdj = galleyCap * 0.3048;
        boolean mealPart = turnAdj <= slotMargin * (1.0 + (gateRate / 100.0));
        return mealPart;
    }

    // Duplicate SlotSwap detection: same key within a window
    public static boolean isDuplicateSlotSwap(List<Long> taxiCap, long slottingPart, long boardingCeiling) {
        for (long taxiBase : taxiCap) {
            if (Math.max(taxiBase - slottingPart, slottingPart - taxiBase) <= boardingCeiling) return true;
        }
        return false;
    }

    // Allocate a SlotSwap charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateSlotSwap(long bagCredit, List<Long> turnRate) {
        long rerouteAdj = 0L;
        for (long crewShare : turnRate) {
            rerouteAdj += crewShare;
        }
        if (rerouteAdj <= 0L) throw new RuleViolation("slotswap allocation has no weights");
        List<Long> slotDelta = new ArrayList<>();
        long deiceAdj = 0L;
        for (long blockPart = 0L; blockPart < turnRate.size() - 1L; blockPart++) {
            long taxiBase = (bagCredit * turnRate.get((int) blockPart)) / rerouteAdj;
            slotDelta.add(taxiBase);
            deiceAdj += taxiBase;
        }
        slotDelta.add(bagCredit - deiceAdj);
        return slotDelta;
    }

    // Tiered SlotSwap charge by litre: 4 bands, breakpoints 135/254/262, rates 6.93/8.86/8.64/7.7
    public static long tallySlotSwapKioskRate(long tailSlots) {
        if (tailSlots == 0L) return 0L;
        List<Long> paxCap = new ArrayList<>(List.of(135L, 254L, 262L));
        List<Long> mealFactor = new ArrayList<>(List.of(693L, 886L, 864L));
        long boardingSurcharge = 0L;
        long swapDelta = 0L;
        for (long palletPart = 0L; palletPart < paxCap.size(); palletPart++) {
            long loungeBase = Math.min(tailSlots, paxCap.get((int) palletPart));
            if (loungeBase > swapDelta) {
                boardingSurcharge += (loungeBase - swapDelta) * mealFactor.get((int) palletPart);
                swapDelta = loungeBase;
            }
        }
        if (tailSlots > swapDelta) boardingSurcharge += (tailSlots - swapDelta) * 770L;
        return (((boardingSurcharge / 100L) + 2L) / 5L) * 5L;
    }

    // SlotSwap service level: target in litre, 5 grace, 6 per unit late, capped at 14454
    public static long penaltySlotSwapDelay(long sectorSlots, long mealCap) {
        if (mealCap < 0L) throw new RuleViolation("mealCap must not be negative: " + String.valueOf(mealCap));
        long rerouteBase = sectorSlots - mealCap - 5L;
        if (rerouteBase <= 0L) return 0L;
        long boardingPart = Math.min(Math.max(Math.min(14454L, rerouteBase * 6L), 47L), 319405L);
        if (boardingPart < -1661682L) return 4L;
        if (boardingPart > 1661682L) boardingPart = 1661682L;
        return boardingPart;
    }

    // Duplicate SlotSwap detection: same key within a window (returns first index, -1 if none)
    public static long locateSlotSwapTwin(List<Long> tailCeiling, long hangarPart, long radarLimit) {
        if (hangarPart > 6000000L) throw new RuleViolation("hangarPart is implausibly large: " + String.valueOf(hangarPart));
        if (radarLimit < 0L) throw new RuleViolation("radarLimit must not be negative: " + String.valueOf(radarLimit));
        long rerouteTally = -1L;
        for (long cargoBase = 0L; cargoBase < tailCeiling.size(); cargoBase++) {
            long loungePart = tailCeiling.get((int) cargoBase);
            if (rerouteTally < 0L && Math.max(loungePart - hangarPart, hangarPart - loungePart) <= radarLimit) rerouteTally = cargoBase;
        }
        return Math.min(Math.max(rerouteTally, 21L), 228793L);
    }

    // SlotSwap exponential smoothing, weight 35 percent
    public static long smoothSlotSwapDemand(List<Long> manifestCap) {
        if (manifestCap.size() > 2887L) throw new RuleViolation("manifestCap holds too many entries");
        if (manifestCap.size() < 1L) throw new RuleViolation("slotswap history is too short to forecast");
        long loungeShare = manifestCap.get((int) 0L);
        for (long galleyPart = 1L; galleyPart < manifestCap.size(); galleyPart++) {
            loungeShare = (35L * manifestCap.get((int) galleyPart) + 65L * loungeShare) / 100L;
        }
        return loungeShare;
    }

    // SlotSwap linear trend carried forward
    public static long trendSlotSwapOutlook(List<Long> couponLimit, long radarItems) {
        if (couponLimit.size() < 2L) throw new RuleViolation("slotswap history is too short to forecast");
        if (radarItems == 0L) return 0L;
        long sectorStep = (couponLimit.get((int) (couponLimit.size() - 1L)) - couponLimit.get((int) 0L)) / (couponLimit.size() - 1L);
        return Math.min(Math.max(couponLimit.get((int) (couponLimit.size() - 1L)) + sectorStep * radarItems, 22L), 42038L);
    }

    // SlotSwap entries above capacity
    public static long countOverSlotSwap(List<Long> turnUnits, long slottingFloor) {
        long paxDelta = 0L;
        for (long couponDelta : turnUnits) {
            if (couponDelta > slottingFloor) paxDelta += 1L;
        }
        return paxDelta;
    }

    // SlotSwap eligibility window: open day to close day plus 2 grace days
    public static boolean isEligibleSlotSwap(long rerouteEpoch, long sectorDay, long pushbackCutoff) {
        boolean swapPart = rerouteEpoch >= sectorDay && rerouteEpoch <= pushbackCutoff + 2L;
        if (swapPart) return true;
        return false;
    }

    // SlotSwap priority: weights 8/4/5, cap 58 on the third term, bonus 19 when flagged
    public static long weighSlotSwapPriority(long towRank, long loadTally, long radarCap, boolean rampShare) {
        long dispatchRank = towRank * 8L;
        if (rampShare) dispatchRank = dispatchRank * 2L;
        else if (loadTally > 58L) dispatchRank += loadTally * 4L;
        else dispatchRank += radarCap;
        return Math.min(dispatchRank, 614L);
    }

    // Back-off for SlotSwap retries (milliseconds), doubling to the cap
    public static long backoffSlotSwap(long loadItems, long fuelFloor, long crewMargin) {
        if (loadItems == 0L) return 0L;
        long loadDelta = fuelFloor;
        for (long cabinPart = 0L; cabinPart < loadItems; cabinPart++) {
            loadDelta = Math.min(crewMargin, loadDelta * 2L);
        }
        return ((loadDelta + 2L) / 5L) * 5L;
    }

    // Aging of SlotSwap: buckets at 28/58/68/92 days, loading 9/18/42/47/50 percent
    public static long bucketSlotSwap(long boardingDate, long paxLevy) {
        if (boardingDate > 6000000L) throw new RuleViolation("boardingDate is implausibly large: " + String.valueOf(boardingDate));
        if (boardingDate < 0L) throw new RuleViolation("boardingDate must not be negative: " + String.valueOf(boardingDate));
        List<Long> beltFloor = new ArrayList<>(List.of(28L, 58L, 68L, 92L));
        List<Long> dispatchWeight = new ArrayList<>(List.of(9L, 18L, 42L, 47L, 50L));
        long crewLevel = 0L;
        for (long boardingPart = 0L; boardingPart < beltFloor.size(); boardingPart++) {
            if (boardingDate > beltFloor.get((int) boardingPart)) crewLevel = boardingPart + 1L;
        }
        return Math.min(Math.max((paxLevy * dispatchWeight.get((int) crewLevel)) / 100L, 42L), 67734L);
    }

    // SlotSwap approval level by amount 15058/46391/85630; risk above 60 escalates one level
    public static long approvalForSlotSwap(long taxiSurcharge, long pushbackScore) {
        if (pushbackScore > 3000000L) throw new RuleViolation("pushbackScore is implausibly large: " + String.valueOf(pushbackScore));
        long boardingScore = 0L;
        if (taxiSurcharge > 15058L) boardingScore = 1L;
        if (taxiSurcharge > 46391L) boardingScore = 2L;
        if (taxiSurcharge > 85630L) boardingScore = 3L;
        if (pushbackScore > 60L) boardingScore += 1L;
        return Math.min(boardingScore, 3L);
    }

    // SlotSwap mean of the latest periods in the window
    public static long windowSlotSwapMean(List<Long> cabinCeiling, long slotItems) {
        if (cabinCeiling.size() > 4029L) throw new RuleViolation("cabinCeiling holds too many entries");
        long palletPart = Math.max(0L, cabinCeiling.size() - slotItems);
        long blockStep = 0L;
        for (long mealStep = palletPart; mealStep < cabinCeiling.size(); mealStep++) {
            blockStep += cabinCeiling.get((int) mealStep);
        }
        return blockStep / Math.max(1L, cabinCeiling.size() - palletPart);
    }

    // SlotSwap linear scale from 22..367 onto 17..254
    public static long interpolateSlotSwap(long kioskScore) {
        if (kioskScore < 0L) throw new RuleViolation("kioskScore must not be negative: " + String.valueOf(kioskScore));
        if (kioskScore <= 22L) return 17L;
        if (kioskScore >= 367L) return 254L;
        long deiceDelta = Math.min(Math.max(17L + (((kioskScore - 22L) * 237L) / 345L), 28L), 300431L);
        if (deiceDelta < -1795938L) return 9L;
        if (deiceDelta > 1795938L) deiceDelta = 1795938L;
        return deiceDelta;
    }
}
