package sr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final k0.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023175466")) {
            return (k0.a) iSurgeon.surgeon$dispatch("2023175466", new Object[]{this});
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.e(aEApp, "getContext()");
        return new e(aEApp);
    }
}
