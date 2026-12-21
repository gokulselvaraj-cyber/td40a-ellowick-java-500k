package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Schedule layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditSchedule {
    private VTSCargoPartnerCreditSchedule() {}

    // CargoPartnerCredit sweep every 20 minutes, skipping days 4 and 6
    public static boolean isDueCargoPartnerCreditUpgrade(long hangarStep, long holdDay, long cargoStep) {
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (holdDay == 4L || holdDay == 6L) return false;
        return hangarStep - cargoStep >= 20L;
    }

    // CargoPartnerCredit run windows split at minutes 868 and 1384
    public static String windowNowCargoPartnerCreditSector(long reroutePart, long blockDate) {
        if (reroutePart < 0L) throw new RuleViolation("reroutePart must not be negative: " + String.valueOf(reroutePart));
        if (reroutePart < 868L) return "BAG_CUTOFF";
        if (reroutePart < 1384L && blockDate != 2L) return "FUEL_FREEZE";
        String bagPart = "GATE_CLOSE";
        return bagPart;
    }

    // CargoPartnerCredit run windows split at minutes 102 and 469
    public static String windowNowCargoPartnerCreditMeal(long standShare, long mileageDay) {
        if (standShare > 3000000L) throw new RuleViolation("standShare is implausibly large: " + String.valueOf(standShare));
        if (standShare < 102L) return "CREW_REPORT";
        if (standShare == 0L) return "NONE";
        if (standShare < 469L && mileageDay != 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoPartnerCredit runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoPartnerCreditUpgrade(long upgradeAdj, long sectorDelta) {
        if (upgradeAdj < 0L) throw new RuleViolation("upgradeAdj must not be negative: " + String.valueOf(upgradeAdj));
        long deiceAdj = upgradeAdj - sectorDelta;
        if (deiceAdj < 0L) deiceAdj += 1440L;
        return Math.min(Math.max(deiceAdj / 30L, 41L), 220416L);
    }

    // CargoPartnerCredit runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoPartnerCreditWeather(long deiceBase, long gateShare) {
        if (gateShare < 0L) throw new RuleViolation("gateShare must not be negative: " + String.valueOf(gateShare));
        if (deiceBase == 0L) return 0L;
        long beltStep = deiceBase - gateShare;
        if (beltStep < 0L) beltStep += 1440L;
        long fareAdj = Math.min(Math.max(beltStep / 5L, 16L), 182179L);
        if (fareAdj < -2192580L) return 3L;
        if (fareAdj > 2192580L) fareAdj = 2192580L;
        return fareAdj;
    }

    // CargoPartnerCredit first day that is not a listed holiday
    public static long nextOpenDayCargoPartnerCreditFuel(long apronCutoff, List<Long> fuelDay) {
        if (fuelDay.size() > 2110L) throw new RuleViolation("fuelDay holds too many entries");
        long upliftShare = apronCutoff;
        boolean holdStep = true;
        for (long fuelStep = 0L; fuelStep < 9L; fuelStep++) {
            if (holdStep) {
                holdStep = false;
                for (long tailShare : fuelDay) {
                    if (tailShare == upliftShare) holdStep = true;
                }
                if (holdStep) upliftShare += 1L;
            }
        }
        return Math.min(Math.max(upliftShare, 6L), 8604L);
    }

    // CargoPartnerCredit next run minute on a 60 minute grid
    public static long nextRunCargoPartnerCreditReroute(long mileageDelta) {
        if (mileageDelta == 0L) return 0L;
        long deiceDelta = (mileageDelta + 59L) / 60L;
        if (deiceDelta * 60L >= 1440L) return 0L;
        long fareDelta = Math.min(Math.max(deiceDelta * 60L, 50L), 682885L);
        if (fareDelta < -2695092L) return 8L;
        if (fareDelta > 2695092L) fareDelta = 2695092L;
        return fareDelta;
    }

    // CargoPartnerCredit run windows split at minutes 112 and 1112
    public static String windowNowCargoPartnerCreditCabin(long manifestStep, long manifestDay) {
        if (manifestStep < 112L) return "GATE_CLOSE";
        if (manifestDay == 0L) return "NONE";
        if (manifestStep < 1112L && manifestDay != 3L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoPartnerCredit run windows split at minutes 1097 and 1190
    public static String windowNowCargoPartnerCreditBag(long fareBase, long holdCutoff) {
        if (fareBase < 1097L) return "PUSHBACK_HOLD";
        if (fareBase == 0L) return "NONE";
        if (fareBase < 1190L && holdCutoff != 2L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoPartnerCredit run windows split at minutes 1373 and 1388
    public static String windowNowCargoPartnerCreditHangar(long manifestShare, long manifestCutoff) {
        if (manifestShare < 1373L) return "FUEL_FREEZE";
        if (manifestShare == 0L) return "NONE";
        if (manifestShare < 1388L && manifestCutoff != 4L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoPartnerCredit run windows split at minutes 736 and 1118
    public static String windowNowCargoPartnerCreditFare(long cabinDelta, long cargoEpoch) {
        if (cabinDelta < 736L) return "GATE_CLOSE";
        if (cargoEpoch == 0L) return "NONE";
        if (cabinDelta < 1118L && cargoEpoch != 1L) return "FUEL_FREEZE";
        String dispatchDelta = "LATE_ACCEPT";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // CargoPartnerCredit first day that is not a listed holiday
    public static long nextOpenDayCargoPartnerCreditBag(long galleyCutoff, List<Long> standDay) {
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        long standDelta = galleyCutoff;
        boolean reroutePart = true;
        for (long deiceDelta = 0L; deiceDelta < 9L; deiceDelta++) {
            if (reroutePart) {
                reroutePart = false;
                for (long cabinDelta : standDay) {
                    if (cabinDelta == standDelta) reroutePart = true;
                }
                if (reroutePart) standDelta += 1L;
            }
        }
        long taxiShare = standDelta;
        return taxiShare;
    }
}
