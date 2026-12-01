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

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f69378n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f69379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f69380b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f69385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f69386h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public r f69390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public zzf f69391m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f69382d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet f69383e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f69384f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f69388j = new IBinder.DeathRecipient() { // from class: tj1.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            s sVar = this.f69369a;
            sVar.f69380b.c("reportBinderDeath", new Object[0]);
            o oVar = (o) sVar.f69387i.get();
            if (oVar != null) {
                sVar.f69380b.c("calling onBinderDied", new Object[0]);
                oVar.zza();
            } else {
                sVar.f69380b.c("%s : Binder has died.", sVar.f69381c);
                for (j jVar : sVar.f69382d) {
                    RemoteException remoteException = new RemoteException(String.valueOf(sVar.f69381c).concat(" : Binder has died."));
                    xi1.h hVar = jVar.f69366a;
                    if (hVar != null) {
                        hVar.c(remoteException);
                    }
                }
                sVar.f69382d.clear();
            }
            synchronized (sVar.f69384f) {
                sVar.d();
            }
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger f69389k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69381c = "AppUpdateService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f69387i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [tj1.l] */
    public s(Context context, i iVar, Intent intent) {
        this.f69379a = context;
        this.f69380b = iVar;
        this.f69386h = intent;
    }

    public static void b(s sVar, j jVar) {
        zzf zzfVar = sVar.f69391m;
        ArrayList<j> arrayList = sVar.f69382d;
        i iVar = sVar.f69380b;
        if (zzfVar != null || sVar.f69385g) {
            if (!sVar.f69385g) {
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
        sVar.f69390l = rVar;
        sVar.f69385g = true;
        if (sVar.f69379a.bindService(sVar.f69386h, rVar, 1)) {
            return;
        }
        iVar.c("Failed to bind to the service.", new Object[0]);
        sVar.f69385g = false;
        for (j jVar2 : arrayList) {
            zzy zzyVar = new zzy();
            xi1.h hVar = jVar2.f69366a;
            if (hVar != null) {
                hVar.c(zzyVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f69378n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f69381c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f69381c, 10);
                    handlerThread.start();
                    map.put(this.f69381c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f69381c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(xi1.h hVar) {
        synchronized (this.f69384f) {
            this.f69383e.remove(hVar);
        }
        a().post(new n(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void d() {
        HashSet hashSet = this.f69383e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((xi1.h) it.next()).c(new RemoteException(String.valueOf(this.f69381c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
