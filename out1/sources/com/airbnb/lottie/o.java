package com.airbnb.lottie;

import com.alibaba.analytics.AnalyticsMgr;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6521b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f6520a = i10;
        this.f6521b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6520a) {
            case 0:
                if (((p) this.f6521b).f6526d == null) {
                    return;
                }
                n<T> nVar = ((p) this.f6521b).f6526d;
                V v10 = nVar.f6518a;
                if (v10 == 0) {
                    p.a((p) this.f6521b, nVar.f6519b);
                    return;
                }
                p pVar = (p) this.f6521b;
                synchronized (pVar) {
                    Iterator it = new ArrayList(pVar.f6523a).iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).onResult(v10);
                    }
                }
                return;
            default:
                try {
                    AnalyticsMgr.f8852b.setAppVersion((String) this.f6521b);
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
