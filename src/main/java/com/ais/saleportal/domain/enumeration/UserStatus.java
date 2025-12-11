package com.ais.saleportal.domain.enumeration;

public enum UserStatus {
    ACTIVE,
    DEACTIVE,
    PENDING;


    static public boolean isMember(String param) {
        UserStatus[] userStatuses = UserStatus.values();
        for (UserStatus userStatus : userStatuses)
            if (userStatus.name().equals(param))
                return true;
        return false;
    }
}
