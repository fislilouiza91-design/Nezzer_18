package com.aidc.immortal;

import android.accounts.Account;
import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.SyncResult;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import java.lang.reflect.Field;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DaemonService extends Service {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f6235i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static c f6236j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f6238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences.Editor f6239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6241e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6237a = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f6242f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6243g = "n";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6244h = new b();

    public class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DaemonService daemonService = DaemonService.this;
            DaemonService.access$000(daemonService);
            i.b(daemonService.f6244h, 300000L, TimeUnit.MILLISECONDS);
        }
    }

    public static class c extends AbstractThreadedSyncAdapter {
        @Override // android.content.AbstractThreadedSyncAdapter
        public final void onPerformSync(Account account, Bundle bundle, String str, ContentProviderClient contentProviderClient, SyncResult syncResult) {
            if (bundle == null || !bundle.getBoolean("force", false)) {
                return;
            }
            if (!bundle.getBoolean("ignore_backoff", false)) {
                t6.c.b().d();
                return;
            }
            try {
                Field declaredField = SyncResult.class.getDeclaredField("syncAlreadyInProgress");
                declaredField.setAccessible(true);
                declaredField.setBoolean(syncResult, true);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.AbstractThreadedSyncAdapter
        public final void onSyncCanceled() {
            super.onSyncCanceled();
            t6.c.b().d();
        }
    }

    public static void access$000(DaemonService daemonService) {
        boolean zB;
        boolean zB2;
        synchronized (daemonService) {
            try {
                if (daemonService.f6238b == null) {
                    daemonService.f6238b = daemonService.getSharedPreferences("liveTime", 4);
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                daemonService.f6241e = (jElapsedRealtime - daemonService.f6240d) + daemonService.f6241e;
                if (daemonService.f6239c == null) {
                    daemonService.f6239c = daemonService.f6238b.edit();
                }
                daemonService.f6239c.putLong("lt", daemonService.f6241e);
                SharedPreferences.Editor editor = daemonService.f6239c;
                try {
                    zB = q.b(daemonService, "global_switch", false);
                } catch (Throwable th2) {
                    KLog.d("RemoteConfig", "[getGlobalSwitchState] error.", th2, new Object[0]);
                    zB = false;
                }
                editor.putBoolean("sw", zB);
                SharedPreferences.Editor editor2 = daemonService.f6239c;
                try {
                    zB2 = q.b(daemonService, "sync_switch", false);
                } catch (Throwable th3) {
                    KLog.d("RemoteConfig", "[getSyncSwitchState] error.", th3, new Object[0]);
                    zB2 = false;
                }
                editor2.putBoolean("syncSw", zB2);
                daemonService.f6239c.apply();
                daemonService.f6240d = jElapsedRealtime;
                KLog.c("DaemonService", "updateProcessLiveTime", "mLiveTime", Long.valueOf(daemonService.f6241e));
                int i10 = Calendar.getInstance().get(6);
                Integer num = daemonService.f6242f;
                if (num != null && num.intValue() != i10) {
                    KLog.c("DaemonService", "DAY_OF_YEAR changed", "tmpDay", Integer.valueOf(i10), "dayOfYear", daemonService.f6242f);
                    daemonService.a(Long.valueOf(daemonService.f6241e));
                }
                daemonService.f6242f = Integer.valueOf(i10);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void a(Long l10) {
        if (this.f6238b == null) {
            this.f6238b = getSharedPreferences("liveTime", 4);
        }
        long j10 = l10 == null ? this.f6238b.getLong("lt", 0L) : l10.longValue();
        if (j10 == 0) {
            return;
        }
        boolean z10 = this.f6238b.getBoolean("sw", false);
        boolean z11 = this.f6238b.getBoolean("syncSw", false);
        s.a aVar = new s.a();
        aVar.f6288b = j10;
        aVar.f6289c = this.f6243g;
        aVar.f6290d = z10;
        aVar.f6291e = z11;
        boolean z12 = s.f6285a;
        i.c(new r(aVar));
        KLog.c("DaemonService", "recordLastLiveTime", "lastLiveTime", Long.valueOf(j10));
        this.f6241e = 0L;
        if (this.f6239c == null) {
            this.f6239c = this.f6238b.edit();
        }
        this.f6239c.remove("lt").remove("sw").remove("syncSw").apply();
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        if (!this.f6237a) {
            if (DaemonProvider.isDaemon) {
                this.f6243g = "s";
            } else if (WorkProvider.isWork) {
                this.f6243g = AHESnapshotModel.KEY_W;
            } else {
                this.f6243g = (intent == null || !"android.content.SyncAdapter".equals(intent.getAction())) ? "n" : "g";
            }
            KLog.c("DaemonService", "onBind", "state", this.f6243g);
            String str = this.f6243g;
            p3.b bVar = new p3.b();
            bVar.f15240c = BaseMonitor.MODULE;
            bVar.f15241d = BaseMonitor.COUNT_DAEMON_STATUS;
            bVar.f15238a = str;
            bVar.f15239b = 0.0d;
            y2.a.f17057a.b(bVar);
            a(null);
            i.b(this.f6244h, 300000L, TimeUnit.MILLISECONDS);
            getApplication().bindService(new Intent(getApplicationContext(), (Class<?>) DaemonService.class), new a(), 1);
            this.f6237a = true;
        }
        return f6236j.getSyncAdapterBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        synchronized (f6235i) {
            try {
                if (f6236j == null) {
                    f6236j = new c(getApplicationContext(), true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f6240d = SystemClock.elapsedRealtime();
        y2.a.f17057a = new y2.a.C0231a(new y2.c());
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return 1;
    }
}
