package com.ais.saleportal.domain.enumeration;

public enum Language {
    VN,EN;


    static public boolean isMember(String param) {
        Language[] languages = Language.values();
        for (Language language : languages)
            if (language.name().equals(param))
                return true;
        return false;
    }
}
