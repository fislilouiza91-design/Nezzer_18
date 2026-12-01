package i5;

import android.view.View;
import com.ahe.android.hybridengine.optimize.view.AHEOptimizeNativeScrollIndicator;
import com.ahe.android.hybridengine.widget.AHEOptimizeWrapperWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends e5.f<AHEOptimizeNativeScrollIndicator, e> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // e5.f
    public final e5.h b(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-660804818") ? (e5.h) iSurgeon.surgeon$dispatch("-660804818", new Object[]{this, cVar}) : new d(cVar);
    }

    @Override // e5.f
    public final e5.k c(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882497597") ? (e5.k) iSurgeon.surgeon$dispatch("1882497597", new Object[]{this, cVar}) : new e5.e(cVar);
    }

    @Override // e5.f
    public final h5.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474872460") ? (e) iSurgeon.surgeon$dispatch("1474872460", new Object[]{this}) : new e();
    }

    @Override // e5.f
    public final View e(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "478110824") ? (AHEOptimizeNativeScrollIndicator) iSurgeon.surgeon$dispatch("478110824", new Object[]{this, cVar}) : new AHEOptimizeNativeScrollIndicator(cVar.a());
    }

    @Override // e5.f
    public final void f(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648631147")) {
            iSurgeon.surgeon$dispatch("648631147", new Object[]{this, cVar, cVar2});
        }
    }

    @Override // e5.f
    public final void g(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972537579")) {
            iSurgeon.surgeon$dispatch("972537579", new Object[]{this, cVar, cVar2});
        }
    }

    @Override // e5.f
    public final boolean j(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100926921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2100926921", new Object[]{this, cVar})).booleanValue();
        }
        ((AHEOptimizeNativeScrollIndicator) cVar.d()).setScrollBarTrackColor(cVar.i().getBackGroundColor());
        return true;
    }

    @Override // e5.f
    public final void l(e5.c cVar, View view, h5.a aVar, h5.a aVar2) {
        AHEOptimizeNativeScrollIndicator aHEOptimizeNativeScrollIndicator = (AHEOptimizeNativeScrollIndicator) view;
        e eVar = (e) aVar;
        e eVar2 = (e) aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320077251")) {
            iSurgeon.surgeon$dispatch("-1320077251", new Object[]{this, cVar, aHEOptimizeNativeScrollIndicator, eVar, eVar2});
            return;
        }
        if (eVar2.j() != eVar.j()) {
            aHEOptimizeNativeScrollIndicator.setIndicatorRatio(eVar2.j());
        }
        AHEOptimizeWrapperWidgetNode aHEOptimizeWrapperWidgetNode = (AHEOptimizeWrapperWidgetNode) cVar.i();
        if (eVar2.i() != eVar.i()) {
            aHEOptimizeNativeScrollIndicator.setScrollBarThumbColor(aHEOptimizeWrapperWidgetNode.tryFetchDarkModeColor("indicatorColor", 2, eVar2.i()));
        }
    }
}
