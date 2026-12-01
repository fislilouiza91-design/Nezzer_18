package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class AbstractEventHandler implements rh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile HashMap f9021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile HashMap f9022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.twitter.sdk.android.core.g f9023c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rh.h f9028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public rh.f f9029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile m f9030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f9031k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Map<String, Object> f9033m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f9024d = new HashMap(64);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Cache<String, k> f9032l = new Cache<>(16);

    public static class Cache<K, V> extends LinkedHashMap<K, V> {
        private int maxSize;

        public Cache(int i10) {
            super(4, 0.75f, true);
            this.maxSize = Math.max(i10, 4);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.maxSize;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public AbstractEventHandler(Context context, rh.h hVar, Object... objArr) {
        String str;
        new WeakReference(context);
        this.f9028h = hVar;
        if (objArr == null || objArr.length <= 0) {
            str = null;
        } else {
            Object obj = objArr[0];
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
        }
        this.f9025e = str;
    }

    @Override // rh.e
    public final void c(Object[] objArr) {
        this.f9031k = objArr;
    }

    @Override // rh.e
    public final void d(rh.f fVar) {
        this.f9029i = fVar;
    }

    @Override // rh.e
    public final void f(String str) {
        this.f9026f = str;
    }

    @Override // rh.e
    public void g(@NonNull String str, @Nullable Map map, @Nullable m mVar, @NonNull List list, @Nullable com.twitter.sdk.android.core.g gVar) {
        Map<String, Object> mapG;
        o();
        if (this.f9021a == null) {
            this.f9021a = new HashMap();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map2 = (Map) it.next();
            String strD = v.d(AHECanIUseDataParser.AHE_ELEMENT_TYPE, map2);
            String strD2 = v.d("instanceId", map2);
            String strD3 = v.d("property", map2);
            m mVarC = v.c("expression", map2);
            Object obj = map2.get("config");
            if (obj == null || !(obj instanceof Map)) {
                mapG = null;
            } else {
                try {
                    mapG = v.g(new JSONObject((Map) obj));
                } catch (Exception unused) {
                    mapG = null;
                }
            }
            if (TextUtils.isEmpty(strD) || TextUtils.isEmpty(strD3) || mVarC == null) {
                Objects.toString(mVarC);
            } else {
                l lVar = new l();
                lVar.f9087a = strD;
                lVar.f9088b = strD2;
                lVar.f9089c = mVarC;
                lVar.f9090d = strD3;
                lVar.f9091e = str;
                if (mapG == null) {
                    lVar.f9092f = Collections.EMPTY_MAP;
                } else {
                    lVar.f9092f = mapG;
                }
                List list2 = (List) this.f9021a.get(strD);
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList(4);
                    this.f9021a.put(strD, arrayList);
                    arrayList.add(lVar);
                } else if (!list2.contains(lVar)) {
                    list2.add(lVar);
                }
            }
        }
        this.f9023c = gVar;
        this.f9030j = mVar;
        if (!this.f9024d.isEmpty()) {
            this.f9024d.clear();
        }
        LinkedHashMap<String, n> linkedHashMap = rh.b.f15672b.f15673a;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            return;
        }
        this.f9024d.putAll(linkedHashMap);
    }

    @Override // rh.e
    public final void j(String str) {
        this.f9027g = str;
    }

    @Override // rh.e
    public final void k(@Nullable HashMap map) {
        this.f9022b = map;
    }

    @Override // rh.e
    public final void m(Map<String, Object> map) {
        if (map.isEmpty()) {
            this.f9033m = Collections.EMPTY_MAP;
        } else {
            this.f9033m = map;
        }
    }

    public final void o() {
        if (this.f9021a != null) {
            this.f9021a.clear();
            this.f9021a = null;
        }
        this.f9030j = null;
    }

    @Override // rh.e
    @CallSuper
    public void onDestroy() {
        this.f9032l.clear();
        rh.d.f15679c.f15680a.removeCallbacksAndMessages(null);
    }

    public final void p(@NonNull String str, @Nullable Map map, @NonNull Map map2) throws JSONException, IllegalArgumentException {
        k kVarA;
        boolean zBooleanValue;
        if (this.f9022b != null && !this.f9022b.isEmpty()) {
            for (Map.Entry entry : this.f9022b.entrySet()) {
                String str2 = (String) entry.getKey();
                m mVar = (m) entry.getValue();
                if (!TextUtils.isEmpty(str2) && mVar != null && m.a(mVar) && (kVarA = k.a(mVar)) != null) {
                    try {
                        zBooleanValue = ((Boolean) k.c(kVarA.f9086a, map2)).booleanValue();
                    } catch (Exception unused) {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        s(str2, map2);
                    }
                }
            }
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        if (rh.g.f15682a) {
            String.format(Locale.getDefault(), "consume expression with %d tasks. event type is %s", Integer.valueOf(map.size()), str);
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (l lVar : (List) it.next()) {
                if (str.equals(lVar.f9091e)) {
                    linkedList.clear();
                    Object[] objArr = this.f9031k;
                    if (objArr != null && objArr.length > 0) {
                        Collections.addAll(linkedList, objArr);
                    }
                    String str3 = TextUtils.isEmpty(lVar.f9088b) ? this.f9025e : lVar.f9088b;
                    if (!TextUtils.isEmpty(str3)) {
                        linkedList.add(str3);
                    }
                    m mVar2 = lVar.f9089c;
                    if (m.a(mVar2)) {
                        k kVarA2 = this.f9032l.get(mVar2.f9094b);
                        if (kVarA2 == null) {
                            kVarA2 = k.a(mVar2);
                            if (kVarA2 != null) {
                                if (!TextUtils.isEmpty(mVar2.f9094b)) {
                                    this.f9032l.put(mVar2.f9094b, kVarA2);
                                }
                            }
                        }
                        Object objC = k.c(kVarA2.f9086a, map2);
                        if (objC != null && (!(objC instanceof Double) || !Double.isNaN(((Double) objC).doubleValue()))) {
                            if (!(objC instanceof Float) || !Float.isNaN(((Float) objC).floatValue())) {
                                View viewA = this.f9028h.f15684b.a(lVar.f9087a, linkedList.toArray());
                                rh.d dVar = rh.d.f15679c;
                                String str4 = lVar.f9090d;
                                rh.h.a aVar = this.f9028h.f15683a;
                                Map<String, Object> map3 = lVar.f9092f;
                                Object[] objArr2 = {lVar.f9087a, str3};
                                if (!dVar.f15681b.isEmpty()) {
                                    dVar.f15680a.post(new rh.i(new rh.c(dVar, viewA, str4, objC, aVar, map3, objArr2)));
                                }
                                if (viewA != null) {
                                    rh.h hVar = this.f9028h;
                                    hVar.f15685c.a(viewA, lVar.f9090d, objC, hVar.f15683a, lVar.f9092f);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean q(m mVar, @NonNull Map<String, Object> map) {
        boolean zBooleanValue = false;
        if (m.a(mVar)) {
            k kVarA = k.a(mVar);
            if (kVarA == null) {
                return false;
            }
            try {
                zBooleanValue = ((Boolean) k.c(kVarA.f9086a, map)).booleanValue();
            } catch (Exception unused) {
            }
        }
        if (zBooleanValue) {
            o();
            try {
                r(map);
            } catch (Exception unused2) {
            }
        }
        return zBooleanValue;
    }

    public abstract void r(@NonNull Map<String, Object> map);

    public abstract void s(String str, @NonNull Map<String, Object> map);
}
