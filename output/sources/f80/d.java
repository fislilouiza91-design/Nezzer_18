package f80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f52728a = new d();

    public final boolean a(boolean z12, boolean z13, boolean z14, boolean z15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771201883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1771201883", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14), Boolean.valueOf(z15)})).booleanValue();
        }
        return (!z12 || z13 || (z14 && z15)) ? false : true;
    }
}
