package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends com.aliexpress.android.aesearch.common.ahe.handler.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull i iVar) {
        super(7, null);
        kotlin.jvm.internal.i.f(iVar, "dispatcher");
        this.x = iVar;
    }

    public final void T(@Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667380858")) {
            iSurgeon.surgeon$dispatch("-667380858", new Object[]{this, str, jSONObject});
        } else {
            this.x.a(jSONObject, str);
        }
    }
}
