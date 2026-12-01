package com.alibaba.aliexpresshd.notification.headsup.view;

import android.view.View;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.aliexpresshd.notification.headsup.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements HeadsUpSwipeContainer.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f8631a;

    public a(HeadsUpViewPresenter headsUpViewPresenter) {
        this.f8631a = headsUpViewPresenter;
    }

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817329938")) {
            iSurgeon.surgeon$dispatch("-1817329938", new Object[]{this, view});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f8631a;
        headsUpViewPresenter.r();
        c cVar = headsUpViewPresenter.f8612b;
        if (cVar != null) {
            cVar.a(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE, headsUpViewPresenter.f8614d);
        }
    }
}
