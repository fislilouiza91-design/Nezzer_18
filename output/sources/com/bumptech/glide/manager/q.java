package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile q f41807d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f41808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final HashSet f41809b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f41810c;

    public class a implements uf1.g<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f41811a;

        public a(Context context) {
            this.f41811a = context;
        }

        @Override // uf1.g
        public final ConnectivityManager get() {
            return (ConnectivityManager) this.f41811a.getSystemService("connectivity");
        }
    }

    public class b implements com.bumptech.glide.manager.b.a {
        public b() {
        }

        @Override // com.bumptech.glide.manager.b.a
        public final void a(boolean z12) {
            ArrayList arrayList;
            uf1.m.a();
            synchronized (q.this) {
                arrayList = new ArrayList(q.this.f41809b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.manager.b.a) it.next()).a(z12);
            }
        }
    }

    public interface c {
        boolean register();

        void unregister();
    }

    @RequiresApi(24)
    public static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f41813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f41814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final uf1.f f41815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f41816d = new a();

        public class a extends ConnectivityManager.NetworkCallback {
            public a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(@NonNull Network network) {
                uf1.m.j(new s(this, true));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(@NonNull Network network) {
                uf1.m.j(new s(this, false));
            }
        }

        public d(uf1.f fVar, b bVar) {
            this.f41815c = fVar;
            this.f41814b = bVar;
        }

        @Override // com.bumptech.glide.manager.q.c
        @SuppressLint({"MissingPermission"})
        public final boolean register() {
            uf1.f fVar = this.f41815c;
            this.f41813a = ((ConnectivityManager) fVar.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) fVar.get()).registerDefaultNetworkCallback(this.f41816d);
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.q.c
        public final void unregister() {
            ((ConnectivityManager) this.f41815c.get()).unregisterNetworkCallback(this.f41816d);
        }
    }

    public static final class e implements c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Executor f41818g = AsyncTask.SERIAL_EXECUTOR;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f41819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f41820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final uf1.f f41821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f41822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f41823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a f41824f = new a();

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(@NonNull Context context, Intent intent) {
                e eVar = e.this;
                eVar.getClass();
                e.f41818g.execute(new t(eVar));
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                eVar.f41822d = eVar.a();
                try {
                    e eVar2 = e.this;
                    eVar2.f41819a.registerReceiver(eVar2.f41824f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f41823e = true;
                } catch (SecurityException unused) {
                    e.this.f41823e = false;
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (e.this.f41823e) {
                    e.this.f41823e = false;
                    e eVar = e.this;
                    eVar.f41819a.unregisterReceiver(eVar.f41824f);
                }
            }
        }

        public e(Context context, uf1.f fVar, b bVar) {
            this.f41819a = context.getApplicationContext();
            this.f41821c = fVar;
            this.f41820b = bVar;
        }

        @SuppressLint({"MissingPermission"})
        public final boolean a() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f41821c.get()).getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException unused) {
                return true;
            }
        }

        @Override // com.bumptech.glide.manager.q.c
        public final boolean register() {
            f41818g.execute(new b());
            return true;
        }

        @Override // com.bumptech.glide.manager.q.c
        public final void unregister() {
            f41818g.execute(new c());
        }
    }

    public q(@NonNull Context context) {
        uf1.f fVar = new uf1.f(new a(context));
        b bVar = new b();
        this.f41808a = Build.VERSION.SDK_INT >= 24 ? new d(fVar, bVar) : new e(context, fVar, bVar);
    }

    public static q a(@NonNull Context context) {
        if (f41807d == null) {
            synchronized (q.class) {
                try {
                    if (f41807d == null) {
                        f41807d = new q(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f41807d;
    }
}
