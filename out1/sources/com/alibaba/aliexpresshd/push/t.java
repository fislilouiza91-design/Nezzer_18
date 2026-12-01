package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.NotificationPhonePrecheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NotificationSettingsFragment f8800a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NotificationPhonePrecheckResult f8801a;

        public a(NotificationPhonePrecheckResult notificationPhonePrecheckResult) {
            this.f8801a = notificationPhonePrecheckResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1214735082")) {
                iSurgeon.surgeon$dispatch("1214735082", new Object[]{this});
            } else {
                t.this.f8800a.N2(this.f8801a.getCodeInfo());
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f8803a;

        public b(Exception exc) {
            this.f8803a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-592719381")) {
                iSurgeon.surgeon$dispatch("-592719381", new Object[]{this});
            } else {
                t.this.f8800a.N2(this.f8803a.getMessage());
            }
        }
    }

    public t(NotificationSettingsFragment notificationSettingsFragment) {
        this.f8800a = notificationSettingsFragment;
    }

    public final Object run(d61.f.b bVar) {
        NotificationSettingsFragment notificationSettingsFragment = this.f8800a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297421234")) {
            return iSurgeon.surgeon$dispatch("297421234", new Object[]{this, bVar});
        }
        try {
            sg.e eVar = new sg.e();
            eVar.b(notificationSettingsFragment.f8718l.countryNumber + "-" + notificationSettingsFragment.f8715i.getText());
            NotificationPhonePrecheckResult notificationPhonePrecheckResult = (NotificationPhonePrecheckResult) eVar.request();
            if (notificationPhonePrecheckResult.isSuccess()) {
                NotificationSettingsFragment.I2(notificationSettingsFragment);
            } else {
                notificationSettingsFragment.f8722p.post(new a(notificationPhonePrecheckResult));
            }
            return null;
        } catch (Exception e10) {
            eu0.i.a("NotificationSettingsFragment_checkPhoneValid", e10);
            notificationSettingsFragment.f8722p.post(new b(e10));
            return null;
        }
    }
}
