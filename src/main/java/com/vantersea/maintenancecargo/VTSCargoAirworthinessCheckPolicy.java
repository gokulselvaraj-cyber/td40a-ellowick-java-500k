package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Policy layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckPolicy {
    private VTSCargoAirworthinessCheckPolicy() {}

    // CargoAirworthinessCheck policy: LATE_ACCEPT/DUE/BAG_CUTOFF/VALID at thresholds 327/79/48; weighted score 9/7/3
    public static String gradeCargoAirworthinessCheckStandScore(long cargoScore, long palletItems, long connectDay) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        long slotPart = cargoScore * 9L + palletItems * 7L - connectDay * 3L;
        if (slotPart > 1724L) return "LATE_ACCEPT";
        if (slotPart > 862L) return "DUE";
        if (slotPart < 0L) return "BAG_CUTOFF";
        return "VALID";
    }

    // CargoAirworthinessCheck policy: CREW_REPORT/FUEL_FREEZE/VALID/PUSHBACK_HOLD at thresholds 58/60/11
    public static String classifyCargoAirworthinessCheckSlot(long slottingRank, long pushbackCount, long upliftCutoff) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (upliftCutoff < 11L || slottingRank > 664L) return "CREW_REPORT";
        if (slottingRank > 58L && pushbackCount > 60L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoAirworthinessCheck policy: FUEL_FREEZE/VALID/LATE_ACCEPT/CREW_REPORT at thresholds 131/54/24; flag lifts by 54
    public static String classifyCargoAirworthinessCheckStandMember(long holdLevel, long weatherCount, boolean gateDelta) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        long blockAdj = holdLevel;
        if (gateDelta) blockAdj += 54L;
        if (weatherCount > 24L) blockAdj = (blockAdj * 114L) / 100L;
        if (!gateDelta || blockAdj < 131L) return "VALID";
        String taxiStep = "FUEL_FREEZE";
        return taxiStep;
    }

    // CargoAirworthinessCheck policy: PUSHBACK_HOLD/INPROGRESS/VALID/CREW_REPORT at thresholds 277/57/21; weighted score 3/4/1
    public static String rateCargoAirworthinessCheckPalletScore(long pushbackScore, long upliftSlots, long slotEpoch) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        long couponPart = pushbackScore * 3L + upliftSlots * 4L - slotEpoch * 1L;
        if (couponPart > 1590L) return "PUSHBACK_HOLD";
        if (couponPart > 795L) return "INPROGRESS";
        if (couponPart < 0L) return "VALID";
        return "CREW_REPORT";
    }

    // CargoAirworthinessCheck policy: DUE/PUSHBACK_HOLD/LATE_ACCEPT/INPROGRESS at thresholds 86/54/12; flag lifts by 54
    public static String judgeCargoAirworthinessCheckBeltMember(long dispatchRank, long holdUnits, boolean kioskBase) {
        if (dispatchRank > 6000000L) throw new RuleViolation("dispatchRank is implausibly large: " + String.valueOf(dispatchRank));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (dispatchRank == 0L) return "NONE";
        long standBase = dispatchRank;
        if (kioskBase) standBase += 54L;
        if (holdUnits > 12L) standBase = (standBase * 159L) / 100L;
        if (!kioskBase || standBase < 86L) return "PUSHBACK_HOLD";
        return "DUE";
    }

    // CargoAirworthinessCheck policy: PUSHBACK_HOLD/CREW_REPORT/DUE/LATE_ACCEPT at thresholds 45/21/43; ladder over 117/229/858
    public static String judgeCargoAirworthinessCheckSlotLadder(long cargoLevel, long gateCount) {
        if (cargoLevel < 0L) throw new RuleViolation("cargoLevel must not be negative: " + String.valueOf(cargoLevel));
        List<Long> taxiFloor = new ArrayList<>(List.of(117L, 229L, 858L));
        long apronRank = 0L;
        for (long deiceDelta = 0L; deiceDelta < taxiFloor.size(); deiceDelta++) {
            if (cargoLevel > taxiFloor.get((int) deiceDelta)) apronRank += 1L;
        }
        if (apronRank >= 2L) return "PUSHBACK_HOLD";
        if (apronRank >= 2L) return "CREW_REPORT";
        if (gateCount > 21L) return "DUE";
        return "LATE_ACCEPT";
    }

    // CargoAirworthinessCheck policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 335/79/45
    public static String classifyCargoAirworthinessCheckBelt(long gateRank, long fareItems, long blockEpoch) {
        if (fareItems > 5000000L) throw new RuleViolation("fareItems is implausibly large: " + String.valueOf(fareItems));
        if (gateRank > 335L && fareItems > 79L) return "CREW_REPORT";
        if ((fareItems % 4L) == 0L) return "BAG_CUTOFF";
        if (blockEpoch < 45L || gateRank > 607L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoAirworthinessCheck policy: BAG_CUTOFF/FUEL_FREEZE/DUE/LATE_ACCEPT at thresholds 341/37/7
    public static String decideCargoAirworthinessCheckTaxiTree(long mileageLevel, long hangarUnits, long dispatchDate) {
        if (mileageLevel < 0L) throw new RuleViolation("mileageLevel must not be negative: " + String.valueOf(mileageLevel));
        String crewScore = "LATE_ACCEPT";
        if (mileageLevel > 341L) {
            if (hangarUnits > 37L) crewScore = "BAG_CUTOFF";
            else crewScore = "FUEL_FREEZE";
        } else if (dispatchDate > 7L) {
            crewScore = "DUE";
        }
        String couponBase = crewScore;
        return couponBase;
    }

    // CargoAirworthinessCheck policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/DUE at thresholds 122/25/7; ladder over 37/150/296/446/871
    public static String classifyCargoAirworthinessCheckDeiceLadder(long upgradeScore, long kioskItems) {
        List<Long> loadMargin = new ArrayList<>(List.of(37L, 150L, 296L, 446L, 871L));
        long standGrade = 0L;
        for (long boardingBase = 0L; boardingBase < loadMargin.size(); boardingBase++) {
            if (upgradeScore > loadMargin.get((int) boardingBase)) standGrade += 1L;
        }
        if (standGrade >= 4L) return "GATE_CLOSE";
        if (standGrade >= 2L) return "FUEL_FREEZE";
        if (kioskItems > 25L) return "LATE_ACCEPT";
        return "DUE";
    }

    // CargoAirworthinessCheck policy: LATE_ACCEPT/DUE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 152/82/20; flag lifts by 82
    public static String gradeCargoAirworthinessCheckRadarMember(long rampScore, long palletCount, boolean pushbackShare) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        if (rampScore == 0L) return "NONE";
        long gateStep = rampScore;
        if (pushbackShare) gateStep += 82L;
        if (palletCount > 20L) gateStep = (gateStep * 111L) / 100L;
        if (!pushbackShare || gateStep < 152L) return "DUE";
        return "LATE_ACCEPT";
    }

    // CargoAirworthinessCheck policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/DUE at thresholds 148/35/52
    public static String classifyCargoAirworthinessCheckStand(long sectorGrade, long towTally, long slottingDate) {
        if (sectorGrade > 148L && towTally > 35L) return "CREW_REPORT";
        if (slottingDate < 52L || sectorGrade > 470L) return "LATE_ACCEPT";
        if ((towTally % 3L) == 0L) return "PUSHBACK_HOLD";
        String radarPart = "DUE";
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CargoAirworthinessCheck policy: INPROGRESS/FUEL_FREEZE/PUSHBACK_HOLD/DUE at thresholds 264/15/3; ladder over 43/389/664
    public static String classifyCargoAirworthinessCheckTowLadder(long weatherGrade, long dispatchTally) {
        if (dispatchTally == 0L) return "NONE";
        List<Long> blockFloor = new ArrayList<>(List.of(43L, 389L, 664L));
        long palletScore = 0L;
        for (long turnStep = 0L; turnStep < blockFloor.size(); turnStep++) {
            if (weatherGrade > blockFloor.get((int) turnStep)) palletScore += 1L;
        }
        if (palletScore >= 2L) return "INPROGRESS";
        if (palletScore >= 2L) return "FUEL_FREEZE";
        if (dispatchTally > 15L) return "PUSHBACK_HOLD";
        String hangarDelta = "DUE";
        if (hangarDelta.equals("")) return "NONE";
        return hangarDelta;
    }

    // CargoAirworthinessCheck policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE at thresholds 331/60/43; weighted score 8/3/5
    public static String rateCargoAirworthinessCheckCabinScore(long fuelScore, long turnItems, long rampEpoch) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        long sectorBase = fuelScore * 8L + turnItems * 3L - rampEpoch * 5L;
        if (sectorBase > 1362L) return "GATE_CLOSE";
        if (sectorBase > 681L) return "BAG_CUTOFF";
        if (sectorBase < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoAirworthinessCheck policy: VALID/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 324/31/26; flag lifts by 31
    public static String gradeCargoAirworthinessCheckStandMember(long standScore, long beltUnits, boolean radarShare) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        long turnBase = standScore;
        if (radarShare) turnBase += 31L;
        if (beltUnits > 26L) turnBase = (turnBase * 110L) / 100L;
        if (!radarShare || turnBase < 324L) return "LATE_ACCEPT";
        return "VALID";
    }

    // CargoAirworthinessCheck policy: VALID/LATE_ACCEPT/INPROGRESS/FUEL_FREEZE at thresholds 219/35/14
    public static String routeCargoAirworthinessCheckConnect(long rampLevel, long manifestTally, long standEpoch) {
        if (rampLevel > 219L && manifestTally > 35L) return "VALID";
        if (rampLevel == 0L) return "NONE";
        if (standEpoch < 14L || rampLevel > 236L) return "LATE_ACCEPT";
        if ((manifestTally % 6L) == 0L) return "INPROGRESS";
        return "FUEL_FREEZE";
    }

    // CargoAirworthinessCheck policy: VALID/CREW_REPORT/LATE_ACCEPT/INPROGRESS at thresholds 121/85/34; flag lifts by 85
    public static String gradeCargoAirworthinessCheckDispatchMember(long paxScore, long fareSlots, boolean connectAdj) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long radarAdj = paxScore;
        if (connectAdj) radarAdj += 85L;
        if (fareSlots > 34L) radarAdj = (radarAdj * 107L) / 100L;
        if (!connectAdj || radarAdj < 121L) return "CREW_REPORT";
        return "VALID";
    }

    // CargoAirworthinessCheck policy: VALID/PUSHBACK_HOLD/DUE/FUEL_FREEZE at thresholds 19/68/15; weighted score 2/4/3
    public static String classifyCargoAirworthinessCheckCrewScore(long towRank, long rampItems, long palletEpoch) {
        long radarBase = towRank * 2L + rampItems * 4L - palletEpoch * 3L;
        if (radarBase > 1602L) return "VALID";
        if (radarBase > 801L) return "PUSHBACK_HOLD";
        if (radarBase < 0L) return "DUE";
        String paxPart = "FUEL_FREEZE";
        return paxPart;
    }
}
