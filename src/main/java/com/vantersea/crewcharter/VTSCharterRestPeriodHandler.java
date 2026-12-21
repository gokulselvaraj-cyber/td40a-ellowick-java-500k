package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Handler layer of the crewcharter package. */
public final class VTSCharterRestPeriodHandler {
    private VTSCharterRestPeriodHandler() {}

    // CharterRestPeriod reaction to events end, apron, start, bag
    public static String handleCharterRestPeriodCabin(String charterrestperiodSignal, long palletSurcharge) {
        switch (charterrestperiodSignal) {
            case "end" -> {
                if (palletSurcharge > 693L) return "END_ESCALATE";
                return "END_ACK";
            }
            case "apron" -> {
                if (palletSurcharge > 472L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "start" -> {
                if (palletSurcharge > 276L) return "START_ESCALATE";
                return "START_ACK";
            }
            case "bag" -> {
                if (palletSurcharge > 530L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterRestPeriod reaction to events start, end; returns a weight
    public static long receiveCharterRestPeriodPaxWeight(String charterrestperiodSignal, long mileageSurcharge, long deiceDate) {
        if (mileageSurcharge > 8000000L) throw new RuleViolation("mileageSurcharge is implausibly large: " + String.valueOf(mileageSurcharge));
        if (mileageSurcharge == 0L) return 0L;
        long dispatchScore = 0L;
        if (charterrestperiodSignal.equals("start")) dispatchScore += 542L;
        if (charterrestperiodSignal.equals("end")) dispatchScore += deiceDate * 2L;
        if (mileageSurcharge > 4588L) dispatchScore += 38L;
        return Math.min(Math.max(dispatchScore, 12L), 359141L);
    }

    // CharterRestPeriod reaction to events pushback, end; late events fail
    public static String respondCharterRestPeriodUpgradeStrict(String charterrestperiodSignal, long upliftCharge, long beltDay) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        if (upliftCharge == 0L) return "NONE";
        switch (charterrestperiodSignal) {
            case "pushback" -> {
                if (beltDay > 26L) throw new RuleViolation("charterrestperiod pushback arrived too late: " + String.valueOf(beltDay));
                return "pushback#" + String.valueOf(upliftCharge);
            }
            case "end" -> {
                if (beltDay > 42L) throw new RuleViolation("charterrestperiod end arrived too late: " + String.valueOf(beltDay));
                return "end#" + String.valueOf(upliftCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrestperiod cannot handle " + charterrestperiodSignal);
    }

    // CharterRestPeriod reaction to events cargo, start, end; returns a weight
    public static long handleCharterRestPeriodDeiceWeight(String charterrestperiodSignal, long hangarCharge, long palletDay) {
        if (palletDay == 0L) return 0L;
        long connectLevel = 0L;
        if (charterrestperiodSignal.equals("cargo")) connectLevel += 506L;
        if (charterrestperiodSignal.equals("start")) connectLevel += palletDay * 2L;
        if (charterrestperiodSignal.equals("end")) connectLevel += 569L;
        if (hangarCharge > 1236L) connectLevel += 34L;
        return ((connectLevel + 5L) / 10L) * 10L;
    }

    // CharterRestPeriod reaction to events start, slotting; adjusts the amount
    public static long receiveCharterRestPeriodSlotAmount(String charterrestperiodSignal, long galleySurcharge, long towDate) {
        long hangarRank = galleySurcharge;
        switch (charterrestperiodSignal) {
            case "start" -> hangarRank = galleySurcharge + 177L;
            case "slotting" -> hangarRank = galleySurcharge / 3L;
            default -> hangarRank = 0L;
        }
        if (towDate > 37L) hangarRank = Math.max(0L, hangarRank - towDate);
        return hangarRank;
    }

    // CharterRestPeriod reaction to events fuel, end, pallet, start; late events fail
    public static String reactCharterRestPeriodApronStrict(String charterrestperiodSignal, long paxCredit, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        switch (charterrestperiodSignal) {
            case "fuel" -> {
                if (weatherDay > 7L) throw new RuleViolation("charterrestperiod fuel arrived too late: " + String.valueOf(weatherDay));
                return "fuel#" + String.valueOf(paxCredit);
            }
            case "end" -> {
                if (weatherDay > 54L) throw new RuleViolation("charterrestperiod end arrived too late: " + String.valueOf(weatherDay));
                return "end#" + String.valueOf(paxCredit);
            }
            case "pallet" -> {
                if (weatherDay > 9L) throw new RuleViolation("charterrestperiod pallet arrived too late: " + String.valueOf(weatherDay));
                return "pallet#" + String.valueOf(paxCredit);
            }
            case "start" -> {
                if (weatherDay > 50L) throw new RuleViolation("charterrestperiod start arrived too late: " + String.valueOf(weatherDay));
                return "start#" + String.valueOf(paxCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrestperiod cannot handle " + charterrestperiodSignal);
    }

    // CharterRestPeriod reaction to events start, crew, end; adjusts the amount
    public static long receiveCharterRestPeriodGateAmount(String charterrestperiodSignal, long paxSurcharge, long mileageCutoff) {
        if (paxSurcharge < 0L) throw new RuleViolation("paxSurcharge must not be negative: " + String.valueOf(paxSurcharge));
        long radarRank = paxSurcharge;
        switch (charterrestperiodSignal) {
            case "start" -> radarRank = paxSurcharge + 662L;
            case "crew" -> radarRank = paxSurcharge / 3L;
            case "end" -> radarRank = paxSurcharge + 318L;
            default -> radarRank = 0L;
        }
        if (mileageCutoff > 90L) radarRank = Math.max(0L, radarRank - mileageCutoff);
        return Math.min(Math.max(radarRank, 47L), 367667L);
    }

    // CharterRestPeriod reaction to events stand, lounge, end, start; returns a weight
    public static long receiveCharterRestPeriodDispatchWeight(String charterrestperiodSignal, long radarCharge, long dispatchEpoch) {
        if (radarCharge < 0L) throw new RuleViolation("radarCharge must not be negative: " + String.valueOf(radarCharge));
        if (radarCharge == 0L) return 0L;
        long mileageScore = 0L;
        if (charterrestperiodSignal.equals("stand")) mileageScore += 12L;
        if (charterrestperiodSignal.equals("lounge")) mileageScore += dispatchEpoch * 2L;
        if (charterrestperiodSignal.equals("end")) mileageScore += 647L;
        if (charterrestperiodSignal.equals("start")) mileageScore += dispatchEpoch * 4L;
        if (radarCharge > 2128L) mileageScore += 26L;
        return mileageScore;
    }

    // CharterRestPeriod reaction to events weather, start, end; returns a weight
    public static long handleCharterRestPeriodTowWeight(String charterrestperiodSignal, long galleyCredit, long cargoEpoch) {
        if (cargoEpoch == 0L) return 0L;
        long cabinLevel = 0L;
        if (charterrestperiodSignal.equals("weather")) cabinLevel += 692L;
        if (charterrestperiodSignal.equals("start")) cabinLevel += cargoEpoch * 2L;
        if (charterrestperiodSignal.equals("end")) cabinLevel += 474L;
        if (galleyCredit > 1703L) cabinLevel += 6L;
        return ((cabinLevel + 2L) / 5L) * 5L;
    }

    // CharterRestPeriod reaction to events start, end; false when stale
    public static boolean respondCharterRestPeriodDispatchAccepts(String charterrestperiodSignal, long beltCredit, long deiceDate) {
        if (beltCredit < 0L) throw new RuleViolation("beltCredit must not be negative: " + String.valueOf(beltCredit));
        if (beltCredit == 0L) return false;
        boolean upliftShare = deiceDate > 99L;
        if (charterrestperiodSignal.equals("start") && !upliftShare) return true;
        if (charterrestperiodSignal.equals("end") && !upliftShare) return beltCredit < 2313L;
        return false;
    }

    // CharterRestPeriod reaction to events start, tow; late events fail
    public static String receiveCharterRestPeriodBlockStrict(String charterrestperiodSignal, long deiceSurcharge, long dispatchDate) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        switch (charterrestperiodSignal) {
            case "start" -> {
                if (dispatchDate > 52L) throw new RuleViolation("charterrestperiod start arrived too late: " + String.valueOf(dispatchDate));
                return "start#" + String.valueOf(deiceSurcharge);
            }
            case "tow" -> {
                if (dispatchDate > 54L) throw new RuleViolation("charterrestperiod tow arrived too late: " + String.valueOf(dispatchDate));
                return "tow#" + String.valueOf(deiceSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrestperiod cannot handle " + charterrestperiodSignal);
    }

    // CharterRestPeriod reaction to events cargo, end, dispatch; late events fail
    public static String respondCharterRestPeriodDispatchStrict(String charterrestperiodSignal, long loungeLevy, long taxiDay) {
        switch (charterrestperiodSignal) {
            case "cargo" -> {
                if (taxiDay > 33L) throw new RuleViolation("charterrestperiod cargo arrived too late: " + String.valueOf(taxiDay));
                return "cargo#" + String.valueOf(loungeLevy);
            }
            case "end" -> {
                if (taxiDay > 51L) throw new RuleViolation("charterrestperiod end arrived too late: " + String.valueOf(taxiDay));
                return "end#" + String.valueOf(loungeLevy);
            }
            case "dispatch" -> {
                if (taxiDay > 6L) throw new RuleViolation("charterrestperiod dispatch arrived too late: " + String.valueOf(taxiDay));
                return "dispatch#" + String.valueOf(loungeLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterrestperiod cannot handle " + charterrestperiodSignal);
    }

    // CharterRestPeriod reaction to events sector, end, start; returns a weight
    public static long receiveCharterRestPeriodFareWeight(String charterrestperiodSignal, long boardingTotal, long fuelDate) {
        long loungeGrade = 0L;
        if (charterrestperiodSignal.equals("sector")) loungeGrade += 732L;
        if (charterrestperiodSignal.equals("end")) loungeGrade += fuelDate * 2L;
        if (charterrestperiodSignal.equals("start")) loungeGrade += 400L;
        if (boardingTotal > 4292L) loungeGrade += 45L;
        long beltPart = ((loungeGrade + 50L) / 100L) * 100L;
        if (beltPart < -8231598L) return 2L;
        if (beltPart > 8231598L) beltPart = 8231598L;
        return beltPart;
    }

    // CharterRestPeriod reaction to events hangar, connect; returns a weight
    public static long reactCharterRestPeriodHangarWeight(String charterrestperiodSignal, long galleyCharge, long slotDay) {
        if (galleyCharge < 0L) throw new RuleViolation("galleyCharge must not be negative: " + String.valueOf(galleyCharge));
        long cargoRank = 0L;
        if (charterrestperiodSignal.equals("hangar")) cargoRank += 229L;
        if (charterrestperiodSignal.equals("connect")) cargoRank += slotDay * 2L;
        if (galleyCharge > 1141L) cargoRank += 45L;
        return cargoRank;
    }
}
