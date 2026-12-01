package com.airbnb.lottie;

import com.alibaba.analytics.AnalyticsMgr;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8625b;

    public /* synthetic */ o(Object obj, int i12) {
        this.f8624a = i12;
        this.f8625b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8624a) {
            case 0:
                if (((p) this.f8625b).f8630d == null) {
                    return;
                }
                n<T> nVar = ((p) this.f8625b).f8630d;
                V v12 = nVar.f8622a;
                if (v12 == 0) {
                    p.a((p) this.f8625b, nVar.f8623b);
                    return;
                }
                p pVar = (p) this.f8625b;
                synchronized (pVar) {
                    Iterator it = new ArrayList(pVar.f8627a).iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).onResult(v12);
                    }
                }
                return;
            default:
                try {
                    AnalyticsMgr.f10959b.setAppVersion((String) this.f8625b);
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
