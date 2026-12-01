package com.alibaba.analytics.core.config;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends g {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<UTDBConfigEntity> list;
            k kVar = k.this;
            kVar.f();
            synchronized (kVar) {
                list = kVar.f11012c;
            }
            kVar.a(list);
        }
    }

    @Override // com.alibaba.analytics.core.config.g
    public final void g() {
        try {
            ph.o oVarB = ph.o.b();
            a aVar = new a();
            oVarB.getClass();
            ph.o.d(aVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
