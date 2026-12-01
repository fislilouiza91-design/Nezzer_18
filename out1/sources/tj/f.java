package tj;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements xi1.c<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f16189a;

    public f(h hVar) {
        this.f16189a = hVar;
    }

    public final void a(@NonNull xi1.g<Boolean> gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004325597")) {
            iSurgeon.surgeon$dispatch("2004325597", new Object[]{this, gVar});
        } else if (gVar.o()) {
            this.f16189a.c((Boolean) gVar.k());
        }
    }
}
