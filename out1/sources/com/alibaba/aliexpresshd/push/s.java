package com.alibaba.aliexpresshd.push;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationSettingsFragment f8799a;

    public s(NotificationSettingsFragment notificationSettingsFragment) {
        this.f8799a = notificationSettingsFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669941932")) {
            iSurgeon.surgeon$dispatch("-1669941932", new Object[]{this, view});
            return;
        }
        aj1.j.c("AENotificationSetttingList", "whatsappBindPhoneEnableNowClick", (Map) null);
        NotificationSettingsFragment notificationSettingsFragment = this.f8799a;
        notificationSettingsFragment.f8715i.clearFocus();
        notificationSettingsFragment.M2();
        NotificationSettingsFragment.H2(notificationSettingsFragment);
    }
}
