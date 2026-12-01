package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhoneSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationSettingsFragment f8805a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NotificationPhoneSendCodeResult f8806a;

        public a(NotificationPhoneSendCodeResult notificationPhoneSendCodeResult) {
            this.f8806a = notificationPhoneSendCodeResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582216277")) {
                iSurgeon.surgeon$dispatch("-582216277", new Object[]{this});
                return;
            }
            NotificationPhoneSendCodeResult notificationPhoneSendCodeResult = this.f8806a;
            boolean zIsSuccess = notificationPhoneSendCodeResult.isSuccess();
            u uVar = u.this;
            if (!zIsSuccess) {
                uVar.f8805a.N2(notificationPhoneSendCodeResult.getCodeInfo());
                return;
            }
            StringBuilder sb2 = new StringBuilder("aecmd://app/showwebpop?url=");
            sb2.append(URLEncoder.encode("https://m.aliexpress.com/p/whats-app-reach-pop/index.html?showType=pop&scene=setting&action=verify&areaCode=" + uVar.f8805a.f8718l.countryNumber + "&phoneNumber=" + uVar.f8805a.f8715i.getText() + "&safeTicket=" + notificationPhoneSendCodeResult.getReturnObject()));
            Nav.d(uVar.f8805a.getActivity()).z(sb2.toString());
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f8808a;

        public b(Exception exc) {
            this.f8808a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1905296556")) {
                iSurgeon.surgeon$dispatch("1905296556", new Object[]{this});
            } else {
                u.this.f8805a.N2(this.f8808a.getMessage());
            }
        }
    }

    public u(NotificationSettingsFragment notificationSettingsFragment) {
        this.f8805a = notificationSettingsFragment;
    }

    public final Object run(d61.f.b bVar) {
        NotificationSettingsFragment notificationSettingsFragment = this.f8805a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505339409")) {
            return iSurgeon.surgeon$dispatch("1505339409", new Object[]{this, bVar});
        }
        try {
            sg.f fVar = new sg.f();
            fVar.b(notificationSettingsFragment.f8718l.countryNumber + "-" + notificationSettingsFragment.f8715i.getText());
            notificationSettingsFragment.f8722p.post(new a((NotificationPhoneSendCodeResult) fVar.request()));
            return null;
        } catch (Exception e10) {
            eu0.i.a("ManageWhatsAppSubscriptionsFragment_sendCode", e10);
            notificationSettingsFragment.f8722p.post(new b(e10));
            return null;
        }
    }
}
