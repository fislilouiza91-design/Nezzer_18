package com.aliexpress.module.windvane.plugin.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/windvane/plugin/pojo/SimpleResult;", "", "()V", "success", "", "getSuccess", "()Ljava/lang/String;", "setSuccess", "(Ljava/lang/String;)V", "module-windvane_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SimpleResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String success;

    @Nullable
    public final String getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "948382456") ? (String) iSurgeon.surgeon$dispatch("948382456", new Object[]{this}) : this.success;
    }

    public final void setSuccess(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013798782")) {
            iSurgeon.surgeon$dispatch("2013798782", new Object[]{this, str});
        } else {
            this.success = str;
        }
    }
}
