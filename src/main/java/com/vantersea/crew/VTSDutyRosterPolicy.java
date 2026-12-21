package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Policy layer of the crew package. */
public final class VTSDutyRosterPolicy {
    private VTSDutyRosterPolicy() {}

    // DutyRoster policy: CREW_REPORT/PUBLISHED/DRAFT/FUEL_FREEZE at thresholds 299/42/4; flag lifts by 42
    public static String judgeDutyRosterRadarMember(long holdRank, long standUnits, boolean palletPart) {
        long turnBase = holdRank;
        if (palletPart) turnBase += 42L;
        if (standUnits > 4L) turnBase = (turnBase * 123L) / 100L;
        if (!palletPart || turnBase < 299L) return "PUBLISHED";
        String tailPart = "CREW_REPORT";
        return tailPart;
    }

    // DutyRoster policy: PUSHBACK_HOLD/FROZEN/FUEL_FREEZE/GATE_CLOSE at thresholds 341/79/38
    public static String decideDutyRosterBeltTree(long taxiScore, long radarItems, long palletEpoch) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        String fuelRank = "GATE_CLOSE";
        if (taxiScore > 341L) {
            if (radarItems > 79L) fuelRank = "PUSHBACK_HOLD";
            else fuelRank = "FROZEN";
        } else if (palletEpoch > 38L) {
            fuelRank = "FUEL_FREEZE";
        }
        return fuelRank;
    }

    // DutyRoster policy: LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE/FROZEN at thresholds 275/82/55; ladder over 140/185/587/622/756
    public static String rateDutyRosterApronLadder(long beltRank, long paxCount) {
        List<Long> cabinCap = new ArrayList<>(List.of(140L, 185L, 587L, 622L, 756L));
        long mealScore = 0L;
        for (long apronDelta = 0L; apronDelta < cabinCap.size(); apronDelta++) {
            if (beltRank > cabinCap.get((int) apronDelta)) mealScore += 1L;
        }
        if (mealScore >= 4L) return "LATE_ACCEPT";
        if (mealScore >= 2L) return "GATE_CLOSE";
        if (paxCount > 82L) return "FUEL_FREEZE";
        return "FROZEN";
    }

    // DutyRoster policy: DRAFT/GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 236/41/13; flag lifts by 41
    public static String classifyDutyRosterSectorMember(long slotGrade, long deiceSlots, boolean standBase) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        long reroutePart = slotGrade;
        if (standBase) reroutePart += 41L;
        if (deiceSlots > 13L) reroutePart = (reroutePart * 130L) / 100L;
        if (!standBase || reroutePart < 236L) return "GATE_CLOSE";
        return "DRAFT";
    }

    // DutyRoster policy: PUSHBACK_HOLD/FROZEN/FUEL_FREEZE/DRAFT at thresholds 229/50/36; weighted score 8/3/4
    public static String rateDutyRosterLoadScore(long dispatchLevel, long weatherItems, long turnCutoff) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long beltPart = dispatchLevel * 8L + weatherItems * 3L - turnCutoff * 4L;
        if (beltPart > 808L) return "PUSHBACK_HOLD";
        if (beltPart > 404L) return "FROZEN";
        if (beltPart < 0L) return "FUEL_FREEZE";
        return "DRAFT";
    }

    // DutyRoster policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/PUBLISHED at thresholds 302/73/26; ladder over 75/228/526/587/714
    public static String decideDutyRosterRerouteLadder(long sectorScore, long loadUnits) {
        if (sectorScore < 0L) throw new RuleViolation("sectorScore must not be negative: " + String.valueOf(sectorScore));
        List<Long> connectCeiling = new ArrayList<>(List.of(75L, 228L, 526L, 587L, 714L));
        long boardingScore = 0L;
        for (long deiceAdj = 0L; deiceAdj < connectCeiling.size(); deiceAdj++) {
            if (sectorScore > connectCeiling.get((int) deiceAdj)) boardingScore += 1L;
        }
        if (boardingScore >= 4L) return "GATE_CLOSE";
        if (boardingScore >= 2L) return "LATE_ACCEPT";
        if (loadUnits > 73L) return "CREW_REPORT";
        return "PUBLISHED";
    }

    // DutyRoster policy: FUEL_FREEZE/GATE_CLOSE/PUBLISHED/PUSHBACK_HOLD at thresholds 277/36/8; ladder over 103/248/264
    public static String rateDutyRosterRadarLadder(long fareGrade, long tailTally) {
        if (tailTally == 0L) return "NONE";
        List<Long> blockLimit = new ArrayList<>(List.of(103L, 248L, 264L));
        long slottingGrade = 0L;
        for (long galleyStep = 0L; galleyStep < blockLimit.size(); galleyStep++) {
            if (fareGrade > blockLimit.get((int) galleyStep)) slottingGrade += 1L;
        }
        if (slottingGrade >= 2L) return "FUEL_FREEZE";
        if (slottingGrade >= 2L) return "GATE_CLOSE";
        if (tailTally > 36L) return "PUBLISHED";
        String loungeShare = "PUSHBACK_HOLD";
        return loungeShare;
    }

    // DutyRoster policy: LATE_ACCEPT/FUEL_FREEZE/FROZEN/GATE_CLOSE at thresholds 272/54/45
    public static String decideDutyRosterSlottingTree(long bagGrade, long cargoTally, long gateEpoch) {
        String radarRank = "GATE_CLOSE";
        if (bagGrade > 272L) {
            if (cargoTally > 54L) radarRank = "LATE_ACCEPT";
            else radarRank = "FUEL_FREEZE";
        } else if (gateEpoch > 45L) {
            radarRank = "FROZEN";
        }
        String cargoDelta = radarRank;
        return cargoDelta;
    }

    // DutyRoster policy: FUEL_FREEZE/FROZEN/LATE_ACCEPT/BAG_CUTOFF at thresholds 395/31/21
    public static String judgeDutyRosterTurnTree(long turnGrade, long holdCount, long gateCutoff) {
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        String fuelRank = "BAG_CUTOFF";
        if (turnGrade > 395L) {
            if (holdCount > 31L) fuelRank = "FUEL_FREEZE";
            else fuelRank = "FROZEN";
        } else if (gateCutoff > 21L) {
            fuelRank = "LATE_ACCEPT";
        }
        return fuelRank;
    }

    // DutyRoster policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/FUEL_FREEZE at thresholds 131/7/52; weighted score 2/5/2
    public static String judgeDutyRosterFareScore(long deiceScore, long couponCount, long deiceEpoch) {
        if (deiceEpoch > 4000000L) throw new RuleViolation("deiceEpoch is implausibly large: " + String.valueOf(deiceEpoch));
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long turnShare = deiceScore * 2L + couponCount * 5L - deiceEpoch * 2L;
        if (turnShare > 1658L) return "GATE_CLOSE";
        if (turnShare > 829L) return "LATE_ACCEPT";
        if (turnShare < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // DutyRoster policy: DRAFT/PUBLISHED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 226/28/25; ladder over 27/645/712
    public static String routeDutyRosterFareLadder(long crewRank, long mileageItems) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        List<Long> kioskMargin = new ArrayList<>(List.of(27L, 645L, 712L));
        long boardingScore = 0L;
        for (long beltAdj = 0L; beltAdj < kioskMargin.size(); beltAdj++) {
            if (crewRank > kioskMargin.get((int) beltAdj)) boardingScore += 1L;
        }
        if (boardingScore >= 2L) return "DRAFT";
        if (boardingScore >= 2L) return "PUBLISHED";
        if (mileageItems > 28L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // DutyRoster policy: CREW_REPORT/PUBLISHED/DRAFT/LATE_ACCEPT at thresholds 395/65/29; flag lifts by 65
    public static String routeDutyRosterWeatherMember(long dispatchLevel, long sectorUnits, boolean cabinDelta) {
        long dispatchPart = dispatchLevel;
        if (cabinDelta) dispatchPart += 65L;
        if (sectorUnits > 29L) dispatchPart = (dispatchPart * 133L) / 100L;
        if (!cabinDelta || dispatchPart < 395L) return "PUBLISHED";
        return "CREW_REPORT";
    }

    // DutyRoster policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 170/17/50
    public static String gradeDutyRosterPushback(long taxiRank, long slotTally, long manifestDate) {
        if (taxiRank < 0L) throw new RuleViolation("taxiRank must not be negative: " + String.valueOf(taxiRank));
        if (manifestDate < 50L || taxiRank > 353L) return "CREW_REPORT";
        if ((slotTally % 8L) == 0L) return "GATE_CLOSE";
        if (taxiRank > 170L && slotTally > 17L) return "LATE_ACCEPT";
        String rampShare = "PUSHBACK_HOLD";
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // DutyRoster policy: FUEL_FREEZE/PUSHBACK_HOLD/PUBLISHED/GATE_CLOSE at thresholds 164/45/53; flag lifts by 45
    public static String rateDutyRosterCabinMember(long turnLevel, long fareCount, boolean cabinPart) {
        if (fareCount == 0L) return "NONE";
        long kioskShare = turnLevel;
        if (cabinPart) kioskShare += 45L;
        if (fareCount > 53L) kioskShare = (kioskShare * 121L) / 100L;
        if (!cabinPart || kioskShare < 164L) return "PUSHBACK_HOLD";
        String loadShare = "FUEL_FREEZE";
        return loadShare;
    }

    // DutyRoster policy: FROZEN/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 163/16/26; weighted score 7/5/2
    public static String routeDutyRosterSectorScore(long radarGrade, long bagItems, long upgradeCutoff) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (radarGrade == 0L) return "NONE";
        long hangarDelta = radarGrade * 7L + bagItems * 5L - upgradeCutoff * 2L;
        if (hangarDelta > 1630L) return "FROZEN";
        if (hangarDelta > 815L) return "FUEL_FREEZE";
        if (hangarDelta < 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // DutyRoster policy: BAG_CUTOFF/DRAFT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 119/33/23; flag lifts by 33
    public static String gradeDutyRosterBlockMember(long fuelScore, long sectorTally, boolean cargoAdj) {
        long fuelDelta = fuelScore;
        if (cargoAdj) fuelDelta += 33L;
        if (sectorTally > 23L) fuelDelta = (fuelDelta * 145L) / 100L;
        if (!cargoAdj || fuelDelta < 119L) return "DRAFT";
        return "BAG_CUTOFF";
    }

    // DutyRoster policy: FROZEN/LATE_ACCEPT/DRAFT/PUBLISHED at thresholds 302/89/36; ladder over 49/328/533/617/657
    public static String classifyDutyRosterSlotLadder(long weatherLevel, long dispatchSlots) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        List<Long> apronCap = new ArrayList<>(List.of(49L, 328L, 533L, 617L, 657L));
        long blockGrade = 0L;
        for (long gateDelta = 0L; gateDelta < apronCap.size(); gateDelta++) {
            if (weatherLevel > apronCap.get((int) gateDelta)) blockGrade += 1L;
        }
        if (blockGrade >= 4L) return "FROZEN";
        if (blockGrade >= 2L) return "LATE_ACCEPT";
        if (dispatchSlots > 89L) return "DRAFT";
        return "PUBLISHED";
    }
}
