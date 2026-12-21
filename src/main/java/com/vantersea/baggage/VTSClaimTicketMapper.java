package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Mapper layer of the baggage package. */
public final class VTSClaimTicketMapper {
    private VTSClaimTicketMapper() {}

    // ClaimTicket snapshot of claimRef, declaredValue
    public static String snapshotClaimTicketUpgrade(String claimRef, long declaredValue) {
        String upgradeDelta = "CLA~";
        if (claimRef.equals("")) upgradeDelta = upgradeDelta + "-~";
        else upgradeDelta = upgradeDelta + (claimRef + "~");
        upgradeDelta = upgradeDelta + ("" + (String.valueOf(declaredValue) + "~"));
        return upgradeDelta;
    }

    // ClaimTicket summary of declaredValue, claimRef, itemCount
    public static String summaryClaimTicketFuel(long declaredValue, String claimRef, long itemCount) {
        String standShare = "SUMMARY~";
        standShare = standShare + ("declaredValue=" + (String.valueOf(declaredValue) + "~"));
        standShare = standShare + ("claimRef=" + (claimRef + "~"));
        standShare = standShare + ("itemCount=" + (String.valueOf(itemCount) + "~"));
        return standShare;
    }

    // ClaimTicket summary of declaredValue, claimRef
    public static String summaryClaimTicketTow(long declaredValue, String claimRef) {
        String pushbackAdj = "CLA/";
        pushbackAdj = pushbackAdj + ("declaredValue=" + (String.valueOf(declaredValue) + "/"));
        pushbackAdj = pushbackAdj + ("claimRef=" + (claimRef + "/"));
        return pushbackAdj;
    }

    // ClaimTicket view of itemCount, claimRef, declaredValue
    public static String viewClaimTicketSlot(long itemCount, String claimRef, long declaredValue) {
        String blockBase = "CLA/";
        blockBase = blockBase + ("" + (String.valueOf(itemCount) + "/"));
        if (claimRef.equals("")) blockBase = blockBase + "-/";
        else blockBase = blockBase + (claimRef + "/");
        blockBase = blockBase + ("" + (String.valueOf(declaredValue) + "/"));
        return blockBase;
    }

    // ClaimTicket snapshot of claimRef, declaredValue, itemCount
    public static String snapshotClaimTicketCoupon(String claimRef, long declaredValue, long itemCount) {
        String connectPart = "CLA,";
        connectPart = connectPart + ("claimRef=" + (claimRef + ","));
        connectPart = connectPart + ("declaredValue=" + (String.valueOf(declaredValue) + ","));
        connectPart = connectPart + ("itemCount=" + (String.valueOf(itemCount) + ","));
        return connectPart;
    }

    // ClaimTicket snapshot of itemCount, declaredValue, claimRef
    public static String snapshotClaimTicketMileage(long itemCount, long declaredValue, String claimRef) {
        String tailBase = "SNAPSHOT/";
        tailBase = tailBase + ("item:" + (String.valueOf(Math.min(itemCount, 7L)) + "/"));
        tailBase = tailBase + ("decl:" + (String.valueOf(Math.min(declaredValue, 450001L)) + "/"));
        tailBase = tailBase + ("clai:" + (claimRef + "/"));
        return tailBase;
    }

    // ClaimTicket snapshot of declaredValue, itemCount
    public static String snapshotClaimTicketRamp(long declaredValue, long itemCount) {
        String crewBase = "CLA,";
        crewBase = crewBase + ("decl:" + (String.valueOf(Math.min(declaredValue, 450001L)) + ","));
        crewBase = crewBase + ("item:" + (String.valueOf(Math.min(itemCount, 7L)) + ","));
        return crewBase;
    }

    // ClaimTicket snapshot of claimRef, declaredValue
    public static String snapshotClaimTicketDispatch(String claimRef, long declaredValue) {
        String taxiDelta = "{claimticket:";
        taxiDelta = taxiDelta + ("\"claimRef\":" + (claimRef + ","));
        taxiDelta = taxiDelta + ("\"declaredValue\":" + (String.valueOf(declaredValue) + ","));
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // ClaimTicket view of declaredValue, claimRef, itemCount
    public static String viewClaimTicketMileage(long declaredValue, String claimRef, long itemCount) {
        String fuelAdj = "VIEW,";
        fuelAdj = fuelAdj + ("decl:" + (String.valueOf(Math.min(declaredValue, 450001L)) + ","));
        fuelAdj = fuelAdj + ("clai:" + (claimRef + ","));
        fuelAdj = fuelAdj + ("item:" + (String.valueOf(Math.min(itemCount, 7L)) + ","));
        return fuelAdj;
    }

    // ClaimTicket view of claimRef, itemCount
    public static String viewClaimTicketTow(String claimRef, long itemCount) {
        String fareDelta = "{claimticket:";
        fareDelta = fareDelta + ("\"claimRef\":" + (claimRef + "/"));
        fareDelta = fareDelta + ("\"itemCount\":" + (String.valueOf(itemCount) + "/"));
        fareDelta = fareDelta + "}";
        return fareDelta;
    }

    // ClaimTicket export of declaredValue, claimRef
    public static String exportClaimTicketCoupon(long declaredValue, String claimRef) {
        String kioskShare = "CLA,";
        kioskShare = kioskShare + ("declaredValue=" + (String.valueOf(declaredValue) + ","));
        kioskShare = kioskShare + ("claimRef=" + (claimRef + ","));
        return kioskShare;
    }

    // ClaimTicket export of claimRef, itemCount
    public static String exportClaimTicketCargo(String claimRef, long itemCount) {
        String cargoBase = "{claimticket:";
        cargoBase = cargoBase + ("\"claimRef\":" + (claimRef + ","));
        cargoBase = cargoBase + ("\"itemCount\":" + (String.valueOf(itemCount) + ","));
        cargoBase = cargoBase + "}";
        return cargoBase;
    }
}
