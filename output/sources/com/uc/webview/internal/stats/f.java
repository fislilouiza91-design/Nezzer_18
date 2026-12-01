package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.analysis.v3.Constants;
import com.taobao.metrickit.model.IDomainStorage;
import com.uc.webview.base.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f49832a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f49833b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f49834c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f49835d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f49836e = null;

    public f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            for (String str2 : str.split("\\`")) {
                String[] strArrSplit = str2.trim().split(IDomainStorage.UNESCAPED_SEPARATOR);
                if (strArrSplit != null && strArrSplit.length == 2) {
                    this.f49832a.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final long a(int i12) {
        if (this.f49835d.containsKey(Integer.valueOf(i12))) {
            return ((Long) this.f49835d.get(Integer.valueOf(i12))).longValue();
        }
        return 0L;
    }

    public final long b(int i12) {
        if (this.f49834c.containsKey(Integer.valueOf(i12))) {
            return ((Long) this.f49834c.get(Integer.valueOf(i12))).longValue();
        }
        return 0L;
    }

    public final String c(int i12) {
        return (String) this.f49833b.get(Integer.valueOf(i12));
    }

    public final String toString() {
        HashMap map;
        try {
            StringBuilder sb2 = new StringBuilder();
            g gVarA = a();
            if (gVarA != null) {
                synchronized (gVarA) {
                    try {
                        if (gVarA.f49837y1 == null) {
                            gVarA.f49837y1 = gVarA.g();
                        }
                        map = gVarA.f49837y1;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                map = null;
            }
            a(sb2, map);
            a(sb2, this.f49832a);
            return sb2.toString();
        } catch (Throwable th3) {
            Log.w("u4perf", "toString failed", th3);
            return null;
        }
    }

    public final synchronized g a() {
        try {
            if (this.f49836e == null && !this.f49833b.isEmpty() && !this.f49834c.isEmpty() && !this.f49835d.isEmpty()) {
                this.f49836e = new g(this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f49836e;
    }

    public static void a(Object obj, Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (obj instanceof JSONObject) {
                try {
                    ((JSONObject) obj).put(str, str2);
                } catch (Throwable unused) {
                }
            } else if (obj instanceof StringBuilder) {
                com.lazada.msg.ui.component.translationpanel.i.b((StringBuilder) obj, FixedSizeBlockingDeque.SEPERATOR_1, str, Constants.Symbol.COLON, str2);
            }
        }
    }
}
