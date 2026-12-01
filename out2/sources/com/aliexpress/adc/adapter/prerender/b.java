package com.aliexpress.adc.adapter.prerender;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ir.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ir.e
    @Nullable
    public final as.g a(@NotNull jq.c cVar, @NotNull PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021826092")) {
            return (as.g) iSurgeon.surgeon$dispatch("-2021826092", new Object[]{this, cVar, pageModel});
        }
        kotlin.jvm.internal.i.f(cVar, "controller");
        kotlin.jvm.internal.i.f(pageModel, "model");
        com.aliexpress.adc.ui.impl.c.a.a("getPrerenderWebView");
        as.g gVarD = null;
        try {
            AdcAppInfoBean adcAppInfoBeanE = cVar.e();
            String manifestUrl = adcAppInfoBeanE != null ? adcAppInfoBeanE.getManifestUrl() : null;
            Context context = cVar.getContext();
            if (manifestUrl != null && context != null) {
                gVarD = f.a.d(context, manifestUrl);
            }
            Result.constructor-impl(kotlin.l.a);
            return gVarD;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return gVarD;
        }
    }
}
