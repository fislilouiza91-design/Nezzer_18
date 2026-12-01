package cr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f50383a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static l.b f50384b;

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703284152")) {
            iSurgeon.surgeon$dispatch("1703284152", new Object[]{this, str});
            return;
        }
        l.b bVar = f50384b;
        if (bVar != null) {
            bVar.g(str);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611376623")) {
            iSurgeon.surgeon$dispatch("-611376623", new Object[]{this});
            return;
        }
        l.b bVar = f50384b;
        if (bVar != null) {
            bVar.d();
        }
        f50384b = null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136076189")) {
            iSurgeon.surgeon$dispatch("2136076189", new Object[]{this});
        } else {
            f50384b = new l.b().f("streamingSsrReq");
        }
    }
}
