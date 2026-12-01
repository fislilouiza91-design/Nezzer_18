package wu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements ou.f.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ou.f a;

    public e(ou.f fVar) {
        this.a = fVar;
    }

    @Override // ou.f.b
    public final void a(int i, @NotNull ou.f.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483344825")) {
            iSurgeon.surgeon$dispatch("1483344825", new Object[]{this, Integer.valueOf(i), aVar});
        } else {
            this.a.c();
        }
    }
}
