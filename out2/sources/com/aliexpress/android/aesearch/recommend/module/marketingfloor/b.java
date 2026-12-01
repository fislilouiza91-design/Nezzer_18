package com.aliexpress.android.aesearch.recommend.module.marketingfloor;

import am1.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hz.c;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends ly.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        a2 a2VarA = d.a();
        ax1.b bVar = q0.a;
        f0.a(h.a.a.b(u.a.m0(), a2VarA));
    }

    @Override // ly.a
    public final void d(@NotNull ly.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896338644")) {
            iSurgeon.surgeon$dispatch("896338644", new Object[]{this, bVar});
        }
    }

    @Override // ly.a
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669895343")) {
            iSurgeon.surgeon$dispatch("-1669895343", new Object[]{this});
        }
    }

    public final void j(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497054874")) {
            iSurgeon.surgeon$dispatch("1497054874", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "result");
        if (cVar.d() && ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdMarketingFloor", ": onDataParsed: hasMarketingFloorChoice=true"));
        }
    }
}
