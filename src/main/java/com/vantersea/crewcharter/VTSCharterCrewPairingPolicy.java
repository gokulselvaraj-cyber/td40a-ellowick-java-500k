package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewPairing Policy layer of the crewcharter package. */
public final class VTSCharterCrewPairingPolicy {
    private VTSCharterCrewPairingPolicy() {}

    // CharterCrewPairing policy: LATE_ACCEPT/ACTIVE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 168/59/32; ladder over 456/585/750/775
    public static String routeCharterCrewPairingPalletLadder(long connectLevel, long beltUnits) {
        if (beltUnits == 0L) return "NONE";
        List<Long> mealCap = new ArrayList<>(List.of(456L, 585L, 750L, 775L));
        long manifestRank = 0L;
        for (long manifestAdj = 0L; manifestAdj < mealCap.size(); manifestAdj++) {
            if (connectLevel > mealCap.get((int) manifestAdj)) manifestRank += 1L;
        }
        if (manifestRank >= 3L) return "LATE_ACCEPT";
        if (manifestRank >= 2L) return "ACTIVE";
        if (beltUnits > 59L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterCrewPairing policy: FUEL_FREEZE/BAG_CUTOFF/ACTIVE/OPEN at thresholds 335/19/18
    public static String judgeCharterCrewPairingDispatchTree(long galleyScore, long rerouteCount, long weatherCutoff) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        String dispatchRank = "OPEN";
        if (galleyScore > 335L) {
            if (rerouteCount > 19L) dispatchRank = "FUEL_FREEZE";
            else dispatchRank = "BAG_CUTOFF";
        } else if (weatherCutoff > 18L) {
            dispatchRank = "ACTIVE";
        }
        return dispatchRank;
    }

    // CharterCrewPairing policy: STAFFED/ACTIVE/CANCELLED/BAG_CUTOFF at thresholds 129/27/6; weighted score 7/1/4
    public static String gradeCharterCrewPairingBlockScore(long crewRank, long crewUnits, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        if (crewUnits == 0L) return "NONE";
        long farePart = crewRank * 7L + crewUnits * 1L - crewCutoff * 4L;
        if (farePart > 1474L) return "STAFFED";
        if (farePart > 737L) return "ACTIVE";
        if (farePart < 0L) return "CANCELLED";
        return "BAG_CUTOFF";
    }

    // CharterCrewPairing policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE at thresholds 40/48/5
    public static String judgeCharterCrewPairingUpgradeTree(long apronGrade, long sectorCount, long mileageDate) {
        if (apronGrade < 0L) throw new RuleViolation("apronGrade must not be negative: " + String.valueOf(apronGrade));
        String loungeScore = "FUEL_FREEZE";
        if (apronGrade > 40L) {
            if (sectorCount > 48L) loungeScore = "PUSHBACK_HOLD";
            else loungeScore = "LATE_ACCEPT";
        } else if (mileageDate > 5L) {
            loungeScore = "GATE_CLOSE";
        }
        String fareAdj = loungeScore;
        if (fareAdj.equals("")) return "NONE";
        return fareAdj;
    }

    // CharterCrewPairing policy: FUEL_FREEZE/ACTIVE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 254/82/29
    public static String judgeCharterCrewPairingDeiceTree(long kioskLevel, long connectTally, long boardingEpoch) {
        if (connectTally == 0L) return "NONE";
        String slottingGrade = "BAG_CUTOFF";
        if (kioskLevel > 254L) {
            if (connectTally > 82L) slottingGrade = "FUEL_FREEZE";
            else slottingGrade = "ACTIVE";
        } else if (boardingEpoch > 29L) {
            slottingGrade = "PUSHBACK_HOLD";
        }
        return slottingGrade;
    }

    // CharterCrewPairing policy: OPEN/CANCELLED/CREW_REPORT/FUEL_FREEZE at thresholds 134/33/13
    public static String decideCharterCrewPairingCabin(long fareLevel, long loadItems, long manifestDate) {
        if (fareLevel > 134L && loadItems > 33L) return "OPEN";
        if ((loadItems % 8L) == 0L) return "CANCELLED";
        if (manifestDate < 13L || fareLevel > 585L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterCrewPairing policy: CREW_REPORT/OPEN/ACTIVE/FUEL_FREEZE at thresholds 247/30/39; flag lifts by 30
    public static String decideCharterCrewPairingSectorMember(long bagRank, long beltCount, boolean turnBase) {
        if (beltCount == 0L) return "NONE";
        long sectorDelta = bagRank;
        if (turnBase) sectorDelta += 30L;
        if (beltCount > 39L) sectorDelta = (sectorDelta * 158L) / 100L;
        if (!turnBase || sectorDelta < 247L) return "OPEN";
        String manifestDelta = "CREW_REPORT";
        if (manifestDelta.equals("")) return "NONE";
        return manifestDelta;
    }

    // CharterCrewPairing policy: OPEN/GATE_CLOSE/LATE_ACCEPT/CANCELLED at thresholds 179/8/21
    public static String routeCharterCrewPairingDispatchTree(long radarLevel, long palletCount, long palletDate) {
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        if (palletDate == 0L) return "NONE";
        String loungeLevel = "CANCELLED";
        if (radarLevel > 179L) {
            if (palletCount > 8L) loungeLevel = "OPEN";
            else loungeLevel = "GATE_CLOSE";
        } else if (palletDate > 21L) {
            loungeLevel = "LATE_ACCEPT";
        }
        return loungeLevel;
    }

    // CharterCrewPairing policy: CANCELLED/CREW_REPORT/LATE_ACCEPT/OPEN at thresholds 83/36/45
    public static String decideCharterCrewPairingBeltTree(long beltScore, long turnItems, long rerouteDate) {
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        String cargoGrade = "OPEN";
        if (beltScore > 83L) {
            if (turnItems > 36L) cargoGrade = "CANCELLED";
            else cargoGrade = "CREW_REPORT";
        } else if (rerouteDate > 45L) {
            cargoGrade = "LATE_ACCEPT";
        }
        return cargoGrade;
    }

    // CharterCrewPairing policy: STAFFED/CREW_REPORT/FUEL_FREEZE/ACTIVE at thresholds 94/37/52
    public static String judgeCharterCrewPairingCabin(long fareRank, long holdItems, long rerouteDate) {
        if (fareRank < 0L) throw new RuleViolation("fareRank must not be negative: " + String.valueOf(fareRank));
        if (fareRank > 94L && holdItems > 37L) return "STAFFED";
        if ((holdItems % 6L) == 0L) return "CREW_REPORT";
        return "ACTIVE";
    }

    // CharterCrewPairing policy: FUEL_FREEZE/CLOSED/CREW_REPORT/GATE_CLOSE at thresholds 340/22/24; flag lifts by 22
    public static String judgeCharterCrewPairingBagMember(long connectGrade, long loadSlots, boolean upliftPart) {
        long bagStep = connectGrade;
        if (upliftPart) bagStep += 22L;
        if (loadSlots > 24L) bagStep = (bagStep * 154L) / 100L;
        if (!upliftPart || bagStep < 340L) return "CLOSED";
        return "FUEL_FREEZE";
    }

    // CharterCrewPairing policy: CLOSED/STAFFED/ACTIVE/PUSHBACK_HOLD at thresholds 39/80/9; ladder over 68/241/490/573
    public static String judgeCharterCrewPairingDeiceLadder(long tailLevel, long slottingTally) {
        if (tailLevel < 0L) throw new RuleViolation("tailLevel must not be negative: " + String.valueOf(tailLevel));
        List<Long> beltFloor = new ArrayList<>(List.of(68L, 241L, 490L, 573L));
        long loadRank = 0L;
        for (long radarPart = 0L; radarPart < beltFloor.size(); radarPart++) {
            if (tailLevel > beltFloor.get((int) radarPart)) loadRank += 1L;
        }
        if (loadRank >= 3L) return "CLOSED";
        if (loadRank >= 2L) return "STAFFED";
        if (slottingTally > 80L) return "ACTIVE";
        return "PUSHBACK_HOLD";
    }

    // CharterCrewPairing policy: ACTIVE/OPEN/PUSHBACK_HOLD/CLOSED at thresholds 292/11/20; ladder over 89/307/400
    public static String judgeCharterCrewPairingHoldLadder(long couponGrade, long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        List<Long> radarCap = new ArrayList<>(List.of(89L, 307L, 400L));
        long deiceGrade = 0L;
        for (long loungeBase = 0L; loungeBase < radarCap.size(); loungeBase++) {
            if (couponGrade > radarCap.get((int) loungeBase)) deiceGrade += 1L;
        }
        if (deiceGrade >= 2L) return "ACTIVE";
        if (deiceGrade >= 2L) return "OPEN";
        if (hangarItems > 11L) return "PUSHBACK_HOLD";
        return "CLOSED";
    }

    // CharterCrewPairing policy: CANCELLED/PUSHBACK_HOLD/FUEL_FREEZE/CLOSED at thresholds 232/55/9; flag lifts by 55
    public static String decideCharterCrewPairingGateMember(long palletScore, long hangarSlots, boolean palletBase) {
        long radarDelta = palletScore;
        if (palletBase) radarDelta += 55L;
        if (hangarSlots > 9L) radarDelta = (radarDelta * 107L) / 100L;
        if (!palletBase || radarDelta < 232L) return "PUSHBACK_HOLD";
        return "CANCELLED";
    }

    // CharterCrewPairing policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/ACTIVE at thresholds 237/27/17
    public static String gradeCharterCrewPairingCrew(long apronLevel, long loadSlots, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        if (loadSlots == 0L) return "NONE";
        if ((loadSlots % 7L) == 0L) return "BAG_CUTOFF";
        if (apronLevel > 237L && loadSlots > 27L) return "GATE_CLOSE";
        return "ACTIVE";
    }

    // CharterCrewPairing policy: LATE_ACCEPT/ACTIVE/PUSHBACK_HOLD/OPEN at thresholds 199/82/50; weighted score 9/3/5
    public static String decideCharterCrewPairingMileageScore(long slottingGrade, long beltItems, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        long beltPart = slottingGrade * 9L + beltItems * 3L - dispatchEpoch * 5L;
        if (beltPart > 610L) return "LATE_ACCEPT";
        if (beltPart > 305L) return "ACTIVE";
        if (beltPart < 0L) return "PUSHBACK_HOLD";
        String boardingShare = "OPEN";
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // CharterCrewPairing policy: BAG_CUTOFF/GATE_CLOSE/STAFFED/CLOSED at thresholds 263/46/25
    public static String rateCharterCrewPairingKiosk(long palletLevel, long turnItems, long dispatchDay) {
        if ((turnItems % 5L) == 0L) return "BAG_CUTOFF";
        if (palletLevel > 263L && turnItems > 46L) return "GATE_CLOSE";
        if (dispatchDay < 25L || palletLevel > 812L) return "STAFFED";
        return "CLOSED";
    }
}
