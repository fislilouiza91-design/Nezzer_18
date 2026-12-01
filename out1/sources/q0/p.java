package q0;

import androidx.p004work.WorkRequest;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15385a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15386b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15387c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15388d = true;

    @Override // q0.q
    public void commitFail(String str, int i10, String str2, String str3) {
        a.commitFail(str, i10, str2, str3);
    }

    @Override // q0.q
    public void commitPackageQueueInfo(String str, long j10, long j11) {
        a.commitPackageQueueInfo(str, j10, j11);
    }

    @Override // q0.q
    public void commitPackageUpdateStartInfo(long j10, long j11) {
        a.commitPackageUpdateStartInfo(j10, j11);
    }

    @Override // q0.q
    public void commitPackageVisitError(String str, String str2, String str3) {
        long jC;
        if (this.f15386b == 0) {
            c1.n.f();
            return;
        }
        if (str3.equals(q.FORCE_ONLINE_FAILED)) {
            c1.n.a();
            return;
        }
        try {
            jC = c1.b.c("WVPackageMonitorImpl", "FIRST_INSTALL");
            if (jC == 0) {
                jC = 0;
            }
        } catch (ClassCastException e10) {
            e10.printStackTrace();
        }
        if (jC == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f15386b <= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                c1.n.f();
                return;
            }
            c1.b.g(jCurrentTimeMillis, "WVPackageMonitorImpl", "FIRST_INSTALL");
        }
        if (this.f15388d && str != null) {
            try {
                if (str.contains("-")) {
                    str.substring(0, str.lastIndexOf("-"));
                }
            } catch (Throwable th2) {
                if (th2 instanceof ClassNotFoundException) {
                    this.f15388d = false;
                }
            }
        }
        a.commitPackageAppVisitError(str, str2, str3);
        c1.n.a();
    }

    @Override // q0.q
    public void commitPackageVisitInfo(String str, String str2, long j10, long j11, long j12, long j13, long j14) {
        a.commitPackageVisitInfo(str, str2, j10, j11, j12, j13, j14);
    }

    @Override // q0.q
    public void commitPackageVisitSuccess(String str, long j10) {
        long jC;
        if (this.f15386b == 0) {
            c1.n.f();
            return;
        }
        try {
            jC = c1.b.c("WVPackageMonitorImpl", "FIRST_INSTALL");
            if (jC == 0) {
                jC = 0;
            }
        } catch (ClassCastException e10) {
            e10.printStackTrace();
        }
        if (jC == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f15386b <= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                c1.n.f();
                return;
            }
            c1.b.g(jCurrentTimeMillis, "WVPackageMonitorImpl", "FIRST_INSTALL");
        }
        a.commitPackageVisitSuccess(str, j10);
    }

    @Override // q0.q
    public void commitPackageWarning(String str, String str2) {
        c1.n.h();
        a.commitPackageAppWarning(str, str2);
    }

    @Override // q0.q
    public void commitZCacheDiurnalOverview(String str) {
        a.commitZCacheDiurnalOverview(str);
    }

    @Override // q0.q
    public void commitZCacheDownLoadTime(String str, long j10, long j11, long j12, String str2, boolean z10) {
        a.commitZCacheDownLoadTime(str, j10, j11, j12, str2, z10);
    }

    @Override // q0.q
    public void onStartCleanAppCache(long j10, int i10, int i11, int i12, float f10, int i13, int i14, float f11, int i15) {
        a.commitPackageClearUpInfo(j10, i10, i11, i12, f10, i13, i14, f11, i15);
    }

    @Override // q0.q
    public void packageApp(u0.a aVar, String str, String str2, String str3, boolean z10, long j10, long j11, int i10, String str4, boolean z11, long j12) {
        String str5 = SplashScreen.track.spmD;
        String str6 = z11 ? "1" : SplashScreen.track.spmD;
        long j13 = aVar.f16281t + this.f15385a;
        long j14 = this.f15386b;
        if (j14 <= j13) {
            str5 = (j14 <= 0 || j14 <= this.f15387c) ? "2" : "1";
        }
        a.commitPackageAppUpdateInfo(aVar, str5, str6, j10, j11, System.currentTimeMillis() - j13, j12 - j13);
        if (z10) {
            a.commitPackageAppUpdateSuccess(aVar.name);
        } else {
            a.commitPackageAppUpdateError(String.valueOf(i10), str4, aVar.name);
        }
    }

    @Override // q0.q
    public void uploadBackgroundTime(long j10) {
        this.f15387c = j10;
        c1.n.f();
    }

    @Override // q0.q
    public void uploadDiffTimeTime(long j10) {
        this.f15385a = j10;
        c1.n.f();
    }

    @Override // q0.q
    public void uploadStartAppTime(long j10) {
        this.f15386b = j10;
        c1.n.f();
    }
}
