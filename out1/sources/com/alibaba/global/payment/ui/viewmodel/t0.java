package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.ui.pojo.VerifyOtpFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t0 extends hk.o implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f11831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f11832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f11833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f11834i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final VerifyOtpFieldData f11836k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final List<RegexItemData> f11837l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        Object obj2;
        super(iDMComponent, "native$verifyOtp");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11830e = iDMComponent;
        this.f11831f = "PAY";
        this.f11832g = "CANCEL";
        this.f11833h = "TRIGGER";
        this.f11834i = "action";
        this.f11835j = new C0250e0<>();
        try {
            obj = Result.constructor-impl((VerifyOtpFieldData) JSON.parseObject(iDMComponent.getFields().toString(), VerifyOtpFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11836k = (VerifyOtpFieldData) (Result.isFailure-impl(obj) ? null : obj);
        try {
            obj2 = Result.constructor-impl(com.alibaba.global.payment.sdk.util.t.d(this.f11830e, "otpTxtInput"));
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(kotlin.g.a(th3));
        }
        this.f11837l = (List) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    @Override // hk.c
    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979193279")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1979193279", new Object[]{this})).booleanValue();
        }
        f1();
        return true;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    @NotNull
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267688732") ? (C0250e0) iSurgeon.surgeon$dispatch("1267688732", new Object[]{this}) : this.f11835j;
    }

    @Nullable
    public final List<RegexItemData> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1263437527") ? (List) iSurgeon.surgeon$dispatch("1263437527", new Object[]{this}) : this.f11837l;
    }

    @Nullable
    public final VerifyOtpFieldData e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1791572095") ? (VerifyOtpFieldData) iSurgeon.surgeon$dispatch("-1791572095", new Object[]{this}) : this.f11836k;
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129267898")) {
            iSurgeon.surgeon$dispatch("1129267898", new Object[]{this});
            return;
        }
        IDMComponent iDMComponent = this.f11830e;
        iDMComponent.record();
        iDMComponent.writeFields(this.f11834i, this.f11832g);
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void g1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103217376")) {
            iSurgeon.surgeon$dispatch("2103217376", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "code");
        VerifyOtpFieldData verifyOtpFieldData = this.f11836k;
        com.alibaba.global.payment.sdk.util.q.c(verifyOtpFieldData != null ? verifyOtpFieldData.ut : null, null, null);
        IDMComponent iDMComponent = this.f11830e;
        iDMComponent.record();
        iDMComponent.writeFields("otpTxtInput", str);
        iDMComponent.writeFields(this.f11834i, this.f11831f);
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1649969620")) {
            iSurgeon.surgeon$dispatch("-1649969620", new Object[]{this});
            return;
        }
        IDMComponent iDMComponent = this.f11830e;
        iDMComponent.record();
        iDMComponent.writeFields(this.f11834i, this.f11833h);
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }
}
