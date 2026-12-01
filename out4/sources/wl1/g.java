package wl1;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<TResult> extends vl1.f<TResult> {
    public boolean b;
    public TResult c;
    public Exception d;
    public final Object a = new Object();
    public ArrayList e = new ArrayList();

    @Override // vl1.f
    public final Exception a() {
        Exception exc;
        synchronized (this.a) {
            exc = this.d;
        }
        return exc;
    }

    @Override // vl1.f
    public final TResult b() {
        TResult tresult;
        synchronized (this.a) {
            try {
                if (this.d != null) {
                    throw new RuntimeException(this.d);
                }
                tresult = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tresult;
    }

    @Override // vl1.f
    public final boolean c() {
        boolean z;
        synchronized (this.a) {
            z = this.b;
        }
        return z;
    }

    @Override // vl1.f
    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            try {
                z = this.b && this.d == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void e(vl1.b bVar) {
        boolean zC;
        synchronized (this.a) {
            try {
                zC = c();
                if (!zC) {
                    this.e.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zC) {
            bVar.a(this);
        }
    }

    public final void f() {
        synchronized (this.a) {
            try {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    try {
                        try {
                            ((vl1.b) it.next()).a(this);
                        } catch (RuntimeException e) {
                            throw e;
                        }
                    } catch (Exception e2) {
                        throw new RuntimeException(e2);
                    }
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
