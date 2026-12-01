package com.facebook.internal;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClientImpl;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.facebook.AccessToken;
import com.huawei.hms.ads.installreferrer.api.ReferrerDetails;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 implements InstallReferrerStateListener {
    public final /* synthetic */ InstallReferrerClientImpl a;

    public a0(InstallReferrerClientImpl installReferrerClientImpl, ng1.l.a.C0103a c0103a) {
        this.a = installReferrerClientImpl;
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public final void onInstallReferrerSetupFinished(int i) {
        if (dh1.a.b(this)) {
            return;
        }
        InstallReferrerClientImpl installReferrerClientImpl = this.a;
        try {
            if (i == 0) {
                try {
                    String string = installReferrerClientImpl.a().a.getString(ReferrerDetails.KEY_INSTALL_REFERRER);
                    if (string != null && (kotlin.text.w.u(string, "fb", false) || kotlin.text.w.u(string, AccessToken.DEFAULT_GRAPH_DOMAIN, false))) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ng1.l.c;
                        com.facebook.p.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString(ReferrerDetails.KEY_INSTALL_REFERRER, string).apply();
                    }
                    com.facebook.p.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
                } catch (RemoteException | Exception unused) {
                    return;
                }
            } else if (i == 2) {
                com.facebook.p.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            }
            installReferrerClientImpl.a = 3;
            InstallReferrerClientImpl.a aVar = installReferrerClientImpl.d;
            if (aVar != null) {
                installReferrerClientImpl.b.unbindService(aVar);
                installReferrerClientImpl.d = null;
            }
            installReferrerClientImpl.c = null;
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
