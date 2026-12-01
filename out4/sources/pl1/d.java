package pl1;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public boolean b;
    public Object c;
    public Exception d;
    public final Object a = new Object();
    public ArrayList e = new ArrayList();

    public final void a() {
        synchronized (this.a) {
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                try {
                    ((w) it.next()).a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.e = null;
        }
    }

    public final void b(w wVar) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    wVar.a(this);
                } else {
                    this.e.add(wVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.d;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.a) {
            try {
                if (this.d != null) {
                    throw new RuntimeException(this.d);
                }
                obj = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final void e() {
        synchronized (this.a) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0012  */
    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            try {
                if (this.b) {
                    e();
                    if (this.d == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
