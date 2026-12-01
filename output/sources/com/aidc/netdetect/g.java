package com.aidc.netdetect;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f8447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f8448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f8449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f8450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f8451h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Long f8453j;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final g clone() {
        try {
            g gVar = (g) super.clone();
            gVar.f8448e = JSON.parseObject(this.f8448e.toJSONString());
            gVar.f8449f = JSON.parseObject(this.f8449f.toJSONString());
            gVar.f8451h = new HashMap();
            gVar.f8450g = null;
            gVar.f8453j = this.f8453j;
            return gVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final synchronized String b(JSONArray jSONArray) {
        try {
            if (jSONArray.isEmpty()) {
                return null;
            }
            String strValueOf = String.valueOf(jSONArray.hashCode());
            HashMap map = this.f8450g;
            if (map == null || !map.containsKey(strValueOf)) {
                d(jSONArray, strValueOf);
            }
            if (!this.f8450g.containsKey(strValueOf) || this.f8450g.get(strValueOf) == null || ((List) this.f8450g.get(strValueOf)).isEmpty()) {
                d(jSONArray, strValueOf);
                this.f8451h.remove(strValueOf);
                return b(jSONArray);
            }
            String str = (String) ((List) this.f8450g.get(strValueOf)).remove(0);
            Set hashSet = this.f8451h.containsKey(strValueOf) ? (Set) this.f8451h.get(strValueOf) : null;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f8451h.put(strValueOf, hashSet);
            }
            if (hashSet.contains(str)) {
                return b(jSONArray);
            }
            hashSet.add(str);
            return str;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(JSONArray jSONArray, String str) {
        List list;
        try {
            String strValueOf = String.valueOf(jSONArray.hashCode());
            Set hashSet = this.f8451h.containsKey(strValueOf) ? (Set) this.f8451h.get(strValueOf) : null;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f8451h.put(strValueOf, hashSet);
            }
            if (!hashSet.contains(strValueOf)) {
                hashSet.add(str);
                HashMap map = this.f8450g;
                if (map != null && map.containsKey(strValueOf) && (list = (List) this.f8450g.get(strValueOf)) != null && list.contains(str)) {
                    list.remove(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void d(JSONArray jSONArray, String str) {
        fh.b.c("NetDetectContext", "startNewRound 原ipList：" + jSONArray);
        if (this.f8450g == null) {
            this.f8450g = new HashMap();
        }
        ArrayList arrayList = new ArrayList();
        this.f8450g.put(str, arrayList);
        for (int i12 = 0; i12 < jSONArray.size(); i12++) {
            try {
                arrayList.add(jSONArray.getString(i12));
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        Collections.shuffle(arrayList);
        fh.b.c("NetDetectContext", "startNewRound 打乱顺序后的ipList：" + arrayList);
    }
}
