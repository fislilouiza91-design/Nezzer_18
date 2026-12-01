package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f17447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17448b;

    public c(File file, long j10) {
        this.f17447a = file;
        this.f17448b = j10;
    }

    public final File a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1951890887") ? (File) iSurgeon.surgeon$dispatch("-1951890887", new Object[]{this}) : this.f17447a;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089052628") ? ((Long) iSurgeon.surgeon$dispatch("2089052628", new Object[]{this})).longValue() : this.f17448b;
    }
}
