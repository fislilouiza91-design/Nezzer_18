package com.alibaba.aliexpresshd.push;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends eb0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static j f8779a;

    public static j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647948114")) {
            return (j) iSurgeon.surgeon$dispatch("-1647948114", new Object[0]);
        }
        if (f8779a == null) {
            synchronized (j.class) {
                try {
                    if (f8779a == null) {
                        f8779a = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8779a;
    }

    public final void b(com.aliexpress.service.task.task.async.a aVar, sg.a aVar2, b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764293839")) {
            iSurgeon.surgeon$dispatch("1764293839", new Object[]{this, aVar, aVar2, bVar});
        } else {
            new eb0.b(3207, aVar, aVar2, bVar).d(this);
        }
    }

    public final void c(com.aliexpress.service.task.task.async.a aVar, sg.b bVar, NotificationExtendView notificationExtendView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573583727")) {
            iSurgeon.surgeon$dispatch("-1573583727", new Object[]{this, aVar, bVar, notificationExtendView});
        } else {
            new eb0.b(3206, aVar, bVar, notificationExtendView).d(this);
        }
    }

    public final void d(com.aliexpress.service.task.task.async.a aVar, sg.c cVar, NotificationSettingsFragment notificationSettingsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184215083")) {
            iSurgeon.surgeon$dispatch("184215083", new Object[]{this, aVar, cVar, notificationSettingsFragment});
        } else {
            new eb0.b(3208, aVar, cVar, notificationSettingsFragment).d(this);
        }
    }

    public final void e(com.aliexpress.service.task.task.async.a aVar, sg.d dVar, ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816596565")) {
            iSurgeon.surgeon$dispatch("-816596565", new Object[]{this, aVar, dVar, manageWhatsAppSubscriptionsFragment});
        } else {
            new eb0.b(3209, aVar, dVar, manageWhatsAppSubscriptionsFragment).d(this);
        }
    }

    public final void f(com.aliexpress.service.task.task.async.a aVar, sg.g gVar, ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612968909")) {
            iSurgeon.surgeon$dispatch("1612968909", new Object[]{this, aVar, gVar, manageWhatsAppSubscriptionsFragment});
        } else {
            new eb0.b(3210, aVar, gVar, manageWhatsAppSubscriptionsFragment).d(this);
        }
    }
}
