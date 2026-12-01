package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.g;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Iterator;
import kh.e;
import oh.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class UploadLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8977a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f8978b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NetworkStatus f8979c = NetworkStatus.ALL;

    public enum NetworkStatus {
        ALL,
        WIFI,
        TWO_GENERATION,
        THRID_GENERATION,
        FOUR_GENERATION,
        NONE
    }

    public static NetworkStatus a() {
        String strE = e.e();
        if ("2G".equalsIgnoreCase(strE)) {
            return NetworkStatus.TWO_GENERATION;
        }
        if ("3G".equalsIgnoreCase(strE)) {
            return NetworkStatus.THRID_GENERATION;
        }
        if ("4G".equalsIgnoreCase(strE)) {
            return NetworkStatus.FOUR_GENERATION;
        }
        return "Wi-Fi".equalsIgnoreCase(strE) ? NetworkStatus.WIFI : NetworkStatus.NONE;
    }

    public static void b(String str) {
        JSONObject jSONObject;
        Iterator<String> itKeys;
        String str2;
        if (TextUtils.isEmpty(str)) {
            ph.e.m(null, "Config Is Empty");
            return;
        }
        try {
            g gVar = fh.c.E.f13376s;
            if (gVar == null || (jSONObject = new JSONObject(str).getJSONObject("config")) == null) {
                return;
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            if (itKeys2 == null || !itKeys2.hasNext()) {
                ph.e.j(null, "No Config Update");
                return;
            }
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                if (!TextUtils.isEmpty(next)) {
                    HashMap map = new HashMap();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next2 = itKeys.next();
                            if (jSONObject2.get(next2) == null) {
                                str2 = null;
                            } else {
                                str2 = jSONObject2.get(next2) + CodeInputView.EMPTY_TEXT;
                            }
                            map.put(next2, str2);
                        }
                    }
                    ph.e.f("Config Update", "namespace", next, "configs", map);
                    gVar.i(next, map);
                }
            }
        } catch (Throwable th2) {
            ph.e.h(CodeInputView.EMPTY_TEXT, th2, new Object[0]);
        }
    }
}
