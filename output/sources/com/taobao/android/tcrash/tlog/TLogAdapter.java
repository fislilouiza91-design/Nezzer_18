package com.taobao.android.tcrash.tlog;

import com.taobao.android.tcrash.log.Logger;
import com.taobao.tao.log.TLog;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TLogAdapter {
    private static String format2String(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                String strMap2Json = obj instanceof Map ? map2Json((Map) obj) : obj.toString();
                sb2.append("->");
                sb2.append(strMap2Json);
            }
        }
        return sb2.toString();
    }

    public static void log(String str, Object... objArr) {
        try {
            TLog.loge("CrashReport", str, format2String(objArr));
        } catch (Throwable th2) {
            Logger.printThrowable(th2);
        }
    }

    private static String map2Json(Map map) {
        return new JSONObject(map).toString();
    }
}
