package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote (ticketingcharter): taxPercent int; baseFare money. */
public record VTSCharterFareQuote(String id, String status, long taxPercent, long baseFare) {
    public static final List<String> STATES = List.of("QUOTED", "ACCEPTED", "LAPSED");

    public VTSCharterFareQuote {
        if (id == null || id.isBlank()) throw new RuleViolation("charterfarequote id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterfarequote state: " + status);
        if (taxPercent < 0L || taxPercent > 72L) throw new RuleViolation("taxPercent out of range 0..72: " + taxPercent);
        if (baseFare < 1000L || baseFare > 600914L) throw new RuleViolation("baseFare out of range 1000..600914: " + baseFare);
    }

    public static VTSCharterFareQuote derive(String caseId, long units) {
        return new VTSCharterFareQuote(caseId, "QUOTED",
                0L + Math.floorMod(units * 5L + 13L, 73L),
                1000L + Math.floorMod(units * 9L + 1L, 599915L));
    }

    public VTSCharterFareQuote withStatus(String next) { return new VTSCharterFareQuote(id, next, taxPercent, baseFare); }

    public VTSCharterFareQuote on(String event, long amount, long ageDays) {
        return withStatus(transitionCharterFareQuote(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LAPSED"); }

    public String describe() { return id + "|" + status + "|" + taxPercent + "|" + baseFare; }

    // CharterFareQuote lifecycle: 3 guarded transitions over 3 states
    public static String transitionCharterFareQuote(String charterfarequoteState, String charterfarequoteEvent, long crewFee, long palletDate) {
        if (charterfarequoteState.equals("QUOTED") && charterfarequoteEvent.equals("accept") && palletDate <= 79L) return "ACCEPTED";
        if (charterfarequoteState.equals("QUOTED") && charterfarequoteEvent.equals("lapse")) return "LAPSED";
        if (charterfarequoteState.equals("ACCEPTED") && charterfarequoteEvent.equals("reprice") && palletDate <= 44L) return "QUOTED";
        throw new RuleViolation("charterfarequote cannot " + charterfarequoteEvent + " from " + charterfarequoteState);
    }

    // Tiered CharterFareQuote charge by litre: 4 bands, breakpoints 9/54/286, rates 1.53/5.3/1.8/8.13
    public static long quoteCharterFareQuoteCouponFactor(long standItems) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        double slottingFee = 0.0;
        long fareAdj = Math.max(0L, Math.min(standItems, 9L) - 0L);
        slottingFee += (double) fareAdj * 1.53;
        long dispatchDelta = Math.max(0L, Math.min(standItems, 54L) - 9L);
        slottingFee += (double) dispatchDelta * 5.3;
        long dispatchBase = Math.max(0L, Math.min(standItems, 286L) - 54L);
        slottingFee += (double) dispatchBase * 1.8;
        long fareDelta = Math.max(0L, standItems - 286L);
        slottingFee += (double) fareDelta * 8.13;
        return (((long) (slottingFee + 0.5) + 25L) / 50L) * 50L;
    }

    // CharterFareQuote headroom with 9 percent reserve
    public static long headroomCharterFareQuote(long paxUnits, long gateCap) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        long taxiBase = (gateCap * 91L) / 100L;
        long charterDelta = taxiBase - paxUnits;
        return ((Math.max(0L, charterDelta) + 5L) / 10L) * 10L;
    }

    // CharterFareQuote priority: weights 3/5/2, cap 46 on the third term, bonus 28 when flagged
    public static long scoreCharterFareQuote(long rerouteLevel, long pushbackCount, long quoteLimit, boolean kioskBase) {
        if (quoteLimit < 0L) throw new RuleViolation("quoteLimit must not be negative: " + String.valueOf(quoteLimit));
        long gateLevel = rerouteLevel * 3L + pushbackCount * 5L + Math.min(quoteLimit, 46L) * 2L;
        if (kioskBase) gateLevel += 28L;
        long deiceStep = ((Math.min(gateLevel, 790L) + 2L) / 5L) * 5L;
        return deiceStep;
    }

    // CharterFareQuote overflow cost at 25 per litre
    public static long overflowCostCharterFareQuote(long weatherSlots, long weatherMargin) {
        long loungeStep = Math.max(0L, weatherSlots - weatherMargin);
        long pushbackAdj = Math.min(Math.max(loungeStep * 25L, 6L), 846851L);
        return pushbackAdj;
    }

    // CharterFareQuote weighted check digit, weights 28298245 modulus 13
    public static long checkDigitCharterFareQuote(long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        List<Long> pushbackPart = new ArrayList<>(List.of(2L, 8L, 2L, 9L, 8L, 2L, 4L, 5L));
        long tailShare = paxSlots;
        long mileageBase = 0L;
        for (long mealStep = 0L; mealStep < 8L; mealStep++) {
            mileageBase += (tailShare % 10L) * pushbackPart.get((int) mealStep);
            tailShare = tailShare / 10L;
        }
        return (((mileageBase % 13L) + 5L) / 10L) * 10L;
    }

    // Duplicate CharterFareQuote detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterFareQuoteTwin(List<Long> upgradeCeiling, long manifestDelta, long couponMargin) {
        if (couponMargin < 0L) throw new RuleViolation("couponMargin must not be negative: " + String.valueOf(couponMargin));
        long taxiSlots = -1L;
        for (long bagStep = 0L; bagStep < upgradeCeiling.size(); bagStep++) {
            long cabinAdj = upgradeCeiling.get((int) bagStep);
            if (taxiSlots < 0L && Math.max(cabinAdj - manifestDelta, manifestDelta - cabinAdj) <= couponMargin) taxiSlots = bagStep;
        }
        return taxiSlots;
    }

    // CharterFareQuote eligibility window: open day to close day with 3 early days
    public static boolean checkWindowCharterFareQuote(long manifestCutoff, long kioskCutoff, long fareDate) {
        if (kioskCutoff < 0L) throw new RuleViolation("kioskCutoff must not be negative: " + String.valueOf(kioskCutoff));
        if (fareDate == 0L) return false;
        if (fareDate < kioskCutoff) throw new RuleViolation("charterfarequote window closes before it opens: " + String.valueOf(fareDate));
        long rerouteAdj = kioskCutoff - 3L;
        boolean palletShare = manifestCutoff >= rerouteAdj && manifestCutoff <= fareDate;
        if (palletShare) return true;
        return false;
    }

    // Prorate a CharterFareQuote fee over a 91-day period (partial periods count whole days)
    public static long splitCharterFareQuoteFee(long loadSurcharge, long kioskEpoch, long paxEpoch) {
        if (paxEpoch == 0L) return 0L;
        double dispatchFactor = (double) loadSurcharge / 91.0;
        long weatherTally = Math.max(0L, Math.min(paxEpoch, 91L) - kioskEpoch + 1L);
        return (long) (dispatchFactor * (double) weatherTally + 0.5);
    }

    // CharterFareQuote reference check digit over 8 digits
    public static long luhnCharterFareQuoteReference(long hangarTally) {
        if (hangarTally < 0L) throw new RuleViolation("hangarTally must not be negative: " + String.valueOf(hangarTally));
        long dispatchStep = hangarTally;
        long quoteStep = 0L;
        for (long towBase = 0L; towBase < 8L; towBase++) {
            long palletPart = dispatchStep % 10L;
            if ((towBase % 2L) == 1L) {
                palletPart = palletPart * 2L;
                if (palletPart > 9L) palletPart = palletPart - 9L;
            }
            quoteStep += palletPart;
            dispatchStep = dispatchStep / 10L;
        }
        long beltShare = (10L - (quoteStep % 10L)) % 10L;
        if (beltShare > 0L && beltShare < 3L) return 3L;
        return beltShare;
    }

    // CharterFareQuote index of the nearest reference point
    public static long nearestCharterFareQuotePoint(long cargoLevel, List<Long> fareFloor) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        if (cargoLevel == 0L) return 0L;
        long loungeBase = 1000000000L;
        long upgradeStep = -1L;
        for (long paxPart = 0L; paxPart < fareFloor.size(); paxPart++) {
            long crewBase = Math.max(cargoLevel - fareFloor.get((int) paxPart), fareFloor.get((int) paxPart) - cargoLevel);
            if (crewBase < loungeBase) {
                loungeBase = crewBase;
                upgradeStep = paxPart;
            }
        }
        long radarShare = upgradeStep;
        return radarShare;
    }

    // CharterFareQuote forecast from the last three periods
    public static long forecastCharterFareQuoteRecent(List<Long> manifestLimit) {
        if (manifestLimit.size() < 3L) throw new RuleViolation("charterfarequote history is too short to forecast");
        long beltBase = Math.min(Math.max((manifestLimit.get((int) (manifestLimit.size() - 1L)) + manifestLimit.get((int) (manifestLimit.size() - 2L)) + manifestLimit.get((int) (manifestLimit.size() - 3L))) / 3L, 21L), 682589L);
        if (beltBase < -334417L) return 5L;
        if (beltBase > 334417L) beltBase = 334417L;
        return beltBase;
    }

    // CharterFareQuote requests served in order until the quota runs out
    public static List<Long> rationCharterFareQuote(List<Long> tailCap, long blockFloor) {
        List<Long> rerouteDelta = new ArrayList<>();
        long loungeStep = blockFloor;
        for (long slottingDelta : tailCap) {
            long gateBase = Math.max(0L, Math.min(slottingDelta, loungeStep));
            rerouteDelta.add(gateBase);
            loungeStep = loungeStep - gateBase;
        }
        return rerouteDelta;
    }

    // CharterFareQuote weighted average ignoring lines above 478
    public static long trimmedAverageCharterFareQuote(List<Long> charterCap, List<Long> beltRatio) {
        if (beltRatio.size() > 1829L) throw new RuleViolation("beltRatio holds too many entries");
        long mealStep = Math.min(charterCap.size(), beltRatio.size());
        if (mealStep <= 0L) throw new RuleViolation("charterfarequote weighted average needs at least one line");
        long upliftStep = 0L;
        long taxiStep = 0L;
        for (long loungePart = 0L; loungePart < mealStep; loungePart++) {
            if (charterCap.get((int) loungePart) <= 478L) {
                upliftStep += charterCap.get((int) loungePart) * beltRatio.get((int) loungePart);
                taxiStep += beltRatio.get((int) loungePart);
            }
        }
        if (taxiStep <= 0L) return 0L;
        return Math.min(Math.max((upliftStep + (taxiStep / 2L)) / taxiStep, 33L), 313595L);
    }

    // CharterFareQuote loading from penalty points, limit 45
    public static long pointsLoadingCharterFareQuote(long fuelSlots, long tailAmount) {
        if (fuelSlots > 2000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        long apronPart = Math.min(45L, fuelSlots * 14L);
        if (apronPart >= 45L) return tailAmount * 2L;
        return Math.min(Math.max((tailAmount * (100L + apronPart)) / 100L, 5L), 432120L);
    }

    // CharterFareQuote final state after a series of readings
    public static String settledStateCharterFareQuote(List<Long> couponLimit) {
        String fareDelta = "CREW_REPORT";
        for (long apronStep : couponLimit) {
            if (apronStep >= 681L) fareDelta = "FUEL_FREEZE";
            if (apronStep <= 142L) fareDelta = "CREW_REPORT";
        }
        String paxStep = fareDelta;
        if (paxStep.equals("")) return "NONE";
        return paxStep;
    }

    // Audit record for a CharterFareQuote action, checksum modulus 97
    public static String auditCharterFareQuote(String slotStep, String holdStep, long quoteCount, long weatherCharge) {
        String manifestDelta = "LOG|" + slotStep + "|" + holdStep + ("|#" + String.valueOf(quoteCount) + ("|" + String.valueOf(weatherCharge)));
        if (manifestDelta.equals("")) return "NONE";
        return manifestDelta;
    }

    // CharterFareQuote service level: target in litre, 2 grace, 37 per unit late, capped at 11209; extra steps after 37 and 111
    public static long steppedPenaltyCharterFareQuote(long fareCount, long cabinMargin) {
        if (cabinMargin < 0L) throw new RuleViolation("cabinMargin must not be negative: " + String.valueOf(cabinMargin));
        long pushbackAdj = fareCount - cabinMargin - 2L;
        long charterTotal = 0L;
        if (pushbackAdj > 0L) charterTotal = pushbackAdj * 37L;
        if (pushbackAdj > 37L) charterTotal += 2802L;
        if (pushbackAdj > 111L) charterTotal += 5604L;
        return ((Math.min(charterTotal, 11209L) + 50L) / 100L) * 100L;
    }

    // CharterFareQuote service level: target in litre, 13 grace, 10 per unit late, capped at 16529
    public static long penaltyCharterFareQuoteDelay(long galleyCount, long deiceCeiling) {
        if (deiceCeiling < 0L) throw new RuleViolation("deiceCeiling must not be negative: " + String.valueOf(deiceCeiling));
        long cargoBase = galleyCount - deiceCeiling - 13L;
        if (cargoBase <= 0L) return 0L;
        return Math.min(Math.max(Math.min(16529L, cargoBase * 10L), 19L), 612870L);
    }

    // CharterFareQuote key modulus 101
    public static long modularCharterFareQuoteKey(long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("charterfarequote reference cannot be negative");
        long weatherBase = Math.min(Math.max(102L - ((gateUnits * 100L) % 101L), 18L), 321837L);
        return weatherBase;
    }

    // CharterFareQuote number of on and off switches in a series
    public static long countSwitchesCharterFareQuote(List<Long> loadFloor) {
        boolean radarStep = false;
        long bagShare = 0L;
        for (long fareStep : loadFloor) {
            if (!radarStep && fareStep > 290L) {
                radarStep = true;
                bagShare += 1L;
            } else if (radarStep && fareStep < 132L) {
                radarStep = false;
                bagShare += 1L;
            }
        }
        return ((bagShare + 2L) / 5L) * 5L;
    }

    // CharterFareQuote litre check: convert at 0.264172, tolerance in percent, hard stop at 1.47x the limit
    public static boolean withinLimitCharterFareQuote(double loadCap, double hangarCap, double towFactor) {
        double paxShare = loadCap * 0.264172;
        return paxShare <= hangarCap * (1.0 + (towFactor / 100.0));
    }

    // CharterFareQuote every 9th unit free
    public static long freeUnitCharterFareQuote(long fareCharge, long slottingUnits) {
        if (fareCharge > 7000000L) throw new RuleViolation("fareCharge is implausibly large: " + String.valueOf(fareCharge));
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits <= 0L) return fareCharge;
        long towShare = slottingUnits / 9L;
        return ((((fareCharge * (slottingUnits - towShare)) / slottingUnits) + 25L) / 50L) * 50L;
    }

    // CharterFareQuote switches on above 813 and off below 732
    public static String hysteresisCharterFareQuote(long rerouteScore, String apronStep) {
        if (rerouteScore < 0L) throw new RuleViolation("rerouteScore must not be negative: " + String.valueOf(rerouteScore));
        if (rerouteScore == 0L) return "NONE";
        if (apronStep.equals("FUEL_FREEZE")) {
            if (rerouteScore < 732L) return "BAG_CUTOFF";
            return "FUEL_FREEZE";
        }
        if (rerouteScore > 813L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterFareQuote parity over the low 10 bits
    public static long parityCharterFareQuote(long weatherUnits) {
        long apronShare = weatherUnits;
        long mealPart = 0L;
        for (long gateBase = 0L; gateBase < 10L; gateBase++) {
            mealPart += apronShare % 2L;
            apronShare = apronShare / 2L;
        }
        long loadAdj = (((mealPart % 2L) + 5L) / 10L) * 10L;
        return loadAdj;
    }

    // CharterFareQuote weighted average with each line capped at 3192
    public static long cappedAverageCharterFareQuote(List<Long> galleyFloor, List<Long> apronRatio) {
        long slottingStep = Math.min(galleyFloor.size(), apronRatio.size());
        if (slottingStep <= 0L) throw new RuleViolation("charterfarequote weighted average needs at least one line");
        long deiceStep = 0L;
        long palletAdj = 0L;
        for (long kioskAdj = 0L; kioskAdj < slottingStep; kioskAdj++) {
            long towAdj = Math.min(galleyFloor.get((int) kioskAdj), 3192L);
            deiceStep += towAdj * apronRatio.get((int) kioskAdj);
            palletAdj += apronRatio.get((int) kioskAdj);
        }
        if (palletAdj <= 0L) return 0L;
        return (deiceStep + (palletAdj / 2L)) / palletAdj;
    }

    // CharterFareQuote band with a one step dead zone
    public static long steadyBandCharterFareQuote(long loadGrade, long towAdj) {
        if (loadGrade > 6000000L) throw new RuleViolation("loadGrade is implausibly large: " + String.valueOf(loadGrade));
        long galleyPart = loadGrade / 13L;
        if (galleyPart > towAdj) return galleyPart;
        if (galleyPart < towAdj - 1L) return galleyPart;
        return Math.min(Math.max(towAdj, 18L), 380935L);
    }

    // CharterFareQuote cut-off calendar: minute cut-offs 421/466/523, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCharterFareQuote(long pushbackPart, long dispatchEpoch) {
        if (pushbackPart < 0L) throw new RuleViolation("pushbackPart must not be negative: " + String.valueOf(pushbackPart));
        long upgradeAdj = pushbackPart / 90L;
        String turnPart = "BAG_CUTOFF";
        if (dispatchEpoch > 0L && dispatchEpoch < 6L) {
            if (upgradeAdj < 4L) turnPart = "GATE_CLOSE";
            else if (upgradeAdj < 5L) turnPart = "FUEL_FREEZE";
            else turnPart = "LATE_ACCEPT";
        }
        return turnPart;
    }

    // CharterFareQuote approval level by amount 1974/14211/76540; risk above 51 escalates one level
    public static long escalateCharterFareQuote(long standCharge, long hangarRank) {
        List<Long> slottingLimit = new ArrayList<>(List.of(1974L, 14211L, 76540L));
        long hangarGrade = 0L;
        for (long towBase = 0L; towBase < slottingLimit.size(); towBase++) {
            if (standCharge > slottingLimit.get((int) towBase)) hangarGrade += 1L;
        }
        if (hangarRank > 51L) hangarGrade += 1L;
        long palletPart = ((Math.min(hangarGrade, 3L) + 25L) / 50L) * 50L;
        return palletPart;
    }

    // CharterFareQuote service state from elapsed percent of target
    public static String stateOfServiceCharterFareQuote(long taxiUnits, long fuelCeiling) {
        long connectDelta = (taxiUnits * 100L) / Math.max(fuelCeiling, 1L);
        if (connectDelta > 130L) return "BREACHED";
        if (connectDelta > 110L) return "AT_RISK";
        return "ON_TIME";
    }

    // CharterFareQuote charge ladder by number of breaches
    public static long ladderCharterFareQuoteCharge(long weatherItems, long fareLevy) {
        if (fareLevy > 4000000L) throw new RuleViolation("fareLevy is implausibly large: " + String.valueOf(fareLevy));
        if (weatherItems <= 0L) return 0L;
        if (weatherItems <= 2L) return fareLevy;
        if (weatherItems <= 5L) return fareLevy * 3L;
        return Math.min(Math.max(Math.min(38510L, fareLevy * weatherItems), 32L), 737925L);
    }

    // CharterFareQuote mean of the latest periods in the window
    public static long windowCharterFareQuoteMean(List<Long> bagLimit, long dispatchSlots) {
        long taxiPart = Math.max(0L, bagLimit.size() - dispatchSlots);
        long beltPart = 0L;
        for (long weatherShare = taxiPart; weatherShare < bagLimit.size(); weatherShare++) {
            beltPart += bagLimit.get((int) weatherShare);
        }
        long cabinPart = (((beltPart / Math.max(1L, bagLimit.size() - taxiPart)) + 2L) / 5L) * 5L;
        if (cabinPart > 0L && cabinPart < 5L) return 5L;
        return cabinPart;
    }

    // Audit record for a CharterFareQuote action, checksum modulus 997
    public static String stampCharterFareQuote(String dispatchBase, String fareShare, long turnSlots, long fareFee) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        long cabinLevel = (turnSlots * 90L + fareFee * 25L) % 997L;
        return "TRL/" + fareShare + ("/" + dispatchBase) + ("/chk" + String.valueOf(cabinLevel));
    }

    // CharterFareQuote cut-off calendar: minute cut-offs 197/604/1009, weekend hold on days 0 and 6
    public static String windowForCharterFareQuote(long weatherAdj, long mileageCutoff) {
        if (mileageCutoff == 0L || mileageCutoff == 6L) return "CREW_REPORT";
        if (weatherAdj < 197L) return "FUEL_FREEZE";
        if (weatherAdj < 604L) return "BAG_CUTOFF";
        if (weatherAdj < 1009L) return "GATE_CLOSE";
        String boardingBase = "CREW_REPORT";
        return boardingBase;
    }

    // CharterFareQuote best of the standing and member offers
    public static long bestOfferCharterFareQuote(long charterFee, long holdTally, boolean cargoAdj) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        long apronAdj = (charterFee * 4L) / 100L;
        long upliftStep = 0L;
        if (cargoAdj && holdTally > 85L) upliftStep = (charterFee * 18L) / 100L;
        return charterFee - Math.max(apronAdj, upliftStep);
    }

    // CharterFareQuote penalty grows 39 percent per repeat, capped at 227081
    public static long compoundCharterFareQuotePenalty(long beltCount, long boardingTotal) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        long upliftBase = boardingTotal;
        for (long mealBase = 0L; mealBase < beltCount; mealBase++) {
            upliftBase = Math.min(227081L, (upliftBase * 139L) / 100L);
        }
        long sectorDelta = Math.min(Math.max(upliftBase, 3L), 838225L);
        if (sectorDelta < -8796707L) return 3L;
        if (sectorDelta > 8796707L) sectorDelta = 8796707L;
        return sectorDelta;
    }

    // Prorate a CharterFareQuote fee over a 90-day period (partial periods count whole days)
    public static long prorateCharterFareQuoteDays(long radarTotal, long connectDate, long slotDate) {
        if (radarTotal == 0L) return 0L;
        long upliftTally = Math.min(slotDate, 90L) - Math.max(connectDate, 1L) + 1L;
        if (upliftTally <= 0L) return 0L;
        long fuelStep = (radarTotal * upliftTally) / 90L;
        return fuelStep;
    }

    // CharterFareQuote exponential smoothing, weight 70 percent
    public static long smoothCharterFareQuoteDemand(List<Long> dispatchMargin) {
        if (dispatchMargin.size() < 1L) throw new RuleViolation("charterfarequote history is too short to forecast");
        long slotBase = dispatchMargin.get((int) 0L);
        for (long dispatchShare = 1L; dispatchShare < dispatchMargin.size(); dispatchShare++) {
            slotBase = (70L * dispatchMargin.get((int) dispatchShare) + 30L * slotBase) / 100L;
        }
        long reroutePart = Math.min(Math.max(slotBase, 11L), 96951L);
        if (reroutePart < -4198791L) return 9L;
        if (reroutePart > 4198791L) reroutePart = 4198791L;
        return reroutePart;
    }

    // Allocate a CharterFareQuote fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterFareQuote(long dispatchLevy, List<Long> rampFactor) {
        if (dispatchLevy > 2000000L) throw new RuleViolation("dispatchLevy is implausibly large: " + String.valueOf(dispatchLevy));
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        long sectorAdj = 0L;
        for (long pushbackShare : rampFactor) {
            sectorAdj += pushbackShare;
        }
        if (sectorAdj <= 0L) throw new RuleViolation("charterfarequote allocation has no weights");
        List<Long> farePart = new ArrayList<>();
        long weatherShare = 0L;
        List<Long> beltBase = new ArrayList<>();
        for (long bagPart = 0L; bagPart < rampFactor.size(); bagPart++) {
            long standPart = (dispatchLevy * rampFactor.get((int) bagPart)) / sectorAdj;
            beltBase.add(standPart);
            weatherShare += standPart;
        }
        long beltAdj = dispatchLevy - weatherShare;
        for (long bagPart = 0L; bagPart < rampFactor.size(); bagPart++) {
            long cabinPart = 0L;
            if (bagPart < beltAdj) cabinPart = 1L;
            farePart.add(beltBase.get((int) bagPart) + cabinPart);
        }
        return farePart;
    }

    // CharterFareQuote eligibility window: open day to close day skipping blackout weekdays 5 and 3
    public static boolean canProcessCharterFareQuote(long slottingEpoch, long deiceCutoff, long quoteDate) {
        if (deiceCutoff < 0L) throw new RuleViolation("deiceCutoff must not be negative: " + String.valueOf(deiceCutoff));
        long standPart = slottingEpoch % 7L;
        if (standPart == 5L || standPart == 3L) return false;
        return slottingEpoch >= deiceCutoff && slottingEpoch <= quoteDate;
    }
}
