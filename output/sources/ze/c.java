package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f75318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75319b;

    public c(File file, long j12) {
        this.f75318a = file;
        this.f75319b = j12;
    }

    public final File a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1951890887") ? (File) iSurgeon.surgeon$dispatch("-1951890887", new Object[]{this}) : this.f75318a;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089052628") ? ((Long) iSurgeon.surgeon$dispatch("2089052628", new Object[]{this})).longValue() : this.f75319b;
    }
}
