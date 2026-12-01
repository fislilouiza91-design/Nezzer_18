package com.taobao.monitor.impl.processor.launcher;

import android.text.TextUtils;
import com.aliexpress.framework.base.a;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PageCalculateThreshold {
    private static Map<String, Float> sData = new ConcurrentHashMap();

    private static void check(String str, float f12) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("pageName must not null");
        }
        if (f12 > 1.0f || f12 < 0.0f) {
            throw new IllegalArgumentException("percent must in [0,1]");
        }
    }

    public static float getPageVisiblePercent(String str, String str2) {
        if (str2 != null) {
            str = a.a(str, BaseParamBuilder.DIVIDER, str2);
        }
        Float f12 = sData.get(str);
        if (f12 == null) {
            return 1.0f;
        }
        return f12.floatValue();
    }

    public static void setPageVisiblePercent(String str, String str2, float f12) {
        check(str, f12);
        if (str2 != null) {
            str = a.a(str, BaseParamBuilder.DIVIDER, str2);
        }
        sData.put(str, Float.valueOf(f12));
    }

    public static float getPageVisiblePercent(String str) {
        return getPageVisiblePercent(str, null);
    }

    public static void setPageVisiblePercent(String str, float f12) {
        setPageVisiblePercent(str, null, f12);
    }
}
