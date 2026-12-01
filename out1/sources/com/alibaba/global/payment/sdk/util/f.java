package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.global.payment.sdk.pojo.AghBodyOutputModel;
import com.alibaba.global.payment.sdk.pojo.AghPaymentMethodDetail;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements ek.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tj.i f11164a;

    public f(tj.i iVar) {
        this.f11164a = iVar;
    }

    @Override // ek.b
    public final void a(ek.a<String> aVar) {
        AghBodyOutputModel aghBodyOutputModel;
        AghBodyOutputModel.Result result;
        AghPaymentMethodDetail aghPaymentMethodDetail;
        AghPaymentMethodDetail.Card card;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781129614")) {
            iSurgeon.surgeon$dispatch("1781129614", new Object[]{this, aVar});
            return;
        }
        String str = aVar.get();
        tj.i iVar = this.f11164a;
        if (str == null || !(aVar.get() instanceof String)) {
            ph.e.i("AlipayRequestUtils", "exchangeAghCardToken onFutureDone future.get is null or not string, exception");
            iVar.a("exchangeAghCardToken onFutureDone future.get is null or not string, exception");
            return;
        }
        String str2 = aVar.get();
        try {
            aghBodyOutputModel = (AghBodyOutputModel) m.a(AghBodyOutputModel.class, str2);
        } catch (Exception e10) {
            ph.e.i("AlipayRequestUtils", ah1.d.a(e10, jc.a.a("exchangeAghCardToken json2pojo exception:", e10)));
            iVar.a("exchangeAghCardToken json2pojo exception");
            aghBodyOutputModel = null;
        }
        if (aghBodyOutputModel != null && (result = aghBodyOutputModel.result) != null && result.isSuccess() && (aghPaymentMethodDetail = aghBodyOutputModel.paymentMethodDetail) != null && (card = aghPaymentMethodDetail.card) != null && !TextUtils.isEmpty(card.cardToken)) {
            iVar.b(aghBodyOutputModel.paymentMethodDetail.card.cardToken);
            return;
        }
        ph.e.i("AlipayRequestUtils", android.taobao.windvane.embed.a.c("exchangeAghCardToken logic failed resultStr:", str2));
        iVar.a("exchangeAghCardToken logic failed resultStr:" + str2);
    }

    @Override // ek.b
    public final void b(ek.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863904721")) {
            iSurgeon.surgeon$dispatch("863904721", new Object[]{this, aVar});
        }
    }
}
