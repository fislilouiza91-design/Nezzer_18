package bz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    public h(@NotNull c cVar) {
        this.a = cVar;
    }

    public final void a(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691243703")) {
            iSurgeon.surgeon$dispatch("-691243703", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        this.a.b(aVar, iVar);
    }

    public final void b(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699088765")) {
            iSurgeon.surgeon$dispatch("-699088765", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        this.a.a(aVar, iVar);
    }
}
