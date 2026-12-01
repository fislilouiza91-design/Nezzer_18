package com.google.android.gms.cloudmessaging;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.ali.alihadeviceevaluator.network.RemoteDeviceManager;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements ServiceConnection {
    public n c;
    public final /* synthetic */ r f;

    @GuardedBy("this")
    public int a = 0;
    public final Messenger b = new Messenger(new ni1.b(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.g
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            m mVar = this.a;
            int i = message.arg1;
            synchronized (mVar) {
                try {
                    p<?> pVar = mVar.e.get(i);
                    if (pVar == null) {
                        return true;
                    }
                    mVar.e.remove(i);
                    mVar.c();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        pVar.c(new zzq(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    pVar.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));

    @GuardedBy("this")
    public final ArrayDeque d = new ArrayDeque();

    @GuardedBy("this")
    public final SparseArray<p<?>> e = new SparseArray<>();

    public m(r rVar) {
        this.f = rVar;
    }

    public final synchronized void a(int i, @Nullable String str) {
        b(i, str, null);
    }

    public final synchronized void b(int i, @Nullable String str, @Nullable SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String strValueOf = String.valueOf(str);
                if (strValueOf.length() != 0) {
                    "Disconnected: ".concat(strValueOf);
                }
            }
            int i2 = this.a;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            this.a = 4;
            com.google.android.gms.common.stats.b.b().c(this.f.a, this);
            zzq zzqVar = new zzq(i, str, securityException);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((p) it.next()).c(zzqVar);
            }
            this.d.clear();
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                this.e.valueAt(i3).c(zzqVar);
            }
            this.e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            this.a = 3;
            com.google.android.gms.common.stats.b.b().c(this.f.a, this);
        }
    }

    public final synchronized boolean d(p<?> pVar) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(pVar);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(pVar);
            this.f.b.execute(new i(this, 0));
            return true;
        }
        this.d.add(pVar);
        if (this.a != 0) {
            throw new IllegalStateException();
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (com.google.android.gms.common.stats.b.b().a(this.f.a, intent, this, 1)) {
                final int i2 = 0;
                this.f.b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                m mVar = (m) this;
                                synchronized (mVar) {
                                    if (mVar.a == 1) {
                                        mVar.a(1, "Timed out while binding");
                                    }
                                    break;
                                }
                                return;
                            default:
                                g7.b bVar = (g7.b) this;
                                if (g7.b.c() || bVar.c) {
                                    return;
                                }
                                new RemoteDeviceManager(bVar).fetchData(bVar.b());
                                bVar.c = true;
                                return;
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f.b.execute(new k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        final int i = 0;
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.h
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        ((m) this).a(2, "Service disconnected");
                        return;
                    default:
                        Application application = (Application) this;
                        if (ol.i.f == null && application != null) {
                            synchronized (ol.i.class) {
                                try {
                                    if (ol.i.f == null) {
                                        ol.i.f = new ol.i(application);
                                    }
                                    ol.i iVar = ol.i.f;
                                    iVar.getClass();
                                    try {
                                        iVar.c.listen(iVar.d, 64);
                                        iVar.a.registerReceiver(iVar.b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                    } catch (Throwable th) {
                                        th.toString();
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                                break;
                            }
                        }
                        Application application2 = (Application) this;
                        if (com.alibaba.sdk.android.media.utils.a.a.compareAndSet(false, true)) {
                            try {
                                String str = Build.MODEL;
                                String strReplace = str == null ? "" : str.replace(" ", "_");
                                com.alibaba.sdk.android.media.utils.a.b = "ALIMEDIASDK_Android_TAE/4.2.0 (Android " + Build.VERSION.RELEASE + "; Model " + strReplace + ";";
                                StringBuilder sb = new StringBuilder();
                                sb.append(com.alibaba.sdk.android.media.utils.a.b);
                                sb.append(" Net %s)");
                                com.alibaba.sdk.android.media.utils.a.b = sb.toString();
                            } catch (Exception e) {
                                ol.g.b(e);
                            }
                            try {
                                Class.forName("android.net.http.HttpResponseCache").getMethod("install", File.class, Long.TYPE).invoke(null, new File(application2.getApplicationContext().getCacheDir(), "mediahttp"), 10485760);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        return;
                }
            }
        });
    }
}
