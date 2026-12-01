package com.alibaba.aliexpresshd.notification.headsup;

import android.view.View;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uflo.windowmanager.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeadsUpNotificationManager.a f8579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AgooPushMessage f8580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HeadsUpNotificationManager f8581c;

    public c(HeadsUpNotificationManager headsUpNotificationManager, HeadsUpNotificationManager.a aVar, AgooPushMessage agooPushMessage) {
        this.f8581c = headsUpNotificationManager;
        this.f8579a = aVar;
        this.f8580b = agooPushMessage;
    }

    public final void a(int i10, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-603248271")) {
            iSurgeon.surgeon$dispatch("-603248271", new Object[]{this, view, Integer.valueOf(i10)});
            return;
        }
        f.c();
        if (view != null) {
            f.c.removeView(view);
        }
        HeadsUpNotificationManager.b(this.f8581c);
        HeadsUpNotificationManager.a aVar = this.f8579a;
        if (aVar != null) {
            ((og.a) aVar).g(this.f8580b, i10);
        }
    }
}
