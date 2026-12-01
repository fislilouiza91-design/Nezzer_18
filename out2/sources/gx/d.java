package gx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ e a;
    public final /* synthetic */ h b;

    public d(e eVar, h hVar) {
        this.a = eVar;
        this.b = hVar;
    }

    public static void a(h hVar, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760342358")) {
            iSurgeon.surgeon$dispatch("-760342358", new Object[]{hVar, gVar});
        } else {
            hVar.c(gVar);
        }
    }

    @Override // gx.h
    public final void c(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270272567")) {
            iSurgeon.surgeon$dispatch("-1270272567", new Object[]{this, gVar});
            return;
        }
        e eVar = this.a;
        eVar.b.set(false);
        e.b(eVar).post(new com.aliexpress.component.webview.whitescreen.f(this.b, gVar, 4));
    }
}
