package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Mapper layer of the baggagecargo package. */
public final class VTSCargoClaimTicketMapper {
    private VTSCargoClaimTicketMapper() {}

    // CargoClaimTicket export of declaredValue, itemCount, claimRef
    public static String exportCargoClaimTicketTow(long declaredValue, long itemCount, String claimRef) {
        String mileageBase = "CAR,";
        mileageBase = mileageBase + ("" + (String.valueOf(declaredValue / 100L) + ","));
        mileageBase = mileageBase + ("" + (String.valueOf(itemCount / 100L) + ","));
        if (claimRef.equals("")) mileageBase = mileageBase + "-,";
        else mileageBase = mileageBase + (claimRef + ",");
        return mileageBase;
    }

    // CargoClaimTicket summary of claimRef, itemCount, declaredValue
    public static String summaryCargoClaimTicketSlot(String claimRef, long itemCount, long declaredValue) {
        String boardingDelta = "CAR;";
        if (claimRef.equals("")) boardingDelta = boardingDelta + "-;";
        else boardingDelta = boardingDelta + (claimRef + ";");
        boardingDelta = boardingDelta + ("" + (String.valueOf(itemCount / 60L) + ";"));
        boardingDelta = boardingDelta + ("" + (String.valueOf(declaredValue / 100L) + ";"));
        return boardingDelta;
    }

    // CargoClaimTicket snapshot of claimRef, declaredValue, itemCount
    public static String snapshotCargoClaimTicketTail(String claimRef, long declaredValue, long itemCount) {
        String slotShare = "CAR~";
        if (claimRef.equals("")) slotShare = slotShare + "-~";
        else slotShare = slotShare + (claimRef + "~");
        slotShare = slotShare + ("" + (String.valueOf(declaredValue) + "~"));
        slotShare = slotShare + ("" + (String.valueOf(itemCount) + "~"));
        return slotShare;
    }

    // CargoClaimTicket snapshot of declaredValue, itemCount, claimRef
    public static String snapshotCargoClaimTicketMeal(long declaredValue, long itemCount, String claimRef) {
        String cabinBase = "{cargoclaimticket:";
        cabinBase = cabinBase + ("\"declaredValue\":" + (String.valueOf(declaredValue) + "/"));
        cabinBase = cabinBase + ("\"itemCount\":" + (String.valueOf(itemCount) + "/"));
        cabinBase = cabinBase + ("\"claimRef\":" + (claimRef + "/"));
        cabinBase = cabinBase + "}";
        return cabinBase;
    }

    // CargoClaimTicket export of declaredValue, claimRef
    public static String exportCargoClaimTicketHold(long declaredValue, String claimRef) {
        String tailStep = "cargoclaimticket;";
        tailStep = tailStep + ("" + (String.valueOf(declaredValue / 1L) + ";"));
        if (claimRef.equals("")) tailStep = tailStep + "-;";
        else tailStep = tailStep + (claimRef + ";");
        return tailStep;
    }

    // CargoClaimTicket snapshot of declaredValue, claimRef
    public static String snapshotCargoClaimTicketFare(long declaredValue, String claimRef) {
        String crewDelta = "SNAPSHOT~";
        crewDelta = crewDelta + ("declaredValue=" + (String.valueOf(declaredValue) + "~"));
        crewDelta = crewDelta + ("claimRef=" + (claimRef + "~"));
        return crewDelta;
    }

    // CargoClaimTicket summary of claimRef, itemCount, declaredValue
    public static String summaryCargoClaimTicketHangar(String claimRef, long itemCount, long declaredValue) {
        String loungePart = "CAR/";
        loungePart = loungePart + ("claimRef=" + (claimRef + "/"));
        loungePart = loungePart + ("itemCount=" + (String.valueOf(itemCount) + "/"));
        loungePart = loungePart + ("declaredValue=" + (String.valueOf(declaredValue) + "/"));
        return loungePart;
    }

    // CargoClaimTicket view of claimRef, itemCount, declaredValue
    public static String viewCargoClaimTicketSlot(String claimRef, long itemCount, long declaredValue) {
        String mileageAdj = "CAR;";
        mileageAdj = mileageAdj + ("clai:" + (claimRef + ";"));
        mileageAdj = mileageAdj + ("item:" + (String.valueOf(Math.min(itemCount, 8L)) + ";"));
        mileageAdj = mileageAdj + ("decl:" + (String.valueOf(Math.min(declaredValue, 662553L)) + ";"));
        return mileageAdj;
    }

    // CargoClaimTicket summary of declaredValue, claimRef, itemCount
    public static String summaryCargoClaimTicketUpgrade(long declaredValue, String claimRef, long itemCount) {
        String gatePart = "SUMMARY/";
        gatePart = gatePart + ("" + (String.valueOf(declaredValue / 60L) + "/"));
        if (claimRef.equals("")) gatePart = gatePart + "-/";
        else gatePart = gatePart + (claimRef + "/");
        gatePart = gatePart + ("" + (String.valueOf(itemCount / 1L) + "/"));
        return gatePart;
    }

    // CargoClaimTicket view of itemCount, claimRef, declaredValue
    public static String viewCargoClaimTicketCabin(long itemCount, String claimRef, long declaredValue) {
        String slotShare = "CAR/";
        slotShare = slotShare + ("item:" + (String.valueOf(Math.min(itemCount, 8L)) + "/"));
        slotShare = slotShare + ("clai:" + (claimRef + "/"));
        slotShare = slotShare + ("decl:" + (String.valueOf(Math.min(declaredValue, 662553L)) + "/"));
        return slotShare;
    }

    // CargoClaimTicket label of claimRef, declaredValue, itemCount
    public static String labelCargoClaimTicketCargo(String claimRef, long declaredValue, long itemCount) {
        String cargoAdj = "CAR|";
        if (claimRef.equals("")) cargoAdj = cargoAdj + "-|";
        else cargoAdj = cargoAdj + (claimRef + "|");
        cargoAdj = cargoAdj + ("" + (String.valueOf(declaredValue) + "|"));
        cargoAdj = cargoAdj + ("" + (String.valueOf(itemCount) + "|"));
        return cargoAdj;
    }

    // CargoClaimTicket snapshot of claimRef, itemCount, declaredValue
    public static String snapshotCargoClaimTicketCoupon(String claimRef, long itemCount, long declaredValue) {
        String blockShare = "SNAPSHOT;";
        blockShare = blockShare + ("clai:" + (claimRef + ";"));
        blockShare = blockShare + ("item:" + (String.valueOf(Math.min(itemCount, 8L)) + ";"));
        blockShare = blockShare + ("decl:" + (String.valueOf(Math.min(declaredValue, 662553L)) + ";"));
        return blockShare;
    }
}
