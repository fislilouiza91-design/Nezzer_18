package com.alibaba.aliexpresshd.notification.headsup;

import android.view.View;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpViewPresenter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEApp f8572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HeadsUpNotificationManager.a f8573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AgooPushMessage f8574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f8575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HeadsUpNotificationManager f8576e;

    public a(HeadsUpNotificationManager headsUpNotificationManager, AEApp aEApp, HeadsUpNotificationManager.a aVar, AgooPushMessage agooPushMessage, HeadsUpViewPresenter headsUpViewPresenter) {
        this.f8576e = headsUpNotificationManager;
        this.f8572a = aEApp;
        this.f8573b = aVar;
        this.f8574c = agooPushMessage;
        this.f8575d = headsUpViewPresenter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157037742")) {
            iSurgeon.surgeon$dispatch("-157037742", new Object[]{this, view});
            return;
        }
        HeadsUpNotificationManager.a(this.f8576e, this.f8572a);
        HeadsUpNotificationManager.a aVar = this.f8573b;
        if (aVar != null) {
            ((og.a) aVar).e(this.f8574c);
        }
        this.f8575d.d();
    }
}
