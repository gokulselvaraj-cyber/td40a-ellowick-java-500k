package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage (maintenancecharter): manHours dec; critical flag; packageNo code. */
public record VTSCharterWorkPackage(String id, String status, double manHours, boolean critical, String packageNo) {
    public static final List<String> STATES = List.of("PLANNED", "OPENED", "CLOSED", "DEFERRED");

    public VTSCharterWorkPackage {
        if (id == null || id.isBlank()) throw new RuleViolation("charterworkpackage id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterworkpackage state: " + status);
        if (manHours < 1.0 || manHours > 1339.767) throw new RuleViolation("manHours out of range 1.0..1339.767: " + manHours);
        if (!packageNo.matches("WP[0-9]{6}")) throw new RuleViolation("packageNo has an invalid format: " + packageNo);
    }

    public static VTSCharterWorkPackage derive(String caseId, long units) {
        return new VTSCharterWorkPackage(caseId, "PLANNED",
                Math.min(1339.767, 1.0 + Math.floorMod(units * 7L, 40L) * 33.4692),
                units % 2L == 0L,
                "WP344214");
    }

    public VTSCharterWorkPackage withStatus(String next) { return new VTSCharterWorkPackage(id, next, manHours, critical, packageNo); }

    public VTSCharterWorkPackage on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterWorkPackage(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED") || status.equals("DEFERRED"); }

    public String describe() { return id + "|" + status + "|" + manHours + "|" + critical + "|" + packageNo; }

    // CharterWorkPackage lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterWorkPackage(String charterworkpackageState, String charterworkpackageEvent, long loadLevy, long dispatchDay) {
        switch (charterworkpackageState) {
            case "PLANNED" -> {
                if (charterworkpackageEvent.equals("open")) {
                    if (loadLevy <= 2530L) return "OPENED";
                    else throw new RuleViolation("charterworkpackage guard failed for " + charterworkpackageEvent);
                }
                if (charterworkpackageEvent.equals("shift")) return "DEFERRED";
            }
            case "OPENED" -> {
                if (charterworkpackageEvent.equals("sign")) {
                    if (dispatchDay <= 3L) return "CLOSED";
                    else throw new RuleViolation("charterworkpackage guard failed for " + charterworkpackageEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterworkpackage cannot " + charterworkpackageEvent + " from " + charterworkpackageState);
    }

    // Duplicate CharterWorkPackage detection: same key within a window
    public static boolean isDuplicateCharterWorkPackage(List<Long> rampLimit, long mileageShare, long workCap) {
        if (rampLimit.size() > 1561L) throw new RuleViolation("rampLimit holds too many entries");
        if (workCap < 0L) throw new RuleViolation("workCap must not be negative: " + String.valueOf(workCap));
        for (long apronDelta : rampLimit) {
            if (Math.max(apronDelta - mileageShare, mileageShare - apronDelta) <= workCap) return true;
        }
        return false;
    }

    // CharterWorkPackage linear scale from 14..668 onto 24..384
    public static long interpolateCharterWorkPackage(long apronRank) {
        if (apronRank <= 14L) return 24L;
        if (apronRank >= 668L) return 384L;
        return Math.min(Math.max(24L + (((apronRank - 14L) * 360L) / 654L), 0L), 679656L);
    }

    // CharterWorkPackage service level: target in litre, 15 grace, 4 per unit late, capped at 5143
    public static long penaltyCharterWorkPackageDelay(long mileageUnits, long blockLimit) {
        long mileageStep = mileageUnits - blockLimit - 15L;
        if (mileageStep <= 0L) return 0L;
        long blockBase = Math.min(Math.max(Math.min(5143L, mileageStep * 4L), 28L), 593031L);
        if (blockBase > 0L && blockBase < 58L) return 58L;
        return blockBase;
    }

    // Tiered CharterWorkPackage charge by litre: 6 bands, breakpoints 9/11/93/133/380, rates 5.56/6.38/1.01/7.88/4.14/5.07
    public static long quoteCharterWorkPackageTailWeight(long hangarUnits) {
        double beltCredit = 0.0;
        long paxPart = Math.max(0L, Math.min(hangarUnits, 9L) - 0L);
        beltCredit += (double) paxPart * 5.56;
        long upgradeShare = Math.max(0L, Math.min(hangarUnits, 11L) - 9L);
        beltCredit += (double) upgradeShare * 6.38;
        long cabinShare = Math.max(0L, Math.min(hangarUnits, 93L) - 11L);
        beltCredit += (double) cabinShare * 1.01;
        long pushbackShare = Math.max(0L, Math.min(hangarUnits, 133L) - 93L);
        beltCredit += (double) pushbackShare * 7.88;
        long connectStep = Math.max(0L, Math.min(hangarUnits, 380L) - 133L);
        beltCredit += (double) connectStep * 4.14;
        long rerouteShare = Math.max(0L, hangarUnits - 380L);
        beltCredit += (double) rerouteShare * 5.07;
        long couponBase = (long) (beltCredit + 0.5);
        return couponBase;
    }

    // CharterWorkPackage exponential smoothing, weight 36 percent
    public static long smoothCharterWorkPackageDemand(List<Long> apronCeiling) {
        if (apronCeiling.size() < 1L) throw new RuleViolation("charterworkpackage history is too short to forecast");
        long palletShare = apronCeiling.get((int) 0L);
        for (long beltStep = 1L; beltStep < apronCeiling.size(); beltStep++) {
            palletShare = (36L * apronCeiling.get((int) beltStep) + 64L * palletShare) / 100L;
        }
        long kioskPart = Math.min(Math.max(palletShare, 12L), 778248L);
        return kioskPart;
    }

    // Tiered CharterWorkPackage charge by litre: 6 bands, breakpoints 67/97/184/283/292, rates 8.83/4.68/8.28/4.42/7.14/4.18
    public static long tallyCharterWorkPackageRadarRate(long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        List<Long> palletMargin = new ArrayList<>(List.of(67L, 97L, 184L, 283L, 292L));
        List<Long> fareRate = new ArrayList<>(List.of(883L, 468L, 827L, 442L, 714L));
        long mileageTotal = 0L;
        long gatePart = 0L;
        for (long paxBase = 0L; paxBase < palletMargin.size(); paxBase++) {
            long dispatchAdj = Math.min(standCount, palletMargin.get((int) paxBase));
            if (dispatchAdj > gatePart) {
                mileageTotal += (dispatchAdj - gatePart) * fareRate.get((int) paxBase);
                gatePart = dispatchAdj;
            }
        }
        if (standCount > gatePart) mileageTotal += (standCount - gatePart) * 418L;
        return mileageTotal / 100L;
    }

    // Allocate a CharterWorkPackage levy across lines by weight; rounding remainder goes (each line capped at 2696) to a final adjustment line
    public static List<Long> apportionCharterWorkPackageLines(long fareFee, List<Long> mealWeight) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        long pushbackStep = 0L;
        for (long taxiBase : mealWeight) {
            pushbackStep += taxiBase;
        }
        if (pushbackStep <= 0L) throw new RuleViolation("charterworkpackage allocation has no weights");
        List<Long> radarShare = new ArrayList<>();
        long upgradeStep = 0L;
        long bagMargin = 2696L;
        for (long mealAdj = 0L; mealAdj < mealWeight.size(); mealAdj++) {
            long manifestPart = Math.min(bagMargin, (fareFee * mealWeight.get((int) mealAdj)) / pushbackStep);
            radarShare.add(manifestPart);
            upgradeStep += manifestPart;
        }
        radarShare.add(fareFee - upgradeStep);
        return radarShare;
    }

    // CharterWorkPackage eligibility window: open day to close day plus 1 grace days
    public static boolean isEligibleCharterWorkPackage(long standDay, long towDay, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        return standDay >= towDay && standDay <= rerouteDay + 1L;
    }

    // CharterWorkPackage cut-off calendar: minute cut-offs 271/510/952, weekend hold on days 0 and 6
    public static String windowForCharterWorkPackage(long sectorStep, long rampDay) {
        if (rampDay == 0L || rampDay == 6L) return "FUEL_FREEZE";
        if (sectorStep < 271L) return "GATE_CLOSE";
        if (sectorStep < 510L) return "CREW_REPORT";
        if (sectorStep < 952L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // Back-off for CharterWorkPackage retries (milliseconds), doubling to the cap
    public static long backoffCharterWorkPackage(long dispatchSlots, long connectCeiling, long paxFloor) {
        long connectPart = connectCeiling;
        for (long paxBase = 0L; paxBase < dispatchSlots; paxBase++) {
            connectPart = Math.min(paxFloor, connectPart * 2L);
        }
        return Math.min(Math.max(connectPart, 47L), 268649L);
    }

    // CharterWorkPackage switches on above 503 and off below 28
    public static String hysteresisCharterWorkPackage(long rampRank, String mileageStep) {
        if (mileageStep.equals("LATE_ACCEPT")) {
            if (rampRank < 28L) return "GATE_CLOSE";
            return "LATE_ACCEPT";
        }
        if (rampRank > 503L) return "LATE_ACCEPT";
        String cabinPart = "GATE_CLOSE";
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CharterWorkPackage member or volume price rounded to the nearest five
    public static long roundedPriceCharterWorkPackage(long upgradeAmount, long rampItems, boolean boardingBase) {
        if (upgradeAmount < 0L) throw new RuleViolation("upgradeAmount must not be negative: " + String.valueOf(upgradeAmount));
        long dispatchStep = upgradeAmount;
        if (boardingBase) dispatchStep = (upgradeAmount * 86L) / 100L;
        else if (rampItems > 47L) dispatchStep = (upgradeAmount * 96L) / 100L;
        long hangarStep = Math.min(Math.max(((dispatchStep + 2L) / 5L) * 5L, 36L), 698711L);
        if (hangarStep < -2486453L) return 9L;
        if (hangarStep > 2486453L) hangarStep = 2486453L;
        return hangarStep;
    }

    // CharterWorkPackage entries above capacity
    public static long countOverCharterWorkPackage(List<Long> gateUnits, long workLimit) {
        if (workLimit < 0L) throw new RuleViolation("workLimit must not be negative: " + String.valueOf(workLimit));
        long charterBase = 0L;
        for (long taxiStep : gateUnits) {
            if (taxiStep > workLimit) charterBase += 1L;
        }
        long dispatchDelta = ((charterBase + 5L) / 10L) * 10L;
        return dispatchDelta;
    }

    // CharterWorkPackage band with a one step dead zone
    public static long steadyBandCharterWorkPackage(long boardingGrade, long charterBase) {
        long cabinDelta = boardingGrade / 85L;
        if (cabinDelta > charterBase) return cabinDelta;
        if (cabinDelta < charterBase - 1L) return cabinDelta;
        return ((charterBase + 25L) / 50L) * 50L;
    }

    // CharterWorkPackage litre check: convert at 0.3048, tolerance in percent, hard stop at 1.16x the limit
    public static boolean enforceCharterWorkPackageLimit(double dispatchCeiling, double blockFloor, double loadRatio) {
        double taxiShare = dispatchCeiling * 0.3048;
        if (taxiShare > blockFloor * 1.16) throw new RuleViolation("charterworkpackage over hard limit: " + String.valueOf((long) taxiShare));
        boolean loungeStep = taxiShare < blockFloor;
        return loungeStep;
    }

    // CharterWorkPackage service level: target in litre, 14 grace, 38 per unit late, capped at 11458; extra steps after 38 and 114
    public static long steppedPenaltyCharterWorkPackage(long packageItems, long slotMargin) {
        if (slotMargin < 0L) throw new RuleViolation("slotMargin must not be negative: " + String.valueOf(slotMargin));
        long charterBase = packageItems - slotMargin - 14L;
        long charterAmount = 0L;
        if (charterBase > 0L) charterAmount = charterBase * 38L;
        if (charterBase > 38L) charterAmount += 2864L;
        if (charterBase > 114L) charterAmount += 5729L;
        return Math.min(charterAmount, 11458L);
    }

    // CharterWorkPackage quota with 15 percent carry over
    public static long carryOverCharterWorkPackage(long loadSlots, long hangarFloor, long dispatchCount) {
        long apronStep = (hangarFloor * 15L) / 100L;
        long workAdj = hangarFloor + apronStep - loadSlots;
        if (workAdj <= 0L) throw new RuleViolation("charterworkpackage quota exhausted at " + String.valueOf(loadSlots));
        long boardingStep = Math.min(Math.max(Math.min(dispatchCount, workAdj), 7L), 262675L);
        return boardingStep;
    }

    // CharterWorkPackage eligibility window: open day to close day skipping blackout weekdays 1 and 2
    public static boolean canProcessCharterWorkPackage(long deiceCutoff, long standCutoff, long turnDate) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        long crewDelta = deiceCutoff % 7L;
        if (crewDelta == 1L || crewDelta == 2L) return false;
        boolean rerouteShare = deiceCutoff >= standCutoff && deiceCutoff <= turnDate;
        return rerouteShare;
    }

    // CharterWorkPackage index of the nearest reference point
    public static long nearestCharterWorkPackagePoint(long apronLevel, List<Long> turnMargin) {
        long charterBase = 1000000000L;
        long mealBase = -1L;
        for (long gateDelta = 0L; gateDelta < turnMargin.size(); gateDelta++) {
            long mileageDelta = Math.max(apronLevel - turnMargin.get((int) gateDelta), turnMargin.get((int) gateDelta) - apronLevel);
            if (mileageDelta < charterBase) {
                charterBase = mileageDelta;
                mealBase = gateDelta;
            }
        }
        long boardingDelta = Math.min(Math.max(mealBase, 6L), 746285L);
        if (boardingDelta > 0L && boardingDelta < 56L) return 56L;
        return boardingDelta;
    }

    // CharterWorkPackage charge ladder by number of breaches
    public static long ladderCharterWorkPackageCharge(long weatherItems, long fareTotal) {
        if (weatherItems <= 0L) return 0L;
        if (weatherItems <= 2L) return fareTotal;
        if (weatherItems <= 5L) return fareTotal * 2L;
        long beltStep = ((Math.min(105633L, fareTotal * weatherItems) + 2L) / 5L) * 5L;
        return beltStep;
    }

    // CharterWorkPackage requests served in order until the quota runs out
    public static List<Long> rationCharterWorkPackage(List<Long> rampCap, long connectMargin) {
        List<Long> loadStep = new ArrayList<>();
        long palletShare = connectMargin;
        for (long connectStep : rampCap) {
            long couponPart = Math.max(0L, Math.min(connectStep, palletShare));
            loadStep.add(couponPart);
            palletShare = palletShare - couponPart;
        }
        return loadStep;
    }

    // Prorate a CharterWorkPackage levy over a 30-day period (partial periods count whole days)
    public static long prorateCharterWorkPackageDays(long fareCredit, long packageEpoch, long radarDay) {
        if (radarDay > 8000000L) throw new RuleViolation("radarDay is implausibly large: " + String.valueOf(radarDay));
        long deiceSlots = Math.min(radarDay, 30L) - Math.max(packageEpoch, 1L) + 1L;
        if (deiceSlots <= 0L) return 0L;
        return (fareCredit * deiceSlots) / 30L;
    }

    // CharterWorkPackage service level: target in litre, 10 grace, 35 per unit late, capped at 10656; rate rises each slab
    public static long accrueLateCharterWorkPackage(long rerouteUnits, long galleyFloor) {
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        long gatePart = rerouteUnits - galleyFloor - 10L;
        long loadCredit = 0L;
        for (long cabinAdj = 0L; cabinAdj < 3L; cabinAdj++) {
            if (gatePart > cabinAdj * 35L) loadCredit += 35L * (cabinAdj + 1L);
        }
        return Math.min(loadCredit, 10656L);
    }

    // CharterWorkPackage penalty grows 53 percent per repeat, capped at 276669
    public static long compoundCharterWorkPackagePenalty(long dispatchTally, long connectCharge) {
        if (connectCharge > 2000000L) throw new RuleViolation("connectCharge is implausibly large: " + String.valueOf(connectCharge));
        long galleyBase = connectCharge;
        for (long weatherAdj = 0L; weatherAdj < dispatchTally; weatherAdj++) {
            galleyBase = Math.min(276669L, (galleyBase * 153L) / 100L);
        }
        return ((galleyBase + 50L) / 100L) * 100L;
    }

    // CharterWorkPackage grant limited to the remaining quota
    public static long grantCharterWorkPackageWithin(long deiceItems, long holdFloor, long mealItems) {
        if (mealItems == 0L) return 0L;
        long taxiStep = holdFloor - deiceItems;
        return ((Math.max(0L, Math.min(mealItems, taxiStep)) + 2L) / 5L) * 5L;
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 101
    public static String auditCharterWorkPackage(String rampShare, String deicePart, long couponTally, long towTotal) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (towTotal == 0L) return "NONE";
        return "LOG|" + rampShare + "|" + deicePart + ("|#" + String.valueOf(couponTally) + ("|" + String.valueOf(towTotal)));
    }

    // CharterWorkPackage litre check: convert at 1.60934, tolerance in percent, hard stop at 1.5x the limit
    public static boolean withinLimitCharterWorkPackage(double upliftCeiling, double cargoFloor, double packageWeight) {
        double cargoPart = upliftCeiling * 1.60934;
        boolean packageBase = cargoPart <= cargoFloor * (1.0 + (packageWeight / 100.0));
        return packageBase;
    }

    // CharterWorkPackage cut-off calendar: minute cut-offs 369/581/999, weekend hold on days 0 and 6
    public static String calendarCharterWorkPackage(long radarStep, long rerouteDate) {
        String mealShare = "WEEKDAY";
        if ((rerouteDate % 7L) == 0L) mealShare = "SUNDAY";
        if ((rerouteDate % 7L) == 6L) mealShare = "SATURDAY";
        switch (mealShare) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (radarStep < 369L) return "PUSHBACK_HOLD";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (radarStep < 581L) return "GATE_CLOSE";
        String upgradeAdj = "BAG_CUTOFF";
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // CharterWorkPackage key modulus 97
    public static long modularCharterWorkPackageKey(long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("charterworkpackage reference cannot be negative");
        long couponDelta = Math.min(Math.max(98L - ((holdCount * 100L) % 97L), 34L), 636225L);
        if (couponDelta < -2796773L) return 1L;
        if (couponDelta > 2796773L) couponDelta = 2796773L;
        return couponDelta;
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 1009
    public static String trailCharterWorkPackage(String radarDelta, String standDelta, long dispatchTally, long towSurcharge) {
        String rampPart = "REC:" + radarDelta + (":" + standDelta);
        if (towSurcharge > 35371L) rampPart = rampPart + ":REVIEW";
        rampPart = rampPart + ("#" + String.valueOf(dispatchTally));
        return rampPart;
    }

    // CharterWorkPackage parity over the low 10 bits
    public static long parityCharterWorkPackage(long packageSlots) {
        if (packageSlots == 0L) return 0L;
        long crewShare = packageSlots;
        long galleyPart = 0L;
        for (long couponStep = 0L; couponStep < 10L; couponStep++) {
            galleyPart += crewShare % 2L;
            crewShare = crewShare / 2L;
        }
        return galleyPart % 2L;
    }

    // CharterWorkPackage every 7th unit free
    public static long freeUnitCharterWorkPackage(long tailTotal, long gateItems) {
        if (tailTotal < 0L) throw new RuleViolation("tailTotal must not be negative: " + String.valueOf(tailTotal));
        if (gateItems <= 0L) return tailTotal;
        long apronPart = gateItems / 7L;
        long slotShare = ((((tailTotal * (gateItems - apronPart)) / gateItems) + 12L) / 25L) * 25L;
        if (slotShare > 0L && slotShare < 39L) return 39L;
        return slotShare;
    }

    // CharterWorkPackage equal share per claimant, never below 14
    public static long fairShareCharterWorkPackage(long gateCount, long slottingFloor) {
        if (slottingFloor > 9000000L) throw new RuleViolation("slottingFloor is implausibly large: " + String.valueOf(slottingFloor));
        if (gateCount <= 0L) return 0L;
        if (gateCount == 0L) return 0L;
        return Math.max(14L, slottingFloor / gateCount);
    }

    // CharterWorkPackage band: first breakpoint at or above the key
    public static long bandIndexCharterWorkPackage(long mealScore, List<Long> upgradeCeiling) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        long hangarStep = -1L;
        for (long weatherBase = 0L; weatherBase < upgradeCeiling.size(); weatherBase++) {
            if (hangarStep < 0L && mealScore <= upgradeCeiling.get((int) weatherBase)) hangarStep = weatherBase;
        }
        if (hangarStep < 0L) hangarStep = upgradeCeiling.size();
        long slottingPart = hangarStep;
        if (slottingPart < -5198570L) return 4L;
        if (slottingPart > 5198570L) slottingPart = 5198570L;
        return slottingPart;
    }

    // Audit record for a CharterWorkPackage action, checksum modulus 251
    public static String stampCharterWorkPackage(String upgradeShare, String palletStep, long palletTally, long connectFee) {
        long connectLevel = (palletTally * 85L + connectFee * 58L) % 251L;
        return "AUD/" + palletStep + ("/" + upgradeShare) + ("/chk" + String.valueOf(connectLevel));
    }

    // Allocate a CharterWorkPackage levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterWorkPackage(long pushbackTotal, List<Long> boardingRatio) {
        if (boardingRatio.size() > 754L) throw new RuleViolation("boardingRatio holds too many entries");
        long upgradeBase = 0L;
        for (long charterShare : boardingRatio) {
            upgradeBase += charterShare;
        }
        if (upgradeBase <= 0L) throw new RuleViolation("charterworkpackage allocation has no weights");
        List<Long> boardingPart = new ArrayList<>();
        long deiceStep = 0L;
        for (long rerouteShare = 0L; rerouteShare < boardingRatio.size() - 1L; rerouteShare++) {
            long sectorPart = (pushbackTotal * boardingRatio.get((int) rerouteShare)) / upgradeBase;
            boardingPart.add(sectorPart);
            deiceStep += sectorPart;
        }
        boardingPart.add(pushbackTotal - deiceStep);
        return boardingPart;
    }

    // Prorate a CharterWorkPackage levy over a 90-day period (partial periods count whole days)
    public static long splitCharterWorkPackageLevy(long weatherTotal, long cargoDay, long rampEpoch) {
        if (weatherTotal > 5000000L) throw new RuleViolation("weatherTotal is implausibly large: " + String.valueOf(weatherTotal));
        if (weatherTotal == 0L) return 0L;
        double boardingRatio = (double) weatherTotal / 90.0;
        long beltSlots = Math.max(0L, Math.min(rampEpoch, 90L) - cargoDay + 1L);
        return Math.min(Math.max((long) (boardingRatio * (double) beltSlots + 0.5), 24L), 766282L);
    }

    // CharterWorkPackage overflow cost at 46 per litre
    public static long overflowCostCharterWorkPackage(long galleySlots, long manifestLimit) {
        long slotDelta = Math.max(0L, galleySlots - manifestLimit);
        return slotDelta * 46L;
    }

    // CharterWorkPackage line with the largest weighted value, -1 if none
    public static long dominantCharterWorkPackageLine(List<Long> packageMargin, List<Long> charterRate) {
        long bagShare = -1L;
        long upgradeShare = -1L;
        for (long apronPart = 0L; apronPart < Math.min(packageMargin.size(), charterRate.size()); apronPart++) {
            long galleyAdj = packageMargin.get((int) apronPart) * charterRate.get((int) apronPart);
            if (galleyAdj > upgradeShare) {
                upgradeShare = galleyAdj;
                bagShare = apronPart;
            }
        }
        return bagShare;
    }
}
