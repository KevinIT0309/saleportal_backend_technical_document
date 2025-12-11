package com.ais.saleportal.util;

import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.TimeZone;

@Component
public class TimeProviderUtil {

    private final static ZoneId zoneId = ZoneId.of("Asia/Ho_Chi_Minh");
    private final static ZoneOffset zoneOffset = ZoneOffset.of("+07:00");

    public final static String patternIso = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    public static Date convertStringToDate(String strDate, String pattern) {
        try {
            if (strDate == null || strDate.isEmpty())
                return null;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
            return simpleDateFormat.parse(strDate);
        } catch (Exception e) {
            return null;
        }
    }
}
