package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import androidx.fragment.app.h0;
import com.alibaba.analytics.core.model.LogField;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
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
    public static f f11003e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f11004a = h0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<a>> f11005b = h0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f11006c = {"utap_system"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f11007d = new HashMap();

    public interface a {
        void a(String str, String str2);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11008a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f11009b = new ArrayList();

        public static b b(String str) {
            try {
                b bVar = new b();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("all_d")) {
                    bVar.f11008a = jSONObject.optInt("all_d", -1);
                }
                if (jSONObject.has(UTDataCollectorNodeColumn.ARG1)) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray(UTDataCollectorNodeColumn.ARG1);
                    if (jSONArray != null) {
                        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                            arrayList.add(jSONArray.getString(i12));
                        }
                    }
                    bVar.f11009b = arrayList;
                }
                return bVar;
            } catch (Exception e12) {
                e12.printStackTrace();
                return null;
            }
        }

        public final boolean a(String str) {
            if (!TextUtils.isEmpty(str) && this.f11009b != null) {
                for (int i12 = 0; i12 < this.f11009b.size(); i12++) {
                    String str2 = (String) this.f11009b.get(i12);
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
            hh.a aVar = fh.c.E.f52827r;
            if (aVar != null) {
                List<? extends hh.b> listG = aVar.g(SystemConfig.class, null, null, -1);
                if (listG.size() > 0) {
                    Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(new HashMap(listG.size()));
                    for (int i12 = 0; i12 < listG.size(); i12++) {
                        mapSynchronizedMap.put(((SystemConfig) listG.get(i12)).key, ((SystemConfig) listG.get(i12)).value);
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
            if (f11003e == null) {
                f11003e = new f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11003e;
    }

    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return this.f11006c;
    }

    @Override // com.alibaba.analytics.core.config.m
    public final void b(String str, HashMap map) {
        if ("utap_system".equalsIgnoreCase(str)) {
            j(map);
            fh.c cVar = fh.c.E;
            cVar.f52827r.b(SystemConfig.class);
            hh.a aVar = cVar.f52827r;
            Map<String, String> map2 = this.f11004a;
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

    public final boolean c(int i12, HashMap map) {
        b bVar = (b) this.f11007d.get(String.valueOf(i12));
        if (bVar == null) {
            return false;
        }
        LogField logField = LogField.ARG1;
        String str = map.containsKey(logField.toString()) ? (String) map.get(logField.toString()) : null;
        int i13 = bVar.f11008a;
        if (i13 == 0) {
            return bVar.a(str);
        }
        if (1 == i13) {
            return !bVar.a(str);
        }
        return false;
    }

    public final synchronized boolean d(HashMap map) {
        int i12;
        HashMap map2 = this.f11007d;
        if (map2 != null && map2.size() >= 1) {
            LogField logField = LogField.EVENTID;
            if (map.containsKey(logField.toString())) {
                try {
                    i12 = Integer.parseInt((String) map.get(logField.toString()));
                } catch (Exception e12) {
                    e12.printStackTrace();
                    i12 = -1;
                }
            } else {
                i12 = -1;
            }
            if (this.f11007d.containsKey(String.valueOf(i12))) {
                return c(i12, map);
            }
            int i13 = i12 - (i12 % 10);
            if (this.f11007d.containsKey(String.valueOf(i13))) {
                return c(i13, map);
            }
            int i14 = i13 - (i13 % 100);
            if (this.f11007d.containsKey(String.valueOf(i14))) {
                return c(i14, map);
            }
            int i15 = i14 - (i14 % 1000);
            if (this.f11007d.containsKey(String.valueOf(i15))) {
                return c(i15, map);
            }
            if (!this.f11007d.containsKey(String.valueOf(-1))) {
                return false;
            }
            return c(-1, map);
        }
        return false;
    }

    public final void e(String str, String str2) {
        List<a> list = this.f11005b.get(str);
        if (list != null) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                list.get(i12).a(str, str2);
            }
        }
        j.b(str, str2);
    }

    public final String f(String str) {
        return this.f11004a.get(str);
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
        synchronized (this.f11005b) {
            try {
                List<a> arrayList = this.f11005b.get(str) == null ? new ArrayList<>() : this.f11005b.get(str);
                arrayList.add(aVar);
                this.f11005b.put(str, arrayList);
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
                        map2 = this.f11007d;
                        if (map2 != null) {
                            map2.clear();
                        }
                    } else if (this.f11004a.get("delay") == null || !map.get("delay").equals(this.f11004a.get("delay"))) {
                        HashMap map3 = this.f11007d;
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
                                            this.f11007d.put(next, bVarB);
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                map2 = this.f11007d;
                if (map2 != null) {
                    map2.clear();
                }
            }
        }
        HashMap map4 = new HashMap(this.f11004a.size());
        map4.putAll(this.f11004a);
        this.f11004a.clear();
        this.f11004a.putAll(map);
        for (String str : this.f11004a.keySet()) {
            if ((this.f11004a.get(str) == null && map4.get(str) != null) || (this.f11004a.get(str) != null && !this.f11004a.get(str).equalsIgnoreCase((String) map4.get(str)))) {
                e(str, this.f11004a.get(str));
            }
            map4.remove(str);
        }
        for (String str2 : map4.keySet()) {
            e(str2, this.f11004a.get(str2));
        }
    }
}
