package com.google.android.gms.cloudmessaging;

import com.google.android.gms.measurement.internal.z6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(m mVar, p pVar) {
        this.b = mVar;
        this.c = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                int i = ((p) this.c).a;
                synchronized (mVar) {
                    p<?> pVar = mVar.e.get(i);
                    if (pVar != null) {
                        mVar.e.remove(i);
                        pVar.c(new zzq(3, "Timed out waiting for response", null));
                        mVar.c();
                    }
                    break;
                }
                return;
            default:
                ((z6) this.c).x((Boolean) this.b, true);
                return;
        }
    }

    public l(z6 z6Var, Boolean bool) {
        this.c = z6Var;
        this.b = bool;
    }
}
