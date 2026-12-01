package com.aliexpress.android.aesearch.common.floor.product.usecase;

import ay.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class P4PUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    public P4PUseCase(@NotNull c cVar) {
        this.a = cVar;
    }

    public final void a(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349826782")) {
            iSurgeon.surgeon$dispatch("-1349826782", new Object[]{this, str, str2});
            return;
        }
        i.f(str2, "did");
        if (str == null || str.length() == 0) {
            return;
        }
        this.a.e(str, str2, P4PUseCase$handleP4PClick$1.INSTANCE, P4PUseCase$handleP4PClick$2.INSTANCE);
    }

    public final void b(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548361892")) {
            iSurgeon.surgeon$dispatch("1548361892", new Object[]{this, str, str2});
            return;
        }
        i.f(str2, "did");
        if (str == null || str.length() == 0) {
            return;
        }
        this.a.f(str, str2, P4PUseCase$handleTroiClick$1.INSTANCE, P4PUseCase$handleTroiClick$2.INSTANCE);
    }

    public final void c(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74950381")) {
            iSurgeon.surgeon$dispatch("74950381", new Object[]{this, jSONObject, str, str2});
            return;
        }
        i.f(str2, InitSecurityBridge.ARGS_UTDID);
        String string = jSONObject.getString(INoCaptchaComponent.sessionId);
        if (string != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                return;
            }
            this.a.c(string, str, str2);
        }
    }
}
