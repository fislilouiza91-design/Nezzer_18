package com.uc.webview.base.timing;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements ITimingTracer {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public d() {
        mark(StartupTimingKeys.START);
    }

    public static Object a(int i) {
        return a.a.a.get(Integer.valueOf(i));
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void mark(int i) {
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap == null || concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = this.a;
        Integer numValueOf = Integer.valueOf(i);
        c cVar = new c();
        synchronized (cVar) {
            if (cVar.a == null) {
                cVar.a = new b();
            }
        }
        concurrentHashMap2.put(numValueOf, cVar);
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void markBegin(int i) {
        mark(i);
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void markEnd(int i) {
        c cVar;
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap == null || (cVar = (c) concurrentHashMap.get(Integer.valueOf(i))) == null) {
            return;
        }
        synchronized (cVar) {
            if (cVar.b == null) {
                cVar.b = new b();
            }
        }
    }

    public static void a(long j, int i) {
        a.a.mark(i, String.valueOf(j));
    }

    @Override // com.uc.webview.base.timing.ITimingTracer
    public final void mark(int i, String str) {
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap == null || str == null || concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.a.put(Integer.valueOf(i), str);
    }
}
