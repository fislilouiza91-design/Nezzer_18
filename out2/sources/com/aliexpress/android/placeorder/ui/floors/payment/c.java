package com.aliexpress.android.placeorder.ui.floors.payment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$1;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SubmitOrderUseCase$fillCardExecute$1 a;
    public final /* synthetic */ SubmitOrderUseCase$fillCardExecute$2 b;

    public c(SubmitOrderUseCase$fillCardExecute$1 submitOrderUseCase$fillCardExecute$1, SubmitOrderUseCase$fillCardExecute$2 submitOrderUseCase$fillCardExecute$2) {
        this.a = submitOrderUseCase$fillCardExecute$1;
        this.b = submitOrderUseCase$fillCardExecute$2;
    }

    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385574183")) {
            iSurgeon.surgeon$dispatch("1385574183", new Object[]{this, str});
            return;
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        invoke(str, InitSecurityBridge.BLANK_STRING);
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793386950")) {
            iSurgeon.surgeon$dispatch("-1793386950", new Object[]{this, str});
        } else {
            i.f(str, INoCaptchaComponent.errorCode);
            invoke(str);
        }
    }

    public final void c(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952270129")) {
            iSurgeon.surgeon$dispatch("952270129", new Object[]{this, str, str2});
            return;
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        invoke(str, str2);
    }
}
