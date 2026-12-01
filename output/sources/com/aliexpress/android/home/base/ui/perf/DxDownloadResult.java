package com.aliexpress.android.home.base.ui.perf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/home/base/ui/perf/DxDownloadResult;", "Ljava/io/Serializable;", "()V", "consumeTime", "", "getConsumeTime", "()J", "setConsumeTime", "(J)V", "isSuc", "", "()Z", "setSuc", "(Z)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DxDownloadResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long consumeTime;
    private boolean isSuc;

    @NotNull
    private String name = "";

    public final long getConsumeTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "69795301") ? ((Long) iSurgeon.surgeon$dispatch("69795301", new Object[]{this})).longValue() : this.consumeTime;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1209315995") ? (String) iSurgeon.surgeon$dispatch("1209315995", new Object[]{this}) : this.name;
    }

    public final boolean isSuc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-70119565") ? ((Boolean) iSurgeon.surgeon$dispatch("-70119565", new Object[]{this})).booleanValue() : this.isSuc;
    }

    public final void setConsumeTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211248537")) {
            iSurgeon.surgeon$dispatch("-1211248537", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.consumeTime = j12;
        }
    }

    public final void setName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458666589")) {
            iSurgeon.surgeon$dispatch("-1458666589", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.name = str;
        }
    }

    public final void setSuc(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041594575")) {
            iSurgeon.surgeon$dispatch("1041594575", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isSuc = z12;
        }
    }
}
