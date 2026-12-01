package com.uc.webview.internal.setup.component;

import android.os.Handler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w0 implements d1 {
    public static final HashMap l = new HashMap();
    public final String a;
    public final String c;
    public final String d;
    public final Object e;
    public final String f;
    public final int g;
    public int j;
    public t0 k;
    public final HashSet b = new HashSet();
    public int h = 0;
    public int i = -1;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public w0(r1 r1Var, i0 i0Var) {
        int i;
        this.a = "U4Pars:DL:" + r1Var.a;
        this.c = r1Var.a;
        this.d = r1Var.d;
        this.e = i0Var.b;
        this.f = r1Var.e;
        int i2 = r1Var.b;
        boolean z = k2.a(i0Var.i, "6.0.0.0") >= 0;
        if (i2 != 101 && i2 != 102) {
            if (i2 == 108 || i2 == 109) {
                if (!z) {
                    i = 10;
                }
            } else if (i2 == 1 || i2 == 2) {
                if (!z) {
                    i = 20;
                }
            } else if (i2 != 3) {
                i = 4;
                if (i2 == 4) {
                    if (z) {
                        i = 10;
                    } else {
                        i = 5;
                    }
                }
            } else if (z) {
                i = 10;
            } else {
                i = 5;
            }
            i = 45;
        } else if (z) {
            i = 10;
        } else {
            i = 5;
        }
        this.g = (int) (((((double) i) * 1024.0d) / 100.0d) * 1000.0d);
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a() {
        synchronized (this) {
            try {
                this.h = 1;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b() {
    }

    public final void c() {
        if (this.h != 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.h != 0) {
                    return;
                }
                this.h = 1;
                if (this.k == null) {
                    this.k = new t0(this);
                }
                t0 t0Var = this.k;
                int i = this.g;
                Handler handler = k1.a;
                handler.removeCallbacks(t0Var);
                long j = i;
                k2.a(j);
                handler.postDelayed(t0Var, j);
                try {
                    v0.a(this, this.d, this.e);
                } catch (Exception e) {
                    String str = this.c;
                    Object[] objArr = {this.d, e};
                    if (!n0.a(5)) {
                        String str2 = String.format(Locale.getDefault(), "DownloadBundle(%s) exception", objArr);
                        Throwable thA = n0.a(objArr);
                        if (thA != null) {
                            n0.a(5, str, str2, thA);
                        } else {
                            n0.a(5, str, str2, null);
                        }
                    }
                    b(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void onProgress(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        synchronized (this) {
            try {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).onProgress(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b(int i) {
        synchronized (this) {
            try {
                this.h = 3;
                this.j = i;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).b(i);
                }
                this.b.clear();
                k1.a.removeCallbacks(this.k);
                this.k = null;
                this.h = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(g1 g1Var) {
        if (this.h == 2) {
            return;
        }
        synchronized (this) {
            try {
                if (this.h == 2) {
                    return;
                }
                this.h = 2;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a(g1Var);
                }
                this.b.clear();
                k1.a.removeCallbacks(this.k);
                this.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(int i) {
        synchronized (this) {
            try {
                this.j = i;
                this.h = 4;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a(i);
                }
                this.b.clear();
                k1.a.removeCallbacks(this.k);
                this.k = null;
                this.h = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
