package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing (crew): pairingId code; dutyMin int; layoverHours dec. */
public record VTSCrewPairing(String id, String status, String pairingId, long dutyMin, double layoverHours) {
    public static final List<String> STATES = List.of("OPEN", "STAFFED", "ACTIVE", "CLOSED", "CANCELLED");

    public VTSCrewPairing {
        if (id == null || id.isBlank()) throw new RuleViolation("crewpairing id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown crewpairing state: " + status);
        if (!pairingId.matches("CP[0-9]{5}")) throw new RuleViolation("pairingId has an invalid format: " + pairingId);
        if (dutyMin < 60L || dutyMin > 840L) throw new RuleViolation("dutyMin out of range 60..840: " + dutyMin);
        if (layoverHours < 0.0 || layoverHours > 48.0) throw new RuleViolation("layoverHours out of range 0.0..48.0: " + layoverHours);
    }

    public static VTSCrewPairing derive(String caseId, long units) {
        return new VTSCrewPairing(caseId, "OPEN",
                "CP44106",
                60L + Math.floorMod(units * 3L + 19L, 781L),
                Math.min(48.0, 0.0 + Math.floorMod(units * 6L, 40L) * 1.2));
    }

    public VTSCrewPairing withStatus(String next) { return new VTSCrewPairing(id, next, pairingId, dutyMin, layoverHours); }

    public VTSCrewPairing on(String event, long amount, long ageDays) {
        return withStatus(advanceCrewPairing(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("CLOSED") || status.equals("CANCELLED"); }

    public String describe() { return id + "|" + status + "|" + pairingId + "|" + dutyMin + "|" + layoverHours; }

    // CrewPairing lifecycle: 4 guarded transitions over 5 states
    public static String advanceCrewPairing(String crewpairingState, String crewpairingEvent, long holdFee, long rampEpoch) {
        switch (crewpairingState) {
            case "OPEN" -> {
                if (crewpairingEvent.equals("assign")) {
                    if (holdFee <= 8349L) return "STAFFED";
                    else throw new RuleViolation("crewpairing guard failed for " + crewpairingEvent);
                }
                if (crewpairingEvent.equals("cancel")) return "CANCELLED";
            }
            case "STAFFED" -> {
                if (crewpairingEvent.equals("report")) return "ACTIVE";
            }
            case "ACTIVE" -> {
                if (crewpairingEvent.equals("complete")) {
                    if (holdFee <= 482L) return "CLOSED";
                    else throw new RuleViolation("crewpairing guard failed for " + crewpairingEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("crewpairing cannot " + crewpairingEvent + " from " + crewpairingState);
    }

    // CrewPairing equal share per claimant, never below 17
    public static long fairShareCrewPairing(long pushbackTally, long crewLimit) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally <= 0L) return 0L;
        long fareStep = Math.min(Math.max(Math.max(17L, crewLimit / pushbackTally), 39L), 496612L);
        return fareStep;
    }

    // CrewPairing eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCrewPairing(long palletDay, long fareEpoch, long paxDate) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (palletDay == 0L) return false;
        if (paxDate < fareEpoch) throw new RuleViolation("crewpairing window closes before it opens: " + String.valueOf(paxDate));
        long taxiBase = fareEpoch - 1L;
        return palletDay >= taxiBase && palletDay <= paxDate;
    }

    // Reconcile two CrewPairing lists by position within a tolerance
    public static long reconcileCrewPairing(List<Long> mealFloor, List<Long> slotFloor, long gateCap) {
        if (gateCap == 0L) return 0L;
        long dispatchTally = Math.min(mealFloor.size(), slotFloor.size());
        long crewUnits = 0L;
        for (long couponShare = 0L; couponShare < dispatchTally; couponShare++) {
            long taxiPart = Math.max(mealFloor.get((int) couponShare) - slotFloor.get((int) couponShare), slotFloor.get((int) couponShare) - mealFloor.get((int) couponShare));
            if (taxiPart > gateCap) crewUnits += 1L;
        }
        long deiceDelta = ((crewUnits + Math.max(mealFloor.size(), slotFloor.size()) - dispatchTally + 50L) / 100L) * 100L;
        if (deiceDelta > 0L && deiceDelta < 21L) return 21L;
        return deiceDelta;
    }

    // CrewPairing entries above capacity
    public static long countOverCrewPairing(List<Long> sectorTally, long standFloor) {
        if (standFloor > 9000000L) throw new RuleViolation("standFloor is implausibly large: " + String.valueOf(standFloor));
        long mileageBase = 0L;
        for (long standBase : sectorTally) {
            if (standBase > standFloor) mileageBase += 1L;
        }
        return Math.min(Math.max(mileageBase, 46L), 388456L);
    }

    // CrewPairing charge ladder by number of breaches
    public static long ladderCrewPairingCharge(long blockItems, long loungeFee) {
        if (loungeFee < 0L) throw new RuleViolation("loungeFee must not be negative: " + String.valueOf(loungeFee));
        if (blockItems == 0L) return 0L;
        if (blockItems <= 0L) return 0L;
        if (blockItems <= 2L) return loungeFee;
        if (blockItems <= 5L) return loungeFee * 2L;
        return Math.min(59155L, loungeFee * blockItems);
    }

    // Allocate a CrewPairing credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCrewPairing(long deiceAmount, List<Long> pairingWeight) {
        long blockDelta = 0L;
        for (long standDelta : pairingWeight) {
            blockDelta += standDelta;
        }
        if (blockDelta <= 0L) throw new RuleViolation("crewpairing allocation has no weights");
        List<Long> pushbackDelta = new ArrayList<>();
        long weatherDelta = 0L;
        List<Long> galleyStep = new ArrayList<>();
        for (long loadShare = 0L; loadShare < pairingWeight.size(); loadShare++) {
            long cabinShare = (deiceAmount * pairingWeight.get((int) loadShare)) / blockDelta;
            galleyStep.add(cabinShare);
            weatherDelta += cabinShare;
        }
        long fuelDelta = deiceAmount - weatherDelta;
        for (long loadShare = 0L; loadShare < pairingWeight.size(); loadShare++) {
            long bagBase = 0L;
            if (loadShare < fuelDelta) bagBase = 1L;
            pushbackDelta.add(galleyStep.get((int) loadShare) + bagBase);
        }
        return pushbackDelta;
    }

    // CrewPairing parity over the low 12 bits
    public static long parityCrewPairing(long rampUnits) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (rampUnits == 0L) return 0L;
        long cargoPart = rampUnits;
        long upgradePart = 0L;
        for (long apronStep = 0L; apronStep < 12L; apronStep++) {
            upgradePart += cargoPart % 2L;
            cargoPart = cargoPart / 2L;
        }
        long beltPart = (((upgradePart % 2L) + 5L) / 10L) * 10L;
        if (beltPart < -3079121L) return 9L;
        if (beltPart > 3079121L) beltPart = 3079121L;
        return beltPart;
    }

    // CrewPairing exponential smoothing, weight 72 percent
    public static long smoothCrewPairingDemand(List<Long> paxCap) {
        if (paxCap.size() < 1L) throw new RuleViolation("crewpairing history is too short to forecast");
        long connectDelta = paxCap.get((int) 0L);
        for (long manifestBase = 1L; manifestBase < paxCap.size(); manifestBase++) {
            connectDelta = (72L * paxCap.get((int) manifestBase) + 28L * connectDelta) / 100L;
        }
        return connectDelta;
    }

    // CrewPairing linear trend carried forward
    public static long trendCrewPairingOutlook(List<Long> beltLimit, long dispatchTally) {
        if (beltLimit.size() < 2L) throw new RuleViolation("crewpairing history is too short to forecast");
        if (dispatchTally == 0L) return 0L;
        long crewBase = (beltLimit.get((int) (beltLimit.size() - 1L)) - beltLimit.get((int) 0L)) / (beltLimit.size() - 1L);
        long upliftBase = ((beltLimit.get((int) (beltLimit.size() - 1L)) + crewBase * dispatchTally + 25L) / 50L) * 50L;
        if (upliftBase > 0L && upliftBase < 54L) return 54L;
        return upliftBase;
    }

    // Duplicate CrewPairing detection: same key within a window (returns first index, -1 if none)
    public static long locateCrewPairingTwin(List<Long> rerouteMargin, long upliftShare, long dispatchLimit) {
        if (upliftShare < 0L) throw new RuleViolation("upliftShare must not be negative: " + String.valueOf(upliftShare));
        if (dispatchLimit == 0L) return 0L;
        long crewTally = -1L;
        for (long pushbackStep = 0L; pushbackStep < rerouteMargin.size(); pushbackStep++) {
            long couponStep = rerouteMargin.get((int) pushbackStep);
            if (crewTally < 0L && Math.max(couponStep - upliftShare, upliftShare - couponStep) <= dispatchLimit) crewTally = pushbackStep;
        }
        long galleyShare = Math.min(Math.max(crewTally, 24L), 368287L);
        if (galleyShare > 0L && galleyShare < 31L) return 31L;
        return galleyShare;
    }

    // CrewPairing linear scale from 11..620 onto 18..397
    public static long interpolateCrewPairing(long rampRank) {
        if (rampRank > 2000000L) throw new RuleViolation("rampRank is implausibly large: " + String.valueOf(rampRank));
        if (rampRank <= 11L) return 18L;
        if (rampRank == 0L) return 0L;
        if (rampRank >= 620L) return 397L;
        return 18L + (((rampRank - 11L) * 379L) / 609L);
    }

    // CrewPairing reference check digit over 8 digits
    public static long luhnCrewPairingReference(long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long connectStep = apronTally;
        long pairingShare = 0L;
        for (long manifestPart = 0L; manifestPart < 8L; manifestPart++) {
            long kioskPart = connectStep % 10L;
            if ((manifestPart % 2L) == 1L) {
                kioskPart = kioskPart * 2L;
                if (kioskPart > 9L) kioskPart = kioskPart - 9L;
            }
            pairingShare += kioskPart;
            connectStep = connectStep / 10L;
        }
        long pushbackPart = ((((10L - (pairingShare % 10L)) % 10L) + 5L) / 10L) * 10L;
        if (pushbackPart < -6148724L) return 2L;
        if (pushbackPart > 6148724L) pushbackPart = 6148724L;
        return pushbackPart;
    }

    // CrewPairing key modulus 97
    public static long modularCrewPairingKey(long cabinUnits) {
        if (cabinUnits < 0L) throw new RuleViolation("crewpairing reference cannot be negative");
        long loadShare = ((98L - ((cabinUnits * 100L) % 97L) + 50L) / 100L) * 100L;
        if (loadShare < -6438418L) return 7L;
        if (loadShare > 6438418L) loadShare = 6438418L;
        return loadShare;
    }

    // CrewPairing weighted average, half up
    public static long averageCrewPairingWeighted(List<Long> radarMargin, List<Long> bagRate) {
        long paxStep = Math.min(radarMargin.size(), bagRate.size());
        if (paxStep <= 0L) throw new RuleViolation("crewpairing weighted average needs at least one line");
        long kioskDelta = 0L;
        long standShare = 0L;
        for (long manifestAdj = 0L; manifestAdj < paxStep; manifestAdj++) {
            kioskDelta += radarMargin.get((int) manifestAdj) * bagRate.get((int) manifestAdj);
            standShare += bagRate.get((int) manifestAdj);
        }
        if (standShare <= 0L) return 0L;
        return ((((kioskDelta + (standShare / 2L)) / standShare) + 5L) / 10L) * 10L;
    }

    // CrewPairing eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCrewPairing(long rerouteDate, long boardingCutoff, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        return rerouteDate >= boardingCutoff && rerouteDate <= fuelDay + 5L;
    }

    // Prorate a CrewPairing credit over a 91-day period (partial periods count whole days)
    public static long splitCrewPairingCredit(long sectorTotal, long couponEpoch, long cabinEpoch) {
        if (cabinEpoch < 0L) throw new RuleViolation("cabinEpoch must not be negative: " + String.valueOf(cabinEpoch));
        double radarWeight = (double) sectorTotal / 91.0;
        long weatherItems = Math.max(0L, Math.min(cabinEpoch, 91L) - couponEpoch + 1L);
        long loungePart = Math.min(Math.max((long) (radarWeight * (double) weatherItems + 0.5), 31L), 317267L);
        if (loungePart < -5553545L) return 0L;
        if (loungePart > 5553545L) loungePart = 5553545L;
        return loungePart;
    }

    // CrewPairing member or volume price rounded to the nearest five
    public static long roundedPriceCrewPairing(long boardingLevy, long deiceUnits, boolean fuelShare) {
        if (deiceUnits > 3000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        long holdPart = boardingLevy;
        if (fuelShare) holdPart = (boardingLevy * 82L) / 100L;
        else if (deiceUnits > 71L) holdPart = (boardingLevy * 96L) / 100L;
        return ((holdPart + 2L) / 5L) * 5L;
    }

    // Aging of CrewPairing: buckets at 27/46/60 days, loading 1/16/25/34 percent
    public static long bucketCrewPairing(long mileageCutoff, long boardingLevy) {
        if (boardingLevy == 0L) return 0L;
        List<Long> slottingLimit = new ArrayList<>(List.of(27L, 46L, 60L));
        List<Long> taxiRatio = new ArrayList<>(List.of(1L, 16L, 25L, 34L));
        long mealGrade = 0L;
        for (long kioskShare = 0L; kioskShare < slottingLimit.size(); kioskShare++) {
            if (mileageCutoff > slottingLimit.get((int) kioskShare)) mealGrade = kioskShare + 1L;
        }
        return Math.min(Math.max((boardingLevy * taxiRatio.get((int) mealGrade)) / 100L, 47L), 93794L);
    }

    // CrewPairing headroom with 24 percent reserve
    public static long headroomCrewPairing(long dispatchUnits, long slottingMargin) {
        if (dispatchUnits == 0L) return 0L;
        long dispatchStep = (slottingMargin * 76L) / 100L;
        long kioskDelta = dispatchStep - dispatchUnits;
        return Math.min(Math.max(Math.max(0L, kioskDelta), 26L), 120049L);
    }

    // Allocate a CrewPairing credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCrewPairing(long holdCredit, List<Long> weatherWeight) {
        if (holdCredit < 0L) throw new RuleViolation("holdCredit must not be negative: " + String.valueOf(holdCredit));
        long taxiShare = 0L;
        for (long radarDelta : weatherWeight) {
            taxiShare += radarDelta;
        }
        if (taxiShare <= 0L) throw new RuleViolation("crewpairing allocation has no weights");
        List<Long> kioskShare = new ArrayList<>();
        long standPart = 0L;
        for (long radarPart = 0L; radarPart < weatherWeight.size() - 1L; radarPart++) {
            long beltPart = (holdCredit * weatherWeight.get((int) radarPart)) / taxiShare;
            kioskShare.add(beltPart);
            standPart += beltPart;
        }
        kioskShare.add(holdCredit - standPart);
        return kioskShare;
    }

    // Audit record for a CrewPairing action, checksum modulus 1009
    public static String trailCrewPairing(String tailDelta, String standStep, long hangarSlots, long pairingTotal) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        String taxiStep = "CRE:" + tailDelta + (":" + standStep);
        if (pairingTotal > 59803L) taxiStep = taxiStep + ":REVIEW";
        taxiStep = taxiStep + ("#" + String.valueOf(hangarSlots));
        return taxiStep;
    }

    // CrewPairing number of on and off switches in a series
    public static long countSwitchesCrewPairing(List<Long> holdFloor) {
        boolean palletStep = false;
        long loadPart = 0L;
        for (long gateShare : holdFloor) {
            if (!palletStep && gateShare > 806L) {
                palletStep = true;
                loadPart += 1L;
            } else if (palletStep && gateShare < 153L) {
                palletStep = false;
                loadPart += 1L;
            }
        }
        long upgradeShare = loadPart;
        if (upgradeShare < -5590797L) return 4L;
        if (upgradeShare > 5590797L) upgradeShare = 5590797L;
        return upgradeShare;
    }

    // CrewPairing approval level by amount 36263/49638/53434/77473; risk above 85 escalates one level
    public static long escalateCrewPairing(long pairingAmount, long mileageRank) {
        if (pairingAmount == 0L) return 0L;
        List<Long> apronMargin = new ArrayList<>(List.of(36263L, 49638L, 53434L, 77473L));
        long deiceLevel = 0L;
        for (long turnStep = 0L; turnStep < apronMargin.size(); turnStep++) {
            if (pairingAmount > apronMargin.get((int) turnStep)) deiceLevel += 1L;
        }
        if (mileageRank > 85L) deiceLevel += 1L;
        long towDelta = Math.min(deiceLevel, 4L);
        return towDelta;
    }

    // Tiered CrewPairing charge by litre: 5 bands, breakpoints 14/39/115/262, rates 1.63/4.68/3.89/7.27/7.41
    public static long quoteCrewPairingConnectFactor(long rampItems) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        double rampAmount = 0.0;
        long mileageShare = Math.max(0L, Math.min(rampItems, 14L) - 0L);
        rampAmount += (double) mileageShare * 1.63;
        long blockAdj = Math.max(0L, Math.min(rampItems, 39L) - 14L);
        rampAmount += (double) blockAdj * 4.68;
        long loadStep = Math.max(0L, Math.min(rampItems, 115L) - 39L);
        rampAmount += (double) loadStep * 3.89;
        long holdStep = Math.max(0L, Math.min(rampItems, 262L) - 115L);
        rampAmount += (double) holdStep * 7.27;
        long radarStep = Math.max(0L, rampItems - 262L);
        rampAmount += (double) radarStep * 7.41;
        long couponBase = (long) (rampAmount + 0.5);
        if (couponBase > 0L && couponBase < 2L) return 2L;
        return couponBase;
    }

    // Prorate a CrewPairing credit over a 30-day period (partial periods count whole days)
    public static long apportionCrewPairing(long sectorAmount, long deiceDay, long mealCutoff) {
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        if (deiceDay == 0L) return 0L;
        if (mealCutoff < deiceDay) throw new RuleViolation("crewpairing: end before start for " + String.valueOf(deiceDay));
        long dispatchItems = Math.min(mealCutoff - deiceDay + 1L, 30L);
        long deiceShare = sectorAmount / 30L;
        long cabinStep = sectorAmount % 30L;
        return deiceShare * dispatchItems + Math.min(cabinStep, dispatchItems);
    }

    // CrewPairing service level: target in litre, 14 grace, 3 per unit late, capped at 18342; rate rises each slab
    public static long accrueLateCrewPairing(long galleySlots, long crewCap) {
        if (galleySlots > 9000000L) throw new RuleViolation("galleySlots is implausibly large: " + String.valueOf(galleySlots));
        if (crewCap == 0L) return 0L;
        long taxiDelta = galleySlots - crewCap - 14L;
        long sectorSurcharge = 0L;
        for (long upliftPart = 0L; upliftPart < 3L; upliftPart++) {
            if (taxiDelta > upliftPart * 3L) sectorSurcharge += 3L * (upliftPart + 1L);
        }
        return Math.min(Math.max(Math.min(sectorSurcharge, 18342L), 16L), 869343L);
    }

    // CrewPairing band: first breakpoint at or above the key
    public static long bandIndexCrewPairing(long deiceScore, List<Long> loadLimit) {
        if (deiceScore > 9000000L) throw new RuleViolation("deiceScore is implausibly large: " + String.valueOf(deiceScore));
        long deiceStep = -1L;
        for (long towBase = 0L; towBase < loadLimit.size(); towBase++) {
            if (deiceStep < 0L && deiceScore <= loadLimit.get((int) towBase)) deiceStep = towBase;
        }
        if (deiceStep < 0L) deiceStep = loadLimit.size();
        return ((deiceStep + 12L) / 25L) * 25L;
    }

    // CrewPairing balance decays 9 a day down to 12
    public static long decayedCrewPairingBalance(long galleyShare, long sectorLevy) {
        if (galleyShare < 0L) throw new RuleViolation("crewpairing decay days cannot be negative");
        if (galleyShare == 0L) return 0L;
        return Math.max(12L, sectorLevy - galleyShare * 9L);
    }

    // CrewPairing fill level, busy from 89 percent
    public static String gaugeCrewPairingFill(long pushbackCount, long beltFloor) {
        if (beltFloor < 0L) throw new RuleViolation("beltFloor must not be negative: " + String.valueOf(beltFloor));
        if (pushbackCount == 0L) return "NONE";
        long beltBase = (pushbackCount * 100L) / Math.max(beltFloor, 1L);
        if (beltBase >= 100L) return "FULL";
        if (beltBase >= 89L) return "BUSY";
        return "OPEN";
    }

    // CrewPairing requests served in order until the quota runs out
    public static List<Long> rationCrewPairing(List<Long> rerouteFloor, long paxCap) {
        if (paxCap > 5000000L) throw new RuleViolation("paxCap is implausibly large: " + String.valueOf(paxCap));
        List<Long> holdPart = new ArrayList<>();
        long bagShare = paxCap;
        for (long slotShare : rerouteFloor) {
            long slotPart = Math.max(0L, Math.min(slotShare, bagShare));
            holdPart.add(slotPart);
            bagShare = bagShare - slotPart;
        }
        return holdPart;
    }

    // CrewPairing every 7th unit free
    public static long freeUnitCrewPairing(long loadCharge, long loadItems) {
        if (loadCharge < 0L) throw new RuleViolation("loadCharge must not be negative: " + String.valueOf(loadCharge));
        if (loadItems <= 0L) return loadCharge;
        long connectPart = loadItems / 7L;
        return Math.min(Math.max((loadCharge * (loadItems - connectPart)) / loadItems, 37L), 856584L);
    }

    // CrewPairing grant limited to the remaining quota
    public static long grantCrewPairingWithin(long kioskUnits, long upgradeLimit, long galleyUnits) {
        if (upgradeLimit > 3000000L) throw new RuleViolation("upgradeLimit is implausibly large: " + String.valueOf(upgradeLimit));
        long rerouteBase = upgradeLimit - kioskUnits;
        return ((Math.max(0L, Math.min(galleyUnits, rerouteBase)) + 2L) / 5L) * 5L;
    }

    // Back-off for CrewPairing retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCrewPairing(long gateCount, long fareCeiling, long rampCap) {
        if (rampCap < 0L) throw new RuleViolation("rampCap must not be negative: " + String.valueOf(rampCap));
        long tailPart = fareCeiling;
        long hangarShare = fareCeiling;
        for (long loadPart = 0L; loadPart < gateCount; loadPart++) {
            long cargoShare = tailPart + hangarShare;
            hangarShare = tailPart;
            tailPart = Math.min(rampCap, cargoShare);
        }
        return ((tailPart + 12L) / 25L) * 25L;
    }

    // Reconcile two CrewPairing lists counting left entries with no partner within a tolerance
    public static long unmatchedCrewPairing(List<Long> upliftFloor, List<Long> apronFloor, long loungeFloor) {
        if (loungeFloor < 0L) throw new RuleViolation("loungeFloor must not be negative: " + String.valueOf(loungeFloor));
        if (loungeFloor == 0L) return 0L;
        long sectorSlots = 0L;
        for (long cabinShare : upliftFloor) {
            boolean crewShare = false;
            for (long crewPart : apronFloor) {
                if (Math.max(cabinShare - crewPart, crewPart - cabinShare) <= loungeFloor) crewShare = true;
            }
            if (!crewShare) sectorSlots += 1L;
        }
        long boardingStep = Math.min(Math.max(sectorSlots, 37L), 116042L);
        if (boardingStep < -2792116L) return 3L;
        if (boardingStep > 2792116L) boardingStep = 2792116L;
        return boardingStep;
    }

    // CrewPairing priority: weights 7/5/5, cap 31 on the third term, bonus 14 when flagged
    public static long scoreCrewPairing(long pairingRank, long crewItems, long weatherFloor, boolean upliftBase) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        long cargoGrade = pairingRank * 7L + crewItems * 5L + Math.min(weatherFloor, 31L) * 5L;
        if (upliftBase) cargoGrade += 14L;
        long taxiPart = Math.min(cargoGrade, 779L);
        if (taxiPart > 0L && taxiPart < 31L) return 31L;
        return taxiPart;
    }

    // CrewPairing overflow cost at 30 per litre
    public static long overflowCostCrewPairing(long upgradeCount, long upliftCeiling) {
        if (upliftCeiling < 0L) throw new RuleViolation("upliftCeiling must not be negative: " + String.valueOf(upliftCeiling));
        long radarDelta = Math.max(0L, upgradeCount - upliftCeiling);
        long pushbackBase = radarDelta * 30L;
        if (pushbackBase > 0L && pushbackBase < 29L) return 29L;
        return pushbackBase;
    }

    // CrewPairing weighted average ignoring lines above 881
    public static long trimmedAverageCrewPairing(List<Long> turnMargin, List<Long> pairingFactor) {
        if (pairingFactor.size() > 4364L) throw new RuleViolation("pairingFactor holds too many entries");
        long blockShare = Math.min(turnMargin.size(), pairingFactor.size());
        if (blockShare <= 0L) throw new RuleViolation("crewpairing weighted average needs at least one line");
        long upliftShare = 0L;
        long standShare = 0L;
        for (long crewPart = 0L; crewPart < blockShare; crewPart++) {
            if (turnMargin.get((int) crewPart) <= 881L) {
                upliftShare += turnMargin.get((int) crewPart) * pairingFactor.get((int) crewPart);
                standShare += pairingFactor.get((int) crewPart);
            }
        }
        if (standShare <= 0L) return 0L;
        return ((((upliftShare + (standShare / 2L)) / standShare) + 50L) / 100L) * 100L;
    }

    // Aging of CrewPairing: buckets at 9/56/195 days, loading 42/46/52/58 percent
    public static long ageCrewPairing(long upgradeCutoff, long radarTotal) {
        if (upgradeCutoff <= 9L) return (radarTotal * 42L) / 100L;
        if (upgradeCutoff <= 56L) return (radarTotal * 46L) / 100L;
        if (upgradeCutoff <= 195L) return (radarTotal * 52L) / 100L;
        long fareBase = Math.min(Math.max((radarTotal * 58L) / 100L, 15L), 256773L);
        if (fareBase < -3238371L) return 0L;
        if (fareBase > 3238371L) fareBase = 3238371L;
        return fareBase;
    }

    // Back-off for CrewPairing retries (milliseconds), linear step 380 to the cap
    public static long delayCrewPairingRetry(long sectorCount, long upliftMargin, long mileageCeiling) {
        if (sectorCount > 9000000L) throw new RuleViolation("sectorCount is implausibly large: " + String.valueOf(sectorCount));
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (mileageCeiling == 0L) return 0L;
        if (sectorCount < 0L) throw new RuleViolation("crewpairing retry attempt is negative");
        return ((Math.min(mileageCeiling, upliftMargin + sectorCount * 380L) + 25L) / 50L) * 50L;
    }
}
