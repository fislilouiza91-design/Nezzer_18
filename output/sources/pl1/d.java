package pl1;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f65798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f65799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Exception f65800d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f65797a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f65801e = new ArrayList();

    public final void a() {
        synchronized (this.f65797a) {
            Iterator it = this.f65801e.iterator();
            while (it.hasNext()) {
                try {
                    ((w) it.next()).a(this);
                } catch (RuntimeException e12) {
                    throw e12;
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
            }
            this.f65801e = null;
        }
    }

    public final void b(w wVar) {
        synchronized (this.f65797a) {
            try {
                if (this.f65798b) {
                    wVar.a(this);
                } else {
                    this.f65801e.add(wVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.f65797a) {
            exc = this.f65800d;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.f65797a) {
            try {
                if (this.f65800d != null) {
                    throw new RuntimeException(this.f65800d);
                }
                obj = this.f65799c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    public final void e() {
        synchronized (this.f65797a) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012  */
    public final boolean f() {
        boolean z12;
        synchronized (this.f65797a) {
            try {
                if (this.f65798b) {
                    e();
                    if (this.f65800d == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }
}
