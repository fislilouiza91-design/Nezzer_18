package com.aliexpress.android.home.base.ui.perf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/home/base/ui/perf/DxDisplayResult;", "Ljava/io/Serializable;", "()V", "name", InitSecurityBridge.BLANK_STRING, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DxDisplayResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String name = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String value = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-622757641") ? (String) iSurgeon.surgeon$dispatch("-622757641", new Object[]{this}) : this.name;
    }

    @NotNull
    public final String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655287483") ? (String) iSurgeon.surgeon$dispatch("655287483", new Object[]{this}) : this.value;
    }

    public final void setName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876592839")) {
            iSurgeon.surgeon$dispatch("1876592839", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.name = str;
        }
    }

    public final void setValue(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330443035")) {
            iSurgeon.surgeon$dispatch("1330443035", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.value = str;
        }
    }
}
