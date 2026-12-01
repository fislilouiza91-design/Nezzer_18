package dq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b extends wp0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f51494a;

    @Override // wp0.a
    public final void N0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729187128")) {
            iSurgeon.surgeon$dispatch("-729187128", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f51494a = z12;
        }
    }

    public final boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1176297374") ? ((Boolean) iSurgeon.surgeon$dispatch("1176297374", new Object[]{this})).booleanValue() : this.f51494a;
    }

    public final void P0(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371996509")) {
            iSurgeon.surgeon$dispatch("-371996509", new Object[]{this, Integer.valueOf(i12)});
        }
    }
}
