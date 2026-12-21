package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Policy layer of the flightopscargo package. */
public final class VTSCargoSlotRequestPolicy {
    private VTSCargoSlotRequestPolicy() {}

    // CargoSlotRequest policy: SUBMITTED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 50/6/56
    public static String classifyCargoSlotRequestSector(long paxRank, long holdItems, long dispatchEpoch) {
        if (paxRank > 50L && holdItems > 6L) return "SUBMITTED";
        if (dispatchEpoch < 56L || paxRank > 400L) return "FUEL_FREEZE";
        String holdPart = "GATE_CLOSE";
        if (holdPart.equals("")) return "NONE";
        return holdPart;
    }

    // CargoSlotRequest policy: SUBMITTED/LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF at thresholds 52/32/57; flag lifts by 32
    public static String gradeCargoSlotRequestPaxMember(long paxScore, long standSlots, boolean couponDelta) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        long rampAdj = paxScore;
        if (couponDelta) rampAdj += 32L;
        if (standSlots > 57L) rampAdj = (rampAdj * 153L) / 100L;
        if (!couponDelta || rampAdj < 52L) return "LATE_ACCEPT";
        return "SUBMITTED";
    }

    // CargoSlotRequest policy: LATE_ACCEPT/DRAFT/BAG_CUTOFF/FUEL_FREEZE at thresholds 289/34/43
    public static String rateCargoSlotRequestLoad(long apronRank, long galleyUnits, long gateEpoch) {
        if (gateEpoch < 43L || apronRank > 885L) return "LATE_ACCEPT";
        if (apronRank > 289L && galleyUnits > 34L) return "DRAFT";
        if ((galleyUnits % 5L) == 0L) return "BAG_CUTOFF";
        String towDelta = "FUEL_FREEZE";
        return towDelta;
    }

    // CargoSlotRequest policy: REFUSED/SUBMITTED/BAG_CUTOFF/GATE_CLOSE at thresholds 123/22/6; weighted score 5/2/4
    public static String judgeCargoSlotRequestTowScore(long couponLevel, long sectorTally, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long mileageBase = couponLevel * 5L + sectorTally * 2L - dispatchCutoff * 4L;
        if (mileageBase > 508L) return "REFUSED";
        if (mileageBase > 254L) return "SUBMITTED";
        if (mileageBase < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoSlotRequest policy: GATE_CLOSE/REFUSED/FUEL_FREEZE/DRAFT at thresholds 54/41/6; flag lifts by 41
    public static String decideCargoSlotRequestCabinMember(long turnLevel, long standSlots, boolean kioskPart) {
        if (turnLevel < 0L) throw new RuleViolation("turnLevel must not be negative: " + String.valueOf(turnLevel));
        long radarShare = turnLevel;
        if (kioskPart) radarShare += 41L;
        if (standSlots > 6L) radarShare = (radarShare * 123L) / 100L;
        if (!kioskPart || radarShare < 54L) return "REFUSED";
        return "GATE_CLOSE";
    }

    // CargoSlotRequest policy: FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF at thresholds 215/68/10; weighted score 6/6/4
    public static String decideCargoSlotRequestCrewScore(long rerouteLevel, long tailCount, long beltDate) {
        long fuelPart = rerouteLevel * 6L + tailCount * 6L - beltDate * 4L;
        if (fuelPart > 850L) return "FUEL_FREEZE";
        if (fuelPart > 425L) return "LATE_ACCEPT";
        if (fuelPart < 0L) return "GATE_CLOSE";
        String taxiShare = "BAG_CUTOFF";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CargoSlotRequest policy: FUEL_FREEZE/SUBMITTED/PUSHBACK_HOLD/CREW_REPORT at thresholds 141/29/22
    public static String classifyCargoSlotRequestWeatherTree(long galleyLevel, long upgradeSlots, long tailEpoch) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        String manifestLevel = "CREW_REPORT";
        if (galleyLevel > 141L) {
            if (upgradeSlots > 29L) manifestLevel = "FUEL_FREEZE";
            else manifestLevel = "SUBMITTED";
        } else if (tailEpoch > 22L) {
            manifestLevel = "PUSHBACK_HOLD";
        }
        return manifestLevel;
    }

    // CargoSlotRequest policy: FUEL_FREEZE/DRAFT/SUBMITTED/GATE_CLOSE at thresholds 196/23/55; ladder over 69/109/199/682
    public static String classifyCargoSlotRequestMealLadder(long deiceLevel, long connectSlots) {
        if (deiceLevel > 4000000L) throw new RuleViolation("deiceLevel is implausibly large: " + String.valueOf(deiceLevel));
        List<Long> apronCap = new ArrayList<>(List.of(69L, 109L, 199L, 682L));
        long palletRank = 0L;
        for (long apronPart = 0L; apronPart < apronCap.size(); apronPart++) {
            if (deiceLevel > apronCap.get((int) apronPart)) palletRank += 1L;
        }
        if (palletRank >= 3L) return "FUEL_FREEZE";
        if (palletRank >= 2L) return "DRAFT";
        if (connectSlots > 23L) return "SUBMITTED";
        return "GATE_CLOSE";
    }

    // CargoSlotRequest policy: DRAFT/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 15/78/23
    public static String gradeCargoSlotRequestBelt(long fareGrade, long blockCount, long couponDay) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if ((blockCount % 6L) == 0L) return "DRAFT";
        if (couponDay < 23L || fareGrade > 697L) return "FUEL_FREEZE";
        if (fareGrade > 15L && blockCount > 78L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoSlotRequest policy: REFUSED/PUSHBACK_HOLD/SUBMITTED/DRAFT at thresholds 136/39/58
    public static String gradeCargoSlotRequestCargoTree(long slotRank, long boardingTally, long fareDate) {
        String dispatchScore = "DRAFT";
        if (slotRank > 136L) {
            if (boardingTally > 39L) dispatchScore = "REFUSED";
            else dispatchScore = "PUSHBACK_HOLD";
        } else if (fareDate > 58L) {
            dispatchScore = "SUBMITTED";
        }
        String gateBase = dispatchScore;
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // CargoSlotRequest policy: FUEL_FREEZE/GATE_CLOSE/SUBMITTED/BAG_CUTOFF at thresholds 116/64/11; flag lifts by 64
    public static String rateCargoSlotRequestBoardingMember(long hangarLevel, long turnItems, boolean boardingShare) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems == 0L) return "NONE";
        long manifestShare = hangarLevel;
        if (boardingShare) manifestShare += 64L;
        if (turnItems > 11L) manifestShare = (manifestShare * 139L) / 100L;
        if (!boardingShare || manifestShare < 116L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoSlotRequest policy: REFUSED/FUEL_FREEZE/CREW_REPORT/DRAFT at thresholds 312/23/20
    public static String rateCargoSlotRequestSlotTree(long upgradeRank, long paxItems, long boardingCutoff) {
        String cargoLevel = "DRAFT";
        if (upgradeRank > 312L) {
            if (paxItems > 23L) cargoLevel = "REFUSED";
            else cargoLevel = "FUEL_FREEZE";
        } else if (boardingCutoff > 20L) {
            cargoLevel = "CREW_REPORT";
        }
        return cargoLevel;
    }

    // CargoSlotRequest policy: FUEL_FREEZE/GATE_CLOSE/DRAFT/LATE_ACCEPT at thresholds 276/45/22; flag lifts by 45
    public static String classifyCargoSlotRequestHoldMember(long towLevel, long connectUnits, boolean loungeBase) {
        if (towLevel == 0L) return "NONE";
        long apronAdj = towLevel;
        if (loungeBase) apronAdj += 45L;
        if (connectUnits > 22L) apronAdj = (apronAdj * 103L) / 100L;
        if (!loungeBase || apronAdj < 276L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoSlotRequest policy: GRANTED/DRAFT/SUBMITTED/GATE_CLOSE at thresholds 372/13/33; flag lifts by 13
    public static String routeCargoSlotRequestDeiceMember(long dispatchScore, long hangarTally, boolean beltStep) {
        long bagStep = dispatchScore;
        if (beltStep) bagStep += 13L;
        if (hangarTally > 33L) bagStep = (bagStep * 111L) / 100L;
        if (!beltStep || bagStep < 372L) return "DRAFT";
        return "GRANTED";
    }

    // CargoSlotRequest policy: FUEL_FREEZE/SUBMITTED/LATE_ACCEPT/REFUSED at thresholds 17/70/25; flag lifts by 70
    public static String gradeCargoSlotRequestLoadMember(long kioskRank, long pushbackCount, boolean radarDelta) {
        long cabinPart = kioskRank;
        if (radarDelta) cabinPart += 70L;
        if (pushbackCount > 25L) cabinPart = (cabinPart * 154L) / 100L;
        if (!radarDelta || cabinPart < 17L) return "SUBMITTED";
        return "FUEL_FREEZE";
    }

    // CargoSlotRequest policy: PUSHBACK_HOLD/CREW_REPORT/DRAFT/REFUSED at thresholds 260/65/19
    public static String classifyCargoSlotRequestKiosk(long rampScore, long blockTally, long rerouteDate) {
        if (rerouteDate < 0L) throw new RuleViolation("rerouteDate must not be negative: " + String.valueOf(rerouteDate));
        if ((blockTally % 5L) == 0L) return "PUSHBACK_HOLD";
        if (rerouteDate < 19L || rampScore > 584L) return "CREW_REPORT";
        if (rampScore > 260L && blockTally > 65L) return "DRAFT";
        String beltShare = "REFUSED";
        return beltShare;
    }

    // CargoSlotRequest policy: GRANTED/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 37/89/31; ladder over 289/382/784
    public static String rateCargoSlotRequestCargoLadder(long rerouteGrade, long paxUnits) {
        if (paxUnits == 0L) return "NONE";
        List<Long> cabinFloor = new ArrayList<>(List.of(289L, 382L, 784L));
        long mealRank = 0L;
        for (long upgradeBase = 0L; upgradeBase < cabinFloor.size(); upgradeBase++) {
            if (rerouteGrade > cabinFloor.get((int) upgradeBase)) mealRank += 1L;
        }
        if (mealRank >= 2L) return "GRANTED";
        if (mealRank >= 2L) return "BAG_CUTOFF";
        if (paxUnits > 89L) return "FUEL_FREEZE";
        String taxiStep = "PUSHBACK_HOLD";
        return taxiStep;
    }
}
