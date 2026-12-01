package com.alibaba.global.payment.googlepay;

import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import com.alibaba.global.payment.ui.utils.PaymentUtils;
import com.alibaba.global.payment.ui.viewmodel.p0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wallet.PaymentData;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import ph.e;
import tj.c;
import tj.j;
import tj.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExchangeTokenInfoV2 f11008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f11009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f11010d;

    public a(k kVar, ExchangeTokenInfoV2 exchangeTokenInfoV2, p0 p0Var, j jVar) {
        this.f11007a = kVar;
        this.f11008b = exchangeTokenInfoV2;
        this.f11009c = p0Var;
        this.f11010d = jVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852372427")) {
            iSurgeon.surgeon$dispatch("852372427", new Object[]{this});
            return;
        }
        k kVar = this.f11007a;
        if (kVar != null) {
            kVar.b();
        }
        this.f11009c.a();
        e.i(this.f11010d.f16196c, "googlePayHelper onCancelListener");
    }

    public final void b(@Nullable Exception exc) {
        Status status;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1530087923")) {
            iSurgeon.surgeon$dispatch("1530087923", new Object[]{this, exc});
            return;
        }
        k kVar = this.f11007a;
        if (kVar != null) {
            String strA = null;
            GooglePayHelper.GooglePayException googlePayException = exc instanceof GooglePayHelper.GooglePayException ? (GooglePayHelper.GooglePayException) exc : null;
            int statusCode = -1;
            if (googlePayException != null && (status = googlePayException.getStatus()) != null) {
                statusCode = status.getStatusCode();
                strA = b.a(statusCode);
            }
            kVar.c(statusCode, strA);
        }
        this.f11009c.b();
    }

    public final void c(Object obj) {
        PaymentData paymentData = (PaymentData) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675522142")) {
            iSurgeon.surgeon$dispatch("-675522142", new Object[]{this, paymentData});
            return;
        }
        i.f(paymentData, "t");
        k kVar = this.f11007a;
        if (kVar != null) {
            kVar.d();
        }
        PaymentUtils.a(c.a(paymentData), this.f11008b, new tj.i(kVar, this.f11009c));
    }
}
