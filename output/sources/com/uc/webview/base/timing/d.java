package com.uc.webview.base.timing;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements ITimingTracer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f49273a = new ConcurrentHashMap();

    public d() {
        mark(StartupTimingKeys.START);
    }

    public static Object a(int i12) {
        return a.f49269a.f49273a.get(Integer.valueOf(i12));
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void mark(int i12) {
        ConcurrentHashMap concurrentHashMap = this.f49273a;
        if (concurrentHashMap == null || concurrentHashMap.containsKey(Integer.valueOf(i12))) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = this.f49273a;
        Integer numValueOf = Integer.valueOf(i12);
        c cVar = new c();
        synchronized (cVar) {
            if (cVar.f49271a == null) {
                cVar.f49271a = new b();
            }
        }
        concurrentHashMap2.put(numValueOf, cVar);
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void markBegin(int i12) {
        mark(i12);
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void markEnd(int i12) {
        c cVar;
        ConcurrentHashMap concurrentHashMap = this.f49273a;
        if (concurrentHashMap == null || (cVar = (c) concurrentHashMap.get(Integer.valueOf(i12))) == null) {
            return;
        }
        synchronized (cVar) {
            if (cVar.f49272b == null) {
                cVar.f49272b = new b();
            }
        }
    }

    public static void a(long j12, int i12) {
        a.f49269a.mark(i12, String.valueOf(j12));
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void mark(int i12, String str) {
        ConcurrentHashMap concurrentHashMap = this.f49273a;
        if (concurrentHashMap == null || str == null || concurrentHashMap.containsKey(Integer.valueOf(i12))) {
            return;
        }
        this.f49273a.put(Integer.valueOf(i12), str);
    }
}
