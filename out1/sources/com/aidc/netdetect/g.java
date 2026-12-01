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
    public String f6340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f6344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f6345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f6346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f6347h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Long f6349j;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final g clone() {
        try {
            g gVar = (g) super.clone();
            gVar.f6344e = JSON.parseObject(this.f6344e.toJSONString());
            gVar.f6345f = JSON.parseObject(this.f6345f.toJSONString());
            gVar.f6347h = new HashMap();
            gVar.f6346g = null;
            gVar.f6349j = this.f6349j;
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
            HashMap map = this.f6346g;
            if (map == null || !map.containsKey(strValueOf)) {
                d(jSONArray, strValueOf);
            }
            if (!this.f6346g.containsKey(strValueOf) || this.f6346g.get(strValueOf) == null || ((List) this.f6346g.get(strValueOf)).isEmpty()) {
                d(jSONArray, strValueOf);
                this.f6347h.remove(strValueOf);
                return b(jSONArray);
            }
            String str = (String) ((List) this.f6346g.get(strValueOf)).remove(0);
            Set hashSet = this.f6347h.containsKey(strValueOf) ? (Set) this.f6347h.get(strValueOf) : null;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f6347h.put(strValueOf, hashSet);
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
            Set hashSet = this.f6347h.containsKey(strValueOf) ? (Set) this.f6347h.get(strValueOf) : null;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f6347h.put(strValueOf, hashSet);
            }
            if (!hashSet.contains(strValueOf)) {
                hashSet.add(str);
                HashMap map = this.f6346g;
                if (map != null && map.containsKey(strValueOf) && (list = (List) this.f6346g.get(strValueOf)) != null && list.contains(str)) {
                    list.remove(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void d(JSONArray jSONArray, String str) {
        fh.b.c("NetDetectContext", "startNewRound 原ipList：" + jSONArray);
        if (this.f6346g == null) {
            this.f6346g = new HashMap();
        }
        ArrayList arrayList = new ArrayList();
        this.f6346g.put(str, arrayList);
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            try {
                arrayList.add(jSONArray.getString(i10));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        Collections.shuffle(arrayList);
        fh.b.c("NetDetectContext", "startNewRound 打乱顺序后的ipList：" + arrayList);
    }
}
