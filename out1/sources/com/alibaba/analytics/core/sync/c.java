package com.alibaba.analytics.core.sync;

import android.app.ActivityManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.p004work.WorkRequest;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import oh.f;
import oh.n;
import oh.p;
import ph.e;
import ph.o;
import ph.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements q.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f8995k = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture f8998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f8999d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8996a = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UploadMode f8997b = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f9000e = new p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UploadLog.NetworkStatus f9001f = UploadLog.NetworkStatus.ALL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9002g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f9003h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9004i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9005j = 0;

    public class a implements f {
        public a() {
        }

        @Override // oh.f
        public final void a() {
            com.alibaba.analytics.core.sync.a.d().f8979c = c.this.f9001f;
        }
    }

    public class b implements f {
        public b() {
        }

        @Override // oh.f
        public final void a() {
            c cVar = c.this;
            long jA = cVar.a();
            cVar.f8996a = jA;
            e.f("UploadMgr", "CurrentUploadInterval", Long.valueOf(jA));
            com.alibaba.analytics.core.sync.b.c().f8979c = cVar.f9001f;
            o oVarB = o.b();
            ScheduledFuture scheduledFuture = cVar.f8998c;
            p pVar = cVar.f9000e;
            long j10 = cVar.f8996a;
            oVarB.getClass();
            cVar.f8998c = o.c(scheduledFuture, pVar, j10);
        }
    }

    /* JADX INFO: renamed from: com.alibaba.analytics.core.sync.c$c, reason: collision with other inner class name */
    public static /* synthetic */ class C0079c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9008a;

        static {
            int[] iArr = new int[UploadMode.values().length];
            f9008a = iArr;
            try {
                iArr[UploadMode.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public c() {
        List<q.a> list = q.f15341b;
        if (list.contains(this)) {
            return;
        }
        list.add(this);
    }

    public final long a() {
        boolean z10;
        if (!this.f9002g) {
            this.f9004i = false;
            long jH = com.alibaba.analytics.core.config.f.g().h("fu") * 1000;
            if (jH <= 0) {
                jH = 30000;
            }
            return jH == 0 ? WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS : jH;
        }
        long jH2 = com.alibaba.analytics.core.config.f.g().h("bu") * 1000;
        if (jH2 <= 0) {
            jH2 = 300000;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f9005j > FelinCountDownView.MIN_MILL) {
            this.f9005j = jElapsedRealtime;
            Context context = fh.c.E.f13359b;
            if (context == null) {
                z10 = false;
                break;
            }
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                String packageName = context.getPackageName();
                Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    e.f("AppInfoUtil", "appProcess.processName", next.processName);
                    if (next.processName.equals(packageName)) {
                        z10 = false;
                        break;
                    }
                }
            } catch (Throwable unused) {
            }
            this.f9004i = z10;
            e.f("UploadMgr", "isMainProcessDeadExtend", Boolean.valueOf(z10));
        } else {
            e.f("UploadMgr", "time limit. isMainProcessDeadExtend", Boolean.valueOf(this.f9004i));
        }
        if (!this.f9004i) {
            return jH2;
        }
        long jH3 = com.alibaba.analytics.core.config.f.g().h("bu2") * 1000;
        if (jH3 <= 0) {
            jH3 = 600000;
        }
        return jH3;
    }

    public final synchronized void b(Context context) {
        boolean z10 = !ph.a.d(context);
        this.f9002g = z10;
        e.f("UploadMgr", "init mIsAppOnBackground", Boolean.valueOf(z10));
        d();
    }

    public final void c() {
        String strC = ph.a.c(fh.c.E.f13359b, "UTANALYTICS_UPLOAD_ALLOWED_NETWORK_STATUS");
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        if ("ALL".equalsIgnoreCase(strC)) {
            this.f9001f = UploadLog.NetworkStatus.ALL;
            return;
        }
        if ("2G".equalsIgnoreCase(strC)) {
            this.f9001f = UploadLog.NetworkStatus.TWO_GENERATION;
            return;
        }
        if ("3G".equalsIgnoreCase(strC)) {
            this.f9001f = UploadLog.NetworkStatus.THRID_GENERATION;
        } else if ("4G".equalsIgnoreCase(strC)) {
            this.f9001f = UploadLog.NetworkStatus.FOUR_GENERATION;
        } else if ("WIFI".equalsIgnoreCase(strC)) {
            this.f9001f = UploadLog.NetworkStatus.WIFI;
        }
    }

    public final synchronized void d() {
        try {
            e.d();
            c();
            oh.o.f15157c.b();
            com.alibaba.analytics.core.sync.a.d().f8979c = this.f9001f;
            com.alibaba.analytics.core.sync.a.d().f8978b = new a();
            if (this.f8997b == null) {
                this.f8997b = UploadMode.INTERVAL;
            }
            ScheduledFuture scheduledFuture = this.f8998c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            e(this.f8997b);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void e(UploadMode uploadMode) {
        try {
            e.f("startMode", "mode", uploadMode);
            if (C0079c.f9008a[uploadMode.ordinal()] != 1) {
                f();
            } else {
                n nVar = this.f8999d;
                if (nVar != null) {
                    nh.b.f14890f.f14896c.remove(nVar);
                }
                n nVar2 = new n(this);
                this.f8999d = nVar2;
                nh.b.f14890f.f14896c.add(nVar2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void f() {
        e.f("UploadMgr", "startIntervalMode CurrentUploadInterval", Long.valueOf(this.f8996a));
        com.alibaba.analytics.core.sync.b.c().f8978b = new b();
        o oVarB = o.b();
        ScheduledFuture scheduledFuture = this.f8998c;
        p pVar = this.f9000e;
        oVarB.getClass();
        this.f8998c = o.c(scheduledFuture, pVar, 3000L);
    }

    @Override // ph.q.a
    public final void onBackground() {
        e.f("UploadMgr", "onBackground", Boolean.TRUE);
        e.d();
        o oVarB = o.b();
        p pVar = this.f9000e;
        oVarB.getClass();
        o.d(pVar);
        if (UploadMode.INTERVAL == this.f8997b) {
            this.f9002g = true;
            long jA = a();
            if (this.f8996a != jA) {
                this.f8996a = jA;
                d();
            }
        }
    }

    @Override // ph.q.a
    public final void onForeground() {
        e.f("UploadMgr", "onForeground", Boolean.TRUE);
        e.d();
        o oVarB = o.b();
        p pVar = this.f9000e;
        oVarB.getClass();
        o.d(pVar);
        if (UploadMode.INTERVAL == this.f8997b) {
            this.f9002g = false;
            long jA = a();
            if (this.f8996a != jA) {
                this.f8996a = jA;
                d();
            }
        }
    }
}
