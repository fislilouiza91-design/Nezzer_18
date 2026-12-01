package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.base.Log;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f6678a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f6679b = Log.isLoggable("openPerformanceTest", 2);

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040430642")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1040430642", new Object[]{this})).booleanValue();
        }
        return f6679b;
    }
}
