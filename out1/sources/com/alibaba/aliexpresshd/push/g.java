package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageWhatsAppSubscriptionsFragment f8767a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NotificationPhoneSendCodeResult f8768a;

        public a(NotificationPhoneSendCodeResult notificationPhoneSendCodeResult) {
            this.f8768a = notificationPhoneSendCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1553638134")) {
                iSurgeon.surgeon$dispatch("1553638134", new Object[]{this});
                return;
            }
            NotificationPhoneSendCodeResult notificationPhoneSendCodeResult = this.f8768a;
            boolean zIsSuccess = notificationPhoneSendCodeResult.isSuccess();
            g gVar = g.this;
            if (!zIsSuccess) {
                gVar.f8767a.P2(notificationPhoneSendCodeResult.getCodeInfo());
                return;
            }
            StringBuilder sb2 = new StringBuilder("aecmd://app/showwebpop?url=");
            sb2.append(URLEncoder.encode("https://m.aliexpress.com/p/whats-app-reach-pop/index.html?showType=pop&scene=setting&action=verify&areaCode=" + gVar.f8767a.f8671u.countryNumber + "&phoneNumber=" + gVar.f8767a.f8669s.getText() + "&safeTicket=" + notificationPhoneSendCodeResult.getReturnObject()));
            Nav.d(gVar.f8767a.getActivity()).z(sb2.toString());
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f8770a;

        public b(Exception exc) {
            this.f8770a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253816329")) {
                iSurgeon.surgeon$dispatch("-253816329", new Object[]{this});
            } else {
                g.this.f8767a.P2(this.f8770a.getMessage());
            }
        }
    }

    public g(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        this.f8767a = manageWhatsAppSubscriptionsFragment;
    }

    public final Object run(d61.f.b bVar) {
        ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment = this.f8767a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703233754")) {
            return iSurgeon.surgeon$dispatch("-1703233754", new Object[]{this, bVar});
        }
        try {
            sg.f fVar = new sg.f();
            fVar.b(manageWhatsAppSubscriptionsFragment.f8671u.countryNumber + "-" + manageWhatsAppSubscriptionsFragment.f8669s.getText());
            manageWhatsAppSubscriptionsFragment.f8673w.post(new a((NotificationPhoneSendCodeResult) fVar.request()));
            return null;
        } catch (Exception e10) {
            eu0.i.a("ManageWhatsAppSubscriptionsFragment_sendCode", e10);
            manageWhatsAppSubscriptionsFragment.f8673w.post(new b(e10));
            return null;
        }
    }
}
