package zq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f75641a = new b();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-492773187") ? (String) iSurgeon.surgeon$dispatch("-492773187", new Object[]{this}) : "aspectRatio";
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711175663")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1711175663", new Object[]{this})).floatValue();
        }
        return 2.5f;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676857959") ? (String) iSurgeon.surgeon$dispatch("-676857959", new Object[]{this}) : "cornerRadius";
    }

    public final float d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456652363")) {
            return ((Float) iSurgeon.surgeon$dispatch("-456652363", new Object[]{this})).floatValue();
        }
        return 8.0f;
    }
}
