package com.taobao.android.ultron.common.utils;

import ag0.i;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.extra.uc.m;
import android.widget.Toast;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TimeProfileUtil {
    public static final String KEY_ULTRON_PROFILE = "ultronProfile";
    public static final String TAG = "UltronPerformance";
    private static HashMap<String, Long> sStartTraceIdMap = new HashMap<>();
    private static HashMap<String, Long> sStageTraceIdMap = new HashMap<>();
    public static boolean sLogTimeProfile = false;

    public static void end(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l12 = sStageTraceIdMap.get(str);
            Long l13 = sStartTraceIdMap.get(str);
            if (l12 != null && l12.longValue() > 0) {
                long jLongValue = jCurrentTimeMillis - l12.longValue();
                StringBuilder sbC = i.c("结束-", str, ": ", str2, ", 耗时: ");
                sbC.append(jLongValue);
                UnifyLog.e(TAG, sbC.toString());
            }
            if (l13 != null && l13.longValue() > 0) {
                long jLongValue2 = jCurrentTimeMillis - l13.longValue();
                StringBuilder sbC2 = i.c("从开始到结束", str, ": ", str2, ", 总耗时: ");
                sbC2.append(jLongValue2);
                UnifyLog.e(TAG, sbC2.toString());
            }
            sStageTraceIdMap.remove(str);
            sStartTraceIdMap.remove(str);
        }
    }

    public static String processSwitch(Context context, Uri uri) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter(KEY_ULTRON_PROFILE)) == null) {
            return null;
        }
        sLogTimeProfile = Boolean.TRUE.toString().equals(queryParameter);
        String str = "更新开关: ultronProfile is " + sLogTimeProfile;
        Toast.makeText(context.getApplicationContext(), str, 0).show();
        return str;
    }

    public static void stage(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l12 = sStageTraceIdMap.get(str);
            if (l12 == null) {
                l12 = sStartTraceIdMap.get(str);
            }
            if (l12 == null || l12.longValue() <= 0) {
                UnifyLog.e(TAG, m.a("过程-", str, ": ", str2, ", no time"));
            } else {
                long jLongValue = jCurrentTimeMillis - l12.longValue();
                StringBuilder sbC = i.c("过程-", str, ": ", str2, ", 耗时: ");
                sbC.append(jLongValue);
                UnifyLog.e(TAG, sbC.toString());
            }
            sStageTraceIdMap.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void stageFromStart(String str, String str2) {
        if (sLogTimeProfile) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l12 = sStartTraceIdMap.get(str);
            if (l12 == null) {
                UnifyLog.e(TAG, m.a("开始至过程-", str, ": ", str2, ", no time"));
                return;
            }
            if (l12.longValue() > 0) {
                long jLongValue = jCurrentTimeMillis - l12.longValue();
                StringBuilder sbC = i.c("开始至过程-", str, ": ", str2, ", 耗时: ");
                sbC.append(jLongValue);
                UnifyLog.e(TAG, sbC.toString());
            }
            sStageTraceIdMap.put(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void start(String str, String str2) {
        if (sLogTimeProfile) {
            UnifyLog.e(TAG, com.facebook.m.c("开始-", str, ": ", str2));
            sStartTraceIdMap.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
