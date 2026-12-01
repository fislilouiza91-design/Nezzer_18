package tj1;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.play.core.appupdate.internal.zzf;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final i b;
    public boolean g;
    public final Intent h;

    @Nullable
    public r l;

    @Nullable
    public zzf m;
    public final ArrayList d = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final l j = new IBinder.DeathRecipient() { // from class: tj1.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            s sVar = this.a;
            sVar.b.c("reportBinderDeath", new Object[0]);
            o oVar = (o) sVar.i.get();
            if (oVar != null) {
                sVar.b.c("calling onBinderDied", new Object[0]);
                oVar.zza();
            } else {
                sVar.b.c("%s : Binder has died.", sVar.c);
                for (j jVar : sVar.d) {
                    RemoteException remoteException = new RemoteException(String.valueOf(sVar.c).concat(" : Binder has died."));
                    xi1.h hVar = jVar.a;
                    if (hVar != null) {
                        hVar.c(remoteException);
                    }
                }
                sVar.d.clear();
            }
            synchronized (sVar.f) {
                sVar.d();
            }
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "AppUpdateService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [tj1.l] */
    public s(Context context, i iVar, Intent intent) {
        this.a = context;
        this.b = iVar;
        this.h = intent;
    }

    public static void b(s sVar, j jVar) {
        zzf zzfVar = sVar.m;
        ArrayList<j> arrayList = sVar.d;
        i iVar = sVar.b;
        if (zzfVar != null || sVar.g) {
            if (!sVar.g) {
                jVar.run();
                return;
            } else {
                iVar.c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(jVar);
                return;
            }
        }
        iVar.c("Initiate binding to the service.", new Object[0]);
        arrayList.add(jVar);
        r rVar = new r(sVar);
        sVar.l = rVar;
        sVar.g = true;
        if (sVar.a.bindService(sVar.h, rVar, 1)) {
            return;
        }
        iVar.c("Failed to bind to the service.", new Object[0]);
        sVar.g = false;
        for (j jVar2 : arrayList) {
            zzy zzyVar = new zzy();
            xi1.h hVar = jVar2.a;
            if (hVar != null) {
                hVar.c(zzyVar);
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

    public final void c(xi1.h hVar) {
        synchronized (this.f) {
            this.e.remove(hVar);
        }
        a().post(new n(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xi1.h) it.next()).c(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
