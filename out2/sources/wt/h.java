package wt;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();
    public static final boolean b = Log.isLoggable("AncLocalLog", 2);

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551430987")) {
            iSurgeon.surgeon$dispatch("551430987", new Object[]{this, "ActivateRepository", "AESearchDoorSuggest"});
        }
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013010986")) {
            iSurgeon.surgeon$dispatch("2013010986", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, "msg");
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2095759692") ? ((Boolean) iSurgeon.surgeon$dispatch("2095759692", new Object[]{this})).booleanValue() : b;
    }
}
