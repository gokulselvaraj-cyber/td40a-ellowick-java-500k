package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit (loungecharter): dwellMin int; guestCount int. */
public record VTSCharterLoungeVisit(String id, String status, long dwellMin, long guestCount) {
    public static final List<String> STATES = List.of("ARRIVED", "INSIDE", "LEFT");

    public VTSCharterLoungeVisit {
        if (id == null || id.isBlank()) throw new RuleViolation("charterloungevisit id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterloungevisit state: " + status);
        if (dwellMin < 5L || dwellMin > 301L) throw new RuleViolation("dwellMin out of range 5..301: " + dwellMin);
        if (guestCount < 0L || guestCount > 5L) throw new RuleViolation("guestCount out of range 0..5: " + guestCount);
    }

    public static VTSCharterLoungeVisit derive(String caseId, long units) {
        return new VTSCharterLoungeVisit(caseId, "ARRIVED",
                5L + Math.floorMod(units * 4L + 11L, 297L),
                0L + Math.floorMod(units * 8L + 1L, 6L));
    }

    public VTSCharterLoungeVisit withStatus(String next) { return new VTSCharterLoungeVisit(id, next, dwellMin, guestCount); }

    public VTSCharterLoungeVisit on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterLoungeVisit(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LEFT"); }

    public String describe() { return id + "|" + status + "|" + dwellMin + "|" + guestCount; }

    // CharterLoungeVisit lifecycle: 2 guarded transitions over 3 states
    public static String advanceCharterLoungeVisit(String charterloungevisitState, String charterloungevisitEvent, long palletCharge, long dispatchDay) {
        switch (charterloungevisitState) {
            case "ARRIVED" -> {
                if (charterloungevisitEvent.equals("admit")) {
                    if (palletCharge > 19165L) return "INSIDE";
                    else throw new RuleViolation("charterloungevisit guard failed for " + charterloungevisitEvent);
                }
            }
            case "INSIDE" -> {
                if (charterloungevisitEvent.equals("depart")) return "LEFT";
            }
            default -> {
            }
        }
        throw new RuleViolation("charterloungevisit cannot " + charterloungevisitEvent + " from " + charterloungevisitState);
    }

    // CharterLoungeVisit priority: lexicographic rank, cap 24 on the third term, bonus 13 when flagged
    public static long rankCharterLoungeVisit(long mealGrade, long loadItems, long boardingFloor, boolean mileageAdj) {
        long dispatchRank = mealGrade * 1000L + Math.min(loadItems, 99L) * 10L;
        if (mileageAdj) dispatchRank = dispatchRank + 1300L;
        else dispatchRank += Math.min(boardingFloor, 24L);
        long boardingBase = Math.min(Math.max(dispatchRank, 31L), 626920L);
        if (boardingBase > 0L && boardingBase < 8L) return 8L;
        return boardingBase;
    }

    // CharterLoungeVisit balance decays 2 a day down to 98
    public static long decayedCharterLoungeVisitBalance(long cabinStep, long fareCharge) {
        if (cabinStep > 7000000L) throw new RuleViolation("cabinStep is implausibly large: " + String.valueOf(cabinStep));
        if (cabinStep < 0L) throw new RuleViolation("cabinStep must not be negative: " + String.valueOf(cabinStep));
        if (cabinStep < 0L) throw new RuleViolation("charterloungevisit decay days cannot be negative");
        return Math.max(98L, fareCharge - cabinStep * 2L);
    }

    // Tiered CharterLoungeVisit charge by seat: 4 bands, breakpoints 116/260/283, rates 2.45/0.78/9.25/7.22
    public static long priceCharterLoungeVisitLoadRate(long charterSlots) {
        double mileageCredit = 0.0;
        if (charterSlots <= 116L) mileageCredit = (double) charterSlots * 2.45;
        else if (charterSlots <= 260L) mileageCredit = (double) charterSlots * 0.78;
        else if (charterSlots <= 283L) mileageCredit = (double) charterSlots * 9.25;
        else mileageCredit = (double) charterSlots * 7.22;
        return (((long) (mileageCredit + 0.5) + 50L) / 100L) * 100L;
    }

    // CharterLoungeVisit best of the standing and member offers
    public static long bestOfferCharterLoungeVisit(long fuelCharge, long loungeUnits, boolean upliftDelta) {
        long mileageShare = (fuelCharge * 8L) / 100L;
        long loungeDelta = 0L;
        if (upliftDelta && loungeUnits > 90L) loungeDelta = (fuelCharge * 22L) / 100L;
        long boardingShare = fuelCharge - Math.max(mileageShare, loungeDelta);
        return boardingShare;
    }

    // CharterLoungeVisit loading from penalty points, limit 72
    public static long pointsLoadingCharterLoungeVisit(long mileageTally, long galleyLevy) {
        long kioskDelta = Math.min(72L, mileageTally * 7L);
        if (kioskDelta >= 72L) return galleyLevy * 2L;
        return ((((galleyLevy * (100L + kioskDelta)) / 100L) + 12L) / 25L) * 25L;
    }

    // Audit record for a CharterLoungeVisit action, checksum modulus 251
    public static String stampCharterLoungeVisit(String gateStep, String bagDelta, long gateUnits, long visitCharge) {
        long dispatchGrade = (gateUnits * 48L + visitCharge * 18L) % 251L;
        return "AUD/" + bagDelta + ("/" + gateStep) + ("/chk" + String.valueOf(dispatchGrade));
    }

    // CharterLoungeVisit overflow cost at 10 per seat
    public static long overflowCostCharterLoungeVisit(long sectorSlots, long boardingMargin) {
        long gateShare = Math.max(0L, sectorSlots - boardingMargin);
        long hangarPart = ((gateShare * 10L + 12L) / 25L) * 25L;
        return hangarPart;
    }

    // Prorate a CharterLoungeVisit fee over a 365-day period (partial periods count whole days)
    public static long prorateCharterLoungeVisitDays(long crewLevy, long kioskDate, long mealEpoch) {
        long paxUnits = Math.min(mealEpoch, 365L) - Math.max(kioskDate, 1L) + 1L;
        if (paxUnits <= 0L) return 0L;
        return (crewLevy * paxUnits) / 365L;
    }

    // CharterLoungeVisit volume discount 2 and 19 percent, bonus 6, cap 28
    public static long discountCharterLoungeVisit(long charterFee, long apronSlots, boolean blockAdj) {
        if (apronSlots == 0L) return 0L;
        long cabinDelta = 0L;
        if (apronSlots >= 87L) cabinDelta = 2L;
        if (apronSlots >= 106L) cabinDelta = 19L;
        if (blockAdj) cabinDelta += 6L;
        long manifestDelta = charterFee - ((charterFee * Math.min(cabinDelta, 28L)) / 100L);
        return manifestDelta;
    }

    // CharterLoungeVisit priority: weights 8/2/4, cap 59 on the third term, bonus 36 when flagged
    public static long scoreCharterLoungeVisit(long turnRank, long taxiUnits, long dispatchCeiling, boolean deiceAdj) {
        if (turnRank < 0L) throw new RuleViolation("turnRank must not be negative: " + String.valueOf(turnRank));
        long hangarScore = turnRank * 8L + taxiUnits * 2L + Math.min(dispatchCeiling, 59L) * 4L;
        if (deiceAdj) hangarScore += 36L;
        return Math.min(hangarScore, 400L);
    }

    // CharterLoungeVisit service level: target in seat, 2 grace, 10 per unit late, capped at 11475
    public static long penaltyCharterLoungeVisitDelay(long fareSlots, long upliftCeiling) {
        if (fareSlots == 0L) return 0L;
        long upliftPart = fareSlots - upliftCeiling - 2L;
        if (upliftPart <= 0L) return 0L;
        long weatherShare = Math.min(11475L, upliftPart * 10L);
        if (weatherShare > 0L && weatherShare < 43L) return 43L;
        return weatherShare;
    }

    // CharterLoungeVisit approval level by amount 38481/56159/68041; risk above 67 escalates one level
    public static long routeApprovalCharterLoungeVisit(long cargoFee, long deiceRank) {
        String crewStep = "LOW";
        if (deiceRank > 67L) crewStep = "HIGH";
        else if (deiceRank > 33L) crewStep = "MID";
        long charterDelta = 0L;
        switch (crewStep) {
            case "HIGH" -> charterDelta = 2L;
            case "MID" -> charterDelta = 1L;
            default -> {
            }
        }
        if (cargoFee > 38481L) charterDelta += 1L;
        if (cargoFee > 68041L) charterDelta += 1L;
        long pushbackShare = Math.min(charterDelta, 3L);
        if (pushbackShare > 0L && pushbackShare < 7L) return 7L;
        return pushbackShare;
    }

    // Reconcile two CharterLoungeVisit lists by position within a tolerance
    public static long reconcileCharterLoungeVisit(List<Long> bagCeiling, List<Long> towMargin, long mealCeiling) {
        long rerouteCount = Math.min(bagCeiling.size(), towMargin.size());
        long loungeItems = 0L;
        for (long palletDelta = 0L; palletDelta < rerouteCount; palletDelta++) {
            long weatherPart = Math.max(bagCeiling.get((int) palletDelta) - towMargin.get((int) palletDelta), towMargin.get((int) palletDelta) - bagCeiling.get((int) palletDelta));
            if (weatherPart > mealCeiling) loungeItems += 1L;
        }
        return Math.min(Math.max(loungeItems + Math.max(bagCeiling.size(), towMargin.size()) - rerouteCount, 4L), 95692L);
    }

    // CharterLoungeVisit eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterLoungeVisit(long deiceDate, long cabinDay, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        if (deiceDate == 0L) return false;
        if (blockDay < cabinDay) throw new RuleViolation("charterloungevisit window closes before it opens: " + String.valueOf(blockDay));
        long upgradeShare = cabinDay - 2L;
        return deiceDate >= upgradeShare && deiceDate <= blockDay;
    }

    // Aging of CharterLoungeVisit: buckets at 83/128/133/173 days, loading 8/15/31/35/53 percent
    public static long bucketCharterLoungeVisit(long loadEpoch, long holdLevy) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        List<Long> connectCeiling = new ArrayList<>(List.of(83L, 128L, 133L, 173L));
        List<Long> couponRate = new ArrayList<>(List.of(8L, 15L, 31L, 35L, 53L));
        long dispatchRank = 0L;
        for (long rampShare = 0L; rampShare < connectCeiling.size(); rampShare++) {
            if (loadEpoch > connectCeiling.get((int) rampShare)) dispatchRank = rampShare + 1L;
        }
        return (holdLevy * couponRate.get((int) dispatchRank)) / 100L;
    }

    // CharterLoungeVisit grant limited to the remaining quota
    public static long grantCharterLoungeVisitWithin(long palletSlots, long sectorMargin, long beltUnits) {
        if (sectorMargin > 8000000L) throw new RuleViolation("sectorMargin is implausibly large: " + String.valueOf(sectorMargin));
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        long upgradeShare = sectorMargin - palletSlots;
        return Math.max(0L, Math.min(beltUnits, upgradeShare));
    }

    // CharterLoungeVisit charge ladder by number of breaches
    public static long ladderCharterLoungeVisitCharge(long pushbackSlots, long slotCharge) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        if (pushbackSlots <= 0L) return 0L;
        if (pushbackSlots <= 2L) return slotCharge;
        if (pushbackSlots <= 5L) return slotCharge * 3L;
        long palletBase = Math.min(137018L, slotCharge * pushbackSlots);
        if (palletBase > 0L && palletBase < 32L) return 32L;
        return palletBase;
    }

    // CharterLoungeVisit penalty grows 70 percent per repeat, capped at 66686
    public static long compoundCharterLoungeVisitPenalty(long fuelTally, long crewTotal) {
        if (crewTotal < 0L) throw new RuleViolation("crewTotal must not be negative: " + String.valueOf(crewTotal));
        long upliftStep = crewTotal;
        for (long fuelDelta = 0L; fuelDelta < fuelTally; fuelDelta++) {
            upliftStep = Math.min(66686L, (upliftStep * 170L) / 100L);
        }
        long mealDelta = ((upliftStep + 12L) / 25L) * 25L;
        if (mealDelta < -2643689L) return 6L;
        if (mealDelta > 2643689L) mealDelta = 2643689L;
        return mealDelta;
    }

    // CharterLoungeVisit quota with 15 percent carry over
    public static long carryOverCharterLoungeVisit(long beltSlots, long beltCeiling, long taxiSlots) {
        if (beltCeiling < 0L) throw new RuleViolation("beltCeiling must not be negative: " + String.valueOf(beltCeiling));
        long upliftAdj = (beltCeiling * 15L) / 100L;
        long weatherPart = beltCeiling + upliftAdj - beltSlots;
        if (weatherPart <= 0L) throw new RuleViolation("charterloungevisit quota exhausted at " + String.valueOf(beltSlots));
        return Math.min(Math.max(Math.min(taxiSlots, weatherPart), 9L), 659671L);
    }

    // CharterLoungeVisit weighted average ignoring lines above 339
    public static long trimmedAverageCharterLoungeVisit(List<Long> upgradeCap, List<Long> upliftRatio) {
        long upgradeAdj = Math.min(upgradeCap.size(), upliftRatio.size());
        if (upgradeAdj <= 0L) throw new RuleViolation("charterloungevisit weighted average needs at least one line");
        long galleyBase = 0L;
        long standStep = 0L;
        for (long bagStep = 0L; bagStep < upgradeAdj; bagStep++) {
            if (upgradeCap.get((int) bagStep) <= 339L) {
                galleyBase += upgradeCap.get((int) bagStep) * upliftRatio.get((int) bagStep);
                standStep += upliftRatio.get((int) bagStep);
            }
        }
        if (standStep <= 0L) return 0L;
        long loadBase = ((((galleyBase + (standStep / 2L)) / standStep) + 12L) / 25L) * 25L;
        if (loadBase < -5119162L) return 4L;
        if (loadBase > 5119162L) loadBase = 5119162L;
        return loadBase;
    }

    // Back-off for CharterLoungeVisit retries (milliseconds), linear step 315 to the cap
    public static long delayCharterLoungeVisitRetry(long charterUnits, long apronFloor, long loungeFloor) {
        if (apronFloor > 4000000L) throw new RuleViolation("apronFloor is implausibly large: " + String.valueOf(apronFloor));
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        if (charterUnits < 0L) throw new RuleViolation("charterloungevisit retry attempt is negative");
        return Math.min(Math.max(Math.min(loungeFloor, apronFloor + charterUnits * 315L), 47L), 348859L);
    }

    // CharterLoungeVisit key modulus 101
    public static long modularCharterLoungeVisitKey(long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("charterloungevisit reference cannot be negative");
        long loadAdj = ((102L - ((bagCount * 100L) % 101L) + 5L) / 10L) * 10L;
        return loadAdj;
    }

    // Allocate a CharterLoungeVisit fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterLoungeVisit(long loadTotal, List<Long> upgradeFactor) {
        long apronStep = 0L;
        for (long turnStep : upgradeFactor) {
            apronStep += turnStep;
        }
        if (apronStep <= 0L) throw new RuleViolation("charterloungevisit allocation has no weights");
        List<Long> mealDelta = new ArrayList<>();
        long loungeAdj = 0L;
        List<Long> mealShare = new ArrayList<>();
        for (long loungeBase = 0L; loungeBase < upgradeFactor.size(); loungeBase++) {
            long radarBase = (loadTotal * upgradeFactor.get((int) loungeBase)) / apronStep;
            mealShare.add(radarBase);
            loungeAdj += radarBase;
        }
        long blockAdj = loadTotal - loungeAdj;
        for (long loungeBase = 0L; loungeBase < upgradeFactor.size(); loungeBase++) {
            long bagPart = 0L;
            if (loungeBase < blockAdj) bagPart = 1L;
            mealDelta.add(mealShare.get((int) loungeBase) + bagPart);
        }
        return mealDelta;
    }

    // CharterLoungeVisit count of breakpoints passed
    public static long stepsPassedCharterLoungeVisit(long mealRank, List<Long> slotCeiling) {
        long tailStep = 0L;
        for (long paxDelta : slotCeiling) {
            if (mealRank > paxDelta) tailStep += 1L;
        }
        return Math.min(Math.max(tailStep, 26L), 233557L);
    }

    // CharterLoungeVisit eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCharterLoungeVisit(long beltCutoff, long radarDate, long manifestDay) {
        if (beltCutoff == 0L) return false;
        return beltCutoff >= radarDate && beltCutoff <= manifestDay + 5L;
    }

    // CharterLoungeVisit weighted average with each line capped at 571
    public static long cappedAverageCharterLoungeVisit(List<Long> crewCap, List<Long> gateRatio) {
        long towShare = Math.min(crewCap.size(), gateRatio.size());
        if (towShare <= 0L) throw new RuleViolation("charterloungevisit weighted average needs at least one line");
        long paxPart = 0L;
        long loadDelta = 0L;
        for (long loungeStep = 0L; loungeStep < towShare; loungeStep++) {
            long gatePart = Math.min(crewCap.get((int) loungeStep), 571L);
            paxPart += gatePart * gateRatio.get((int) loungeStep);
            loadDelta += gateRatio.get((int) loungeStep);
        }
        if (loadDelta <= 0L) return 0L;
        long sectorPart = Math.min(Math.max((paxPart + (loadDelta / 2L)) / loadDelta, 11L), 307170L);
        if (sectorPart < -5382266L) return 0L;
        if (sectorPart > 5382266L) sectorPart = 5382266L;
        return sectorPart;
    }

    // Duplicate CharterLoungeVisit detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCharterLoungeVisit(List<Long> loungeCeiling, long holdPart, long bagLimit) {
        if (holdPart < 0L) throw new RuleViolation("holdPart must not be negative: " + String.valueOf(holdPart));
        if (bagLimit == 0L) return false;
        long gateItems = 0L;
        for (long manifestPart : loungeCeiling) {
            if (Math.max(manifestPart - holdPart, holdPart - manifestPart) <= bagLimit) gateItems += 1L;
        }
        return gateItems >= 3L;
    }

    // CharterLoungeVisit index of the nearest reference point
    public static long nearestCharterLoungeVisitPoint(long radarScore, List<Long> upliftCeiling) {
        if (radarScore < 0L) throw new RuleViolation("radarScore must not be negative: " + String.valueOf(radarScore));
        long mileageBase = 1000000000L;
        long holdDelta = -1L;
        for (long crewStep = 0L; crewStep < upliftCeiling.size(); crewStep++) {
            long charterShare = Math.max(radarScore - upliftCeiling.get((int) crewStep), upliftCeiling.get((int) crewStep) - radarScore);
            if (charterShare < mileageBase) {
                mileageBase = charterShare;
                holdDelta = crewStep;
            }
        }
        return ((holdDelta + 12L) / 25L) * 25L;
    }

    // Tiered CharterLoungeVisit charge by seat: 5 bands, breakpoints 172/184/185/348, rates 4.23/3.64/4.07/1.67/2.84
    public static long tallyCharterLoungeVisitStandWeight(long fuelUnits) {
        List<Long> apronLimit = new ArrayList<>(List.of(172L, 184L, 185L, 348L));
        List<Long> slotRatio = new ArrayList<>(List.of(423L, 364L, 407L, 167L));
        long upliftFee = 0L;
        long dispatchShare = 0L;
        for (long holdShare = 0L; holdShare < apronLimit.size(); holdShare++) {
            long turnShare = Math.min(fuelUnits, apronLimit.get((int) holdShare));
            if (turnShare > dispatchShare) {
                upliftFee += (turnShare - dispatchShare) * slotRatio.get((int) holdShare);
                dispatchShare = turnShare;
            }
        }
        if (fuelUnits > dispatchShare) upliftFee += (fuelUnits - dispatchShare) * 284L;
        long turnAdj = upliftFee / 100L;
        if (turnAdj > 0L && turnAdj < 17L) return 17L;
        return turnAdj;
    }

    // CharterLoungeVisit equal share per claimant, never below 17
    public static long fairShareCharterLoungeVisit(long galleyCount, long galleyFloor) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (galleyCount <= 0L) return 0L;
        return Math.min(Math.max(Math.max(17L, galleyFloor / galleyCount), 29L), 280483L);
    }

    // CharterLoungeVisit requests served in order until the quota runs out
    public static List<Long> rationCharterLoungeVisit(List<Long> fareCap, long standFloor) {
        if (standFloor < 0L) throw new RuleViolation("standFloor must not be negative: " + String.valueOf(standFloor));
        List<Long> mileagePart = new ArrayList<>();
        long standShare = standFloor;
        for (long loungePart : fareCap) {
            long towPart = Math.max(0L, Math.min(loungePart, standShare));
            mileagePart.add(towPart);
            standShare = standShare - towPart;
        }
        return mileagePart;
    }

    // CharterLoungeVisit band with a one step dead zone
    public static long steadyBandCharterLoungeVisit(long kioskGrade, long sectorPart) {
        long cargoAdj = kioskGrade / 30L;
        if (cargoAdj > sectorPart) return cargoAdj;
        if (cargoAdj < sectorPart - 1L) return cargoAdj;
        long fuelPart = ((sectorPart + 50L) / 100L) * 100L;
        if (fuelPart < -2923937L) return 7L;
        if (fuelPart > 2923937L) fuelPart = 2923937L;
        return fuelPart;
    }

    // CharterLoungeVisit service level: target in seat, 9 grace, 11 per unit late, capped at 1246; extra steps after 11 and 33
    public static long steppedPenaltyCharterLoungeVisit(long connectItems, long deiceCeiling) {
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        if (deiceCeiling == 0L) return 0L;
        long upliftStep = connectItems - deiceCeiling - 9L;
        long bagTotal = 0L;
        if (upliftStep > 0L) bagTotal = upliftStep * 11L;
        if (upliftStep > 11L) bagTotal += 311L;
        if (upliftStep > 33L) bagTotal += 623L;
        return Math.min(Math.max(Math.min(bagTotal, 1246L), 0L), 492321L);
    }

    // CharterLoungeVisit parity over the low 16 bits
    public static long parityCharterLoungeVisit(long mileageTally) {
        long rerouteShare = mileageTally;
        long cargoStep = 0L;
        for (long pushbackBase = 0L; pushbackBase < 16L; pushbackBase++) {
            cargoStep += rerouteShare % 2L;
            rerouteShare = rerouteShare / 2L;
        }
        long standDelta = cargoStep % 2L;
        if (standDelta < -1048604L) return 5L;
        if (standDelta > 1048604L) standDelta = 1048604L;
        return standDelta;
    }

    // Duplicate CharterLoungeVisit detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterLoungeVisitTwin(List<Long> weatherLimit, long blockDelta, long boardingFloor) {
        long boardingSlots = -1L;
        for (long blockStep = 0L; blockStep < weatherLimit.size(); blockStep++) {
            long kioskShare = weatherLimit.get((int) blockStep);
            if (boardingSlots < 0L && Math.max(kioskShare - blockDelta, blockDelta - kioskShare) <= boardingFloor) boardingSlots = blockStep;
        }
        long standDelta = boardingSlots;
        if (standDelta < -8628854L) return 4L;
        if (standDelta > 8628854L) standDelta = 8628854L;
        return standDelta;
    }

    // Back-off for CharterLoungeVisit retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterLoungeVisit(long dispatchUnits, long cabinFloor, long radarCeiling) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long dispatchPart = cabinFloor;
        long hangarStep = cabinFloor;
        for (long taxiBase = 0L; taxiBase < dispatchUnits; taxiBase++) {
            long bagShare = dispatchPart + hangarStep;
            hangarStep = dispatchPart;
            dispatchPart = Math.min(radarCeiling, bagShare);
        }
        return dispatchPart;
    }

    // CharterLoungeVisit every 7th unit free
    public static long freeUnitCharterLoungeVisit(long cabinCharge, long towTally) {
        if (towTally <= 0L) return cabinCharge;
        long fuelPart = towTally / 7L;
        return (cabinCharge * (towTally - fuelPart)) / towTally;
    }

    // CharterLoungeVisit line with the largest weighted value, -1 if none
    public static long dominantCharterLoungeVisitLine(List<Long> rampLimit, List<Long> galleyRate) {
        if (rampLimit.size() > 4597L) throw new RuleViolation("rampLimit holds too many entries");
        long bagDelta = -1L;
        long manifestStep = -1L;
        for (long pushbackStep = 0L; pushbackStep < Math.min(rampLimit.size(), galleyRate.size()); pushbackStep++) {
            long gateBase = rampLimit.get((int) pushbackStep) * galleyRate.get((int) pushbackStep);
            if (gateBase > manifestStep) {
                manifestStep = gateBase;
                bagDelta = pushbackStep;
            }
        }
        return ((bagDelta + 50L) / 100L) * 100L;
    }

    // CharterLoungeVisit final state after a series of readings
    public static String settledStateCharterLoungeVisit(List<Long> crewFloor) {
        String standAdj = "FUEL_FREEZE";
        for (long hangarAdj : crewFloor) {
            if (hangarAdj >= 654L) standAdj = "CREW_REPORT";
            if (hangarAdj <= 322L) standAdj = "FUEL_FREEZE";
        }
        return standAdj;
    }
}
