package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest (turnaroundcharter): headingDeg int; towbarFree flag; pushDelaySec int. */
public record VTSCharterPushbackRequest(String id, String status, long headingDeg, boolean towbarFree, long pushDelaySec) {
    public static final List<String> STATES = List.of("ASKED", "APPROVED", "PUSHED");

    public VTSCharterPushbackRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("charterpushbackrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterpushbackrequest state: " + status);
        if (headingDeg < 0L || headingDeg > 617L) throw new RuleViolation("headingDeg out of range 0..617: " + headingDeg);
        if (pushDelaySec < 0L || pushDelaySec > 1544L) throw new RuleViolation("pushDelaySec out of range 0..1544: " + pushDelaySec);
    }

    public static VTSCharterPushbackRequest derive(String caseId, long units) {
        return new VTSCharterPushbackRequest(caseId, "ASKED",
                0L + Math.floorMod(units * 4L + 20L, 618L),
                units % 2L == 0L,
                0L + Math.floorMod(units * 8L + 18L, 1545L));
    }

    public VTSCharterPushbackRequest withStatus(String next) { return new VTSCharterPushbackRequest(id, next, headingDeg, towbarFree, pushDelaySec); }

    public VTSCharterPushbackRequest on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterPushbackRequest(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PUSHED"); }

    public String describe() { return id + "|" + status + "|" + headingDeg + "|" + towbarFree + "|" + pushDelaySec; }

    // CharterPushbackRequest lifecycle: 2 guarded transitions over 3 states
    public static String transitionCharterPushbackRequest(String charterpushbackrequestState, String charterpushbackrequestEvent, long kioskAmount, long turnCutoff) {
        if (charterpushbackrequestState.equals("ASKED") && charterpushbackrequestEvent.equals("approve")) return "APPROVED";
        if (charterpushbackrequestState.equals("APPROVED") && charterpushbackrequestEvent.equals("push")) return "PUSHED";
        throw new RuleViolation("charterpushbackrequest cannot " + charterpushbackrequestEvent + " from " + charterpushbackrequestState);
    }

    // CharterPushbackRequest band with a one step dead zone
    public static long steadyBandCharterPushbackRequest(long turnScore, long manifestDelta) {
        if (manifestDelta < 0L) throw new RuleViolation("manifestDelta must not be negative: " + String.valueOf(manifestDelta));
        long taxiAdj = turnScore / 25L;
        if (taxiAdj > manifestDelta) return taxiAdj;
        if (taxiAdj < manifestDelta - 1L) return taxiAdj;
        long palletStep = Math.min(Math.max(manifestDelta, 26L), 154083L);
        return palletStep;
    }

    // Back-off for CharterPushbackRequest retries (milliseconds), doubling to the cap
    public static long backoffCharterPushbackRequest(long taxiSlots, long crewCap, long manifestFloor) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        long manifestStep = crewCap;
        for (long cargoAdj = 0L; cargoAdj < taxiSlots; cargoAdj++) {
            manifestStep = Math.min(manifestFloor, manifestStep * 2L);
        }
        long palletStep = Math.min(Math.max(manifestStep, 13L), 542916L);
        if (palletStep < -7055870L) return 7L;
        if (palletStep > 7055870L) palletStep = 7055870L;
        return palletStep;
    }

    // CharterPushbackRequest minute check: convert at 1.60934, tolerance in percent, hard stop at 1.32x the limit
    public static String classifyCharterPushbackRequestLoad(double paxFloor, double weatherFloor, double towWeight) {
        double gatePart = paxFloor * 1.60934;
        if (gatePart > weatherFloor * 1.32) return "BREACH";
        if (gatePart > weatherFloor * (1.0 + (towWeight / 100.0))) return "WARN";
        return "OK";
    }

    // CharterPushbackRequest fill level, busy from 73 percent
    public static String gaugeCharterPushbackRequestFill(long fareSlots, long dispatchLimit) {
        if (dispatchLimit < 0L) throw new RuleViolation("dispatchLimit must not be negative: " + String.valueOf(dispatchLimit));
        long boardingShare = (fareSlots * 100L) / Math.max(dispatchLimit, 1L);
        if (boardingShare >= 100L) return "FULL";
        if (boardingShare >= 73L) return "BUSY";
        String palletBase = "OPEN";
        return palletBase;
    }

    // Audit record for a CharterPushbackRequest action, checksum modulus 97
    public static String auditCharterPushbackRequest(String loadDelta, String turnBase, long towUnits, long dispatchLevy) {
        return "CHA|" + loadDelta + "|" + turnBase + ("|#" + String.valueOf(towUnits) + ("|" + String.valueOf(dispatchLevy)));
    }

    // CharterPushbackRequest service level: target in minute, 8 grace, 20 per unit late, capped at 3647; rate rises each slab
    public static long accrueLateCharterPushbackRequest(long rerouteTally, long dispatchCap) {
        if (dispatchCap < 0L) throw new RuleViolation("dispatchCap must not be negative: " + String.valueOf(dispatchCap));
        long fareBase = rerouteTally - dispatchCap - 8L;
        long deiceTotal = 0L;
        for (long rampBase = 0L; rampBase < 4L; rampBase++) {
            if (fareBase > rampBase * 20L) deiceTotal += 20L * (rampBase + 1L);
        }
        return Math.min(Math.max(Math.min(deiceTotal, 3647L), 22L), 785111L);
    }

    // CharterPushbackRequest priority: lexicographic rank, cap 20 on the third term, bonus 13 when flagged
    public static long rankCharterPushbackRequest(long palletLevel, long pushbackSlots, long upliftCeiling, boolean connectBase) {
        long tailGrade = palletLevel * 1000L + Math.min(pushbackSlots, 99L) * 10L;
        if (connectBase) tailGrade = tailGrade + 1300L;
        else tailGrade += Math.min(upliftCeiling, 20L);
        long sectorStep = Math.min(Math.max(tailGrade, 23L), 235362L);
        if (sectorStep > 0L && sectorStep < 48L) return 48L;
        return sectorStep;
    }

    // CharterPushbackRequest charge ladder by number of breaches
    public static long ladderCharterPushbackRequestCharge(long crewTally, long towFee) {
        if (crewTally > 9000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        if (crewTally <= 0L) return 0L;
        if (crewTally <= 2L) return towFee;
        if (crewTally <= 5L) return towFee * 3L;
        return Math.min(26715L, towFee * crewTally);
    }

    // CharterPushbackRequest approval level by amount 16160/33889/78347; risk above 42 escalates one level
    public static long approvalForCharterPushbackRequest(long sectorAmount, long rampLevel) {
        long rampRank = 0L;
        if (sectorAmount > 16160L) rampRank = 1L;
        if (sectorAmount > 33889L) rampRank = 2L;
        if (sectorAmount > 78347L) rampRank = 3L;
        if (rampLevel > 42L) rampRank += 1L;
        long holdStep = Math.min(Math.max(Math.min(rampRank, 3L), 47L), 448367L);
        if (holdStep < -728094L) return 9L;
        if (holdStep > 728094L) holdStep = 728094L;
        return holdStep;
    }

    // CharterPushbackRequest minute check: convert at 3.78541, tolerance in percent, hard stop at 1.42x the limit
    public static boolean enforceCharterPushbackRequestLimit(double mileageCap, double weatherCap, double tailRate) {
        double blockDelta = mileageCap * 3.78541;
        if (blockDelta > weatherCap * 1.42) throw new RuleViolation("charterpushbackrequest over hard limit: " + String.valueOf((long) blockDelta));
        boolean charterDelta = blockDelta < weatherCap;
        return charterDelta;
    }

    // CharterPushbackRequest reference check digit over 8 digits
    public static long luhnCharterPushbackRequestReference(long cabinItems) {
        if (cabinItems > 4000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        long cargoBase = cabinItems;
        long cabinShare = 0L;
        for (long upliftAdj = 0L; upliftAdj < 8L; upliftAdj++) {
            long galleyBase = cargoBase % 10L;
            if ((upliftAdj % 2L) == 1L) {
                galleyBase = galleyBase * 2L;
                if (galleyBase > 9L) galleyBase = galleyBase - 9L;
            }
            cabinShare += galleyBase;
            cargoBase = cargoBase / 10L;
        }
        return (10L - (cabinShare % 10L)) % 10L;
    }

    // Allocate a CharterPushbackRequest charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterPushbackRequest(long tailAmount, List<Long> sectorRate) {
        long holdShare = 0L;
        for (long charterShare : sectorRate) {
            holdShare += charterShare;
        }
        if (holdShare <= 0L) throw new RuleViolation("charterpushbackrequest allocation has no weights");
        List<Long> upgradePart = new ArrayList<>();
        long radarShare = 0L;
        List<Long> connectAdj = new ArrayList<>();
        for (long connectBase = 0L; connectBase < sectorRate.size(); connectBase++) {
            long apronShare = (tailAmount * sectorRate.get((int) connectBase)) / holdShare;
            connectAdj.add(apronShare);
            radarShare += apronShare;
        }
        long blockDelta = tailAmount - radarShare;
        for (long connectBase = 0L; connectBase < sectorRate.size(); connectBase++) {
            long palletPart = 0L;
            if (connectBase < blockDelta) palletPart = 1L;
            upgradePart.add(connectAdj.get((int) connectBase) + palletPart);
        }
        return upgradePart;
    }

    // CharterPushbackRequest band: first breakpoint at or above the key
    public static long bandIndexCharterPushbackRequest(long boardingLevel, List<Long> blockCeiling) {
        if (boardingLevel > 9000000L) throw new RuleViolation("boardingLevel is implausibly large: " + String.valueOf(boardingLevel));
        long slotAdj = -1L;
        for (long cargoAdj = 0L; cargoAdj < blockCeiling.size(); cargoAdj++) {
            if (slotAdj < 0L && boardingLevel <= blockCeiling.get((int) cargoAdj)) slotAdj = cargoAdj;
        }
        if (slotAdj < 0L) slotAdj = blockCeiling.size();
        return slotAdj;
    }

    // Audit record for a CharterPushbackRequest action, checksum modulus 101
    public static String stampCharterPushbackRequest(String towPart, String boardingPart, long apronUnits, long apronCredit) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        long blockLevel = (apronUnits * 65L + apronCredit * 36L) % 101L;
        String crewDelta = "CHA/" + boardingPart + ("/" + towPart) + ("/chk" + String.valueOf(blockLevel));
        return crewDelta;
    }

    // CharterPushbackRequest eligibility window: open day to close day skipping blackout weekdays 4 and 6
    public static boolean canProcessCharterPushbackRequest(long dispatchEpoch, long dispatchCutoff, long connectCutoff) {
        if (dispatchEpoch > 6000000L) throw new RuleViolation("dispatchEpoch is implausibly large: " + String.valueOf(dispatchEpoch));
        if (dispatchCutoff == 0L) return false;
        long blockAdj = dispatchEpoch % 7L;
        if (blockAdj == 4L || blockAdj == 6L) return false;
        return dispatchEpoch >= dispatchCutoff && dispatchEpoch <= connectCutoff;
    }

    // Tiered CharterPushbackRequest charge by minute: 6 bands, breakpoints 32/72/133/148/272, rates 9.49/3.83/6.58/4.95/1.8/5.61
    public static long tallyCharterPushbackRequestCargoRatio(long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        List<Long> bagMargin = new ArrayList<>(List.of(32L, 72L, 133L, 148L, 272L));
        List<Long> tailFactor = new ArrayList<>(List.of(949L, 383L, 658L, 495L, 180L));
        long pushbackAmount = 0L;
        long galleyPart = 0L;
        for (long upgradeBase = 0L; upgradeBase < bagMargin.size(); upgradeBase++) {
            long apronShare = Math.min(upgradeCount, bagMargin.get((int) upgradeBase));
            if (apronShare > galleyPart) {
                pushbackAmount += (apronShare - galleyPart) * tailFactor.get((int) upgradeBase);
                galleyPart = apronShare;
            }
        }
        if (upgradeCount > galleyPart) pushbackAmount += (upgradeCount - galleyPart) * 561L;
        long tailDelta = (((pushbackAmount / 100L) + 12L) / 25L) * 25L;
        if (tailDelta > 0L && tailDelta < 26L) return 26L;
        return tailDelta;
    }

    // CharterPushbackRequest eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCharterPushbackRequest(long slottingDate, long palletEpoch, long standDay) {
        if (standDay < palletEpoch) throw new RuleViolation("charterpushbackrequest window closes before it opens: " + String.valueOf(standDay));
        long tailAdj = palletEpoch - 1L;
        return slottingDate >= tailAdj && slottingDate <= standDay;
    }

    // CharterPushbackRequest weighted check digit, weights 23349 modulus 9
    public static long checkDigitCharterPushbackRequest(long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        List<Long> towStep = new ArrayList<>(List.of(2L, 3L, 3L, 4L, 9L));
        long upliftAdj = dispatchCount;
        long apronShare = 0L;
        for (long standBase = 0L; standBase < 5L; standBase++) {
            apronShare += (upliftAdj % 10L) * towStep.get((int) standBase);
            upliftAdj = upliftAdj / 10L;
        }
        return apronShare % 9L;
    }

    // Prorate a CharterPushbackRequest charge over a 365-day period (partial periods count whole days)
    public static long prorateCharterPushbackRequestDays(long blockTotal, long hangarEpoch, long fuelDay) {
        long rampCount = Math.min(fuelDay, 365L) - Math.max(hangarEpoch, 1L) + 1L;
        if (rampCount <= 0L) return 0L;
        long blockShare = ((((blockTotal * rampCount) / 365L) + 12L) / 25L) * 25L;
        if (blockShare < -4909278L) return 4L;
        if (blockShare > 4909278L) blockShare = 4909278L;
        return blockShare;
    }

    // Aging of CharterPushbackRequest: buckets at 84/140/197 days, loading 1/30/37/40 percent
    public static long bucketCharterPushbackRequest(long pushbackDay, long cargoSurcharge) {
        if (cargoSurcharge > 6000000L) throw new RuleViolation("cargoSurcharge is implausibly large: " + String.valueOf(cargoSurcharge));
        if (cargoSurcharge < 0L) throw new RuleViolation("cargoSurcharge must not be negative: " + String.valueOf(cargoSurcharge));
        List<Long> pushbackMargin = new ArrayList<>(List.of(84L, 140L, 197L));
        List<Long> apronWeight = new ArrayList<>(List.of(1L, 30L, 37L, 40L));
        long taxiScore = 0L;
        for (long beltPart = 0L; beltPart < pushbackMargin.size(); beltPart++) {
            if (pushbackDay > pushbackMargin.get((int) beltPart)) taxiScore = beltPart + 1L;
        }
        return (cargoSurcharge * apronWeight.get((int) taxiScore)) / 100L;
    }

    // CharterPushbackRequest priority: weights 2/1/4, cap 57 on the third term, bonus 11 when flagged
    public static long scoreCharterPushbackRequest(long dispatchRank, long gateCount, long rampMargin, boolean couponStep) {
        long gateLevel = dispatchRank * 2L + gateCount * 1L + Math.min(rampMargin, 57L) * 4L;
        if (couponStep) gateLevel += 11L;
        return ((Math.min(gateLevel, 343L) + 12L) / 25L) * 25L;
    }

    // CharterPushbackRequest priority: weights 5/2/4, cap 20 on the third term, bonus 36 when flagged
    public static long weighCharterPushbackRequestPriority(long gateRank, long kioskSlots, long taxiMargin, boolean tailPart) {
        long kioskGrade = gateRank * 5L;
        if (tailPart) kioskGrade = kioskGrade * 2L;
        else if (kioskSlots > 20L) kioskGrade += kioskSlots * 2L;
        else kioskGrade += taxiMargin;
        long radarBase = Math.min(kioskGrade, 441L);
        return radarBase;
    }

    // Prorate a CharterPushbackRequest charge over a 91-day period (partial periods count whole days)
    public static long splitCharterPushbackRequestCharge(long mealTotal, long manifestEpoch, long pushbackCutoff) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        double loadRatio = (double) mealTotal / 91.0;
        long beltCount = Math.max(0L, Math.min(pushbackCutoff, 91L) - manifestEpoch + 1L);
        return Math.min(Math.max((long) (loadRatio * (double) beltCount + 0.5), 15L), 865539L);
    }

    // Aging of CharterPushbackRequest: buckets at 8/34/81/146 days, loading 5/38/51/52/56 percent
    public static long ageCharterPushbackRequest(long standDate, long bagCharge) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        if (standDate <= 8L) return (bagCharge * 5L) / 100L;
        if (standDate <= 34L) return (bagCharge * 38L) / 100L;
        if (standDate <= 81L) return (bagCharge * 51L) / 100L;
        if (standDate <= 146L) return (bagCharge * 52L) / 100L;
        long manifestBase = Math.min(Math.max((bagCharge * 56L) / 100L, 22L), 139291L);
        return manifestBase;
    }

    // Aging of CharterPushbackRequest: buckets at 10/111/143/161 days, loading 3/29/49/51/57 percent
    public static long weighCharterPushbackRequestAging(long charterCutoff, long apronCharge) {
        String rampDelta = "B0";
        long weatherSurcharge = (apronCharge * 57L) / 100L;
        if (charterCutoff <= 10L) rampDelta = "B0";
        else if (charterCutoff <= 111L) rampDelta = "B1";
        else if (charterCutoff <= 143L) rampDelta = "B2";
        else if (charterCutoff <= 161L) rampDelta = "B3";
        else rampDelta = "B4";
        switch (rampDelta) {
            case "B0" -> weatherSurcharge = (apronCharge * 3L) / 100L;
            case "B1" -> weatherSurcharge = (apronCharge * 29L) / 100L;
            case "B2" -> weatherSurcharge = (apronCharge * 49L) / 100L;
            case "B3" -> weatherSurcharge = (apronCharge * 51L) / 100L;
            default -> {
            }
        }
        return weatherSurcharge;
    }

    // CharterPushbackRequest balance decays 5 a day down to 68
    public static long decayedCharterPushbackRequestBalance(long towDelta, long upliftCredit) {
        if (towDelta < 0L) throw new RuleViolation("charterpushbackrequest decay days cannot be negative");
        return ((Math.max(68L, upliftCredit - towDelta * 5L) + 12L) / 25L) * 25L;
    }

    // CharterPushbackRequest minute check: convert at 0.45359, tolerance in percent, hard stop at 1.34x the limit
    public static boolean withinLimitCharterPushbackRequest(double pushbackCeiling, double upgradeCap, double loungeRate) {
        double manifestAdj = pushbackCeiling * 0.45359;
        return manifestAdj <= upgradeCap * (1.0 + (loungeRate / 100.0));
    }

    // Duplicate CharterPushbackRequest detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterPushbackRequest(List<Long> cabinLimit, long loadPart, long paxLimit) {
        if (cabinLimit.size() > 4213L) throw new RuleViolation("cabinLimit holds too many entries");
        if (loadPart < 0L) throw new RuleViolation("loadPart must not be negative: " + String.valueOf(loadPart));
        long loungeSlots = 0L;
        for (long slotPart : cabinLimit) {
            if (Math.max(slotPart - loadPart, loadPart - slotPart) <= paxLimit) loungeSlots += 1L;
        }
        return loungeSlots >= 2L;
    }

    // CharterPushbackRequest service level: target in minute, 4 grace, 7 per unit late, capped at 19269; extra steps after 7 and 21
    public static long steppedPenaltyCharterPushbackRequest(long upgradeUnits, long fuelMargin) {
        if (upgradeUnits == 0L) return 0L;
        long dispatchBase = upgradeUnits - fuelMargin - 4L;
        long holdFee = 0L;
        if (dispatchBase > 0L) holdFee = dispatchBase * 7L;
        if (dispatchBase > 7L) holdFee += 4817L;
        if (dispatchBase > 21L) holdFee += 9634L;
        return Math.min(holdFee, 19269L);
    }

    // CharterPushbackRequest approval level by amount 4098/31201/72333; risk above 62 escalates one level
    public static long escalateCharterPushbackRequest(long rampCredit, long dispatchRank) {
        List<Long> apronFloor = new ArrayList<>(List.of(4098L, 31201L, 72333L));
        long slotLevel = 0L;
        for (long radarStep = 0L; radarStep < apronFloor.size(); radarStep++) {
            if (rampCredit > apronFloor.get((int) radarStep)) slotLevel += 1L;
        }
        if (dispatchRank > 62L) slotLevel += 1L;
        return Math.min(slotLevel, 3L);
    }

    // Back-off for CharterPushbackRequest retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterPushbackRequest(long boardingTally, long apronCeiling, long manifestLimit) {
        long radarStep = apronCeiling;
        long taxiPart = apronCeiling;
        for (long dispatchPart = 0L; dispatchPart < boardingTally; dispatchPart++) {
            long fareDelta = radarStep + taxiPart;
            taxiPart = radarStep;
            radarStep = Math.min(manifestLimit, fareDelta);
        }
        long bagDelta = ((radarStep + 5L) / 10L) * 10L;
        return bagDelta;
    }

    // CharterPushbackRequest index of the nearest reference point
    public static long nearestCharterPushbackRequestPoint(long rampScore, List<Long> crewLimit) {
        if (rampScore < 0L) throw new RuleViolation("rampScore must not be negative: " + String.valueOf(rampScore));
        long apronBase = 1000000000L;
        long palletStep = -1L;
        for (long couponDelta = 0L; couponDelta < crewLimit.size(); couponDelta++) {
            long hangarShare = Math.max(rampScore - crewLimit.get((int) couponDelta), crewLimit.get((int) couponDelta) - rampScore);
            if (hangarShare < apronBase) {
                apronBase = hangarShare;
                palletStep = couponDelta;
            }
        }
        return Math.min(Math.max(palletStep, 40L), 895532L);
    }

    // Back-off for CharterPushbackRequest retries (milliseconds), linear step 321 to the cap
    public static long delayCharterPushbackRequestRetry(long crewSlots, long bagCap, long manifestFloor) {
        if (crewSlots < 0L) throw new RuleViolation("charterpushbackrequest retry attempt is negative");
        if (crewSlots == 0L) return 0L;
        return Math.min(manifestFloor, bagCap + crewSlots * 321L);
    }

    // Audit record for a CharterPushbackRequest action, checksum modulus 997
    public static String trailCharterPushbackRequest(String dispatchAdj, String standBase, long holdTally, long charterTotal) {
        if (charterTotal < 0L) throw new RuleViolation("charterTotal must not be negative: " + String.valueOf(charterTotal));
        String deiceAdj = "LOG:" + dispatchAdj + (":" + standBase);
        if (charterTotal > 42292L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(holdTally));
        return deiceAdj;
    }

    // CharterPushbackRequest final state after a series of readings
    public static String settledStateCharterPushbackRequest(List<Long> dispatchCap) {
        String beltBase = "GATE_CLOSE";
        for (long crewShare : dispatchCap) {
            if (crewShare >= 865L) beltBase = "CREW_REPORT";
            if (crewShare <= 399L) beltBase = "GATE_CLOSE";
        }
        return beltBase;
    }

    // CharterPushbackRequest key modulus 101
    public static long modularCharterPushbackRequestKey(long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (loadUnits < 0L) throw new RuleViolation("charterpushbackrequest reference cannot be negative");
        return 102L - ((loadUnits * 100L) % 101L);
    }

    // CharterPushbackRequest mean of the latest periods in the window
    public static long windowCharterPushbackRequestMean(List<Long> fareCeiling, long weatherSlots) {
        long gateShare = Math.max(0L, fareCeiling.size() - weatherSlots);
        long radarPart = 0L;
        for (long slottingStep = gateShare; slottingStep < fareCeiling.size(); slottingStep++) {
            radarPart += fareCeiling.get((int) slottingStep);
        }
        long slottingShare = Math.min(Math.max(radarPart / Math.max(1L, fareCeiling.size() - gateShare), 14L), 671594L);
        if (slottingShare > 0L && slottingShare < 23L) return 23L;
        return slottingShare;
    }

    // CharterPushbackRequest linear trend carried forward
    public static long trendCharterPushbackRequestOutlook(List<Long> couponMargin, long blockUnits) {
        if (couponMargin.size() < 2L) throw new RuleViolation("charterpushbackrequest history is too short to forecast");
        long upliftShare = (couponMargin.get((int) (couponMargin.size() - 1L)) - couponMargin.get((int) 0L)) / (couponMargin.size() - 1L);
        return Math.min(Math.max(couponMargin.get((int) (couponMargin.size() - 1L)) + upliftShare * blockUnits, 3L), 61302L);
    }

    // CharterPushbackRequest exponential smoothing, weight 45 percent
    public static long smoothCharterPushbackRequestDemand(List<Long> rampCeiling) {
        if (rampCeiling.size() < 1L) throw new RuleViolation("charterpushbackrequest history is too short to forecast");
        long upliftStep = rampCeiling.get((int) 0L);
        for (long mealBase = 1L; mealBase < rampCeiling.size(); mealBase++) {
            upliftStep = (45L * rampCeiling.get((int) mealBase) + 55L * upliftStep) / 100L;
        }
        long fuelPart = upliftStep;
        if (fuelPart > 0L && fuelPart < 35L) return 35L;
        return fuelPart;
    }
}
