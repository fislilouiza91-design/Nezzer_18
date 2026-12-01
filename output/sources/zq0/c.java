package zq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f75642a = new c();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89845487")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("89845487", new Object[]{this})).booleanValue();
        }
        l.a("homeABTest", kotlin.jvm.internal.i.l(true, "performance isStartGifLaterForLowDevice = "), new Object[0]);
        return true;
    }
}
