package com.alibaba.global.payment.ui.viewmodel;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.b, hk.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f11846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final PaymentInstallmentFieldData f11847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$installmentList");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11845c = iDMComponent;
        this.f11846d = "planId";
        try {
            obj = Result.constructor-impl((PaymentInstallmentFieldData) JSON.parseObject(iDMComponent.getFields().toString(), PaymentInstallmentFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11847e = (PaymentInstallmentFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11848f = new C0250e0<>();
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2041678259") ? (String) iSurgeon.surgeon$dispatch("2041678259", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @Nullable
    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723281637")) {
            return (String) iSurgeon.surgeon$dispatch("723281637", new Object[]{this});
        }
        PaymentInstallmentFieldData paymentInstallmentFieldData = this.f11847e;
        if (paymentInstallmentFieldData != null) {
            return paymentInstallmentFieldData.selectedId;
        }
        return null;
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730330798")) {
            iSurgeon.surgeon$dispatch("-730330798", new Object[]{this, pVar});
        } else {
            String strO = O();
            pVar.invoke(Boolean.valueOf(strO != null && (kotlin.text.w.E(strO) ^ true)), (Object) null);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328633896")) {
            iSurgeon.surgeon$dispatch("-328633896", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11845c;
        iDMComponent.record();
        String strO = O();
        String str2 = this.f11846d;
        if (strO != null && (!kotlin.text.w.E(strO))) {
            iDMComponent.writeFields(str2, O());
        }
        Map<String, Object> mapZ = Z();
        if (mapZ != null) {
            mapZ.put(str2, O());
        }
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("showEdit", bool);
        PaymentInstallmentFieldData paymentInstallmentFieldData = this.f11847e;
        if (paymentInstallmentFieldData != null && (str = paymentInstallmentFieldData.commitKey) != null) {
            str2 = str;
        }
        pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{pair, new Pair("collectParams", com.alibaba.global.payment.cards.d.a(str2, O()))}));
    }

    @Nullable
    public final PaymentInstallmentFieldData X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1792588176") ? (PaymentInstallmentFieldData) iSurgeon.surgeon$dispatch("-1792588176", new Object[]{this}) : this.f11847e;
    }

    public final void Y0(@NotNull PaymentInstallmentFieldData.Installment installment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158067862")) {
            iSurgeon.surgeon$dispatch("158067862", new Object[]{this, installment});
            return;
        }
        IDMComponent iDMComponent = this.f11845c;
        iDMComponent.record();
        iDMComponent.writeFields(this.f11846d, installment.planId);
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "1513564021") ? (C0250e0) iSurgeon2.surgeon$dispatch("1513564021", new Object[]{this}) : this.f11848f).j(new com.alibaba.arch.lifecycle.b<>(this));
        com.alibaba.global.payment.sdk.util.q.c(installment.ut, null, null);
        V0("click", null);
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        String str;
        com.alibaba.global.payment.sdk.model.d dVarA;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550617354")) {
            return (Map) iSurgeon.surgeon$dispatch("-550617354", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (mapB = bVarN0.b()) == null || (str = mapB.get("methodCode")) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.model.b bVarN1 = N0();
        if (bVarN1 == null || (dVarA = bVarN1.a()) == null) {
            return null;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getData().getKey());
        return dVarA.b(sbA.toString());
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.b
    public final LiveData f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1513564021") ? (C0250e0) iSurgeon.surgeon$dispatch("1513564021", new Object[]{this}) : this.f11848f;
    }

    @Override // hk.i
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62739327")) {
            iSurgeon.surgeon$dispatch("-62739327", new Object[]{this});
        }
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371728089")) {
            iSurgeon.surgeon$dispatch("-371728089", new Object[]{this});
        }
    }
}
