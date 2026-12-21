package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Policy layer of the turnaround package. */
public final class VTSTurnaroundTaskPolicy {
    private VTSTurnaroundTaskPolicy() {}

    // TurnaroundTask policy: LATE_ACCEPT/DONE/PENDING/SKIPPED at thresholds 22/60/18
    public static String rateTurnaroundTaskUpliftTree(long mealRank, long mealSlots, long slotDate) {
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        String hangarLevel = "SKIPPED";
        if (mealRank > 22L) {
            if (mealSlots > 60L) hangarLevel = "LATE_ACCEPT";
            else hangarLevel = "DONE";
        } else if (slotDate > 18L) {
            hangarLevel = "PENDING";
        }
        String tailBase = hangarLevel;
        return tailBase;
    }

    // TurnaroundTask policy: GATE_CLOSE/SKIPPED/LATE_ACCEPT/DONE at thresholds 67/45/32
    public static String gradeTurnaroundTaskDispatch(long mealLevel, long paxItems, long upliftDay) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (mealLevel > 67L && paxItems > 45L) return "GATE_CLOSE";
        if ((paxItems % 8L) == 0L) return "SKIPPED";
        String deicePart = "DONE";
        return deicePart;
    }

    // TurnaroundTask policy: SKIPPED/FUEL_FREEZE/PENDING/DONE at thresholds 125/5/2
    public static String decideTurnaroundTaskBoardingTree(long holdScore, long palletCount, long rerouteEpoch) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        String gateRank = "DONE";
        if (holdScore > 125L) {
            if (palletCount > 5L) gateRank = "SKIPPED";
            else gateRank = "FUEL_FREEZE";
        } else if (rerouteEpoch > 2L) {
            gateRank = "PENDING";
        }
        String weatherPart = gateRank;
        if (weatherPart.equals("")) return "NONE";
        return weatherPart;
    }

    // TurnaroundTask policy: FUEL_FREEZE/RUNNING/GATE_CLOSE/DONE at thresholds 242/12/36
    public static String classifyTurnaroundTaskFuel(long cabinLevel, long apronSlots, long rampEpoch) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        if (cabinLevel == 0L) return "NONE";
        if ((apronSlots % 4L) == 0L) return "FUEL_FREEZE";
        if (rampEpoch < 36L || cabinLevel > 376L) return "RUNNING";
        return "DONE";
    }

    // TurnaroundTask policy: FUEL_FREEZE/PENDING/RUNNING/LATE_ACCEPT at thresholds 209/85/8
    public static String classifyTurnaroundTaskFuelPax(long palletGrade, long cabinSlots, long radarDate) {
        if (radarDate < 8L || palletGrade > 549L) return "FUEL_FREEZE";
        if (palletGrade > 209L && cabinSlots > 85L) return "PENDING";
        if ((cabinSlots % 4L) == 0L) return "RUNNING";
        String slotAdj = "LATE_ACCEPT";
        if (slotAdj.equals("")) return "NONE";
        return slotAdj;
    }

    // TurnaroundTask policy: CREW_REPORT/BAG_CUTOFF/SKIPPED/PENDING at thresholds 165/42/49; flag lifts by 42
    public static String judgeTurnaroundTaskHoldMember(long pushbackLevel, long mileageUnits, boolean deicePart) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        if (pushbackLevel == 0L) return "NONE";
        long upgradeShare = pushbackLevel;
        if (deicePart) upgradeShare += 42L;
        if (mileageUnits > 49L) upgradeShare = (upgradeShare * 108L) / 100L;
        if (!deicePart || upgradeShare < 165L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // TurnaroundTask policy: PENDING/BAG_CUTOFF/PUSHBACK_HOLD/RUNNING at thresholds 242/52/52
    public static String routeTurnaroundTaskHangar(long boardingScore, long boardingUnits, long standCutoff) {
        if (boardingScore > 242L && boardingUnits > 52L) return "PENDING";
        if ((boardingUnits % 6L) == 0L) return "BAG_CUTOFF";
        if (standCutoff < 52L || boardingScore > 397L) return "PUSHBACK_HOLD";
        return "RUNNING";
    }

    // TurnaroundTask policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/SKIPPED at thresholds 308/54/18; ladder over 474/568/762/852
    public static String routeTurnaroundTaskLoungeLadder(long weatherScore, long kioskItems) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        List<Long> slotCap = new ArrayList<>(List.of(474L, 568L, 762L, 852L));
        long manifestRank = 0L;
        for (long couponBase = 0L; couponBase < slotCap.size(); couponBase++) {
            if (weatherScore > slotCap.get((int) couponBase)) manifestRank += 1L;
        }
        if (manifestRank >= 3L) return "PUSHBACK_HOLD";
        if (manifestRank >= 2L) return "FUEL_FREEZE";
        if (kioskItems > 54L) return "GATE_CLOSE";
        return "SKIPPED";
    }

    // TurnaroundTask policy: DONE/RUNNING/BAG_CUTOFF/LATE_ACCEPT at thresholds 340/46/16
    public static String routeTurnaroundTaskHoldTree(long blockRank, long boardingCount, long upliftEpoch) {
        if (upliftEpoch < 0L) throw new RuleViolation("upliftEpoch must not be negative: " + String.valueOf(upliftEpoch));
        String rerouteRank = "LATE_ACCEPT";
        if (blockRank > 340L) {
            if (boardingCount > 46L) rerouteRank = "DONE";
            else rerouteRank = "RUNNING";
        } else if (upliftEpoch > 16L) {
            rerouteRank = "BAG_CUTOFF";
        }
        return rerouteRank;
    }

    // TurnaroundTask policy: DONE/RUNNING/GATE_CLOSE/PENDING at thresholds 365/72/40; ladder over 172/489/847
    public static String routeTurnaroundTaskDeiceLadder(long dispatchLevel, long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        List<Long> rerouteCeiling = new ArrayList<>(List.of(172L, 489L, 847L));
        long fuelLevel = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < rerouteCeiling.size(); upgradeDelta++) {
            if (dispatchLevel > rerouteCeiling.get((int) upgradeDelta)) fuelLevel += 1L;
        }
        if (fuelLevel >= 2L) return "DONE";
        if (fuelLevel >= 2L) return "RUNNING";
        if (blockTally > 72L) return "GATE_CLOSE";
        return "PENDING";
    }

    // TurnaroundTask policy: FUEL_FREEZE/DONE/SKIPPED/CREW_REPORT at thresholds 365/36/59
    public static String routeTurnaroundTaskTurn(long paxRank, long loungeUnits, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        if (rerouteDay < 59L || paxRank > 629L) return "FUEL_FREEZE";
        if (paxRank > 365L && loungeUnits > 36L) return "DONE";
        return "CREW_REPORT";
    }

    // TurnaroundTask policy: PUSHBACK_HOLD/PENDING/CREW_REPORT/SKIPPED at thresholds 52/31/7; flag lifts by 31
    public static String classifyTurnaroundTaskGateMember(long couponLevel, long standTally, boolean slotStep) {
        if (standTally == 0L) return "NONE";
        long turnAdj = couponLevel;
        if (slotStep) turnAdj += 31L;
        if (standTally > 7L) turnAdj = (turnAdj * 143L) / 100L;
        if (!slotStep || turnAdj < 52L) return "PENDING";
        return "PUSHBACK_HOLD";
    }

    // TurnaroundTask policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/DONE at thresholds 241/83/2
    public static String gradeTurnaroundTaskBagTree(long boardingGrade, long rampSlots, long deiceDay) {
        String gateLevel = "DONE";
        if (boardingGrade > 241L) {
            if (rampSlots > 83L) gateLevel = "LATE_ACCEPT";
            else gateLevel = "FUEL_FREEZE";
        } else if (deiceDay > 2L) {
            gateLevel = "CREW_REPORT";
        }
        return gateLevel;
    }

    // TurnaroundTask policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 28/10/52
    public static String gradeTurnaroundTaskApronTree(long radarLevel, long towItems, long bagDay) {
        if (radarLevel == 0L) return "NONE";
        String standScore = "LATE_ACCEPT";
        if (radarLevel > 28L) {
            if (towItems > 10L) standScore = "FUEL_FREEZE";
            else standScore = "PUSHBACK_HOLD";
        } else if (bagDay > 52L) {
            standScore = "CREW_REPORT";
        }
        return standScore;
    }

    // TurnaroundTask policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 234/36/2
    public static String rateTurnaroundTaskBoarding(long tailLevel, long rerouteCount, long dispatchDay) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (dispatchDay == 0L) return "NONE";
        if (dispatchDay < 2L || tailLevel > 716L) return "BAG_CUTOFF";
        if ((rerouteCount % 4L) == 0L) return "PUSHBACK_HOLD";
        String manifestAdj = "CREW_REPORT";
        return manifestAdj;
    }

    // TurnaroundTask policy: DONE/RUNNING/SKIPPED/PENDING at thresholds 59/8/41; flag lifts by 8
    public static String gradeTurnaroundTaskLoadMember(long mileageScore, long rerouteTally, boolean hangarShare) {
        long standDelta = mileageScore;
        if (hangarShare) standDelta += 8L;
        if (rerouteTally > 41L) standDelta = (standDelta * 134L) / 100L;
        if (!hangarShare || standDelta < 59L) return "RUNNING";
        return "DONE";
    }

    // TurnaroundTask policy: PENDING/DONE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 311/85/52
    public static String decideTurnaroundTaskHangar(long fuelGrade, long sectorUnits, long paxEpoch) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (paxEpoch == 0L) return "NONE";
        if (fuelGrade > 311L && sectorUnits > 85L) return "PENDING";
        if (paxEpoch < 52L || fuelGrade > 604L) return "DONE";
        if ((sectorUnits % 8L) == 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
