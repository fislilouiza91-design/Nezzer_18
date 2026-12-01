package com.alibaba.global.verifysdk.card;

import android.content.Context;
import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.myae.anc.holder.ANCAddonManager;
import java.io.Serializable;
import yl.s0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements mk.a.InterfaceC0164a, ym.b, dm.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12547a;

    public EventStatus U(xm.a aVar) {
        return ANCAddonManager.a((ANCAddonManager) this.f12547a, aVar);
    }

    public void a(Context context, Serializable serializable, Object obj) {
        ((yl.k) this.f12547a).g(context, (SMSCodeVerificationParam) serializable, (s0) obj);
    }

    @Override // mk.a.InterfaceC0164a
    public void c(TextView textView) {
        i.Z2((i) this.f12547a, textView);
    }
}
