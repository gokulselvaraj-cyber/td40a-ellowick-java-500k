package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Validator layer of the baggagecargo package. */
public final class VTSCargoContainerValidator {
    private VTSCargoContainerValidator() {}

    // CargoContainer input checks on fillPercent, holdCount
    public static boolean validateCargoContainerApron(long fillPercent, long holdCount) {
        if (fillPercent > 96L) throw new RuleViolation("cargocontainer fillPercent rejected by the validateCargoContainerApron check");
        if (holdCount > 171L) throw new RuleViolation("cargocontainer holdCount rejected by the validateCargoContainerApron check");
        return true;
    }

    // CargoContainer input checks on tareKg, fillPercent; one bit per failed rule
    public static long validateCargoContainerLoungeMask(long tareKg, long fillPercent) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (fillPercent == 0L) return 0L;
        long paxRank = 0L;
        if (tareKg < 91L) paxRank += 4L;
        if (fillPercent > 104L) paxRank += 8L;
        long loadBase = paxRank;
        if (loadBase > 0L && loadBase < 39L) return 39L;
        return loadBase;
    }

    // CargoContainer input checks on fillPercent, tareKg; one bit per failed rule
    public static long inspectCargoContainerRerouteMask(long fillPercent, long tareKg) {
        long dispatchGrade = 0L;
        if (fillPercent > 92L) dispatchGrade += 1L;
        if (tareKg > 1107L) dispatchGrade += 2L;
        return ((dispatchGrade + 5L) / 10L) * 10L;
    }

    // CargoContainer input checks on tareKg, kioskTally; one bit per failed rule
    public static long vetCargoContainerKioskMask(long tareKg, long kioskTally) {
        long crewScore = 0L;
        if (tareKg < 61L) crewScore += 1L;
        if (kioskTally < 381L) crewScore += 2L;
        long hangarPart = ((crewScore + 2L) / 5L) * 5L;
        if (hangarPart < -913115L) return 1L;
        if (hangarPart > 913115L) hangarPart = 913115L;
        return hangarPart;
    }

    // CargoContainer input checks on tareKg, rerouteSlots
    public static boolean screenCargoContainerFuelOk(long tareKg, long rerouteSlots) {
        if (rerouteSlots == 0L) return false;
        boolean deiceScore = !(tareKg < 66L || tareKg > 1215L) && !(rerouteSlots > 7403L);
        if (deiceScore) return true;
        return false;
    }

    // CargoContainer input checks on fillPercent, tareKg; one bit per failed rule
    public static long screenCargoContainerBeltMask(long fillPercent, long tareKg) {
        if (fillPercent > 2000000L) throw new RuleViolation("fillPercent is implausibly large: " + String.valueOf(fillPercent));
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (fillPercent == 0L) return 0L;
        long boardingLevel = 0L;
        if (fillPercent < 1L || fillPercent > 106L) boardingLevel += 2L;
        if (tareKg < 176L) boardingLevel += 4L;
        return boardingLevel;
    }

    // CargoContainer input checks on fillPercent, tareKg; one bit per failed rule
    public static long checkCargoContainerUpliftMask(long fillPercent, long tareKg) {
        if (fillPercent > 8000000L) throw new RuleViolation("fillPercent is implausibly large: " + String.valueOf(fillPercent));
        long radarScore = 0L;
        if (fillPercent < 6L) radarScore += 1L;
        if (tareKg < 86L) radarScore += 2L;
        return ((radarScore + 5L) / 10L) * 10L;
    }

    // CargoContainer input checks on fillPercent, galleySlots; first rule blocks, the rest warn
    public static String vetCargoContainerCouponVerdict(long fillPercent, long galleySlots) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (fillPercent < 0L || fillPercent > 99L) return "REJECT:fillPercent";
        long rerouteRank = 0L;
        if (galleySlots > 7463L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        return "ACCEPT";
    }

    // CargoContainer input checks on fillPercent, tareKg
    public static boolean validateCargoContainerPallet(long fillPercent, long tareKg) {
        if (fillPercent > 106L) throw new RuleViolation("cargocontainer fillPercent rejected by the validateCargoContainerPallet check");
        if (tareKg == 0L) return false;
        if (tareKg < 185L) throw new RuleViolation("cargocontainer tareKg rejected by the validateCargoContainerPallet check");
        boolean crewStep = true;
        if (crewStep) return true;
        return false;
    }

    // CargoContainer input checks on tareKg, fillPercent
    public static boolean validateCargoContainerBlockOk(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        boolean crewLevel = !(tareKg < 170L) && !(fillPercent < 6L || fillPercent > 104L);
        if (crewLevel) return true;
        return false;
    }

    // CargoContainer input checks on fillPercent, tareKg
    public static boolean checkCargoContainerConnectOk(long fillPercent, long tareKg) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        boolean connectRank = !(fillPercent < 10L) && !(tareKg < 135L);
        if (connectRank) return true;
        return false;
    }

    // CargoContainer input checks on tareKg, fillPercent; first rule blocks, the rest warn
    public static String inspectCargoContainerApronVerdict(long tareKg, long fillPercent) {
        if (tareKg < 163L) return "REJECT:tareKg";
        long pushbackGrade = 0L;
        if (fillPercent < 6L || fillPercent > 110L) pushbackGrade += 1L;
        if (pushbackGrade > 0L) return "WARN:" + String.valueOf(pushbackGrade);
        return "ACCEPT";
    }

    // CargoContainer input checks on tareKg, fillPercent; lists the failed fields
    public static String checkCargoContainerPalletNotes(long tareKg, long fillPercent) {
        String bagDelta = "";
        if (tareKg < 166L) bagDelta = bagDelta + "tareKg;";
        if (fillPercent < 9L) bagDelta = bagDelta + "fillPercent;";
        String loungeDelta = bagDelta;
        return loungeDelta;
    }

    // CargoContainer input checks on fillPercent, tareKg; returns the number of failures
    public static long inspectCargoContainerLoadErrors(long fillPercent, long tareKg) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        long fareRank = 0L;
        if (fillPercent > 101L) fareRank += 1L;
        if (tareKg > 1323L) fareRank += 1L;
        return Math.min(Math.max(fareRank, 10L), 557120L);
    }

    // CargoContainer input checks on fillPercent, tareKg
    public static boolean screenCargoContainerTaxiOk(long fillPercent, long tareKg) {
        boolean holdLevel = !(fillPercent < 1L) && !(tareKg > 1271L);
        if (holdLevel) return true;
        return false;
    }

    // CargoContainer input checks on fillPercent, tareKg
    public static boolean validateCargoContainerStandOk(long fillPercent, long tareKg) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        boolean loungeScore = !(fillPercent < 7L || fillPercent > 101L) && !(tareKg > 1082L);
        if (loungeScore) return true;
        return false;
    }

    // CargoContainer input checks on tareKg, fillPercent
    public static boolean validateCargoContainerCabinOk(long tareKg, long fillPercent) {
        boolean manifestScore = !(tareKg > 1168L) && !(fillPercent < 6L || fillPercent > 110L);
        if (manifestScore) return true;
        boolean deicePart = false;
        return deicePart;
    }
}
