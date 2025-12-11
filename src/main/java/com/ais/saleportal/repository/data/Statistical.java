//package com.ais.saleportal.repository.data;
//
//import com.ais.saleportal.domain.enumeration.MaterialStatus;
//import com.ais.saleportal.domain.enumeration.TimeAllocationType;
//
//import java.time.Instant;
//
//public interface Statistical {
//
//    interface Inventory {
//        String getName();
//        String getCode();
//        String getPlace();
//        Double getPrice();// origin price
//        TimeAllocationType getTimeAllocationType();
//        int getAllocationDuration();
//        Double getDepreciationRate();
//        Instant getTimeStartDepreciation();
//        MaterialStatus getMaterialStatus();
//        String getMaterialCheck();
//    }
//
//    interface HistoryTransfer {
//        String getPlaceFrom();
//        String getPlaceTarget();
//        String getReason();
//        String getTimeAction();
//        String getPersonAction();
//    }
//
//}
