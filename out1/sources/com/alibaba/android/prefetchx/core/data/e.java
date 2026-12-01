package com.alibaba.android.prefetchx.core.data;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f9185c;

    public e(c cVar, String str, String str2) {
        this.f9185c = cVar;
        this.f9183a = str;
        this.f9184b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HashMap map = new HashMap(2);
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, this.f9183a);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f9185c.a(this.f9184b, JSON.toJSONString((Object) map, true));
    }
}
