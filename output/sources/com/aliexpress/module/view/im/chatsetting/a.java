package com.aliexpress.module.view.im.chatsetting;

import b61.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import j41.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f38887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f38888b;

    public a(e eVar, boolean z12) {
        this.f38888b = eVar;
        this.f38887a = z12;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13941665")) {
            iSurgeon.surgeon$dispatch("-13941665", new Object[]{this, businessResult});
            return;
        }
        boolean z12 = this.f38887a;
        e eVar = this.f38888b;
        if (businessResult != null) {
            try {
                if ((businessResult.getData() instanceof ImNotificationPushStatusSetEntity) && businessResult.isSuccessful()) {
                    eVar.f56936a.setChecked(!Boolean.parseBoolean(((ImNotificationPushStatusSetEntity) businessResult.getData()).sessionData.isPush));
                } else {
                    eVar.f56936a.setChecked(z12);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                eVar.f56936a.setChecked(z12);
            }
        } else {
            eVar.f56936a.setChecked(z12);
        }
        eVar.f56936a.setTag(Boolean.TRUE);
    }
}
