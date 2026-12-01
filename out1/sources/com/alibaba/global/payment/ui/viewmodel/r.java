package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.ui.pojo.PaymentEmptyInstallmentFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r extends hk.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public IDMComponent f11814c;

    @Nullable
    public final PaymentEmptyInstallmentFieldData X0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619974014")) {
            return (PaymentEmptyInstallmentFieldData) iSurgeon.surgeon$dispatch("-1619974014", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl((PaymentEmptyInstallmentFieldData) JSON.parseObject(this.f11814c.getFields().toString(), PaymentEmptyInstallmentFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (PaymentEmptyInstallmentFieldData) obj;
    }
}
