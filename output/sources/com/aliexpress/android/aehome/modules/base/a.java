package com.aliexpress.android.aehome.modules.base;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract void a(@NotNull JSONObject jSONObject);

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161109794")) {
            iSurgeon.surgeon$dispatch("-1161109794", new Object[]{this, jSONObject});
        } else {
            a(jSONObject);
        }
    }
}
