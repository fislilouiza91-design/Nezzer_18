package d01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends eg0.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f50683a;

    public d(boolean z12) {
        super("softInputChanged");
        this.f50683a = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-916897478") ? ((Boolean) iSurgeon.surgeon$dispatch("-916897478", new Object[]{this})).booleanValue() : this.f50683a;
    }
}
