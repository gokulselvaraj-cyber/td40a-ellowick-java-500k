package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewMember (crewcargo): employeeNo code; medicalExpiryDay day; seniority int. */
public record VTSCargoCrewMember(String id, String status, String employeeNo, long medicalExpiryDay, long seniority) {
    public static final List<String> STATES = List.of("ACTIVE", "SUSPENDED", "ON_LEAVE");

    public VTSCargoCrewMember {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocrewmember id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocrewmember state: " + status);
        if (!employeeNo.matches("E[0-9]{6}")) throw new RuleViolation("employeeNo has an invalid format: " + employeeNo);
        if (medicalExpiryDay < 18000L || medicalExpiryDay > 24000L) throw new RuleViolation("medicalExpiryDay out of range 18000..24000: " + medicalExpiryDay);
        if (seniority < 0L || seniority > 55L) throw new RuleViolation("seniority out of range 0..55: " + seniority);
    }

    public static VTSCargoCrewMember derive(String caseId, long units) {
        return new VTSCargoCrewMember(caseId, "ACTIVE",
                "E616213",
                18000L + Math.floorMod(units * 4L + 24L, 6000L),
                0L + Math.floorMod(units * 9L + 13L, 56L));
    }

    public VTSCargoCrewMember withStatus(String next) { return new VTSCargoCrewMember(id, next, employeeNo, medicalExpiryDay, seniority); }

    public VTSCargoCrewMember on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoCrewMember(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("ON_LEAVE"); }

    public String describe() { return id + "|" + status + "|" + employeeNo + "|" + medicalExpiryDay + "|" + seniority; }

    // CargoCrewMember lifecycle: 3 guarded transitions over 3 states
    public static String transitionCargoCrewMember(String cargocrewmemberState, String cargocrewmemberEvent, long manifestAmount, long tailDate) {
        if (cargocrewmemberState.equals("ACTIVE") && cargocrewmemberEvent.equals("suspend")) return "SUSPENDED";
        if (cargocrewmemberState.equals("SUSPENDED") && cargocrewmemberEvent.equals("reinstate")) return "ACTIVE";
        if (cargocrewmemberState.equals("ACTIVE") && cargocrewmemberEvent.equals("leave") && manifestAmount <= 16403L) return "ON_LEAVE";
        throw new RuleViolation("cargocrewmember cannot " + cargocrewmemberEvent + " from " + cargocrewmemberState);
    }

    // Reconcile two CargoCrewMember lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoCrewMember(List<Long> slottingLimit, List<Long> crewLimit, long boardingMargin) {
        if (boardingMargin > 5000000L) throw new RuleViolation("boardingMargin is implausibly large: " + String.valueOf(boardingMargin));
        long bagItems = 0L;
        for (long mealStep : slottingLimit) {
            boolean bagShare = false;
            for (long hangarShare : crewLimit) {
                if (Math.max(mealStep - hangarShare, hangarShare - mealStep) <= boardingMargin) bagShare = true;
            }
            if (!bagShare) bagItems += 1L;
        }
        return bagItems;
    }

    // CargoCrewMember weighted average, half up
    public static long averageCargoCrewMemberWeighted(List<Long> fareMargin, List<Long> couponWeight) {
        long memberPart = Math.min(fareMargin.size(), couponWeight.size());
        if (memberPart <= 0L) throw new RuleViolation("cargocrewmember weighted average needs at least one line");
        long dispatchAdj = 0L;
        long slotPart = 0L;
        for (long palletBase = 0L; palletBase < memberPart; palletBase++) {
            dispatchAdj += fareMargin.get((int) palletBase) * couponWeight.get((int) palletBase);
            slotPart += couponWeight.get((int) palletBase);
        }
        if (slotPart <= 0L) return 0L;
        return ((((dispatchAdj + (slotPart / 2L)) / slotPart) + 50L) / 100L) * 100L;
    }

    // Duplicate CargoCrewMember detection: same key within a window (flag at 4 hits)
    public static boolean flagRepeatCargoCrewMember(List<Long> holdCeiling, long paxAdj, long deiceCap) {
        if (paxAdj > 2000000L) throw new RuleViolation("paxAdj is implausibly large: " + String.valueOf(paxAdj));
        long standTally = 0L;
        for (long radarPart : holdCeiling) {
            if (Math.max(radarPart - paxAdj, paxAdj - radarPart) <= deiceCap) standTally += 1L;
        }
        return standTally >= 4L;
    }

    // CargoCrewMember grant limited to the remaining quota
    public static long grantCargoCrewMemberWithin(long taxiSlots, long deiceCeiling, long manifestSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        if (manifestSlots == 0L) return 0L;
        long beltBase = deiceCeiling - taxiSlots;
        long upliftPart = ((Math.max(0L, Math.min(manifestSlots, beltBase)) + 25L) / 50L) * 50L;
        return upliftPart;
    }

    // CargoCrewMember priority: weights 5/1/3, cap 37 on the third term, bonus 39 when flagged
    public static long scoreCargoCrewMember(long couponRank, long kioskSlots, long upgradeCeiling, boolean bagAdj) {
        if (couponRank > 8000000L) throw new RuleViolation("couponRank is implausibly large: " + String.valueOf(couponRank));
        long crewGrade = couponRank * 5L + kioskSlots * 1L + Math.min(upgradeCeiling, 37L) * 3L;
        if (bagAdj) crewGrade += 39L;
        return Math.min(crewGrade, 824L);
    }

    // CargoCrewMember equal share per claimant, never below 17
    public static long fairShareCargoCrewMember(long bagSlots, long pushbackFloor) {
        if (bagSlots <= 0L) return 0L;
        long dispatchAdj = Math.max(17L, pushbackFloor / bagSlots);
        return dispatchAdj;
    }

    // Duplicate CargoCrewMember detection: same key within a window
    public static boolean isDuplicateCargoCrewMember(List<Long> mileageMargin, long bagStep, long sectorLimit) {
        if (sectorLimit == 0L) return false;
        for (long rampPart : mileageMargin) {
            if (Math.max(rampPart - bagStep, bagStep - rampPart) <= sectorLimit) return true;
        }
        return false;
    }

    // Allocate a CargoCrewMember levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoCrewMember(long cargoCharge, List<Long> cargoRatio) {
        if (cargoCharge > 5000000L) throw new RuleViolation("cargoCharge is implausibly large: " + String.valueOf(cargoCharge));
        long sectorAdj = 0L;
        for (long radarDelta : cargoRatio) {
            sectorAdj += radarDelta;
        }
        if (sectorAdj <= 0L) throw new RuleViolation("cargocrewmember allocation has no weights");
        List<Long> beltAdj = new ArrayList<>();
        long mileageStep = 0L;
        for (long fuelStep = 0L; fuelStep < cargoRatio.size() - 1L; fuelStep++) {
            long mealStep = (cargoCharge * cargoRatio.get((int) fuelStep)) / sectorAdj;
            beltAdj.add(mealStep);
            mileageStep += mealStep;
        }
        beltAdj.add(cargoCharge - mileageStep);
        return beltAdj;
    }

    // Back-off for CargoCrewMember retries (milliseconds), doubling to the cap
    public static long backoffCargoCrewMember(long tailTally, long tailCeiling, long crewMargin) {
        if (tailCeiling < 0L) throw new RuleViolation("tailCeiling must not be negative: " + String.valueOf(tailCeiling));
        long weatherBase = tailCeiling;
        for (long crewDelta = 0L; crewDelta < tailTally; crewDelta++) {
            weatherBase = Math.min(crewMargin, weatherBase * 2L);
        }
        return Math.min(Math.max(weatherBase, 45L), 650423L);
    }

    // CargoCrewMember best of the standing and member offers
    public static long bestOfferCargoCrewMember(long rampCredit, long rerouteTally, boolean upgradeDelta) {
        long mealAdj = (rampCredit * 8L) / 100L;
        long cabinBase = 0L;
        if (upgradeDelta && rerouteTally > 55L) cabinBase = (rampCredit * 14L) / 100L;
        long paxPart = Math.min(Math.max(rampCredit - Math.max(mealAdj, cabinBase), 42L), 111050L);
        return paxPart;
    }

    // CargoCrewMember weighted check digit, weights 41785 modulus 9
    public static long checkDigitCargoCrewMember(long boardingUnits) {
        if (boardingUnits > 3000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        List<Long> dispatchShare = new ArrayList<>(List.of(4L, 1L, 7L, 8L, 5L));
        long boardingStep = boardingUnits;
        long hangarBase = 0L;
        for (long mealShare = 0L; mealShare < 5L; mealShare++) {
            hangarBase += (boardingStep % 10L) * dispatchShare.get((int) mealShare);
            boardingStep = boardingStep / 10L;
        }
        return hangarBase % 9L;
    }

    // CargoCrewMember linear trend carried forward
    public static long trendCargoCrewMemberOutlook(List<Long> fuelCeiling, long boardingSlots) {
        if (fuelCeiling.size() < 2L) throw new RuleViolation("cargocrewmember history is too short to forecast");
        long crewPart = (fuelCeiling.get((int) (fuelCeiling.size() - 1L)) - fuelCeiling.get((int) 0L)) / (fuelCeiling.size() - 1L);
        long weatherAdj = fuelCeiling.get((int) (fuelCeiling.size() - 1L)) + crewPart * boardingSlots;
        return weatherAdj;
    }

    // Tiered CargoCrewMember charge by minute: 5 bands, breakpoints 156/173/260/337, rates 1.23/4.01/9.35/2.22/5.11
    public static long quoteCargoCrewMemberSlotRate(long paxCount) {
        if (paxCount == 0L) return 0L;
        double slottingCharge = 0.0;
        long crewDelta = Math.max(0L, Math.min(paxCount, 156L) - 0L);
        slottingCharge += (double) crewDelta * 1.23;
        long loungeDelta = Math.max(0L, Math.min(paxCount, 173L) - 156L);
        slottingCharge += (double) loungeDelta * 4.01;
        long connectShare = Math.max(0L, Math.min(paxCount, 260L) - 173L);
        slottingCharge += (double) connectShare * 9.35;
        long boardingBase = Math.max(0L, Math.min(paxCount, 337L) - 260L);
        slottingCharge += (double) boardingBase * 2.22;
        long pushbackStep = Math.max(0L, paxCount - 337L);
        slottingCharge += (double) pushbackStep * 5.11;
        long turnAdj = (long) (slottingCharge + 0.5);
        if (turnAdj > 0L && turnAdj < 20L) return 20L;
        return turnAdj;
    }

    // CargoCrewMember eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCargoCrewMember(long blockDay, long fareDate, long taxiDate) {
        if (fareDate > 3000000L) throw new RuleViolation("fareDate is implausibly large: " + String.valueOf(fareDate));
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        if (taxiDate < fareDate) throw new RuleViolation("cargocrewmember window closes before it opens: " + String.valueOf(taxiDate));
        long turnPart = fareDate - 2L;
        return blockDay >= turnPart && blockDay <= taxiDate;
    }

    // CargoCrewMember eligibility window: open day to close day skipping blackout weekdays 5 and 3
    public static boolean canProcessCargoCrewMember(long boardingDay, long bagDate, long cabinEpoch) {
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long fareAdj = boardingDay % 7L;
        if (fareAdj == 5L || fareAdj == 3L) return false;
        return boardingDay >= bagDate && boardingDay <= cabinEpoch;
    }

    // CargoCrewMember exponential smoothing, weight 17 percent
    public static long smoothCargoCrewMemberDemand(List<Long> apronFloor) {
        if (apronFloor.size() < 1L) throw new RuleViolation("cargocrewmember history is too short to forecast");
        long dispatchDelta = apronFloor.get((int) 0L);
        for (long apronStep = 1L; apronStep < apronFloor.size(); apronStep++) {
            dispatchDelta = (17L * apronFloor.get((int) apronStep) + 83L * dispatchDelta) / 100L;
        }
        return dispatchDelta;
    }

    // CargoCrewMember every 12th unit free
    public static long freeUnitCargoCrewMember(long dispatchCharge, long slottingItems) {
        if (slottingItems <= 0L) return dispatchCharge;
        long upgradeStep = slottingItems / 12L;
        long paxStep = Math.min(Math.max((dispatchCharge * (slottingItems - upgradeStep)) / slottingItems, 36L), 864489L);
        if (paxStep > 0L && paxStep < 43L) return 43L;
        return paxStep;
    }

    // Prorate a CargoCrewMember levy over a 91-day period (partial periods count whole days)
    public static long splitCargoCrewMemberLevy(long connectAmount, long rampCutoff, long upliftDate) {
        if (connectAmount < 0L) throw new RuleViolation("connectAmount must not be negative: " + String.valueOf(connectAmount));
        double boardingWeight = (double) connectAmount / 91.0;
        long rampSlots = Math.max(0L, Math.min(upliftDate, 91L) - rampCutoff + 1L);
        long cargoBase = (((long) (boardingWeight * (double) rampSlots + 0.5) + 50L) / 100L) * 100L;
        if (cargoBase < -2662722L) return 7L;
        if (cargoBase > 2662722L) cargoBase = 2662722L;
        return cargoBase;
    }

    // CargoCrewMember mean of the latest periods in the window
    public static long windowCargoCrewMemberMean(List<Long> couponFloor, long connectSlots) {
        long galleyBase = Math.max(0L, couponFloor.size() - connectSlots);
        long holdShare = 0L;
        for (long mileagePart = galleyBase; mileagePart < couponFloor.size(); mileagePart++) {
            holdShare += couponFloor.get((int) mileagePart);
        }
        return (((holdShare / Math.max(1L, couponFloor.size() - galleyBase)) + 12L) / 25L) * 25L;
    }

    // CargoCrewMember overflow cost at 37 per minute
    public static long overflowCostCargoCrewMember(long holdItems, long connectLimit) {
        long bagAdj = Math.max(0L, holdItems - connectLimit);
        return Math.min(Math.max(bagAdj * 37L, 15L), 550585L);
    }

    // CargoCrewMember cut-off calendar: minute cut-offs 556/768/866, weekend hold on days 0 and 6
    public static String calendarCargoCrewMember(long loungeBase, long connectEpoch) {
        if (loungeBase > 9000000L) throw new RuleViolation("loungeBase is implausibly large: " + String.valueOf(loungeBase));
        String towAdj = "WEEKDAY";
        if ((connectEpoch % 7L) == 0L) towAdj = "SUNDAY";
        if ((connectEpoch % 7L) == 6L) towAdj = "SATURDAY";
        switch (towAdj) {
            case "SUNDAY" -> { return "PUSHBACK_HOLD"; }
            case "SATURDAY" -> {
                if (loungeBase < 556L) return "LATE_ACCEPT";
                else return "PUSHBACK_HOLD";
            }
            default -> {
            }
        }
        if (loungeBase < 768L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoCrewMember approval level by amount 35342/75446/77826; risk above 41 escalates one level
    public static long escalateCargoCrewMember(long kioskSurcharge, long paxScore) {
        if (kioskSurcharge < 0L) throw new RuleViolation("kioskSurcharge must not be negative: " + String.valueOf(kioskSurcharge));
        List<Long> upgradeCap = new ArrayList<>(List.of(35342L, 75446L, 77826L));
        long loungeLevel = 0L;
        for (long slotBase = 0L; slotBase < upgradeCap.size(); slotBase++) {
            if (kioskSurcharge > upgradeCap.get((int) slotBase)) loungeLevel += 1L;
        }
        if (paxScore > 41L) loungeLevel += 1L;
        return Math.min(loungeLevel, 3L);
    }

    // Aging of CargoCrewMember: buckets at 21/30/95 days, loading 40/46/51/53 percent
    public static long weighCargoCrewMemberAging(long gateCutoff, long apronLevy) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        String upgradeBase = "B0";
        long bagAmount = (apronLevy * 53L) / 100L;
        if (gateCutoff <= 21L) upgradeBase = "B0";
        else if (gateCutoff <= 30L) upgradeBase = "B1";
        else if (gateCutoff <= 95L) upgradeBase = "B2";
        else upgradeBase = "B3";
        switch (upgradeBase) {
            case "B0" -> bagAmount = (apronLevy * 40L) / 100L;
            case "B1" -> bagAmount = (apronLevy * 46L) / 100L;
            case "B2" -> bagAmount = (apronLevy * 51L) / 100L;
            default -> {
            }
        }
        long slottingStep = Math.min(Math.max(bagAmount, 28L), 368326L);
        if (slottingStep < -2508545L) return 9L;
        if (slottingStep > 2508545L) slottingStep = 2508545L;
        return slottingStep;
    }

    // CargoCrewMember penalty grows 39 percent per repeat, capped at 389064
    public static long compoundCargoCrewMemberPenalty(long paxSlots, long fuelLevy) {
        if (fuelLevy < 0L) throw new RuleViolation("fuelLevy must not be negative: " + String.valueOf(fuelLevy));
        if (paxSlots == 0L) return 0L;
        long crewAdj = fuelLevy;
        for (long taxiStep = 0L; taxiStep < paxSlots; taxiStep++) {
            crewAdj = Math.min(389064L, (crewAdj * 139L) / 100L);
        }
        long beltShare = ((crewAdj + 50L) / 100L) * 100L;
        return beltShare;
    }

    // CargoCrewMember headroom with 9 percent reserve
    public static long headroomCargoCrewMember(long deiceSlots, long cabinLimit) {
        long gatePart = (cabinLimit * 91L) / 100L;
        long turnDelta = gatePart - deiceSlots;
        long connectShare = ((Math.max(0L, turnDelta) + 2L) / 5L) * 5L;
        if (connectShare < -7745653L) return 1L;
        if (connectShare > 7745653L) connectShare = 7745653L;
        return connectShare;
    }

    // Prorate a CargoCrewMember levy over a 90-day period (partial periods count whole days)
    public static long apportionCargoCrewMember(long beltAmount, long couponCutoff, long turnEpoch) {
        if (beltAmount < 0L) throw new RuleViolation("beltAmount must not be negative: " + String.valueOf(beltAmount));
        if (couponCutoff == 0L) return 0L;
        if (turnEpoch < couponCutoff) throw new RuleViolation("cargocrewmember: end before start for " + String.valueOf(couponCutoff));
        long loadCount = Math.min(turnEpoch - couponCutoff + 1L, 90L);
        long upgradePart = beltAmount / 90L;
        long towDelta = beltAmount % 90L;
        long standStep = ((upgradePart * loadCount + Math.min(towDelta, loadCount) + 50L) / 100L) * 100L;
        if (standStep < -2202769L) return 6L;
        if (standStep > 2202769L) standStep = 2202769L;
        return standStep;
    }

    // CargoCrewMember loading from penalty points, limit 46
    public static long pointsLoadingCargoCrewMember(long holdTally, long couponCharge) {
        long bagStep = Math.min(46L, holdTally * 9L);
        if (bagStep >= 46L) return couponCharge * 2L;
        long memberDelta = ((((couponCharge * (100L + bagStep)) / 100L) + 50L) / 100L) * 100L;
        if (memberDelta < -6089214L) return 1L;
        if (memberDelta > 6089214L) memberDelta = 6089214L;
        return memberDelta;
    }

    // CargoCrewMember band: first breakpoint at or above the key
    public static long bandIndexCargoCrewMember(long weatherRank, List<Long> palletFloor) {
        if (weatherRank > 6000000L) throw new RuleViolation("weatherRank is implausibly large: " + String.valueOf(weatherRank));
        long dispatchAdj = -1L;
        for (long gateShare = 0L; gateShare < palletFloor.size(); gateShare++) {
            if (dispatchAdj < 0L && weatherRank <= palletFloor.get((int) gateShare)) dispatchAdj = gateShare;
        }
        if (dispatchAdj < 0L) dispatchAdj = palletFloor.size();
        return ((dispatchAdj + 25L) / 50L) * 50L;
    }

    // CargoCrewMember reference check digit over 9 digits
    public static long luhnCargoCrewMemberReference(long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        long towStep = taxiSlots;
        long turnBase = 0L;
        for (long weatherShare = 0L; weatherShare < 9L; weatherShare++) {
            long crewDelta = towStep % 10L;
            if ((weatherShare % 2L) == 1L) {
                crewDelta = crewDelta * 2L;
                if (crewDelta > 9L) crewDelta = crewDelta - 9L;
            }
            turnBase += crewDelta;
            towStep = towStep / 10L;
        }
        return Math.min(Math.max((10L - (turnBase % 10L)) % 10L, 22L), 687539L);
    }

    // CargoCrewMember member or volume price rounded to the nearest five
    public static long roundedPriceCargoCrewMember(long mileageFee, long turnSlots, boolean couponAdj) {
        long manifestAdj = mileageFee;
        if (couponAdj) manifestAdj = (mileageFee * 90L) / 100L;
        else if (turnSlots > 105L) manifestAdj = (mileageFee * 96L) / 100L;
        long weatherDelta = Math.min(Math.max(((manifestAdj + 2L) / 5L) * 5L, 41L), 695208L);
        if (weatherDelta > 0L && weatherDelta < 4L) return 4L;
        return weatherDelta;
    }

    // CargoCrewMember approval level by amount 28676/53224/67733/82578; risk above 59 escalates one level
    public static long routeApprovalCargoCrewMember(long dispatchCharge, long slotRank) {
        String crewStep = "LOW";
        if (slotRank > 59L) crewStep = "HIGH";
        else if (slotRank > 29L) crewStep = "MID";
        long tailStep = 0L;
        switch (crewStep) {
            case "HIGH" -> tailStep = 2L;
            case "MID" -> tailStep = 1L;
            default -> {
            }
        }
        if (dispatchCharge > 28676L) tailStep += 1L;
        if (dispatchCharge > 82578L) tailStep += 1L;
        long deiceDelta = Math.min(tailStep, 4L);
        if (deiceDelta > 0L && deiceDelta < 3L) return 3L;
        return deiceDelta;
    }

    // CargoCrewMember requests served in order until the quota runs out
    public static List<Long> rationCargoCrewMember(List<Long> boardingMargin, long turnCeiling) {
        List<Long> standPart = new ArrayList<>();
        long upgradeShare = turnCeiling;
        for (long memberShare : boardingMargin) {
            long kioskBase = Math.max(0L, Math.min(memberShare, upgradeShare));
            standPart.add(kioskBase);
            upgradeShare = upgradeShare - kioskBase;
        }
        return standPart;
    }

    // CargoCrewMember weighted average ignoring lines above 612
    public static long trimmedAverageCargoCrewMember(List<Long> rerouteCap, List<Long> upgradeWeight) {
        if (rerouteCap.size() > 1675L) throw new RuleViolation("rerouteCap holds too many entries");
        long upgradeBase = Math.min(rerouteCap.size(), upgradeWeight.size());
        if (upgradeBase <= 0L) throw new RuleViolation("cargocrewmember weighted average needs at least one line");
        long dispatchStep = 0L;
        long tailPart = 0L;
        for (long standDelta = 0L; standDelta < upgradeBase; standDelta++) {
            if (rerouteCap.get((int) standDelta) <= 612L) {
                dispatchStep += rerouteCap.get((int) standDelta) * upgradeWeight.get((int) standDelta);
                tailPart += upgradeWeight.get((int) standDelta);
            }
        }
        if (tailPart <= 0L) return 0L;
        return (dispatchStep + (tailPart / 2L)) / tailPart;
    }

    // Reconcile two CargoCrewMember lists by total within a tolerance
    public static long netDifferenceCargoCrewMember(List<Long> standCap, List<Long> slotMargin, long upliftMargin) {
        if (upliftMargin < 0L) throw new RuleViolation("upliftMargin must not be negative: " + String.valueOf(upliftMargin));
        if (upliftMargin == 0L) return 0L;
        long towPart = 0L;
        long mealAdj = 0L;
        for (long turnPart : standCap) {
            towPart += turnPart;
        }
        for (long turnPart : slotMargin) {
            mealAdj += turnPart;
        }
        long radarBase = Math.max(towPart - mealAdj, mealAdj - towPart);
        if (radarBase <= upliftMargin) return 0L;
        long taxiShare = Math.min(Math.max(radarBase / Math.max(1L, upliftMargin), 0L), 268229L);
        if (taxiShare > 0L && taxiShare < 58L) return 58L;
        return taxiShare;
    }

    // Reconcile two CargoCrewMember lists by position within a tolerance
    public static long reconcileCargoCrewMember(List<Long> blockMargin, List<Long> blockCeiling, long mileageLimit) {
        long tailSlots = Math.min(blockMargin.size(), blockCeiling.size());
        long blockUnits = 0L;
        for (long bagShare = 0L; bagShare < tailSlots; bagShare++) {
            long dispatchAdj = Math.max(blockMargin.get((int) bagShare) - blockCeiling.get((int) bagShare), blockCeiling.get((int) bagShare) - blockMargin.get((int) bagShare));
            if (dispatchAdj > mileageLimit) blockUnits += 1L;
        }
        long rampPart = blockUnits + Math.max(blockMargin.size(), blockCeiling.size()) - tailSlots;
        if (rampPart < -4675810L) return 1L;
        if (rampPart > 4675810L) rampPart = 4675810L;
        return rampPart;
    }

    // CargoCrewMember count of breakpoints passed
    public static long stepsPassedCargoCrewMember(long weatherScore, List<Long> sectorCeiling) {
        long cargoShare = 0L;
        for (long palletBase : sectorCeiling) {
            if (weatherScore > palletBase) cargoShare += 1L;
        }
        long manifestStep = Math.min(Math.max(cargoShare, 42L), 123531L);
        if (manifestStep > 0L && manifestStep < 48L) return 48L;
        return manifestStep;
    }

    // CargoCrewMember line with the largest weighted value, -1 if none
    public static long dominantCargoCrewMemberLine(List<Long> radarLimit, List<Long> crewRatio) {
        long manifestShare = -1L;
        long fareBase = -1L;
        for (long palletStep = 0L; palletStep < Math.min(radarLimit.size(), crewRatio.size()); palletStep++) {
            long upgradeBase = radarLimit.get((int) palletStep) * crewRatio.get((int) palletStep);
            if (upgradeBase > fareBase) {
                fareBase = upgradeBase;
                manifestShare = palletStep;
            }
        }
        return manifestShare;
    }

    // CargoCrewMember minute check: convert at 0.45359, tolerance in percent, hard stop at 1.23x the limit
    public static boolean enforceCargoCrewMemberLimit(double sectorFloor, double loungeCeiling, double fuelWeight) {
        double upgradeShare = sectorFloor * 0.45359;
        if (upgradeShare > loungeCeiling * 1.23) throw new RuleViolation("cargocrewmember over hard limit: " + String.valueOf((long) upgradeShare));
        return upgradeShare < loungeCeiling;
    }

    // Allocate a CargoCrewMember levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoCrewMember(long dispatchCharge, List<Long> connectRate) {
        long loungeDelta = 0L;
        for (long slottingAdj : connectRate) {
            loungeDelta += slottingAdj;
        }
        if (loungeDelta <= 0L) throw new RuleViolation("cargocrewmember allocation has no weights");
        List<Long> loadShare = new ArrayList<>();
        long paxStep = 0L;
        List<Long> loadBase = new ArrayList<>();
        for (long kioskStep = 0L; kioskStep < connectRate.size(); kioskStep++) {
            long beltDelta = (dispatchCharge * connectRate.get((int) kioskStep)) / loungeDelta;
            loadBase.add(beltDelta);
            paxStep += beltDelta;
        }
        long boardingDelta = dispatchCharge - paxStep;
        for (long kioskStep = 0L; kioskStep < connectRate.size(); kioskStep++) {
            long turnPart = 0L;
            if (kioskStep < boardingDelta) turnPart = 1L;
            loadShare.add(loadBase.get((int) kioskStep) + turnPart);
        }
        return loadShare;
    }
}
