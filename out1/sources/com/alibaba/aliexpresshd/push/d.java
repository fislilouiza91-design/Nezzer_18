package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements NotificationEditTextForPhone.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment f8756a;

    public d(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        this.f8756a = manageWhatsAppSubscriptionsFragment;
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66841384")) {
            iSurgeon.surgeon$dispatch("66841384", new Object[]{this});
        } else {
            this.f8756a.M2();
        }
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "343195855")) {
            iSurgeon.surgeon$dispatch("343195855", new Object[]{this});
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.ManageWhatsAppSubscriptionsFragment] */
    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885227199")) {
            iSurgeon.surgeon$dispatch("-885227199", new Object[]{this});
            return;
        }
        ?? r1 = this.f8756a;
        NotificationEditTextForPhone notificationEditTextForPhone = r1.f8669s;
        if (notificationEditTextForPhone.isNumeric(notificationEditTextForPhone.getText())) {
            r1.Q2();
        } else {
            r1.P2(r1.getString(2131886702));
        }
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723792635")) {
            iSurgeon.surgeon$dispatch("1723792635", new Object[]{this});
        }
    }
}
