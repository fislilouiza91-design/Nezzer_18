package com.aliexpress.android.placeorder.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import d80.h;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements com.aliexpress.module.global.payment.front.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PlaceOrderViewModel a;
    public final /* synthetic */ SubmitOrderUseCase b;
    public final /* synthetic */ String c;
    public final /* synthetic */ h d;
    public final /* synthetic */ PageConfig e;
    public final /* synthetic */ SubmitOrderUseCase.a f;

    public e(PlaceOrderViewModel placeOrderViewModel, SubmitOrderUseCase submitOrderUseCase, String str, h hVar, PageConfig pageConfig, SubmitOrderUseCase.a aVar) {
        this.a = placeOrderViewModel;
        this.b = submitOrderUseCase;
        this.c = str;
        this.d = hVar;
        this.e = pageConfig;
        this.f = aVar;
    }

    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963011385")) {
            iSurgeon.surgeon$dispatch("1963011385", new Object[]{this, str});
        } else {
            this.b.b(this.c, this.a.j0(), this.d, this.e, str, this.f);
        }
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215949748")) {
            iSurgeon.surgeon$dispatch("-1215949748", new Object[]{this, str});
            return;
        }
        i.f(str, INoCaptchaComponent.errorCode);
        l<String, kotlin.l> lVarA = this.f.a();
        if (str.length() == 0) {
            str = "unknown";
        }
        lVarA.invoke("PAY_INVALID:".concat(str));
    }

    public final void c(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677061949")) {
            iSurgeon.surgeon$dispatch("-677061949", new Object[]{this, str, str2});
        } else {
            com.aliexpress.module.global.payment.front.f.a.a(this, str, str2);
        }
    }
}
