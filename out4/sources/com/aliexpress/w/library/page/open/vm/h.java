package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletVerifyEmailRepository a;

    public h(@NotNull OpenWalletVerifyEmailRepository openWalletVerifyEmailRepository) {
        this.a = openWalletVerifyEmailRepository;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654810301")) {
            return (T) iSurgeon.surgeon$dispatch("-654810301", new Object[]{this, cls});
        }
        kotlin.jvm.internal.i.f(cls, "modelClass");
        return new OpenPadVerifyEmailModel(this.a);
    }
}
