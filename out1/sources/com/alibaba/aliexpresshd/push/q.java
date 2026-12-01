package com.alibaba.aliexpresshd.push;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationSettingsFragment f8797a;

    public q(NotificationSettingsFragment notificationSettingsFragment) {
        this.f8797a = notificationSettingsFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944701546")) {
            iSurgeon.surgeon$dispatch("-1944701546", new Object[]{this, view});
        } else {
            this.f8797a.f8715i.clearFocus();
        }
    }
}
