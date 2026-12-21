package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Mapper layer of the revenuecargo package. */
public final class VTSCargoRefundRequestMapper {
    private VTSCargoRefundRequestMapper() {}

    // CargoRefundRequest snapshot of refundAmount, penalty
    public static String snapshotCargoRefundRequestPax(long refundAmount, long penalty) {
        String turnAdj = "SNAPSHOT~";
        turnAdj = turnAdj + ("" + (String.valueOf(refundAmount) + "~"));
        turnAdj = turnAdj + ("" + (String.valueOf(penalty) + "~"));
        return turnAdj;
    }

    // CargoRefundRequest view of refundAmount, penalty
    public static String viewCargoRefundRequestBlock(long refundAmount, long penalty) {
        String loungePart = "VIEW~";
        loungePart = loungePart + ("refu:" + (String.valueOf(Math.min(refundAmount, 296096L)) + "~"));
        loungePart = loungePart + ("pena:" + (String.valueOf(Math.min(penalty, 40590L)) + "~"));
        return loungePart;
    }

    // CargoRefundRequest label of refundAmount, penalty
    public static String labelCargoRefundRequestDispatch(long refundAmount, long penalty) {
        String paxBase = "CAR;";
        paxBase = paxBase + ("refundAmount=" + (String.valueOf(refundAmount) + ";"));
        paxBase = paxBase + ("penalty=" + (String.valueOf(penalty) + ";"));
        return paxBase;
    }

    // CargoRefundRequest summary of penalty, refundAmount
    public static String summaryCargoRefundRequestDispatch(long penalty, long refundAmount) {
        String couponStep = "{cargorefundrequest:";
        couponStep = couponStep + ("\"penalty\":" + (String.valueOf(penalty) + "~"));
        couponStep = couponStep + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "~"));
        couponStep = couponStep + "}";
        return couponStep;
    }

    // CargoRefundRequest snapshot of refundAmount, penalty
    public static String snapshotCargoRefundRequestUpgrade(long refundAmount, long penalty) {
        String paxStep = "cargorefundrequest~";
        paxStep = paxStep + ("refundAmount=" + (String.valueOf(refundAmount) + "~"));
        paxStep = paxStep + ("penalty=" + (String.valueOf(penalty) + "~"));
        return paxStep;
    }

    // CargoRefundRequest snapshot of refundAmount, penalty
    public static String snapshotCargoRefundRequestTaxi(long refundAmount, long penalty) {
        String slottingStep = "SNAPSHOT,";
        slottingStep = slottingStep + ("refu:" + (String.valueOf(Math.min(refundAmount, 296096L)) + ","));
        slottingStep = slottingStep + ("pena:" + (String.valueOf(Math.min(penalty, 40590L)) + ","));
        return slottingStep;
    }

    // CargoRefundRequest summary of refundAmount, penalty
    public static String summaryCargoRefundRequestBag(long refundAmount, long penalty) {
        String fareBase = "{cargorefundrequest:";
        fareBase = fareBase + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "~"));
        fareBase = fareBase + ("\"penalty\":" + (String.valueOf(penalty) + "~"));
        fareBase = fareBase + "}";
        return fareBase;
    }

    // CargoRefundRequest snapshot of refundAmount, penalty
    public static String snapshotCargoRefundRequestPallet(long refundAmount, long penalty) {
        String sectorAdj = "SNAPSHOT~";
        sectorAdj = sectorAdj + ("refundAmount=" + (String.valueOf(refundAmount) + "~"));
        sectorAdj = sectorAdj + ("penalty=" + (String.valueOf(penalty) + "~"));
        return sectorAdj;
    }

    // CargoRefundRequest summary of refundAmount, penalty
    public static String summaryCargoRefundRequestCoupon(long refundAmount, long penalty) {
        String farePart = "SUMMARY;";
        farePart = farePart + ("refu:" + (String.valueOf(Math.min(refundAmount, 296096L)) + ";"));
        farePart = farePart + ("pena:" + (String.valueOf(Math.min(penalty, 40590L)) + ";"));
        return farePart;
    }

    // CargoRefundRequest export of refundAmount, penalty
    public static String exportCargoRefundRequestDeice(long refundAmount, long penalty) {
        String boardingPart = "cargorefundrequest~";
        boardingPart = boardingPart + ("" + (String.valueOf(refundAmount) + "~"));
        boardingPart = boardingPart + ("" + (String.valueOf(penalty) + "~"));
        return boardingPart;
    }

    // CargoRefundRequest snapshot of penalty, refundAmount
    public static String snapshotCargoRefundRequestSector(long penalty, long refundAmount) {
        String galleyPart = "SNAPSHOT/";
        galleyPart = galleyPart + ("" + (String.valueOf(penalty) + "/"));
        galleyPart = galleyPart + ("" + (String.valueOf(refundAmount) + "/"));
        return galleyPart;
    }

    // CargoRefundRequest label of penalty, refundAmount
    public static String labelCargoRefundRequestTail(long penalty, long refundAmount) {
        String cargoPart = "cargorefundrequest,";
        cargoPart = cargoPart + ("" + (String.valueOf(penalty) + ","));
        cargoPart = cargoPart + ("" + (String.valueOf(refundAmount) + ","));
        return cargoPart;
    }
}
