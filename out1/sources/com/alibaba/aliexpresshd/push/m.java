package com.alibaba.aliexpresshd.push;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.account.service.callback.AddEmailListerner;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements AddEmailListerner {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationExtendView f8785a;

    public m(NotificationExtendView notificationExtendView) {
        this.f8785a = notificationExtendView;
    }

    public final void onAddSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652961386")) {
            iSurgeon.surgeon$dispatch("-652961386", new Object[]{this});
            return;
        }
        NotificationExtendView notificationExtendView = this.f8785a;
        if (TextUtils.isEmpty(notificationExtendView.f8699l)) {
            return;
        }
        notificationExtendView.f8689b.setText(notificationExtendView.f8699l);
        ib0.a.c().A("edm_email_status", "C");
    }

    public final void onCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845461570")) {
            iSurgeon.surgeon$dispatch("-1845461570", new Object[]{this});
            return;
        }
        NotificationExtendView notificationExtendView = this.f8785a;
        if (TextUtils.isEmpty(notificationExtendView.f8698k)) {
            return;
        }
        notificationExtendView.f8689b.setText(notificationExtendView.f8698k);
        ib0.a.c().A("edm_email_status", "N");
    }
}
