package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.util.RsaUtil;
import com.alibaba.global.payment.ui.pojo.VerifyPasswordFieldData;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.nio.charset.Charset;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 extends hk.o implements com.alibaba.global.payment.sdk.viewmodel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f11841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f11842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f11843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final VerifyPasswordFieldData f11844j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$verifyPassword");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11839e = iDMComponent;
        this.f11840f = new C0250e0<>();
        this.f11841g = "PAY";
        this.f11842h = "CANCEL";
        this.f11843i = "action";
        try {
            obj = Result.constructor-impl((VerifyPasswordFieldData) JSON.parseObject(iDMComponent.getFields().toString(), VerifyPasswordFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11844j = (VerifyPasswordFieldData) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // hk.c
    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71606161")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("71606161", new Object[]{this})).booleanValue();
        }
        e1();
        return true;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    @NotNull
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1251348114") ? (C0250e0) iSurgeon.surgeon$dispatch("-1251348114", new Object[]{this}) : this.f11840f;
    }

    @Nullable
    public final VerifyPasswordFieldData d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837135287") ? (VerifyPasswordFieldData) iSurgeon.surgeon$dispatch("-1837135287", new Object[]{this}) : this.f11844j;
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648517208")) {
            iSurgeon.surgeon$dispatch("-1648517208", new Object[]{this});
            return;
        }
        IDMComponent iDMComponent = this.f11839e;
        iDMComponent.record();
        iDMComponent.writeFields(this.f11843i, this.f11842h);
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }

    public final void f1(@Nullable String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119303886")) {
            iSurgeon.surgeon$dispatch("-2119303886", new Object[]{this, str});
            return;
        }
        VerifyPasswordFieldData verifyPasswordFieldData = this.f11844j;
        com.alibaba.global.payment.sdk.util.q.c(verifyPasswordFieldData != null ? verifyPasswordFieldData.ut : null, null, null);
        if (verifyPasswordFieldData == null) {
            return;
        }
        IDMComponent iDMComponent = this.f11839e;
        iDMComponent.record();
        String str2 = verifyPasswordFieldData.rsaPublicKey;
        String str3 = verifyPasswordFieldData.salt;
        String strB = CodeInputView.EMPTY_TEXT;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        String strConcat = str3.concat(str);
        try {
            Charset charsetForName = Charset.forName("utf-8");
            kotlin.jvm.internal.i.e(charsetForName, "forName(charsetName)");
            byte[] bytes = strConcat.getBytes(charsetForName);
            kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrA = RsaUtil.a(bytes, str2);
            if (bArrA != null) {
                strB = com.alibaba.global.payment.sdk.util.i.b(bArrA);
            }
        } catch (Exception unused) {
        }
        iDMComponent.writeFields(VerifyEntryActivity.SCENE_PWD, strB);
        iDMComponent.writeFields(this.f11843i, this.f11841g);
        f().j(new com.alibaba.arch.lifecycle.b<>(this));
    }
}
