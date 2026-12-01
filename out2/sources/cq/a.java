package cq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a = 52428800;

    @Nullable
    public String b;

    @Nullable
    public String c;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270950438")) {
            return (String) iSurgeon.surgeon$dispatch("-270950438", new Object[]{this});
        }
        String str = this.b;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "315311562") ? ((Long) iSurgeon.surgeon$dispatch("315311562", new Object[]{this})).longValue() : this.a;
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
        return InstrumentAPI.support(iSurgeon, "1712537822") ? (String) iSurgeon.surgeon$dispatch("1712537822", new Object[]{this}) : this.c;
    }

    @NotNull
    public final a e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190556292")) {
            return (a) iSurgeon.surgeon$dispatch("190556292", new Object[]{this, str});
        }
        i.f(str, "cacheDir");
        this.b = str;
        return this;
    }

    @NotNull
    public final a f(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "278788838")) {
            return (a) iSurgeon.surgeon$dispatch("278788838", new Object[]{this, Long.valueOf(j)});
        }
        this.a = j;
        return this;
    }

    @NotNull
    public final a g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223480848")) {
            return (a) iSurgeon.surgeon$dispatch("-1223480848", new Object[]{this, str});
        }
        i.f(str, "tag");
        this.c = str;
        return this;
    }
}
