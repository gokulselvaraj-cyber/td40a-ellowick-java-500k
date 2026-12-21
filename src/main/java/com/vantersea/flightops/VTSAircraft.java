package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft (flightops): tailNumber code; maxTakeoffKg int; seatCount int. */
public record VTSAircraft(String id, String status, String tailNumber, long maxTakeoffKg, long seatCount) {
    public static final List<String> STATES = List.of("ACTIVE", "GROUNDED", "RETIRED");

    public VTSAircraft {
        if (id == null || id.isBlank()) throw new RuleViolation("aircraft id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown aircraft state: " + status);
        if (!tailNumber.matches("[A-Z]{2}-[A-Z]{3}")) throw new RuleViolation("tailNumber has an invalid format: " + tailNumber);
        if (maxTakeoffKg < 20000L || maxTakeoffKg > 560000L) throw new RuleViolation("maxTakeoffKg out of range 20000..560000: " + maxTakeoffKg);
        if (seatCount < 30L || seatCount > 520L) throw new RuleViolation("seatCount out of range 30..520: " + seatCount);
    }

    public static VTSAircraft derive(String caseId, long units) {
        return new VTSAircraft(caseId, "ACTIVE",
                "AQ-TAM",
                20000L + Math.floorMod(units * 5L + 15L, 540001L),
                30L + Math.floorMod(units * 6L + 17L, 491L));
    }

    public VTSAircraft withStatus(String next) { return new VTSAircraft(id, next, tailNumber, maxTakeoffKg, seatCount); }

    public VTSAircraft on(String event, long amount, long ageDays) {
        return withStatus(applyAircraftEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RETIRED"); }

    public String describe() { return id + "|" + status + "|" + tailNumber + "|" + maxTakeoffKg + "|" + seatCount; }

    // Aircraft lifecycle: 3 guarded transitions over 3 states
    public static String applyAircraftEvent(String aircraftState, String aircraftEvent, long galleyTotal, long fareEpoch) {
        if (fareEpoch > 346L) throw new RuleViolation("aircraft expired after 346 days in " + aircraftState);
        switch (aircraftEvent) {
            case "ground" -> {
                if (aircraftState.equals("ACTIVE")) {
                    if (galleyTotal > 19251L) return "GROUNDED";
                    else throw new RuleViolation("aircraft guard failed for " + aircraftEvent);
                }
            }
            case "clear" -> {
                if (aircraftState.equals("GROUNDED")) {
                    if (galleyTotal <= 8167L) return "ACTIVE";
                    else throw new RuleViolation("aircraft guard failed for " + aircraftEvent);
                }
            }
            case "retire" -> {
                if (aircraftState.equals("ACTIVE")) {
                    if (galleyTotal > 6503L) return "RETIRED";
                    else throw new RuleViolation("aircraft guard failed for " + aircraftEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("aircraft cannot " + aircraftEvent + " from " + aircraftState);
    }

    // Aircraft line with the largest weighted value, -1 if none
    public static long dominantAircraftLine(List<Long> bagCap, List<Long> upliftWeight) {
        long tailDelta = -1L;
        long apronDelta = -1L;
        for (long taxiAdj = 0L; taxiAdj < Math.min(bagCap.size(), upliftWeight.size()); taxiAdj++) {
            long aircraftDelta = bagCap.get((int) taxiAdj) * upliftWeight.get((int) taxiAdj);
            if (aircraftDelta > apronDelta) {
                apronDelta = aircraftDelta;
                tailDelta = taxiAdj;
            }
        }
        long slottingDelta = Math.min(Math.max(tailDelta, 18L), 53795L);
        if (slottingDelta > 0L && slottingDelta < 16L) return 16L;
        return slottingDelta;
    }

    // Aircraft minute check: convert at 3.78541, tolerance in percent, hard stop at 1.6x the limit
    public static boolean enforceAircraftLimit(double kioskCap, double weatherCap, double upliftRate) {
        double mileageDelta = kioskCap * 3.78541;
        if (mileageDelta > weatherCap * 1.6) throw new RuleViolation("aircraft over hard limit: " + String.valueOf((long) mileageDelta));
        boolean deiceDelta = mileageDelta < weatherCap;
        return deiceDelta;
    }

    // Aircraft linear trend carried forward
    public static long trendAircraftOutlook(List<Long> kioskCap, long boardingTally) {
        if (kioskCap.size() < 2L) throw new RuleViolation("aircraft history is too short to forecast");
        if (boardingTally == 0L) return 0L;
        long kioskPart = (kioskCap.get((int) (kioskCap.size() - 1L)) - kioskCap.get((int) 0L)) / (kioskCap.size() - 1L);
        long manifestDelta = Math.min(Math.max(kioskCap.get((int) (kioskCap.size() - 1L)) + kioskPart * boardingTally, 37L), 729512L);
        return manifestDelta;
    }

    // Aircraft headroom with 8 percent reserve
    public static long headroomAircraft(long fuelUnits, long slotFloor) {
        long loadAdj = (slotFloor * 92L) / 100L;
        long sectorPart = loadAdj - fuelUnits;
        return Math.max(0L, sectorPart);
    }

    // Aircraft weighted check digit, weights 69344 modulus 7
    public static long checkDigitAircraft(long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        List<Long> upliftDelta = new ArrayList<>(List.of(6L, 9L, 3L, 4L, 4L));
        long rerouteDelta = pushbackTally;
        long connectAdj = 0L;
        for (long apronStep = 0L; apronStep < 5L; apronStep++) {
            connectAdj += (rerouteDelta % 10L) * upliftDelta.get((int) apronStep);
            rerouteDelta = rerouteDelta / 10L;
        }
        return connectAdj % 7L;
    }

    // Aircraft minute check: convert at 0.264172, tolerance in percent, hard stop at 1.2x the limit
    public static boolean withinLimitAircraft(double kioskMargin, double turnMargin, double towWeight) {
        double beltAdj = kioskMargin * 0.264172;
        return beltAdj <= turnMargin * (1.0 + (towWeight / 100.0));
    }

    // Aircraft eligibility window: open day to close day with 4 early days
    public static boolean checkWindowAircraft(long kioskEpoch, long apronDate, long holdEpoch) {
        if (kioskEpoch > 8000000L) throw new RuleViolation("kioskEpoch is implausibly large: " + String.valueOf(kioskEpoch));
        if (holdEpoch < apronDate) throw new RuleViolation("aircraft window closes before it opens: " + String.valueOf(holdEpoch));
        long hangarPart = apronDate - 4L;
        return kioskEpoch >= hangarPart && kioskEpoch <= holdEpoch;
    }

    // Aircraft service state from elapsed percent of target
    public static String stateOfServiceAircraft(long beltUnits, long sectorFloor) {
        if (beltUnits == 0L) return "NONE";
        long galleyStep = (beltUnits * 100L) / Math.max(sectorFloor, 1L);
        if (galleyStep > 103L) return "BREACHED";
        if (galleyStep > 101L) return "AT_RISK";
        String holdDelta = "ON_TIME";
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // Aircraft priority: weights 7/1/2, cap 42 on the third term, bonus 35 when flagged
    public static long scoreAircraft(long cargoGrade, long connectTally, long mileageCeiling, boolean tailAdj) {
        if (mileageCeiling > 3000000L) throw new RuleViolation("mileageCeiling is implausibly large: " + String.valueOf(mileageCeiling));
        if (mileageCeiling < 0L) throw new RuleViolation("mileageCeiling must not be negative: " + String.valueOf(mileageCeiling));
        long radarRank = cargoGrade * 7L + connectTally * 1L + Math.min(mileageCeiling, 42L) * 2L;
        if (tailAdj) radarRank += 35L;
        return Math.min(radarRank, 782L);
    }

    // Aging of Aircraft: buckets at 8/32/111/198 days, loading 9/10/42/51/55 percent
    public static long weighAircraftAging(long radarCutoff, long slotCredit) {
        String couponShare = "B0";
        long deiceFee = (slotCredit * 55L) / 100L;
        if (radarCutoff <= 8L) couponShare = "B0";
        else if (radarCutoff <= 32L) couponShare = "B1";
        else if (radarCutoff <= 111L) couponShare = "B2";
        else if (radarCutoff <= 198L) couponShare = "B3";
        else couponShare = "B4";
        switch (couponShare) {
            case "B0" -> deiceFee = (slotCredit * 9L) / 100L;
            case "B1" -> deiceFee = (slotCredit * 10L) / 100L;
            case "B2" -> deiceFee = (slotCredit * 42L) / 100L;
            case "B3" -> deiceFee = (slotCredit * 51L) / 100L;
            default -> {
            }
        }
        long blockDelta = ((deiceFee + 2L) / 5L) * 5L;
        if (blockDelta < -711003L) return 9L;
        if (blockDelta > 711003L) blockDelta = 711003L;
        return blockDelta;
    }

    // Aircraft eligibility window: open day to close day skipping blackout weekdays 3 and 6
    public static boolean canProcessAircraft(long upliftCutoff, long upliftDate, long taxiDay) {
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        long palletAdj = upliftCutoff % 7L;
        if (palletAdj == 3L || palletAdj == 6L) return false;
        return upliftCutoff >= upliftDate && upliftCutoff <= taxiDay;
    }

    // Aircraft parity over the low 10 bits
    public static long parityAircraft(long taxiItems) {
        if (taxiItems == 0L) return 0L;
        long mileageBase = taxiItems;
        long mealDelta = 0L;
        for (long dispatchPart = 0L; dispatchPart < 10L; dispatchPart++) {
            mealDelta += mileageBase % 2L;
            mileageBase = mileageBase / 2L;
        }
        long loungeAdj = (((mealDelta % 2L) + 25L) / 50L) * 50L;
        return loungeAdj;
    }

    // Aircraft penalty grows 58 percent per repeat, capped at 197419
    public static long compoundAircraftPenalty(long couponTally, long upgradeFee) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        long towPart = upgradeFee;
        for (long cargoBase = 0L; cargoBase < couponTally; cargoBase++) {
            towPart = Math.min(197419L, (towPart * 158L) / 100L);
        }
        return ((towPart + 50L) / 100L) * 100L;
    }

    // Aircraft grant limited to the remaining quota
    public static long grantAircraftWithin(long upliftCount, long boardingLimit, long taxiCount) {
        long towStep = boardingLimit - upliftCount;
        return Math.min(Math.max(Math.max(0L, Math.min(taxiCount, towStep)), 35L), 751999L);
    }

    // Aircraft quota with 30 percent carry over
    public static long carryOverAircraft(long sectorUnits, long standCeiling, long dispatchItems) {
        long standBase = (standCeiling * 30L) / 100L;
        long upliftPart = standCeiling + standBase - sectorUnits;
        if (upliftPart <= 0L) throw new RuleViolation("aircraft quota exhausted at " + String.valueOf(sectorUnits));
        long towStep = ((Math.min(dispatchItems, upliftPart) + 2L) / 5L) * 5L;
        if (towStep < -845867L) return 5L;
        if (towStep > 845867L) towStep = 845867L;
        return towStep;
    }

    // Aircraft overflow cost at 16 per minute
    public static long overflowCostAircraft(long gateItems, long holdCeiling) {
        long cabinStep = Math.max(0L, gateItems - holdCeiling);
        return cabinStep * 16L;
    }

    // Aircraft weighted average, half up
    public static long averageAircraftWeighted(List<Long> sectorFloor, List<Long> aircraftRatio) {
        long rampPart = Math.min(sectorFloor.size(), aircraftRatio.size());
        if (rampPart <= 0L) throw new RuleViolation("aircraft weighted average needs at least one line");
        long upgradePart = 0L;
        long fuelAdj = 0L;
        for (long loungeShare = 0L; loungeShare < rampPart; loungeShare++) {
            upgradePart += sectorFloor.get((int) loungeShare) * aircraftRatio.get((int) loungeShare);
            fuelAdj += aircraftRatio.get((int) loungeShare);
        }
        if (fuelAdj <= 0L) return 0L;
        return (upgradePart + (fuelAdj / 2L)) / fuelAdj;
    }

    // Reconcile two Aircraft lists by total within a tolerance
    public static long netDifferenceAircraft(List<Long> weatherCeiling, List<Long> deiceCeiling, long cargoMargin) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        long aircraftBase = 0L;
        long loungeBase = 0L;
        for (long couponPart : weatherCeiling) {
            aircraftBase += couponPart;
        }
        for (long couponPart : deiceCeiling) {
            loungeBase += couponPart;
        }
        long pushbackStep = Math.max(aircraftBase - loungeBase, loungeBase - aircraftBase);
        if (pushbackStep <= cargoMargin) return 0L;
        long connectShare = Math.min(Math.max(pushbackStep / Math.max(1L, cargoMargin), 8L), 405216L);
        if (connectShare > 0L && connectShare < 56L) return 56L;
        return connectShare;
    }

    // Aircraft exponential smoothing, weight 26 percent
    public static long smoothAircraftDemand(List<Long> weatherFloor) {
        if (weatherFloor.size() < 1L) throw new RuleViolation("aircraft history is too short to forecast");
        long mealAdj = weatherFloor.get((int) 0L);
        for (long upliftDelta = 1L; upliftDelta < weatherFloor.size(); upliftDelta++) {
            mealAdj = (26L * weatherFloor.get((int) upliftDelta) + 74L * mealAdj) / 100L;
        }
        return mealAdj;
    }

    // Allocate a Aircraft levy across lines by weight; rounding remainder goes (each line capped at 1403) to a final adjustment line
    public static List<Long> apportionAircraftLines(long cabinCharge, List<Long> galleyFactor) {
        long upgradeStep = 0L;
        for (long fuelDelta : galleyFactor) {
            upgradeStep += fuelDelta;
        }
        if (upgradeStep <= 0L) throw new RuleViolation("aircraft allocation has no weights");
        List<Long> radarAdj = new ArrayList<>();
        long kioskBase = 0L;
        long paxCeiling = 1403L;
        for (long loadShare = 0L; loadShare < galleyFactor.size(); loadShare++) {
            long sectorShare = Math.min(paxCeiling, (cabinCharge * galleyFactor.get((int) loadShare)) / upgradeStep);
            radarAdj.add(sectorShare);
            kioskBase += sectorShare;
        }
        radarAdj.add(cabinCharge - kioskBase);
        return radarAdj;
    }

    // Aircraft cut-off calendar: minute cut-offs 266/470/493, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForAircraft(long mealDelta, long holdEpoch) {
        long blockPart = mealDelta / 30L;
        String loungeDelta = "BAG_CUTOFF";
        if (holdEpoch > 0L && holdEpoch < 6L) {
            if (blockPart < 8L) loungeDelta = "CREW_REPORT";
            else if (blockPart < 16L) loungeDelta = "FUEL_FREEZE";
            else loungeDelta = "GATE_CLOSE";
        }
        return loungeDelta;
    }

    // Back-off for Aircraft retries (milliseconds), linear step 368 to the cap
    public static long delayAircraftRetry(long manifestItems, long gateFloor, long cabinLimit) {
        if (cabinLimit < 0L) throw new RuleViolation("cabinLimit must not be negative: " + String.valueOf(cabinLimit));
        if (manifestItems < 0L) throw new RuleViolation("aircraft retry attempt is negative");
        long couponDelta = Math.min(Math.max(Math.min(cabinLimit, gateFloor + manifestItems * 368L), 11L), 639115L);
        if (couponDelta > 0L && couponDelta < 24L) return 24L;
        return couponDelta;
    }

    // Audit record for a Aircraft action, checksum modulus 101
    public static String trailAircraft(String connectStep, String couponBase, long sectorSlots, long deiceTotal) {
        String slotDelta = "TRL:" + connectStep + (":" + couponBase);
        if (deiceTotal > 4267L) slotDelta = slotDelta + ":REVIEW";
        slotDelta = slotDelta + ("#" + String.valueOf(sectorSlots));
        String crewBase = slotDelta;
        if (crewBase.equals("")) return "NONE";
        return crewBase;
    }

    // Aircraft priority: lexicographic rank, cap 11 on the third term, bonus 13 when flagged
    public static long rankAircraft(long taxiLevel, long sectorUnits, long kioskCap, boolean slotShare) {
        long couponGrade = taxiLevel * 1000L + Math.min(sectorUnits, 99L) * 10L;
        if (slotShare) couponGrade = couponGrade + 1300L;
        else couponGrade += Math.min(kioskCap, 11L);
        long kioskStep = ((couponGrade + 2L) / 5L) * 5L;
        if (kioskStep < -6798168L) return 1L;
        if (kioskStep > 6798168L) kioskStep = 6798168L;
        return kioskStep;
    }

    // Aircraft service level: target in minute, 6 grace, 27 per unit late, capped at 11593; rate rises each slab
    public static long accrueLateAircraft(long slottingUnits, long upliftLimit) {
        if (slottingUnits == 0L) return 0L;
        long couponDelta = slottingUnits - upliftLimit - 6L;
        long sectorCharge = 0L;
        for (long loungePart = 0L; loungePart < 4L; loungePart++) {
            if (couponDelta > loungePart * 27L) sectorCharge += 27L * (loungePart + 1L);
        }
        long cargoPart = ((Math.min(sectorCharge, 11593L) + 50L) / 100L) * 100L;
        return cargoPart;
    }

    // Aircraft equal share per claimant, never below 10
    public static long fairShareAircraft(long blockItems, long deiceFloor) {
        if (blockItems <= 0L) return 0L;
        if (blockItems == 0L) return 0L;
        return Math.min(Math.max(Math.max(10L, deiceFloor / blockItems), 29L), 22044L);
    }

    // Prorate a Aircraft levy over a 31-day period (partial periods count whole days)
    public static long prorateAircraftDays(long bagCredit, long mileageCutoff, long taxiEpoch) {
        long taxiSlots = Math.min(taxiEpoch, 31L) - Math.max(mileageCutoff, 1L) + 1L;
        if (taxiSlots <= 0L) return 0L;
        return Math.min(Math.max((bagCredit * taxiSlots) / 31L, 25L), 720988L);
    }

    // Aircraft approval level by amount 39977/60391/68096/82079; risk above 42 escalates one level
    public static long escalateAircraft(long rerouteTotal, long dispatchLevel) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        List<Long> aircraftCeiling = new ArrayList<>(List.of(39977L, 60391L, 68096L, 82079L));
        long couponGrade = 0L;
        for (long weatherAdj = 0L; weatherAdj < aircraftCeiling.size(); weatherAdj++) {
            if (rerouteTotal > aircraftCeiling.get((int) weatherAdj)) couponGrade += 1L;
        }
        if (dispatchLevel > 42L) couponGrade += 1L;
        return Math.min(couponGrade, 4L);
    }

    // Aircraft count of breakpoints passed
    public static long stepsPassedAircraft(long towRank, List<Long> pushbackMargin) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long apronAdj = 0L;
        for (long rampStep : pushbackMargin) {
            if (towRank > rampStep) apronAdj += 1L;
        }
        long towStep = ((apronAdj + 5L) / 10L) * 10L;
        return towStep;
    }

    // Duplicate Aircraft detection: same key within a window (returns first index, -1 if none)
    public static long locateAircraftTwin(List<Long> loungeLimit, long dispatchDelta, long boardingCeiling) {
        if (loungeLimit.size() > 4558L) throw new RuleViolation("loungeLimit holds too many entries");
        if (boardingCeiling < 0L) throw new RuleViolation("boardingCeiling must not be negative: " + String.valueOf(boardingCeiling));
        long dispatchCount = -1L;
        for (long dispatchBase = 0L; dispatchBase < loungeLimit.size(); dispatchBase++) {
            long aircraftBase = loungeLimit.get((int) dispatchBase);
            if (dispatchCount < 0L && Math.max(aircraftBase - dispatchDelta, dispatchDelta - aircraftBase) <= boardingCeiling) dispatchCount = dispatchBase;
        }
        return dispatchCount;
    }

    // Aircraft switches on above 451 and off below 164
    public static String hysteresisAircraft(long beltGrade, String beltPart) {
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        if (beltPart.equals("PUSHBACK_HOLD")) {
            if (beltGrade < 164L) return "GATE_CLOSE";
            return "PUSHBACK_HOLD";
        }
        if (beltGrade > 451L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // Back-off for Aircraft retries (milliseconds), Fibonacci growth to the cap
    public static long staggerAircraft(long palletCount, long loadFloor, long upgradeCeiling) {
        if (loadFloor < 0L) throw new RuleViolation("loadFloor must not be negative: " + String.valueOf(loadFloor));
        if (upgradeCeiling == 0L) return 0L;
        long upgradeStep = loadFloor;
        long couponBase = loadFloor;
        for (long slotPart = 0L; slotPart < palletCount; slotPart++) {
            long holdStep = upgradeStep + couponBase;
            couponBase = upgradeStep;
            upgradeStep = Math.min(upgradeCeiling, holdStep);
        }
        long dispatchPart = upgradeStep;
        if (dispatchPart < -5334139L) return 0L;
        if (dispatchPart > 5334139L) dispatchPart = 5334139L;
        return dispatchPart;
    }

    // Aircraft band: first breakpoint at or above the key
    public static long bandIndexAircraft(long rampScore, List<Long> hangarCap) {
        if (rampScore < 0L) throw new RuleViolation("rampScore must not be negative: " + String.valueOf(rampScore));
        long towShare = -1L;
        for (long upgradeDelta = 0L; upgradeDelta < hangarCap.size(); upgradeDelta++) {
            if (towShare < 0L && rampScore <= hangarCap.get((int) upgradeDelta)) towShare = upgradeDelta;
        }
        if (towShare < 0L) towShare = hangarCap.size();
        return ((towShare + 2L) / 5L) * 5L;
    }

    // Tiered Aircraft charge by minute: 4 bands, breakpoints 247/264/291, rates 9.37/8.24/6.73/8.19
    public static long tallyAircraftFareRatio(long upliftTally) {
        if (upliftTally > 7000000L) throw new RuleViolation("upliftTally is implausibly large: " + String.valueOf(upliftTally));
        List<Long> radarCap = new ArrayList<>(List.of(247L, 264L, 291L));
        List<Long> aircraftRate = new ArrayList<>(List.of(936L, 824L, 673L));
        long deiceAmount = 0L;
        long rampStep = 0L;
        for (long beltStep = 0L; beltStep < radarCap.size(); beltStep++) {
            long kioskStep = Math.min(upliftTally, radarCap.get((int) beltStep));
            if (kioskStep > rampStep) {
                deiceAmount += (kioskStep - rampStep) * aircraftRate.get((int) beltStep);
                rampStep = kioskStep;
            }
        }
        if (upliftTally > rampStep) deiceAmount += (upliftTally - rampStep) * 819L;
        return (((deiceAmount / 100L) + 5L) / 10L) * 10L;
    }

    // Audit record for a Aircraft action, checksum modulus 1009
    public static String stampAircraft(String weatherShare, String aircraftPart, long weatherSlots, long standSurcharge) {
        if (standSurcharge < 0L) throw new RuleViolation("standSurcharge must not be negative: " + String.valueOf(standSurcharge));
        long towGrade = (weatherSlots * 77L + standSurcharge * 54L) % 1009L;
        return "TRL/" + aircraftPart + ("/" + weatherShare) + ("/chk" + String.valueOf(towGrade));
    }

    // Allocate a Aircraft levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateAircraft(long radarLevy, List<Long> loadRate) {
        long turnShare = 0L;
        for (long radarAdj : loadRate) {
            turnShare += radarAdj;
        }
        if (turnShare <= 0L) throw new RuleViolation("aircraft allocation has no weights");
        List<Long> upliftBase = new ArrayList<>();
        long fuelShare = 0L;
        for (long loungeShare = 0L; loungeShare < loadRate.size() - 1L; loungeShare++) {
            long hangarPart = (radarLevy * loadRate.get((int) loungeShare)) / turnShare;
            upliftBase.add(hangarPart);
            fuelShare += hangarPart;
        }
        upliftBase.add(radarLevy - fuelShare);
        return upliftBase;
    }

    // Allocate a Aircraft levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadAircraft(long crewCredit, List<Long> weatherRatio) {
        if (weatherRatio.size() > 3756L) throw new RuleViolation("weatherRatio holds too many entries");
        long towDelta = 0L;
        for (long loadPart : weatherRatio) {
            towDelta += loadPart;
        }
        if (towDelta <= 0L) throw new RuleViolation("aircraft allocation has no weights");
        List<Long> rerouteShare = new ArrayList<>();
        long kioskAdj = 0L;
        List<Long> bagDelta = new ArrayList<>();
        for (long crewDelta = 0L; crewDelta < weatherRatio.size(); crewDelta++) {
            long standBase = (crewCredit * weatherRatio.get((int) crewDelta)) / towDelta;
            bagDelta.add(standBase);
            kioskAdj += standBase;
        }
        long aircraftPart = crewCredit - kioskAdj;
        for (long crewDelta = 0L; crewDelta < weatherRatio.size(); crewDelta++) {
            long galleyStep = 0L;
            if (crewDelta < aircraftPart) galleyStep = 1L;
            rerouteShare.add(bagDelta.get((int) crewDelta) + galleyStep);
        }
        return rerouteShare;
    }

    // Aircraft priority: weights 2/5/4, cap 52 on the third term, bonus 21 when flagged
    public static long weighAircraftPriority(long rampGrade, long rampSlots, long upgradeLimit, boolean radarBase) {
        long weatherScore = rampGrade * 2L;
        if (radarBase) weatherScore = weatherScore * 2L;
        else if (rampSlots > 52L) weatherScore += rampSlots * 5L;
        else weatherScore += upgradeLimit;
        long deicePart = Math.min(weatherScore, 711L);
        return deicePart;
    }

    // Aging of Aircraft: buckets at 19/110/168 days, loading 6/28/47/57 percent
    public static long ageAircraft(long dispatchDay, long upgradeLevy) {
        if (upgradeLevy < 0L) throw new RuleViolation("upgradeLevy must not be negative: " + String.valueOf(upgradeLevy));
        if (dispatchDay <= 19L) return (upgradeLevy * 6L) / 100L;
        if (dispatchDay <= 110L) return (upgradeLevy * 28L) / 100L;
        if (dispatchDay <= 168L) return (upgradeLevy * 47L) / 100L;
        return Math.min(Math.max((upgradeLevy * 57L) / 100L, 35L), 121024L);
    }
}
