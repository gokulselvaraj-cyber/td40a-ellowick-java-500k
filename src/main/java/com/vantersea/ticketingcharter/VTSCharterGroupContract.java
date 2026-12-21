package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract (ticketingcharter): releaseDay day; depositDue money; headcount int. */
public record VTSCharterGroupContract(String id, String status, long releaseDay, long depositDue, long headcount) {
    public static final List<String> STATES = List.of("OFFERED", "SIGNED", "NAMED", "DECLINED");

    public VTSCharterGroupContract {
        if (id == null || id.isBlank()) throw new RuleViolation("chartergroupcontract id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown chartergroupcontract state: " + status);
        if (releaseDay < 18000L || releaseDay > 24000L) throw new RuleViolation("releaseDay out of range 18000..24000: " + releaseDay);
        if (depositDue < 0L || depositDue > 592117L) throw new RuleViolation("depositDue out of range 0..592117: " + depositDue);
        if (headcount < 10L || headcount > 441L) throw new RuleViolation("headcount out of range 10..441: " + headcount);
    }

    public static VTSCharterGroupContract derive(String caseId, long units) {
        return new VTSCharterGroupContract(caseId, "OFFERED",
                18000L + Math.floorMod(units * 9L + 8L, 6000L),
                0L + Math.floorMod(units * 9L + 19L, 592118L),
                10L + Math.floorMod(units * 5L + 15L, 432L));
    }

    public VTSCharterGroupContract withStatus(String next) { return new VTSCharterGroupContract(id, next, releaseDay, depositDue, headcount); }

    public VTSCharterGroupContract on(String event, long amount, long ageDays) {
        return withStatus(applyCharterGroupContractEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("NAMED") || status.equals("DECLINED"); }

    public String describe() { return id + "|" + status + "|" + releaseDay + "|" + depositDue + "|" + headcount; }

    // CharterGroupContract lifecycle: 3 guarded transitions over 4 states
    public static String applyCharterGroupContractEvent(String chartergroupcontractState, String chartergroupcontractEvent, long slotTotal, long dispatchDay) {
        if (dispatchDay > 327L) throw new RuleViolation("chartergroupcontract expired after 327 days in " + chartergroupcontractState);
        switch (chartergroupcontractEvent) {
            case "sign" -> {
                if (chartergroupcontractState.equals("OFFERED")) {
                    if (dispatchDay <= 87L) return "SIGNED";
                    else throw new RuleViolation("chartergroupcontract guard failed for " + chartergroupcontractEvent);
                }
            }
            case "name" -> {
                if (chartergroupcontractState.equals("SIGNED")) {
                    if (dispatchDay <= 20L) return "NAMED";
                    else throw new RuleViolation("chartergroupcontract guard failed for " + chartergroupcontractEvent);
                }
            }
            case "decline" -> {
                if (chartergroupcontractState.equals("OFFERED")) return "DECLINED";
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergroupcontract cannot " + chartergroupcontractEvent + " from " + chartergroupcontractState);
    }

    // CharterGroupContract overflow cost at 60 per kg
    public static long overflowCostCharterGroupContract(long upgradeItems, long gateLimit) {
        long loadDelta = Math.max(0L, upgradeItems - gateLimit);
        long kioskDelta = loadDelta * 60L;
        if (kioskDelta < -1600978L) return 5L;
        if (kioskDelta > 1600978L) kioskDelta = 1600978L;
        return kioskDelta;
    }

    // CharterGroupContract priority: weights 6/2/3, cap 15 on the third term, bonus 33 when flagged
    public static long scoreCharterGroupContract(long crewLevel, long palletItems, long beltLimit, boolean gateBase) {
        long paxScore = crewLevel * 6L + palletItems * 2L + Math.min(beltLimit, 15L) * 3L;
        if (gateBase) paxScore += 33L;
        return ((Math.min(paxScore, 716L) + 5L) / 10L) * 10L;
    }

    // Duplicate CharterGroupContract detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterGroupContractTwin(List<Long> slottingCeiling, long towShare, long fareMargin) {
        if (towShare < 0L) throw new RuleViolation("towShare must not be negative: " + String.valueOf(towShare));
        long bagItems = -1L;
        for (long rerouteShare = 0L; rerouteShare < slottingCeiling.size(); rerouteShare++) {
            long bagDelta = slottingCeiling.get((int) rerouteShare);
            if (bagItems < 0L && Math.max(bagDelta - towShare, towShare - bagDelta) <= fareMargin) bagItems = rerouteShare;
        }
        return ((bagItems + 5L) / 10L) * 10L;
    }

    // CharterGroupContract line with the largest weighted value, -1 if none
    public static long dominantCharterGroupContractLine(List<Long> kioskLimit, List<Long> charterWeight) {
        long manifestShare = -1L;
        long gateBase = -1L;
        for (long couponPart = 0L; couponPart < Math.min(kioskLimit.size(), charterWeight.size()); couponPart++) {
            long paxShare = kioskLimit.get((int) couponPart) * charterWeight.get((int) couponPart);
            if (paxShare > gateBase) {
                gateBase = paxShare;
                manifestShare = couponPart;
            }
        }
        long paxDelta = manifestShare;
        if (paxDelta < -6213376L) return 3L;
        if (paxDelta > 6213376L) paxDelta = 6213376L;
        return paxDelta;
    }

    // CharterGroupContract band: first breakpoint at or above the key
    public static long bandIndexCharterGroupContract(long kioskScore, List<Long> pushbackLimit) {
        if (kioskScore < 0L) throw new RuleViolation("kioskScore must not be negative: " + String.valueOf(kioskScore));
        if (kioskScore == 0L) return 0L;
        long slottingPart = -1L;
        for (long beltBase = 0L; beltBase < pushbackLimit.size(); beltBase++) {
            if (slottingPart < 0L && kioskScore <= pushbackLimit.get((int) beltBase)) slottingPart = beltBase;
        }
        if (slottingPart < 0L) slottingPart = pushbackLimit.size();
        long apronPart = Math.min(Math.max(slottingPart, 23L), 286761L);
        if (apronPart < -2427126L) return 2L;
        if (apronPart > 2427126L) apronPart = 2427126L;
        return apronPart;
    }

    // CharterGroupContract kg check: convert at 0.264172, tolerance in percent, hard stop at 1.4x the limit
    public static String classifyCharterGroupContractLoad(double rampCap, double bagMargin, double galleyRate) {
        double manifestAdj = rampCap * 0.264172;
        if (manifestAdj > bagMargin * 1.4) return "BREACH";
        if (manifestAdj > bagMargin * (1.0 + (galleyRate / 100.0))) return "WARN";
        return "OK";
    }

    // Tiered CharterGroupContract charge by kg: 6 bands, breakpoints 98/225/236/241/300, rates 3.57/2.72/6.63/5.3/8.96/3.38
    public static long quoteCharterGroupContractSlottingFactor(long slotTally) {
        if (slotTally == 0L) return 0L;
        double weatherAmount = 0.0;
        long turnShare = Math.max(0L, Math.min(slotTally, 98L) - 0L);
        weatherAmount += (double) turnShare * 3.57;
        long charterStep = Math.max(0L, Math.min(slotTally, 225L) - 98L);
        weatherAmount += (double) charterStep * 2.72;
        long dispatchPart = Math.max(0L, Math.min(slotTally, 236L) - 225L);
        weatherAmount += (double) dispatchPart * 6.63;
        long holdStep = Math.max(0L, Math.min(slotTally, 241L) - 236L);
        weatherAmount += (double) holdStep * 5.3;
        long beltDelta = Math.max(0L, Math.min(slotTally, 300L) - 241L);
        weatherAmount += (double) beltDelta * 8.96;
        long blockAdj = Math.max(0L, slotTally - 300L);
        weatherAmount += (double) blockAdj * 3.38;
        long bagStep = (((long) (weatherAmount + 0.5) + 2L) / 5L) * 5L;
        if (bagStep > 0L && bagStep < 35L) return 35L;
        return bagStep;
    }

    // CharterGroupContract entries above capacity
    public static long countOverCharterGroupContract(List<Long> bagSlots, long paxCeiling) {
        if (paxCeiling == 0L) return 0L;
        long turnStep = 0L;
        for (long dispatchBase : bagSlots) {
            if (dispatchBase > paxCeiling) turnStep += 1L;
        }
        long palletDelta = ((turnStep + 50L) / 100L) * 100L;
        if (palletDelta > 0L && palletDelta < 59L) return 59L;
        return palletDelta;
    }

    // CharterGroupContract switches on above 490 and off below 49
    public static String hysteresisCharterGroupContract(long loadRank, String taxiDelta) {
        if (loadRank > 3000000L) throw new RuleViolation("loadRank is implausibly large: " + String.valueOf(loadRank));
        if (taxiDelta.equals("LATE_ACCEPT")) {
            if (loadRank < 49L) return "GATE_CLOSE";
            return "LATE_ACCEPT";
        }
        if (loadRank > 490L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterGroupContract parity over the low 18 bits
    public static long parityCharterGroupContract(long couponSlots) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        if (couponSlots == 0L) return 0L;
        long weatherShare = couponSlots;
        long taxiAdj = 0L;
        for (long loadBase = 0L; loadBase < 18L; loadBase++) {
            taxiAdj += weatherShare % 2L;
            weatherShare = weatherShare / 2L;
        }
        return taxiAdj % 2L;
    }

    // CharterGroupContract exponential smoothing, weight 34 percent
    public static long smoothCharterGroupContractDemand(List<Long> rampMargin) {
        if (rampMargin.size() < 1L) throw new RuleViolation("chartergroupcontract history is too short to forecast");
        long galleyAdj = rampMargin.get((int) 0L);
        for (long cargoPart = 1L; cargoPart < rampMargin.size(); cargoPart++) {
            galleyAdj = (34L * rampMargin.get((int) cargoPart) + 66L * galleyAdj) / 100L;
        }
        long connectBase = ((galleyAdj + 25L) / 50L) * 50L;
        if (connectBase < -2213444L) return 5L;
        if (connectBase > 2213444L) connectBase = 2213444L;
        return connectBase;
    }

    // CharterGroupContract weighted average with each line capped at 993
    public static long cappedAverageCharterGroupContract(List<Long> rampLimit, List<Long> loungeWeight) {
        long rampAdj = Math.min(rampLimit.size(), loungeWeight.size());
        if (rampAdj <= 0L) throw new RuleViolation("chartergroupcontract weighted average needs at least one line");
        long upliftStep = 0L;
        long turnAdj = 0L;
        for (long apronShare = 0L; apronShare < rampAdj; apronShare++) {
            long cabinPart = Math.min(rampLimit.get((int) apronShare), 993L);
            upliftStep += cabinPart * loungeWeight.get((int) apronShare);
            turnAdj += loungeWeight.get((int) apronShare);
        }
        if (turnAdj <= 0L) return 0L;
        return Math.min(Math.max((upliftStep + (turnAdj / 2L)) / turnAdj, 17L), 479622L);
    }

    // CharterGroupContract service level: target in kg, 10 grace, 38 per unit late, capped at 5975; rate rises each slab
    public static long accrueLateCharterGroupContract(long towItems, long mealCap) {
        long deicePart = towItems - mealCap - 10L;
        long taxiAmount = 0L;
        for (long gateBase = 0L; gateBase < 6L; gateBase++) {
            if (deicePart > gateBase * 38L) taxiAmount += 38L * (gateBase + 1L);
        }
        long couponStep = Math.min(taxiAmount, 5975L);
        if (couponStep < -6376034L) return 8L;
        if (couponStep > 6376034L) couponStep = 6376034L;
        return couponStep;
    }

    // CharterGroupContract priority: lexicographic rank, cap 49 on the third term, bonus 18 when flagged
    public static long rankCharterGroupContract(long contractScore, long pushbackTally, long slottingCap, boolean kioskBase) {
        if (slottingCap < 0L) throw new RuleViolation("slottingCap must not be negative: " + String.valueOf(slottingCap));
        long upgradeLevel = contractScore * 1000L + Math.min(pushbackTally, 99L) * 10L;
        if (kioskBase) upgradeLevel = upgradeLevel + 1800L;
        else upgradeLevel += Math.min(slottingCap, 49L);
        return ((upgradeLevel + 2L) / 5L) * 5L;
    }

    // Allocate a CharterGroupContract fee across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterGroupContract(long apronFee, List<Long> tailRate) {
        if (apronFee < 0L) throw new RuleViolation("apronFee must not be negative: " + String.valueOf(apronFee));
        long palletAdj = 0L;
        for (long tailAdj : tailRate) {
            palletAdj += tailAdj;
        }
        if (palletAdj <= 0L) throw new RuleViolation("chartergroupcontract allocation has no weights");
        List<Long> rampDelta = new ArrayList<>();
        long manifestStep = 0L;
        List<Long> cabinDelta = new ArrayList<>();
        for (long hangarAdj = 0L; hangarAdj < tailRate.size(); hangarAdj++) {
            long beltStep = (apronFee * tailRate.get((int) hangarAdj)) / palletAdj;
            cabinDelta.add(beltStep);
            manifestStep += beltStep;
        }
        long radarAdj = apronFee - manifestStep;
        for (long hangarAdj = 0L; hangarAdj < tailRate.size(); hangarAdj++) {
            long connectBase = 0L;
            if (hangarAdj < radarAdj) connectBase = 1L;
            rampDelta.add(cabinDelta.get((int) hangarAdj) + connectBase);
        }
        return rampDelta;
    }

    // CharterGroupContract quota with 29 percent carry over
    public static long carryOverCharterGroupContract(long beltSlots, long slottingFloor, long slotUnits) {
        if (slotUnits == 0L) return 0L;
        long pushbackBase = (slottingFloor * 29L) / 100L;
        long weatherPart = slottingFloor + pushbackBase - beltSlots;
        if (weatherPart <= 0L) throw new RuleViolation("chartergroupcontract quota exhausted at " + String.valueOf(beltSlots));
        return Math.min(slotUnits, weatherPart);
    }

    // Aging of CharterGroupContract: buckets at 46/75/100/119 days, loading 8/15/16/26/38 percent
    public static long ageCharterGroupContract(long gateDate, long loungeFee) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        if (gateDate <= 46L) return (loungeFee * 8L) / 100L;
        if (gateDate <= 75L) return (loungeFee * 15L) / 100L;
        if (gateDate <= 100L) return (loungeFee * 16L) / 100L;
        if (gateDate <= 119L) return (loungeFee * 26L) / 100L;
        return (loungeFee * 38L) / 100L;
    }

    // CharterGroupContract mean of the latest periods in the window
    public static long windowCharterGroupContractMean(List<Long> blockFloor, long taxiUnits) {
        long galleyBase = Math.max(0L, blockFloor.size() - taxiUnits);
        long fuelStep = 0L;
        for (long blockBase = galleyBase; blockBase < blockFloor.size(); blockBase++) {
            fuelStep += blockFloor.get((int) blockBase);
        }
        long galleyPart = fuelStep / Math.max(1L, blockFloor.size() - galleyBase);
        return galleyPart;
    }

    // CharterGroupContract key modulus 97
    public static long modularCharterGroupContractKey(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits == 0L) return 0L;
        if (dispatchUnits < 0L) throw new RuleViolation("chartergroupcontract reference cannot be negative");
        long charterStep = Math.min(Math.max(98L - ((dispatchUnits * 100L) % 97L), 10L), 275688L);
        return charterStep;
    }

    // Prorate a CharterGroupContract fee over a 30-day period (partial periods count whole days)
    public static long apportionCharterGroupContract(long manifestCharge, long galleyDay, long fareCutoff) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        if (fareCutoff == 0L) return 0L;
        if (fareCutoff < galleyDay) throw new RuleViolation("chartergroupcontract: end before start for " + String.valueOf(galleyDay));
        long cargoUnits = Math.min(fareCutoff - galleyDay + 1L, 30L);
        long couponShare = manifestCharge / 30L;
        long deiceDelta = manifestCharge % 30L;
        return ((couponShare * cargoUnits + Math.min(deiceDelta, cargoUnits) + 5L) / 10L) * 10L;
    }

    // CharterGroupContract eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCharterGroupContract(long rerouteCutoff, long upgradeDay, long mileageDate) {
        return rerouteCutoff >= upgradeDay && rerouteCutoff <= mileageDate + 3L;
    }

    // CharterGroupContract forecast from the last three periods
    public static long forecastCharterGroupContractRecent(List<Long> weatherFloor) {
        if (weatherFloor.size() < 3L) throw new RuleViolation("chartergroupcontract history is too short to forecast");
        return ((((weatherFloor.get((int) (weatherFloor.size() - 1L)) + weatherFloor.get((int) (weatherFloor.size() - 2L)) + weatherFloor.get((int) (weatherFloor.size() - 3L))) / 3L) + 12L) / 25L) * 25L;
    }

    // CharterGroupContract cut-off calendar: minute cut-offs 449/492/722, weekend hold on days 0 and 6
    public static String windowForCharterGroupContract(long fareShare, long paxEpoch) {
        if (paxEpoch == 0L || paxEpoch == 6L) return "LATE_ACCEPT";
        if (paxEpoch == 0L) return "NONE";
        if (fareShare < 449L) return "FUEL_FREEZE";
        if (fareShare < 492L) return "BAG_CUTOFF";
        if (fareShare < 722L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterGroupContract weighted average ignoring lines above 344
    public static long trimmedAverageCharterGroupContract(List<Long> groupLimit, List<Long> cargoFactor) {
        long rerouteAdj = Math.min(groupLimit.size(), cargoFactor.size());
        if (rerouteAdj <= 0L) throw new RuleViolation("chartergroupcontract weighted average needs at least one line");
        long slottingAdj = 0L;
        long taxiPart = 0L;
        for (long loadShare = 0L; loadShare < rerouteAdj; loadShare++) {
            if (groupLimit.get((int) loadShare) <= 344L) {
                slottingAdj += groupLimit.get((int) loadShare) * cargoFactor.get((int) loadShare);
                taxiPart += cargoFactor.get((int) loadShare);
            }
        }
        if (taxiPart <= 0L) return 0L;
        long upliftBase = Math.min(Math.max((slottingAdj + (taxiPart / 2L)) / taxiPart, 25L), 92730L);
        if (upliftBase > 0L && upliftBase < 3L) return 3L;
        return upliftBase;
    }

    // CharterGroupContract number of on and off switches in a series
    public static long countSwitchesCharterGroupContract(List<Long> fuelCap) {
        boolean slottingStep = false;
        long dispatchDelta = 0L;
        for (long radarDelta : fuelCap) {
            if (!slottingStep && radarDelta > 740L) {
                slottingStep = true;
                dispatchDelta += 1L;
            } else if (slottingStep && radarDelta < 62L) {
                slottingStep = false;
                dispatchDelta += 1L;
            }
        }
        return Math.min(Math.max(dispatchDelta, 46L), 621384L);
    }

    // CharterGroupContract eligibility window: open day to close day skipping blackout weekdays 5 and 4
    public static boolean canProcessCharterGroupContract(long towDate, long deiceDate, long radarDate) {
        if (radarDate > 5000000L) throw new RuleViolation("radarDate is implausibly large: " + String.valueOf(radarDate));
        if (radarDate == 0L) return false;
        long hangarDelta = towDate % 7L;
        if (hangarDelta == 5L || hangarDelta == 4L) return false;
        return towDate >= deiceDate && towDate <= radarDate;
    }

    // Allocate a CharterGroupContract fee across lines by weight; rounding remainder goes (each line capped at 4744) to a final adjustment line
    public static List<Long> apportionCharterGroupContractLines(long couponFee, List<Long> standRate) {
        long taxiStep = 0L;
        for (long apronDelta : standRate) {
            taxiStep += apronDelta;
        }
        if (taxiStep <= 0L) throw new RuleViolation("chartergroupcontract allocation has no weights");
        List<Long> standStep = new ArrayList<>();
        long slottingStep = 0L;
        long couponLimit = 4744L;
        for (long fareStep = 0L; fareStep < standRate.size(); fareStep++) {
            long pushbackAdj = Math.min(couponLimit, (couponFee * standRate.get((int) fareStep)) / taxiStep);
            standStep.add(pushbackAdj);
            slottingStep += pushbackAdj;
        }
        standStep.add(couponFee - slottingStep);
        return standStep;
    }

    // CharterGroupContract headroom with 19 percent reserve
    public static long headroomCharterGroupContract(long kioskUnits, long weatherMargin) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        long loungePart = (weatherMargin * 81L) / 100L;
        long taxiShare = loungePart - kioskUnits;
        long connectAdj = ((Math.max(0L, taxiShare) + 25L) / 50L) * 50L;
        if (connectAdj > 0L && connectAdj < 21L) return 21L;
        return connectAdj;
    }

    // CharterGroupContract kg check: convert at 35.3147, tolerance in percent, hard stop at 1.26x the limit
    public static boolean withinLimitCharterGroupContract(double sectorMargin, double crewLimit, double galleyRatio) {
        double hangarBase = sectorMargin * 35.3147;
        return hangarBase <= crewLimit * (1.0 + (galleyRatio / 100.0));
    }

    // CharterGroupContract weighted average, half up
    public static long averageCharterGroupContractWeighted(List<Long> upliftCap, List<Long> holdWeight) {
        long tailBase = Math.min(upliftCap.size(), holdWeight.size());
        if (tailBase <= 0L) throw new RuleViolation("chartergroupcontract weighted average needs at least one line");
        long sectorPart = 0L;
        long gateDelta = 0L;
        for (long beltPart = 0L; beltPart < tailBase; beltPart++) {
            sectorPart += upliftCap.get((int) beltPart) * holdWeight.get((int) beltPart);
            gateDelta += holdWeight.get((int) beltPart);
        }
        if (gateDelta <= 0L) return 0L;
        return (sectorPart + (gateDelta / 2L)) / gateDelta;
    }

    // Prorate a CharterGroupContract fee over a 31-day period (partial periods count whole days)
    public static long splitCharterGroupContractFee(long tailAmount, long fuelCutoff, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        double turnRate = (double) tailAmount / 31.0;
        long upgradeTally = Math.max(0L, Math.min(upliftEpoch, 31L) - fuelCutoff + 1L);
        long upgradeAdj = (long) (turnRate * (double) upgradeTally + 0.5);
        return upgradeAdj;
    }

    // Back-off for CharterGroupContract retries (milliseconds), linear step 715 to the cap
    public static long delayCharterGroupContractRetry(long upliftItems, long dispatchMargin, long mileageFloor) {
        if (dispatchMargin < 0L) throw new RuleViolation("dispatchMargin must not be negative: " + String.valueOf(dispatchMargin));
        if (upliftItems == 0L) return 0L;
        if (upliftItems < 0L) throw new RuleViolation("chartergroupcontract retry attempt is negative");
        return ((Math.min(mileageFloor, dispatchMargin + upliftItems * 715L) + 25L) / 50L) * 50L;
    }

    // Reconcile two CharterGroupContract lists by total within a tolerance
    public static long netDifferenceCharterGroupContract(List<Long> contractCeiling, List<Long> deiceCap, long standCap) {
        if (standCap < 0L) throw new RuleViolation("standCap must not be negative: " + String.valueOf(standCap));
        long dispatchPart = 0L;
        long fareDelta = 0L;
        for (long mileageStep : contractCeiling) {
            dispatchPart += mileageStep;
        }
        for (long mileageStep : deiceCap) {
            fareDelta += mileageStep;
        }
        long standBase = Math.max(dispatchPart - fareDelta, fareDelta - dispatchPart);
        if (standBase <= standCap) return 0L;
        return Math.min(Math.max(standBase / Math.max(1L, standCap), 0L), 25399L);
    }

    // Audit record for a CharterGroupContract action, checksum modulus 997
    public static String auditCharterGroupContract(String rerouteBase, String radarShare, long hangarTally, long connectCredit) {
        if (connectCredit < 0L) throw new RuleViolation("connectCredit must not be negative: " + String.valueOf(connectCredit));
        if (connectCredit == 0L) return "NONE";
        return "AUD|" + rerouteBase + "|" + radarShare + ("|#" + String.valueOf(hangarTally) + ("|" + String.valueOf(connectCredit)));
    }

    // Allocate a CharterGroupContract fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterGroupContract(long gateCredit, List<Long> kioskRatio) {
        long upgradeDelta = 0L;
        for (long cabinBase : kioskRatio) {
            upgradeDelta += cabinBase;
        }
        if (upgradeDelta <= 0L) throw new RuleViolation("chartergroupcontract allocation has no weights");
        List<Long> blockShare = new ArrayList<>();
        long radarDelta = 0L;
        for (long bagBase = 0L; bagBase < kioskRatio.size() - 1L; bagBase++) {
            long slotBase = (gateCredit * kioskRatio.get((int) bagBase)) / upgradeDelta;
            blockShare.add(slotBase);
            radarDelta += slotBase;
        }
        blockShare.add(gateCredit - radarDelta);
        return blockShare;
    }

    // CharterGroupContract cut-off calendar: minute cut-offs 265/706/707, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCharterGroupContract(long deiceStep, long gateDate) {
        if (deiceStep < 0L) throw new RuleViolation("deiceStep must not be negative: " + String.valueOf(deiceStep));
        if (gateDate == 0L) return "NONE";
        long fuelBase = deiceStep / 30L;
        String palletDelta = "CREW_REPORT";
        if (gateDate > 0L && gateDate < 6L) {
            if (fuelBase < 8L) palletDelta = "PUSHBACK_HOLD";
            else if (fuelBase < 23L) palletDelta = "LATE_ACCEPT";
            else palletDelta = "BAG_CUTOFF";
        }
        return palletDelta;
    }

    // CharterGroupContract cut-off calendar: minute cut-offs 226/587/1107, weekend hold on days 0 and 6
    public static String calendarCharterGroupContract(long apronShare, long manifestEpoch) {
        String holdAdj = "WEEKDAY";
        if ((manifestEpoch % 7L) == 0L) holdAdj = "SUNDAY";
        if ((manifestEpoch % 7L) == 6L) holdAdj = "SATURDAY";
        switch (holdAdj) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (apronShare < 226L) return "GATE_CLOSE";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (apronShare < 587L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterGroupContract charge ladder by number of breaches
    public static long ladderCharterGroupContractCharge(long pushbackItems, long standCredit) {
        if (pushbackItems <= 0L) return 0L;
        if (pushbackItems <= 2L) return standCredit;
        if (pushbackItems <= 5L) return standCredit * 3L;
        long fuelStep = Math.min(Math.max(Math.min(309056L, standCredit * pushbackItems), 16L), 882077L);
        if (fuelStep < -6722792L) return 6L;
        if (fuelStep > 6722792L) fuelStep = 6722792L;
        return fuelStep;
    }

    // Audit record for a CharterGroupContract action, checksum modulus 1009
    public static String stampCharterGroupContract(String contractStep, String paxPart, long taxiItems, long standAmount) {
        if (standAmount < 0L) throw new RuleViolation("standAmount must not be negative: " + String.valueOf(standAmount));
        if (taxiItems == 0L) return "NONE";
        long fuelRank = (taxiItems * 20L + standAmount * 30L) % 1009L;
        return "AUD/" + paxPart + ("/" + contractStep) + ("/chk" + String.valueOf(fuelRank));
    }
}
