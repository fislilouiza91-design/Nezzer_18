package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import androidx.fragment.app.h0;
import com.alibaba.analytics.core.model.LogField;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f8896e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f8897a = h0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<a>> f8898b = h0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f8899c = {"utap_system"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f8900d = new HashMap();

    public interface a {
        void a(String str, String str2);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8901a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f8902b = new ArrayList();

        public static b b(String str) {
            try {
                b bVar = new b();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("all_d")) {
                    bVar.f8901a = jSONObject.optInt("all_d", -1);
                }
                if (jSONObject.has("arg1")) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray("arg1");
                    if (jSONArray != null) {
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            arrayList.add(jSONArray.getString(i10));
                        }
                    }
                    bVar.f8902b = arrayList;
                }
                return bVar;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public final boolean a(String str) {
            if (!TextUtils.isEmpty(str) && this.f8902b != null) {
                for (int i10 = 0; i10 < this.f8902b.size(); i10++) {
                    String str2 = (String) this.f8902b.get(i10);
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2.length() > 2 && str2.startsWith("%") && str2.endsWith("%")) {
                            if (str.contains(str2.substring(1, str2.length() - 1))) {
                                return true;
                            }
                        } else if (str.equals(str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    public f() {
        try {
            hh.a aVar = fh.c.E.f13375r;
            if (aVar != null) {
                List<? extends hh.b> listG = aVar.g(SystemConfig.class, null, null, -1);
                if (listG.size() > 0) {
                    Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(new HashMap(listG.size()));
                    for (int i10 = 0; i10 < listG.size(); i10++) {
                        mapSynchronizedMap.put(((SystemConfig) listG.get(i10)).key, ((SystemConfig) listG.get(i10)).value);
                    }
                    j(mapSynchronizedMap);
                }
            }
        } catch (Throwable th2) {
            ph.e.h(null, th2, new Object[0]);
        }
    }

    public static synchronized f g() {
        try {
            if (f8896e == null) {
                f8896e = new f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f8896e;
    }

    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return this.f8899c;
    }

    @Override // com.alibaba.analytics.core.config.m
    public final void b(String str, HashMap map) {
        if ("utap_system".equalsIgnoreCase(str)) {
            j(map);
            fh.c cVar = fh.c.E;
            cVar.f13375r.b(SystemConfig.class);
            hh.a aVar = cVar.f13375r;
            Map<String, String> map2 = this.f8897a;
            ArrayList arrayList = new ArrayList(map2.size());
            for (String str2 : map2.keySet()) {
                SystemConfig systemConfig = new SystemConfig();
                systemConfig.key = str2;
                systemConfig.value = map2.get(str2);
                arrayList.add(systemConfig);
            }
            aVar.k(arrayList);
        }
    }

    public final boolean c(int i10, HashMap map) {
        b bVar = (b) this.f8900d.get(String.valueOf(i10));
        if (bVar == null) {
            return false;
        }
        LogField logField = LogField.ARG1;
        String str = map.containsKey(logField.toString()) ? (String) map.get(logField.toString()) : null;
        int i11 = bVar.f8901a;
        if (i11 == 0) {
            return bVar.a(str);
        }
        if (1 == i11) {
            return !bVar.a(str);
        }
        return false;
    }

    public final synchronized boolean d(HashMap map) {
        int i10;
        HashMap map2 = this.f8900d;
        if (map2 != null && map2.size() >= 1) {
            LogField logField = LogField.EVENTID;
            if (map.containsKey(logField.toString())) {
                try {
                    i10 = Integer.parseInt((String) map.get(logField.toString()));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    i10 = -1;
                }
            } else {
                i10 = -1;
            }
            if (this.f8900d.containsKey(String.valueOf(i10))) {
                return c(i10, map);
            }
            int i11 = i10 - (i10 % 10);
            if (this.f8900d.containsKey(String.valueOf(i11))) {
                return c(i11, map);
            }
            int i12 = i11 - (i11 % 100);
            if (this.f8900d.containsKey(String.valueOf(i12))) {
                return c(i12, map);
            }
            int i13 = i12 - (i12 % 1000);
            if (this.f8900d.containsKey(String.valueOf(i13))) {
                return c(i13, map);
            }
            if (!this.f8900d.containsKey(String.valueOf(-1))) {
                return false;
            }
            return c(-1, map);
        }
        return false;
    }

    public final void e(String str, String str2) {
        List<a> list = this.f8898b.get(str);
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                list.get(i10).a(str, str2);
            }
        }
        j.b(str, str2);
    }

    public final String f(String str) {
        return this.f8897a.get(str);
    }

    public final int h(String str) {
        String strF = f(str);
        if (TextUtils.isEmpty(strF)) {
            return 0;
        }
        try {
            return Integer.valueOf(strF).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final void i(String str, a aVar) {
        synchronized (this.f8898b) {
            try {
                List<a> arrayList = this.f8898b.get(str) == null ? new ArrayList<>() : this.f8898b.get(str);
                arrayList.add(aVar);
                this.f8898b.put(str, arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:4:0x0003, B:7:0x000c, B:9:0x0016, B:14:0x0030, B:16:0x0034, B:17:0x003f, B:21:0x004c, B:23:0x0052, B:25:0x0062, B:27:0x0068, B:30:0x006f, B:31:0x0073, B:33:0x0077), top: B:57:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[DONT_GENERATE] */
    public final void j(Map<String, String> map) {
        b bVarB;
        HashMap map2;
        synchronized (this) {
            if (map != null) {
                try {
                    if (!map.containsKey("delay")) {
                        map2 = this.f8900d;
                        if (map2 != null) {
                            map2.clear();
                        }
                    } else if (this.f8897a.get("delay") == null || !map.get("delay").equals(this.f8897a.get("delay"))) {
                        HashMap map3 = this.f8900d;
                        if (map3 != null) {
                            map3.clear();
                            try {
                                JSONObject jSONObject = new JSONObject(map.get("delay"));
                                Iterator<String> itKeys = jSONObject.keys();
                                if (itKeys != null) {
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        String string = jSONObject.getString(next);
                                        if (!TextUtils.isEmpty(string) && (bVarB = b.b(string)) != null) {
                                            this.f8900d.put(next, bVarB);
                                        }
                                    }
                                }
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                map2 = this.f8900d;
                if (map2 != null) {
                    map2.clear();
                }
            }
        }
        HashMap map4 = new HashMap(this.f8897a.size());
        map4.putAll(this.f8897a);
        this.f8897a.clear();
        this.f8897a.putAll(map);
        for (String str : this.f8897a.keySet()) {
            if ((this.f8897a.get(str) == null && map4.get(str) != null) || (this.f8897a.get(str) != null && !this.f8897a.get(str).equalsIgnoreCase((String) map4.get(str)))) {
                e(str, this.f8897a.get(str));
            }
            map4.remove(str);
        }
        for (String str2 : map4.keySet()) {
            e(str2, this.f8897a.get(str2));
        }
    }
}
