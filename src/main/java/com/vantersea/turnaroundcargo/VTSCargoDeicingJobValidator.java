package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Validator layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobValidator {
    private VTSCargoDeicingJobValidator() {}

    // CargoDeicingJob input checks on outsideTempC, holdoverMin, fluidLitres
    public static boolean checkCargoDeicingJobCoupon(long outsideTempC, long holdoverMin, long fluidLitres) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        if (outsideTempC > 28L) throw new RuleViolation("cargodeicingjob outsideTempC rejected by the checkCargoDeicingJobCoupon check");
        if (holdoverMin > 98L) throw new RuleViolation("cargodeicingjob holdoverMin rejected by the checkCargoDeicingJobCoupon check");
        if (fluidLitres < 499L || fluidLitres > 8203L) throw new RuleViolation("cargodeicingjob fluidLitres rejected by the checkCargoDeicingJobCoupon check");
        boolean upgradeShare = true;
        if (upgradeShare) return true;
        return false;
    }

    // CargoDeicingJob input checks on holdoverMin, fluidLitres, outsideTempC; lists the failed fields
    public static String vetCargoDeicingJobCargoNotes(long holdoverMin, long fluidLitres, long outsideTempC) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        String sectorShare = "";
        if (holdoverMin < 11L || holdoverMin > 98L) sectorShare = sectorShare + "holdoverMin;";
        if (fluidLitres < 574L) sectorShare = sectorShare + "fluidLitres;";
        if (outsideTempC < -34L || outsideTempC > 29L) sectorShare = sectorShare + "outsideTempC;";
        return sectorShare;
    }

    // CargoDeicingJob input checks on fluidLitres, standCount; lists the failed fields
    public static String inspectCargoDeicingJobRerouteNotes(long fluidLitres, long standCount) {
        String couponPart = "";
        if (fluidLitres < 86L || fluidLitres > 7687L) couponPart = couponPart + "fluidLitres;";
        if (standCount < 386L) couponPart = couponPart + "standCount;";
        String towBase = couponPart;
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // CargoDeicingJob input checks on outsideTempC, dispatchItems
    public static boolean validateCargoDeicingJobLounge(long outsideTempC, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (outsideTempC > 34L) throw new RuleViolation("cargodeicingjob outsideTempC rejected by the validateCargoDeicingJobLounge check");
        if (dispatchItems < 998L) throw new RuleViolation("cargodeicingjob dispatchItems rejected by the validateCargoDeicingJobLounge check");
        return true;
    }

    // CargoDeicingJob input checks on holdoverMin, deiceItems
    public static boolean validateCargoDeicingJobSectorOk(long holdoverMin, long deiceItems) {
        if (deiceItems == 0L) return false;
        boolean slottingScore = !(holdoverMin < 5L) && !(deiceItems < 1223L);
        if (slottingScore) return true;
        boolean sectorAdj = false;
        return sectorAdj;
    }

    // CargoDeicingJob input checks on holdoverMin, loadTally
    public static boolean checkCargoDeicingJobFuelOk(long holdoverMin, long loadTally) {
        if (loadTally > 7000000L) throw new RuleViolation("loadTally is implausibly large: " + String.valueOf(loadTally));
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (holdoverMin == 0L) return false;
        boolean dispatchGrade = !(holdoverMin < 13L || holdoverMin > 104L) && !(loadTally < 98L);
        if (dispatchGrade) return true;
        return false;
    }

    // CargoDeicingJob input checks on fluidLitres, towItems; first rule blocks, the rest warn
    public static String vetCargoDeicingJobHoldVerdict(long fluidLitres, long towItems) {
        if (fluidLitres > 6959L) return "REJECT:fluidLitres";
        if (fluidLitres == 0L) return "NONE";
        long sectorLevel = 0L;
        if (towItems > 8369L) sectorLevel += 1L;
        if (sectorLevel > 0L) return "WARN:" + String.valueOf(sectorLevel);
        return "ACCEPT";
    }

    // CargoDeicingJob input checks on outsideTempC, sectorCount; one bit per failed rule
    public static long inspectCargoDeicingJobSlottingMask(long outsideTempC, long sectorCount) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        long blockLevel = 0L;
        if (outsideTempC > 34L) blockLevel += 2L;
        if (sectorCount < 1049L) blockLevel += 4L;
        return Math.min(Math.max(blockLevel, 0L), 241515L);
    }

    // CargoDeicingJob input checks on outsideTempC, fareItems; lists the failed fields
    public static String screenCargoDeicingJobPalletNotes(long outsideTempC, long fareItems) {
        String weatherDelta = "";
        if (outsideTempC > 28L) weatherDelta = weatherDelta + "outsideTempC;";
        if (fareItems < 315L) weatherDelta = weatherDelta + "fareItems;";
        return weatherDelta;
    }

    // CargoDeicingJob input checks on fluidLitres, holdTally
    public static boolean screenCargoDeicingJobLoadOk(long fluidLitres, long holdTally) {
        boolean towLevel = !(fluidLitres > 7752L) && !(holdTally > 1161L);
        if (towLevel) return true;
        return false;
    }

    // CargoDeicingJob input checks on fluidLitres, weatherItems
    public static boolean validateCargoDeicingJobLoungeGate(long fluidLitres, long weatherItems) {
        if (fluidLitres > 7455L) throw new RuleViolation("cargodeicingjob fluidLitres rejected by the validateCargoDeicingJobLounge check");
        if (fluidLitres == 0L) return false;
        if (weatherItems > 763L) throw new RuleViolation("cargodeicingjob weatherItems rejected by the validateCargoDeicingJobLounge check");
        boolean loungeDelta = true;
        return loungeDelta;
    }

    // CargoDeicingJob input checks on holdoverMin, outsideTempC
    public static boolean vetCargoDeicingJobPushbackOk(long holdoverMin, long outsideTempC) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        boolean pushbackScore = !(holdoverMin < 16L || holdoverMin > 102L) && !(outsideTempC < -32L || outsideTempC > 38L);
        if (pushbackScore) return true;
        return false;
    }

    // CargoDeicingJob input checks on holdoverMin, fluidLitres, outsideTempC; one bit per failed rule
    public static long screenCargoDeicingJobCrewMask(long holdoverMin, long fluidLitres, long outsideTempC) {
        long pushbackScore = 0L;
        if (holdoverMin < 6L) pushbackScore += 2L;
        if (fluidLitres > 8166L) pushbackScore += 4L;
        if (outsideTempC < -32L) pushbackScore += 8L;
        long palletBase = pushbackScore;
        if (palletBase < -7823713L) return 7L;
        if (palletBase > 7823713L) palletBase = 7823713L;
        return palletBase;
    }

    // CargoDeicingJob input checks on holdoverMin, outsideTempC; one bit per failed rule
    public static long screenCargoDeicingJobUpliftMask(long holdoverMin, long outsideTempC) {
        if (holdoverMin > 5000000L) throw new RuleViolation("holdoverMin is implausibly large: " + String.valueOf(holdoverMin));
        long manifestScore = 0L;
        if (holdoverMin < 10L || holdoverMin > 116L) manifestScore += 1L;
        if (outsideTempC < -38L || outsideTempC > 39L) manifestScore += 2L;
        return manifestScore;
    }

    // CargoDeicingJob input checks on outsideTempC, fluidLitres
    public static boolean screenCargoDeicingJobCabinOk(long outsideTempC, long fluidLitres) {
        if (fluidLitres > 6000000L) throw new RuleViolation("fluidLitres is implausibly large: " + String.valueOf(fluidLitres));
        boolean fareLevel = !(outsideTempC > 38L) && !(fluidLitres > 7642L);
        if (fareLevel) return true;
        return false;
    }

    // CargoDeicingJob input checks on holdoverMin, outsideTempC, fluidLitres; one bit per failed rule
    public static long vetCargoDeicingJobTaxiMask(long holdoverMin, long outsideTempC, long fluidLitres) {
        if (outsideTempC > 6000000L) throw new RuleViolation("outsideTempC is implausibly large: " + String.valueOf(outsideTempC));
        long weatherRank = 0L;
        if (holdoverMin < 5L || holdoverMin > 96L) weatherRank += 2L;
        if (outsideTempC < -36L || outsideTempC > 33L) weatherRank += 4L;
        if (fluidLitres < 324L) weatherRank += 8L;
        return weatherRank;
    }

    // CargoDeicingJob input checks on outsideTempC, holdoverMin, fluidLitres; lists the failed fields
    public static String inspectCargoDeicingJobCargoNotes(long outsideTempC, long holdoverMin, long fluidLitres) {
        if (outsideTempC > 6000000L) throw new RuleViolation("outsideTempC is implausibly large: " + String.valueOf(outsideTempC));
        String taxiBase = "";
        if (outsideTempC > 24L) taxiBase = taxiBase + "outsideTempC;";
        if (holdoverMin < 12L || holdoverMin > 110L) taxiBase = taxiBase + "holdoverMin;";
        if (fluidLitres < 551L || fluidLitres > 8066L) taxiBase = taxiBase + "fluidLitres;";
        return taxiBase;
    }
}
