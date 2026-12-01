package com.lazada.msg.ui.util;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    @Nullable
    public final AHETemplateItem a(@NotNull x0 x0Var, @NotNull String str, @Nullable com.lazada.msg.ui.component.messageflow.message.ahe.h hVar, @Nullable com.lazada.msg.ui.component.messageflow.message.ahe.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510885490")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-1510885490", new Object[]{this, x0Var, str, Boolean.TRUE, hVar, iVar});
        }
        kotlin.jvm.internal.i.f(x0Var, "engine");
        kotlin.jvm.internal.i.f(str, "type");
        ISurgeon iSurgeon2 = $surgeonFlag;
        return com.lazada.msg.ui.component.messageflow.message.ahe.k.c(x0Var, InstrumentAPI.support(iSurgeon2, "-1736856651") ? (String) iSurgeon2.surgeon$dispatch("-1736856651", new Object[]{this, str}) : "imba_ahe_v2_".concat(str), hVar, iVar);
    }
}
