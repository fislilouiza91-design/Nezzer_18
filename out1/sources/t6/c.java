package t6;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ContentResolver;
import android.content.PeriodicSync;
import android.os.Build;
import android.os.Bundle;
import com.aidc.immortal.KLog;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f16098d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16099a = "com.aidc.immortal.sync.provider";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16100b = "com.aidc.immortal.sync";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Account f16101c;

    public static synchronized c b() {
        c cVar;
        synchronized (c.class) {
            synchronized (c.class) {
                try {
                    if (f16098d == null) {
                        f16098d = new c();
                    }
                    cVar = f16098d;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return cVar;
        }
        return cVar;
        return cVar;
    }

    public final void a(BaseInitApplication baseInitApplication) {
        if (Build.VERSION.SDK_INT >= 22) {
            try {
                AccountManager accountManager = (AccountManager) baseInitApplication.getSystemService("account");
                for (Account account : accountManager.getAccountsByType(this.f16099a)) {
                    accountManager.removeAccount(account, null, null, null);
                }
            } catch (Exception e10) {
                KLog.d("SyncAdapterManager", "clearAccount error", e10, new Object[0]);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.sky.exception.SkyNeedLoginException */
    public final void c(BaseInitApplication baseInitApplication, long j10, boolean z10) {
        String str;
        try {
            LoginInfo loginInfoC = j61.a.b().c();
            str = loginInfoC.firstName + loginInfoC.lastName;
            if (str.isEmpty()) {
                str = null;
            }
        } catch (SkyNeedLoginException unused) {
        }
        if (str == null) {
            return;
        }
        this.f16100b = baseInitApplication.getResources().getString(2131891221);
        this.f16099a = baseInitApplication.getResources().getString(2131891223);
        this.f16101c = new Account(str, this.f16100b);
        AccountManager accountManager = (AccountManager) baseInitApplication.getSystemService("account");
        if (accountManager.getAccountsByType(this.f16099a).length == 0) {
            accountManager.addAccountExplicitly(this.f16101c, null, Bundle.EMPTY);
            ContentResolver.setIsSyncable(this.f16101c, this.f16099a, 1);
            ContentResolver.setSyncAutomatically(this.f16101c, this.f16099a, true);
            ContentResolver.setMasterSyncAutomatically(true);
        }
        if (z10) {
            ContentResolver.setIsSyncable(this.f16101c, this.f16099a, -1);
            if (!ContentResolver.isSyncPending(this.f16101c, this.f16099a)) {
                d();
            }
            List<PeriodicSync> periodicSyncs = ContentResolver.getPeriodicSyncs(this.f16101c, this.f16099a);
            if (periodicSyncs == null || periodicSyncs.isEmpty()) {
                ContentResolver.addPeriodicSync(this.f16101c, this.f16099a, new Bundle(), j10);
            }
        }
    }

    public final void d() {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", true);
            bundle.putBoolean("require_charging", true);
            ContentResolver.requestSync(this.f16101c, this.f16099a, bundle);
        } catch (Exception e10) {
            KLog.d("SyncAdapterManager", "requestSync error", e10, new Object[0]);
        }
    }
}
