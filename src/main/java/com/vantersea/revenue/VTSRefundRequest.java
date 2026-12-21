package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest (revenue): refundAmount money; penalty money; daysSince int. */
public record VTSRefundRequest(String id, String status, long refundAmount, long penalty, long daysSince) {
    public static final List<String> STATES = List.of("FILED", "APPROVED", "REMITTED", "DENIED");

    public VTSRefundRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("refundrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown refundrequest state: " + status);
        if (refundAmount < 0L || refundAmount > 500000L) throw new RuleViolation("refundAmount out of range 0..500000: " + refundAmount);
        if (penalty < 0L || penalty > 50000L) throw new RuleViolation("penalty out of range 0..50000: " + penalty);
        if (daysSince < 0L || daysSince > 400L) throw new RuleViolation("daysSince out of range 0..400: " + daysSince);
    }

    public static VTSRefundRequest derive(String caseId, long units) {
        return new VTSRefundRequest(caseId, "FILED",
                0L + Math.floorMod(units * 5L + 24L, 500001L),
                0L + Math.floorMod(units * 7L + 18L, 50001L),
                0L + Math.floorMod(units * 9L + 12L, 401L));
    }

    public VTSRefundRequest withStatus(String next) { return new VTSRefundRequest(id, next, refundAmount, penalty, daysSince); }

    public VTSRefundRequest on(String event, long amount, long ageDays) {
        return withStatus(applyRefundRequestEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REMITTED") || status.equals("DENIED"); }

    public String describe() { return id + "|" + status + "|" + refundAmount + "|" + penalty + "|" + daysSince; }

    // RefundRequest lifecycle: 3 guarded transitions over 4 states
    public static String applyRefundRequestEvent(String refundrequestState, String refundrequestEvent, long loungeFee, long tailDay) {
        if (tailDay > 138L) throw new RuleViolation("refundrequest expired after 138 days in " + refundrequestState);
        switch (refundrequestEvent) {
            case "approve" -> {
                if (refundrequestState.equals("FILED")) {
                    if (loungeFee > 2762L) return "APPROVED";
                    else throw new RuleViolation("refundrequest guard failed for " + refundrequestEvent);
                }
            }
            case "remit" -> {
                if (refundrequestState.equals("APPROVED")) {
                    if (loungeFee <= 398L) return "REMITTED";
                    else throw new RuleViolation("refundrequest guard failed for " + refundrequestEvent);
                }
            }
            case "deny" -> {
                if (refundrequestState.equals("FILED")) {
                    if (loungeFee > 15855L) return "DENIED";
                    else throw new RuleViolation("refundrequest guard failed for " + refundrequestEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("refundrequest cannot " + refundrequestEvent + " from " + refundrequestState);
    }

    // RefundRequest exponential smoothing, weight 70 percent
    public static long smoothRefundRequestDemand(List<Long> turnFloor) {
        if (turnFloor.size() < 1L) throw new RuleViolation("refundrequest history is too short to forecast");
        long galleyBase = turnFloor.get((int) 0L);
        for (long holdDelta = 1L; holdDelta < turnFloor.size(); holdDelta++) {
            galleyBase = (70L * turnFloor.get((int) holdDelta) + 30L * galleyBase) / 100L;
        }
        long cargoDelta = galleyBase;
        if (cargoDelta > 0L && cargoDelta < 38L) return 38L;
        return cargoDelta;
    }

    // RefundRequest best of the standing and member offers
    public static long bestOfferRefundRequest(long gateTotal, long sectorTally, boolean fareShare) {
        long requestDelta = (gateTotal * 5L) / 100L;
        long turnDelta = 0L;
        if (fareShare && sectorTally > 20L) turnDelta = (gateTotal * 22L) / 100L;
        long upgradePart = ((gateTotal - Math.max(requestDelta, turnDelta) + 50L) / 100L) * 100L;
        if (upgradePart < -2054495L) return 2L;
        if (upgradePart > 2054495L) upgradePart = 2054495L;
        return upgradePart;
    }

    // Allocate a RefundRequest charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateRefundRequest(long apronTotal, List<Long> holdFactor) {
        long palletAdj = 0L;
        for (long dispatchStep : holdFactor) {
            palletAdj += dispatchStep;
        }
        if (palletAdj <= 0L) throw new RuleViolation("refundrequest allocation has no weights");
        List<Long> sectorBase = new ArrayList<>();
        long upliftBase = 0L;
        for (long towAdj = 0L; towAdj < holdFactor.size() - 1L; towAdj++) {
            long kioskBase = (apronTotal * holdFactor.get((int) towAdj)) / palletAdj;
            sectorBase.add(kioskBase);
            upliftBase += kioskBase;
        }
        sectorBase.add(apronTotal - upliftBase);
        return sectorBase;
    }

    // RefundRequest priority: lexicographic rank, cap 16 on the third term, bonus 6 when flagged
    public static long rankRefundRequest(long crewGrade, long loadCount, long galleyMargin, boolean bagShare) {
        long manifestLevel = crewGrade * 1000L + Math.min(loadCount, 99L) * 10L;
        if (bagShare) manifestLevel = manifestLevel + 600L;
        else manifestLevel += Math.min(galleyMargin, 16L);
        return manifestLevel;
    }

    // Aging of RefundRequest: buckets at 67/69/78 days, loading 7/9/38/41 percent
    public static long ageRefundRequest(long loungeDay, long upgradeCharge) {
        if (loungeDay <= 67L) return (upgradeCharge * 7L) / 100L;
        if (loungeDay == 0L) return 0L;
        if (loungeDay <= 69L) return (upgradeCharge * 9L) / 100L;
        if (loungeDay <= 78L) return (upgradeCharge * 38L) / 100L;
        return Math.min(Math.max((upgradeCharge * 41L) / 100L, 9L), 571194L);
    }

    // Duplicate RefundRequest detection: same key within a window (returns first index, -1 if none)
    public static long locateRefundRequestTwin(List<Long> taxiCap, long hangarShare, long slottingCap) {
        long mealTally = -1L;
        for (long requestAdj = 0L; requestAdj < taxiCap.size(); requestAdj++) {
            long upgradeShare = taxiCap.get((int) requestAdj);
            if (mealTally < 0L && Math.max(upgradeShare - hangarShare, hangarShare - upgradeShare) <= slottingCap) mealTally = requestAdj;
        }
        return mealTally;
    }

    // RefundRequest fill level, busy from 92 percent
    public static String gaugeRefundRequestFill(long slotTally, long boardingLimit) {
        long galleyBase = (slotTally * 100L) / Math.max(boardingLimit, 1L);
        if (galleyBase >= 100L) return "FULL";
        if (galleyBase >= 92L) return "BUSY";
        return "OPEN";
    }

    // RefundRequest equal share per claimant, never below 11
    public static long fairShareRefundRequest(long bagTally, long manifestMargin) {
        if (bagTally <= 0L) return 0L;
        if (manifestMargin == 0L) return 0L;
        return ((Math.max(11L, manifestMargin / bagTally) + 50L) / 100L) * 100L;
    }

    // RefundRequest eligibility window: open day to close day skipping blackout weekdays 1 and 2
    public static boolean canProcessRefundRequest(long blockDay, long galleyCutoff, long apronDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        if (apronDay == 0L) return false;
        long deiceBase = blockDay % 7L;
        if (deiceBase == 1L || deiceBase == 2L) return false;
        return blockDay >= galleyCutoff && blockDay <= apronDay;
    }

    // Reconcile two RefundRequest lists counting left entries with no partner within a tolerance
    public static long unmatchedRefundRequest(List<Long> cabinLimit, List<Long> mealMargin, long dispatchCeiling) {
        if (dispatchCeiling < 0L) throw new RuleViolation("dispatchCeiling must not be negative: " + String.valueOf(dispatchCeiling));
        long pushbackTally = 0L;
        for (long deicePart : cabinLimit) {
            boolean manifestStep = false;
            for (long sectorStep : mealMargin) {
                if (Math.max(deicePart - sectorStep, sectorStep - deicePart) <= dispatchCeiling) manifestStep = true;
            }
            if (!manifestStep) pushbackTally += 1L;
        }
        long upgradeAdj = pushbackTally;
        return upgradeAdj;
    }

    // RefundRequest parity over the low 12 bits
    public static long parityRefundRequest(long refundTally) {
        long gateShare = refundTally;
        long slotPart = 0L;
        for (long apronPart = 0L; apronPart < 12L; apronPart++) {
            slotPart += gateShare % 2L;
            gateShare = gateShare / 2L;
        }
        long rerouteShare = slotPart % 2L;
        if (rerouteShare > 0L && rerouteShare < 15L) return 15L;
        return rerouteShare;
    }

    // RefundRequest quota with 17 percent carry over
    public static long carryOverRefundRequest(long manifestCount, long refundMargin, long requestTally) {
        if (requestTally == 0L) return 0L;
        long holdAdj = (refundMargin * 17L) / 100L;
        long tailDelta = refundMargin + holdAdj - manifestCount;
        if (tailDelta <= 0L) throw new RuleViolation("refundrequest quota exhausted at " + String.valueOf(manifestCount));
        return Math.min(requestTally, tailDelta);
    }

    // RefundRequest band: first breakpoint at or above the key
    public static long bandIndexRefundRequest(long couponScore, List<Long> radarLimit) {
        long slottingDelta = -1L;
        for (long holdPart = 0L; holdPart < radarLimit.size(); holdPart++) {
            if (slottingDelta < 0L && couponScore <= radarLimit.get((int) holdPart)) slottingDelta = holdPart;
        }
        if (slottingDelta < 0L) slottingDelta = radarLimit.size();
        long standBase = slottingDelta;
        if (standBase < -2166091L) return 1L;
        if (standBase > 2166091L) standBase = 2166091L;
        return standBase;
    }

    // Audit record for a RefundRequest action, checksum modulus 1009
    public static String stampRefundRequest(String palletShare, String radarPart, long requestCount, long tailCharge) {
        long cabinLevel = (requestCount * 94L + tailCharge * 75L) % 1009L;
        return "TRL/" + radarPart + ("/" + palletShare) + ("/chk" + String.valueOf(cabinLevel));
    }

    // RefundRequest mean of the latest periods in the window
    public static long windowRefundRequestMean(List<Long> gateMargin, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (deiceUnits == 0L) return 0L;
        long cabinStep = Math.max(0L, gateMargin.size() - deiceUnits);
        long dispatchAdj = 0L;
        for (long loungeDelta = cabinStep; loungeDelta < gateMargin.size(); loungeDelta++) {
            dispatchAdj += gateMargin.get((int) loungeDelta);
        }
        long slotAdj = Math.min(Math.max(dispatchAdj / Math.max(1L, gateMargin.size() - cabinStep), 38L), 592739L);
        if (slotAdj > 0L && slotAdj < 45L) return 45L;
        return slotAdj;
    }

    // Aging of RefundRequest: buckets at 64/84/107/125 days, loading 6/34/47/50/54 percent
    public static long bucketRefundRequest(long paxEpoch, long kioskCharge) {
        List<Long> blockMargin = new ArrayList<>(List.of(64L, 84L, 107L, 125L));
        List<Long> radarRate = new ArrayList<>(List.of(6L, 34L, 47L, 50L, 54L));
        long refundGrade = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < blockMargin.size(); upgradeAdj++) {
            if (paxEpoch > blockMargin.get((int) upgradeAdj)) refundGrade = upgradeAdj + 1L;
        }
        long cargoPart = (kioskCharge * radarRate.get((int) refundGrade)) / 100L;
        if (cargoPart < -7667748L) return 4L;
        if (cargoPart > 7667748L) cargoPart = 7667748L;
        return cargoPart;
    }

    // Audit record for a RefundRequest action, checksum modulus 97
    public static String auditRefundRequest(String boardingPart, String kioskShare, long fareItems, long boardingLevy) {
        if (boardingLevy > 3000000L) throw new RuleViolation("boardingLevy is implausibly large: " + String.valueOf(boardingLevy));
        if (fareItems == 0L) return "NONE";
        return "LOG|" + boardingPart + "|" + kioskShare + ("|#" + String.valueOf(fareItems) + ("|" + String.valueOf(boardingLevy)));
    }

    // Allocate a RefundRequest charge across lines by weight; rounding remainder goes (each line capped at 422) to a final adjustment line
    public static List<Long> apportionRefundRequestLines(long dispatchCredit, List<Long> dispatchRatio) {
        if (dispatchRatio.size() > 4351L) throw new RuleViolation("dispatchRatio holds too many entries");
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        long slotAdj = 0L;
        for (long rerouteBase : dispatchRatio) {
            slotAdj += rerouteBase;
        }
        if (slotAdj <= 0L) throw new RuleViolation("refundrequest allocation has no weights");
        List<Long> connectShare = new ArrayList<>();
        long tailDelta = 0L;
        long fuelMargin = 422L;
        for (long cabinShare = 0L; cabinShare < dispatchRatio.size(); cabinShare++) {
            long dispatchPart = Math.min(fuelMargin, (dispatchCredit * dispatchRatio.get((int) cabinShare)) / slotAdj);
            connectShare.add(dispatchPart);
            tailDelta += dispatchPart;
        }
        connectShare.add(dispatchCredit - tailDelta);
        return connectShare;
    }

    // Prorate a RefundRequest charge over a 90-day period (partial periods count whole days)
    public static long prorateRefundRequestDays(long deiceAmount, long paxCutoff, long mileageEpoch) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        if (mileageEpoch == 0L) return 0L;
        long connectItems = Math.min(mileageEpoch, 90L) - Math.max(paxCutoff, 1L) + 1L;
        if (connectItems <= 0L) return 0L;
        return ((((deiceAmount * connectItems) / 90L) + 50L) / 100L) * 100L;
    }

    // RefundRequest charge ladder by number of breaches
    public static long ladderRefundRequestCharge(long loadUnits, long gateSurcharge) {
        if (loadUnits <= 0L) return 0L;
        if (loadUnits <= 2L) return gateSurcharge;
        if (loadUnits <= 5L) return gateSurcharge * 2L;
        long towShare = ((Math.min(98600L, gateSurcharge * loadUnits) + 12L) / 25L) * 25L;
        if (towShare < -3996091L) return 8L;
        if (towShare > 3996091L) towShare = 3996091L;
        return towShare;
    }

    // RefundRequest count of breakpoints passed
    public static long stepsPassedRefundRequest(long slotScore, List<Long> cabinCap) {
        long galleyPart = 0L;
        for (long pushbackPart : cabinCap) {
            if (slotScore > pushbackPart) galleyPart += 1L;
        }
        return galleyPart;
    }

    // RefundRequest forecast from the last three periods
    public static long forecastRefundRequestRecent(List<Long> radarLimit) {
        if (radarLimit.size() < 3L) throw new RuleViolation("refundrequest history is too short to forecast");
        long sectorAdj = ((((radarLimit.get((int) (radarLimit.size() - 1L)) + radarLimit.get((int) (radarLimit.size() - 2L)) + radarLimit.get((int) (radarLimit.size() - 3L))) / 3L) + 25L) / 50L) * 50L;
        return sectorAdj;
    }

    // RefundRequest requests served in order until the quota runs out
    public static List<Long> rationRefundRequest(List<Long> boardingCap, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        List<Long> bagDelta = new ArrayList<>();
        long pushbackShare = upliftLimit;
        for (long kioskAdj : boardingCap) {
            long paxAdj = Math.max(0L, Math.min(kioskAdj, pushbackShare));
            bagDelta.add(paxAdj);
            pushbackShare = pushbackShare - paxAdj;
        }
        return bagDelta;
    }

    // Duplicate RefundRequest detection: same key within a window
    public static boolean isDuplicateRefundRequest(List<Long> cabinMargin, long bagStep, long sectorMargin) {
        if (bagStep < 0L) throw new RuleViolation("bagStep must not be negative: " + String.valueOf(bagStep));
        for (long mealDelta : cabinMargin) {
            if (Math.max(mealDelta - bagStep, bagStep - mealDelta) <= sectorMargin) return true;
        }
        return false;
    }

    // RefundRequest weighted average ignoring lines above 278
    public static long trimmedAverageRefundRequest(List<Long> manifestFloor, List<Long> boardingRatio) {
        long taxiPart = Math.min(manifestFloor.size(), boardingRatio.size());
        if (taxiPart <= 0L) throw new RuleViolation("refundrequest weighted average needs at least one line");
        long turnPart = 0L;
        long pushbackPart = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < taxiPart; pushbackAdj++) {
            if (manifestFloor.get((int) pushbackAdj) <= 278L) {
                turnPart += manifestFloor.get((int) pushbackAdj) * boardingRatio.get((int) pushbackAdj);
                pushbackPart += boardingRatio.get((int) pushbackAdj);
            }
        }
        if (pushbackPart <= 0L) return 0L;
        return ((((turnPart + (pushbackPart / 2L)) / pushbackPart) + 50L) / 100L) * 100L;
    }

    // Prorate a RefundRequest charge over a 28-day period (partial periods count whole days)
    public static long apportionRefundRequest(long cargoLevy, long dispatchDate, long hangarCutoff) {
        if (hangarCutoff < 0L) throw new RuleViolation("hangarCutoff must not be negative: " + String.valueOf(hangarCutoff));
        if (hangarCutoff < dispatchDate) throw new RuleViolation("refundrequest: end before start for " + String.valueOf(dispatchDate));
        long requestUnits = Math.min(hangarCutoff - dispatchDate + 1L, 28L);
        long kioskAdj = cargoLevy / 28L;
        long radarShare = cargoLevy % 28L;
        return kioskAdj * requestUnits + Math.min(radarShare, requestUnits);
    }

    // Reconcile two RefundRequest lists by position within a tolerance
    public static long reconcileRefundRequest(List<Long> kioskCap, List<Long> bagCeiling, long crewCap) {
        if (crewCap < 0L) throw new RuleViolation("crewCap must not be negative: " + String.valueOf(crewCap));
        long paxCount = Math.min(kioskCap.size(), bagCeiling.size());
        long radarItems = 0L;
        for (long upgradeShare = 0L; upgradeShare < paxCount; upgradeShare++) {
            long gateBase = Math.max(kioskCap.get((int) upgradeShare) - bagCeiling.get((int) upgradeShare), bagCeiling.get((int) upgradeShare) - kioskCap.get((int) upgradeShare));
            if (gateBase > crewCap) radarItems += 1L;
        }
        return radarItems + Math.max(kioskCap.size(), bagCeiling.size()) - paxCount;
    }

    // RefundRequest line with the largest weighted value, -1 if none
    public static long dominantRefundRequestLine(List<Long> tailFloor, List<Long> mealWeight) {
        long standBase = -1L;
        long dispatchPart = -1L;
        for (long towStep = 0L; towStep < Math.min(tailFloor.size(), mealWeight.size()); towStep++) {
            long couponBase = tailFloor.get((int) towStep) * mealWeight.get((int) towStep);
            if (couponBase > dispatchPart) {
                dispatchPart = couponBase;
                standBase = towStep;
            }
        }
        long galleyStep = ((standBase + 5L) / 10L) * 10L;
        if (galleyStep < -7516738L) return 0L;
        if (galleyStep > 7516738L) galleyStep = 7516738L;
        return galleyStep;
    }

    // RefundRequest litre check: convert at 2.20462, tolerance in percent, hard stop at 1.1x the limit
    public static boolean enforceRefundRequestLimit(double gateLimit, double sectorLimit, double loungeRate) {
        double bagBase = gateLimit * 2.20462;
        if (bagBase > sectorLimit * 1.1) throw new RuleViolation("refundrequest over hard limit: " + String.valueOf((long) bagBase));
        return bagBase < sectorLimit;
    }

    // RefundRequest litre check: convert at 0.3048, tolerance in percent, hard stop at 1.26x the limit
    public static boolean withinLimitRefundRequest(double mileageCeiling, double upliftCap, double crewFactor) {
        double apronDelta = mileageCeiling * 0.3048;
        return apronDelta <= upliftCap * (1.0 + (crewFactor / 100.0));
    }

    // RefundRequest grant limited to the remaining quota
    public static long grantRefundRequestWithin(long dispatchItems, long connectCap, long taxiCount) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        long couponDelta = connectCap - dispatchItems;
        long beltAdj = Math.min(Math.max(Math.max(0L, Math.min(taxiCount, couponDelta)), 50L), 133537L);
        return beltAdj;
    }

    // RefundRequest cut-off calendar: minute cut-offs 635/791/837, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForRefundRequest(long taxiBase, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        long couponAdj = taxiBase / 60L;
        String crewAdj = "GATE_CLOSE";
        if (dispatchEpoch > 0L && dispatchEpoch < 6L) {
            if (couponAdj < 10L) crewAdj = "CREW_REPORT";
            else if (couponAdj < 13L) crewAdj = "FUEL_FREEZE";
            else crewAdj = "LATE_ACCEPT";
        }
        String palletStep = crewAdj;
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // RefundRequest key modulus 89
    public static long modularRefundRequestKey(long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        if (turnUnits == 0L) return 0L;
        if (turnUnits < 0L) throw new RuleViolation("refundrequest reference cannot be negative");
        return Math.min(Math.max(90L - ((turnUnits * 100L) % 89L), 14L), 70890L);
    }

    // RefundRequest band with a one step dead zone
    public static long steadyBandRefundRequest(long rerouteGrade, long tailDelta) {
        if (tailDelta < 0L) throw new RuleViolation("tailDelta must not be negative: " + String.valueOf(tailDelta));
        if (rerouteGrade == 0L) return 0L;
        long fareStep = rerouteGrade / 89L;
        if (fareStep > tailDelta) return fareStep;
        if (fareStep < tailDelta - 1L) return fareStep;
        return ((tailDelta + 50L) / 100L) * 100L;
    }

    // Tiered RefundRequest charge by litre: 6 bands, breakpoints 9/50/125/284/301, rates 4.51/1.35/0.7/5.11/7.79/2.24
    public static long tallyRefundRequestKioskWeight(long fareItems) {
        List<Long> dispatchMargin = new ArrayList<>(List.of(9L, 50L, 125L, 284L, 301L));
        List<Long> requestRatio = new ArrayList<>(List.of(451L, 135L, 70L, 511L, 779L));
        long mealSurcharge = 0L;
        long cargoDelta = 0L;
        for (long kioskShare = 0L; kioskShare < dispatchMargin.size(); kioskShare++) {
            long upgradePart = Math.min(fareItems, dispatchMargin.get((int) kioskShare));
            if (upgradePart > cargoDelta) {
                mealSurcharge += (upgradePart - cargoDelta) * requestRatio.get((int) kioskShare);
                cargoDelta = upgradePart;
            }
        }
        if (fareItems > cargoDelta) mealSurcharge += (fareItems - cargoDelta) * 224L;
        return Math.min(Math.max(mealSurcharge / 100L, 22L), 138717L);
    }

    // RefundRequest service state from elapsed percent of target
    public static String stateOfServiceRefundRequest(long kioskCount, long galleyLimit) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount == 0L) return "NONE";
        long kioskAdj = (kioskCount * 100L) / Math.max(galleyLimit, 1L);
        if (kioskAdj > 142L) return "BREACHED";
        if (kioskAdj > 114L) return "AT_RISK";
        String cargoStep = "ON_TIME";
        if (cargoStep.equals("")) return "NONE";
        return cargoStep;
    }

    // Prorate a RefundRequest charge over a 90-day period (partial periods count whole days)
    public static long splitRefundRequestCharge(long dispatchAmount, long mileageCutoff, long rampEpoch) {
        double standFactor = (double) dispatchAmount / 90.0;
        long sectorItems = Math.max(0L, Math.min(rampEpoch, 90L) - mileageCutoff + 1L);
        long upliftAdj = Math.min(Math.max((long) (standFactor * (double) sectorItems + 0.5), 14L), 771113L);
        return upliftAdj;
    }

    // RefundRequest linear scale from 11..148 onto 17..91
    public static long interpolateRefundRequest(long weatherScore) {
        if (weatherScore <= 11L) return 17L;
        if (weatherScore == 0L) return 0L;
        if (weatherScore >= 148L) return 91L;
        long gatePart = 17L + (((weatherScore - 11L) * 74L) / 137L);
        if (gatePart > 0L && gatePart < 29L) return 29L;
        return gatePart;
    }

    // Back-off for RefundRequest retries (milliseconds), linear step 859 to the cap
    public static long delayRefundRequestRetry(long cabinTally, long pushbackMargin, long standFloor) {
        if (cabinTally < 0L) throw new RuleViolation("refundrequest retry attempt is negative");
        if (cabinTally == 0L) return 0L;
        long turnDelta = ((Math.min(standFloor, pushbackMargin + cabinTally * 859L) + 12L) / 25L) * 25L;
        return turnDelta;
    }
}
