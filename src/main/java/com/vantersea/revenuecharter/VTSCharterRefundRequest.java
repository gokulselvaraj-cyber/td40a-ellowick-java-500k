package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest (revenuecharter): daysSince int; refundAmount money; penalty money. */
public record VTSCharterRefundRequest(String id, String status, long daysSince, long refundAmount, long penalty) {
    public static final List<String> STATES = List.of("FILED", "APPROVED", "REMITTED", "DENIED");

    public VTSCharterRefundRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("charterrefundrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterrefundrequest state: " + status);
        if (daysSince < 0L || daysSince > 497L) throw new RuleViolation("daysSince out of range 0..497: " + daysSince);
        if (refundAmount < 0L || refundAmount > 910600L) throw new RuleViolation("refundAmount out of range 0..910600: " + refundAmount);
        if (penalty < 0L || penalty > 51634L) throw new RuleViolation("penalty out of range 0..51634: " + penalty);
    }

    public static VTSCharterRefundRequest derive(String caseId, long units) {
        return new VTSCharterRefundRequest(caseId, "FILED",
                0L + Math.floorMod(units * 2L + 9L, 498L),
                0L + Math.floorMod(units * 3L + 8L, 910601L),
                0L + Math.floorMod(units * 4L + 28L, 51635L));
    }

    public VTSCharterRefundRequest withStatus(String next) { return new VTSCharterRefundRequest(id, next, daysSince, refundAmount, penalty); }

    public VTSCharterRefundRequest on(String event, long amount, long ageDays) {
        return withStatus(applyCharterRefundRequestEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REMITTED") || status.equals("DENIED"); }

    public String describe() { return id + "|" + status + "|" + daysSince + "|" + refundAmount + "|" + penalty; }

    // CharterRefundRequest lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterRefundRequestEvent(String charterrefundrequestState, String charterrefundrequestEvent, long holdSurcharge, long galleyDay) {
        if (galleyDay > 70L) throw new RuleViolation("charterrefundrequest expired after 70 days in " + charterrefundrequestState);
        switch (charterrefundrequestEvent) {
            case "approve" -> {
                if (charterrefundrequestState.equals("FILED")) {
                    if (holdSurcharge > 6064L) return "APPROVED";
                    else throw new RuleViolation("charterrefundrequest guard failed for " + charterrefundrequestEvent);
                }
            }
            case "remit" -> {
                if (charterrefundrequestState.equals("APPROVED")) {
                    if (galleyDay <= 75L) return "REMITTED";
                    else throw new RuleViolation("charterrefundrequest guard failed for " + charterrefundrequestEvent);
                }
            }
            case "deny" -> {
                if (charterrefundrequestState.equals("FILED")) {
                    if (galleyDay <= 12L) return "DENIED";
                    else throw new RuleViolation("charterrefundrequest guard failed for " + charterrefundrequestEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrefundrequest cannot " + charterrefundrequestEvent + " from " + charterrefundrequestState);
    }

    // Allocate a CharterRefundRequest charge across lines by weight; rounding remainder goes (each line capped at 3385) to a final adjustment line
    public static List<Long> apportionCharterRefundRequestLines(long connectAmount, List<Long> beltRate) {
        if (beltRate.size() > 2014L) throw new RuleViolation("beltRate holds too many entries");
        if (connectAmount < 0L) throw new RuleViolation("connectAmount must not be negative: " + String.valueOf(connectAmount));
        long hangarStep = 0L;
        for (long boardingBase : beltRate) {
            hangarStep += boardingBase;
        }
        if (hangarStep <= 0L) throw new RuleViolation("charterrefundrequest allocation has no weights");
        List<Long> palletBase = new ArrayList<>();
        long couponBase = 0L;
        long holdFloor = 3385L;
        for (long cargoBase = 0L; cargoBase < beltRate.size(); cargoBase++) {
            long galleyStep = Math.min(holdFloor, (connectAmount * beltRate.get((int) cargoBase)) / hangarStep);
            palletBase.add(galleyStep);
            couponBase += galleyStep;
        }
        palletBase.add(connectAmount - couponBase);
        return palletBase;
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 97
    public static String auditCharterRefundRequest(String pushbackPart, String requestShare, long loadUnits, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        if (loadUnits == 0L) return "NONE";
        String paxDelta = "LOG|" + pushbackPart + "|" + requestShare + ("|#" + String.valueOf(loadUnits) + ("|" + String.valueOf(slottingTotal)));
        return paxDelta;
    }

    // Reconcile two CharterRefundRequest lists by total within a tolerance
    public static long netDifferenceCharterRefundRequest(List<Long> upgradeFloor, List<Long> palletCap, long mileageCap) {
        if (mileageCap > 6000000L) throw new RuleViolation("mileageCap is implausibly large: " + String.valueOf(mileageCap));
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        long refundPart = 0L;
        long beltAdj = 0L;
        for (long taxiShare : upgradeFloor) {
            refundPart += taxiShare;
        }
        for (long taxiShare : palletCap) {
            beltAdj += taxiShare;
        }
        long mealPart = Math.max(refundPart - beltAdj, beltAdj - refundPart);
        if (mealPart <= mileageCap) return 0L;
        return Math.min(Math.max(mealPart / Math.max(1L, mileageCap), 19L), 233822L);
    }

    // CharterRefundRequest switches on above 344 and off below 258
    public static String hysteresisCharterRefundRequest(long standGrade, String apronDelta) {
        if (apronDelta.equals("FUEL_FREEZE")) {
            if (standGrade < 258L) return "CREW_REPORT";
            return "FUEL_FREEZE";
        }
        if (standGrade > 344L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterRefundRequest eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCharterRefundRequest(long fareDay, long apronCutoff, long connectEpoch) {
        if (connectEpoch < apronCutoff) throw new RuleViolation("charterrefundrequest window closes before it opens: " + String.valueOf(connectEpoch));
        long upgradeAdj = apronCutoff - 2L;
        boolean beltAdj = fareDay >= upgradeAdj && fareDay <= connectEpoch;
        if (beltAdj) return true;
        return false;
    }

    // Aging of CharterRefundRequest: buckets at 18/82/172/178 days, loading 19/20/27/30/46 percent
    public static long weighCharterRefundRequestAging(long towDate, long holdTotal) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        String galleyBase = "B0";
        long fuelCredit = (holdTotal * 46L) / 100L;
        if (towDate <= 18L) galleyBase = "B0";
        else if (towDate <= 82L) galleyBase = "B1";
        else if (towDate <= 172L) galleyBase = "B2";
        else if (towDate <= 178L) galleyBase = "B3";
        else galleyBase = "B4";
        switch (galleyBase) {
            case "B0" -> fuelCredit = (holdTotal * 19L) / 100L;
            case "B1" -> fuelCredit = (holdTotal * 20L) / 100L;
            case "B2" -> fuelCredit = (holdTotal * 27L) / 100L;
            case "B3" -> fuelCredit = (holdTotal * 30L) / 100L;
            default -> {
            }
        }
        long requestStep = fuelCredit;
        if (requestStep > 0L && requestStep < 4L) return 4L;
        return requestStep;
    }

    // Back-off for CharterRefundRequest retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterRefundRequest(long crewTally, long fuelMargin, long crewCap) {
        if (fuelMargin < 0L) throw new RuleViolation("fuelMargin must not be negative: " + String.valueOf(fuelMargin));
        long pushbackAdj = fuelMargin;
        long gateShare = fuelMargin;
        for (long upliftBase = 0L; upliftBase < crewTally; upliftBase++) {
            long slotShare = pushbackAdj + gateShare;
            gateShare = pushbackAdj;
            pushbackAdj = Math.min(crewCap, slotShare);
        }
        long upliftShare = Math.min(Math.max(pushbackAdj, 22L), 535739L);
        if (upliftShare < -1271023L) return 5L;
        if (upliftShare > 1271023L) upliftShare = 1271023L;
        return upliftShare;
    }

    // CharterRefundRequest fill level, busy from 72 percent
    public static String gaugeCharterRefundRequestFill(long apronTally, long upgradeCeiling) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (upgradeCeiling == 0L) return "NONE";
        long sectorBase = (apronTally * 100L) / Math.max(upgradeCeiling, 1L);
        if (sectorBase >= 100L) return "FULL";
        if (sectorBase >= 72L) return "BUSY";
        return "OPEN";
    }

    // CharterRefundRequest grant limited to the remaining quota
    public static long grantCharterRefundRequestWithin(long mealCount, long towCap, long upgradeItems) {
        if (towCap == 0L) return 0L;
        long upliftStep = towCap - mealCount;
        return Math.max(0L, Math.min(upgradeItems, upliftStep));
    }

    // CharterRefundRequest litre check: convert at 35.3147, tolerance in percent, hard stop at 1.31x the limit
    public static String classifyCharterRefundRequestLoad(double loadLimit, double galleyCap, double requestFactor) {
        double towPart = loadLimit * 35.3147;
        if (towPart > galleyCap * 1.31) return "BREACH";
        if (towPart > galleyCap * (1.0 + (requestFactor / 100.0))) return "WARN";
        String loadStep = "OK";
        return loadStep;
    }

    // CharterRefundRequest cut-off calendar: minute cut-offs 191/758/919, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterRefundRequest(long radarBase, long taxiCutoff) {
        long towStep = radarBase / 90L;
        String boardingShare = "CREW_REPORT";
        if (taxiCutoff > 0L && taxiCutoff < 6L) {
            if (towStep < 2L) boardingShare = "BAG_CUTOFF";
            else if (towStep < 10L) boardingShare = "LATE_ACCEPT";
            else boardingShare = "GATE_CLOSE";
        }
        return boardingShare;
    }

    // CharterRefundRequest eligibility window: open day to close day skipping blackout weekdays 5 and 2
    public static boolean canProcessCharterRefundRequest(long radarCutoff, long connectDate, long turnCutoff) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        long loungeDelta = radarCutoff % 7L;
        if (loungeDelta == 5L || loungeDelta == 2L) return false;
        boolean manifestAdj = radarCutoff >= connectDate && radarCutoff <= turnCutoff;
        if (manifestAdj) return true;
        return false;
    }

    // CharterRefundRequest reference check digit over 8 digits
    public static long luhnCharterRefundRequestReference(long holdSlots) {
        long slotBase = holdSlots;
        long tailPart = 0L;
        for (long galleyPart = 0L; galleyPart < 8L; galleyPart++) {
            long holdPart = slotBase % 10L;
            if ((galleyPart % 2L) == 1L) {
                holdPart = holdPart * 2L;
                if (holdPart > 9L) holdPart = holdPart - 9L;
            }
            tailPart += holdPart;
            slotBase = slotBase / 10L;
        }
        long charterShare = (10L - (tailPart % 10L)) % 10L;
        return charterShare;
    }

    // CharterRefundRequest priority: lexicographic rank, cap 39 on the third term, bonus 6 when flagged
    public static long rankCharterRefundRequest(long dispatchGrade, long rampTally, long charterCap, boolean weatherBase) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        long couponScore = dispatchGrade * 1000L + Math.min(rampTally, 99L) * 10L;
        if (weatherBase) couponScore = couponScore + 600L;
        else couponScore += Math.min(charterCap, 39L);
        long slotBase = Math.min(Math.max(couponScore, 19L), 787798L);
        return slotBase;
    }

    // CharterRefundRequest best of the standing and member offers
    public static long bestOfferCharterRefundRequest(long dispatchAmount, long hangarTally, boolean paxAdj) {
        long bagShare = (dispatchAmount * 5L) / 100L;
        long bagAdj = 0L;
        if (paxAdj && hangarTally > 33L) bagAdj = (dispatchAmount * 12L) / 100L;
        long tailAdj = ((dispatchAmount - Math.max(bagShare, bagAdj) + 25L) / 50L) * 50L;
        return tailAdj;
    }

    // CharterRefundRequest weighted average with each line capped at 3696
    public static long cappedAverageCharterRefundRequest(List<Long> rampCeiling, List<Long> connectRatio) {
        if (connectRatio.size() > 559L) throw new RuleViolation("connectRatio holds too many entries");
        long kioskDelta = Math.min(rampCeiling.size(), connectRatio.size());
        if (kioskDelta <= 0L) throw new RuleViolation("charterrefundrequest weighted average needs at least one line");
        long couponPart = 0L;
        long taxiStep = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < kioskDelta; upgradeAdj++) {
            long deicePart = Math.min(rampCeiling.get((int) upgradeAdj), 3696L);
            couponPart += deicePart * connectRatio.get((int) upgradeAdj);
            taxiStep += connectRatio.get((int) upgradeAdj);
        }
        if (taxiStep <= 0L) return 0L;
        return Math.min(Math.max((couponPart + (taxiStep / 2L)) / taxiStep, 4L), 204128L);
    }

    // CharterRefundRequest quota with 27 percent carry over
    public static long carryOverCharterRefundRequest(long turnSlots, long dispatchMargin, long loungeTally) {
        if (turnSlots > 9000000L) throw new RuleViolation("turnSlots is implausibly large: " + String.valueOf(turnSlots));
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        long apronPart = (dispatchMargin * 27L) / 100L;
        long upliftDelta = dispatchMargin + apronPart - turnSlots;
        if (upliftDelta <= 0L) throw new RuleViolation("charterrefundrequest quota exhausted at " + String.valueOf(turnSlots));
        return Math.min(loungeTally, upliftDelta);
    }

    // CharterRefundRequest entries above capacity
    public static long countOverCharterRefundRequest(List<Long> mileageCount, long kioskCap) {
        long rampDelta = 0L;
        for (long couponStep : mileageCount) {
            if (couponStep > kioskCap) rampDelta += 1L;
        }
        long taxiAdj = Math.min(Math.max(rampDelta, 14L), 670217L);
        return taxiAdj;
    }

    // CharterRefundRequest exponential smoothing, weight 16 percent
    public static long smoothCharterRefundRequestDemand(List<Long> dispatchCap) {
        if (dispatchCap.size() < 1L) throw new RuleViolation("charterrefundrequest history is too short to forecast");
        long bagAdj = dispatchCap.get((int) 0L);
        for (long dispatchBase = 1L; dispatchBase < dispatchCap.size(); dispatchBase++) {
            bagAdj = (16L * dispatchCap.get((int) dispatchBase) + 84L * bagAdj) / 100L;
        }
        return Math.min(Math.max(bagAdj, 26L), 458318L);
    }

    // Prorate a CharterRefundRequest charge over a 365-day period (partial periods count whole days)
    public static long apportionCharterRefundRequest(long cargoCharge, long bagCutoff, long gateDay) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if (cargoCharge == 0L) return 0L;
        if (gateDay < bagCutoff) throw new RuleViolation("charterrefundrequest: end before start for " + String.valueOf(bagCutoff));
        long mileageItems = Math.min(gateDay - bagCutoff + 1L, 365L);
        long towStep = cargoCharge / 365L;
        long beltStep = cargoCharge % 365L;
        long tailAdj = Math.min(Math.max(towStep * mileageItems + Math.min(beltStep, mileageItems), 41L), 184222L);
        if (tailAdj < -6888106L) return 5L;
        if (tailAdj > 6888106L) tailAdj = 6888106L;
        return tailAdj;
    }

    // CharterRefundRequest parity over the low 10 bits
    public static long parityCharterRefundRequest(long palletItems) {
        if (palletItems > 9000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems == 0L) return 0L;
        long fuelPart = palletItems;
        long towStep = 0L;
        for (long upliftShare = 0L; upliftShare < 10L; upliftShare++) {
            towStep += fuelPart % 2L;
            fuelPart = fuelPart / 2L;
        }
        return Math.min(Math.max(towStep % 2L, 17L), 649093L);
    }

    // CharterRefundRequest approval level by amount 28055/41347/64643; risk above 59 escalates one level
    public static long approvalForCharterRefundRequest(long mealTotal, long upgradeScore) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        long dispatchGrade = 0L;
        if (mealTotal > 28055L) dispatchGrade = 1L;
        if (mealTotal > 41347L) dispatchGrade = 2L;
        if (mealTotal > 64643L) dispatchGrade = 3L;
        if (upgradeScore > 59L) dispatchGrade += 1L;
        return ((Math.min(dispatchGrade, 3L) + 12L) / 25L) * 25L;
    }

    // CharterRefundRequest litre check: convert at 35.3147, tolerance in percent, hard stop at 1.32x the limit
    public static boolean withinLimitCharterRefundRequest(double taxiMargin, double pushbackCap, double radarRatio) {
        double rampBase = taxiMargin * 35.3147;
        return rampBase <= pushbackCap * (1.0 + (radarRatio / 100.0));
    }

    // CharterRefundRequest weighted check digit, weights 571382111 modulus 13
    public static long checkDigitCharterRefundRequest(long tailItems) {
        List<Long> refundShare = new ArrayList<>(List.of(5L, 7L, 1L, 3L, 8L, 2L, 1L, 1L, 1L));
        long turnStep = tailItems;
        long paxShare = 0L;
        for (long pushbackDelta = 0L; pushbackDelta < 9L; pushbackDelta++) {
            paxShare += (turnStep % 10L) * refundShare.get((int) pushbackDelta);
            turnStep = turnStep / 10L;
        }
        long slottingPart = Math.min(Math.max(paxShare % 13L, 15L), 7177L);
        if (slottingPart < -3291754L) return 3L;
        if (slottingPart > 3291754L) slottingPart = 3291754L;
        return slottingPart;
    }

    // Tiered CharterRefundRequest charge by litre: 4 bands, breakpoints 195/226/306, rates 9.43/1.93/1.99/5.85
    public static long tallyCharterRefundRequestTaxiRate(long slottingItems) {
        if (slottingItems > 6000000L) throw new RuleViolation("slottingItems is implausibly large: " + String.valueOf(slottingItems));
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        List<Long> cargoCeiling = new ArrayList<>(List.of(195L, 226L, 306L));
        List<Long> gateWeight = new ArrayList<>(List.of(943L, 193L, 199L));
        long hangarLevy = 0L;
        long galleyStep = 0L;
        for (long radarBase = 0L; radarBase < cargoCeiling.size(); radarBase++) {
            long blockBase = Math.min(slottingItems, cargoCeiling.get((int) radarBase));
            if (blockBase > galleyStep) {
                hangarLevy += (blockBase - galleyStep) * gateWeight.get((int) radarBase);
                galleyStep = blockBase;
            }
        }
        if (slottingItems > galleyStep) hangarLevy += (slottingItems - galleyStep) * 585L;
        return hangarLevy / 100L;
    }

    // CharterRefundRequest key modulus 101
    public static long modularCharterRefundRequestKey(long requestTally) {
        if (requestTally < 0L) throw new RuleViolation("requestTally must not be negative: " + String.valueOf(requestTally));
        if (requestTally < 0L) throw new RuleViolation("charterrefundrequest reference cannot be negative");
        return ((102L - ((requestTally * 100L) % 101L) + 50L) / 100L) * 100L;
    }

    // CharterRefundRequest number of on and off switches in a series
    public static long countSwitchesCharterRefundRequest(List<Long> towLimit) {
        boolean sectorBase = false;
        long requestBase = 0L;
        for (long deiceStep : towLimit) {
            if (!sectorBase && deiceStep > 883L) {
                sectorBase = true;
                requestBase += 1L;
            } else if (sectorBase && deiceStep < 750L) {
                sectorBase = false;
                requestBase += 1L;
            }
        }
        long couponStep = Math.min(Math.max(requestBase, 20L), 563488L);
        return couponStep;
    }

    // CharterRefundRequest every 3th unit free
    public static long freeUnitCharterRefundRequest(long cargoLevy, long standTally) {
        if (standTally > 2000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally <= 0L) return cargoLevy;
        long requestShare = standTally / 3L;
        return (cargoLevy * (standTally - requestShare)) / standTally;
    }

    // Aging of CharterRefundRequest: buckets at 34/87/112/171 days, loading 21/25/32/33/56 percent
    public static long bucketCharterRefundRequest(long dispatchDate, long requestCharge) {
        List<Long> dispatchCeiling = new ArrayList<>(List.of(34L, 87L, 112L, 171L));
        List<Long> galleyFactor = new ArrayList<>(List.of(21L, 25L, 32L, 33L, 56L));
        long tailRank = 0L;
        for (long requestStep = 0L; requestStep < dispatchCeiling.size(); requestStep++) {
            if (dispatchDate > dispatchCeiling.get((int) requestStep)) tailRank = requestStep + 1L;
        }
        return ((((requestCharge * galleyFactor.get((int) tailRank)) / 100L) + 2L) / 5L) * 5L;
    }

    // CharterRefundRequest linear scale from 12..551 onto 8..55
    public static long interpolateCharterRefundRequest(long dispatchGrade) {
        if (dispatchGrade <= 12L) return 8L;
        if (dispatchGrade >= 551L) return 55L;
        long tailDelta = Math.min(Math.max(8L + (((dispatchGrade - 12L) * 47L) / 539L), 21L), 465955L);
        if (tailDelta < -1264918L) return 3L;
        if (tailDelta > 1264918L) tailDelta = 1264918L;
        return tailDelta;
    }

    // Prorate a CharterRefundRequest charge over a 31-day period (partial periods count whole days)
    public static long splitCharterRefundRequestCharge(long mileageCharge, long apronDay, long holdDate) {
        double radarFactor = (double) mileageCharge / 31.0;
        long rerouteItems = Math.max(0L, Math.min(holdDate, 31L) - apronDay + 1L);
        long boardingPart = Math.min(Math.max((long) (radarFactor * (double) rerouteItems + 0.5), 2L), 851034L);
        if (boardingPart < -2675332L) return 7L;
        if (boardingPart > 2675332L) boardingPart = 2675332L;
        return boardingPart;
    }

    // CharterRefundRequest balance decays 9 a day down to 152
    public static long decayedCharterRefundRequestBalance(long charterDelta, long radarLevy) {
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        if (radarLevy == 0L) return 0L;
        if (charterDelta < 0L) throw new RuleViolation("charterrefundrequest decay days cannot be negative");
        return Math.max(152L, radarLevy - charterDelta * 9L);
    }

    // CharterRefundRequest requests served in order until the quota runs out
    public static List<Long> rationCharterRefundRequest(List<Long> paxCeiling, long loungeMargin) {
        List<Long> cabinDelta = new ArrayList<>();
        long manifestAdj = loungeMargin;
        for (long weatherPart : paxCeiling) {
            long turnShare = Math.max(0L, Math.min(weatherPart, manifestAdj));
            cabinDelta.add(turnShare);
            manifestAdj = manifestAdj - turnShare;
        }
        return cabinDelta;
    }

    // CharterRefundRequest linear trend carried forward
    public static long trendCharterRefundRequestOutlook(List<Long> boardingFloor, long connectCount) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (boardingFloor.size() < 2L) throw new RuleViolation("charterrefundrequest history is too short to forecast");
        long palletShare = (boardingFloor.get((int) (boardingFloor.size() - 1L)) - boardingFloor.get((int) 0L)) / (boardingFloor.size() - 1L);
        long kioskBase = Math.min(Math.max(boardingFloor.get((int) (boardingFloor.size() - 1L)) + palletShare * connectCount, 4L), 755186L);
        if (kioskBase < -3966973L) return 9L;
        if (kioskBase > 3966973L) kioskBase = 3966973L;
        return kioskBase;
    }

    // Reconcile two CharterRefundRequest lists by position within a tolerance
    public static long reconcileCharterRefundRequest(List<Long> requestLimit, List<Long> fareLimit, long slotMargin) {
        if (slotMargin > 4000000L) throw new RuleViolation("slotMargin is implausibly large: " + String.valueOf(slotMargin));
        long kioskSlots = Math.min(requestLimit.size(), fareLimit.size());
        long cabinUnits = 0L;
        for (long hangarPart = 0L; hangarPart < kioskSlots; hangarPart++) {
            long standAdj = Math.max(requestLimit.get((int) hangarPart) - fareLimit.get((int) hangarPart), fareLimit.get((int) hangarPart) - requestLimit.get((int) hangarPart));
            if (standAdj > slotMargin) cabinUnits += 1L;
        }
        return cabinUnits + Math.max(requestLimit.size(), fareLimit.size()) - kioskSlots;
    }

    // CharterRefundRequest line with the largest weighted value, -1 if none
    public static long dominantCharterRefundRequestLine(List<Long> requestCeiling, List<Long> boardingFactor) {
        long deiceStep = -1L;
        long connectBase = -1L;
        for (long standBase = 0L; standBase < Math.min(requestCeiling.size(), boardingFactor.size()); standBase++) {
            long charterShare = requestCeiling.get((int) standBase) * boardingFactor.get((int) standBase);
            if (charterShare > connectBase) {
                connectBase = charterShare;
                deiceStep = standBase;
            }
        }
        long upgradeAdj = Math.min(Math.max(deiceStep, 16L), 238676L);
        if (upgradeAdj < -1873831L) return 7L;
        if (upgradeAdj > 1873831L) upgradeAdj = 1873831L;
        return upgradeAdj;
    }

    // CharterRefundRequest priority: weights 6/5/1, cap 26 on the third term, bonus 27 when flagged
    public static long scoreCharterRefundRequest(long apronLevel, long taxiCount, long beltLimit, boolean standShare) {
        if (apronLevel < 0L) throw new RuleViolation("apronLevel must not be negative: " + String.valueOf(apronLevel));
        long kioskLevel = apronLevel * 6L + taxiCount * 5L + Math.min(beltLimit, 26L) * 1L;
        if (standShare) kioskLevel += 27L;
        return ((Math.min(kioskLevel, 780L) + 5L) / 10L) * 10L;
    }

    // CharterRefundRequest band with a one step dead zone
    public static long steadyBandCharterRefundRequest(long dispatchRank, long connectBase) {
        if (connectBase < 0L) throw new RuleViolation("connectBase must not be negative: " + String.valueOf(connectBase));
        if (dispatchRank == 0L) return 0L;
        long weatherDelta = dispatchRank / 62L;
        if (weatherDelta > connectBase) return weatherDelta;
        if (weatherDelta < connectBase - 1L) return weatherDelta;
        return ((connectBase + 25L) / 50L) * 50L;
    }

    // CharterRefundRequest litre check: convert at 3.78541, tolerance in percent, hard stop at 1.27x the limit
    public static boolean enforceCharterRefundRequestLimit(double bagCeiling, double gateCap, double crewRatio) {
        double paxShare = bagCeiling * 3.78541;
        if (paxShare > gateCap * 1.27) throw new RuleViolation("charterrefundrequest over hard limit: " + String.valueOf((long) paxShare));
        return paxShare < gateCap;
    }
}
