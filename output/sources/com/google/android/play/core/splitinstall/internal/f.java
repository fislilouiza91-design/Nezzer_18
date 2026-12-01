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

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f46249n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f46251b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f46256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f46257h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public e f46261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public zzbo f46262m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f46253d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet f46254e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f46255f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c1 f46259j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.splitinstall.internal.c1
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f fVar = this.f46236a;
            fVar.f46251b.d("reportBinderDeath", new Object[0]);
            b bVar = (b) fVar.f46258i.get();
            if (bVar != null) {
                fVar.f46251b.d("calling onBinderDied", new Object[0]);
                bVar.zza();
            } else {
                fVar.f46251b.d("%s : Binder has died.", fVar.f46252c);
                for (a1 a1Var : fVar.f46253d) {
                    RemoteException remoteException = new RemoteException(String.valueOf(fVar.f46252c).concat(" : Binder has died."));
                    xi1.h hVar = a1Var.f46230a;
                    if (hVar != null) {
                        hVar.c(remoteException);
                    }
                }
                fVar.f46253d.clear();
            }
            synchronized (fVar.f46255f) {
                fVar.e();
            }
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger f46260k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46252c = "SplitInstallService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f46258i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.splitinstall.internal.c1] */
    public f(Context context, z0 z0Var, Intent intent) {
        this.f46250a = context;
        this.f46251b = z0Var;
        this.f46257h = intent;
    }

    public static void b(f fVar, a1 a1Var) {
        zzbo zzboVar = fVar.f46262m;
        ArrayList<a1> arrayList = fVar.f46253d;
        z0 z0Var = fVar.f46251b;
        if (zzboVar != null || fVar.f46256g) {
            if (!fVar.f46256g) {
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
        fVar.f46261l = eVar;
        fVar.f46256g = true;
        if (fVar.f46250a.bindService(fVar.f46257h, eVar, 1)) {
            return;
        }
        z0Var.d("Failed to bind to the service.", new Object[0]);
        fVar.f46256g = false;
        for (a1 a1Var2 : arrayList) {
            zzag zzagVar = new zzag();
            xi1.h hVar = a1Var2.f46230a;
            if (hVar != null) {
                hVar.c(zzagVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f46249n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f46252c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f46252c, 10);
                    handlerThread.start();
                    map.put(this.f46252c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f46252c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(a1 a1Var, @Nullable xi1.h hVar) {
        a().post(new d1(this, a1Var.f46230a, hVar, a1Var));
    }

    public final void d(xi1.h hVar) {
        synchronized (this.f46255f) {
            this.f46254e.remove(hVar);
        }
        a().post(new e1(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void e() {
        HashSet hashSet = this.f46254e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xi1.h) it.next()).c(new RemoteException(String.valueOf(this.f46252c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
