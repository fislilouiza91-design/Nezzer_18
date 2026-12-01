package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.WhatsAppSettingsResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment.f f8776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WhatsAppSettingsResult.SubscribeStatusItem f8777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment.e f8778c;

    public i(ManageWhatsAppSubscriptionsFragment.e eVar, ManageWhatsAppSubscriptionsFragment.f fVar, WhatsAppSettingsResult.SubscribeStatusItem subscribeStatusItem) {
        this.f8778c = eVar;
        this.f8776a = fVar;
        this.f8777b = subscribeStatusItem;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516714509")) {
            iSurgeon.surgeon$dispatch("-1516714509", new Object[]{this});
        } else {
            this.f8776a.f8686b.setChecked(true);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012352853")) {
            iSurgeon.surgeon$dispatch("-1012352853", new Object[]{this});
        } else {
            this.f8776a.f8686b.setChecked(false);
            ManageWhatsAppSubscriptionsFragment.this.J2(this.f8777b.subCode, "N");
        }
    }
}
