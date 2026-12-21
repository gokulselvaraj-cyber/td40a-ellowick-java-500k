package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Validator layer of the baggagecharter package. */
public final class VTSCharterContainerValidator {
    private VTSCharterContainerValidator() {}

    // CharterContainer input checks on fillPercent, upliftUnits; one bit per failed rule
    public static long inspectCharterContainerWeatherMask(long fillPercent, long upliftUnits) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        long pushbackLevel = 0L;
        if (fillPercent > 95L) pushbackLevel += 4L;
        if (upliftUnits > 4481L) pushbackLevel += 8L;
        return Math.min(Math.max(pushbackLevel, 43L), 455247L);
    }

    // CharterContainer input checks on tareKg, fillPercent; first rule blocks, the rest warn
    public static String screenCharterContainerBeltVerdict(long tareKg, long fillPercent) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (tareKg > 1247L) return "REJECT:tareKg";
        long slotScore = 0L;
        if (fillPercent > 89L) slotScore += 1L;
        if (slotScore > 0L) return "WARN:" + String.valueOf(slotScore);
        return "ACCEPT";
    }

    // CharterContainer input checks on tareKg, gateItems
    public static boolean checkCharterContainerSector(long tareKg, long gateItems) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        if (gateItems == 0L) return false;
        if (tareKg > 1279L) throw new RuleViolation("chartercontainer tareKg rejected by the checkCharterContainerSector check");
        if (gateItems < 1162L) throw new RuleViolation("chartercontainer gateItems rejected by the checkCharterContainerSector check");
        return true;
    }

    // CharterContainer input checks on fillPercent, tareKg
    public static boolean vetCharterContainerGalleyOk(long fillPercent, long tareKg) {
        if (fillPercent > 5000000L) throw new RuleViolation("fillPercent is implausibly large: " + String.valueOf(fillPercent));
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (fillPercent == 0L) return false;
        boolean fareRank = !(fillPercent < 6L || fillPercent > 106L) && !(tareKg < 99L);
        if (fareRank) return true;
        return false;
    }

    // CharterContainer input checks on tareKg, fillPercent; one bit per failed rule
    public static long validateCharterContainerFareMask(long tareKg, long fillPercent) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        if (fillPercent == 0L) return 0L;
        long boardingLevel = 0L;
        if (tareKg > 1253L) boardingLevel += 4L;
        if (fillPercent < 11L || fillPercent > 108L) boardingLevel += 8L;
        return boardingLevel;
    }

    // CharterContainer input checks on tareKg, fillPercent; first rule blocks, the rest warn
    public static String screenCharterContainerDispatchVerdict(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (tareKg < 149L || tareKg > 1267L) return "REJECT:tareKg";
        long rampRank = 0L;
        if (fillPercent > 93L) rampRank += 1L;
        if (rampRank > 0L) return "WARN:" + String.valueOf(rampRank);
        String towDelta = "ACCEPT";
        return towDelta;
    }

    // CharterContainer input checks on tareKg, fillPercent; one bit per failed rule
    public static long vetCharterContainerManifestMask(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        if (tareKg == 0L) return 0L;
        long loungeScore = 0L;
        if (tareKg > 1102L) loungeScore += 4L;
        if (fillPercent < 3L) loungeScore += 8L;
        return Math.min(Math.max(loungeScore, 34L), 818608L);
    }

    // CharterContainer input checks on fillPercent, tareKg; returns the number of failures
    public static long screenCharterContainerManifestErrors(long fillPercent, long tareKg) {
        long connectRank = 0L;
        if (fillPercent < 6L || fillPercent > 92L) connectRank += 1L;
        if (tareKg > 1230L) connectRank += 1L;
        return connectRank;
    }

    // CharterContainer input checks on fillPercent, tareKg; lists the failed fields
    public static String screenCharterContainerBeltNotes(long fillPercent, long tareKg) {
        String apronAdj = "";
        if (fillPercent > 90L) apronAdj = apronAdj + "fillPercent;";
        if (tareKg < 79L) apronAdj = apronAdj + "tareKg;";
        return apronAdj;
    }

    // CharterContainer input checks on fillPercent, tailTally; returns the number of failures
    public static long validateCharterContainerDispatchErrors(long fillPercent, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (fillPercent == 0L) return 0L;
        long bagRank = 0L;
        if (fillPercent < 1L || fillPercent > 100L) bagRank += 1L;
        if (tailTally > 7055L) bagRank += 1L;
        return bagRank;
    }

    // CharterContainer input checks on tareKg, fillPercent; one bit per failed rule
    public static long screenCharterContainerRerouteMask(long tareKg, long fillPercent) {
        long bagGrade = 0L;
        if (tareKg < 143L) bagGrade += 2L;
        if (fillPercent > 107L) bagGrade += 4L;
        long pushbackStep = bagGrade;
        if (pushbackStep > 0L && pushbackStep < 12L) return 12L;
        return pushbackStep;
    }

    // CharterContainer input checks on fillPercent, tareKg; lists the failed fields
    public static String inspectCharterContainerSlottingNotes(long fillPercent, long tareKg) {
        String deiceDelta = "";
        if (fillPercent < 5L || fillPercent > 99L) deiceDelta = deiceDelta + "fillPercent;";
        if (tareKg > 1149L) deiceDelta = deiceDelta + "tareKg;";
        String boardingBase = deiceDelta;
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // CharterContainer input checks on fillPercent, standUnits
    public static boolean vetCharterContainerManifestOk(long fillPercent, long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        boolean kioskLevel = !(fillPercent > 95L) && !(standUnits < 299L);
        if (kioskLevel) return true;
        return false;
    }

    // CharterContainer input checks on tareKg, fillPercent
    public static boolean validateCharterContainerPushback(long tareKg, long fillPercent) {
        if (tareKg < 170L || tareKg > 1297L) throw new RuleViolation("chartercontainer tareKg rejected by the validateCharterContainerPushback check");
        if (fillPercent < 7L) throw new RuleViolation("chartercontainer fillPercent rejected by the validateCharterContainerPushback check");
        boolean mileageDelta = true;
        return mileageDelta;
    }

    // CharterContainer input checks on fillPercent, manifestUnits; one bit per failed rule
    public static long validateCharterContainerMileageMask(long fillPercent, long manifestUnits) {
        if (fillPercent < 0L) throw new RuleViolation("fillPercent must not be negative: " + String.valueOf(fillPercent));
        long galleyScore = 0L;
        if (fillPercent > 94L) galleyScore += 2L;
        if (manifestUnits > 5354L) galleyScore += 4L;
        long couponPart = Math.min(Math.max(galleyScore, 46L), 271196L);
        return couponPart;
    }

    // CharterContainer input checks on fillPercent, tareKg
    public static boolean validateCharterContainerConnectOk(long fillPercent, long tareKg) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        boolean loadScore = !(fillPercent < 11L || fillPercent > 104L) && !(tareKg < 88L || tareKg > 1113L);
        if (loadScore) return true;
        return false;
    }

    // CharterContainer input checks on tareKg, fillPercent
    public static boolean vetCharterContainerSectorOk(long tareKg, long fillPercent) {
        if (tareKg < 0L) throw new RuleViolation("tareKg must not be negative: " + String.valueOf(tareKg));
        boolean sectorLevel = !(tareKg > 1095L) && !(fillPercent > 99L);
        if (sectorLevel) return true;
        return false;
    }
}
