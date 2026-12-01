package com.taobao.message.opensdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.TimeStamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TimeUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ONE_DAY = 86400000;
    public static final long ONE_HOUR = 3600000;
    public static final long ONE_MINUS = 60000;
    public static final long ONE_WEEK = 604800000;
    public static StringBuffer sBuffer = new StringBuffer(8);

    private static String convertHourAndMinus(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1791133145")) {
            return (String) iSurgeon.surgeon$dispatch("-1791133145", new Object[]{Long.valueOf(j12), Long.valueOf(j13)});
        }
        StringBuffer stringBuffer = sBuffer;
        stringBuffer.delete(0, stringBuffer.length());
        if (j12 < 10) {
            sBuffer.append('0');
        }
        sBuffer.append(j12);
        sBuffer.append(':');
        if (j13 < 10) {
            sBuffer.append('0');
        }
        sBuffer.append(j13);
        return sBuffer.toString();
    }

    public static String formatTimeForMsgCenterCategory(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943638606")) {
            return (String) iSurgeon.surgeon$dispatch("943638606", new Object[]{Long.valueOf(j12)});
        }
        if (j12 == 0) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy/MM/dd", Locale.getDefault());
        long currentTimeStamp = TimeStamp.getCurrentTimeStamp() + 1000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j12);
        if (currentTimeStamp - j12 < 0) {
            return simpleDateFormat.format(calendar.getTime());
        }
        long offset = currentTimeStamp - ((((long) TimeZone.getDefault().getOffset(currentTimeStamp)) + currentTimeStamp) % 86400000);
        if (j12 - offset >= 0) {
            return convertHourAndMinus(calendar.get(11), calendar.get(12));
        }
        if (offset - j12 < 86400000) {
            return "昨天";
        }
        return j12 - getFirstDayOfWeek(offset) > 0 ? getWeekOfTime(j12) : simpleDateFormat.format(calendar.getTime());
    }

    public static long getFirstDayOfWeek(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827563036")) {
            return ((Long) iSurgeon.surgeon$dispatch("1827563036", new Object[]{Long.valueOf(j12)})).longValue();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j12);
        int i12 = calendar.get(7);
        calendar.add(5, i12 == 1 ? -6 : 2 - i12);
        return calendar.getTimeInMillis();
    }

    public static String getWeekOfTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095769321")) {
            return (String) iSurgeon.surgeon$dispatch("-1095769321", new Object[]{Long.valueOf(j12)});
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j12);
        switch (calendar.get(7)) {
            case 1:
                return "星期日";
            case 2:
                return "星期一";
            case 3:
                return "星期二";
            case 4:
                return "星期三";
            case 5:
                return "星期四";
            case 6:
                return "星期五";
            case 7:
                return "星期六";
            default:
                return "";
        }
    }

    public static int isToday(long j12) throws ParseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248969989")) {
            return ((Integer) iSurgeon.surgeon$dispatch("248969989", new Object[]{Long.valueOf(j12)})).intValue();
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date2 = simpleDateFormat.parse(simpleDateFormat.format(date));
        if (date2.getTime() - j12 <= 0) {
            return (date2.getTime() - j12 > 0 || j12 - date2.getTime() > 86400000) ? 1 : 0;
        }
        if (date2.getTime() - j12 <= 86400000) {
            return -1;
        }
        return j12 - getFirstDayOfWeek(date2.getTime()) > 0 ? -2 : -3;
    }
}
