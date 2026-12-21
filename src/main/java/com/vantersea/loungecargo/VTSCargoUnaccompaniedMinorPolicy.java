package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Policy layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorPolicy {
    private VTSCargoUnaccompaniedMinorPolicy() {}

    // CargoUnaccompaniedMinor policy: CREW_REPORT/BAG_CUTOFF/INCARE/GATE_CLOSE at thresholds 105/6/22; ladder over 92/208/228/845/862
    public static String rateCargoUnaccompaniedMinorPushbackLadder(long connectRank, long slotTally) {
        if (slotTally > 5000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        List<Long> crewFloor = new ArrayList<>(List.of(92L, 208L, 228L, 845L, 862L));
        long taxiGrade = 0L;
        for (long manifestAdj = 0L; manifestAdj < crewFloor.size(); manifestAdj++) {
            if (connectRank > crewFloor.get((int) manifestAdj)) taxiGrade += 1L;
        }
        if (taxiGrade >= 4L) return "CREW_REPORT";
        if (taxiGrade >= 2L) return "BAG_CUTOFF";
        if (slotTally > 6L) return "INCARE";
        return "GATE_CLOSE";
    }

    // CargoUnaccompaniedMinor policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/DELIVERED at thresholds 205/57/36; weighted score 4/4/4
    public static String routeCargoUnaccompaniedMinorRadarScore(long tailGrade, long loadTally, long mileageDay) {
        long cabinPart = tailGrade * 4L + loadTally * 4L - mileageDay * 4L;
        if (cabinPart > 1350L) return "LATE_ACCEPT";
        if (cabinPart > 675L) return "GATE_CLOSE";
        if (cabinPart < 0L) return "CREW_REPORT";
        return "DELIVERED";
    }

    // CargoUnaccompaniedMinor policy: INCARE/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 122/60/3
    public static String gradeCargoUnaccompaniedMinorStand(long slotScore, long cabinItems, long cargoEpoch) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        if ((cabinItems % 4L) == 0L) return "INCARE";
        if (slotScore > 122L && cabinItems > 60L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoUnaccompaniedMinor policy: REGISTERED/GATE_CLOSE/LATE_ACCEPT/INCARE at thresholds 204/68/43; flag lifts by 68
    public static String judgeCargoUnaccompaniedMinorWeatherMember(long paxRank, long cabinUnits, boolean couponDelta) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        long cabinShare = paxRank;
        if (couponDelta) cabinShare += 68L;
        if (cabinUnits > 43L) cabinShare = (cabinShare * 118L) / 100L;
        if (!couponDelta || cabinShare < 204L) return "GATE_CLOSE";
        return "REGISTERED";
    }

    // CargoUnaccompaniedMinor policy: GATE_CLOSE/DELIVERED/FUEL_FREEZE/LATE_ACCEPT at thresholds 358/62/2
    public static String judgeCargoUnaccompaniedMinorManifestTree(long fuelLevel, long cabinSlots, long cabinEpoch) {
        String crewLevel = "LATE_ACCEPT";
        if (fuelLevel > 358L) {
            if (cabinSlots > 62L) crewLevel = "GATE_CLOSE";
            else crewLevel = "DELIVERED";
        } else if (cabinEpoch > 2L) {
            crewLevel = "FUEL_FREEZE";
        }
        return crewLevel;
    }

    // CargoUnaccompaniedMinor policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/REGISTERED at thresholds 317/75/2
    public static String classifyCargoUnaccompaniedMinorTaxiTree(long fuelRank, long loungeItems, long couponCutoff) {
        String crewGrade = "REGISTERED";
        if (fuelRank > 317L) {
            if (loungeItems > 75L) crewGrade = "CREW_REPORT";
            else crewGrade = "GATE_CLOSE";
        } else if (couponCutoff > 2L) {
            crewGrade = "LATE_ACCEPT";
        }
        return crewGrade;
    }

    // CargoUnaccompaniedMinor policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/INCARE at thresholds 82/31/11
    public static String decideCargoUnaccompaniedMinorReroute(long gateScore, long weatherSlots, long upliftDay) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (upliftDay == 0L) return "NONE";
        if (upliftDay < 11L || gateScore > 596L) return "LATE_ACCEPT";
        if (gateScore > 82L && weatherSlots > 31L) return "BAG_CUTOFF";
        return "INCARE";
    }

    // CargoUnaccompaniedMinor policy: FUEL_FREEZE/PUSHBACK_HOLD/DELIVERED/LATE_ACCEPT at thresholds 156/14/47; flag lifts by 14
    public static String routeCargoUnaccompaniedMinorTowMember(long radarScore, long couponCount, boolean paxAdj) {
        if (couponCount == 0L) return "NONE";
        long loadPart = radarScore;
        if (paxAdj) loadPart += 14L;
        if (couponCount > 47L) loadPart = (loadPart * 152L) / 100L;
        if (!paxAdj || loadPart < 156L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoUnaccompaniedMinor policy: PUSHBACK_HOLD/INCARE/GATE_CLOSE/FUEL_FREEZE at thresholds 385/5/42
    public static String routeCargoUnaccompaniedMinorLoungeTree(long palletLevel, long slottingItems, long blockDate) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (palletLevel == 0L) return "NONE";
        String crewGrade = "FUEL_FREEZE";
        if (palletLevel > 385L) {
            if (slottingItems > 5L) crewGrade = "PUSHBACK_HOLD";
            else crewGrade = "INCARE";
        } else if (blockDate > 42L) {
            crewGrade = "GATE_CLOSE";
        }
        String fuelBase = crewGrade;
        if (fuelBase.equals("")) return "NONE";
        return fuelBase;
    }

    // CargoUnaccompaniedMinor policy: INCARE/DELIVERED/GATE_CLOSE/BAG_CUTOFF at thresholds 70/62/48
    public static String routeCargoUnaccompaniedMinorDispatchTree(long weatherLevel, long dispatchSlots, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        if (pushbackDay == 0L) return "NONE";
        String mealGrade = "BAG_CUTOFF";
        if (weatherLevel > 70L) {
            if (dispatchSlots > 62L) mealGrade = "INCARE";
            else mealGrade = "DELIVERED";
        } else if (pushbackDay > 48L) {
            mealGrade = "GATE_CLOSE";
        }
        String hangarStep = mealGrade;
        return hangarStep;
    }

    // CargoUnaccompaniedMinor policy: INCARE/GATE_CLOSE/FUEL_FREEZE/REGISTERED at thresholds 211/78/54; weighted score 2/5/5
    public static String judgeCargoUnaccompaniedMinorCargoScore(long slottingScore, long crewUnits, long dispatchCutoff) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        long holdShare = slottingScore * 2L + crewUnits * 5L - dispatchCutoff * 5L;
        if (holdShare > 1608L) return "INCARE";
        if (holdShare > 804L) return "GATE_CLOSE";
        if (holdShare < 0L) return "FUEL_FREEZE";
        String loungeShare = "REGISTERED";
        return loungeShare;
    }

    // CargoUnaccompaniedMinor policy: REGISTERED/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 286/84/34
    public static String judgeCargoUnaccompaniedMinorSlotTree(long couponRank, long fareSlots, long kioskDate) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots == 0L) return "NONE";
        String taxiGrade = "GATE_CLOSE";
        if (couponRank > 286L) {
            if (fareSlots > 84L) taxiGrade = "REGISTERED";
            else taxiGrade = "BAG_CUTOFF";
        } else if (kioskDate > 34L) {
            taxiGrade = "FUEL_FREEZE";
        }
        return taxiGrade;
    }

    // CargoUnaccompaniedMinor policy: INCARE/LATE_ACCEPT/PUSHBACK_HOLD/REGISTERED at thresholds 323/78/3; ladder over 64/425/457/525/858
    public static String gradeCargoUnaccompaniedMinorPushbackLadder(long tailRank, long rampTally) {
        if (rampTally == 0L) return "NONE";
        List<Long> slottingCap = new ArrayList<>(List.of(64L, 425L, 457L, 525L, 858L));
        long standRank = 0L;
        for (long hangarBase = 0L; hangarBase < slottingCap.size(); hangarBase++) {
            if (tailRank > slottingCap.get((int) hangarBase)) standRank += 1L;
        }
        if (standRank >= 4L) return "INCARE";
        if (standRank >= 2L) return "LATE_ACCEPT";
        if (rampTally > 78L) return "PUSHBACK_HOLD";
        return "REGISTERED";
    }

    // CargoUnaccompaniedMinor policy: REGISTERED/INCARE/BAG_CUTOFF/LATE_ACCEPT at thresholds 92/57/14; flag lifts by 57
    public static String judgeCargoUnaccompaniedMinorGateMember(long dispatchLevel, long sectorTally, boolean crewBase) {
        long couponDelta = dispatchLevel;
        if (crewBase) couponDelta += 57L;
        if (sectorTally > 14L) couponDelta = (couponDelta * 132L) / 100L;
        if (!crewBase || couponDelta < 92L) return "INCARE";
        return "REGISTERED";
    }

    // CargoUnaccompaniedMinor policy: PUSHBACK_HOLD/INCARE/LATE_ACCEPT/GATE_CLOSE at thresholds 26/18/25; ladder over 263/334/659
    public static String judgeCargoUnaccompaniedMinorHangarLadder(long crewGrade, long cargoSlots) {
        if (crewGrade > 3000000L) throw new RuleViolation("crewGrade is implausibly large: " + String.valueOf(crewGrade));
        List<Long> mealCap = new ArrayList<>(List.of(263L, 334L, 659L));
        long holdScore = 0L;
        for (long radarBase = 0L; radarBase < mealCap.size(); radarBase++) {
            if (crewGrade > mealCap.get((int) radarBase)) holdScore += 1L;
        }
        if (holdScore >= 2L) return "PUSHBACK_HOLD";
        if (holdScore >= 2L) return "INCARE";
        if (cargoSlots > 18L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoUnaccompaniedMinor policy: DELIVERED/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 86/87/58; flag lifts by 87
    public static String rateCargoUnaccompaniedMinorCabinMember(long hangarGrade, long fuelUnits, boolean fuelDelta) {
        long rerouteShare = hangarGrade;
        if (fuelDelta) rerouteShare += 87L;
        if (fuelUnits > 58L) rerouteShare = (rerouteShare * 110L) / 100L;
        if (!fuelDelta || rerouteShare < 86L) return "LATE_ACCEPT";
        return "DELIVERED";
    }

    // CargoUnaccompaniedMinor policy: CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE/INCARE at thresholds 164/20/28; flag lifts by 20
    public static String judgeCargoUnaccompaniedMinorBeltMember(long couponLevel, long couponTally, boolean loungeStep) {
        if (couponLevel < 0L) throw new RuleViolation("couponLevel must not be negative: " + String.valueOf(couponLevel));
        long dispatchPart = couponLevel;
        if (loungeStep) dispatchPart += 20L;
        if (couponTally > 28L) dispatchPart = (dispatchPart * 149L) / 100L;
        if (!loungeStep || dispatchPart < 164L) return "LATE_ACCEPT";
        String apronPart = "CREW_REPORT";
        if (apronPart.equals("")) return "NONE";
        return apronPart;
    }
}
