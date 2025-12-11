package com.ais.saleportal.domain.enumeration;

public enum UserType {
    INTERNAL_USER,
    EXTERNAL_USER;


    static public boolean isMember(String param) {
        UserType[] userTypes = UserType.values();
        for (UserType userType : userTypes)
            if (userType.name().equals(param))
                return true;
        return false;
    }
}
