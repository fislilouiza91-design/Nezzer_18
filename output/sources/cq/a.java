package cq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f50367a = 52428800;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f50368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f50369c;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270950438")) {
            return (String) iSurgeon.surgeon$dispatch("-270950438", new Object[]{this});
        }
        String str = this.f50368b;
        return str == null ? "" : str;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "315311562") ? ((Long) iSurgeon.surgeon$dispatch("315311562", new Object[]{this})).longValue() : this.f50367a;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336941059")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1336941059", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712537822") ? (String) iSurgeon.surgeon$dispatch("1712537822", new Object[]{this}) : this.f50369c;
    }

    @NotNull
    public final a e(@NotNull String cacheDir) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190556292")) {
            return (a) iSurgeon.surgeon$dispatch("190556292", new Object[]{this, cacheDir});
        }
        i.f(cacheDir, "cacheDir");
        this.f50368b = cacheDir;
        return this;
    }

    @NotNull
    public final a f(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278788838")) {
            return (a) iSurgeon.surgeon$dispatch("278788838", new Object[]{this, Long.valueOf(j12)});
        }
        this.f50367a = j12;
        return this;
    }

    @NotNull
    public final a g(@NotNull String tag) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223480848")) {
            return (a) iSurgeon.surgeon$dispatch("-1223480848", new Object[]{this, tag});
        }
        i.f(tag, "tag");
        this.f50369c = tag;
        return this;
    }
}
