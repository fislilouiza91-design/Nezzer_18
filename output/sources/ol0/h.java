package ol0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f64898a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f64899b;

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437153981")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1437153981", new Object[]{this, aVar})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f64899b <= 500) {
            return;
        }
        aVar.invoke();
        f64899b = jCurrentTimeMillis;
    }
}
