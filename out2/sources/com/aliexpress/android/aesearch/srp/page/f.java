package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import z10.l;
import z10.m;
import z10.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements l.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ g a;

    public f(g gVar) {
        this.a = gVar;
    }

    @Override // z10.l.a
    public final void a(@NotNull m mVar, @NotNull n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947694631")) {
            iSurgeon.surgeon$dispatch("-1947694631", new Object[]{this, mVar, nVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "request");
        kotlin.jvm.internal.i.f(nVar, "result");
        if (nVar instanceof n.b) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("SearchRepo", ": ", "afterRequest: success, traceId=", sb);
                sbA.append(((n.b) nVar).c());
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
                return;
            }
            return;
        }
        if ((nVar instanceof n.a) && ky.b.a.b()) {
            ky.b.a("SearchRepo");
            n.a aVar = (n.a) nVar;
            aVar.a().a();
            aVar.a().c();
        }
    }

    @NotNull
    public final m b(@NotNull m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091875902")) {
            return (m) iSurgeon.surgeon$dispatch("-2091875902", new Object[]{this, mVar});
        }
        kotlin.jvm.internal.i.f(mVar, "request");
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("SearchRepo", ": ", "beforeRequest: appId=", sb);
            sbA.append(mVar.c());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        z10.j.a.e(this.a.c, mVar.c(), mVar.d());
        return mVar;
    }
}
