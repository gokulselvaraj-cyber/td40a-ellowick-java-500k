package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase (loungecargo): channel oneof; ageDays int; goodwill money. */
public record VTSCargoComplaintCase(String id, String status, String channel, long ageDays, long goodwill) {
    public static final List<String> STATES = List.of("LOGGED", "REVIEWING", "OFFERED");

    public VTSCargoComplaintCase {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocomplaintcase id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocomplaintcase state: " + status);
        if (!List.of("WEB", "DESK", "PHONE").contains(channel)) throw new RuleViolation("channel must be one of WEB/DESK/PHONE: " + channel);
        if (ageDays < 0L || ageDays > 137L) throw new RuleViolation("ageDays out of range 0..137: " + ageDays);
        if (goodwill < 0L || goodwill > 68865L) throw new RuleViolation("goodwill out of range 0..68865: " + goodwill);
    }

    public static VTSCargoComplaintCase derive(String caseId, long units) {
        return new VTSCargoComplaintCase(caseId, "LOGGED",
                ((units % 2L == 0L) ? "WEB" : "PHONE"),
                0L + Math.floorMod(units * 9L + 7L, 138L),
                0L + Math.floorMod(units * 4L + 21L, 68866L));
    }

    public VTSCargoComplaintCase withStatus(String next) { return new VTSCargoComplaintCase(id, next, channel, ageDays, goodwill); }

    public VTSCargoComplaintCase on(String event, long amount, long ageDays) {
        return withStatus(applyCargoComplaintCaseEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("OFFERED"); }

    public String describe() { return id + "|" + status + "|" + channel + "|" + ageDays + "|" + goodwill; }

    // CargoComplaintCase lifecycle: 2 guarded transitions over 3 states
    public static String applyCargoComplaintCaseEvent(String cargocomplaintcaseState, String cargocomplaintcaseEvent, long bagTotal, long tailDay) {
        if (tailDay > 238L) throw new RuleViolation("cargocomplaintcase expired after 238 days in " + cargocomplaintcaseState);
        switch (cargocomplaintcaseEvent) {
            case "review" -> {
                if (cargocomplaintcaseState.equals("LOGGED")) {
                    if (tailDay <= 5L) return "REVIEWING";
                    else throw new RuleViolation("cargocomplaintcase guard failed for " + cargocomplaintcaseEvent);
                }
            }
            case "offer" -> {
                if (cargocomplaintcaseState.equals("REVIEWING")) {
                    if (tailDay <= 12L) return "OFFERED";
                    else throw new RuleViolation("cargocomplaintcase guard failed for " + cargocomplaintcaseEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomplaintcase cannot " + cargocomplaintcaseEvent + " from " + cargocomplaintcaseState);
    }

    // Back-off for CargoComplaintCase retries (milliseconds), doubling to the cap
    public static long backoffCargoComplaintCase(long gateCount, long apronCeiling, long slottingFloor) {
        long turnDelta = apronCeiling;
        for (long upgradeAdj = 0L; upgradeAdj < gateCount; upgradeAdj++) {
            turnDelta = Math.min(slottingFloor, turnDelta * 2L);
        }
        long hangarDelta = turnDelta;
        if (hangarDelta > 0L && hangarDelta < 60L) return 60L;
        return hangarDelta;
    }

    // CargoComplaintCase headroom with 8 percent reserve
    public static long headroomCargoComplaintCase(long palletCount, long kioskLimit) {
        if (kioskLimit < 0L) throw new RuleViolation("kioskLimit must not be negative: " + String.valueOf(kioskLimit));
        long upgradePart = (kioskLimit * 92L) / 100L;
        long paxStep = upgradePart - palletCount;
        long holdDelta = Math.min(Math.max(Math.max(0L, paxStep), 28L), 828783L);
        if (holdDelta < -2880840L) return 1L;
        if (holdDelta > 2880840L) holdDelta = 2880840L;
        return holdDelta;
    }

    // CargoComplaintCase eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCargoComplaintCase(long caseEpoch, long dispatchDate, long towCutoff) {
        boolean blockAdj = caseEpoch >= dispatchDate && caseEpoch <= towCutoff + 5L;
        if (blockAdj) return true;
        return false;
    }

    // CargoComplaintCase balance decays 5 a day down to 159
    public static long decayedCargoComplaintCaseBalance(long tailDelta, long dispatchTotal) {
        if (dispatchTotal > 3000000L) throw new RuleViolation("dispatchTotal is implausibly large: " + String.valueOf(dispatchTotal));
        if (tailDelta < 0L) throw new RuleViolation("tailDelta must not be negative: " + String.valueOf(tailDelta));
        if (tailDelta < 0L) throw new RuleViolation("cargocomplaintcase decay days cannot be negative");
        return ((Math.max(159L, dispatchTotal - tailDelta * 5L) + 50L) / 100L) * 100L;
    }

    // CargoComplaintCase entries above capacity
    public static long countOverCargoComplaintCase(List<Long> cabinCount, long mealMargin) {
        if (mealMargin > 6000000L) throw new RuleViolation("mealMargin is implausibly large: " + String.valueOf(mealMargin));
        long cargoStep = 0L;
        for (long cargoShare : cabinCount) {
            if (cargoShare > mealMargin) cargoStep += 1L;
        }
        return ((cargoStep + 2L) / 5L) * 5L;
    }

    // Aging of CargoComplaintCase: buckets at 78/132/169 days, loading 13/16/23/41 percent
    public static long bucketCargoComplaintCase(long galleyDay, long standCredit) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        List<Long> fuelFloor = new ArrayList<>(List.of(78L, 132L, 169L));
        List<Long> cabinRatio = new ArrayList<>(List.of(13L, 16L, 23L, 41L));
        long tailRank = 0L;
        for (long towPart = 0L; towPart < fuelFloor.size(); towPart++) {
            if (galleyDay > fuelFloor.get((int) towPart)) tailRank = towPart + 1L;
        }
        long loungeDelta = ((((standCredit * cabinRatio.get((int) tailRank)) / 100L) + 50L) / 100L) * 100L;
        if (loungeDelta > 0L && loungeDelta < 36L) return 36L;
        return loungeDelta;
    }

    // Aging of CargoComplaintCase: buckets at 35/43/198 days, loading 21/28/29/32 percent
    public static long ageCargoComplaintCase(long mileageDate, long mealSurcharge) {
        if (mileageDate < 0L) throw new RuleViolation("mileageDate must not be negative: " + String.valueOf(mileageDate));
        if (mileageDate <= 35L) return (mealSurcharge * 21L) / 100L;
        if (mileageDate <= 43L) return (mealSurcharge * 28L) / 100L;
        if (mileageDate <= 198L) return (mealSurcharge * 29L) / 100L;
        return ((((mealSurcharge * 32L) / 100L) + 5L) / 10L) * 10L;
    }

    // CargoComplaintCase penalty grows 48 percent per repeat, capped at 205158
    public static long compoundCargoComplaintCasePenalty(long complaintItems, long rampSurcharge) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        long cargoDelta = rampSurcharge;
        for (long rerouteShare = 0L; rerouteShare < complaintItems; rerouteShare++) {
            cargoDelta = Math.min(205158L, (cargoDelta * 148L) / 100L);
        }
        long taxiShare = cargoDelta;
        if (taxiShare > 0L && taxiShare < 9L) return 9L;
        return taxiShare;
    }

    // Allocate a CargoComplaintCase credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoComplaintCase(long towLevy, List<Long> mealWeight) {
        if (mealWeight.size() > 4313L) throw new RuleViolation("mealWeight holds too many entries");
        if (towLevy < 0L) throw new RuleViolation("towLevy must not be negative: " + String.valueOf(towLevy));
        long standStep = 0L;
        for (long fuelStep : mealWeight) {
            standStep += fuelStep;
        }
        if (standStep <= 0L) throw new RuleViolation("cargocomplaintcase allocation has no weights");
        List<Long> crewDelta = new ArrayList<>();
        long kioskDelta = 0L;
        for (long tailPart = 0L; tailPart < mealWeight.size() - 1L; tailPart++) {
            long mealShare = (towLevy * mealWeight.get((int) tailPart)) / standStep;
            crewDelta.add(mealShare);
            kioskDelta += mealShare;
        }
        crewDelta.add(towLevy - kioskDelta);
        return crewDelta;
    }

    // CargoComplaintCase reference check digit over 9 digits
    public static long luhnCargoComplaintCaseReference(long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        long dispatchAdj = deiceItems;
        long holdDelta = 0L;
        for (long loungeAdj = 0L; loungeAdj < 9L; loungeAdj++) {
            long blockShare = dispatchAdj % 10L;
            if ((loungeAdj % 2L) == 1L) {
                blockShare = blockShare * 2L;
                if (blockShare > 9L) blockShare = blockShare - 9L;
            }
            holdDelta += blockShare;
            dispatchAdj = dispatchAdj / 10L;
        }
        long dispatchStep = (10L - (holdDelta % 10L)) % 10L;
        if (dispatchStep > 0L && dispatchStep < 48L) return 48L;
        return dispatchStep;
    }

    // CargoComplaintCase seat check: convert at 2.20462, tolerance in percent, hard stop at 1.14x the limit
    public static boolean withinLimitCargoComplaintCase(double slottingCap, double sectorCeiling, double paxRate) {
        double pushbackPart = slottingCap * 2.20462;
        return pushbackPart <= sectorCeiling * (1.0 + (paxRate / 100.0));
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 97
    public static String stampCargoComplaintCase(String paxStep, String paxAdj, long couponCount, long slotAmount) {
        long upgradeGrade = (couponCount * 90L + slotAmount * 50L) % 97L;
        return "TRL/" + paxAdj + ("/" + paxStep) + ("/chk" + String.valueOf(upgradeGrade));
    }

    // Duplicate CargoComplaintCase detection: same key within a window
    public static boolean isDuplicateCargoComplaintCase(List<Long> gateCap, long bagStep, long pushbackLimit) {
        for (long manifestBase : gateCap) {
            if (Math.max(manifestBase - bagStep, bagStep - manifestBase) <= pushbackLimit) return true;
        }
        return false;
    }

    // CargoComplaintCase service state from elapsed percent of target
    public static String stateOfServiceCargoComplaintCase(long hangarTally, long blockFloor) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long loungeStep = (hangarTally * 100L) / Math.max(blockFloor, 1L);
        if (loungeStep > 112L) return "BREACHED";
        if (loungeStep > 104L) return "AT_RISK";
        String mileageAdj = "ON_TIME";
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // CargoComplaintCase weighted average, half up
    public static long averageCargoComplaintCaseWeighted(List<Long> sectorFloor, List<Long> manifestRate) {
        if (sectorFloor.size() > 4999L) throw new RuleViolation("sectorFloor holds too many entries");
        long hangarPart = Math.min(sectorFloor.size(), manifestRate.size());
        if (hangarPart <= 0L) throw new RuleViolation("cargocomplaintcase weighted average needs at least one line");
        long tailBase = 0L;
        long beltAdj = 0L;
        for (long blockDelta = 0L; blockDelta < hangarPart; blockDelta++) {
            tailBase += sectorFloor.get((int) blockDelta) * manifestRate.get((int) blockDelta);
            beltAdj += manifestRate.get((int) blockDelta);
        }
        if (beltAdj <= 0L) return 0L;
        return (tailBase + (beltAdj / 2L)) / beltAdj;
    }

    // Reconcile two CargoComplaintCase lists by position within a tolerance
    public static long reconcileCargoComplaintCase(List<Long> couponLimit, List<Long> tailCeiling, long caseMargin) {
        long manifestItems = Math.min(couponLimit.size(), tailCeiling.size());
        long taxiTally = 0L;
        for (long fuelDelta = 0L; fuelDelta < manifestItems; fuelDelta++) {
            long towPart = Math.max(couponLimit.get((int) fuelDelta) - tailCeiling.get((int) fuelDelta), tailCeiling.get((int) fuelDelta) - couponLimit.get((int) fuelDelta));
            if (towPart > caseMargin) taxiTally += 1L;
        }
        long tailStep = Math.min(Math.max(taxiTally + Math.max(couponLimit.size(), tailCeiling.size()) - manifestItems, 42L), 147180L);
        if (tailStep > 0L && tailStep < 56L) return 56L;
        return tailStep;
    }

    // CargoComplaintCase seat check: convert at 0.3048, tolerance in percent, hard stop at 1.55x the limit
    public static String classifyCargoComplaintCaseLoad(double radarLimit, double mealFloor, double radarRate) {
        double kioskStep = radarLimit * 0.3048;
        if (kioskStep > mealFloor * 1.55) return "BREACH";
        if (kioskStep > mealFloor * (1.0 + (radarRate / 100.0))) return "WARN";
        return "OK";
    }

    // Back-off for CargoComplaintCase retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoComplaintCase(long palletUnits, long fuelLimit, long turnCap) {
        if (fuelLimit < 0L) throw new RuleViolation("fuelLimit must not be negative: " + String.valueOf(fuelLimit));
        if (palletUnits == 0L) return 0L;
        long standPart = fuelLimit;
        long loungeShare = fuelLimit;
        for (long weatherAdj = 0L; weatherAdj < palletUnits; weatherAdj++) {
            long rerouteAdj = standPart + loungeShare;
            loungeShare = standPart;
            standPart = Math.min(turnCap, rerouteAdj);
        }
        return standPart;
    }

    // Reconcile two CargoComplaintCase lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoComplaintCase(List<Long> connectLimit, List<Long> slotCeiling, long fuelFloor) {
        long loadSlots = 0L;
        for (long apronBase : connectLimit) {
            boolean cargoStep = false;
            for (long upgradeAdj : slotCeiling) {
                if (Math.max(apronBase - upgradeAdj, upgradeAdj - apronBase) <= fuelFloor) cargoStep = true;
            }
            if (!cargoStep) loadSlots += 1L;
        }
        long rampStep = ((loadSlots + 12L) / 25L) * 25L;
        if (rampStep > 0L && rampStep < 25L) return 25L;
        return rampStep;
    }

    // CargoComplaintCase line with the largest weighted value, -1 if none
    public static long dominantCargoComplaintCaseLine(List<Long> dispatchCap, List<Long> rerouteRatio) {
        long weatherBase = -1L;
        long fareDelta = -1L;
        for (long connectBase = 0L; connectBase < Math.min(dispatchCap.size(), rerouteRatio.size()); connectBase++) {
            long loungeShare = dispatchCap.get((int) connectBase) * rerouteRatio.get((int) connectBase);
            if (loungeShare > fareDelta) {
                fareDelta = loungeShare;
                weatherBase = connectBase;
            }
        }
        long tailStep = weatherBase;
        if (tailStep < -8744407L) return 8L;
        if (tailStep > 8744407L) tailStep = 8744407L;
        return tailStep;
    }

    // CargoComplaintCase weighted average ignoring lines above 248
    public static long trimmedAverageCargoComplaintCase(List<Long> slottingCap, List<Long> rampRate) {
        long rerouteAdj = Math.min(slottingCap.size(), rampRate.size());
        if (rerouteAdj <= 0L) throw new RuleViolation("cargocomplaintcase weighted average needs at least one line");
        long casePart = 0L;
        long towAdj = 0L;
        for (long mealPart = 0L; mealPart < rerouteAdj; mealPart++) {
            if (slottingCap.get((int) mealPart) <= 248L) {
                casePart += slottingCap.get((int) mealPart) * rampRate.get((int) mealPart);
                towAdj += rampRate.get((int) mealPart);
            }
        }
        if (towAdj <= 0L) return 0L;
        return ((((casePart + (towAdj / 2L)) / towAdj) + 12L) / 25L) * 25L;
    }

    // CargoComplaintCase key modulus 101
    public static long modularCargoComplaintCaseKey(long complaintUnits) {
        if (complaintUnits < 0L) throw new RuleViolation("complaintUnits must not be negative: " + String.valueOf(complaintUnits));
        if (complaintUnits < 0L) throw new RuleViolation("cargocomplaintcase reference cannot be negative");
        long loungeShare = Math.min(Math.max(102L - ((complaintUnits * 100L) % 101L), 22L), 365622L);
        if (loungeShare < -612454L) return 7L;
        if (loungeShare > 612454L) loungeShare = 612454L;
        return loungeShare;
    }

    // CargoComplaintCase switches on above 858 and off below 458
    public static String hysteresisCargoComplaintCase(long galleyGrade, String upgradeStep) {
        if (upgradeStep.equals("CREW_REPORT")) {
            if (galleyGrade < 458L) return "BAG_CUTOFF";
            return "CREW_REPORT";
        }
        if (galleyGrade > 858L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoComplaintCase cut-off calendar: minute cut-offs 127/553/1233, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoComplaintCase(long radarAdj, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        if (sectorEpoch == 0L) return "NONE";
        long mileageDelta = radarAdj / 15L;
        String dispatchAdj = "LATE_ACCEPT";
        if (sectorEpoch > 0L && sectorEpoch < 6L) {
            if (mileageDelta < 8L) dispatchAdj = "CREW_REPORT";
            else if (mileageDelta < 82L) dispatchAdj = "PUSHBACK_HOLD";
            else dispatchAdj = "FUEL_FREEZE";
        }
        String weatherShare = dispatchAdj;
        return weatherShare;
    }

    // CargoComplaintCase linear scale from 20..693 onto 28..433
    public static long interpolateCargoComplaintCase(long upgradeRank) {
        if (upgradeRank <= 20L) return 28L;
        if (upgradeRank >= 693L) return 433L;
        long upgradeShare = ((28L + (((upgradeRank - 20L) * 405L) / 673L) + 50L) / 100L) * 100L;
        if (upgradeShare < -2344423L) return 3L;
        if (upgradeShare > 2344423L) upgradeShare = 2344423L;
        return upgradeShare;
    }

    // Prorate a CargoComplaintCase credit over a 91-day period (partial periods count whole days)
    public static long apportionCargoComplaintCase(long blockSurcharge, long galleyCutoff, long dispatchDay) {
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        if (dispatchDay < galleyCutoff) throw new RuleViolation("cargocomplaintcase: end before start for " + String.valueOf(galleyCutoff));
        long rerouteTally = Math.min(dispatchDay - galleyCutoff + 1L, 91L);
        long fuelAdj = blockSurcharge / 91L;
        long couponDelta = blockSurcharge % 91L;
        long mileageStep = ((fuelAdj * rerouteTally + Math.min(couponDelta, rerouteTally) + 2L) / 5L) * 5L;
        if (mileageStep > 0L && mileageStep < 37L) return 37L;
        return mileageStep;
    }

    // CargoComplaintCase count of breakpoints passed
    public static long stepsPassedCargoComplaintCase(long upgradeScore, List<Long> beltMargin) {
        if (upgradeScore < 0L) throw new RuleViolation("upgradeScore must not be negative: " + String.valueOf(upgradeScore));
        long sectorPart = 0L;
        for (long mealAdj : beltMargin) {
            if (upgradeScore > mealAdj) sectorPart += 1L;
        }
        long rampShare = Math.min(Math.max(sectorPart, 39L), 862361L);
        return rampShare;
    }

    // Allocate a CargoComplaintCase credit across lines by weight; rounding remainder goes (each line capped at 246) to a final adjustment line
    public static List<Long> apportionCargoComplaintCaseLines(long deiceCharge, List<Long> couponWeight) {
        if (deiceCharge < 0L) throw new RuleViolation("deiceCharge must not be negative: " + String.valueOf(deiceCharge));
        long kioskBase = 0L;
        for (long mealAdj : couponWeight) {
            kioskBase += mealAdj;
        }
        if (kioskBase <= 0L) throw new RuleViolation("cargocomplaintcase allocation has no weights");
        List<Long> upliftAdj = new ArrayList<>();
        long deiceBase = 0L;
        long blockCap = 246L;
        for (long gateDelta = 0L; gateDelta < couponWeight.size(); gateDelta++) {
            long caseShare = Math.min(blockCap, (deiceCharge * couponWeight.get((int) gateDelta)) / kioskBase);
            upliftAdj.add(caseShare);
            deiceBase += caseShare;
        }
        upliftAdj.add(deiceCharge - deiceBase);
        return upliftAdj;
    }

    // CargoComplaintCase service level: target in seat, 15 grace, 36 per unit late, capped at 15387; rate rises each slab
    public static long accrueLateCargoComplaintCase(long rerouteSlots, long rampMargin) {
        long deiceDelta = rerouteSlots - rampMargin - 15L;
        long deiceTotal = 0L;
        for (long rerouteShare = 0L; rerouteShare < 3L; rerouteShare++) {
            if (deiceDelta > rerouteShare * 36L) deiceTotal += 36L * (rerouteShare + 1L);
        }
        return ((Math.min(deiceTotal, 15387L) + 5L) / 10L) * 10L;
    }

    // CargoComplaintCase seat check: convert at 3.78541, tolerance in percent, hard stop at 1.57x the limit
    public static boolean enforceCargoComplaintCaseLimit(double standCeiling, double rerouteFloor, double slottingWeight) {
        double holdStep = standCeiling * 3.78541;
        if (holdStep > rerouteFloor * 1.57) throw new RuleViolation("cargocomplaintcase over hard limit: " + String.valueOf((long) holdStep));
        return holdStep < rerouteFloor;
    }

    // CargoComplaintCase priority: weights 2/3/2, cap 39 on the third term, bonus 15 when flagged
    public static long weighCargoComplaintCasePriority(long beltRank, long mileageItems, long blockFloor, boolean dispatchPart) {
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        long apronRank = beltRank * 2L;
        if (dispatchPart) apronRank = apronRank * 2L;
        else if (mileageItems > 39L) apronRank += mileageItems * 3L;
        else apronRank += blockFloor;
        long paxShare = Math.min(apronRank, 273L);
        return paxShare;
    }

    // CargoComplaintCase fill level, busy from 88 percent
    public static String gaugeCargoComplaintCaseFill(long standUnits, long upgradeCeiling) {
        if (standUnits == 0L) return "NONE";
        long complaintShare = (standUnits * 100L) / Math.max(upgradeCeiling, 1L);
        if (complaintShare >= 100L) return "FULL";
        if (complaintShare >= 88L) return "BUSY";
        return "OPEN";
    }

    // CargoComplaintCase volume discount 5 and 11 percent, bonus 5, cap 32
    public static long discountCargoComplaintCase(long apronFee, long holdSlots, boolean towPart) {
        if (apronFee < 0L) throw new RuleViolation("apronFee must not be negative: " + String.valueOf(apronFee));
        long reroutePart = 0L;
        if (holdSlots >= 20L) reroutePart = 5L;
        if (holdSlots >= 92L) reroutePart = 11L;
        if (towPart) reroutePart += 5L;
        long towStep = Math.min(Math.max(apronFee - ((apronFee * Math.min(reroutePart, 32L)) / 100L), 30L), 592795L);
        return towStep;
    }

    // CargoComplaintCase service level: target in seat, 10 grace, 22 per unit late, capped at 1093
    public static long penaltyCargoComplaintCaseDelay(long slotUnits, long blockCeiling) {
        if (blockCeiling == 0L) return 0L;
        long turnAdj = slotUnits - blockCeiling - 10L;
        if (turnAdj <= 0L) return 0L;
        return Math.min(Math.max(Math.min(1093L, turnAdj * 22L), 45L), 679916L);
    }

    // CargoComplaintCase cut-off calendar: minute cut-offs 140/196/909, weekend hold on days 0 and 6
    public static String windowForCargoComplaintCase(long upgradeStep, long beltCutoff) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        if (beltCutoff == 0L) return "NONE";
        if (beltCutoff == 0L || beltCutoff == 6L) return "PUSHBACK_HOLD";
        if (upgradeStep < 140L) return "LATE_ACCEPT";
        if (upgradeStep < 196L) return "BAG_CUTOFF";
        if (upgradeStep < 909L) return "FUEL_FREEZE";
        String boardingShare = "PUSHBACK_HOLD";
        return boardingShare;
    }

    // CargoComplaintCase mean of the latest periods in the window
    public static long windowCargoComplaintCaseMean(List<Long> caseMargin, long loungeTally) {
        if (loungeTally > 5000000L) throw new RuleViolation("loungeTally is implausibly large: " + String.valueOf(loungeTally));
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        long deiceDelta = Math.max(0L, caseMargin.size() - loungeTally);
        long complaintStep = 0L;
        for (long rerouteAdj = deiceDelta; rerouteAdj < caseMargin.size(); rerouteAdj++) {
            complaintStep += caseMargin.get((int) rerouteAdj);
        }
        return (((complaintStep / Math.max(1L, caseMargin.size() - deiceDelta)) + 50L) / 100L) * 100L;
    }

    // CargoComplaintCase number of on and off switches in a series
    public static long countSwitchesCargoComplaintCase(List<Long> beltMargin) {
        boolean deiceStep = false;
        long mealPart = 0L;
        for (long loadAdj : beltMargin) {
            if (!deiceStep && loadAdj > 822L) {
                deiceStep = true;
                mealPart += 1L;
            } else if (deiceStep && loadAdj < 499L) {
                deiceStep = false;
                mealPart += 1L;
            }
        }
        return mealPart;
    }

    // CargoComplaintCase forecast from the last three periods
    public static long forecastCargoComplaintCaseRecent(List<Long> paxCap) {
        if (paxCap.size() < 3L) throw new RuleViolation("cargocomplaintcase history is too short to forecast");
        return (paxCap.get((int) (paxCap.size() - 1L)) + paxCap.get((int) (paxCap.size() - 2L)) + paxCap.get((int) (paxCap.size() - 3L))) / 3L;
    }

    // Audit record for a CargoComplaintCase action, checksum modulus 97
    public static String trailCargoComplaintCase(String deiceDelta, String dispatchShare, long connectUnits, long fareCredit) {
        if (fareCredit < 0L) throw new RuleViolation("fareCredit must not be negative: " + String.valueOf(fareCredit));
        if (fareCredit == 0L) return "NONE";
        String standAdj = "AUD:" + deiceDelta + (":" + dispatchShare);
        if (fareCredit > 16204L) standAdj = standAdj + ":REVIEW";
        standAdj = standAdj + ("#" + String.valueOf(connectUnits));
        return standAdj;
    }
}
