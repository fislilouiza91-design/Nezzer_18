package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r implements NotificationEditTextForPhone.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationSettingsFragment f8798a;

    public r(NotificationSettingsFragment notificationSettingsFragment) {
        this.f8798a = notificationSettingsFragment;
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505119901")) {
            iSurgeon.surgeon$dispatch("505119901", new Object[]{this});
        } else {
            this.f8798a.K2();
        }
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622055684")) {
            iSurgeon.surgeon$dispatch("622055684", new Object[]{this});
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.NotificationSettingsFragment] */
    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183495060")) {
            iSurgeon.surgeon$dispatch("-183495060", new Object[]{this});
            return;
        }
        ?? r1 = this.f8798a;
        NotificationEditTextForPhone notificationEditTextForPhone = r1.f8715i;
        if (notificationEditTextForPhone.isNumeric(notificationEditTextForPhone.getText())) {
            r1.O2();
        } else {
            r1.N2(r1.getString(2131886702));
        }
    }

    @Override // com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869442522")) {
            iSurgeon.surgeon$dispatch("-1869442522", new Object[]{this});
        }
    }
}
