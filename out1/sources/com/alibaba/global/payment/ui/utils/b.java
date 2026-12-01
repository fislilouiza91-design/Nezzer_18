package com.alibaba.global.payment.ui.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.floor.viewhoder2.PaymentResultActivateWalletV2ViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f11346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f11347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ko0.b f11349d;

    public final void a(Bundle bundle) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401706782")) {
            iSurgeon.surgeon$dispatch("-1401706782", new Object[]{this, bundle});
            return;
        }
        Context context = this.f11347b;
        String str = this.f11346a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1499643195")) {
            iSurgeon2.surgeon$dispatch("1499643195", new Object[]{this, bundle});
        } else {
            if (context == null || TextUtils.isEmpty(str) || (hVar = yj.a.f17351e) == null) {
                return;
            }
            hVar.a(this.f11347b, this.f11346a, (Integer) null, bundle, (Integer) null);
        }
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018448606")) {
            iSurgeon.surgeon$dispatch("1018448606", new Object[]{this, view});
            return;
        }
        if (this.f11348c) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("bypayss_url_whitelist_interception_4_aepay", true);
            a(bundle);
        } else {
            a(new Bundle());
        }
        ko0.b bVar = this.f11349d;
        if (bVar != null) {
            PaymentResultActivateWalletV2ViewHolder.U(bVar.b, bVar.a, this.f11346a);
        }
    }
}
