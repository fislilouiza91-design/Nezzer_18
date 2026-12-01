package com.alibaba.sky.auth.snsuser.ui;

import android.content.Context;
import com.alibaba.snsauth.user.bean.AuthErrorInfo;
import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements hm.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SnsLoginActivity a;

    public e(SnsLoginActivity snsLoginActivity) {
        this.a = snsLoginActivity;
    }

    @Override // hm.a
    public final void a(AuthErrorInfo authErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202662146")) {
            iSurgeon.surgeon$dispatch("202662146", new Object[]{this, authErrorInfo});
            return;
        }
        SnsLoginActivity snsLoginActivity = this.a;
        snsLoginActivity.f.i(authErrorInfo);
        snsLoginActivity.f.c(authErrorInfo);
        SnsLoginActivity.access$900(snsLoginActivity, authErrorInfo);
    }

    @Override // hm.a
    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436495063")) {
            iSurgeon.surgeon$dispatch("-436495063", new Object[]{this, str});
            return;
        }
        SnsLoginActivity snsLoginActivity = this.a;
        snsLoginActivity.f.h(str);
        snsLoginActivity.k();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.Context, com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity] */
    @Override // hm.a
    public final void c(SnsAuthInfo snsAuthInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211433872")) {
            iSurgeon.surgeon$dispatch("1211433872", new Object[]{this, snsAuthInfo});
            return;
        }
        ?? r0 = this.a;
        r0.showLoadingProgressDialog();
        String strC = ne.a.c((Context) r0);
        r0.f.j(snsAuthInfo);
        r0.f.k(snsAuthInfo);
        r0.f.d(snsAuthInfo);
        r0.i = snsAuthInfo;
        SnsLoginActivity.access$100(r0, snsAuthInfo, strC);
        if (SnsLoginActivity.access$800(r0, snsAuthInfo)) {
            return;
        }
        r0.f.l(snsAuthInfo);
    }
}
