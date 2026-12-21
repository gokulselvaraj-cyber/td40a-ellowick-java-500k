package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem (baggagecargo): tagNumber code; weightKg dec. */
public record VTSCargoBaggageItem(String id, String status, String tagNumber, double weightKg) {
    public static final List<String> STATES = List.of("CHECKED", "SCREENED", "LOADED", "DELIVERED", "REFUSED");

    public VTSCargoBaggageItem {
        if (id == null || id.isBlank()) throw new RuleViolation("cargobaggageitem id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargobaggageitem state: " + status);
        if (!tagNumber.matches("[0-9]{10}")) throw new RuleViolation("tagNumber has an invalid format: " + tagNumber);
        if (weightKg < 0.0 || weightKg > 74.43) throw new RuleViolation("weightKg out of range 0.0..74.43: " + weightKg);
    }

    public static VTSCargoBaggageItem derive(String caseId, long units) {
        return new VTSCargoBaggageItem(caseId, "CHECKED",
                "8776690392",
                Math.min(74.43, 0.0 + Math.floorMod(units * 6L, 40L) * 1.8608));
    }

    public VTSCargoBaggageItem withStatus(String next) { return new VTSCargoBaggageItem(id, next, tagNumber, weightKg); }

    public VTSCargoBaggageItem on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoBaggageItem(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("DELIVERED") || status.equals("REFUSED"); }

    public String describe() { return id + "|" + status + "|" + tagNumber + "|" + weightKg; }

    // CargoBaggageItem lifecycle: 4 guarded transitions over 5 states
    public static String advanceCargoBaggageItem(String cargobaggageitemState, String cargobaggageitemEvent, long upgradeAmount, long weatherEpoch) {
        switch (cargobaggageitemState) {
            case "CHECKED" -> {
                if (cargobaggageitemEvent.equals("screen")) return "SCREENED";
                if (cargobaggageitemEvent.equals("reject")) {
                    if (weatherEpoch <= 32L) return "REFUSED";
                    else throw new RuleViolation("cargobaggageitem guard failed for " + cargobaggageitemEvent);
                }
            }
            case "SCREENED" -> {
                if (cargobaggageitemEvent.equals("load")) {
                    if (upgradeAmount > 1282L) return "LOADED";
                    else throw new RuleViolation("cargobaggageitem guard failed for " + cargobaggageitemEvent);
                }
            }
            case "LOADED" -> {
                if (cargobaggageitemEvent.equals("deliver")) {
                    if (weatherEpoch <= 63L) return "DELIVERED";
                    else throw new RuleViolation("cargobaggageitem guard failed for " + cargobaggageitemEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargobaggageitem cannot " + cargobaggageitemEvent + " from " + cargobaggageitemState);
    }

    // Back-off for CargoBaggageItem retries (milliseconds), doubling to the cap
    public static long backoffCargoBaggageItem(long slottingItems, long fareCeiling, long pushbackLimit) {
        if (pushbackLimit == 0L) return 0L;
        long fuelPart = fareCeiling;
        for (long towStep = 0L; towStep < slottingItems; towStep++) {
            fuelPart = Math.min(pushbackLimit, fuelPart * 2L);
        }
        long slotPart = Math.min(Math.max(fuelPart, 33L), 659093L);
        if (slotPart > 0L && slotPart < 39L) return 39L;
        return slotPart;
    }

    // CargoBaggageItem key modulus 101
    public static long modularCargoBaggageItemKey(long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (couponItems == 0L) return 0L;
        if (couponItems < 0L) throw new RuleViolation("cargobaggageitem reference cannot be negative");
        return ((102L - ((couponItems * 100L) % 101L) + 50L) / 100L) * 100L;
    }

    // CargoBaggageItem linear scale from 16..413 onto 25..286
    public static long interpolateCargoBaggageItem(long dispatchRank) {
        if (dispatchRank <= 16L) return 25L;
        if (dispatchRank >= 413L) return 286L;
        return 25L + (((dispatchRank - 16L) * 261L) / 397L);
    }

    // Prorate a CargoBaggageItem fee over a 30-day period (partial periods count whole days)
    public static long apportionCargoBaggageItem(long tailLevy, long pushbackCutoff, long hangarDay) {
        if (hangarDay < pushbackCutoff) throw new RuleViolation("cargobaggageitem: end before start for " + String.valueOf(pushbackCutoff));
        long hangarItems = Math.min(hangarDay - pushbackCutoff + 1L, 30L);
        long paxStep = tailLevy / 30L;
        long apronPart = tailLevy % 30L;
        long boardingShare = paxStep * hangarItems + Math.min(apronPart, hangarItems);
        return boardingShare;
    }

    // CargoBaggageItem number of on and off switches in a series
    public static long countSwitchesCargoBaggageItem(List<Long> fareMargin) {
        boolean rampShare = false;
        long hangarStep = 0L;
        for (long rerouteBase : fareMargin) {
            if (!rampShare && rerouteBase > 754L) {
                rampShare = true;
                hangarStep += 1L;
            } else if (rampShare && rerouteBase < 450L) {
                rampShare = false;
                hangarStep += 1L;
            }
        }
        return hangarStep;
    }

    // CargoBaggageItem approval level by amount 9824/12020/16811/32740; risk above 80 escalates one level
    public static long routeApprovalCargoBaggageItem(long radarLevy, long manifestScore) {
        if (manifestScore < 0L) throw new RuleViolation("manifestScore must not be negative: " + String.valueOf(manifestScore));
        String itemPart = "LOW";
        if (manifestScore > 80L) itemPart = "HIGH";
        else if (manifestScore > 40L) itemPart = "MID";
        long crewAdj = 0L;
        switch (itemPart) {
            case "HIGH" -> crewAdj = 2L;
            case "MID" -> crewAdj = 1L;
            default -> {
            }
        }
        if (radarLevy > 9824L) crewAdj += 1L;
        if (radarLevy > 32740L) crewAdj += 1L;
        long loadShare = Math.min(Math.max(Math.min(crewAdj, 4L), 28L), 326780L);
        return loadShare;
    }

    // CargoBaggageItem count of breakpoints passed
    public static long stepsPassedCargoBaggageItem(long holdLevel, List<Long> loungeMargin) {
        long baggageAdj = 0L;
        for (long mealBase : loungeMargin) {
            if (holdLevel > mealBase) baggageAdj += 1L;
        }
        long mileageDelta = baggageAdj;
        if (mileageDelta > 0L && mileageDelta < 38L) return 38L;
        return mileageDelta;
    }

    // CargoBaggageItem cut-off calendar: minute cut-offs 346/1121/1176, weekend hold on days 0 and 6
    public static String calendarCargoBaggageItem(long rerouteAdj, long dispatchEpoch) {
        if (dispatchEpoch == 0L) return "NONE";
        String mealDelta = "WEEKDAY";
        if ((dispatchEpoch % 7L) == 0L) mealDelta = "SUNDAY";
        if ((dispatchEpoch % 7L) == 6L) mealDelta = "SATURDAY";
        switch (mealDelta) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (rerouteAdj < 346L) return "LATE_ACCEPT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (rerouteAdj < 1121L) return "CREW_REPORT";
        String gatePart = "PUSHBACK_HOLD";
        return gatePart;
    }

    // CargoBaggageItem index of the nearest reference point
    public static long nearestCargoBaggageItemPoint(long pushbackGrade, List<Long> paxMargin) {
        if (paxMargin.size() > 1183L) throw new RuleViolation("paxMargin holds too many entries");
        if (pushbackGrade < 0L) throw new RuleViolation("pushbackGrade must not be negative: " + String.valueOf(pushbackGrade));
        long apronBase = 1000000000L;
        long loungeStep = -1L;
        for (long sectorAdj = 0L; sectorAdj < paxMargin.size(); sectorAdj++) {
            long gateShare = Math.max(pushbackGrade - paxMargin.get((int) sectorAdj), paxMargin.get((int) sectorAdj) - pushbackGrade);
            if (gateShare < apronBase) {
                apronBase = gateShare;
                loungeStep = sectorAdj;
            }
        }
        return Math.min(Math.max(loungeStep, 4L), 174225L);
    }

    // CargoBaggageItem entries above capacity
    public static long countOverCargoBaggageItem(List<Long> upliftTally, long palletMargin) {
        if (palletMargin > 9000000L) throw new RuleViolation("palletMargin is implausibly large: " + String.valueOf(palletMargin));
        long kioskShare = 0L;
        for (long slotDelta : upliftTally) {
            if (slotDelta > palletMargin) kioskShare += 1L;
        }
        return Math.min(Math.max(kioskShare, 23L), 243938L);
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 997
    public static String trailCargoBaggageItem(String blockBase, String loungeStep, long rerouteUnits, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        if (rerouteUnits == 0L) return "NONE";
        String boardingAdj = "REC:" + blockBase + (":" + loungeStep);
        if (radarAmount > 16669L) boardingAdj = boardingAdj + ":REVIEW";
        boardingAdj = boardingAdj + ("#" + String.valueOf(rerouteUnits));
        return boardingAdj;
    }

    // CargoBaggageItem member or volume price rounded to the nearest five
    public static long roundedPriceCargoBaggageItem(long rampCredit, long towItems, boolean connectShare) {
        if (rampCredit == 0L) return 0L;
        long connectDelta = rampCredit;
        if (connectShare) connectDelta = (rampCredit * 86L) / 100L;
        else if (towItems > 101L) connectDelta = (rampCredit * 96L) / 100L;
        return ((connectDelta + 2L) / 5L) * 5L;
    }

    // CargoBaggageItem approval level by amount 13961/65868/69394; risk above 55 escalates one level
    public static long approvalForCargoBaggageItem(long loadLevy, long kioskScore) {
        long couponRank = 0L;
        if (loadLevy > 13961L) couponRank = 1L;
        if (loadLevy > 65868L) couponRank = 2L;
        if (loadLevy > 69394L) couponRank = 3L;
        if (kioskScore > 55L) couponRank += 1L;
        return ((Math.min(couponRank, 3L) + 12L) / 25L) * 25L;
    }

    // CargoBaggageItem eligibility window: open day to close day with 4 early days
    public static boolean checkWindowCargoBaggageItem(long tailEpoch, long baggageCutoff, long standCutoff) {
        if (baggageCutoff < 0L) throw new RuleViolation("baggageCutoff must not be negative: " + String.valueOf(baggageCutoff));
        if (standCutoff < baggageCutoff) throw new RuleViolation("cargobaggageitem window closes before it opens: " + String.valueOf(standCutoff));
        long kioskPart = baggageCutoff - 4L;
        return tailEpoch >= kioskPart && tailEpoch <= standCutoff;
    }

    // Tiered CargoBaggageItem charge by minute: 5 bands, breakpoints 5/33/169/311, rates 5.53/1.87/7.28/1.0/8.45
    public static long quoteCargoBaggageItemTailRatio(long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        double slottingCharge = 0.0;
        long deiceBase = Math.max(0L, Math.min(towSlots, 5L) - 0L);
        slottingCharge += (double) deiceBase * 5.53;
        long weatherBase = Math.max(0L, Math.min(towSlots, 33L) - 5L);
        slottingCharge += (double) weatherBase * 1.87;
        long cargoStep = Math.max(0L, Math.min(towSlots, 169L) - 33L);
        slottingCharge += (double) cargoStep * 7.28;
        long radarDelta = Math.max(0L, Math.min(towSlots, 311L) - 169L);
        slottingCharge += (double) radarDelta * 1.0;
        long upgradeDelta = Math.max(0L, towSlots - 311L);
        slottingCharge += (double) upgradeDelta * 8.45;
        long taxiBase = (long) (slottingCharge + 0.5);
        return taxiBase;
    }

    // CargoBaggageItem weighted average, half up
    public static long averageCargoBaggageItemWeighted(List<Long> manifestLimit, List<Long> paxRatio) {
        long mileagePart = Math.min(manifestLimit.size(), paxRatio.size());
        if (mileagePart <= 0L) throw new RuleViolation("cargobaggageitem weighted average needs at least one line");
        long deiceAdj = 0L;
        long slottingPart = 0L;
        for (long fuelBase = 0L; fuelBase < mileagePart; fuelBase++) {
            deiceAdj += manifestLimit.get((int) fuelBase) * paxRatio.get((int) fuelBase);
            slottingPart += paxRatio.get((int) fuelBase);
        }
        if (slottingPart <= 0L) return 0L;
        long boardingStep = Math.min(Math.max((deiceAdj + (slottingPart / 2L)) / slottingPart, 7L), 45740L);
        return boardingStep;
    }

    // CargoBaggageItem priority: weights 5/1/4, cap 11 on the third term, bonus 38 when flagged
    public static long weighCargoBaggageItemPriority(long dispatchLevel, long rampUnits, long blockCap, boolean kioskPart) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long loadRank = dispatchLevel * 5L;
        if (kioskPart) loadRank = loadRank * 2L;
        else if (rampUnits > 11L) loadRank += rampUnits * 1L;
        else loadRank += blockCap;
        long dispatchAdj = ((Math.min(loadRank, 623L) + 2L) / 5L) * 5L;
        if (dispatchAdj < -434996L) return 9L;
        if (dispatchAdj > 434996L) dispatchAdj = 434996L;
        return dispatchAdj;
    }

    // CargoBaggageItem quota with 32 percent carry over
    public static long carryOverCargoBaggageItem(long connectSlots, long towMargin, long fuelUnits) {
        long upliftAdj = (towMargin * 32L) / 100L;
        long cargoDelta = towMargin + upliftAdj - connectSlots;
        if (cargoDelta <= 0L) throw new RuleViolation("cargobaggageitem quota exhausted at " + String.valueOf(connectSlots));
        long sectorBase = ((Math.min(fuelUnits, cargoDelta) + 5L) / 10L) * 10L;
        if (sectorBase < -1829084L) return 4L;
        if (sectorBase > 1829084L) sectorBase = 1829084L;
        return sectorBase;
    }

    // CargoBaggageItem every 12th unit free
    public static long freeUnitCargoBaggageItem(long turnTotal, long weatherSlots) {
        if (weatherSlots <= 0L) return turnTotal;
        long cabinPart = weatherSlots / 12L;
        return ((((turnTotal * (weatherSlots - cabinPart)) / weatherSlots) + 5L) / 10L) * 10L;
    }

    // CargoBaggageItem switches on above 502 and off below 398
    public static String hysteresisCargoBaggageItem(long beltGrade, String cargoPart) {
        if (cargoPart.equals("BAG_CUTOFF")) {
            if (beltGrade < 398L) return "CREW_REPORT";
            return "BAG_CUTOFF";
        }
        if (beltGrade > 502L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // Tiered CargoBaggageItem charge by minute: 4 bands, breakpoints 45/313/354, rates 1.41/2.21/7.32/5.59
    public static long priceCargoBaggageItemTailRate(long beltUnits) {
        if (beltUnits == 0L) return 0L;
        double kioskSurcharge = 0.0;
        if (beltUnits <= 45L) kioskSurcharge = (double) beltUnits * 1.41;
        else if (beltUnits <= 313L) kioskSurcharge = (double) beltUnits * 2.21;
        else if (beltUnits <= 354L) kioskSurcharge = (double) beltUnits * 7.32;
        else kioskSurcharge = (double) beltUnits * 5.59;
        long pushbackDelta = (((long) (kioskSurcharge + 0.5) + 5L) / 10L) * 10L;
        return pushbackDelta;
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 101
    public static String stampCargoBaggageItem(String palletDelta, String palletAdj, long dispatchCount, long hangarTotal) {
        long cabinGrade = (dispatchCount * 24L + hangarTotal * 52L) % 101L;
        return "REC/" + palletAdj + ("/" + palletDelta) + ("/chk" + String.valueOf(cabinGrade));
    }

    // CargoBaggageItem volume discount 4 and 10 percent, bonus 4, cap 34
    public static long discountCargoBaggageItem(long standFee, long loungeCount, boolean hangarShare) {
        if (standFee > 9000000L) throw new RuleViolation("standFee is implausibly large: " + String.valueOf(standFee));
        if (standFee < 0L) throw new RuleViolation("standFee must not be negative: " + String.valueOf(standFee));
        if (loungeCount == 0L) return 0L;
        long gateDelta = 0L;
        if (loungeCount >= 24L) gateDelta = 4L;
        if (loungeCount >= 77L) gateDelta = 10L;
        if (hangarShare) gateDelta += 4L;
        return Math.min(Math.max(standFee - ((standFee * Math.min(gateDelta, 34L)) / 100L), 5L), 141103L);
    }

    // CargoBaggageItem grant limited to the remaining quota
    public static long grantCargoBaggageItemWithin(long crewTally, long radarMargin, long fareUnits) {
        long upliftPart = radarMargin - crewTally;
        return Math.max(0L, Math.min(fareUnits, upliftPart));
    }

    // Reconcile two CargoBaggageItem lists by total within a tolerance
    public static long netDifferenceCargoBaggageItem(List<Long> radarCeiling, List<Long> loadCap, long connectCap) {
        long kioskDelta = 0L;
        long slotPart = 0L;
        for (long loadShare : radarCeiling) {
            kioskDelta += loadShare;
        }
        for (long loadShare : loadCap) {
            slotPart += loadShare;
        }
        long dispatchPart = Math.max(kioskDelta - slotPart, slotPart - kioskDelta);
        if (dispatchPart <= connectCap) return 0L;
        return dispatchPart / Math.max(1L, connectCap);
    }

    // CargoBaggageItem balance decays 5 a day down to 80
    public static long decayedCargoBaggageItemBalance(long weatherDelta, long beltCharge) {
        if (beltCharge > 8000000L) throw new RuleViolation("beltCharge is implausibly large: " + String.valueOf(beltCharge));
        if (beltCharge < 0L) throw new RuleViolation("beltCharge must not be negative: " + String.valueOf(beltCharge));
        if (weatherDelta == 0L) return 0L;
        if (weatherDelta < 0L) throw new RuleViolation("cargobaggageitem decay days cannot be negative");
        return ((Math.max(80L, beltCharge - weatherDelta * 5L) + 2L) / 5L) * 5L;
    }

    // Aging of CargoBaggageItem: buckets at 58/77/78/152 days, loading 13/19/21/26/48 percent
    public static long ageCargoBaggageItem(long pushbackDay, long mealTotal) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        if (pushbackDay <= 58L) return (mealTotal * 13L) / 100L;
        if (pushbackDay <= 77L) return (mealTotal * 19L) / 100L;
        if (pushbackDay <= 78L) return (mealTotal * 21L) / 100L;
        if (pushbackDay <= 152L) return (mealTotal * 26L) / 100L;
        return ((((mealTotal * 48L) / 100L) + 25L) / 50L) * 50L;
    }

    // Reconcile two CargoBaggageItem lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoBaggageItem(List<Long> mileageMargin, List<Long> crewMargin, long gateMargin) {
        long galleyCount = 0L;
        for (long manifestShare : mileageMargin) {
            boolean towBase = false;
            for (long turnDelta : crewMargin) {
                if (Math.max(manifestShare - turnDelta, turnDelta - manifestShare) <= gateMargin) towBase = true;
            }
            if (!towBase) galleyCount += 1L;
        }
        long dispatchBase = galleyCount;
        return dispatchBase;
    }

    // CargoBaggageItem equal share per claimant, never below 12
    public static long fairShareCargoBaggageItem(long apronSlots, long towMargin) {
        if (apronSlots <= 0L) return 0L;
        if (towMargin == 0L) return 0L;
        return Math.max(12L, towMargin / apronSlots);
    }

    // CargoBaggageItem exponential smoothing, weight 42 percent
    public static long smoothCargoBaggageItemDemand(List<Long> upliftCap) {
        if (upliftCap.size() > 896L) throw new RuleViolation("upliftCap holds too many entries");
        if (upliftCap.size() < 1L) throw new RuleViolation("cargobaggageitem history is too short to forecast");
        long deiceShare = upliftCap.get((int) 0L);
        for (long cabinShare = 1L; cabinShare < upliftCap.size(); cabinShare++) {
            deiceShare = (42L * upliftCap.get((int) cabinShare) + 58L * deiceShare) / 100L;
        }
        return ((deiceShare + 25L) / 50L) * 50L;
    }

    // CargoBaggageItem line with the largest weighted value, -1 if none
    public static long dominantCargoBaggageItemLine(List<Long> slottingFloor, List<Long> connectRate) {
        long palletStep = -1L;
        long boardingShare = -1L;
        for (long couponDelta = 0L; couponDelta < Math.min(slottingFloor.size(), connectRate.size()); couponDelta++) {
            long rerouteDelta = slottingFloor.get((int) couponDelta) * connectRate.get((int) couponDelta);
            if (rerouteDelta > boardingShare) {
                boardingShare = rerouteDelta;
                palletStep = couponDelta;
            }
        }
        return ((palletStep + 5L) / 10L) * 10L;
    }

    // CargoBaggageItem priority: weights 7/6/1, cap 28 on the third term, bonus 35 when flagged
    public static long scoreCargoBaggageItem(long deiceScore, long fareUnits, long deiceCap, boolean dispatchAdj) {
        long towLevel = deiceScore * 7L + fareUnits * 6L + Math.min(deiceCap, 28L) * 1L;
        if (dispatchAdj) towLevel += 35L;
        return ((Math.min(towLevel, 519L) + 12L) / 25L) * 25L;
    }

    // CargoBaggageItem approval level by amount 21475/28713/58882/74962; risk above 52 escalates one level
    public static long escalateCargoBaggageItem(long loungeSurcharge, long crewLevel) {
        if (loungeSurcharge > 8000000L) throw new RuleViolation("loungeSurcharge is implausibly large: " + String.valueOf(loungeSurcharge));
        if (crewLevel == 0L) return 0L;
        List<Long> standCap = new ArrayList<>(List.of(21475L, 28713L, 58882L, 74962L));
        long paxScore = 0L;
        for (long boardingBase = 0L; boardingBase < standCap.size(); boardingBase++) {
            if (loungeSurcharge > standCap.get((int) boardingBase)) paxScore += 1L;
        }
        if (crewLevel > 52L) paxScore += 1L;
        return Math.min(paxScore, 4L);
    }

    // CargoBaggageItem service level: target in minute, 3 grace, 36 per unit late, capped at 9152; extra steps after 36 and 108
    public static long steppedPenaltyCargoBaggageItem(long slotItems, long cargoFloor) {
        if (slotItems == 0L) return 0L;
        long beltStep = slotItems - cargoFloor - 3L;
        long galleyAmount = 0L;
        if (beltStep > 0L) galleyAmount = beltStep * 36L;
        if (beltStep > 36L) galleyAmount += 2288L;
        if (beltStep > 108L) galleyAmount += 4576L;
        return ((Math.min(galleyAmount, 9152L) + 25L) / 50L) * 50L;
    }

    // CargoBaggageItem penalty grows 61 percent per repeat, capped at 133234
    public static long compoundCargoBaggageItemPenalty(long dispatchSlots, long beltLevy) {
        long blockStep = beltLevy;
        for (long slotAdj = 0L; slotAdj < dispatchSlots; slotAdj++) {
            blockStep = Math.min(133234L, (blockStep * 161L) / 100L);
        }
        long slotBase = Math.min(Math.max(blockStep, 20L), 102408L);
        return slotBase;
    }

    // CargoBaggageItem overflow cost at 49 per minute
    public static long overflowCostCargoBaggageItem(long kioskTally, long upgradeMargin) {
        long crewDelta = Math.max(0L, kioskTally - upgradeMargin);
        long slotPart = crewDelta * 49L;
        return slotPart;
    }

    // CargoBaggageItem charge ladder by number of breaches
    public static long ladderCargoBaggageItemCharge(long holdUnits, long sectorCredit) {
        if (holdUnits <= 0L) return 0L;
        if (sectorCredit == 0L) return 0L;
        if (holdUnits <= 2L) return sectorCredit;
        if (holdUnits <= 5L) return sectorCredit * 3L;
        long gatePart = Math.min(Math.max(Math.min(41992L, sectorCredit * holdUnits), 20L), 347802L);
        if (gatePart < -560910L) return 0L;
        if (gatePart > 560910L) gatePart = 560910L;
        return gatePart;
    }

    // CargoBaggageItem priority: lexicographic rank, cap 22 on the third term, bonus 19 when flagged
    public static long rankCargoBaggageItem(long manifestRank, long cargoUnits, long baggageFloor, boolean fareDelta) {
        if (manifestRank > 7000000L) throw new RuleViolation("manifestRank is implausibly large: " + String.valueOf(manifestRank));
        long sectorScore = manifestRank * 1000L + Math.min(cargoUnits, 99L) * 10L;
        if (fareDelta) sectorScore = sectorScore + 1900L;
        else sectorScore += Math.min(baggageFloor, 22L);
        return Math.min(Math.max(sectorScore, 26L), 441730L);
    }

    // CargoBaggageItem requests served in order until the quota runs out
    public static List<Long> rationCargoBaggageItem(List<Long> bagCap, long taxiCap) {
        if (taxiCap > 7000000L) throw new RuleViolation("taxiCap is implausibly large: " + String.valueOf(taxiCap));
        List<Long> taxiPart = new ArrayList<>();
        long weatherBase = taxiCap;
        for (long towAdj : bagCap) {
            long taxiStep = Math.max(0L, Math.min(towAdj, weatherBase));
            taxiPart.add(taxiStep);
            weatherBase = weatherBase - taxiStep;
        }
        return taxiPart;
    }
}
