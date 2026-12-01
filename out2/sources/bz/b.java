package bz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // bz.c
    public final void a(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873365101")) {
            iSurgeon.surgeon$dispatch("1873365101", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        iVar.a(-100, null, InitSecurityBridge.BLANK_STRING, "RcmdTabPageDataSource not implemented yet");
    }

    @Override // bz.c
    public final void b(@NotNull hz.a aVar, @NotNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745414815")) {
            iSurgeon.surgeon$dispatch("1745414815", new Object[]{this, aVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "request");
        kotlin.jvm.internal.i.f(iVar, "callback");
        iVar.a(-100, null, InitSecurityBridge.BLANK_STRING, "RcmdTabPageDataSource not implemented yet");
    }
}
