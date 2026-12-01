package com.twitter.sdk.android.core.models;

import com.alibaba.analytics.core.model.Log;
import com.taobao.dp.client.IInitResultListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements IInitResultListener {
    public static gr0.a.a a;

    public synchronized int a() {
        return fh.c.E.r.d(Log.class);
    }

    public synchronized void b(ArrayList arrayList) {
        fh.c.E.r.k(arrayList);
    }

    public void onInitFinished(String str, int i) {
        h.a.b = true;
    }
}
