package com.alibaba.sky.auth.snsuser.ui;

import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RegisterCheckRules a;
    public final /* synthetic */ SnsLoginActivity.a b;

    public d(SnsLoginActivity.a aVar, RegisterCheckRules registerCheckRules) {
        this.b = aVar;
        this.a = registerCheckRules;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896776789")) {
            iSurgeon.surgeon$dispatch("-896776789", new Object[]{this});
        } else {
            SnsLoginActivity.access$500(SnsLoginActivity.this, this.a);
        }
    }
}
