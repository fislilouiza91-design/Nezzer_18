package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.fastjson.JSON;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements f.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static l f8917e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f8918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f8919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f8920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f8921d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f8922a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<String> f8923b = null;
    }

    public static l c() {
        if (f8917e == null) {
            l lVar = new l();
            lVar.f8918a = new HashMap();
            lVar.f8919b = new ArrayList();
            lVar.f8920c = new ArrayList();
            lVar.f8921d = new HashMap();
            f8917e = lVar;
        }
        return f8917e;
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        try {
            e(str2);
        } catch (Exception unused) {
        }
    }

    public final synchronized List<String> b(String str) {
        if ("65501".equalsIgnoreCase(str) || "65502".equalsIgnoreCase(str) || "65503".equalsIgnoreCase(str)) {
            return null;
        }
        try {
            if (this.f8919b.contains(str)) {
                return (List) this.f8921d.get(str);
            }
            return (List) this.f8921d.get("other");
        } catch (Exception unused) {
            return null;
        }
    }

    public final void d() {
        a aVar;
        List<String> list;
        List<String> list2;
        HashMap map = this.f8918a;
        if (map == null || map.size() < 1) {
            ph.e.f("UTGlobalPropConfigListener", "mBlackGlobalPropItemMap is null");
            return;
        }
        Iterator it = this.f8919b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            HashMap map2 = this.f8921d;
            if (!zHasNext) {
                map2.put("other", this.f8920c);
                ph.e.f("UTGlobalPropConfigListener", "mBlackGlobalPropItemMap", map2);
                return;
            }
            String str = (String) it.next();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                String str2 = (String) ((Map.Entry) it2.next()).getKey();
                if (ph.m.e(str2)) {
                    return;
                }
                for (LogField logField : LogField.values()) {
                    if (logField.toString().equalsIgnoreCase(str2)) {
                        return;
                    }
                }
                try {
                    if (map.containsKey(str2) && (aVar = (a) map.get(str2)) != null && (((list = aVar.f8922a) != null && (list.contains("*") || aVar.f8922a.contains(str))) || ((list2 = aVar.f8923b) != null && !list2.contains("*") && !aVar.f8923b.contains(str)))) {
                        arrayList.add(str2);
                    }
                } catch (Exception unused) {
                }
            }
            map2.put(str, arrayList);
        }
    }

    public final synchronized void e(String str) {
        boolean z10;
        try {
            ph.e.f("UTGlobalPropConfigListener", "parseConfig", str);
            this.f8918a.clear();
            this.f8920c.clear();
            this.f8921d.clear();
            this.f8919b.clear();
            if (!TextUtils.isEmpty(str)) {
                try {
                    for (Map.Entry entry : ((HashMap) JSON.parseObject(str, Map.class)).entrySet()) {
                        String str2 = (String) entry.getKey();
                        if (!ph.m.e(str2)) {
                            LogField[] logFieldArrValues = LogField.values();
                            int length = logFieldArrValues.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    z10 = false;
                                    break;
                                } else {
                                    if (logFieldArrValues[i10].toString().equalsIgnoreCase(str2)) {
                                        z10 = true;
                                        break;
                                    }
                                    i10++;
                                }
                            }
                            if (!z10) {
                                Map map = (Map) entry.getValue();
                                if (map != null) {
                                    a aVar = new a();
                                    try {
                                        List<String> list = (List) map.get("eidin");
                                        aVar.f8923b = list;
                                        if (list != null) {
                                            for (String str3 : list) {
                                                if (!"*".equalsIgnoreCase(str3) && !this.f8919b.contains(str3)) {
                                                    this.f8919b.add(str3);
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        aVar.f8923b = null;
                                    }
                                    try {
                                        List<String> list2 = (List) map.get("eidnin");
                                        aVar.f8922a = list2;
                                        if (list2 != null) {
                                            for (String str4 : list2) {
                                                if (!"*".equalsIgnoreCase(str4) && !this.f8919b.contains(str4)) {
                                                    this.f8919b.add(str4);
                                                }
                                            }
                                        }
                                    } catch (Exception unused2) {
                                        aVar.f8922a = null;
                                    }
                                    List<String> list3 = aVar.f8923b;
                                    if (list3 == null || list3.size() <= 0) {
                                        List<String> list4 = aVar.f8922a;
                                        if (list4 != null && list4.size() > 0 && aVar.f8922a.contains("*")) {
                                            this.f8920c.add(str2);
                                        }
                                    } else if (!aVar.f8923b.contains("*")) {
                                        this.f8920c.add(str2);
                                    }
                                    if (aVar.f8923b != null || aVar.f8922a != null) {
                                        this.f8918a.put(str2, aVar);
                                        ph.e.f("UTGlobalPropConfigListener", "key", str2, "globalPropItem.eidin", aVar.f8923b, "globalPropItem.eidnin", aVar.f8922a);
                                    }
                                }
                            }
                        }
                        return;
                    }
                } catch (Exception e10) {
                    ph.e.h("UTGlobalPropConfigListener", e10, new Object[0]);
                }
            }
            d();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
