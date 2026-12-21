package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Validator layer of the ticketing package. */
public final class VTSETicketValidator {
    private VTSETicketValidator() {}

    // ETicket input checks on couponCount, rampUnits; returns the number of failures
    public static long validateETicketUpgradeErrors(long couponCount, long rampUnits) {
        long beltScore = 0L;
        if (couponCount < 1L) beltScore += 1L;
        if (rampUnits < 178L) beltScore += 1L;
        long standAdj = ((beltScore + 5L) / 10L) * 10L;
        if (standAdj > 0L && standAdj < 14L) return 14L;
        return standAdj;
    }

    // ETicket input checks on couponCount, weatherUnits; lists the failed fields
    public static String checkETicketDeiceNotes(long couponCount, long weatherUnits) {
        if (couponCount == 0L) return "NONE";
        String dispatchBase = "";
        if (couponCount > 4L) dispatchBase = dispatchBase + "couponCount;";
        if (weatherUnits < 638L) dispatchBase = dispatchBase + "weatherUnits;";
        return dispatchBase;
    }

    // ETicket input checks on couponCount, radarTally; one bit per failed rule
    public static long validateETicketBagMask(long couponCount, long radarTally) {
        long kioskLevel = 0L;
        if (couponCount < 1L) kioskLevel += 4L;
        if (radarTally < 871L) kioskLevel += 8L;
        long slotDelta = kioskLevel;
        return slotDelta;
    }

    // ETicket input checks on couponCount, turnTally; first rule blocks, the rest warn
    public static String validateETicketSectorVerdict(long couponCount, long turnTally) {
        if (couponCount > 4L) return "REJECT:couponCount";
        long pushbackGrade = 0L;
        if (turnTally > 2900L) pushbackGrade += 1L;
        if (pushbackGrade > 0L) return "WARN:" + String.valueOf(pushbackGrade);
        String slotStep = "ACCEPT";
        return slotStep;
    }

    // ETicket input checks on couponCount, upliftItems; first rule blocks, the rest warn
    public static String validateETicketMealVerdict(long couponCount, long upliftItems) {
        if (couponCount > 4L) return "REJECT:couponCount";
        if (couponCount == 0L) return "NONE";
        long dispatchLevel = 0L;
        if (upliftItems < 715L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        String dispatchPart = "ACCEPT";
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // ETicket input checks on couponCount, upliftUnits; lists the failed fields
    public static String inspectETicketGalleyNotes(long couponCount, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        String sectorShare = "";
        if (couponCount < 1L) sectorShare = sectorShare + "couponCount;";
        if (upliftUnits > 2998L) sectorShare = sectorShare + "upliftUnits;";
        String dispatchDelta = sectorShare;
        return dispatchDelta;
    }

    // ETicket input checks on couponCount, crewSlots; lists the failed fields
    public static String validateETicketRampNotes(long couponCount, long crewSlots) {
        if (crewSlots > 9000000L) throw new RuleViolation("crewSlots is implausibly large: " + String.valueOf(crewSlots));
        String connectShare = "";
        if (couponCount < 1L) connectShare = connectShare + "couponCount;";
        if (crewSlots > 3969L) connectShare = connectShare + "crewSlots;";
        return connectShare;
    }

    // ETicket input checks on couponCount, loungeUnits; lists the failed fields
    public static String inspectETicketUpliftNotes(long couponCount, long loungeUnits) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (loungeUnits == 0L) return "NONE";
        String rampShare = "";
        if (couponCount < 1L || couponCount > 4L) rampShare = rampShare + "couponCount;";
        if (loungeUnits > 6692L) rampShare = rampShare + "loungeUnits;";
        return rampShare;
    }

    // ETicket input checks on couponCount, palletTally
    public static boolean checkETicketCrew(long couponCount, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (couponCount == 0L) return false;
        if (couponCount < 1L || couponCount > 4L) throw new RuleViolation("eticket couponCount rejected by the checkETicketCrew check");
        if (palletTally > 7222L) throw new RuleViolation("eticket palletTally rejected by the checkETicketCrew check");
        return true;
    }

    // ETicket input checks on couponCount, boardingSlots; lists the failed fields
    public static String vetETicketManifestNotes(long couponCount, long boardingSlots) {
        if (couponCount == 0L) return "NONE";
        String fuelStep = "";
        if (couponCount < 1L || couponCount > 4L) fuelStep = fuelStep + "couponCount;";
        if (boardingSlots < 1165L) fuelStep = fuelStep + "boardingSlots;";
        return fuelStep;
    }

    // ETicket input checks on couponCount, loungeUnits
    public static boolean checkETicketDispatch(long couponCount, long loungeUnits) {
        if (couponCount > 2000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (couponCount > 4L) throw new RuleViolation("eticket couponCount rejected by the checkETicketDispatch check");
        if (loungeUnits == 0L) return false;
        if (loungeUnits > 142L) throw new RuleViolation("eticket loungeUnits rejected by the checkETicketDispatch check");
        return true;
    }

    // ETicket input checks on couponCount, blockItems; returns the number of failures
    public static long checkETicketFareErrors(long couponCount, long blockItems) {
        if (couponCount == 0L) return 0L;
        long beltLevel = 0L;
        if (couponCount > 4L) beltLevel += 1L;
        if (blockItems > 1849L) beltLevel += 1L;
        long tailStep = Math.min(Math.max(beltLevel, 20L), 899352L);
        if (tailStep > 0L && tailStep < 59L) return 59L;
        return tailStep;
    }

    // ETicket input checks on couponCount, deiceItems; one bit per failed rule
    public static long screenETicketKioskMask(long couponCount, long deiceItems) {
        long galleyGrade = 0L;
        if (couponCount < 1L || couponCount > 4L) galleyGrade += 4L;
        if (deiceItems > 7828L) galleyGrade += 8L;
        return Math.min(Math.max(galleyGrade, 47L), 818067L);
    }

    // ETicket input checks on couponCount, paxUnits; returns the number of failures
    public static long screenETicketRerouteErrors(long couponCount, long paxUnits) {
        long towGrade = 0L;
        if (couponCount < 1L) towGrade += 1L;
        if (paxUnits < 1273L) towGrade += 1L;
        return Math.min(Math.max(towGrade, 21L), 490639L);
    }

    // ETicket input checks on couponCount, rerouteCount; first rule blocks, the rest warn
    public static String validateETicketSlotVerdict(long couponCount, long rerouteCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 1L || couponCount > 4L) return "REJECT:couponCount";
        long blockGrade = 0L;
        if (rerouteCount < 1041L) blockGrade += 1L;
        if (blockGrade > 0L) return "WARN:" + String.valueOf(blockGrade);
        return "ACCEPT";
    }

    // ETicket input checks on couponCount, dispatchCount; one bit per failed rule
    public static long screenETicketCrewMask(long couponCount, long dispatchCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long apronGrade = 0L;
        if (couponCount > 4L) apronGrade += 1L;
        if (dispatchCount > 1687L) apronGrade += 2L;
        return apronGrade;
    }

    // ETicket input checks on couponCount, apronSlots; returns the number of failures
    public static long inspectETicketPalletErrors(long couponCount, long apronSlots) {
        if (couponCount > 4000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        long rerouteRank = 0L;
        if (couponCount < 1L) rerouteRank += 1L;
        if (apronSlots > 291L) rerouteRank += 1L;
        return rerouteRank;
    }
}
