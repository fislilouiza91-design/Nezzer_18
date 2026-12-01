package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public EmptyCartAHEFloorUseCase$navigator$1 f17217a;

    public final void a(@NotNull Context context, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445001908")) {
            iSurgeon.surgeon$dispatch("-1445001908", new Object[]{this, context, jSONObject});
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("url") : null;
        if (string == null || string.length() == 0) {
            string = jSONObject != null ? jSONObject.getString("actionTarget") : null;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        this.f17217a.mo0invoke(context, string);
    }
}
