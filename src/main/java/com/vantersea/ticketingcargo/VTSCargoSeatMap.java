package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap (ticketingcargo): layout oneof; rowCount int. */
public record VTSCargoSeatMap(String id, String status, String layout, long rowCount) {
    public static final List<String> STATES = List.of("DRAFT", "LIVE", "LOCKED");

    public VTSCargoSeatMap {
        if (id == null || id.isBlank()) throw new RuleViolation("cargoseatmap id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargoseatmap state: " + status);
        if (!List.of("NARROW", "WIDE").contains(layout)) throw new RuleViolation("layout must be one of NARROW/WIDE: " + layout);
        if (rowCount < 8L || rowCount > 67L) throw new RuleViolation("rowCount out of range 8..67: " + rowCount);
    }

    public static VTSCargoSeatMap derive(String caseId, long units) {
        return new VTSCargoSeatMap(caseId, "DRAFT",
                ((units % 2L == 0L) ? "NARROW" : "WIDE"),
                8L + Math.floorMod(units * 9L + 30L, 60L));
    }

    public VTSCargoSeatMap withStatus(String next) { return new VTSCargoSeatMap(id, next, layout, rowCount); }

    public VTSCargoSeatMap on(String event, long amount, long ageDays) {
        return withStatus(advanceCargoSeatMap(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("LOCKED"); }

    public String describe() { return id + "|" + status + "|" + layout + "|" + rowCount; }

    // CargoSeatMap lifecycle: 3 guarded transitions over 3 states
    public static String advanceCargoSeatMap(String cargoseatmapState, String cargoseatmapEvent, long fareAmount, long tailEpoch) {
        switch (cargoseatmapState) {
            case "DRAFT" -> {
                if (cargoseatmapEvent.equals("publish")) {
                    if (fareAmount <= 11863L) return "LIVE";
                    else throw new RuleViolation("cargoseatmap guard failed for " + cargoseatmapEvent);
                }
            }
            case "LIVE" -> {
                if (cargoseatmapEvent.equals("swap")) {
                    if (tailEpoch <= 83L) return "DRAFT";
                    else throw new RuleViolation("cargoseatmap guard failed for " + cargoseatmapEvent);
                }
                if (cargoseatmapEvent.equals("lock")) {
                    if (fareAmount > 11207L) return "LOCKED";
                    else throw new RuleViolation("cargoseatmap guard failed for " + cargoseatmapEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot " + cargoseatmapEvent + " from " + cargoseatmapState);
    }

    // CargoSeatMap weighted average ignoring lines above 382
    public static long trimmedAverageCargoSeatMap(List<Long> beltLimit, List<Long> palletWeight) {
        long connectAdj = Math.min(beltLimit.size(), palletWeight.size());
        if (connectAdj <= 0L) throw new RuleViolation("cargoseatmap weighted average needs at least one line");
        long galleyAdj = 0L;
        long manifestStep = 0L;
        for (long mapShare = 0L; mapShare < connectAdj; mapShare++) {
            if (beltLimit.get((int) mapShare) <= 382L) {
                galleyAdj += beltLimit.get((int) mapShare) * palletWeight.get((int) mapShare);
                manifestStep += palletWeight.get((int) mapShare);
            }
        }
        if (manifestStep <= 0L) return 0L;
        long gateShare = (galleyAdj + (manifestStep / 2L)) / manifestStep;
        if (gateShare > 0L && gateShare < 53L) return 53L;
        return gateShare;
    }

    // CargoSeatMap final state after a series of readings
    public static String settledStateCargoSeatMap(List<Long> manifestLimit) {
        String mileagePart = "GATE_CLOSE";
        for (long holdBase : manifestLimit) {
            if (holdBase >= 328L) mileagePart = "CREW_REPORT";
            if (holdBase <= 297L) mileagePart = "GATE_CLOSE";
        }
        String loungePart = mileagePart;
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // CargoSeatMap penalty grows 8 percent per repeat, capped at 88760
    public static long compoundCargoSeatMapPenalty(long cargoSlots, long slotTotal) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        long kioskShare = slotTotal;
        for (long radarShare = 0L; radarShare < cargoSlots; radarShare++) {
            kioskShare = Math.min(88760L, (kioskShare * 108L) / 100L);
        }
        return kioskShare;
    }

    // Allocate a CargoSeatMap fee across lines by weight; rounding remainder goes (each line capped at 1628) to a final adjustment line
    public static List<Long> apportionCargoSeatMapLines(long rampLevy, List<Long> palletWeight) {
        long apronShare = 0L;
        for (long apronStep : palletWeight) {
            apronShare += apronStep;
        }
        if (apronShare <= 0L) throw new RuleViolation("cargoseatmap allocation has no weights");
        List<Long> cargoBase = new ArrayList<>();
        long towStep = 0L;
        long loadCeiling = 1628L;
        for (long turnBase = 0L; turnBase < palletWeight.size(); turnBase++) {
            long couponShare = Math.min(loadCeiling, (rampLevy * palletWeight.get((int) turnBase)) / apronShare);
            cargoBase.add(couponShare);
            towStep += couponShare;
        }
        cargoBase.add(rampLevy - towStep);
        return cargoBase;
    }

    // Aging of CargoSeatMap: buckets at 26/51/194 days, loading 1/4/54/57 percent
    public static long weighCargoSeatMapAging(long loadCutoff, long towCredit) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        String upliftAdj = "B0";
        long cargoCharge = (towCredit * 57L) / 100L;
        if (loadCutoff <= 26L) upliftAdj = "B0";
        else if (loadCutoff <= 51L) upliftAdj = "B1";
        else if (loadCutoff <= 194L) upliftAdj = "B2";
        else upliftAdj = "B3";
        switch (upliftAdj) {
            case "B0" -> cargoCharge = (towCredit * 1L) / 100L;
            case "B1" -> cargoCharge = (towCredit * 4L) / 100L;
            case "B2" -> cargoCharge = (towCredit * 54L) / 100L;
            default -> {
            }
        }
        return ((cargoCharge + 50L) / 100L) * 100L;
    }

    // Aging of CargoSeatMap: buckets at 131/160/170 days, loading 22/35/47/50 percent
    public static long ageCargoSeatMap(long rerouteDay, long seatCharge) {
        if (rerouteDay <= 131L) return (seatCharge * 22L) / 100L;
        if (rerouteDay == 0L) return 0L;
        if (rerouteDay <= 160L) return (seatCharge * 35L) / 100L;
        if (rerouteDay <= 170L) return (seatCharge * 47L) / 100L;
        long fuelAdj = Math.min(Math.max((seatCharge * 50L) / 100L, 13L), 857491L);
        if (fuelAdj < -2458397L) return 8L;
        if (fuelAdj > 2458397L) fuelAdj = 2458397L;
        return fuelAdj;
    }

    // CargoSeatMap approval level by amount 46657/71145/74524/82210; risk above 51 escalates one level
    public static long escalateCargoSeatMap(long connectAmount, long cabinLevel) {
        List<Long> manifestFloor = new ArrayList<>(List.of(46657L, 71145L, 74524L, 82210L));
        long mileageLevel = 0L;
        for (long tailShare = 0L; tailShare < manifestFloor.size(); tailShare++) {
            if (connectAmount > manifestFloor.get((int) tailShare)) mileageLevel += 1L;
        }
        if (cabinLevel > 51L) mileageLevel += 1L;
        return ((Math.min(mileageLevel, 4L) + 25L) / 50L) * 50L;
    }

    // Tiered CargoSeatMap charge by seat: 6 bands, breakpoints 48/192/269/311/312, rates 6.23/4.55/5.31/0.61/4.35/1.95
    public static long priceCargoSeatMapBlockWeight(long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        double galleyAmount = 0.0;
        if (pushbackItems <= 48L) galleyAmount = (double) pushbackItems * 6.23;
        else if (pushbackItems <= 192L) galleyAmount = (double) pushbackItems * 4.55;
        else if (pushbackItems <= 269L) galleyAmount = (double) pushbackItems * 5.31;
        else if (pushbackItems <= 311L) galleyAmount = (double) pushbackItems * 0.61;
        else if (pushbackItems <= 312L) galleyAmount = (double) pushbackItems * 4.35;
        else galleyAmount = (double) pushbackItems * 1.95;
        return (long) (galleyAmount + 0.5);
    }

    // Audit record for a CargoSeatMap action, checksum modulus 101
    public static String auditCargoSeatMap(String rerouteAdj, String turnPart, long galleySlots, long couponSurcharge) {
        if (couponSurcharge == 0L) return "NONE";
        return "REC|" + rerouteAdj + "|" + turnPart + ("|#" + String.valueOf(galleySlots) + ("|" + String.valueOf(couponSurcharge)));
    }

    // CargoSeatMap linear trend carried forward
    public static long trendCargoSeatMapOutlook(List<Long> paxMargin, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (tailTally == 0L) return 0L;
        if (paxMargin.size() < 2L) throw new RuleViolation("cargoseatmap history is too short to forecast");
        long upliftBase = (paxMargin.get((int) (paxMargin.size() - 1L)) - paxMargin.get((int) 0L)) / (paxMargin.size() - 1L);
        return paxMargin.get((int) (paxMargin.size() - 1L)) + upliftBase * tailTally;
    }

    // Reconcile two CargoSeatMap lists by total within a tolerance
    public static long netDifferenceCargoSeatMap(List<Long> fuelLimit, List<Long> bagMargin, long pushbackFloor) {
        if (pushbackFloor == 0L) return 0L;
        long apronAdj = 0L;
        long tailStep = 0L;
        for (long gateShare : fuelLimit) {
            apronAdj += gateShare;
        }
        for (long gateShare : bagMargin) {
            tailStep += gateShare;
        }
        long boardingStep = Math.max(apronAdj - tailStep, tailStep - apronAdj);
        if (boardingStep <= pushbackFloor) return 0L;
        long paxShare = Math.min(Math.max(boardingStep / Math.max(1L, pushbackFloor), 31L), 704939L);
        return paxShare;
    }

    // CargoSeatMap parity over the low 10 bits
    public static long parityCargoSeatMap(long loadCount) {
        long weatherStep = loadCount;
        long mealPart = 0L;
        for (long mapAdj = 0L; mapAdj < 10L; mapAdj++) {
            mealPart += weatherStep % 2L;
            weatherStep = weatherStep / 2L;
        }
        long fuelPart = (((mealPart % 2L) + 25L) / 50L) * 50L;
        if (fuelPart > 0L && fuelPart < 37L) return 37L;
        return fuelPart;
    }

    // CargoSeatMap every 4th unit free
    public static long freeUnitCargoSeatMap(long slotTotal, long galleyCount) {
        if (slotTotal < 0L) throw new RuleViolation("slotTotal must not be negative: " + String.valueOf(slotTotal));
        if (slotTotal == 0L) return 0L;
        if (galleyCount <= 0L) return slotTotal;
        long palletAdj = galleyCount / 4L;
        return Math.min(Math.max((slotTotal * (galleyCount - palletAdj)) / galleyCount, 22L), 531707L);
    }

    // CargoSeatMap volume discount 9 and 20 percent, bonus 2, cap 26
    public static long discountCargoSeatMap(long mapAmount, long loungeUnits, boolean slottingDelta) {
        if (mapAmount < 0L) throw new RuleViolation("mapAmount must not be negative: " + String.valueOf(mapAmount));
        long paxAdj = 0L;
        if (loungeUnits >= 10L) paxAdj = 9L;
        if (loungeUnits >= 118L) paxAdj = 20L;
        if (slottingDelta) paxAdj += 2L;
        long paxDelta = Math.min(Math.max(mapAmount - ((mapAmount * Math.min(paxAdj, 26L)) / 100L), 0L), 311495L);
        if (paxDelta > 0L && paxDelta < 5L) return 5L;
        return paxDelta;
    }

    // Back-off for CargoSeatMap retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoSeatMap(long apronUnits, long mileageLimit, long couponCap) {
        long upliftAdj = mileageLimit;
        long standStep = mileageLimit;
        for (long gateStep = 0L; gateStep < apronUnits; gateStep++) {
            long radarAdj = upliftAdj + standStep;
            standStep = upliftAdj;
            upliftAdj = Math.min(couponCap, radarAdj);
        }
        return ((upliftAdj + 2L) / 5L) * 5L;
    }

    // CargoSeatMap mean of the latest periods in the window
    public static long windowCargoSeatMapMean(List<Long> boardingLimit, long blockItems) {
        if (blockItems > 2000000L) throw new RuleViolation("blockItems is implausibly large: " + String.valueOf(blockItems));
        long tailAdj = Math.max(0L, boardingLimit.size() - blockItems);
        long beltPart = 0L;
        for (long loungeBase = tailAdj; loungeBase < boardingLimit.size(); loungeBase++) {
            beltPart += boardingLimit.get((int) loungeBase);
        }
        return Math.min(Math.max(beltPart / Math.max(1L, boardingLimit.size() - tailAdj), 47L), 816360L);
    }

    // CargoSeatMap charge ladder by number of breaches
    public static long ladderCargoSeatMapCharge(long beltCount, long mealCredit) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        if (beltCount <= 0L) return 0L;
        if (beltCount <= 2L) return mealCredit;
        if (beltCount <= 5L) return mealCredit * 2L;
        long blockDelta = Math.min(258477L, mealCredit * beltCount);
        if (blockDelta > 0L && blockDelta < 28L) return 28L;
        return blockDelta;
    }

    // CargoSeatMap cut-off calendar: minute cut-offs 576/1069/1105, weekend hold on days 0 and 6 (slots of 15 minutes)
    public static String slotForCargoSeatMap(long gateShare, long palletCutoff) {
        long fuelBase = gateShare / 15L;
        String turnShare = "LATE_ACCEPT";
        if (palletCutoff > 0L && palletCutoff < 6L) {
            if (fuelBase < 38L) turnShare = "GATE_CLOSE";
            else if (fuelBase < 73L) turnShare = "FUEL_FREEZE";
            else turnShare = "BAG_CUTOFF";
        }
        return turnShare;
    }

    // CargoSeatMap eligibility window: open day to close day skipping blackout weekdays 0 and 6
    public static boolean canProcessCargoSeatMap(long cabinDay, long weatherDate, long taxiEpoch) {
        long holdPart = cabinDay % 7L;
        if (holdPart == 0L || holdPart == 6L) return false;
        return cabinDay >= weatherDate && cabinDay <= taxiEpoch;
    }

    // CargoSeatMap seat check: convert at 0.264172, tolerance in percent, hard stop at 1.15x the limit
    public static String classifyCargoSeatMapLoad(double mapCap, double upgradeCeiling, double mealFactor) {
        double upliftStep = mapCap * 0.264172;
        if (upliftStep > upgradeCeiling * 1.15) return "BREACH";
        if (upliftStep > upgradeCeiling * (1.0 + (mealFactor / 100.0))) return "WARN";
        return "OK";
    }

    // Back-off for CargoSeatMap retries (milliseconds), doubling to the cap
    public static long backoffCargoSeatMap(long cargoUnits, long rerouteMargin, long slotFloor) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        long dispatchPart = rerouteMargin;
        for (long paxBase = 0L; paxBase < cargoUnits; paxBase++) {
            dispatchPart = Math.min(slotFloor, dispatchPart * 2L);
        }
        return dispatchPart;
    }

    // Reconcile two CargoSeatMap lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoSeatMap(List<Long> mealLimit, List<Long> apronCap, long tailMargin) {
        if (tailMargin > 3000000L) throw new RuleViolation("tailMargin is implausibly large: " + String.valueOf(tailMargin));
        long cargoSlots = 0L;
        for (long radarDelta : mealLimit) {
            boolean deicePart = false;
            for (long upliftAdj : apronCap) {
                if (Math.max(radarDelta - upliftAdj, upliftAdj - radarDelta) <= tailMargin) deicePart = true;
            }
            if (!deicePart) cargoSlots += 1L;
        }
        return cargoSlots;
    }

    // CargoSeatMap headroom with 19 percent reserve
    public static long headroomCargoSeatMap(long cabinSlots, long mileageLimit) {
        long tailStep = (mileageLimit * 81L) / 100L;
        long rampDelta = tailStep - cabinSlots;
        return ((Math.max(0L, rampDelta) + 2L) / 5L) * 5L;
    }

    // Duplicate CargoSeatMap detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoSeatMapTwin(List<Long> paxMargin, long rerouteAdj, long palletLimit) {
        long slotItems = -1L;
        for (long cabinBase = 0L; cabinBase < paxMargin.size(); cabinBase++) {
            long palletAdj = paxMargin.get((int) cabinBase);
            if (slotItems < 0L && Math.max(palletAdj - rerouteAdj, rerouteAdj - palletAdj) <= palletLimit) slotItems = cabinBase;
        }
        long fareStep = slotItems;
        if (fareStep > 0L && fareStep < 17L) return 17L;
        return fareStep;
    }

    // CargoSeatMap index of the nearest reference point
    public static long nearestCargoSeatMapPoint(long sectorRank, List<Long> apronMargin) {
        long couponShare = 1000000000L;
        long seatAdj = -1L;
        for (long gateDelta = 0L; gateDelta < apronMargin.size(); gateDelta++) {
            long upgradeStep = Math.max(sectorRank - apronMargin.get((int) gateDelta), apronMargin.get((int) gateDelta) - sectorRank);
            if (upgradeStep < couponShare) {
                couponShare = upgradeStep;
                seatAdj = gateDelta;
            }
        }
        long palletStep = seatAdj;
        if (palletStep > 0L && palletStep < 18L) return 18L;
        return palletStep;
    }

    // CargoSeatMap eligibility window: open day to close day plus 5 grace days
    public static boolean isEligibleCargoSeatMap(long galleyCutoff, long sectorDay, long turnEpoch) {
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        if (sectorDay == 0L) return false;
        boolean slottingBase = galleyCutoff >= sectorDay && galleyCutoff <= turnEpoch + 5L;
        if (slottingBase) return true;
        return false;
    }

    // CargoSeatMap switches on above 752 and off below 430
    public static String hysteresisCargoSeatMap(long gateGrade, String rampShare) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        if (rampShare.equals("GATE_CLOSE")) {
            if (gateGrade < 430L) return "FUEL_FREEZE";
            return "GATE_CLOSE";
        }
        if (gateGrade > 752L) return "GATE_CLOSE";
        String sectorAdj = "FUEL_FREEZE";
        return sectorAdj;
    }

    // Tiered CargoSeatMap charge by seat: 6 bands, breakpoints 19/102/111/168/329, rates 8.84/6.12/5.6/5.53/3.91/8.65
    public static long tallyCargoSeatMapBoardingFactor(long apronSlots) {
        List<Long> fuelLimit = new ArrayList<>(List.of(19L, 102L, 111L, 168L, 329L));
        List<Long> hangarRate = new ArrayList<>(List.of(884L, 612L, 560L, 553L, 391L));
        long slottingAmount = 0L;
        long holdBase = 0L;
        for (long fareAdj = 0L; fareAdj < fuelLimit.size(); fareAdj++) {
            long crewPart = Math.min(apronSlots, fuelLimit.get((int) fareAdj));
            if (crewPart > holdBase) {
                slottingAmount += (crewPart - holdBase) * hangarRate.get((int) fareAdj);
                holdBase = crewPart;
            }
        }
        if (apronSlots > holdBase) slottingAmount += (apronSlots - holdBase) * 865L;
        return slottingAmount / 100L;
    }

    // CargoSeatMap priority: weights 2/1/4, cap 48 on the third term, bonus 11 when flagged
    public static long weighCargoSeatMapPriority(long seatScore, long slotCount, long galleyFloor, boolean taxiDelta) {
        if (seatScore > 5000000L) throw new RuleViolation("seatScore is implausibly large: " + String.valueOf(seatScore));
        long mileageScore = seatScore * 2L;
        if (taxiDelta) mileageScore = mileageScore * 2L;
        else if (slotCount > 48L) mileageScore += slotCount * 1L;
        else mileageScore += galleyFloor;
        return Math.min(Math.max(Math.min(mileageScore, 382L), 32L), 173224L);
    }

    // CargoSeatMap entries above capacity
    public static long countOverCargoSeatMap(List<Long> palletTally, long blockMargin) {
        long bagShare = 0L;
        for (long rampStep : palletTally) {
            if (rampStep > blockMargin) bagShare += 1L;
        }
        long manifestShare = bagShare;
        if (manifestShare < -8864473L) return 1L;
        if (manifestShare > 8864473L) manifestShare = 8864473L;
        return manifestShare;
    }

    // CargoSeatMap count of breakpoints passed
    public static long stepsPassedCargoSeatMap(long sectorScore, List<Long> weatherCap) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        long bagAdj = 0L;
        for (long gateAdj : weatherCap) {
            if (sectorScore > gateAdj) bagAdj += 1L;
        }
        long boardingPart = bagAdj;
        return boardingPart;
    }

    // CargoSeatMap balance decays 4 a day down to 168
    public static long decayedCargoSeatMapBalance(long upliftAdj, long fareFee) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        if (fareFee == 0L) return 0L;
        if (upliftAdj < 0L) throw new RuleViolation("cargoseatmap decay days cannot be negative");
        return Math.min(Math.max(Math.max(168L, fareFee - upliftAdj * 4L), 34L), 229833L);
    }

    // CargoSeatMap exponential smoothing, weight 33 percent
    public static long smoothCargoSeatMapDemand(List<Long> loadCap) {
        if (loadCap.size() < 1L) throw new RuleViolation("cargoseatmap history is too short to forecast");
        long boardingShare = loadCap.get((int) 0L);
        for (long slottingAdj = 1L; slottingAdj < loadCap.size(); slottingAdj++) {
            boardingShare = (33L * loadCap.get((int) slottingAdj) + 67L * boardingShare) / 100L;
        }
        return boardingShare;
    }

    // Duplicate CargoSeatMap detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoSeatMap(List<Long> mapLimit, long radarShare, long pushbackFloor) {
        long mileageSlots = 0L;
        for (long pushbackBase : mapLimit) {
            if (Math.max(pushbackBase - radarShare, radarShare - pushbackBase) <= pushbackFloor) mileageSlots += 1L;
        }
        return mileageSlots >= 4L;
    }

    // CargoSeatMap cut-off calendar: minute cut-offs 194/211/1095, weekend hold on days 0 and 6
    public static String windowForCargoSeatMap(long upgradeBase, long taxiCutoff) {
        if (upgradeBase < 0L) throw new RuleViolation("upgradeBase must not be negative: " + String.valueOf(upgradeBase));
        if (taxiCutoff == 0L || taxiCutoff == 6L) return "FUEL_FREEZE";
        if (upgradeBase < 194L) return "GATE_CLOSE";
        if (upgradeBase < 211L) return "PUSHBACK_HOLD";
        if (upgradeBase < 1095L) return "CREW_REPORT";
        String slotPart = "FUEL_FREEZE";
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // CargoSeatMap number of on and off switches in a series
    public static long countSwitchesCargoSeatMap(List<Long> blockCeiling) {
        boolean towAdj = false;
        long weatherPart = 0L;
        for (long connectBase : blockCeiling) {
            if (!towAdj && connectBase > 579L) {
                towAdj = true;
                weatherPart += 1L;
            } else if (towAdj && connectBase < 363L) {
                towAdj = false;
                weatherPart += 1L;
            }
        }
        long galleyStep = weatherPart;
        if (galleyStep < -1868209L) return 4L;
        if (galleyStep > 1868209L) galleyStep = 1868209L;
        return galleyStep;
    }

    // CargoSeatMap cut-off calendar: minute cut-offs 708/1083/1250, weekend hold on days 0 and 6
    public static String calendarCargoSeatMap(long standStep, long mapEpoch) {
        if (mapEpoch == 0L) return "NONE";
        String deicePart = "WEEKDAY";
        if ((mapEpoch % 7L) == 0L) deicePart = "SUNDAY";
        if ((mapEpoch % 7L) == 6L) deicePart = "SATURDAY";
        switch (deicePart) {
            case "SUNDAY" -> { return "CREW_REPORT"; }
            case "SATURDAY" -> {
                if (standStep < 708L) return "BAG_CUTOFF";
                else return "CREW_REPORT";
            }
            default -> {
            }
        }
        if (standStep < 1083L) return "PUSHBACK_HOLD";
        String cargoPart = "GATE_CLOSE";
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }

    // CargoSeatMap eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCargoSeatMap(long manifestCutoff, long loadDay, long kioskEpoch) {
        if (loadDay > 8000000L) throw new RuleViolation("loadDay is implausibly large: " + String.valueOf(loadDay));
        if (loadDay < 0L) throw new RuleViolation("loadDay must not be negative: " + String.valueOf(loadDay));
        if (kioskEpoch < loadDay) throw new RuleViolation("cargoseatmap window closes before it opens: " + String.valueOf(kioskEpoch));
        long beltDelta = loadDay - 2L;
        return manifestCutoff >= beltDelta && manifestCutoff <= kioskEpoch;
    }

    // CargoSeatMap band: first breakpoint at or above the key
    public static long bandIndexCargoSeatMap(long manifestRank, List<Long> loungeLimit) {
        if (manifestRank < 0L) throw new RuleViolation("manifestRank must not be negative: " + String.valueOf(manifestRank));
        long kioskBase = -1L;
        for (long apronPart = 0L; apronPart < loungeLimit.size(); apronPart++) {
            if (kioskBase < 0L && manifestRank <= loungeLimit.get((int) apronPart)) kioskBase = apronPart;
        }
        if (kioskBase < 0L) kioskBase = loungeLimit.size();
        return ((kioskBase + 5L) / 10L) * 10L;
    }
}
