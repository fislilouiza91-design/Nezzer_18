package r10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import j00.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__skeleton__";

    @NotNull
    public final b d = new b();

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742912771") ? (String) iSurgeon.surgeon$dispatch("-742912771", new Object[]{this}) : this.c;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-480328727")) {
            iSurgeon.surgeon$dispatch("-480328727", new Object[]{this});
        } else {
            this.d.b();
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257872358")) {
            iSurgeon.surgeon$dispatch("-1257872358", new Object[]{this});
        } else {
            k(this.d.a(), "event_show_skeleton");
        }
    }
}
