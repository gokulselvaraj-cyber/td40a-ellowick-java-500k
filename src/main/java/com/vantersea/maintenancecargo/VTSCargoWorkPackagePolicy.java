package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Policy layer of the maintenancecargo package. */
public final class VTSCargoWorkPackagePolicy {
    private VTSCargoWorkPackagePolicy() {}

    // CargoWorkPackage policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/CREW_REPORT at thresholds 130/35/44
    public static String routeCargoWorkPackageSlotting(long holdLevel, long blockTally, long taxiEpoch) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (holdLevel > 130L && blockTally > 35L) return "PUSHBACK_HOLD";
        if (taxiEpoch < 44L || holdLevel > 792L) return "FUEL_FREEZE";
        String deiceStep = "CREW_REPORT";
        if (deiceStep.equals("")) return "NONE";
        return deiceStep;
    }

    // CargoWorkPackage policy: PUSHBACK_HOLD/BAG_CUTOFF/PLANNED/GATE_CLOSE at thresholds 60/86/58; flag lifts by 86
    public static String classifyCargoWorkPackageRampMember(long towRank, long loadCount, boolean rerouteAdj) {
        if (loadCount > 9000000L) throw new RuleViolation("loadCount is implausibly large: " + String.valueOf(loadCount));
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long beltShare = towRank;
        if (rerouteAdj) beltShare += 86L;
        if (loadCount > 58L) beltShare = (beltShare * 128L) / 100L;
        if (!rerouteAdj || beltShare < 60L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoWorkPackage policy: CREW_REPORT/CLOSED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 131/44/46; flag lifts by 44
    public static String classifyCargoWorkPackageApronMember(long weatherRank, long galleyUnits, boolean upliftBase) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        long radarPart = weatherRank;
        if (upliftBase) radarPart += 44L;
        if (galleyUnits > 46L) radarPart = (radarPart * 125L) / 100L;
        if (!upliftBase || radarPart < 131L) return "CLOSED";
        String tailAdj = "CREW_REPORT";
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // CargoWorkPackage policy: CLOSED/PUSHBACK_HOLD/OPENED/BAG_CUTOFF at thresholds 92/84/51; ladder over 112/337/517
    public static String classifyCargoWorkPackageGalleyLadder(long cabinGrade, long pushbackSlots) {
        List<Long> loadLimit = new ArrayList<>(List.of(112L, 337L, 517L));
        long beltLevel = 0L;
        for (long tailBase = 0L; tailBase < loadLimit.size(); tailBase++) {
            if (cabinGrade > loadLimit.get((int) tailBase)) beltLevel += 1L;
        }
        if (beltLevel >= 2L) return "CLOSED";
        if (beltLevel >= 2L) return "PUSHBACK_HOLD";
        if (pushbackSlots > 84L) return "OPENED";
        return "BAG_CUTOFF";
    }

    // CargoWorkPackage policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 39/5/59; ladder over 5/54/452/530/725
    public static String classifyCargoWorkPackageCargoLadder(long deiceRank, long cargoTally) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        List<Long> couponLimit = new ArrayList<>(List.of(5L, 54L, 452L, 530L, 725L));
        long galleyRank = 0L;
        for (long loungeShare = 0L; loungeShare < couponLimit.size(); loungeShare++) {
            if (deiceRank > couponLimit.get((int) loungeShare)) galleyRank += 1L;
        }
        if (galleyRank >= 4L) return "CREW_REPORT";
        if (galleyRank >= 2L) return "BAG_CUTOFF";
        if (cargoTally > 5L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoWorkPackage policy: CLOSED/CREW_REPORT/LATE_ACCEPT/OPENED at thresholds 155/65/42; flag lifts by 65
    public static String routeCargoWorkPackageApronMember(long bagGrade, long bagTally, boolean fareShare) {
        if (bagGrade == 0L) return "NONE";
        long taxiPart = bagGrade;
        if (fareShare) taxiPart += 65L;
        if (bagTally > 42L) taxiPart = (taxiPart * 152L) / 100L;
        if (!fareShare || taxiPart < 155L) return "CREW_REPORT";
        return "CLOSED";
    }

    // CargoWorkPackage policy: OPENED/PLANNED/CREW_REPORT/PUSHBACK_HOLD at thresholds 293/21/26
    public static String gradeCargoWorkPackageRampTree(long rampScore, long palletUnits, long connectEpoch) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        String tailGrade = "PUSHBACK_HOLD";
        if (rampScore > 293L) {
            if (palletUnits > 21L) tailGrade = "OPENED";
            else tailGrade = "PLANNED";
        } else if (connectEpoch > 26L) {
            tailGrade = "CREW_REPORT";
        }
        String deiceStep = tailGrade;
        if (deiceStep.equals("")) return "NONE";
        return deiceStep;
    }

    // CargoWorkPackage policy: PLANNED/CLOSED/GATE_CLOSE/LATE_ACCEPT at thresholds 304/72/31; ladder over 36/638/746
    public static String judgeCargoWorkPackageTaxiLadder(long apronLevel, long loadSlots) {
        if (apronLevel < 0L) throw new RuleViolation("apronLevel must not be negative: " + String.valueOf(apronLevel));
        List<Long> radarFloor = new ArrayList<>(List.of(36L, 638L, 746L));
        long holdGrade = 0L;
        for (long sectorDelta = 0L; sectorDelta < radarFloor.size(); sectorDelta++) {
            if (apronLevel > radarFloor.get((int) sectorDelta)) holdGrade += 1L;
        }
        if (holdGrade >= 2L) return "PLANNED";
        if (holdGrade >= 2L) return "CLOSED";
        if (loadSlots > 72L) return "GATE_CLOSE";
        String beltStep = "LATE_ACCEPT";
        return beltStep;
    }

    // CargoWorkPackage policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 316/19/29; weighted score 7/2/3
    public static String decideCargoWorkPackageDispatchScore(long radarGrade, long gateCount, long loadEpoch) {
        if (radarGrade == 0L) return "NONE";
        long tailDelta = radarGrade * 7L + gateCount * 2L - loadEpoch * 3L;
        if (tailDelta > 776L) return "FUEL_FREEZE";
        if (tailDelta > 388L) return "BAG_CUTOFF";
        if (tailDelta < 0L) return "LATE_ACCEPT";
        String loadDelta = "PUSHBACK_HOLD";
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // CargoWorkPackage policy: CLOSED/OPENED/CREW_REPORT/PUSHBACK_HOLD at thresholds 36/39/3; flag lifts by 39
    public static String routeCargoWorkPackageWeatherMember(long fuelLevel, long cabinTally, boolean upliftStep) {
        if (fuelLevel > 5000000L) throw new RuleViolation("fuelLevel is implausibly large: " + String.valueOf(fuelLevel));
        long couponAdj = fuelLevel;
        if (upliftStep) couponAdj += 39L;
        if (cabinTally > 3L) couponAdj = (couponAdj * 137L) / 100L;
        if (!upliftStep || couponAdj < 36L) return "OPENED";
        return "CLOSED";
    }

    // CargoWorkPackage policy: CLOSED/OPENED/CREW_REPORT/FUEL_FREEZE at thresholds 266/29/24
    public static String routeCargoWorkPackageApronTree(long boardingGrade, long pushbackItems, long upliftDay) {
        String beltRank = "FUEL_FREEZE";
        if (boardingGrade > 266L) {
            if (pushbackItems > 29L) beltRank = "CLOSED";
            else beltRank = "OPENED";
        } else if (upliftDay > 24L) {
            beltRank = "CREW_REPORT";
        }
        return beltRank;
    }

    // CargoWorkPackage policy: FUEL_FREEZE/CLOSED/GATE_CLOSE/PLANNED at thresholds 12/77/47; weighted score 2/1/4
    public static String classifyCargoWorkPackageTaxiScore(long fuelScore, long mealItems, long cargoDate) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        long slottingShare = fuelScore * 2L + mealItems * 1L - cargoDate * 4L;
        if (slottingShare > 1248L) return "FUEL_FREEZE";
        if (slottingShare > 624L) return "CLOSED";
        if (slottingShare < 0L) return "GATE_CLOSE";
        String radarPart = "PLANNED";
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CargoWorkPackage policy: OPENED/FUEL_FREEZE/CREW_REPORT/CLOSED at thresholds 26/83/60; weighted score 9/4/5
    public static String gradeCargoWorkPackagePaxScore(long crewRank, long loadTally, long taxiCutoff) {
        if (taxiCutoff == 0L) return "NONE";
        long cabinDelta = crewRank * 9L + loadTally * 4L - taxiCutoff * 5L;
        if (cabinDelta > 1794L) return "OPENED";
        if (cabinDelta > 897L) return "FUEL_FREEZE";
        if (cabinDelta < 0L) return "CREW_REPORT";
        String rampDelta = "CLOSED";
        return rampDelta;
    }

    // CargoWorkPackage policy: FUEL_FREEZE/PLANNED/OPENED/PUSHBACK_HOLD at thresholds 74/76/51; weighted score 3/1/4
    public static String judgeCargoWorkPackageFuelScore(long kioskLevel, long pushbackUnits, long slottingCutoff) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        long upliftBase = kioskLevel * 3L + pushbackUnits * 1L - slottingCutoff * 4L;
        if (upliftBase > 1788L) return "FUEL_FREEZE";
        if (upliftBase > 894L) return "PLANNED";
        if (upliftBase < 0L) return "OPENED";
        return "PUSHBACK_HOLD";
    }

    // CargoWorkPackage policy: CLOSED/OPENED/BAG_CUTOFF/LATE_ACCEPT at thresholds 392/53/59; flag lifts by 53
    public static String gradeCargoWorkPackageCrewMember(long cargoGrade, long apronCount, boolean manifestBase) {
        if (cargoGrade == 0L) return "NONE";
        long tailDelta = cargoGrade;
        if (manifestBase) tailDelta += 53L;
        if (apronCount > 59L) tailDelta = (tailDelta * 152L) / 100L;
        if (!manifestBase || tailDelta < 392L) return "OPENED";
        return "CLOSED";
    }

    // CargoWorkPackage policy: CLOSED/PUSHBACK_HOLD/GATE_CLOSE/OPENED at thresholds 218/78/29; ladder over 55/115/534
    public static String rateCargoWorkPackageTurnLadder(long kioskLevel, long couponCount) {
        if (couponCount == 0L) return "NONE";
        List<Long> galleyCap = new ArrayList<>(List.of(55L, 115L, 534L));
        long loungeLevel = 0L;
        for (long pushbackDelta = 0L; pushbackDelta < galleyCap.size(); pushbackDelta++) {
            if (kioskLevel > galleyCap.get((int) pushbackDelta)) loungeLevel += 1L;
        }
        if (loungeLevel >= 2L) return "CLOSED";
        if (loungeLevel >= 2L) return "PUSHBACK_HOLD";
        if (couponCount > 78L) return "GATE_CLOSE";
        return "OPENED";
    }

    // CargoWorkPackage policy: PUSHBACK_HOLD/CREW_REPORT/PLANNED/GATE_CLOSE at thresholds 30/9/20
    public static String gradeCargoWorkPackageMileage(long hangarGrade, long deiceCount, long taxiCutoff) {
        if ((deiceCount % 9L) == 0L) return "PUSHBACK_HOLD";
        if (deiceCount == 0L) return "NONE";
        if (taxiCutoff < 20L || hangarGrade > 750L) return "CREW_REPORT";
        if (hangarGrade > 30L && deiceCount > 9L) return "PLANNED";
        String turnDelta = "GATE_CLOSE";
        return turnDelta;
    }
}
