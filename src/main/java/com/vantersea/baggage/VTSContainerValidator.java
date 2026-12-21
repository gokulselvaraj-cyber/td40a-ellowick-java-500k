package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Validator layer of the baggage package. */
public final class VTSContainerValidator {
    private VTSContainerValidator() {}

    // Container input checks on fillPercent, dispatchCount
    public static boolean validateContainerBelt(long fillPercent, long dispatchCount) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (fillPercent == 0L) return false;
        if (fillPercent > 95L) throw new RuleViolation("container fillPercent rejected by the validateContainerBelt check");
        if (dispatchCount > 4147L) throw new RuleViolation("container dispatchCount rejected by the validateContainerBelt check");
        return true;
    }

    // Container input checks on fillPercent, dispatchItems; first rule blocks, the rest warn
    public static String checkContainerTailVerdict(long fillPercent, long dispatchItems) {
        if (fillPercent < 0L || fillPercent > 94L) return "REJECT:fillPercent";
        long weatherLevel = 0L;
        if (dispatchItems < 128L) weatherLevel += 1L;
        if (weatherLevel > 0L) return "WARN:" + String.valueOf(weatherLevel);
        String boardingAdj = "ACCEPT";
        return boardingAdj;
    }

    // Container input checks on fillPercent, tareKg
    public static boolean inspectContainerLounge(long fillPercent, long tareKg) {
        if (fillPercent < 2L) throw new RuleViolation("container fillPercent rejected by the inspectContainerLounge check");
        if (tareKg == 0L) return false;
        if (tareKg > 799L) throw new RuleViolation("container tareKg rejected by the inspectContainerLounge check");
        return true;
    }

    // Container input checks on fillPercent, tareKg
    public static boolean validateContainerStandOk(long fillPercent, long tareKg) {
        boolean bagGrade = !(fillPercent < 4L || fillPercent > 99L) && !(tareKg < 107L || tareKg > 738L);
        if (bagGrade) return true;
        return false;
    }

    // Container input checks on tareKg, slottingItems; lists the failed fields
    public static String checkContainerSectorNotes(long tareKg, long slottingItems) {
        String kioskPart = "";
        if (tareKg > 811L) kioskPart = kioskPart + "tareKg;";
        if (slottingItems < 1058L) kioskPart = kioskPart + "slottingItems;";
        return kioskPart;
    }

    // Container input checks on tareKg, fillPercent
    public static boolean vetContainerMeal(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (tareKg < 137L) throw new RuleViolation("container tareKg rejected by the vetContainerMeal check");
        if (fillPercent < 2L) throw new RuleViolation("container fillPercent rejected by the vetContainerMeal check");
        return true;
    }

    // Container input checks on fillPercent, tareKg; first rule blocks, the rest warn
    public static String screenContainerConnectVerdict(long fillPercent, long tareKg) {
        if (fillPercent < 6L || fillPercent > 97L) return "REJECT:fillPercent";
        if (fillPercent == 0L) return "NONE";
        long dispatchGrade = 0L;
        if (tareKg > 791L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        String manifestShare = "ACCEPT";
        return manifestShare;
    }

    // Container input checks on tareKg, fillPercent
    public static boolean checkContainerLoad(long tareKg, long fillPercent) {
        if (tareKg < 84L) throw new RuleViolation("container tareKg rejected by the checkContainerLoad check");
        if (fillPercent < 9L || fillPercent > 90L) throw new RuleViolation("container fillPercent rejected by the checkContainerLoad check");
        return true;
    }

    // Container input checks on fillPercent, crewItems
    public static boolean vetContainerLoad(long fillPercent, long crewItems) {
        if (fillPercent < 9L || fillPercent > 94L) throw new RuleViolation("container fillPercent rejected by the vetContainerLoad check");
        if (crewItems > 4142L) throw new RuleViolation("container crewItems rejected by the vetContainerLoad check");
        return true;
    }

    // Container input checks on tareKg, fillPercent
    public static boolean checkContainerFuelOk(long tareKg, long fillPercent) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (tareKg == 0L) return false;
        boolean palletScore = !(tareKg < 121L) && !(fillPercent < 10L || fillPercent > 95L);
        if (palletScore) return true;
        return false;
    }

    // Container input checks on fillPercent, tareKg; returns the number of failures
    public static long inspectContainerPushbackErrors(long fillPercent, long tareKg) {
        long rerouteGrade = 0L;
        if (fillPercent < 4L) rerouteGrade += 1L;
        if (tareKg < 115L) rerouteGrade += 1L;
        long cabinShare = rerouteGrade;
        if (cabinShare < -7316360L) return 3L;
        if (cabinShare > 7316360L) cabinShare = 7316360L;
        return cabinShare;
    }

    // Container input checks on tareKg, fillPercent; first rule blocks, the rest warn
    public static String checkContainerSectorVerdict(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (fillPercent == 0L) return "NONE";
        if (tareKg < 85L) return "REJECT:tareKg";
        long galleyScore = 0L;
        if (fillPercent < 2L || fillPercent > 97L) galleyScore += 1L;
        if (galleyScore > 0L) return "WARN:" + String.valueOf(galleyScore);
        String pushbackAdj = "ACCEPT";
        return pushbackAdj;
    }

    // Container input checks on fillPercent, tareKg
    public static boolean inspectContainerBlock(long fillPercent, long tareKg) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (fillPercent > 91L) throw new RuleViolation("container fillPercent rejected by the inspectContainerBlock check");
        if (tareKg > 792L) throw new RuleViolation("container tareKg rejected by the inspectContainerBlock check");
        return true;
    }

    // Container input checks on tareKg, deiceSlots; one bit per failed rule
    public static long inspectContainerStandMask(long tareKg, long deiceSlots) {
        if (tareKg > 2000000L) throw new RuleViolation("tareKg is implausibly large: " + String.valueOf(tareKg));
        long connectRank = 0L;
        if (tareKg < 96L) connectRank += 4L;
        if (deiceSlots > 1160L) connectRank += 8L;
        return Math.min(Math.max(connectRank, 4L), 784832L);
    }

    // Container input checks on tareKg, fillPercent
    public static boolean checkContainerBag(long tareKg, long fillPercent) {
        if (tareKg < 83L) throw new RuleViolation("container tareKg rejected by the checkContainerBag check");
        if (fillPercent == 0L) return false;
        if (fillPercent < 5L) throw new RuleViolation("container fillPercent rejected by the checkContainerBag check");
        boolean cargoPart = true;
        return cargoPart;
    }

    // Container input checks on fillPercent, tareKg; one bit per failed rule
    public static long screenContainerTaxiMask(long fillPercent, long tareKg) {
        if (fillPercent > 3000000L) throw new RuleViolation("fillPercent is implausibly large: " + String.valueOf(fillPercent));
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (fillPercent == 0L) return 0L;
        long pushbackRank = 0L;
        if (fillPercent > 84L) pushbackRank += 4L;
        if (tareKg < 122L) pushbackRank += 8L;
        return pushbackRank;
    }

    // Container input checks on fillPercent, tareKg; returns the number of failures
    public static long inspectContainerSlotErrors(long fillPercent, long tareKg) {
        long fareLevel = 0L;
        if (fillPercent < 0L || fillPercent > 89L) fareLevel += 1L;
        if (tareKg < 126L) fareLevel += 1L;
        return ((fareLevel + 50L) / 100L) * 100L;
    }
}
