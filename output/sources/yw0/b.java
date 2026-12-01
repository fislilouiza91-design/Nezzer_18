package yw0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f74954a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f74955b;

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718818556")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1718818556", new Object[]{this, aVar})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f74955b <= 500) {
            return;
        }
        aVar.invoke();
        f74955b = jCurrentTimeMillis;
    }
}
