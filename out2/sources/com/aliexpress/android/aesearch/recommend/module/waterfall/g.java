package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.module.settings.service.UniversalSafetyFilterCallback;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements UniversalSafetyFilterCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ l<Boolean, kotlin.l> a;

    /* JADX WARN: Multi-variable type inference failed */
    public g(l<? super Boolean, kotlin.l> lVar) {
        this.a = lVar;
    }

    public final void onError(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626132994")) {
            iSurgeon.surgeon$dispatch("1626132994", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str, INoCaptchaComponent.errorCode);
            kotlin.jvm.internal.i.f(str2, "errorMsg");
        }
    }

    public final void onFinish(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223099475")) {
            iSurgeon.surgeon$dispatch("1223099475", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.invoke(Boolean.valueOf(z));
        }
    }
}
