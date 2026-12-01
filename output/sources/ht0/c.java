package ht0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f55287a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f55288b = Log.isLoggable("MyAELogEnable", 2);

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562107153") ? ((Boolean) iSurgeon.surgeon$dispatch("-562107153", new Object[]{this})).booleanValue() : f55288b;
    }
}
