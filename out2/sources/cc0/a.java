package cc0;

import android.view.View;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHENativeLoopViewLayout;
import e5.h;
import e5.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends e5.f<AHENativeLoopViewLayout, c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final h b(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1654002907") ? (h) iSurgeon.surgeon$dispatch("-1654002907", new Object[]{this, cVar}) : new b(cVar);
    }

    public final k c(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809054554") ? (k) iSurgeon.surgeon$dispatch("-1809054554", new Object[]{this, cVar}) : new e5.e(cVar);
    }

    public final h5.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1781294513") ? (c) iSurgeon.surgeon$dispatch("1781294513", new Object[]{this}) : new c();
    }

    public final View e(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461522505")) {
            return (AHENativeLoopViewLayout) iSurgeon.surgeon$dispatch("461522505", new Object[]{this, cVar});
        }
        AHENativeFrameLayout aHENativeLoopViewLayout = new AHENativeLoopViewLayout(cVar.a());
        aHENativeLoopViewLayout.setV2(true);
        return aHENativeLoopViewLayout;
    }

    public final void f(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949047518")) {
            iSurgeon.surgeon$dispatch("-1949047518", new Object[]{this, cVar, cVar2});
        } else {
            cVar.b().d(cVar2);
        }
    }

    public final void g(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248167892")) {
            iSurgeon.surgeon$dispatch("248167892", new Object[]{this, cVar, cVar2});
        } else {
            cVar.b().e(cVar2);
        }
    }

    public final void h(e5.c cVar, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289018025")) {
            iSurgeon.surgeon$dispatch("-1289018025", new Object[]{this, cVar, aVar});
        } else {
            cVar.b().f((c) aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(e5.c cVar, View view, h5.a aVar, h5.a aVar2) {
        AHENativeLoopViewLayout aHENativeLoopViewLayout = (AHENativeLoopViewLayout) view;
        c cVar2 = (c) aVar;
        c cVar3 = (c) aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195594414")) {
            iSurgeon.surgeon$dispatch("195594414", new Object[]{this, cVar, aHENativeLoopViewLayout, cVar2, cVar3});
        } else {
            cVar.b().h(cVar3);
        }
    }
}
