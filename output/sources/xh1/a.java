package xh1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.i;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads_identifier.zze;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
@ParametersAreNonnullByDefault
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    public com.google.android.gms.common.b f73042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    public zzf f73043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f73044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f73045d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @GuardedBy("mAutoDisconnectTaskLock")
    public c f73046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    public final Context f73047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f73048g;

    /* JADX INFO: renamed from: xh1.a$a, reason: collision with other inner class name */
    @KeepForSdkWithMembers
    public static final class C1062a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f73049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f73050b;

        @Deprecated
        public C1062a(@Nullable String str, boolean z12) {
            this.f73049a = str;
            this.f73050b = z12;
        }

        @NonNull
        public final String toString() {
            String str = this.f73049a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f73050b);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public a(@NonNull Context context) {
        g.i(context);
        Context applicationContext = context.getApplicationContext();
        this.f73047f = applicationContext != null ? applicationContext : context;
        this.f73044c = false;
        this.f73048g = -1L;
    }

    @NonNull
    @KeepForSdk
    public static C1062a a(@NonNull Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        a aVar = new a(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            C1062a c1062aE = aVar.e();
            d(c1062aE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            aVar.b();
            return c1062aE;
        } catch (Throwable th2) {
            try {
                d(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                aVar.b();
                throw th3;
            }
        }
    }

    @VisibleForTesting
    public static void d(@Nullable C1062a c1062a, long j12, @Nullable Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap mapB = k.b("app_context", "1");
            if (c1062a != null) {
                mapB.put("limit_ad_tracking", true != c1062a.f73050b ? "0" : "1");
                String str = c1062a.f73049a;
                if (str != null) {
                    mapB.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th2 != null) {
                mapB.put("error", th2.getClass().getName());
            }
            mapB.put("tag", "AdvertisingIdClient");
            mapB.put("time_spent", Long.toString(j12));
            new b(mapB).start();
        }
    }

    public final void b() {
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f73047f == null || this.f73042a == null) {
                    return;
                }
                try {
                    if (this.f73044c) {
                        com.google.android.gms.common.stats.b.b().c(this.f73047f, this.f73042a);
                    }
                } catch (Throwable unused) {
                }
                this.f73044c = false;
                this.f73043b = null;
                this.f73042a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public final void c() throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f73044c) {
                    b();
                }
                Context context = this.f73047f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iB = i.f43396b.b(12451000, context);
                    if (iB != 0 && iB != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    com.google.android.gms.common.b bVar = new com.google.android.gms.common.b();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!com.google.android.gms.common.stats.b.b().a(context, intent, bVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f73042a = bVar;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            this.f73043b = zze.zza(bVar.b());
                            this.f73044c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final C1062a e() throws IOException {
        C1062a c1062a;
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f73044c) {
                    synchronized (this.f73045d) {
                        c cVar = this.f73046e;
                        if (cVar == null || !cVar.f73055d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f73044c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e12) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e12);
                    }
                }
                g.i(this.f73042a);
                g.i(this.f73043b);
                try {
                    c1062a = new C1062a(this.f73043b.zzc(), this.f73043b.zze(true));
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f();
        return c1062a;
    }

    public final void f() {
        synchronized (this.f73045d) {
            c cVar = this.f73046e;
            if (cVar != null) {
                cVar.f73054c.countDown();
                try {
                    this.f73046e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j12 = this.f73048g;
            if (j12 > 0) {
                this.f73046e = new c(this, j12);
            }
        }
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
