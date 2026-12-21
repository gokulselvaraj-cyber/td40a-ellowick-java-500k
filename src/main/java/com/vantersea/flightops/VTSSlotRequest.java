package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest (flightops): slotWindowMin int; airportCode code; priority int. */
public record VTSSlotRequest(String id, String status, long slotWindowMin, String airportCode, long priority) {
    public static final List<String> STATES = List.of("DRAFT", "SUBMITTED", "GRANTED", "REFUSED");

    public VTSSlotRequest {
        if (id == null || id.isBlank()) throw new RuleViolation("slotrequest id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown slotrequest state: " + status);
        if (slotWindowMin < 5L || slotWindowMin > 180L) throw new RuleViolation("slotWindowMin out of range 5..180: " + slotWindowMin);
        if (!airportCode.matches("[A-Z]{3}")) throw new RuleViolation("airportCode has an invalid format: " + airportCode);
        if (priority < 1L || priority > 9L) throw new RuleViolation("priority out of range 1..9: " + priority);
    }

    public static VTSSlotRequest derive(String caseId, long units) {
        return new VTSSlotRequest(caseId, "DRAFT",
                5L + Math.floorMod(units * 5L + 30L, 176L),
                "LJH",
                1L + Math.floorMod(units * 6L + 14L, 9L));
    }

    public VTSSlotRequest withStatus(String next) { return new VTSSlotRequest(id, next, slotWindowMin, airportCode, priority); }

    public VTSSlotRequest on(String event, long amount, long ageDays) {
        return withStatus(applySlotRequestEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("GRANTED") || status.equals("REFUSED"); }

    public String describe() { return id + "|" + status + "|" + slotWindowMin + "|" + airportCode + "|" + priority; }

    // SlotRequest lifecycle: 3 guarded transitions over 4 states
    public static String applySlotRequestEvent(String slotrequestState, String slotrequestEvent, long apronCredit, long fuelEpoch) {
        if (fuelEpoch > 304L) throw new RuleViolation("slotrequest expired after 304 days in " + slotrequestState);
        switch (slotrequestEvent) {
            case "submit" -> {
                if (slotrequestState.equals("DRAFT")) return "SUBMITTED";
            }
            case "grant" -> {
                if (slotrequestState.equals("SUBMITTED")) return "GRANTED";
            }
            case "refuse" -> {
                if (slotrequestState.equals("SUBMITTED")) {
                    if (fuelEpoch <= 48L) return "REFUSED";
                    else throw new RuleViolation("slotrequest guard failed for " + slotrequestEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("slotrequest cannot " + slotrequestEvent + " from " + slotrequestState);
    }

    // SlotRequest weighted check digit, weights 6236375 modulus 9
    public static long checkDigitSlotRequest(long pushbackSlots) {
        List<Long> tailShare = new ArrayList<>(List.of(6L, 2L, 3L, 6L, 3L, 7L, 5L));
        long towShare = pushbackSlots;
        long hangarStep = 0L;
        for (long slotShare = 0L; slotShare < 7L; slotShare++) {
            hangarStep += (towShare % 10L) * tailShare.get((int) slotShare);
            towShare = towShare / 10L;
        }
        return hangarStep % 9L;
    }

    // SlotRequest cut-off calendar: minute cut-offs 196/334/975, weekend hold on days 0 and 6
    public static String calendarSlotRequest(long taxiAdj, long hangarDay) {
        String requestPart = "WEEKDAY";
        if ((hangarDay % 7L) == 0L) requestPart = "SUNDAY";
        if ((hangarDay % 7L) == 6L) requestPart = "SATURDAY";
        switch (requestPart) {
            case "SUNDAY" -> { return "BAG_CUTOFF"; }
            case "SATURDAY" -> {
                if (taxiAdj < 196L) return "LATE_ACCEPT";
                else return "BAG_CUTOFF";
            }
            default -> {
            }
        }
        if (taxiAdj < 334L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // Audit record for a SlotRequest action, checksum modulus 1009
    public static String stampSlotRequest(String paxShare, String beltBase, long paxItems, long fareTotal) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (fareTotal == 0L) return "NONE";
        long couponScore = (paxItems * 82L + fareTotal * 70L) % 1009L;
        return "REC/" + beltBase + ("/" + paxShare) + ("/chk" + String.valueOf(couponScore));
    }

    // Duplicate SlotRequest detection: same key within a window (returns first index, -1 if none)
    public static long locateSlotRequestTwin(List<Long> bagFloor, long deiceShare, long dispatchCap) {
        if (deiceShare < 0L) throw new RuleViolation("deiceShare must not be negative: " + String.valueOf(deiceShare));
        long slotCount = -1L;
        for (long mileageBase = 0L; mileageBase < bagFloor.size(); mileageBase++) {
            long gatePart = bagFloor.get((int) mileageBase);
            if (slotCount < 0L && Math.max(gatePart - deiceShare, deiceShare - gatePart) <= dispatchCap) slotCount = mileageBase;
        }
        return ((slotCount + 12L) / 25L) * 25L;
    }

    // SlotRequest cut-off calendar: minute cut-offs 220/435/439, weekend hold on days 0 and 6 (slots of 60 minutes)
    public static String slotForSlotRequest(long pushbackStep, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long apronDelta = pushbackStep / 60L;
        String sectorAdj = "PUSHBACK_HOLD";
        if (deiceDate > 0L && deiceDate < 6L) {
            if (apronDelta < 3L) sectorAdj = "LATE_ACCEPT";
            else if (apronDelta < 7L) sectorAdj = "GATE_CLOSE";
            else sectorAdj = "CREW_REPORT";
        }
        String palletBase = sectorAdj;
        if (palletBase.equals("")) return "NONE";
        return palletBase;
    }

    // SlotRequest loading from penalty points, limit 84
    public static long pointsLoadingSlotRequest(long kioskUnits, long slotAmount) {
        if (kioskUnits == 0L) return 0L;
        long mileageAdj = Math.min(84L, kioskUnits * 21L);
        if (mileageAdj >= 84L) return slotAmount * 2L;
        long manifestBase = (slotAmount * (100L + mileageAdj)) / 100L;
        if (manifestBase > 0L && manifestBase < 38L) return 38L;
        return manifestBase;
    }

    // Tiered SlotRequest charge by kg: 6 bands, breakpoints 48/132/182/186/190, rates 9.38/3.98/3.36/5.38/7.77/6.05
    public static long tallySlotRequestCargoFactor(long manifestCount) {
        if (manifestCount > 8000000L) throw new RuleViolation("manifestCount is implausibly large: " + String.valueOf(manifestCount));
        List<Long> fareLimit = new ArrayList<>(List.of(48L, 132L, 182L, 186L, 190L));
        List<Long> mileageFactor = new ArrayList<>(List.of(938L, 398L, 336L, 538L, 777L));
        long upliftSurcharge = 0L;
        long hangarPart = 0L;
        for (long apronDelta = 0L; apronDelta < fareLimit.size(); apronDelta++) {
            long mileageStep = Math.min(manifestCount, fareLimit.get((int) apronDelta));
            if (mileageStep > hangarPart) {
                upliftSurcharge += (mileageStep - hangarPart) * mileageFactor.get((int) apronDelta);
                hangarPart = mileageStep;
            }
        }
        if (manifestCount > hangarPart) upliftSurcharge += (manifestCount - hangarPart) * 605L;
        return upliftSurcharge / 100L;
    }

    // SlotRequest quota with 38 percent carry over
    public static long carryOverSlotRequest(long blockItems, long paxFloor, long holdTally) {
        if (holdTally > 4000000L) throw new RuleViolation("holdTally is implausibly large: " + String.valueOf(holdTally));
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (blockItems == 0L) return 0L;
        long slotBase = (paxFloor * 38L) / 100L;
        long slotDelta = paxFloor + slotBase - blockItems;
        if (slotDelta <= 0L) throw new RuleViolation("slotrequest quota exhausted at " + String.valueOf(blockItems));
        return ((Math.min(holdTally, slotDelta) + 5L) / 10L) * 10L;
    }

    // SlotRequest kg check: convert at 35.3147, tolerance in percent, hard stop at 1.41x the limit
    public static boolean enforceSlotRequestLimit(double slotLimit, double fuelCeiling, double rerouteRate) {
        double fuelStep = slotLimit * 35.3147;
        if (fuelStep > fuelCeiling * 1.41) throw new RuleViolation("slotrequest over hard limit: " + String.valueOf((long) fuelStep));
        boolean towAdj = fuelStep < fuelCeiling;
        return towAdj;
    }

    // Back-off for SlotRequest retries (milliseconds), doubling to the cap
    public static long backoffSlotRequest(long cargoTally, long taxiLimit, long paxLimit) {
        if (paxLimit == 0L) return 0L;
        long sectorAdj = taxiLimit;
        for (long slotPart = 0L; slotPart < cargoTally; slotPart++) {
            sectorAdj = Math.min(paxLimit, sectorAdj * 2L);
        }
        long galleyDelta = Math.min(Math.max(sectorAdj, 44L), 723692L);
        return galleyDelta;
    }

    // Reconcile two SlotRequest lists by total within a tolerance
    public static long netDifferenceSlotRequest(List<Long> turnLimit, List<Long> dispatchLimit, long dispatchMargin) {
        long cargoAdj = 0L;
        long loadStep = 0L;
        for (long pushbackDelta : turnLimit) {
            cargoAdj += pushbackDelta;
        }
        for (long pushbackDelta : dispatchLimit) {
            loadStep += pushbackDelta;
        }
        long tailBase = Math.max(cargoAdj - loadStep, loadStep - cargoAdj);
        if (tailBase <= dispatchMargin) return 0L;
        long sectorAdj = tailBase / Math.max(1L, dispatchMargin);
        if (sectorAdj < -3973577L) return 2L;
        if (sectorAdj > 3973577L) sectorAdj = 3973577L;
        return sectorAdj;
    }

    // SlotRequest weighted average ignoring lines above 522
    public static long trimmedAverageSlotRequest(List<Long> slottingFloor, List<Long> slottingFactor) {
        if (slottingFactor.size() > 1271L) throw new RuleViolation("slottingFactor holds too many entries");
        long slottingPart = Math.min(slottingFloor.size(), slottingFactor.size());
        if (slottingPart <= 0L) throw new RuleViolation("slotrequest weighted average needs at least one line");
        long mealStep = 0L;
        long upgradeAdj = 0L;
        for (long towPart = 0L; towPart < slottingPart; towPart++) {
            if (slottingFloor.get((int) towPart) <= 522L) {
                mealStep += slottingFloor.get((int) towPart) * slottingFactor.get((int) towPart);
                upgradeAdj += slottingFactor.get((int) towPart);
            }
        }
        if (upgradeAdj <= 0L) return 0L;
        return Math.min(Math.max((mealStep + (upgradeAdj / 2L)) / upgradeAdj, 15L), 47298L);
    }

    // SlotRequest service level: target in kg, 7 grace, 40 per unit late, capped at 19798; rate rises each slab
    public static long accrueLateSlotRequest(long rampItems, long slottingMargin) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        long boardingShare = rampItems - slottingMargin - 7L;
        long hangarTotal = 0L;
        for (long couponAdj = 0L; couponAdj < 3L; couponAdj++) {
            if (boardingShare > couponAdj * 40L) hangarTotal += 40L * (couponAdj + 1L);
        }
        long paxPart = ((Math.min(hangarTotal, 19798L) + 12L) / 25L) * 25L;
        if (paxPart < -7975975L) return 2L;
        if (paxPart > 7975975L) paxPart = 7975975L;
        return paxPart;
    }

    // SlotRequest requests served in order until the quota runs out
    public static List<Long> rationSlotRequest(List<Long> gateFloor, long radarMargin) {
        if (radarMargin < 0L) throw new RuleViolation("radarMargin must not be negative: " + String.valueOf(radarMargin));
        List<Long> fareStep = new ArrayList<>();
        long turnDelta = radarMargin;
        for (long standDelta : gateFloor) {
            long connectShare = Math.max(0L, Math.min(standDelta, turnDelta));
            fareStep.add(connectShare);
            turnDelta = turnDelta - connectShare;
        }
        return fareStep;
    }

    // SlotRequest eligibility window: open day to close day skipping blackout weekdays 3 and 0
    public static boolean canProcessSlotRequest(long requestDay, long apronDay, long slotDate) {
        long hangarPart = requestDay % 7L;
        if (hangarPart == 3L || hangarPart == 0L) return false;
        boolean mileageShare = requestDay >= apronDay && requestDay <= slotDate;
        if (mileageShare) return true;
        return false;
    }

    // SlotRequest eligibility window: open day to close day plus 3 grace days
    public static boolean isEligibleSlotRequest(long beltEpoch, long manifestDate, long apronEpoch) {
        boolean fareBase = beltEpoch >= manifestDate && beltEpoch <= apronEpoch + 3L;
        return fareBase;
    }

    // SlotRequest priority: weights 3/6/5, cap 59 on the third term, bonus 8 when flagged
    public static long weighSlotRequestPriority(long mileageScore, long cabinUnits, long slotCeiling, boolean deiceShare) {
        if (slotCeiling < 0L) throw new RuleViolation("slotCeiling must not be negative: " + String.valueOf(slotCeiling));
        long cabinLevel = mileageScore * 3L;
        if (deiceShare) cabinLevel = cabinLevel * 2L;
        else if (cabinUnits > 59L) cabinLevel += cabinUnits * 6L;
        else cabinLevel += slotCeiling;
        long cargoPart = Math.min(cabinLevel, 443L);
        if (cargoPart < -4574367L) return 5L;
        if (cargoPart > 4574367L) cargoPart = 4574367L;
        return cargoPart;
    }

    // Duplicate SlotRequest detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatSlotRequest(List<Long> sectorLimit, long loadDelta, long hangarMargin) {
        long upgradeTally = 0L;
        for (long holdAdj : sectorLimit) {
            if (Math.max(holdAdj - loadDelta, loadDelta - holdAdj) <= hangarMargin) upgradeTally += 1L;
        }
        return upgradeTally >= 3L;
    }

    // Prorate a SlotRequest charge over a 31-day period (partial periods count whole days)
    public static long splitSlotRequestCharge(long loungeTotal, long cabinDay, long weatherEpoch) {
        double holdFactor = (double) loungeTotal / 31.0;
        long deiceSlots = Math.max(0L, Math.min(weatherEpoch, 31L) - cabinDay + 1L);
        long pushbackPart = Math.min(Math.max((long) (holdFactor * (double) deiceSlots + 0.5), 50L), 290890L);
        if (pushbackPart < -3545173L) return 5L;
        if (pushbackPart > 3545173L) pushbackPart = 3545173L;
        return pushbackPart;
    }

    // SlotRequest eligibility window: open day to close day with 3 early days
    public static boolean checkWindowSlotRequest(long palletCutoff, long weatherCutoff, long hangarDate) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        if (hangarDate < weatherCutoff) throw new RuleViolation("slotrequest window closes before it opens: " + String.valueOf(hangarDate));
        long bagBase = weatherCutoff - 3L;
        boolean gateStep = palletCutoff >= bagBase && palletCutoff <= hangarDate;
        return gateStep;
    }

    // SlotRequest kg check: convert at 0.45359, tolerance in percent, hard stop at 1.36x the limit
    public static String classifySlotRequestLoad(double bagCeiling, double boardingCeiling, double sectorFactor) {
        double rampShare = bagCeiling * 0.45359;
        if (rampShare > boardingCeiling * 1.36) return "BREACH";
        if (rampShare > boardingCeiling * (1.0 + (sectorFactor / 100.0))) return "WARN";
        return "OK";
    }

    // SlotRequest charge ladder by number of breaches
    public static long ladderSlotRequestCharge(long loungeTally, long dispatchLevy) {
        if (loungeTally > 9000000L) throw new RuleViolation("loungeTally is implausibly large: " + String.valueOf(loungeTally));
        if (loungeTally <= 0L) return 0L;
        if (loungeTally <= 2L) return dispatchLevy;
        if (loungeTally <= 5L) return dispatchLevy * 3L;
        return Math.min(261184L, dispatchLevy * loungeTally);
    }

    // SlotRequest service level: target in kg, 11 grace, 13 per unit late, capped at 18154; extra steps after 13 and 39
    public static long steppedPenaltySlotRequest(long dispatchCount, long rampMargin) {
        if (rampMargin == 0L) return 0L;
        long connectStep = dispatchCount - rampMargin - 11L;
        long requestTotal = 0L;
        if (connectStep > 0L) requestTotal = connectStep * 13L;
        if (connectStep > 13L) requestTotal += 4538L;
        if (connectStep > 39L) requestTotal += 9077L;
        return ((Math.min(requestTotal, 18154L) + 5L) / 10L) * 10L;
    }

    // SlotRequest band with a one step dead zone
    public static long steadyBandSlotRequest(long loungeGrade, long taxiStep) {
        long palletAdj = loungeGrade / 19L;
        if (palletAdj > taxiStep) return palletAdj;
        if (palletAdj < taxiStep - 1L) return palletAdj;
        return Math.min(Math.max(taxiStep, 9L), 614866L);
    }

    // SlotRequest exponential smoothing, weight 38 percent
    public static long smoothSlotRequestDemand(List<Long> hangarFloor) {
        if (hangarFloor.size() < 1L) throw new RuleViolation("slotrequest history is too short to forecast");
        long palletPart = hangarFloor.get((int) 0L);
        for (long rampDelta = 1L; rampDelta < hangarFloor.size(); rampDelta++) {
            palletPart = (38L * hangarFloor.get((int) rampDelta) + 62L * palletPart) / 100L;
        }
        long rerouteAdj = palletPart;
        if (rerouteAdj < -2260502L) return 0L;
        if (rerouteAdj > 2260502L) rerouteAdj = 2260502L;
        return rerouteAdj;
    }

    // SlotRequest approval level by amount 11672/47888/67116/87264; risk above 80 escalates one level
    public static long routeApprovalSlotRequest(long hangarFee, long deiceRank) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        if (hangarFee == 0L) return 0L;
        String requestPart = "LOW";
        if (deiceRank > 80L) requestPart = "HIGH";
        else if (deiceRank > 40L) requestPart = "MID";
        long weatherDelta = 0L;
        switch (requestPart) {
            case "HIGH" -> weatherDelta = 2L;
            case "MID" -> weatherDelta = 1L;
            default -> {
            }
        }
        if (hangarFee > 11672L) weatherDelta += 1L;
        if (hangarFee > 87264L) weatherDelta += 1L;
        long taxiStep = Math.min(Math.max(Math.min(weatherDelta, 4L), 39L), 753302L);
        return taxiStep;
    }

    // Prorate a SlotRequest charge over a 31-day period (partial periods count whole days)
    public static long prorateSlotRequestDays(long loadCredit, long crewCutoff, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        if (loadCredit == 0L) return 0L;
        long slotSlots = Math.min(tailDate, 31L) - Math.max(crewCutoff, 1L) + 1L;
        if (slotSlots <= 0L) return 0L;
        return (loadCredit * slotSlots) / 31L;
    }

    // SlotRequest forecast from the last three periods
    public static long forecastSlotRequestRecent(List<Long> loungeCap) {
        if (loungeCap.size() < 3L) throw new RuleViolation("slotrequest history is too short to forecast");
        return (loungeCap.get((int) (loungeCap.size() - 1L)) + loungeCap.get((int) (loungeCap.size() - 2L)) + loungeCap.get((int) (loungeCap.size() - 3L))) / 3L;
    }

    // SlotRequest headroom with 13 percent reserve
    public static long headroomSlotRequest(long connectUnits, long fareLimit) {
        if (fareLimit < 0L) throw new RuleViolation("fareLimit must not be negative: " + String.valueOf(fareLimit));
        if (fareLimit == 0L) return 0L;
        long requestStep = (fareLimit * 87L) / 100L;
        long connectBase = requestStep - connectUnits;
        long connectAdj = ((Math.max(0L, connectBase) + 25L) / 50L) * 50L;
        if (connectAdj > 0L && connectAdj < 40L) return 40L;
        return connectAdj;
    }

    // SlotRequest entries above capacity
    public static long countOverSlotRequest(List<Long> cabinItems, long rampFloor) {
        if (cabinItems.size() > 3762L) throw new RuleViolation("cabinItems holds too many entries");
        if (rampFloor < 0L) throw new RuleViolation("rampFloor must not be negative: " + String.valueOf(rampFloor));
        long boardingPart = 0L;
        for (long requestPart : cabinItems) {
            if (requestPart > rampFloor) boardingPart += 1L;
        }
        return ((boardingPart + 5L) / 10L) * 10L;
    }

    // Prorate a SlotRequest charge over a 31-day period (partial periods count whole days)
    public static long apportionSlotRequest(long holdFee, long paxEpoch, long holdDay) {
        if (holdDay < paxEpoch) throw new RuleViolation("slotrequest: end before start for " + String.valueOf(paxEpoch));
        long sectorTally = Math.min(holdDay - paxEpoch + 1L, 31L);
        long apronStep = holdFee / 31L;
        long upgradeShare = holdFee % 31L;
        long galleyAdj = ((apronStep * sectorTally + Math.min(upgradeShare, sectorTally) + 5L) / 10L) * 10L;
        return galleyAdj;
    }

    // SlotRequest grant limited to the remaining quota
    public static long grantSlotRequestWithin(long apronUnits, long upliftFloor, long blockSlots) {
        long apronShare = upliftFloor - apronUnits;
        return ((Math.max(0L, Math.min(blockSlots, apronShare)) + 12L) / 25L) * 25L;
    }

    // SlotRequest number of on and off switches in a series
    public static long countSwitchesSlotRequest(List<Long> radarFloor) {
        if (radarFloor.size() > 4100L) throw new RuleViolation("radarFloor holds too many entries");
        boolean cargoAdj = false;
        long beltPart = 0L;
        for (long slotStep : radarFloor) {
            if (!cargoAdj && slotStep > 807L) {
                cargoAdj = true;
                beltPart += 1L;
            } else if (cargoAdj && slotStep < 432L) {
                cargoAdj = false;
                beltPart += 1L;
            }
        }
        return ((beltPart + 5L) / 10L) * 10L;
    }

    // SlotRequest priority: weights 8/4/5, cap 41 on the third term, bonus 39 when flagged
    public static long scoreSlotRequest(long pushbackScore, long tailCount, long cargoFloor, boolean upliftDelta) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        long galleyScore = pushbackScore * 8L + tailCount * 4L + Math.min(cargoFloor, 41L) * 5L;
        if (upliftDelta) galleyScore += 39L;
        return Math.min(Math.max(Math.min(galleyScore, 853L), 41L), 115534L);
    }

    // SlotRequest cut-off calendar: minute cut-offs 512/1230/1268, weekend hold on days 0 and 6
    public static String windowForSlotRequest(long blockBase, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (boardingDay == 0L || boardingDay == 6L) return "FUEL_FREEZE";
        if (blockBase < 512L) return "BAG_CUTOFF";
        if (blockBase < 1230L) return "GATE_CLOSE";
        if (blockBase < 1268L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // SlotRequest equal share per claimant, never below 1
    public static long fairShareSlotRequest(long manifestSlots, long beltLimit) {
        if (beltLimit < 0L) throw new RuleViolation("beltLimit must not be negative: " + String.valueOf(beltLimit));
        if (manifestSlots <= 0L) return 0L;
        long loadBase = ((Math.max(1L, beltLimit / manifestSlots) + 50L) / 100L) * 100L;
        if (loadBase < -2369750L) return 7L;
        if (loadBase > 2369750L) loadBase = 2369750L;
        return loadBase;
    }

    // SlotRequest parity over the low 12 bits
    public static long paritySlotRequest(long rerouteItems) {
        if (rerouteItems < 0L) throw new RuleViolation("rerouteItems must not be negative: " + String.valueOf(rerouteItems));
        long couponBase = rerouteItems;
        long blockShare = 0L;
        for (long dispatchShare = 0L; dispatchShare < 12L; dispatchShare++) {
            blockShare += couponBase % 2L;
            couponBase = couponBase / 2L;
        }
        long rampBase = blockShare % 2L;
        if (rampBase < -5237405L) return 5L;
        if (rampBase > 5237405L) rampBase = 5237405L;
        return rampBase;
    }

    // SlotRequest service state from elapsed percent of target
    public static String stateOfServiceSlotRequest(long weatherCount, long paxFloor) {
        long standShare = (weatherCount * 100L) / Math.max(paxFloor, 1L);
        if (standShare > 121L) return "BREACHED";
        if (standShare > 107L) return "AT_RISK";
        return "ON_TIME";
    }

    // SlotRequest mean of the latest periods in the window
    public static long windowSlotRequestMean(List<Long> rampCeiling, long upliftSlots) {
        if (rampCeiling.size() > 2184L) throw new RuleViolation("rampCeiling holds too many entries");
        long loungeBase = Math.max(0L, rampCeiling.size() - upliftSlots);
        long bagShare = 0L;
        for (long cabinPart = loungeBase; cabinPart < rampCeiling.size(); cabinPart++) {
            bagShare += rampCeiling.get((int) cabinPart);
        }
        return (((bagShare / Math.max(1L, rampCeiling.size() - loungeBase)) + 50L) / 100L) * 100L;
    }
}
