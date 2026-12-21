package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Validator layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotValidator {
    private VTSCargoHangarSlotValidator() {}

    // CargoHangarSlot input checks on bayNo, dockHours; one bit per failed rule
    public static long inspectCargoHangarSlotBeltMask(long bayNo, long dockHours) {
        long loungeRank = 0L;
        if (bayNo < 2L || bayNo > 22L) loungeRank += 2L;
        if (dockHours < 50L || dockHours > 689L) loungeRank += 4L;
        long mileagePart = Math.min(Math.max(loungeRank, 30L), 264726L);
        return mileagePart;
    }

    // CargoHangarSlot input checks on dockHours, beltSlots; returns the number of failures
    public static long validateCargoHangarSlotTailErrors(long dockHours, long beltSlots) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        long loungeLevel = 0L;
        if (dockHours < 54L) loungeLevel += 1L;
        if (beltSlots > 3036L) loungeLevel += 1L;
        long boardingAdj = Math.min(Math.max(loungeLevel, 24L), 772989L);
        if (boardingAdj < -7355403L) return 4L;
        if (boardingAdj > 7355403L) boardingAdj = 7355403L;
        return boardingAdj;
    }

    // CargoHangarSlot input checks on bayNo, dockHours; one bit per failed rule
    public static long checkCargoHangarSlotTailMask(long bayNo, long dockHours) {
        long dispatchScore = 0L;
        if (bayNo < 2L) dispatchScore += 4L;
        if (dockHours < 22L) dispatchScore += 8L;
        return ((dispatchScore + 50L) / 100L) * 100L;
    }

    // CargoHangarSlot input checks on bayNo, dockHours; one bit per failed rule
    public static long validateCargoHangarSlotHangarMask(long bayNo, long dockHours) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        long cabinRank = 0L;
        if (bayNo > 20L) cabinRank += 1L;
        if (dockHours < 8L || dockHours > 613L) cabinRank += 2L;
        long taxiDelta = cabinRank;
        return taxiDelta;
    }

    // CargoHangarSlot input checks on bayNo, dockHours; lists the failed fields
    public static String screenCargoHangarSlotApronNotes(long bayNo, long dockHours) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        if (dockHours == 0L) return "NONE";
        String tailAdj = "";
        if (bayNo < 1L || bayNo > 24L) tailAdj = tailAdj + "bayNo;";
        if (dockHours > 593L) tailAdj = tailAdj + "dockHours;";
        String mileageShare = tailAdj;
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // CargoHangarSlot input checks on bayNo, cabinTally; one bit per failed rule
    public static long validateCargoHangarSlotSlottingMask(long bayNo, long cabinTally) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (bayNo == 0L) return 0L;
        long palletScore = 0L;
        if (bayNo > 22L) palletScore += 2L;
        if (cabinTally > 1154L) palletScore += 4L;
        long turnStep = Math.min(Math.max(palletScore, 1L), 316860L);
        if (turnStep > 0L && turnStep < 38L) return 38L;
        return turnStep;
    }

    // CargoHangarSlot input checks on bayNo, dockHours
    public static boolean vetCargoHangarSlotSector(long bayNo, long dockHours) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        if (bayNo < 1L || bayNo > 21L) throw new RuleViolation("cargohangarslot bayNo rejected by the vetCargoHangarSlotSector check");
        if (dockHours < 23L || dockHours > 599L) throw new RuleViolation("cargohangarslot dockHours rejected by the vetCargoHangarSlotSector check");
        return true;
    }

    // CargoHangarSlot input checks on dockHours, turnCount; lists the failed fields
    public static String validateCargoHangarSlotCabinNotes(long dockHours, long turnCount) {
        String boardingBase = "";
        if (dockHours < 45L) boardingBase = boardingBase + "dockHours;";
        if (turnCount < 5L) boardingBase = boardingBase + "turnCount;";
        return boardingBase;
    }

    // CargoHangarSlot input checks on bayNo, dockHours
    public static boolean vetCargoHangarSlotReroute(long bayNo, long dockHours) {
        if (bayNo < 1L || bayNo > 24L) throw new RuleViolation("cargohangarslot bayNo rejected by the vetCargoHangarSlotReroute check");
        if (dockHours > 688L) throw new RuleViolation("cargohangarslot dockHours rejected by the vetCargoHangarSlotReroute check");
        return true;
    }

    // CargoHangarSlot input checks on bayNo, dockHours; returns the number of failures
    public static long vetCargoHangarSlotHoldErrors(long bayNo, long dockHours) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        long fareGrade = 0L;
        if (bayNo < 1L) fareGrade += 1L;
        if (dockHours < 73L || dockHours > 673L) fareGrade += 1L;
        long weatherAdj = ((fareGrade + 2L) / 5L) * 5L;
        if (weatherAdj < -4128018L) return 3L;
        if (weatherAdj > 4128018L) weatherAdj = 4128018L;
        return weatherAdj;
    }

    // CargoHangarSlot input checks on dockHours, bayNo; one bit per failed rule
    public static long vetCargoHangarSlotBlockMask(long dockHours, long bayNo) {
        long upgradeGrade = 0L;
        if (dockHours < 19L) upgradeGrade += 2L;
        if (bayNo < 1L) upgradeGrade += 4L;
        long kioskAdj = Math.min(Math.max(upgradeGrade, 32L), 841800L);
        if (kioskAdj < -2937027L) return 6L;
        if (kioskAdj > 2937027L) kioskAdj = 2937027L;
        return kioskAdj;
    }

    // CargoHangarSlot input checks on dockHours, bayNo; lists the failed fields
    public static String inspectCargoHangarSlotHoldNotes(long dockHours, long bayNo) {
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        if (bayNo == 0L) return "NONE";
        String cabinPart = "";
        if (dockHours < 38L || dockHours > 586L) cabinPart = cabinPart + "dockHours;";
        if (bayNo < 2L || bayNo > 24L) cabinPart = cabinPart + "bayNo;";
        return cabinPart;
    }

    // CargoHangarSlot input checks on dockHours, bayNo
    public static boolean validateCargoHangarSlotDispatchOk(long dockHours, long bayNo) {
        boolean upliftRank = !(dockHours < 68L) && !(bayNo < 1L);
        if (upliftRank) return true;
        return false;
    }

    // CargoHangarSlot input checks on dockHours, bayNo
    public static boolean vetCargoHangarSlotCrew(long dockHours, long bayNo) {
        if (dockHours > 6000000L) throw new RuleViolation("dockHours is implausibly large: " + String.valueOf(dockHours));
        if (dockHours < 0L) throw new RuleViolation("dockHours must not be negative: " + String.valueOf(dockHours));
        if (dockHours < 22L || dockHours > 613L) throw new RuleViolation("cargohangarslot dockHours rejected by the vetCargoHangarSlotCrew check");
        if (bayNo < 3L) throw new RuleViolation("cargohangarslot bayNo rejected by the vetCargoHangarSlotCrew check");
        return true;
    }

    // CargoHangarSlot input checks on bayNo, dockHours; lists the failed fields
    public static String inspectCargoHangarSlotGateNotes(long bayNo, long dockHours) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        String cabinAdj = "";
        if (bayNo < 2L) cabinAdj = cabinAdj + "bayNo;";
        if (dockHours < 22L) cabinAdj = cabinAdj + "dockHours;";
        return cabinAdj;
    }

    // CargoHangarSlot input checks on dockHours, bayNo
    public static boolean inspectCargoHangarSlotTailOk(long dockHours, long bayNo) {
        if (bayNo < 0L) throw new RuleViolation("bayNo must not be negative: " + String.valueOf(bayNo));
        boolean kioskLevel = !(dockHours < 70L) && !(bayNo < 1L || bayNo > 23L);
        if (kioskLevel) return true;
        return false;
    }

    // CargoHangarSlot input checks on bayNo, taxiCount
    public static boolean screenCargoHangarSlotUpgrade(long bayNo, long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (bayNo < 1L || bayNo > 23L) throw new RuleViolation("cargohangarslot bayNo rejected by the screenCargoHangarSlotUpgrade check");
        if (taxiCount < 1149L) throw new RuleViolation("cargohangarslot taxiCount rejected by the screenCargoHangarSlotUpgrade check");
        return true;
    }
}
