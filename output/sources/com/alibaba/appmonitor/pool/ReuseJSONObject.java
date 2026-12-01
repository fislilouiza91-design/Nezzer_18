package com.alibaba.appmonitor.pool;

import com.alibaba.fastjson.JSONObject;
import ii.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ReuseJSONObject extends JSONObject implements Reusable {
    private static final long serialVersionUID = 1465414806753619992L;

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        for (Object obj : values()) {
            if (obj instanceof Reusable) {
                a.f55986b.b((Reusable) obj);
            }
        }
        super.clear();
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
    }
}
