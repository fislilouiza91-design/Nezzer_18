package com.huawei.hms.push.utils;

import com.huawei.hms.support.log.HMSLog;
import com.taobao.ju.track.impl.TrackImpl;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DateUtil {
    private DateUtil() {
    }

    public static String parseMilliSecondToString(Long l12) {
        if (l12 == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(l12);
        } catch (Exception e12) {
            HMSLog.e("DateUtil", "parseMilliSecondToString Exception.", e12);
            return null;
        }
    }

    public static long parseUtcToMillisecond(String str) throws StringIndexOutOfBoundsException, ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.parse(str.substring(0, str.indexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) + (str.substring(str.indexOf(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)).substring(0, 4) + "Z")).getTime();
    }
}
