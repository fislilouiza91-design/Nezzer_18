package s21;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f67855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final f f67856b = new f();

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609897752")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-609897752", new Object[]{this, aVar})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f67855a <= 300) {
            return;
        }
        aVar.invoke();
        f67855a = jCurrentTimeMillis;
    }
}
