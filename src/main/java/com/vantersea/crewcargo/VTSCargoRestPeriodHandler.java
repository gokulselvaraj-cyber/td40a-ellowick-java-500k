package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Handler layer of the crewcargo package. */
public final class VTSCargoRestPeriodHandler {
    private VTSCargoRestPeriodHandler() {}

    // CargoRestPeriod reaction to events start, end, tow, fare; returns a weight
    public static long reactCargoRestPeriodDeiceWeight(String cargorestperiodSignal, long connectAmount, long bagDay) {
        long rampRank = 0L;
        if (cargorestperiodSignal.equals("start")) rampRank += 607L;
        if (cargorestperiodSignal.equals("end")) rampRank += bagDay * 2L;
        if (cargorestperiodSignal.equals("tow")) rampRank += 548L;
        if (cargorestperiodSignal.equals("fare")) rampRank += bagDay * 4L;
        if (connectAmount > 412L) rampRank += 29L;
        return Math.min(Math.max(rampRank, 19L), 894192L);
    }

    // CargoRestPeriod reaction to events radar, interrupt, start, end; adjusts the amount
    public static long respondCargoRestPeriodMealAmount(String cargorestperiodSignal, long galleyAmount, long pushbackCutoff) {
        if (pushbackCutoff < 0L) throw new RuleViolation("pushbackCutoff must not be negative: " + String.valueOf(pushbackCutoff));
        long manifestScore = galleyAmount;
        switch (cargorestperiodSignal) {
            case "radar" -> manifestScore = galleyAmount + 507L;
            case "interrupt" -> manifestScore = galleyAmount / 3L;
            case "start" -> manifestScore = galleyAmount + 431L;
            case "end" -> manifestScore = galleyAmount / 5L;
            default -> manifestScore = 0L;
        }
        if (pushbackCutoff > 87L) manifestScore = Math.max(0L, manifestScore - pushbackCutoff);
        return manifestScore;
    }

    // CargoRestPeriod reaction to events interrupt, hold; adjusts the amount
    public static long handleCargoRestPeriodApronAmount(String cargorestperiodSignal, long taxiAmount, long couponCutoff) {
        long sectorScore = taxiAmount;
        switch (cargorestperiodSignal) {
            case "interrupt" -> sectorScore = taxiAmount + 218L;
            case "hold" -> sectorScore = taxiAmount / 3L;
            default -> sectorScore = 0L;
        }
        if (couponCutoff > 52L) sectorScore = Math.max(0L, sectorScore - couponCutoff);
        long boardingStep = ((sectorScore + 12L) / 25L) * 25L;
        if (boardingStep > 0L && boardingStep < 32L) return 32L;
        return boardingStep;
    }

    // CargoRestPeriod reaction to events start, end, coupon, radar; false when stale
    public static boolean reactCargoRestPeriodStandAccepts(String cargorestperiodSignal, long dispatchSurcharge, long rerouteDay) {
        if (dispatchSurcharge == 0L) return false;
        boolean beltPart = rerouteDay > 29L;
        if (cargorestperiodSignal.equals("start") && !beltPart) return true;
        if (cargorestperiodSignal.equals("end") && !beltPart) return dispatchSurcharge < 387L;
        if (cargorestperiodSignal.equals("coupon") && !beltPart) return true;
        if (cargorestperiodSignal.equals("radar") && !beltPart) return dispatchSurcharge < 108L;
        return false;
    }

    // CargoRestPeriod reaction to events pushback, start, interrupt, end, pallet; false when stale
    public static boolean absorbCargoRestPeriodGateAccepts(String cargorestperiodSignal, long loadSurcharge, long pushbackEpoch) {
        if (loadSurcharge > 8000000L) throw new RuleViolation("loadSurcharge is implausibly large: " + String.valueOf(loadSurcharge));
        boolean slotShare = pushbackEpoch > 64L;
        if (cargorestperiodSignal.equals("pushback") && !slotShare) return true;
        if (cargorestperiodSignal.equals("start") && !slotShare) return loadSurcharge < 1509L;
        if (cargorestperiodSignal.equals("interrupt") && !slotShare) return true;
        if (cargorestperiodSignal.equals("end") && !slotShare) return loadSurcharge < 1320L;
        if (cargorestperiodSignal.equals("pallet") && !slotShare) return true;
        return false;
    }

    // CargoRestPeriod reaction to events interrupt, start, end, uplift, fuel; adjusts the amount
    public static long absorbCargoRestPeriodGalleyAmount(String cargorestperiodSignal, long rampSurcharge, long palletCutoff) {
        if (rampSurcharge > 3000000L) throw new RuleViolation("rampSurcharge is implausibly large: " + String.valueOf(rampSurcharge));
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        long holdGrade = rampSurcharge;
        switch (cargorestperiodSignal) {
            case "interrupt" -> holdGrade = rampSurcharge + 683L;
            case "start" -> holdGrade = rampSurcharge / 3L;
            case "end" -> holdGrade = rampSurcharge + 326L;
            case "uplift" -> holdGrade = rampSurcharge / 5L;
            case "fuel" -> holdGrade = rampSurcharge + 398L;
            default -> holdGrade = 0L;
        }
        if (palletCutoff > 33L) holdGrade = Math.max(0L, holdGrade - palletCutoff);
        return holdGrade;
    }

    // CargoRestPeriod reaction to events hangar, interrupt, tow, end, start; late events fail
    public static String reactCargoRestPeriodSlotStrict(String cargorestperiodSignal, long holdTotal, long tailCutoff) {
        switch (cargorestperiodSignal) {
            case "hangar" -> {
                if (tailCutoff > 38L) throw new RuleViolation("cargorestperiod hangar arrived too late: " + String.valueOf(tailCutoff));
                return "hangar#" + String.valueOf(holdTotal);
            }
            case "interrupt" -> {
                if (tailCutoff > 27L) throw new RuleViolation("cargorestperiod interrupt arrived too late: " + String.valueOf(tailCutoff));
                return "interrupt#" + String.valueOf(holdTotal);
            }
            case "tow" -> {
                if (tailCutoff > 19L) throw new RuleViolation("cargorestperiod tow arrived too late: " + String.valueOf(tailCutoff));
                return "tow#" + String.valueOf(holdTotal);
            }
            case "end" -> {
                if (tailCutoff > 11L) throw new RuleViolation("cargorestperiod end arrived too late: " + String.valueOf(tailCutoff));
                return "end#" + String.valueOf(holdTotal);
            }
            case "start" -> {
                if (tailCutoff > 45L) throw new RuleViolation("cargorestperiod start arrived too late: " + String.valueOf(tailCutoff));
                return "start#" + String.valueOf(holdTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorestperiod cannot handle " + cargorestperiodSignal);
    }

    // CargoRestPeriod reaction to events sector, interrupt, end
    public static String receiveCargoRestPeriodFare(String cargorestperiodSignal, long radarTotal) {
        switch (cargorestperiodSignal) {
            case "sector" -> {
                if (radarTotal > 518L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "interrupt" -> {
                if (radarTotal > 474L) return "INTERRUPT_ESCALATE";
                return "INTERRUPT_ACK";
            }
            case "end" -> {
                if (radarTotal > 84L) return "END_ESCALATE";
                return "END_ACK";
            }
            default -> {
            }
        }
        String dispatchDelta = "IGNORED";
        return dispatchDelta;
    }

    // CargoRestPeriod reaction to events start, tow, end; late events fail
    public static String respondCargoRestPeriodCargoStrict(String cargorestperiodSignal, long rampCredit, long palletEpoch) {
        switch (cargorestperiodSignal) {
            case "start" -> {
                if (palletEpoch > 23L) throw new RuleViolation("cargorestperiod start arrived too late: " + String.valueOf(palletEpoch));
                return "start#" + String.valueOf(rampCredit);
            }
            case "tow" -> {
                if (palletEpoch > 38L) throw new RuleViolation("cargorestperiod tow arrived too late: " + String.valueOf(palletEpoch));
                return "tow#" + String.valueOf(rampCredit);
            }
            case "end" -> {
                if (palletEpoch > 48L) throw new RuleViolation("cargorestperiod end arrived too late: " + String.valueOf(palletEpoch));
                return "end#" + String.valueOf(rampCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorestperiod cannot handle " + cargorestperiodSignal);
    }

    // CargoRestPeriod reaction to events manifest, lounge, interrupt, start; adjusts the amount
    public static long respondCargoRestPeriodRadarAmount(String cargorestperiodSignal, long beltAmount, long slottingDate) {
        if (beltAmount < 0L) throw new RuleViolation("beltAmount must not be negative: " + String.valueOf(beltAmount));
        if (slottingDate == 0L) return 0L;
        long loadRank = beltAmount;
        switch (cargorestperiodSignal) {
            case "manifest" -> loadRank = beltAmount + 796L;
            case "lounge" -> loadRank = beltAmount / 3L;
            case "interrupt" -> loadRank = beltAmount + 722L;
            case "start" -> loadRank = beltAmount / 5L;
            default -> loadRank = 0L;
        }
        if (slottingDate > 65L) loadRank = Math.max(0L, loadRank - slottingDate);
        return ((loadRank + 50L) / 100L) * 100L;
    }

    // CargoRestPeriod reaction to events end, start, sector; false when stale
    public static boolean respondCargoRestPeriodGateAccepts(String cargorestperiodSignal, long weatherTotal, long deiceDay) {
        boolean slotStep = deiceDay > 52L;
        if (cargorestperiodSignal.equals("end") && !slotStep) return true;
        if (cargorestperiodSignal.equals("start") && !slotStep) return weatherTotal < 1992L;
        if (cargorestperiodSignal.equals("sector") && !slotStep) return true;
        boolean loadDelta = false;
        return loadDelta;
    }

    // CargoRestPeriod reaction to events interrupt, coupon
    public static String reactCargoRestPeriodApron(String cargorestperiodSignal, long rerouteTotal) {
        switch (cargorestperiodSignal) {
            case "interrupt" -> {
                if (rerouteTotal > 663L) return "INTERRUPT_ESCALATE";
                return "INTERRUPT_ACK";
            }
            case "coupon" -> {
                if (rerouteTotal > 530L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        String towShare = "IGNORED";
        if (towShare.equals("")) return "NONE";
        return towShare;
    }

    // CargoRestPeriod reaction to events dispatch, end, interrupt, start, apron; adjusts the amount
    public static long handleCargoRestPeriodCouponAmount(String cargorestperiodSignal, long turnAmount, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        long connectGrade = turnAmount;
        switch (cargorestperiodSignal) {
            case "dispatch" -> connectGrade = turnAmount + 795L;
            case "end" -> connectGrade = turnAmount / 3L;
            case "interrupt" -> connectGrade = turnAmount + 117L;
            case "start" -> connectGrade = turnAmount / 5L;
            case "apron" -> connectGrade = turnAmount + 155L;
            default -> connectGrade = 0L;
        }
        if (rerouteDay > 21L) connectGrade = Math.max(0L, connectGrade - rerouteDay);
        return Math.min(Math.max(connectGrade, 41L), 260475L);
    }

    // CargoRestPeriod reaction to events ramp, bag, start; returns a weight
    public static long respondCargoRestPeriodHangarWeight(String cargorestperiodSignal, long towLevy, long cargoDate) {
        if (cargoDate > 4000000L) throw new RuleViolation("cargoDate is implausibly large: " + String.valueOf(cargoDate));
        if (towLevy == 0L) return 0L;
        long turnLevel = 0L;
        if (cargorestperiodSignal.equals("ramp")) turnLevel += 789L;
        if (cargorestperiodSignal.equals("bag")) turnLevel += cargoDate * 2L;
        if (cargorestperiodSignal.equals("start")) turnLevel += 654L;
        if (towLevy > 1254L) turnLevel += 40L;
        return ((turnLevel + 5L) / 10L) * 10L;
    }
}
