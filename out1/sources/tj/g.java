package tj;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements xi1.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f16190a;

    public g(h hVar) {
        this.f16190a = hVar;
    }

    public final void onFailure(@NonNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971191822")) {
            iSurgeon.surgeon$dispatch("-971191822", new Object[]{this, exc});
        } else {
            this.f16190a.b(exc);
        }
    }
}
