package com.google.firebase.iid;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.w.library.widget.CodeInputView;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.taobao.analysis.v3.Constants;
import dl1.g;
import hy1.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import mk1.e;
import mk1.f;
import uk1.c;
import uk1.h;
import uk1.i;
import uk1.k;
import uk1.p;
import xk1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public class FirebaseInstanceId {
    public static a j;

    @VisibleForTesting
    @GuardedBy("FirebaseInstanceId.class")
    public static ScheduledThreadPoolExecutor l;

    @VisibleForTesting
    public final ThreadPoolExecutor a;
    public final e b;
    public final k c;
    public final h d;
    public final p e;
    public final d f;

    @GuardedBy("this")
    public boolean g;
    public final ArrayList h;
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static final Pattern k = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId() {
        throw null;
    }

    public FirebaseInstanceId(e eVar, wk1.a<g> aVar, wk1.a<HeartBeatInfo> aVar2, d dVar) {
        eVar.a();
        k kVar = new k(eVar.a);
        ThreadPoolExecutor threadPoolExecutorC = e.b.c();
        ThreadPoolExecutor threadPoolExecutorC2 = e.b.c();
        this.g = false;
        this.h = new ArrayList();
        if (k.c(eVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (j == null) {
                    eVar.a();
                    j = new a(eVar.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = eVar;
        this.c = kVar;
        this.d = new h(eVar, kVar, aVar, aVar2, dVar);
        this.a = threadPoolExecutorC2;
        this.e = new p(threadPoolExecutorC);
        this.f = dVar;
    }

    public static <T> T b(@NonNull xi1.g<T> gVar) throws InterruptedException {
        com.google.android.gms.common.internal.g.j(gVar, "Task must not be null");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        c cVar = c.a;
        j jVar = new j();
        jVar.a = countDownLatch;
        gVar.b(cVar, jVar);
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        if (gVar.o()) {
            return gVar.k();
        }
        if (gVar.m()) {
            throw new CancellationException("Task is already canceled");
        }
        if (gVar.n()) {
            throw new IllegalStateException(gVar.j());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    public static void d(@NonNull e eVar) {
        eVar.a();
        f fVar = eVar.c;
        com.google.android.gms.common.internal.g.f(fVar.g, "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        eVar.a();
        String str = fVar.b;
        com.google.android.gms.common.internal.g.f(str, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        eVar.a();
        String str2 = fVar.a;
        com.google.android.gms.common.internal.g.f(str2, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        eVar.a();
        com.google.android.gms.common.internal.g.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(Constants.Symbol.COLON));
        eVar.a();
        com.google.android.gms.common.internal.g.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", k.matcher(str2).matches());
    }

    public static void e(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (l == null) {
                    l = new ScheduledThreadPoolExecutor(1, new fi1.a("FirebaseInstanceId"));
                }
                l.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    @Keep
    public static FirebaseInstanceId getInstance(@NonNull e eVar) {
        d(eVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) eVar.b(FirebaseInstanceId.class);
        com.google.android.gms.common.internal.g.j(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public final <T> T a(xi1.g<T> gVar) throws IOException {
        try {
            return (T) xi1.j.b(gVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e);
            }
            if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                synchronized (this) {
                    j.c();
                }
            }
            throw ((IOException) cause);
        }
    }

    public final String c() throws IOException {
        e eVar = this.b;
        String strC = k.c(eVar);
        d(eVar);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        return ((i) a(xi1.j.e(null).i(this.a, new uk1.b(this, strC, CodeInputView.MASK_TEXT)))).a();
    }

    public final String f() {
        try {
            j.d(this.b.d());
            return (String) b(this.f.getId());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    public final String g() {
        e eVar = this.b;
        eVar.a();
        return "[DEFAULT]".equals(eVar.b) ? "" : eVar.d();
    }

    @Nullable
    @Deprecated
    public final String h() {
        d(this.b);
        a.C0039a c0039aI = i(k.c(this.b), CodeInputView.MASK_TEXT);
        if (m(c0039aI)) {
            synchronized (this) {
                if (!this.g) {
                    l(0L);
                }
            }
        }
        if (c0039aI != null) {
            return c0039aI.a;
        }
        int i2 = a.C0039a.e;
        return null;
    }

    @Nullable
    @VisibleForTesting
    public final a.C0039a i(String str, String str2) {
        a.C0039a c0039aA;
        a aVar = j;
        String strG = g();
        synchronized (aVar) {
            c0039aA = a.C0039a.a(aVar.a.getString(a.b(strG, str, str2), null));
        }
        return c0039aA;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000b, B:14:0x001f, B:16:0x0025, B:18:0x0037, B:21:0x003e, B:26:0x0045, B:28:0x0058, B:31:0x005f, B:34:0x0064, B:36:0x006a, B:37:0x006e), top: B:45:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000b, B:14:0x001f, B:16:0x0025, B:18:0x0037, B:21:0x003e, B:26:0x0045, B:28:0x0058, B:31:0x005f, B:34:0x0064, B:36:0x006a, B:37:0x006e), top: B:45:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x006a A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000b, B:14:0x001f, B:16:0x0025, B:18:0x0037, B:21:0x003e, B:26:0x0045, B:28:0x0058, B:31:0x005f, B:34:0x0064, B:36:0x006a, B:37:0x006e), top: B:45:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000b, B:14:0x001f, B:16:0x0025, B:18:0x0037, B:21:0x003e, B:26:0x0045, B:28:0x0058, B:31:0x005f, B:34:0x0064, B:36:0x006a, B:37:0x006e), top: B:45:0x0003 }] */
    @VisibleForTesting
    public final boolean j() {
        int i2;
        List<ResolveInfo> listQueryBroadcastReceivers;
        k kVar = this.c;
        synchronized (kVar) {
            i2 = kVar.e;
            if (i2 == 0) {
                PackageManager packageManager = kVar.a.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    i2 = 0;
                } else if (ei1.i.a()) {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null) {
                        if (ei1.i.a()) {
                            kVar.e = 2;
                            i2 = 2;
                        } else {
                            kVar.e = 1;
                            i2 = 1;
                        }
                    } else if (ei1.i.a()) {
                        kVar.e = 2;
                        i2 = 2;
                    } else {
                        kVar.e = 1;
                        i2 = 1;
                    }
                } else {
                    Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                        Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
                        intent3.setPackage("com.google.android.gms");
                        listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
                        if (listQueryBroadcastReceivers == null && listQueryBroadcastReceivers.size() > 0) {
                            kVar.e = 2;
                            i2 = 2;
                        } else if (ei1.i.a()) {
                            kVar.e = 2;
                            i2 = 2;
                        } else {
                            kVar.e = 1;
                            i2 = 1;
                        }
                    } else {
                        kVar.e = 1;
                        i2 = 1;
                    }
                }
            }
        }
        return i2 != 0;
    }

    public final synchronized void k(boolean z) {
        this.g = z;
    }

    public final synchronized void l(long j2) {
        e(new b(this, Math.min(Math.max(30L, j2 + j2), i)), j2);
        this.g = true;
    }

    public final boolean m(@Nullable a.C0039a c0039a) {
        if (c0039a != null) {
            return System.currentTimeMillis() > c0039a.c + a.C0039a.d || !this.c.a().equals(c0039a.b);
        }
        return true;
    }
}
