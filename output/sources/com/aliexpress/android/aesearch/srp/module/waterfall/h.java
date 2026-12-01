package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements UniversalSafetyFilterCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Boolean, kotlin.l> f20032a;

    /* JADX WARN: Multi-variable type inference failed */
    public h(l<? super Boolean, kotlin.l> lVar) {
        this.f20032a = lVar;
    }

    @Override // com.aliexpress.module.settings.service.UniversalSafetyFilterCallback
    public final void onError(@NotNull String errorCode, @NotNull String errorMsg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644727864")) {
            iSurgeon.surgeon$dispatch("644727864", new Object[]{this, errorCode, errorMsg});
        } else {
            kotlin.jvm.internal.i.f(errorCode, "errorCode");
            kotlin.jvm.internal.i.f(errorMsg, "errorMsg");
        }
    }

    @Override // com.aliexpress.module.settings.service.SafetyFilterForEuCallback
    public final void onFinish(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859689463")) {
            iSurgeon.surgeon$dispatch("-1859689463", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20032a.invoke(Boolean.valueOf(z12));
        }
    }
}
