package com.alibaba.appmonitor.pool;

import com.alibaba.fastjson.JSONArray;
import ii.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ReuseJSONArray extends JSONArray implements Reusable {
    private static final long serialVersionUID = -4243576223670082606L;

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        for (Object obj : this) {
            if (obj instanceof Reusable) {
                a.f14043b.b((Reusable) obj);
            }
        }
        super.clear();
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
    }
}
