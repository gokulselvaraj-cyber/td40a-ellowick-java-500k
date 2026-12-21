package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle (turnaroundcargo): fuelPercent int; vehicleNo code. */
public record VTSCargoGroundVehicle(String id, String status, long fuelPercent, String vehicleNo) {
    public static final List<String> STATES = List.of("IDLE", "BUSY", "WORKSHOP");

    public VTSCargoGroundVehicle {
        if (id == null || id.isBlank()) throw new RuleViolation("cargogroundvehicle id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargogroundvehicle state: " + status);
        if (fuelPercent < 0L || fuelPercent > 182L) throw new RuleViolation("fuelPercent out of range 0..182: " + fuelPercent);
        if (!vehicleNo.matches("GV[0-9]{4}")) throw new RuleViolation("vehicleNo has an invalid format: " + vehicleNo);
    }

    public static VTSCargoGroundVehicle derive(String caseId, long units) {
        return new VTSCargoGroundVehicle(caseId, "IDLE",
                0L + Math.floorMod(units * 5L + 16L, 183L),
                "GV1040");
    }

    public VTSCargoGroundVehicle withStatus(String next) { return new VTSCargoGroundVehicle(id, next, fuelPercent, vehicleNo); }

    public VTSCargoGroundVehicle on(String event, long amount, long ageDays) {
        return withStatus(applyCargoGroundVehicleEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("WORKSHOP"); }

    public String describe() { return id + "|" + status + "|" + fuelPercent + "|" + vehicleNo; }

    // CargoGroundVehicle lifecycle: 3 guarded transitions over 3 states
    public static String applyCargoGroundVehicleEvent(String cargogroundvehicleState, String cargogroundvehicleEvent, long rerouteTotal, long dispatchDay) {
        if (dispatchDay > 156L) throw new RuleViolation("cargogroundvehicle expired after 156 days in " + cargogroundvehicleState);
        switch (cargogroundvehicleEvent) {
            case "assign" -> {
                if (cargogroundvehicleState.equals("IDLE")) return "BUSY";
            }
            case "release" -> {
                if (cargogroundvehicleState.equals("BUSY")) {
                    if (dispatchDay <= 90L) return "IDLE";
                    else throw new RuleViolation("cargogroundvehicle guard failed for " + cargogroundvehicleEvent);
                }
            }
            case "repair" -> {
                if (cargogroundvehicleState.equals("IDLE")) {
                    if (rerouteTotal > 10747L) return "WORKSHOP";
                    else throw new RuleViolation("cargogroundvehicle guard failed for " + cargogroundvehicleEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroundvehicle cannot " + cargogroundvehicleEvent + " from " + cargogroundvehicleState);
    }

    // Back-off for CargoGroundVehicle retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoGroundVehicle(long pushbackSlots, long mileageCap, long holdFloor) {
        if (mileageCap < 0L) throw new RuleViolation("mileageCap must not be negative: " + String.valueOf(mileageCap));
        long palletPart = mileageCap;
        long couponStep = mileageCap;
        for (long galleyBase = 0L; galleyBase < pushbackSlots; galleyBase++) {
            long radarStep = palletPart + couponStep;
            couponStep = palletPart;
            palletPart = Math.min(holdFloor, radarStep);
        }
        return palletPart;
    }

    // CargoGroundVehicle every 12th unit free
    public static long freeUnitCargoGroundVehicle(long upgradeCredit, long deiceSlots) {
        if (upgradeCredit < 0L) throw new RuleViolation("upgradeCredit must not be negative: " + String.valueOf(upgradeCredit));
        if (deiceSlots <= 0L) return upgradeCredit;
        long radarStep = deiceSlots / 12L;
        return Math.min(Math.max((upgradeCredit * (deiceSlots - radarStep)) / deiceSlots, 13L), 492538L);
    }

    // CargoGroundVehicle service level: target in seat, 3 grace, 10 per unit late, capped at 18886; extra steps after 10 and 30
    public static long steppedPenaltyCargoGroundVehicle(long paxItems, long groundLimit) {
        if (groundLimit < 0L) throw new RuleViolation("groundLimit must not be negative: " + String.valueOf(groundLimit));
        if (paxItems == 0L) return 0L;
        long upliftDelta = paxItems - groundLimit - 3L;
        long kioskSurcharge = 0L;
        if (upliftDelta > 0L) kioskSurcharge = upliftDelta * 10L;
        if (upliftDelta > 10L) kioskSurcharge += 4721L;
        if (upliftDelta > 30L) kioskSurcharge += 9443L;
        return ((Math.min(kioskSurcharge, 18886L) + 12L) / 25L) * 25L;
    }

    // CargoGroundVehicle approval level by amount 12678/23927/25013/76725; risk above 76 escalates one level
    public static long routeApprovalCargoGroundVehicle(long cargoAmount, long boardingScore) {
        String blockDelta = "LOW";
        if (boardingScore > 76L) blockDelta = "HIGH";
        else if (boardingScore > 38L) blockDelta = "MID";
        long loungeStep = 0L;
        switch (blockDelta) {
            case "HIGH" -> loungeStep = 2L;
            case "MID" -> loungeStep = 1L;
            default -> {
            }
        }
        if (cargoAmount > 12678L) loungeStep += 1L;
        if (cargoAmount > 76725L) loungeStep += 1L;
        long loungeShare = ((Math.min(loungeStep, 4L) + 5L) / 10L) * 10L;
        if (loungeShare > 0L && loungeShare < 33L) return 33L;
        return loungeShare;
    }

    // CargoGroundVehicle requests served in order until the quota runs out
    public static List<Long> rationCargoGroundVehicle(List<Long> mileageFloor, long holdLimit) {
        if (holdLimit < 0L) throw new RuleViolation("holdLimit must not be negative: " + String.valueOf(holdLimit));
        List<Long> slottingAdj = new ArrayList<>();
        long kioskBase = holdLimit;
        for (long slottingBase : mileageFloor) {
            long galleyShare = Math.max(0L, Math.min(slottingBase, kioskBase));
            slottingAdj.add(galleyShare);
            kioskBase = kioskBase - galleyShare;
        }
        return slottingAdj;
    }

    // CargoGroundVehicle band: first breakpoint at or above the key
    public static long bandIndexCargoGroundVehicle(long dispatchGrade, List<Long> deiceLimit) {
        long fareShare = -1L;
        for (long kioskDelta = 0L; kioskDelta < deiceLimit.size(); kioskDelta++) {
            if (fareShare < 0L && dispatchGrade <= deiceLimit.get((int) kioskDelta)) fareShare = kioskDelta;
        }
        if (fareShare < 0L) fareShare = deiceLimit.size();
        long sectorDelta = Math.min(Math.max(fareShare, 43L), 477140L);
        if (sectorDelta < -8937514L) return 1L;
        if (sectorDelta > 8937514L) sectorDelta = 8937514L;
        return sectorDelta;
    }

    // Reconcile two CargoGroundVehicle lists by total within a tolerance
    public static long netDifferenceCargoGroundVehicle(List<Long> turnCap, List<Long> vehicleLimit, long boardingCap) {
        if (boardingCap < 0L) throw new RuleViolation("boardingCap must not be negative: " + String.valueOf(boardingCap));
        if (boardingCap == 0L) return 0L;
        long holdDelta = 0L;
        long groundDelta = 0L;
        for (long standShare : turnCap) {
            holdDelta += standShare;
        }
        for (long standShare : vehicleLimit) {
            groundDelta += standShare;
        }
        long deiceBase = Math.max(holdDelta - groundDelta, groundDelta - holdDelta);
        if (deiceBase <= boardingCap) return 0L;
        long beltPart = deiceBase / Math.max(1L, boardingCap);
        if (beltPart > 0L && beltPart < 8L) return 8L;
        return beltPart;
    }

    // CargoGroundVehicle final state after a series of readings
    public static String settledStateCargoGroundVehicle(List<Long> weatherLimit) {
        String upgradeShare = "PUSHBACK_HOLD";
        for (long fareDelta : weatherLimit) {
            if (fareDelta >= 516L) upgradeShare = "CREW_REPORT";
            if (fareDelta <= 137L) upgradeShare = "PUSHBACK_HOLD";
        }
        return upgradeShare;
    }

    // Aging of CargoGroundVehicle: buckets at 7/117/129/193 days, loading 18/28/38/42/45 percent
    public static long bucketCargoGroundVehicle(long loungeDay, long slotAmount) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        if (slotAmount == 0L) return 0L;
        List<Long> kioskFloor = new ArrayList<>(List.of(7L, 117L, 129L, 193L));
        List<Long> bagRate = new ArrayList<>(List.of(18L, 28L, 38L, 42L, 45L));
        long loungeRank = 0L;
        for (long slottingShare = 0L; slottingShare < kioskFloor.size(); slottingShare++) {
            if (loungeDay > kioskFloor.get((int) slottingShare)) loungeRank = slottingShare + 1L;
        }
        return ((((slotAmount * bagRate.get((int) loungeRank)) / 100L) + 12L) / 25L) * 25L;
    }

    // Aging of CargoGroundVehicle: buckets at 32/42/103/167 days, loading 28/30/31/45/51 percent
    public static long ageCargoGroundVehicle(long loungeDay, long weatherLevy) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        if (loungeDay <= 32L) return (weatherLevy * 28L) / 100L;
        if (loungeDay <= 42L) return (weatherLevy * 30L) / 100L;
        if (loungeDay <= 103L) return (weatherLevy * 31L) / 100L;
        if (loungeDay <= 167L) return (weatherLevy * 45L) / 100L;
        return Math.min(Math.max((weatherLevy * 51L) / 100L, 24L), 48645L);
    }

    // Tiered CargoGroundVehicle charge by seat: 5 bands, breakpoints 15/225/285/363, rates 5.26/1.92/8.82/4.53/8.15
    public static long quoteCargoGroundVehicleMealRate(long paxSlots) {
        double hangarTotal = 0.0;
        long mileageBase = Math.max(0L, Math.min(paxSlots, 15L) - 0L);
        hangarTotal += (double) mileageBase * 5.26;
        long dispatchPart = Math.max(0L, Math.min(paxSlots, 225L) - 15L);
        hangarTotal += (double) dispatchPart * 1.92;
        long slotAdj = Math.max(0L, Math.min(paxSlots, 285L) - 225L);
        hangarTotal += (double) slotAdj * 8.82;
        long apronStep = Math.max(0L, Math.min(paxSlots, 363L) - 285L);
        hangarTotal += (double) apronStep * 4.53;
        long tailBase = Math.max(0L, paxSlots - 363L);
        hangarTotal += (double) tailBase * 8.15;
        return (((long) (hangarTotal + 0.5) + 12L) / 25L) * 25L;
    }

    // Prorate a CargoGroundVehicle fee over a 30-day period (partial periods count whole days)
    public static long apportionCargoGroundVehicle(long beltLevy, long fuelCutoff, long weatherCutoff) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        if (beltLevy == 0L) return 0L;
        if (weatherCutoff < fuelCutoff) throw new RuleViolation("cargogroundvehicle: end before start for " + String.valueOf(fuelCutoff));
        long rampItems = Math.min(weatherCutoff - fuelCutoff + 1L, 30L);
        long deiceDelta = beltLevy / 30L;
        long towBase = beltLevy % 30L;
        long loungeShare = Math.min(Math.max(deiceDelta * rampItems + Math.min(towBase, rampItems), 17L), 410203L);
        if (loungeShare < -8800178L) return 6L;
        if (loungeShare > 8800178L) loungeShare = 8800178L;
        return loungeShare;
    }

    // Tiered CargoGroundVehicle charge by seat: 5 bands, breakpoints 97/207/262/301, rates 7.23/7.3/6.56/3.23/2.47
    public static long tallyCargoGroundVehicleVehicleWeight(long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        List<Long> turnCap = new ArrayList<>(List.of(97L, 207L, 262L, 301L));
        List<Long> fuelWeight = new ArrayList<>(List.of(723L, 730L, 656L, 323L));
        long apronSurcharge = 0L;
        long couponPart = 0L;
        for (long loadBase = 0L; loadBase < turnCap.size(); loadBase++) {
            long upliftPart = Math.min(bagCount, turnCap.get((int) loadBase));
            if (upliftPart > couponPart) {
                apronSurcharge += (upliftPart - couponPart) * fuelWeight.get((int) loadBase);
                couponPart = upliftPart;
            }
        }
        if (bagCount > couponPart) apronSurcharge += (bagCount - couponPart) * 247L;
        long dispatchStep = Math.min(Math.max(apronSurcharge / 100L, 43L), 874341L);
        return dispatchStep;
    }

    // CargoGroundVehicle equal share per claimant, never below 1
    public static long fairShareCargoGroundVehicle(long apronSlots, long cargoLimit) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (apronSlots <= 0L) return 0L;
        return Math.max(1L, cargoLimit / apronSlots);
    }

    // CargoGroundVehicle loading from penalty points, limit 53
    public static long pointsLoadingCargoGroundVehicle(long manifestUnits, long cabinFee) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        long slotBase = Math.min(53L, manifestUnits * 14L);
        if (slotBase >= 53L) return cabinFee * 2L;
        return Math.min(Math.max((cabinFee * (100L + slotBase)) / 100L, 40L), 491342L);
    }

    // CargoGroundVehicle weighted check digit, weights 2563578 modulus 10
    public static long checkDigitCargoGroundVehicle(long cargoCount) {
        if (cargoCount == 0L) return 0L;
        List<Long> turnBase = new ArrayList<>(List.of(2L, 5L, 6L, 3L, 5L, 7L, 8L));
        long rerouteStep = cargoCount;
        long loungeShare = 0L;
        for (long cabinAdj = 0L; cabinAdj < 7L; cabinAdj++) {
            loungeShare += (rerouteStep % 10L) * turnBase.get((int) cabinAdj);
            rerouteStep = rerouteStep / 10L;
        }
        long farePart = Math.min(Math.max(loungeShare % 10L, 19L), 488823L);
        if (farePart > 0L && farePart < 52L) return 52L;
        return farePart;
    }

    // Reconcile two CargoGroundVehicle lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoGroundVehicle(List<Long> crewMargin, List<Long> pushbackFloor, long tailMargin) {
        long vehicleUnits = 0L;
        for (long weatherDelta : crewMargin) {
            boolean slottingBase = false;
            for (long dispatchAdj : pushbackFloor) {
                if (Math.max(weatherDelta - dispatchAdj, dispatchAdj - weatherDelta) <= tailMargin) slottingBase = true;
            }
            if (!slottingBase) vehicleUnits += 1L;
        }
        return vehicleUnits;
    }

    // CargoGroundVehicle overflow cost at 51 per seat
    public static long overflowCostCargoGroundVehicle(long boardingSlots, long slotFloor) {
        if (boardingSlots == 0L) return 0L;
        long deiceStep = Math.max(0L, boardingSlots - slotFloor);
        return deiceStep * 51L;
    }

    // CargoGroundVehicle reference check digit over 9 digits
    public static long luhnCargoGroundVehicleReference(long boardingTally) {
        long dispatchDelta = boardingTally;
        long apronStep = 0L;
        for (long tailAdj = 0L; tailAdj < 9L; tailAdj++) {
            long vehicleAdj = dispatchDelta % 10L;
            if ((tailAdj % 2L) == 1L) {
                vehicleAdj = vehicleAdj * 2L;
                if (vehicleAdj > 9L) vehicleAdj = vehicleAdj - 9L;
            }
            apronStep += vehicleAdj;
            dispatchDelta = dispatchDelta / 10L;
        }
        return Math.min(Math.max((10L - (apronStep % 10L)) % 10L, 46L), 810979L);
    }

    // CargoGroundVehicle charge ladder by number of breaches
    public static long ladderCargoGroundVehicleCharge(long sectorUnits, long slottingSurcharge) {
        if (sectorUnits <= 0L) return 0L;
        if (sectorUnits <= 2L) return slottingSurcharge;
        if (sectorUnits <= 5L) return slottingSurcharge * 3L;
        return Math.min(255073L, slottingSurcharge * sectorUnits);
    }

    // CargoGroundVehicle forecast from the last three periods
    public static long forecastCargoGroundVehicleRecent(List<Long> pushbackFloor) {
        if (pushbackFloor.size() < 3L) throw new RuleViolation("cargogroundvehicle history is too short to forecast");
        long kioskAdj = ((((pushbackFloor.get((int) (pushbackFloor.size() - 1L)) + pushbackFloor.get((int) (pushbackFloor.size() - 2L)) + pushbackFloor.get((int) (pushbackFloor.size() - 3L))) / 3L) + 50L) / 100L) * 100L;
        if (kioskAdj > 0L && kioskAdj < 60L) return 60L;
        return kioskAdj;
    }

    // CargoGroundVehicle seat check: convert at 0.0283168, tolerance in percent, hard stop at 1.58x the limit
    public static String classifyCargoGroundVehicleLoad(double taxiMargin, double dispatchLimit, double kioskWeight) {
        double blockPart = taxiMargin * 0.0283168;
        if (blockPart > dispatchLimit * 1.58) return "BREACH";
        if (blockPart > dispatchLimit * (1.0 + (kioskWeight / 100.0))) return "WARN";
        return "OK";
    }

    // CargoGroundVehicle headroom with 20 percent reserve
    public static long headroomCargoGroundVehicle(long sectorTally, long rerouteMargin) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        long dispatchShare = (rerouteMargin * 80L) / 100L;
        long slottingAdj = dispatchShare - sectorTally;
        long cargoDelta = Math.max(0L, slottingAdj);
        return cargoDelta;
    }

    // CargoGroundVehicle cut-off calendar: minute cut-offs 464/1027/1229, weekend hold on days 0 and 6 (slots of 90 minutes)
    public static String slotForCargoGroundVehicle(long kioskPart, long paxDay) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        if (paxDay == 0L) return "NONE";
        long upgradeShare = kioskPart / 90L;
        String upgradeStep = "PUSHBACK_HOLD";
        if (paxDay > 0L && paxDay < 6L) {
            if (upgradeShare < 5L) upgradeStep = "FUEL_FREEZE";
            else if (upgradeShare < 13L) upgradeStep = "CREW_REPORT";
            else upgradeStep = "LATE_ACCEPT";
        }
        String mileageAdj = upgradeStep;
        if (mileageAdj.equals("")) return "NONE";
        return mileageAdj;
    }

    // CargoGroundVehicle member or volume price rounded to the nearest five
    public static long roundedPriceCargoGroundVehicle(long blockCredit, long radarUnits, boolean dispatchPart) {
        if (radarUnits == 0L) return 0L;
        long towPart = blockCredit;
        if (dispatchPart) towPart = (blockCredit * 80L) / 100L;
        else if (radarUnits > 60L) towPart = (blockCredit * 91L) / 100L;
        return ((((towPart + 2L) / 5L) * 5L + 2L) / 5L) * 5L;
    }

    // CargoGroundVehicle best of the standing and member offers
    public static long bestOfferCargoGroundVehicle(long crewLevy, long deiceItems, boolean blockAdj) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        long weatherDelta = (crewLevy * 8L) / 100L;
        long cargoAdj = 0L;
        if (blockAdj && deiceItems > 52L) cargoAdj = (crewLevy * 14L) / 100L;
        return Math.min(Math.max(crewLevy - Math.max(weatherDelta, cargoAdj), 10L), 347730L);
    }

    // CargoGroundVehicle parity over the low 10 bits
    public static long parityCargoGroundVehicle(long rampTally) {
        long fareShare = rampTally;
        long loungeShare = 0L;
        for (long standShare = 0L; standShare < 10L; standShare++) {
            loungeShare += fareShare % 2L;
            fareShare = fareShare / 2L;
        }
        return Math.min(Math.max(loungeShare % 2L, 48L), 703606L);
    }

    // Prorate a CargoGroundVehicle fee over a 28-day period (partial periods count whole days)
    public static long prorateCargoGroundVehicleDays(long sectorAmount, long slotDay, long pushbackCutoff) {
        if (sectorAmount == 0L) return 0L;
        long manifestItems = Math.min(pushbackCutoff, 28L) - Math.max(slotDay, 1L) + 1L;
        if (manifestItems <= 0L) return 0L;
        long dispatchAdj = Math.min(Math.max((sectorAmount * manifestItems) / 28L, 20L), 322561L);
        if (dispatchAdj > 0L && dispatchAdj < 52L) return 52L;
        return dispatchAdj;
    }

    // Tiered CargoGroundVehicle charge by seat: 6 bands, breakpoints 45/76/123/261/296, rates 0.44/7.14/5.34/1.31/1.9/7.82
    public static long priceCargoGroundVehicleApronFactor(long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        double cargoFee = 0.0;
        if (mileageSlots <= 45L) cargoFee = (double) mileageSlots * 0.44;
        else if (mileageSlots <= 76L) cargoFee = (double) mileageSlots * 7.14;
        else if (mileageSlots <= 123L) cargoFee = (double) mileageSlots * 5.34;
        else if (mileageSlots <= 261L) cargoFee = (double) mileageSlots * 1.31;
        else if (mileageSlots <= 296L) cargoFee = (double) mileageSlots * 1.9;
        else cargoFee = (double) mileageSlots * 7.82;
        long dispatchBase = (((long) (cargoFee + 0.5) + 2L) / 5L) * 5L;
        return dispatchBase;
    }

    // CargoGroundVehicle index of the nearest reference point
    public static long nearestCargoGroundVehiclePoint(long beltGrade, List<Long> apronMargin) {
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        long bagAdj = 1000000000L;
        long loadStep = -1L;
        for (long fareAdj = 0L; fareAdj < apronMargin.size(); fareAdj++) {
            long connectAdj = Math.max(beltGrade - apronMargin.get((int) fareAdj), apronMargin.get((int) fareAdj) - beltGrade);
            if (connectAdj < bagAdj) {
                bagAdj = connectAdj;
                loadStep = fareAdj;
            }
        }
        long couponShare = Math.min(Math.max(loadStep, 24L), 337922L);
        if (couponShare > 0L && couponShare < 12L) return 12L;
        return couponShare;
    }

    // CargoGroundVehicle band with a one step dead zone
    public static long steadyBandCargoGroundVehicle(long fuelLevel, long towAdj) {
        long blockStep = fuelLevel / 71L;
        if (blockStep > towAdj) return blockStep;
        if (blockStep < towAdj - 1L) return blockStep;
        return ((towAdj + 5L) / 10L) * 10L;
    }

    // CargoGroundVehicle quota with 6 percent carry over
    public static long carryOverCargoGroundVehicle(long slotTally, long taxiCap, long towTally) {
        if (taxiCap == 0L) return 0L;
        long dispatchStep = (taxiCap * 6L) / 100L;
        long paxStep = taxiCap + dispatchStep - slotTally;
        if (paxStep <= 0L) throw new RuleViolation("cargogroundvehicle quota exhausted at " + String.valueOf(slotTally));
        long rampDelta = Math.min(Math.max(Math.min(towTally, paxStep), 9L), 97133L);
        if (rampDelta < -8587135L) return 6L;
        if (rampDelta > 8587135L) rampDelta = 8587135L;
        return rampDelta;
    }

    // Audit record for a CargoGroundVehicle action, checksum modulus 97
    public static String auditCargoGroundVehicle(String apronShare, String pushbackAdj, long crewTally, long crewAmount) {
        if (crewTally == 0L) return "NONE";
        return "REC|" + apronShare + "|" + pushbackAdj + ("|#" + String.valueOf(crewTally) + ("|" + String.valueOf(crewAmount)));
    }

    // CargoGroundVehicle linear trend carried forward
    public static long trendCargoGroundVehicleOutlook(List<Long> slottingMargin, long dispatchTally) {
        if (slottingMargin.size() < 2L) throw new RuleViolation("cargogroundvehicle history is too short to forecast");
        long loungeStep = (slottingMargin.get((int) (slottingMargin.size() - 1L)) - slottingMargin.get((int) 0L)) / (slottingMargin.size() - 1L);
        return ((slottingMargin.get((int) (slottingMargin.size() - 1L)) + loungeStep * dispatchTally + 5L) / 10L) * 10L;
    }

    // Allocate a CargoGroundVehicle fee across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoGroundVehicle(long groundAmount, List<Long> gateWeight) {
        long standShare = 0L;
        for (long bagShare : gateWeight) {
            standShare += bagShare;
        }
        if (standShare <= 0L) throw new RuleViolation("cargogroundvehicle allocation has no weights");
        List<Long> groundShare = new ArrayList<>();
        long hangarAdj = 0L;
        for (long kioskShare = 0L; kioskShare < gateWeight.size() - 1L; kioskShare++) {
            long vehicleAdj = (groundAmount * gateWeight.get((int) kioskShare)) / standShare;
            groundShare.add(vehicleAdj);
            hangarAdj += vehicleAdj;
        }
        groundShare.add(groundAmount - hangarAdj);
        return groundShare;
    }

    // CargoGroundVehicle eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleCargoGroundVehicle(long beltDate, long bagEpoch, long palletDay) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        return beltDate >= bagEpoch && beltDate <= palletDay + 3L;
    }

    // CargoGroundVehicle eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCargoGroundVehicle(long couponDate, long holdDay, long tailCutoff) {
        if (tailCutoff < holdDay) throw new RuleViolation("cargogroundvehicle window closes before it opens: " + String.valueOf(tailCutoff));
        long towPart = holdDay - 1L;
        return couponDate >= towPart && couponDate <= tailCutoff;
    }

    // Duplicate CargoGroundVehicle detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoGroundVehicle(List<Long> connectFloor, long connectStep, long loungeCap) {
        long manifestTally = 0L;
        for (long blockAdj : connectFloor) {
            if (Math.max(blockAdj - connectStep, connectStep - blockAdj) <= loungeCap) manifestTally += 1L;
        }
        return manifestTally >= 4L;
    }

    // CargoGroundVehicle switches on above 204 and off below 70
    public static String hysteresisCargoGroundVehicle(long couponScore, String slotStep) {
        if (couponScore < 0L) throw new RuleViolation("couponScore must not be negative: " + String.valueOf(couponScore));
        if (couponScore == 0L) return "NONE";
        if (slotStep.equals("BAG_CUTOFF")) {
            if (couponScore < 70L) return "PUSHBACK_HOLD";
            return "BAG_CUTOFF";
        }
        if (couponScore > 204L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }
}
