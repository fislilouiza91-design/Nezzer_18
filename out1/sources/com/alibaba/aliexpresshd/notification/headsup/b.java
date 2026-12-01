package com.alibaba.aliexpresshd.notification.headsup;

import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeadsUpNotificationManager.a f8577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AgooPushMessage f8578b;

    public b(HeadsUpNotificationManager.a aVar, AgooPushMessage agooPushMessage) {
        this.f8577a = aVar;
        this.f8578b = agooPushMessage;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401793084")) {
            iSurgeon.surgeon$dispatch("-1401793084", new Object[]{this});
            return;
        }
        HeadsUpNotificationManager.a aVar = this.f8577a;
        if (aVar != null) {
            ((og.a) aVar).h(this.f8578b);
        }
    }
}
