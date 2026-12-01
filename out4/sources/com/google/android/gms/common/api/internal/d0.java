package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 implements com.google.android.gms.common.api.e.a, com.google.android.gms.common.api.e.b {

    @NotOnlyInitialized
    public final com.google.android.gms.common.api.a.f b;
    public final b c;
    public final s d;
    public final int g;

    @Nullable
    public final zact h;
    public boolean i;
    public final /* synthetic */ g m;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList j = new ArrayList();

    @Nullable
    public ConnectionResult k = null;
    public int l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public d0(g gVar, com.google.android.gms.common.api.d dVar) {
        this.m = gVar;
        Looper looper = gVar.n.getLooper();
        com.google.android.gms.common.internal.c.a aVarA = dVar.a();
        com.google.android.gms.common.internal.c cVar = new com.google.android.gms.common.internal.c(aVarA.a, aVarA.b, aVarA.c, aVarA.d);
        com.google.android.gms.common.api.a.AbstractC0023a abstractC0023a = dVar.c.a;
        com.google.android.gms.common.internal.g.i(abstractC0023a);
        com.google.android.gms.common.api.a.f fVarA = abstractC0023a.a(dVar.a, looper, cVar, dVar.d, this, this);
        String str = dVar.b;
        if (str != null && (fVarA instanceof com.google.android.gms.common.internal.b)) {
            ((com.google.android.gms.common.internal.b) fVarA).s = str;
        }
        if (str != null && (fVarA instanceof k)) {
            ((k) fVarA).getClass();
        }
        this.b = fVarA;
        this.c = dVar.e;
        this.d = new s();
        this.g = dVar.g;
        if (!fVarA.e()) {
            this.h = null;
            return;
        }
        Context context = gVar.e;
        mi1.e eVar = gVar.n;
        com.google.android.gms.common.internal.c.a aVarA2 = dVar.a();
        this.h = new zact(context, eVar, new com.google.android.gms.common.internal.c(aVarA2.a, aVarA2.b, aVarA2.c, aVarA2.d));
    }

    @WorkerThread
    public final void a(ConnectionResult connectionResult) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        x0 x0Var = (x0) it.next();
        if (com.google.android.gms.common.internal.f.a(connectionResult, ConnectionResult.RESULT_SUCCESS)) {
            this.b.b();
        }
        x0Var.getClass();
        throw null;
    }

    @WorkerThread
    public final void b(Status status) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        c(status, null, false);
    }

    @WorkerThread
    public final void c(@Nullable Status status, @Nullable RuntimeException runtimeException, boolean z) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            if (!z || w0Var.a == 2) {
                if (status != null) {
                    w0Var.a(status);
                } else {
                    w0Var.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    @WorkerThread
    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w0 w0Var = (w0) arrayList.get(i);
            if (!this.b.isConnected()) {
                return;
            }
            if (h(w0Var)) {
                linkedList.remove(w0Var);
            }
        }
    }

    @WorkerThread
    public final void e() {
        g gVar = this.m;
        com.google.android.gms.common.internal.g.c(gVar.n);
        this.k = null;
        a(ConnectionResult.RESULT_SUCCESS);
        if (this.i) {
            mi1.e eVar = gVar.n;
            b bVar = this.c;
            eVar.removeMessages(11, bVar);
            gVar.n.removeMessages(9, bVar);
            this.i = false;
        }
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            ((n0) it.next()).getClass();
            throw null;
        }
        d();
        g();
    }

    @WorkerThread
    public final void f(int i) {
        g gVar = this.m;
        com.google.android.gms.common.internal.g.c(gVar.n);
        this.k = null;
        this.i = true;
        String strL = this.b.l();
        s sVar = this.d;
        sVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strL != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strL);
        }
        sVar.a(new Status(20, sb.toString()), true);
        mi1.e eVar = gVar.n;
        b bVar = this.c;
        eVar.sendMessageDelayed(Message.obtain(eVar, 9, bVar), 5000L);
        mi1.e eVar2 = gVar.n;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 11, bVar), 120000L);
        gVar.g.a.clear();
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            ((n0) it.next()).getClass();
            throw null;
        }
    }

    public final void g() {
        g gVar = this.m;
        mi1.e eVar = gVar.n;
        b bVar = this.c;
        eVar.removeMessages(12, bVar);
        mi1.e eVar2 = gVar.n;
        eVar2.sendMessageDelayed(eVar2.obtainMessage(12, bVar), gVar.a);
    }

    @WorkerThread
    public final boolean h(w0 w0Var) {
        Feature feature;
        if (w0Var instanceof j0) {
            j0 j0Var = (j0) w0Var;
            Feature[] featureArrG = j0Var.g(this);
            if (featureArrG == null || featureArrG.length == 0) {
                feature = null;
                break;
            }
            Feature[] featureArrK = this.b.k();
            if (featureArrK == null) {
                featureArrK = new Feature[0];
            }
            androidx.collection.a aVar = new androidx.collection.a(featureArrK.length);
            for (Feature feature2 : featureArrK) {
                aVar.put(feature2.getName(), Long.valueOf(feature2.getVersion()));
            }
            int length = featureArrG.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    feature = null;
                    break;
                }
                feature = featureArrG[i];
                Long l = (Long) aVar.get(feature.getName());
                if (l == null || l.longValue() < feature.getVersion()) {
                    break;
                }
                i++;
            }
            if (feature != null) {
                this.b.getClass();
                feature.getName();
                feature.getVersion();
                if (!this.m.o || !j0Var.f(this)) {
                    j0Var.b(new UnsupportedApiCallException(feature));
                    return true;
                }
                e0 e0Var = new e0(this.c, feature);
                int iIndexOf = this.j.indexOf(e0Var);
                if (iIndexOf >= 0) {
                    e0 e0Var2 = (e0) this.j.get(iIndexOf);
                    this.m.n.removeMessages(15, e0Var2);
                    mi1.e eVar = this.m.n;
                    eVar.sendMessageDelayed(Message.obtain(eVar, 15, e0Var2), 5000L);
                } else {
                    this.j.add(e0Var);
                    mi1.e eVar2 = this.m.n;
                    eVar2.sendMessageDelayed(Message.obtain(eVar2, 15, e0Var), 5000L);
                    mi1.e eVar3 = this.m.n;
                    eVar3.sendMessageDelayed(Message.obtain(eVar3, 16, e0Var), 120000L);
                    ConnectionResult connectionResult = new ConnectionResult(2, null);
                    if (!i(connectionResult)) {
                        this.m.d(connectionResult, this.g);
                    }
                }
                return false;
            }
            com.google.android.gms.common.api.a.f fVar = this.b;
            w0Var.d(this.d, fVar.e());
            try {
                w0Var.c(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                fVar.a("DeadObjectException thrown while running ApiCallRunner.");
            }
        } else {
            com.google.android.gms.common.api.a.f fVar2 = this.b;
            w0Var.d(this.d, fVar2.e());
            try {
                w0Var.c(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                fVar2.a("DeadObjectException thrown while running ApiCallRunner.");
            }
        }
        return true;
    }

    @WorkerThread
    public final boolean i(@NonNull ConnectionResult connectionResult) {
        AtomicReference atomicReference;
        synchronized (g.r) {
            try {
                g gVar = this.m;
                if (gVar.k == null || !gVar.l.contains(this.c)) {
                    return false;
                }
                t tVar = this.m.k;
                int i = this.g;
                tVar.getClass();
                y0 y0Var = new y0(connectionResult, i);
                loop0: do {
                    atomicReference = tVar.c;
                    do {
                        if (atomicReference.compareAndSet(null, y0Var)) {
                            tVar.d.post(new a1(tVar, y0Var));
                            break loop0;
                        }
                    } while (atomicReference.get() == null);
                } while (atomicReference.get() == null);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final boolean j(boolean z) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        com.google.android.gms.common.api.a.f fVar = this.b;
        if (!fVar.isConnected() || !this.f.isEmpty()) {
            return false;
        }
        s sVar = this.d;
        if (sVar.a.isEmpty() && sVar.b.isEmpty()) {
            fVar.a("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        g();
        return false;
    }

    @WorkerThread
    public final void k() {
        g gVar = this.m;
        com.google.android.gms.common.internal.g.c(gVar.n);
        com.google.android.gms.common.api.a.f fVar = this.b;
        if (fVar.isConnected() || fVar.isConnecting()) {
            return;
        }
        try {
            com.google.android.gms.common.internal.t tVar = gVar.g;
            Context context = gVar.e;
            tVar.getClass();
            com.google.android.gms.common.internal.g.i(context);
            int iB = 0;
            if (fVar.d()) {
                int iJ = fVar.j();
                SparseIntArray sparseIntArray = tVar.a;
                int i = sparseIntArray.get(iJ, -1);
                if (i != -1) {
                    iB = i;
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= sparseIntArray.size()) {
                            iB = -1;
                            break;
                        }
                        int iKeyAt = sparseIntArray.keyAt(i2);
                        if (iKeyAt > iJ && sparseIntArray.get(iKeyAt) == 0) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iB == -1) {
                        iB = tVar.b.b(iJ, context);
                    }
                    sparseIntArray.put(iJ, iB);
                }
            }
            if (iB != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iB, null);
                connectionResult.toString();
                m(connectionResult, null);
                return;
            }
            g0 g0Var = new g0(gVar, fVar, this.c);
            if (fVar.e()) {
                zact zactVar = this.h;
                com.google.android.gms.common.internal.g.i(zactVar);
                zactVar.zae(g0Var);
            }
            try {
                fVar.c(g0Var);
            } catch (SecurityException e) {
                m(new ConnectionResult(10), e);
            }
        } catch (IllegalStateException e2) {
            m(new ConnectionResult(10), e2);
        }
    }

    @WorkerThread
    public final void l(w0 w0Var) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        boolean zIsConnected = this.b.isConnected();
        LinkedList linkedList = this.a;
        if (zIsConnected) {
            if (h(w0Var)) {
                g();
                return;
            } else {
                linkedList.add(w0Var);
                return;
            }
        }
        linkedList.add(w0Var);
        ConnectionResult connectionResult = this.k;
        if (connectionResult == null || !connectionResult.hasResolution()) {
            k();
        } else {
            m(this.k, null);
        }
    }

    @WorkerThread
    public final void m(@NonNull ConnectionResult connectionResult, @Nullable RuntimeException runtimeException) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        zact zactVar = this.h;
        if (zactVar != null) {
            zactVar.zaf();
        }
        com.google.android.gms.common.internal.g.c(this.m.n);
        this.k = null;
        this.m.g.a.clear();
        a(connectionResult);
        if ((this.b instanceof com.google.android.gms.common.internal.service.d) && connectionResult.getErrorCode() != 24) {
            g gVar = this.m;
            gVar.b = true;
            mi1.e eVar = gVar.n;
            eVar.sendMessageDelayed(eVar.obtainMessage(19), 300000L);
        }
        if (connectionResult.getErrorCode() == 4) {
            b(g.q);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = connectionResult;
            return;
        }
        if (runtimeException != null) {
            com.google.android.gms.common.internal.g.c(this.m.n);
            c(null, runtimeException, false);
            return;
        }
        if (!this.m.o) {
            b(g.e(this.c, connectionResult));
            return;
        }
        c(g.e(this.c, connectionResult), null, true);
        if (this.a.isEmpty() || i(connectionResult) || this.m.d(connectionResult, this.g)) {
            return;
        }
        if (connectionResult.getErrorCode() == 18) {
            this.i = true;
        }
        if (!this.i) {
            b(g.e(this.c, connectionResult));
            return;
        }
        g gVar2 = this.m;
        b bVar = this.c;
        mi1.e eVar2 = gVar2.n;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 9, bVar), 5000L);
    }

    @WorkerThread
    public final void n(@NonNull ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.g.c(this.m.n);
        com.google.android.gms.common.api.a.f fVar = this.b;
        fVar.a("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        m(connectionResult, null);
    }

    @WorkerThread
    public final void o() {
        com.google.android.gms.common.internal.g.c(this.m.n);
        Status status = g.p;
        b(status);
        s sVar = this.d;
        sVar.getClass();
        sVar.a(status, false);
        for (j.a aVar : (j.a[]) this.f.keySet().toArray(new j.a[0])) {
            l(new v0(aVar, new xi1.h()));
        }
        a(new ConnectionResult(4));
        com.google.android.gms.common.api.a.f fVar = this.b;
        if (fVar.isConnected()) {
            fVar.i(new c0(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(@Nullable Bundle bundle) {
        Looper looperMyLooper = Looper.myLooper();
        g gVar = this.m;
        if (looperMyLooper == gVar.n.getLooper()) {
            e();
        } else {
            gVar.n.post(new z(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.l
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        m(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
        Looper looperMyLooper = Looper.myLooper();
        g gVar = this.m;
        if (looperMyLooper == gVar.n.getLooper()) {
            f(i);
        } else {
            gVar.n.post(new a0(this, i));
        }
    }
}
