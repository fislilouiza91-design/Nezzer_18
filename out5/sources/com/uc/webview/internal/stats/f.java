package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.taobao.metrickit.model.IDomainStorage;
import com.uc.webview.base.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public g e = null;

    public f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            for (String str2 : str.split("\\`")) {
                String[] strArrSplit = str2.trim().split(IDomainStorage.UNESCAPED_SEPARATOR);
                if (strArrSplit != null && strArrSplit.length == 2) {
                    this.a.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final long a(int i) {
        if (this.d.containsKey(Integer.valueOf(i))) {
            return ((Long) this.d.get(Integer.valueOf(i))).longValue();
        }
        return 0L;
    }

    public final long b(int i) {
        if (this.c.containsKey(Integer.valueOf(i))) {
            return ((Long) this.c.get(Integer.valueOf(i))).longValue();
        }
        return 0L;
    }

    public final String c(int i) {
        return (String) this.b.get(Integer.valueOf(i));
    }

    public final String toString() {
        HashMap map;
        try {
            StringBuilder sb = new StringBuilder();
            g gVarA = a();
            if (gVarA != null) {
                synchronized (gVarA) {
                    try {
                        if (gVarA.y1 == null) {
                            gVarA.y1 = gVarA.g();
                        }
                        map = gVarA.y1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                map = null;
            }
            a(sb, map);
            a(sb, this.a);
            return sb.toString();
        } catch (Throwable th2) {
            Log.w("u4perf", "toString failed", th2);
            return null;
        }
    }

    public final synchronized g a() {
        try {
            if (this.e == null && !this.b.isEmpty() && !this.c.isEmpty() && !this.d.isEmpty()) {
                this.e = new g(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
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
                com.lazada.msg.ui.component.translationpanel.i.b((StringBuilder) obj, ";", str, ":", str2);
            }
        }
    }
}
