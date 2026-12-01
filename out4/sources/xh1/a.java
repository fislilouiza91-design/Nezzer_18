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
import com.taobao.accs.connection.ConnectionServiceManager;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
@ParametersAreNonnullByDefault
public final class a {

    @Nullable
    @GuardedBy("this")
    public com.google.android.gms.common.b a;

    @Nullable
    @GuardedBy("this")
    public zzf b;

    @GuardedBy("this")
    public boolean c;
    public final Object d = new Object();

    @Nullable
    @GuardedBy("mAutoDisconnectTaskLock")
    public c e;

    @GuardedBy("this")
    public final Context f;
    public final long g;

    /* JADX INFO: renamed from: xh1.a$a, reason: collision with other inner class name */
    @KeepForSdkWithMembers
    public static final class C0142a {

        @Nullable
        public final String a;
        public final boolean b;

        @Deprecated
        public C0142a(@Nullable String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @NonNull
        public final String toString() {
            String str = this.a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(this.b);
            return sb.toString();
        }
    }

    @VisibleForTesting
    public a(@NonNull Context context) {
        g.i(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    @NonNull
    @KeepForSdk
    public static C0142a a(@NonNull Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        a aVar = new a(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            C0142a c0142aE = aVar.e();
            d(c0142aE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            aVar.b();
            return c0142aE;
        } catch (Throwable th) {
            try {
                d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                aVar.b();
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public static void d(@Nullable C0142a c0142a, long j, @Nullable Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap mapB = k.b("app_context", "1");
            if (c0142a != null) {
                mapB.put("limit_ad_tracking", true != c0142a.b ? ConnectionServiceManager.TYPE_NONE : "1");
                String str = c0142a.a;
                if (str != null) {
                    mapB.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                mapB.put("error", th.getClass().getName());
            }
            mapB.put("tag", "AdvertisingIdClient");
            mapB.put("time_spent", Long.toString(j));
            new b(mapB).start();
        }
    }

    public final void b() {
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f == null || this.a == null) {
                    return;
                }
                try {
                    if (this.c) {
                        com.google.android.gms.common.stats.b.b().c(this.f, this.a);
                    }
                } catch (Throwable unused) {
                }
                this.c = false;
                this.b = null;
                this.a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public final void c() throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.c) {
                    b();
                }
                Context context = this.f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iB = i.b.b(12451000, context);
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
                        this.a = bVar;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            this.b = zze.zza(bVar.b());
                            this.c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final C0142a e() throws IOException {
        C0142a c0142a;
        g.h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.c) {
                    synchronized (this.d) {
                        c cVar = this.e;
                        if (cVar == null || !cVar.d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                g.i(this.a);
                g.i(this.b);
                try {
                    c0142a = new C0142a(this.b.zzc(), this.b.zze(true));
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f();
        return c0142a;
    }

    public final void f() {
        synchronized (this.d) {
            c cVar = this.e;
            if (cVar != null) {
                cVar.c.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new c(this, j);
            }
        }
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
