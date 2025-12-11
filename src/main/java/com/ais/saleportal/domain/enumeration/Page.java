package com.ais.saleportal.domain.enumeration;

public enum Page {
    WELCOME, DASHBOARD, CREATE_SO;

    static public boolean isMember(String param) {
        Page[] pages = Page.values();
        for (Page page : pages)
            if (page.name().equals(param))
                return true;
        return false;
    }
}
