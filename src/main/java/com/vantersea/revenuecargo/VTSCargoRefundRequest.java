package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest (revenuecargo): refundAmount money; penalty money. */
public record VTSCargoRefundRequest(String id, String status, long refundAmount, long penalty) {
    public static final List<String> STATES = List.of("FILED", "APPROVED", "REMITTED", "DENIED");

    public VTSCargoRefundRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("cargorefundrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargorefundrequest state: " + status);
        if (refundAmount < 0L || refundAmount > 592191L) throw new RuleViolation("refundAmount out of range 0..592191: " + refundAmount);
        if (penalty < 0L || penalty > 81178L) throw new RuleViolation("penalty out of range 0..81178: " + penalty);
    }

    public static VTSCargoRefundRequest derive(String caseId, long units) {
        return new VTSCargoRefundRequest(caseId, "FILED",
                0L + Math.floorMod(units * 2L + 11L, 592192L),
                0L + Math.floorMod(units * 2L + 1L, 81179L));
    }

    public VTSCargoRefundRequest withStatus(String next) { return new VTSCargoRefundRequest(id, next, refundAmount, penalty); }

    public VTSCargoRefundRequest on(String event, long amount, long ageDays) {
        return withStatus(applyCargoRefundRequestEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("REMITTED") || status.equals("DENIED"); }

    public String describe() { return id + "|" + status + "|" + refundAmount + "|" + penalty; }

    // CargoRefundRequest lifecycle: 3 guarded transitions over 4 states
    public static String applyCargoRefundRequestEvent(String cargorefundrequestState, String cargorefundrequestEvent, long tailSurcharge, long mealEpoch) {
        if (mealEpoch > 347L) throw new RuleViolation("cargorefundrequest expired after 347 days in " + cargorefundrequestState);
        switch (cargorefundrequestEvent) {
            case "approve" -> {
                if (cargorefundrequestState.equals("FILED")) {
                    if (tailSurcharge > 13229L) return "APPROVED";
                    else throw new RuleViolation("cargorefundrequest guard failed for " + cargorefundrequestEvent);
                }
            }
            case "remit" -> {
                if (cargorefundrequestState.equals("APPROVED")) return "REMITTED";
            }
            case "deny" -> {
                if (cargorefundrequestState.equals("FILED")) {
                    if (tailSurcharge <= 2815L) return "DENIED";
                    else throw new RuleViolation("cargorefundrequest guard failed for " + cargorefundrequestEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorefundrequest cannot " + cargorefundrequestEvent + " from " + cargorefundrequestState);
    }

    // CargoRefundRequest overflow cost at 16 per litre
    public static long overflowCostCargoRefundRequest(long apronTally, long sectorLimit) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long beltAdj = Math.max(0L, apronTally - sectorLimit);
        return beltAdj * 16L;
    }

    // CargoRefundRequest loading from penalty points, limit 44
    public static long pointsLoadingCargoRefundRequest(long manifestUnits, long beltCredit) {
        if (beltCredit == 0L) return 0L;
        long upgradeAdj = Math.min(44L, manifestUnits * 13L);
        if (upgradeAdj >= 44L) return beltCredit * 2L;
        long holdPart = (beltCredit * (100L + upgradeAdj)) / 100L;
        if (holdPart > 0L && holdPart < 39L) return 39L;
        return holdPart;
    }

    // CargoRefundRequest litre check: convert at 0.264172, tolerance in percent, hard stop at 1.48x the limit
    public static String classifyCargoRefundRequestLoad(double tailCeiling, double mileageLimit, double requestFactor) {
        double manifestAdj = tailCeiling * 0.264172;
        if (manifestAdj > mileageLimit * 1.48) return "BREACH";
        if (manifestAdj > mileageLimit * (1.0 + (requestFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoRefundRequest service level: target in litre, 8 grace, 9 per unit late, capped at 1777; extra steps after 9 and 27
    public static long steppedPenaltyCargoRefundRequest(long dispatchUnits, long paxFloor) {
        if (paxFloor < 0L) throw new RuleViolation("paxFloor must not be negative: " + String.valueOf(paxFloor));
        long holdBase = dispatchUnits - paxFloor - 8L;
        long upgradeFee = 0L;
        if (holdBase > 0L) upgradeFee = holdBase * 9L;
        if (holdBase > 9L) upgradeFee += 444L;
        if (holdBase > 27L) upgradeFee += 888L;
        long taxiAdj = Math.min(Math.max(Math.min(upgradeFee, 1777L), 36L), 395644L);
        if (taxiAdj < -5976865L) return 7L;
        if (taxiAdj > 5976865L) taxiAdj = 5976865L;
        return taxiAdj;
    }

    // CargoRefundRequest parity over the low 14 bits
    public static long parityCargoRefundRequest(long slotUnits) {
        long standAdj = slotUnits;
        long kioskPart = 0L;
        for (long refundPart = 0L; refundPart < 14L; refundPart++) {
            kioskPart += standAdj % 2L;
            standAdj = standAdj / 2L;
        }
        long hangarAdj = kioskPart % 2L;
        return hangarAdj;
    }

    // CargoRefundRequest cut-off calendar: minute cut-offs 857/1241/1277, weekend hold on days 0 and 6
    public static String windowForCargoRefundRequest(long palletStep, long cargoEpoch) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (cargoEpoch == 0L) return "NONE";
        if (cargoEpoch == 0L || cargoEpoch == 6L) return "LATE_ACCEPT";
        if (palletStep < 857L) return "FUEL_FREEZE";
        if (palletStep < 1241L) return "GATE_CLOSE";
        if (palletStep < 1277L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoRefundRequest forecast from the last three periods
    public static long forecastCargoRefundRequestRecent(List<Long> rampFloor) {
        if (rampFloor.size() < 3L) throw new RuleViolation("cargorefundrequest history is too short to forecast");
        long deiceBase = Math.min(Math.max((rampFloor.get((int) (rampFloor.size() - 1L)) + rampFloor.get((int) (rampFloor.size() - 2L)) + rampFloor.get((int) (rampFloor.size() - 3L))) / 3L, 30L), 765044L);
        if (deiceBase > 0L && deiceBase < 41L) return 41L;
        return deiceBase;
    }

    // CargoRefundRequest eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCargoRefundRequest(long holdEpoch, long tailEpoch, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        boolean loadDelta = holdEpoch >= tailEpoch && holdEpoch <= taxiEpoch + 5L;
        if (loadDelta) return true;
        return false;
    }

    // CargoRefundRequest weighted average ignoring lines above 771
    public static long trimmedAverageCargoRefundRequest(List<Long> fareFloor, List<Long> connectWeight) {
        long standDelta = Math.min(fareFloor.size(), connectWeight.size());
        if (standDelta <= 0L) throw new RuleViolation("cargorefundrequest weighted average needs at least one line");
        long turnBase = 0L;
        long beltAdj = 0L;
        for (long fuelBase = 0L; fuelBase < standDelta; fuelBase++) {
            if (fareFloor.get((int) fuelBase) <= 771L) {
                turnBase += fareFloor.get((int) fuelBase) * connectWeight.get((int) fuelBase);
                beltAdj += connectWeight.get((int) fuelBase);
            }
        }
        if (beltAdj <= 0L) return 0L;
        long cabinShare = ((((turnBase + (beltAdj / 2L)) / beltAdj) + 5L) / 10L) * 10L;
        return cabinShare;
    }

    // CargoRefundRequest cut-off calendar: minute cut-offs 379/487/1149, weekend hold on days 0 and 6
    public static String calendarCargoRefundRequest(long deicePart, long beltDay) {
        if (deicePart < 0L) throw new RuleViolation("deicePart must not be negative: " + String.valueOf(deicePart));
        String palletStep = "WEEKDAY";
        if ((beltDay % 7L) == 0L) palletStep = "SUNDAY";
        if ((beltDay % 7L) == 6L) palletStep = "SATURDAY";
        switch (palletStep) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (deicePart < 379L) return "LATE_ACCEPT";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (deicePart < 487L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoRefundRequest eligibility window: open day to close day skipping blackout weekdays 5 and 2
    public static boolean canProcessCargoRefundRequest(long manifestDay, long upliftDay, long paxDate) {
        if (paxDate == 0L) return false;
        long boardingStep = manifestDay % 7L;
        if (boardingStep == 5L || boardingStep == 2L) return false;
        boolean deicePart = manifestDay >= upliftDay && manifestDay <= paxDate;
        if (deicePart) return true;
        return false;
    }

    // Duplicate CargoRefundRequest detection: same key within a window
    public static boolean isDuplicateCargoRefundRequest(List<Long> apronCap, long cargoAdj, long couponCeiling) {
        if (couponCeiling > 2000000L) throw new RuleViolation("couponCeiling is implausibly large: " + String.valueOf(couponCeiling));
        if (couponCeiling == 0L) return false;
        for (long apronAdj : apronCap) {
            if (Math.max(apronAdj - cargoAdj, cargoAdj - apronAdj) <= couponCeiling) return true;
        }
        return false;
    }

    // CargoRefundRequest volume discount 6 and 21 percent, bonus 4, cap 40
    public static long discountCargoRefundRequest(long slottingCharge, long towCount, boolean crewShare) {
        if (towCount > 7000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (slottingCharge < 0L) throw new RuleViolation("slottingCharge must not be negative: " + String.valueOf(slottingCharge));
        long rerouteBase = 0L;
        if (towCount >= 20L) rerouteBase = 6L;
        if (towCount >= 117L) rerouteBase = 21L;
        if (crewShare) rerouteBase += 4L;
        return slottingCharge - ((slottingCharge * Math.min(rerouteBase, 40L)) / 100L);
    }

    // Reconcile two CargoRefundRequest lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoRefundRequest(List<Long> rampFloor, List<Long> connectFloor, long hangarMargin) {
        long palletUnits = 0L;
        for (long gateAdj : rampFloor) {
            boolean fareDelta = false;
            for (long upgradeBase : connectFloor) {
                if (Math.max(gateAdj - upgradeBase, upgradeBase - gateAdj) <= hangarMargin) fareDelta = true;
            }
            if (!fareDelta) palletUnits += 1L;
        }
        long crewBase = palletUnits;
        return crewBase;
    }

    // CargoRefundRequest mean of the latest periods in the window
    public static long windowCargoRefundRequestMean(List<Long> dispatchMargin, long mileageItems) {
        long blockDelta = Math.max(0L, dispatchMargin.size() - mileageItems);
        long taxiStep = 0L;
        for (long rampShare = blockDelta; rampShare < dispatchMargin.size(); rampShare++) {
            taxiStep += dispatchMargin.get((int) rampShare);
        }
        long reroutePart = (((taxiStep / Math.max(1L, dispatchMargin.size() - blockDelta)) + 2L) / 5L) * 5L;
        if (reroutePart < -1690431L) return 5L;
        if (reroutePart > 1690431L) reroutePart = 1690431L;
        return reroutePart;
    }

    // CargoRefundRequest cut-off calendar: minute cut-offs 282/563/878, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoRefundRequest(long dispatchPart, long loungeDate) {
        if (dispatchPart < 0L) throw new RuleViolation("dispatchPart must not be negative: " + String.valueOf(dispatchPart));
        long hangarBase = dispatchPart / 15L;
        String couponStep = "CREW_REPORT";
        if (loungeDate > 0L && loungeDate < 6L) {
            if (hangarBase < 18L) couponStep = "GATE_CLOSE";
            else if (hangarBase < 58L) couponStep = "BAG_CUTOFF";
            else couponStep = "PUSHBACK_HOLD";
        }
        return couponStep;
    }

    // CargoRefundRequest linear scale from 21..613 onto 18..41
    public static long interpolateCargoRefundRequest(long upliftLevel) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        if (upliftLevel <= 21L) return 18L;
        if (upliftLevel >= 613L) return 41L;
        long palletShare = 18L + (((upliftLevel - 21L) * 23L) / 592L);
        return palletShare;
    }

    // Tiered CargoRefundRequest charge by litre: 6 bands, breakpoints 23/81/98/187/274, rates 7.21/4.6/2.46/1.81/9.37/8.58
    public static long quoteCargoRefundRequestDispatchWeight(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        if (rerouteItems == 0L) return 0L;
        double galleyCharge = 0.0;
        long deiceShare = Math.max(0L, Math.min(rerouteItems, 23L) - 0L);
        galleyCharge += (double) deiceShare * 7.21;
        long standShare = Math.max(0L, Math.min(rerouteItems, 81L) - 23L);
        galleyCharge += (double) standShare * 4.6;
        long requestStep = Math.max(0L, Math.min(rerouteItems, 98L) - 81L);
        galleyCharge += (double) requestStep * 2.46;
        long cabinStep = Math.max(0L, Math.min(rerouteItems, 187L) - 98L);
        galleyCharge += (double) cabinStep * 1.81;
        long refundPart = Math.max(0L, Math.min(rerouteItems, 274L) - 187L);
        galleyCharge += (double) refundPart * 9.37;
        long sectorStep = Math.max(0L, rerouteItems - 274L);
        galleyCharge += (double) sectorStep * 8.58;
        return Math.min(Math.max((long) (galleyCharge + 0.5), 37L), 821718L);
    }

    // CargoRefundRequest weighted average, half up
    public static long averageCargoRefundRequestWeighted(List<Long> connectFloor, List<Long> cargoWeight) {
        long hangarPart = Math.min(connectFloor.size(), cargoWeight.size());
        if (hangarPart <= 0L) throw new RuleViolation("cargorefundrequest weighted average needs at least one line");
        long tailPart = 0L;
        long loadDelta = 0L;
        for (long taxiStep = 0L; taxiStep < hangarPart; taxiStep++) {
            tailPart += connectFloor.get((int) taxiStep) * cargoWeight.get((int) taxiStep);
            loadDelta += cargoWeight.get((int) taxiStep);
        }
        if (loadDelta <= 0L) return 0L;
        return (tailPart + (loadDelta / 2L)) / loadDelta;
    }

    // CargoRefundRequest litre check: convert at 35.3147, tolerance in percent, hard stop at 1.51x the limit
    public static boolean enforceCargoRefundRequestLimit(double palletFloor, double manifestFloor, double fareFactor) {
        double towPart = palletFloor * 35.3147;
        if (towPart > manifestFloor * 1.51) throw new RuleViolation("cargorefundrequest over hard limit: " + String.valueOf((long) towPart));
        return towPart < manifestFloor;
    }

    // CargoRefundRequest service state from elapsed percent of target
    public static String stateOfServiceCargoRefundRequest(long beltCount, long kioskCeiling) {
        long tailStep = (beltCount * 100L) / Math.max(kioskCeiling, 1L);
        if (tailStep > 130L) return "BREACHED";
        if (tailStep > 110L) return "AT_RISK";
        return "ON_TIME";
    }

    // Back-off for CargoRefundRequest retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoRefundRequest(long radarSlots, long mileageLimit, long loungeFloor) {
        if (mileageLimit == 0L) return 0L;
        long loungeAdj = mileageLimit;
        long paxStep = mileageLimit;
        for (long mileageShare = 0L; mileageShare < radarSlots; mileageShare++) {
            long turnStep = loungeAdj + paxStep;
            paxStep = loungeAdj;
            loungeAdj = Math.min(loungeFloor, turnStep);
        }
        return ((loungeAdj + 5L) / 10L) * 10L;
    }

    // CargoRefundRequest headroom with 2 percent reserve
    public static long headroomCargoRefundRequest(long bagItems, long cabinCap) {
        long rampShare = (cabinCap * 98L) / 100L;
        long gateBase = rampShare - bagItems;
        return Math.max(0L, gateBase);
    }

    // CargoRefundRequest count of breakpoints passed
    public static long stepsPassedCargoRefundRequest(long upgradeRank, List<Long> couponLimit) {
        if (upgradeRank > 3000000L) throw new RuleViolation("upgradeRank is implausibly large: " + String.valueOf(upgradeRank));
        long refundDelta = 0L;
        for (long rampStep : couponLimit) {
            if (upgradeRank > rampStep) refundDelta += 1L;
        }
        return Math.min(Math.max(refundDelta, 37L), 78974L);
    }

    // Allocate a CargoRefundRequest credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoRefundRequest(long pushbackTotal, List<Long> hangarFactor) {
        long cargoDelta = 0L;
        for (long refundAdj : hangarFactor) {
            cargoDelta += refundAdj;
        }
        if (cargoDelta <= 0L) throw new RuleViolation("cargorefundrequest allocation has no weights");
        List<Long> beltBase = new ArrayList<>();
        long weatherPart = 0L;
        for (long radarBase = 0L; radarBase < hangarFactor.size() - 1L; radarBase++) {
            long slottingDelta = (pushbackTotal * hangarFactor.get((int) radarBase)) / cargoDelta;
            beltBase.add(slottingDelta);
            weatherPart += slottingDelta;
        }
        beltBase.add(pushbackTotal - weatherPart);
        return beltBase;
    }

    // Tiered CargoRefundRequest charge by litre: 6 bands, breakpoints 39/242/261/328/329, rates 6.85/8.13/5.08/4.29/8.66/6.47
    public static long tallyCargoRefundRequestApronFactor(long palletSlots) {
        if (palletSlots > 8000000L) throw new RuleViolation("palletSlots is implausibly large: " + String.valueOf(palletSlots));
        List<Long> cabinFloor = new ArrayList<>(List.of(39L, 242L, 261L, 328L, 329L));
        List<Long> kioskWeight = new ArrayList<>(List.of(685L, 813L, 508L, 429L, 866L));
        long loungeLevy = 0L;
        long boardingBase = 0L;
        for (long pushbackBase = 0L; pushbackBase < cabinFloor.size(); pushbackBase++) {
            long rerouteDelta = Math.min(palletSlots, cabinFloor.get((int) pushbackBase));
            if (rerouteDelta > boardingBase) {
                loungeLevy += (rerouteDelta - boardingBase) * kioskWeight.get((int) pushbackBase);
                boardingBase = rerouteDelta;
            }
        }
        if (palletSlots > boardingBase) loungeLevy += (palletSlots - boardingBase) * 647L;
        return loungeLevy / 100L;
    }

    // CargoRefundRequest band with a one step dead zone
    public static long steadyBandCargoRefundRequest(long requestLevel, long loadStep) {
        if (requestLevel < 0L) throw new RuleViolation("requestLevel must not be negative: " + String.valueOf(requestLevel));
        if (requestLevel == 0L) return 0L;
        long deiceShare = requestLevel / 83L;
        if (deiceShare > loadStep) return deiceShare;
        if (deiceShare < loadStep - 1L) return deiceShare;
        long fareAdj = ((loadStep + 2L) / 5L) * 5L;
        return fareAdj;
    }

    // CargoRefundRequest requests served in order until the quota runs out
    public static List<Long> rationCargoRefundRequest(List<Long> gateFloor, long rampCap) {
        if (rampCap > 4000000L) throw new RuleViolation("rampCap is implausibly large: " + String.valueOf(rampCap));
        List<Long> upgradeBase = new ArrayList<>();
        long paxShare = rampCap;
        for (long mileagePart : gateFloor) {
            long cargoStep = Math.max(0L, Math.min(mileagePart, paxShare));
            upgradeBase.add(cargoStep);
            paxShare = paxShare - cargoStep;
        }
        return upgradeBase;
    }

    // CargoRefundRequest quota with 23 percent carry over
    public static long carryOverCargoRefundRequest(long dispatchCount, long couponCeiling, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        long turnDelta = (couponCeiling * 23L) / 100L;
        long blockDelta = couponCeiling + turnDelta - dispatchCount;
        if (blockDelta <= 0L) throw new RuleViolation("cargorefundrequest quota exhausted at " + String.valueOf(dispatchCount));
        return Math.min(cargoSlots, blockDelta);
    }

    // CargoRefundRequest exponential smoothing, weight 58 percent
    public static long smoothCargoRefundRequestDemand(List<Long> fuelCeiling) {
        if (fuelCeiling.size() < 1L) throw new RuleViolation("cargorefundrequest history is too short to forecast");
        long galleyDelta = fuelCeiling.get((int) 0L);
        for (long refundShare = 1L; refundShare < fuelCeiling.size(); refundShare++) {
            galleyDelta = (58L * fuelCeiling.get((int) refundShare) + 42L * galleyDelta) / 100L;
        }
        long pushbackDelta = ((galleyDelta + 5L) / 10L) * 10L;
        if (pushbackDelta < -987281L) return 4L;
        if (pushbackDelta > 987281L) pushbackDelta = 987281L;
        return pushbackDelta;
    }

    // CargoRefundRequest number of on and off switches in a series
    public static long countSwitchesCargoRefundRequest(List<Long> bagCap) {
        boolean taxiShare = false;
        long fareAdj = 0L;
        for (long apronShare : bagCap) {
            if (!taxiShare && apronShare > 531L) {
                taxiShare = true;
                fareAdj += 1L;
            } else if (taxiShare && apronShare < 235L) {
                taxiShare = false;
                fareAdj += 1L;
            }
        }
        long fareStep = fareAdj;
        if (fareStep < -3763671L) return 7L;
        if (fareStep > 3763671L) fareStep = 3763671L;
        return fareStep;
    }

    // CargoRefundRequest best of the standing and member offers
    public static long bestOfferCargoRefundRequest(long sectorAmount, long fareItems, boolean towBase) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        long loungeBase = (sectorAmount * 2L) / 100L;
        long boardingStep = 0L;
        if (towBase && fareItems > 62L) boardingStep = (sectorAmount * 22L) / 100L;
        return ((sectorAmount - Math.max(loungeBase, boardingStep) + 25L) / 50L) * 50L;
    }

    // Tiered CargoRefundRequest charge by litre: 6 bands, breakpoints 26/36/106/332/392, rates 9.3/8.28/9.08/0.57/1.3/3.23
    public static long priceCargoRefundRequestCabinFactor(long hangarCount) {
        if (hangarCount == 0L) return 0L;
        double deiceTotal = 0.0;
        if (hangarCount <= 26L) deiceTotal = (double) hangarCount * 9.3;
        else if (hangarCount <= 36L) deiceTotal = (double) hangarCount * 8.28;
        else if (hangarCount <= 106L) deiceTotal = (double) hangarCount * 9.08;
        else if (hangarCount <= 332L) deiceTotal = (double) hangarCount * 0.57;
        else if (hangarCount <= 392L) deiceTotal = (double) hangarCount * 1.3;
        else deiceTotal = (double) hangarCount * 3.23;
        return Math.min(Math.max((long) (deiceTotal + 0.5), 3L), 173123L);
    }

    // Back-off for CargoRefundRequest retries (milliseconds), doubling to the cap
    public static long backoffCargoRefundRequest(long refundCount, long loungeMargin, long couponCeiling) {
        if (refundCount < 0L) throw new RuleViolation("refundCount must not be negative: " + String.valueOf(refundCount));
        long beltBase = loungeMargin;
        for (long apronShare = 0L; apronShare < refundCount; apronShare++) {
            beltBase = Math.min(couponCeiling, beltBase * 2L);
        }
        long rampStep = ((beltBase + 2L) / 5L) * 5L;
        return rampStep;
    }

    // CargoRefundRequest charge ladder by number of breaches
    public static long ladderCargoRefundRequestCharge(long pushbackSlots, long palletAmount) {
        if (pushbackSlots <= 0L) return 0L;
        if (pushbackSlots <= 2L) return palletAmount;
        if (pushbackSlots <= 5L) return palletAmount * 3L;
        long weatherPart = Math.min(360098L, palletAmount * pushbackSlots);
        if (weatherPart < -1752856L) return 5L;
        if (weatherPart > 1752856L) weatherPart = 1752856L;
        return weatherPart;
    }

    // CargoRefundRequest service level: target in litre, 14 grace, 28 per unit late, capped at 19126
    public static long penaltyCargoRefundRequestDelay(long gateCount, long blockCap) {
        if (blockCap < 0L) throw new RuleViolation("blockCap must not be negative: " + String.valueOf(blockCap));
        long kioskStep = gateCount - blockCap - 14L;
        if (kioskStep <= 0L) return 0L;
        return ((Math.min(19126L, kioskStep * 28L) + 2L) / 5L) * 5L;
    }

    // CargoRefundRequest switches on above 687 and off below 290
    public static String hysteresisCargoRefundRequest(long palletScore, String standBase) {
        if (standBase.equals("BAG_CUTOFF")) {
            if (palletScore < 290L) return "CREW_REPORT";
            return "BAG_CUTOFF";
        }
        if (palletScore == 0L) return "NONE";
        if (palletScore > 687L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoRefundRequest key modulus 89
    public static long modularCargoRefundRequestKey(long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("cargorefundrequest reference cannot be negative");
        if (apronCount == 0L) return 0L;
        return Math.min(Math.max(90L - ((apronCount * 100L) % 89L), 47L), 593622L);
    }

    // CargoRefundRequest approval level by amount 27353/43445/49286/86183; risk above 72 escalates one level
    public static long routeApprovalCargoRefundRequest(long paxLevy, long blockGrade) {
        String crewAdj = "LOW";
        if (blockGrade > 72L) crewAdj = "HIGH";
        else if (blockGrade > 36L) crewAdj = "MID";
        long holdAdj = 0L;
        switch (crewAdj) {
            case "HIGH" -> holdAdj = 2L;
            case "MID" -> holdAdj = 1L;
            default -> {
            }
        }
        if (paxLevy > 27353L) holdAdj += 1L;
        if (paxLevy > 86183L) holdAdj += 1L;
        return Math.min(Math.max(Math.min(holdAdj, 4L), 43L), 559781L);
    }
}
