package iv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.ErrorLevel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements jv.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jv.a
    public final void a(@NotNull cv.b bVar, @NotNull ErrorLevel errorLevel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736501892")) {
            iSurgeon.surgeon$dispatch("-736501892", new Object[]{this, bVar, errorLevel});
        } else {
            i.f(errorLevel, "errorLevel");
        }
    }
}
