package wl1;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<TResult> extends vl1.f<TResult> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f72224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TResult f72225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Exception f72226d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f72223a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f72227e = new ArrayList();

    @Override // vl1.f
    public final Exception a() {
        Exception exc;
        synchronized (this.f72223a) {
            exc = this.f72226d;
        }
        return exc;
    }

    @Override // vl1.f
    public final TResult b() {
        TResult tresult;
        synchronized (this.f72223a) {
            try {
                if (this.f72226d != null) {
                    throw new RuntimeException(this.f72226d);
                }
                tresult = this.f72225c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tresult;
    }

    @Override // vl1.f
    public final boolean c() {
        boolean z12;
        synchronized (this.f72223a) {
            z12 = this.f72224b;
        }
        return z12;
    }

    @Override // vl1.f
    public final boolean d() {
        boolean z12;
        synchronized (this.f72223a) {
            try {
                z12 = this.f72224b && this.f72226d == null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    public final void e(vl1.b bVar) {
        boolean zC;
        synchronized (this.f72223a) {
            try {
                zC = c();
                if (!zC) {
                    this.f72227e.add(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zC) {
            bVar.a(this);
        }
    }

    public final void f() {
        synchronized (this.f72223a) {
            try {
                Iterator it = this.f72227e.iterator();
                while (it.hasNext()) {
                    try {
                        try {
                            ((vl1.b) it.next()).a(this);
                        } catch (RuntimeException e12) {
                            throw e12;
                        }
                    } catch (Exception e13) {
                        throw new RuntimeException(e13);
                    }
                }
                this.f72227e = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
