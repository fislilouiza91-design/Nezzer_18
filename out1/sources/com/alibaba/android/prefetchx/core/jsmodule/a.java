package com.alibaba.android.prefetchx.core.jsmodule;

import android.os.SystemClock;
import com.alibaba.android.prefetchx.core.jsmodule.d.c;
import java.util.HashMap;
import java.util.List;
import uh.f;
import vh.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f9193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f9195d;

    public a(d dVar, String str, HashMap map, int i10) {
        this.f9195d = dVar;
        this.f9192a = str;
        this.f9193b = map;
        this.f9194c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        e eVar = f.a().f16523b;
        HashMap map = this.f9193b;
        String str = this.f9192a;
        eVar.d(str, this.f9195d.new c((List) map.get(str)));
        uh.a.b.a("[", Integer.valueOf(this.f9194c), "] start send download request. used ", Long.valueOf(SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis), " ms this thread. length: ", str.length() + ", url : " + str);
    }
}
