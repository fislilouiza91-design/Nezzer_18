package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment f8762a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NotificationPhonePrecheckResult f8763a;

        public a(NotificationPhonePrecheckResult notificationPhonePrecheckResult) {
            this.f8763a = notificationPhonePrecheckResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-944377803")) {
                iSurgeon.surgeon$dispatch("-944377803", new Object[]{this});
            } else {
                f.this.f8762a.P2(this.f8763a.getCodeInfo());
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f8765a;

        public b(Exception exc) {
            this.f8765a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1543135030")) {
                iSurgeon.surgeon$dispatch("1543135030", new Object[]{this});
            } else {
                f.this.f8762a.P2(this.f8765a.getMessage());
            }
        }
    }

    public f(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        this.f8762a = manageWhatsAppSubscriptionsFragment;
    }

    public final Object run(d61.f.b bVar) {
        ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment = this.f8762a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383815367")) {
            return iSurgeon.surgeon$dispatch("1383815367", new Object[]{this, bVar});
        }
        try {
            sg.e eVar = new sg.e();
            eVar.b(manageWhatsAppSubscriptionsFragment.f8671u.countryNumber + "-" + manageWhatsAppSubscriptionsFragment.f8669s.getText());
            NotificationPhonePrecheckResult notificationPhonePrecheckResult = (NotificationPhonePrecheckResult) eVar.request();
            if (notificationPhonePrecheckResult.isSuccess()) {
                ManageWhatsAppSubscriptionsFragment.H2(manageWhatsAppSubscriptionsFragment);
            } else {
                manageWhatsAppSubscriptionsFragment.f8673w.post(new a(notificationPhonePrecheckResult));
            }
            return null;
        } catch (Exception e10) {
            eu0.i.a("ManageWhatsAppSubscriptionsFragment_checkPhoneValid", e10);
            manageWhatsAppSubscriptionsFragment.f8673w.post(new b(e10));
            return null;
        }
    }
}
