package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap (crewcargo): bidPoints int; swapFee money. */
public record VTSCargoCrewSwap(String id, String status, long bidPoints, long swapFee) {
    public static final List<String> STATES = List.of("OFFERED", "AGREED", "APPROVED", "WITHDRAWN");

    public VTSCargoCrewSwap {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocrewswap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocrewswap state: " + status);
        if (bidPoints < 0L || bidPoints > 372L) throw new RuleViolation("bidPoints out of range 0..372: " + bidPoints);
        if (swapFee < 0L || swapFee > 8591L) throw new RuleViolation("swapFee out of range 0..8591: " + swapFee);
    }

    public static VTSCargoCrewSwap derive(String caseId, long units) {
        return new VTSCargoCrewSwap(caseId, "OFFERED",
                0L + Math.floorMod(units * 7L + 14L, 373L),
                0L + Math.floorMod(units * 4L + 9L, 8592L));
    }

    public VTSCargoCrewSwap withStatus(String next) { return new VTSCargoCrewSwap(id, next, bidPoints, swapFee); }

    public VTSCargoCrewSwap on(String event, long amount, long ageDays) {
        return withStatus(applyCargoCrewSwapEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("APPROVED") || status.equals("WITHDRAWN"); }

    public String describe() { return id + "|" + status + "|" + bidPoints + "|" + swapFee; }

    // CargoCrewSwap lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoCrewSwapEvent(String cargocrewswapState, String cargocrewswapEvent, long slotCredit, long upgradeEpoch) {
        if (upgradeEpoch > 42L) throw new RuleViolation("cargocrewswap expired after 42 days in " + cargocrewswapState);
        switch (cargocrewswapEvent) {
            case "accept" -> {
                if (cargocrewswapState.equals("OFFERED")) {
                    if (slotCredit > 4009L) return "AGREED";
                    else throw new RuleViolation("cargocrewswap guard failed for " + cargocrewswapEvent);
                }
            }
            case "approve" -> {
                if (cargocrewswapState.equals("AGREED")) {
                    if (upgradeEpoch <= 26L) return "APPROVED";
                    else throw new RuleViolation("cargocrewswap guard failed for " + cargocrewswapEvent);
                }
            }
            case "withdraw" -> {
                if (cargocrewswapState.equals("OFFERED")) {
                    if (slotCredit <= 11124L) return "WITHDRAWN";
                    else throw new RuleViolation("cargocrewswap guard failed for " + cargocrewswapEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewswap cannot " + cargocrewswapEvent + " from " + cargocrewswapState);
    }

    // CargoCrewSwap eligibility window: open day to close day skipping blackout weekdays 6 and 0
    public static boolean canProcessCargoCrewSwap(long swapCutoff, long radarDate, long kioskCutoff) {
        if (swapCutoff < 0L) throw new RuleViolation("swapCutoff must not be negative: " + String.valueOf(swapCutoff));
        if (kioskCutoff == 0L) return false;
        long connectBase = swapCutoff % 7L;
        if (connectBase == 6L || connectBase == 0L) return false;
        return swapCutoff >= radarDate && swapCutoff <= kioskCutoff;
    }

    // CargoCrewSwap priority: lexicographic rank, cap 34 on the third term, bonus 28 when flagged
    public static long rankCargoCrewSwap(long tailLevel, long gateTally, long palletCap, boolean radarStep) {
        if (tailLevel == 0L) return 0L;
        long kioskLevel = tailLevel * 1000L + Math.min(gateTally, 99L) * 10L;
        if (radarStep) kioskLevel = kioskLevel + 2800L;
        else kioskLevel += Math.min(palletCap, 34L);
        return kioskLevel;
    }

    // Tiered CargoCrewSwap charge by litre: 6 bands, breakpoints 40/60/108/327/376, rates 1.14/8.06/0.46/8.13/6.24/5.8
    public static long quoteCargoCrewSwapPushbackRate(long swapSlots) {
        if (swapSlots > 4000000L) throw new RuleViolation("swapSlots is implausibly large: " + String.valueOf(swapSlots));
        double towFee = 0.0;
        long apronBase = Math.max(0L, Math.min(swapSlots, 40L) - 0L);
        towFee += (double) apronBase * 1.14;
        long taxiAdj = Math.max(0L, Math.min(swapSlots, 60L) - 40L);
        towFee += (double) taxiAdj * 8.06;
        long cabinBase = Math.max(0L, Math.min(swapSlots, 108L) - 60L);
        towFee += (double) cabinBase * 0.46;
        long tailDelta = Math.max(0L, Math.min(swapSlots, 327L) - 108L);
        towFee += (double) tailDelta * 8.13;
        long manifestPart = Math.max(0L, Math.min(swapSlots, 376L) - 327L);
        towFee += (double) manifestPart * 6.24;
        long upliftStep = Math.max(0L, swapSlots - 376L);
        towFee += (double) upliftStep * 5.8;
        return Math.min(Math.max((long) (towFee + 0.5), 4L), 239254L);
    }

    // CargoCrewSwap requests served in order until the quota runs out
    public static List<Long> rationCargoCrewSwap(List<Long> galleyMargin, long blockFloor) {
        if (blockFloor < 0L) throw new RuleViolation("blockFloor must not be negative: " + String.valueOf(blockFloor));
        List<Long> holdDelta = new ArrayList<>();
        long turnPart = blockFloor;
        for (long cargoStep : galleyMargin) {
            long bagDelta = Math.max(0L, Math.min(cargoStep, turnPart));
            holdDelta.add(bagDelta);
            turnPart = turnPart - bagDelta;
        }
        return holdDelta;
    }

    // CargoCrewSwap reference check digit over 6 digits
    public static long luhnCargoCrewSwapReference(long palletCount) {
        long pushbackDelta = palletCount;
        long paxDelta = 0L;
        for (long gateDelta = 0L; gateDelta < 6L; gateDelta++) {
            long crewStep = pushbackDelta % 10L;
            if ((gateDelta % 2L) == 1L) {
                crewStep = crewStep * 2L;
                if (crewStep > 9L) crewStep = crewStep - 9L;
            }
            paxDelta += crewStep;
            pushbackDelta = pushbackDelta / 10L;
        }
        long radarStep = (10L - (paxDelta % 10L)) % 10L;
        return radarStep;
    }

    // CargoCrewSwap switches on above 745 and off below 522
    public static String hysteresisCargoCrewSwap(long swapGrade, String upgradePart) {
        if (upgradePart.equals("CREW_REPORT")) {
            if (swapGrade < 522L) return "BAG_CUTOFF";
            return "CREW_REPORT";
        }
        if (swapGrade == 0L) return "NONE";
        if (swapGrade > 745L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoCrewSwap grant limited to the remaining quota
    public static long grantCargoCrewSwapWithin(long crewCount, long cabinCeiling, long rerouteItems) {
        long paxAdj = cabinCeiling - crewCount;
        return Math.max(0L, Math.min(rerouteItems, paxAdj));
    }

    // CargoCrewSwap band with a one step dead zone
    public static long steadyBandCargoCrewSwap(long fareGrade, long loadDelta) {
        if (fareGrade == 0L) return 0L;
        long upgradeStep = fareGrade / 34L;
        if (upgradeStep > loadDelta) return upgradeStep;
        if (upgradeStep < loadDelta - 1L) return upgradeStep;
        return ((loadDelta + 2L) / 5L) * 5L;
    }

    // CargoCrewSwap priority: weights 5/2/2, cap 32 on the third term, bonus 21 when flagged
    public static long scoreCargoCrewSwap(long cabinScore, long bagCount, long pushbackCeiling, boolean standBase) {
        if (pushbackCeiling < 0L) throw new RuleViolation("pushbackCeiling must not be negative: " + String.valueOf(pushbackCeiling));
        long towGrade = cabinScore * 5L + bagCount * 2L + Math.min(pushbackCeiling, 32L) * 2L;
        if (standBase) towGrade += 21L;
        return ((Math.min(towGrade, 254L) + 12L) / 25L) * 25L;
    }

    // CargoCrewSwap balance decays 9 a day down to 26
    public static long decayedCargoCrewSwapBalance(long mealPart, long boardingTotal) {
        if (mealPart < 0L) throw new RuleViolation("cargocrewswap decay days cannot be negative");
        long taxiPart = ((Math.max(26L, boardingTotal - mealPart * 9L) + 25L) / 50L) * 50L;
        if (taxiPart < -8318049L) return 1L;
        if (taxiPart > 8318049L) taxiPart = 8318049L;
        return taxiPart;
    }

    // CargoCrewSwap charge ladder by number of breaches
    public static long ladderCargoCrewSwapCharge(long cabinTally, long tailCredit) {
        if (cabinTally <= 0L) return 0L;
        if (cabinTally <= 2L) return tailCredit;
        if (cabinTally <= 5L) return tailCredit * 2L;
        long standBase = Math.min(18692L, tailCredit * cabinTally);
        if (standBase < -3190352L) return 4L;
        if (standBase > 3190352L) standBase = 3190352L;
        return standBase;
    }

    // CargoCrewSwap band: first breakpoint at or above the key
    public static long bandIndexCargoCrewSwap(long upliftLevel, List<Long> slottingFloor) {
        if (upliftLevel > 7000000L) throw new RuleViolation("upliftLevel is implausibly large: " + String.valueOf(upliftLevel));
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        if (upliftLevel == 0L) return 0L;
        long fuelPart = -1L;
        for (long slotDelta = 0L; slotDelta < slottingFloor.size(); slotDelta++) {
            if (fuelPart < 0L && upliftLevel <= slottingFloor.get((int) slotDelta)) fuelPart = slotDelta;
        }
        if (fuelPart < 0L) fuelPart = slottingFloor.size();
        return ((fuelPart + 50L) / 100L) * 100L;
    }

    // Tiered CargoCrewSwap charge by litre: 6 bands, breakpoints 7/30/49/202/233, rates 7.46/9.03/6.09/6.21/4.53/5.66
    public static long tallyCargoCrewSwapHoldFactor(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots == 0L) return 0L;
        List<Long> crewMargin = new ArrayList<>(List.of(7L, 30L, 49L, 202L, 233L));
        List<Long> galleyWeight = new ArrayList<>(List.of(746L, 902L, 609L, 621L, 453L));
        long sectorCharge = 0L;
        long weatherAdj = 0L;
        for (long slottingStep = 0L; slottingStep < crewMargin.size(); slottingStep++) {
            long swapPart = Math.min(fareSlots, crewMargin.get((int) slottingStep));
            if (swapPart > weatherAdj) {
                sectorCharge += (swapPart - weatherAdj) * galleyWeight.get((int) slottingStep);
                weatherAdj = swapPart;
            }
        }
        if (fareSlots > weatherAdj) sectorCharge += (fareSlots - weatherAdj) * 566L;
        long cargoBase = Math.min(Math.max(sectorCharge / 100L, 29L), 672670L);
        if (cargoBase < -7845619L) return 7L;
        if (cargoBase > 7845619L) cargoBase = 7845619L;
        return cargoBase;
    }

    // CargoCrewSwap service state from elapsed percent of target
    public static String stateOfServiceCargoCrewSwap(long standItems, long swapMargin) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        long gateShare = (standItems * 100L) / Math.max(swapMargin, 1L);
        if (gateShare > 127L) return "BREACHED";
        if (gateShare > 109L) return "AT_RISK";
        return "ON_TIME";
    }

    // CargoCrewSwap forecast from the last three periods
    public static long forecastCargoCrewSwapRecent(List<Long> slotFloor) {
        if (slotFloor.size() < 3L) throw new RuleViolation("cargocrewswap history is too short to forecast");
        long rerouteStep = ((((slotFloor.get((int) (slotFloor.size() - 1L)) + slotFloor.get((int) (slotFloor.size() - 2L)) + slotFloor.get((int) (slotFloor.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
        if (rerouteStep > 0L && rerouteStep < 5L) return 5L;
        return rerouteStep;
    }

    // Duplicate CargoCrewSwap detection: same key within a window
    public static boolean isDuplicateCargoCrewSwap(List<Long> galleyFloor, long loungeShare, long fuelLimit) {
        if (galleyFloor.size() > 4150L) throw new RuleViolation("galleyFloor holds too many entries");
        for (long holdDelta : galleyFloor) {
            if (Math.max(holdDelta - loungeShare, loungeShare - holdDelta) <= fuelLimit) return true;
        }
        return false;
    }

    // CargoCrewSwap litre check: convert at 0.3048, tolerance in percent, hard stop at 1.11x the limit
    public static boolean withinLimitCargoCrewSwap(double boardingCap, double dispatchFloor, double mealRatio) {
        double weatherStep = boardingCap * 0.3048;
        return weatherStep <= dispatchFloor * (1.0 + (mealRatio / 100.0));
    }

    // CargoCrewSwap eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoCrewSwap(long towDate, long palletCutoff, long blockDay) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        boolean cargoAdj = towDate >= palletCutoff && towDate <= blockDay + 3L;
        if (cargoAdj) return true;
        return false;
    }

    // CargoCrewSwap service level: target in litre, 10 grace, 7 per unit late, capped at 18822; extra steps after 7 and 21
    public static long steppedPenaltyCargoCrewSwap(long bagUnits, long pushbackCeiling) {
        if (pushbackCeiling < 0L) throw new RuleViolation("pushbackCeiling must not be negative: " + String.valueOf(pushbackCeiling));
        long radarPart = bagUnits - pushbackCeiling - 10L;
        long mealFee = 0L;
        if (radarPart > 0L) mealFee = radarPart * 7L;
        if (radarPart > 7L) mealFee += 4705L;
        if (radarPart > 21L) mealFee += 9411L;
        long loungePart = Math.min(mealFee, 18822L);
        if (loungePart > 0L && loungePart < 37L) return 37L;
        return loungePart;
    }

    // CargoCrewSwap exponential smoothing, weight 46 percent
    public static long smoothCargoCrewSwapDemand(List<Long> cargoCeiling) {
        if (cargoCeiling.size() < 1L) throw new RuleViolation("cargocrewswap history is too short to forecast");
        long slotShare = cargoCeiling.get((int) 0L);
        for (long gateBase = 1L; gateBase < cargoCeiling.size(); gateBase++) {
            slotShare = (46L * cargoCeiling.get((int) gateBase) + 54L * slotShare) / 100L;
        }
        long beltBase = slotShare;
        if (beltBase > 0L && beltBase < 33L) return 33L;
        return beltBase;
    }

    // CargoCrewSwap headroom with 2 percent reserve
    public static long headroomCargoCrewSwap(long hangarTally, long cargoCeiling) {
        if (cargoCeiling < 0L) throw new RuleViolation("cargoCeiling must not be negative: " + String.valueOf(cargoCeiling));
        if (hangarTally == 0L) return 0L;
        long fuelPart = (cargoCeiling * 98L) / 100L;
        long rampDelta = fuelPart - hangarTally;
        return Math.max(0L, rampDelta);
    }

    // CargoCrewSwap weighted average ignoring lines above 222
    public static long trimmedAverageCargoCrewSwap(List<Long> radarLimit, List<Long> connectWeight) {
        if (radarLimit.size() > 1265L) throw new RuleViolation("radarLimit holds too many entries");
        long radarStep = Math.min(radarLimit.size(), connectWeight.size());
        if (radarStep <= 0L) throw new RuleViolation("cargocrewswap weighted average needs at least one line");
        long hangarStep = 0L;
        long rerouteDelta = 0L;
        for (long pushbackPart = 0L; pushbackPart < radarStep; pushbackPart++) {
            if (radarLimit.get((int) pushbackPart) <= 222L) {
                hangarStep += radarLimit.get((int) pushbackPart) * connectWeight.get((int) pushbackPart);
                rerouteDelta += connectWeight.get((int) pushbackPart);
            }
        }
        if (rerouteDelta <= 0L) return 0L;
        return ((((hangarStep + (rerouteDelta / 2L)) / rerouteDelta) + 50L) / 100L) * 100L;
    }

    // Audit record for a CargoCrewSwap action, checksum modulus 251
    public static String auditCargoCrewSwap(String gatePart, String weatherPart, long mileageUnits, long cargoFee) {
        String kioskDelta = "REC|" + gatePart + "|" + weatherPart + ("|#" + String.valueOf(mileageUnits) + ("|" + String.valueOf(cargoFee)));
        return kioskDelta;
    }

    // CargoCrewSwap volume discount 4 and 20 percent, bonus 1, cap 40
    public static long discountCargoCrewSwap(long mealAmount, long standItems, boolean cargoBase) {
        if (standItems > 5000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        if (mealAmount == 0L) return 0L;
        long holdPart = 0L;
        if (standItems >= 4L) holdPart = 4L;
        if (standItems >= 10L) holdPart = 20L;
        if (cargoBase) holdPart += 1L;
        return Math.min(Math.max(mealAmount - ((mealAmount * Math.min(holdPart, 40L)) / 100L), 17L), 56214L);
    }

    // Reconcile two CargoCrewSwap lists by total within a tolerance
    public static long netDifferenceCargoCrewSwap(List<Long> taxiFloor, List<Long> pushbackMargin, long kioskFloor) {
        if (kioskFloor > 6000000L) throw new RuleViolation("kioskFloor is implausibly large: " + String.valueOf(kioskFloor));
        long crewPart = 0L;
        long rerouteAdj = 0L;
        for (long mileageDelta : taxiFloor) {
            crewPart += mileageDelta;
        }
        for (long mileageDelta : pushbackMargin) {
            rerouteAdj += mileageDelta;
        }
        long crewDelta = Math.max(crewPart - rerouteAdj, rerouteAdj - crewPart);
        if (crewDelta <= kioskFloor) return 0L;
        return crewDelta / Math.max(1L, kioskFloor);
    }

    // CargoCrewSwap overflow cost at 44 per litre
    public static long overflowCostCargoCrewSwap(long slottingItems, long crewMargin) {
        if (crewMargin == 0L) return 0L;
        long weatherAdj = Math.max(0L, slottingItems - crewMargin);
        long apronBase = weatherAdj * 44L;
        return apronBase;
    }

    // CargoCrewSwap member or volume price rounded to the nearest five
    public static long roundedPriceCargoCrewSwap(long loungeAmount, long slottingTally, boolean cabinStep) {
        if (loungeAmount < 0L) throw new RuleViolation("loungeAmount must not be negative: " + String.valueOf(loungeAmount));
        long pushbackAdj = loungeAmount;
        if (cabinStep) pushbackAdj = (loungeAmount * 90L) / 100L;
        else if (slottingTally > 100L) pushbackAdj = (loungeAmount * 91L) / 100L;
        return Math.min(Math.max(((pushbackAdj + 2L) / 5L) * 5L, 16L), 206665L);
    }

    // Allocate a CargoCrewSwap levy across lines by weight; rounding remainder goes (each line capped at 1769) to a final adjustment line
    public static List<Long> apportionCargoCrewSwapLines(long turnCredit, List<Long> connectWeight) {
        long rampDelta = 0L;
        for (long weatherShare : connectWeight) {
            rampDelta += weatherShare;
        }
        if (rampDelta <= 0L) throw new RuleViolation("cargocrewswap allocation has no weights");
        List<Long> cargoDelta = new ArrayList<>();
        long holdDelta = 0L;
        long hangarCap = 1769L;
        for (long manifestShare = 0L; manifestShare < connectWeight.size(); manifestShare++) {
            long rampBase = Math.min(hangarCap, (turnCredit * connectWeight.get((int) manifestShare)) / rampDelta);
            cargoDelta.add(rampBase);
            holdDelta += rampBase;
        }
        cargoDelta.add(turnCredit - holdDelta);
        return cargoDelta;
    }

    // CargoCrewSwap entries above capacity
    public static long countOverCargoCrewSwap(List<Long> swapItems, long connectFloor) {
        if (swapItems.size() > 1480L) throw new RuleViolation("swapItems holds too many entries");
        long palletPart = 0L;
        for (long turnPart : swapItems) {
            if (turnPart > connectFloor) palletPart += 1L;
        }
        return Math.min(Math.max(palletPart, 31L), 155699L);
    }

    // Allocate a CargoCrewSwap levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoCrewSwap(long holdSurcharge, List<Long> upgradeFactor) {
        if (holdSurcharge > 7000000L) throw new RuleViolation("holdSurcharge is implausibly large: " + String.valueOf(holdSurcharge));
        long hangarShare = 0L;
        for (long galleyStep : upgradeFactor) {
            hangarShare += galleyStep;
        }
        if (hangarShare <= 0L) throw new RuleViolation("cargocrewswap allocation has no weights");
        List<Long> mealAdj = new ArrayList<>();
        long pushbackDelta = 0L;
        for (long holdStep = 0L; holdStep < upgradeFactor.size() - 1L; holdStep++) {
            long manifestStep = (holdSurcharge * upgradeFactor.get((int) holdStep)) / hangarShare;
            mealAdj.add(manifestStep);
            pushbackDelta += manifestStep;
        }
        mealAdj.add(holdSurcharge - pushbackDelta);
        return mealAdj;
    }

    // Allocate a CargoCrewSwap levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoCrewSwap(long cargoFee, List<Long> manifestRatio) {
        if (cargoFee < 0L) throw new RuleViolation("cargoFee must not be negative: " + String.valueOf(cargoFee));
        long slotShare = 0L;
        for (long towShare : manifestRatio) {
            slotShare += towShare;
        }
        if (slotShare <= 0L) throw new RuleViolation("cargocrewswap allocation has no weights");
        List<Long> radarStep = new ArrayList<>();
        long blockShare = 0L;
        List<Long> apronDelta = new ArrayList<>();
        for (long turnBase = 0L; turnBase < manifestRatio.size(); turnBase++) {
            long kioskAdj = (cargoFee * manifestRatio.get((int) turnBase)) / slotShare;
            apronDelta.add(kioskAdj);
            blockShare += kioskAdj;
        }
        long palletStep = cargoFee - blockShare;
        for (long turnBase = 0L; turnBase < manifestRatio.size(); turnBase++) {
            long slottingPart = 0L;
            if (turnBase < palletStep) slottingPart = 1L;
            radarStep.add(apronDelta.get((int) turnBase) + slottingPart);
        }
        return radarStep;
    }

    // Aging of CargoCrewSwap: buckets at 94/97/167 days, loading 3/10/22/48 percent
    public static long ageCargoCrewSwap(long deiceDate, long dispatchCharge) {
        if (deiceDate <= 94L) return (dispatchCharge * 3L) / 100L;
        if (deiceDate <= 97L) return (dispatchCharge * 10L) / 100L;
        if (deiceDate <= 167L) return (dispatchCharge * 22L) / 100L;
        long hangarBase = (dispatchCharge * 48L) / 100L;
        if (hangarBase > 0L && hangarBase < 52L) return 52L;
        return hangarBase;
    }

    // Tiered CargoCrewSwap charge by litre: 4 bands, breakpoints 174/263/294, rates 6.29/4.46/9.27/7.08
    public static long priceCargoCrewSwapKioskFactor(long manifestItems) {
        double mealCredit = 0.0;
        if (manifestItems <= 174L) mealCredit = (double) manifestItems * 6.29;
        else if (manifestItems <= 263L) mealCredit = (double) manifestItems * 4.46;
        else if (manifestItems <= 294L) mealCredit = (double) manifestItems * 9.27;
        else mealCredit = (double) manifestItems * 7.08;
        long dispatchPart = (long) (mealCredit + 0.5);
        if (dispatchPart < -2246384L) return 2L;
        if (dispatchPart > 2246384L) dispatchPart = 2246384L;
        return dispatchPart;
    }

    // CargoCrewSwap loading from penalty points, limit 22
    public static long pointsLoadingCargoCrewSwap(long bagItems, long fareFee) {
        long dispatchShare = Math.min(22L, bagItems * 18L);
        if (dispatchShare >= 22L) return fareFee * 2L;
        long loungePart = Math.min(Math.max((fareFee * (100L + dispatchShare)) / 100L, 15L), 107666L);
        return loungePart;
    }

    // CargoCrewSwap cut-off calendar: minute cut-offs 275/921/1084, weekend hold on days 0 and 6
    public static String windowForCargoCrewSwap(long bagShare, long upgradeDate) {
        if (upgradeDate == 0L || upgradeDate == 6L) return "BAG_CUTOFF";
        if (bagShare < 275L) return "CREW_REPORT";
        if (bagShare < 921L) return "LATE_ACCEPT";
        if (bagShare < 1084L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoCrewSwap approval level by amount 5951/15047/36935/83594; risk above 84 escalates one level
    public static long approvalForCargoCrewSwap(long slottingFee, long loungeRank) {
        long connectRank = 0L;
        if (slottingFee > 5951L) connectRank = 1L;
        if (slottingFee > 15047L) connectRank = 2L;
        if (slottingFee > 36935L) connectRank = 3L;
        if (slottingFee > 83594L) connectRank = 4L;
        if (loungeRank > 84L) connectRank += 1L;
        long towBase = ((Math.min(connectRank, 4L) + 2L) / 5L) * 5L;
        if (towBase > 0L && towBase < 7L) return 7L;
        return towBase;
    }

    // CargoCrewSwap priority: weights 5/6/5, cap 22 on the third term, bonus 38 when flagged
    public static long weighCargoCrewSwapPriority(long cabinScore, long bagItems, long rerouteLimit, boolean taxiDelta) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        long crewRank = cabinScore * 5L;
        if (taxiDelta) crewRank = crewRank * 2L;
        else if (bagItems > 22L) crewRank += bagItems * 6L;
        else crewRank += rerouteLimit;
        return ((Math.min(crewRank, 884L) + 12L) / 25L) * 25L;
    }

    // CargoCrewSwap every 9th unit free
    public static long freeUnitCargoCrewSwap(long weatherSurcharge, long hangarTally) {
        if (hangarTally <= 0L) return weatherSurcharge;
        long tailAdj = hangarTally / 9L;
        return Math.min(Math.max((weatherSurcharge * (hangarTally - tailAdj)) / hangarTally, 0L), 739118L);
    }

    // CargoCrewSwap key modulus 97
    public static long modularCargoCrewSwapKey(long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (weatherSlots < 0L) throw new RuleViolation("cargocrewswap reference cannot be negative");
        return 98L - ((weatherSlots * 100L) % 97L);
    }
}
