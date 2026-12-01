package com.taobao.ju.track.util;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class LogUtil {
    private static final String DEFAULT_PREFIX = "LogUtil";
    private static final String LAST_TIME = "last_time";
    private static final String PRINT_INTERVAL = "print_interval";
    private static final String TIMES = "times";
    private static final String TOTAL_TIME = "total_time";
    private static final boolean isDebug = true;
    private static Map<String, Map> mAvgTime = new HashMap();
    private static long time;

    public static void avgTimeEnd(String str, Object... objArr) {
        Map map = mAvgTime.get(str);
        if (map != null) {
            map.put(TOTAL_TIME, Long.valueOf((System.currentTimeMillis() + Long.valueOf(String.valueOf(map.get(TOTAL_TIME))).longValue()) - Long.valueOf(String.valueOf(map.get(LAST_TIME))).longValue()));
            long jLongValue = Long.valueOf(String.valueOf(map.get(PRINT_INTERVAL))).longValue();
            long jLongValue2 = Long.valueOf(String.valueOf(map.get("times"))).longValue() + 1;
            if (jLongValue2 < jLongValue) {
                map.put("times", Long.valueOf(jLongValue2));
            } else {
                getMsg(objArr);
                mAvgTime.put(str, null);
            }
        }
    }

    public static void avgTimeStart(String str, long j12, Object... objArr) {
        Map map = mAvgTime.get(str);
        Map map2 = map;
        if (map == null) {
            HashMap map3 = new HashMap();
            map3.put(TOTAL_TIME, 0L);
            map3.put(PRINT_INTERVAL, Long.valueOf(j12));
            map3.put("times", 0L);
            mAvgTime.put(str, map3);
            map2 = map3;
        }
        map2.put(LAST_TIME, Long.valueOf(System.currentTimeMillis()));
    }

    private static File createFile(String str, boolean z12) throws IOException {
        File file = !TextUtils.isEmpty(str) ? new File(str) : null;
        if (file != null && !file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (IOException e12) {
                if (!z12) {
                    throw e12;
                }
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
            }
        }
        return file;
    }

    public static void d(String str, Object... objArr) {
        getMsg(objArr);
    }

    public static void fd(String str, String str2, Object... objArr) {
        toFile(str, str2, objArr);
    }

    private static String getMsg(Object... objArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (objArr != null) {
            for (Object obj : objArr) {
                stringBuffer.append(obj);
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }

    public static void timeEnd(String str, Object... objArr) {
        System.currentTimeMillis();
        getMsg(objArr);
    }

    public static void timeStart(String str, Object... objArr) {
        time = System.currentTimeMillis();
        getMsg(objArr);
    }

    private static void toFile(String str, String str2, Object... objArr) {
        File fileCreateFile;
        try {
            fileCreateFile = createFile(str, true);
        } catch (IOException e12) {
            e12.printStackTrace();
            fileCreateFile = null;
        }
        if (fileCreateFile != null) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileCreateFile, true));
                bufferedWriter.append((CharSequence) (str2 + "  " + getMsg(objArr)));
                bufferedWriter.newLine();
                bufferedWriter.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    public static void toast(Context context, Object... objArr) {
        Toast.makeText(context, getMsg(new Object[0]), 0).show();
    }
}
