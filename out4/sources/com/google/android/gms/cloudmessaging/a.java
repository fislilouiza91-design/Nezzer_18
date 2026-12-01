package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static int h;
    public static PendingIntent i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    public final Context b;
    public final s c;
    public final ScheduledThreadPoolExecutor d;
    public Messenger f;
    public zzd g;

    @GuardedBy("responseCallbacks")
    public final androidx.collection.h<String, xi1.h<Bundle>> a = new androidx.collection.h<>();
    public final Messenger e = new Messenger(new c(this, Looper.getMainLooper()));

    public a(@NonNull Context context) {
        this.b = context;
        this.c = new s(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    public static synchronized String c() {
        int i2;
        i2 = h;
        h = i2 + 1;
        return Integer.toString(i2);
    }

    public static synchronized void d(Context context, Intent intent) {
        try {
            if (i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                i = PendingIntent.getBroadcast(context, 0, intent2, ni1.a.a);
            }
            intent.putExtra("app", i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    public final xi1.g<Bundle> a(@NonNull final Bundle bundle) {
        int i2;
        PackageInfo packageInfoB;
        s sVar = this.c;
        synchronized (sVar) {
            if (sVar.b == 0) {
                try {
                    packageInfoB = gi1.c.a(sVar.a).b(0, "com.google.android.gms");
                } catch (PackageManager.NameNotFoundException e) {
                    new StringBuilder(String.valueOf(e).length() + 23);
                    packageInfoB = null;
                }
                if (packageInfoB != null) {
                    sVar.b = packageInfoB.versionCode;
                }
            }
            i2 = sVar.b;
        }
        if (i2 < 12000000) {
            return this.c.a() != 0 ? b(bundle).i(y.a, new xi1.a() { // from class: com.google.android.gms.cloudmessaging.t
                @Override // xi1.a
                public final Object a(xi1.g gVar) {
                    Bundle bundle2;
                    a aVar = this.a;
                    aVar.getClass();
                    return (gVar.o() && (bundle2 = (Bundle) gVar.k()) != null && bundle2.containsKey("google.messenger")) ? aVar.b(bundle).p(y.a, w.a) : gVar;
                }
            }) : xi1.j.d(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        r rVarA = r.a(this.b);
        return rVarA.c(new q(rVarA.b(), 1, bundle)).h(y.a, u.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    @AnyThread
    public final b0 b(Bundle bundle) {
        final String strC = c();
        final xi1.h hVar = new xi1.h();
        synchronized (this.a) {
            this.a.put(strC, hVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.a() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        d(this.b, intent);
        intent.putExtra("kid", b.b.a("|ID|", strC, "|", new StringBuilder(String.valueOf(strC).length() + 5)));
        if (Log.isLoggable("Rpc", 3)) {
            new StringBuilder(String.valueOf(intent.getExtras()).length() + 8);
        }
        intent.putExtra("google.messenger", this.e);
        if (this.f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.g.zzb(messageObtain);
                }
            } catch (RemoteException unused) {
                if (this.c.a() == 2) {
                    this.b.sendBroadcast(intent);
                } else {
                    this.b.startService(intent);
                }
            }
        } else if (this.c.a() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.x
            @Override // java.lang.Runnable
            public final void run() {
                hVar.c(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        hVar.a.b(y.a, new xi1.c() { // from class: com.google.android.gms.cloudmessaging.v
            @Override // xi1.c
            public final void a(xi1.g gVar) {
                a aVar = this.a;
                String str = strC;
                ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                synchronized (aVar.a) {
                    aVar.a.remove(str);
                }
                scheduledFuture.cancel(false);
            }
        });
        return hVar.a;
    }

    public final void e(@Nullable Bundle bundle, String str) {
        synchronized (this.a) {
            try {
                xi1.h hVar = (xi1.h) this.a.remove(str);
                if (hVar != null) {
                    hVar.b(bundle);
                    return;
                }
                String strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    "Missing callback for ".concat(strValueOf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
