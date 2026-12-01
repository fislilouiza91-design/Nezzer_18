package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final z0 b;
    public boolean g;
    public final Intent h;

    @Nullable
    public e l;

    @Nullable
    public zzbo m;
    public final ArrayList d = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final c1 j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.splitinstall.internal.c1
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f fVar = this.a;
            fVar.b.d("reportBinderDeath", new Object[0]);
            b bVar = (b) fVar.i.get();
            if (bVar != null) {
                fVar.b.d("calling onBinderDied", new Object[0]);
                bVar.zza();
            } else {
                fVar.b.d("%s : Binder has died.", fVar.c);
                for (a1 a1Var : fVar.d) {
                    RemoteException remoteException = new RemoteException(String.valueOf(fVar.c).concat(" : Binder has died."));
                    xi1.h hVar = a1Var.a;
                    if (hVar != null) {
                        hVar.c(remoteException);
                    }
                }
                fVar.d.clear();
            }
            synchronized (fVar.f) {
                fVar.e();
            }
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "SplitInstallService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.splitinstall.internal.c1] */
    public f(Context context, z0 z0Var, Intent intent) {
        this.a = context;
        this.b = z0Var;
        this.h = intent;
    }

    public static void b(f fVar, a1 a1Var) {
        zzbo zzboVar = fVar.m;
        ArrayList<a1> arrayList = fVar.d;
        z0 z0Var = fVar.b;
        if (zzboVar != null || fVar.g) {
            if (!fVar.g) {
                a1Var.run();
                return;
            } else {
                z0Var.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(a1Var);
                return;
            }
        }
        z0Var.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(a1Var);
        e eVar = new e(fVar);
        fVar.l = eVar;
        fVar.g = true;
        if (fVar.a.bindService(fVar.h, eVar, 1)) {
            return;
        }
        z0Var.d("Failed to bind to the service.", new Object[0]);
        fVar.g = false;
        for (a1 a1Var2 : arrayList) {
            zzag zzagVar = new zzag();
            xi1.h hVar = a1Var2.a;
            if (hVar != null) {
                hVar.c(zzagVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(a1 a1Var, @Nullable xi1.h hVar) {
        a().post(new d1(this, a1Var.a, hVar, a1Var));
    }

    public final void d(xi1.h hVar) {
        synchronized (this.f) {
            this.e.remove(hVar);
        }
        a().post(new e1(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xi1.h) it.next()).c(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
