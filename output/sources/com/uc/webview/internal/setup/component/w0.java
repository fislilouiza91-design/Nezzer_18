package com.uc.webview.internal.setup.component;

import android.os.Handler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w0 implements d1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f49615l = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49616a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f49620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49622g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f49625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t0 f49626k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f49617b = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f49623h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f49624i = -1;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public w0(r1 r1Var, i0 i0Var) {
        int i12;
        this.f49616a = "U4Pars:DL:" + r1Var.f49592a;
        this.f49618c = r1Var.f49592a;
        this.f49619d = r1Var.f49595d;
        this.f49620e = i0Var.f49512b;
        this.f49621f = r1Var.f49596e;
        int i13 = r1Var.f49593b;
        boolean z12 = k2.a(i0Var.f49519i, "6.0.0.0") >= 0;
        if (i13 != 101 && i13 != 102) {
            if (i13 == 108 || i13 == 109) {
                if (!z12) {
                    i12 = 10;
                }
            } else if (i13 == 1 || i13 == 2) {
                if (!z12) {
                    i12 = 20;
                }
            } else if (i13 != 3) {
                i12 = 4;
                if (i13 == 4) {
                    if (z12) {
                        i12 = 10;
                    } else {
                        i12 = 5;
                    }
                }
            } else if (z12) {
                i12 = 10;
            } else {
                i12 = 5;
            }
            i12 = 45;
        } else if (z12) {
            i12 = 10;
        } else {
            i12 = 5;
        }
        this.f49622g = (int) (((((double) i12) * 1024.0d) / 100.0d) * 1000.0d);
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a() {
        synchronized (this) {
            try {
                this.f49623h = 1;
                Iterator it = this.f49617b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b() {
    }

    public final void c() {
        if (this.f49623h != 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f49623h != 0) {
                    return;
                }
                this.f49623h = 1;
                if (this.f49626k == null) {
                    this.f49626k = new t0(this);
                }
                t0 t0Var = this.f49626k;
                int i12 = this.f49622g;
                Handler handler = k1.f49546a;
                handler.removeCallbacks(t0Var);
                long j12 = i12;
                k2.a(j12);
                handler.postDelayed(t0Var, j12);
                try {
                    v0.a(this, this.f49619d, this.f49620e);
                } catch (Exception e12) {
                    String str = this.f49618c;
                    Object[] objArr = {this.f49619d, e12};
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
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void onProgress(int i12) {
        if (i12 == this.f49624i) {
            return;
        }
        this.f49624i = i12;
        synchronized (this) {
            try {
                Iterator it = this.f49617b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).onProgress(i12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b(int i12) {
        synchronized (this) {
            try {
                this.f49623h = 3;
                this.f49625j = i12;
                Iterator it = this.f49617b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).b(i12);
                }
                this.f49617b.clear();
                k1.f49546a.removeCallbacks(this.f49626k);
                this.f49626k = null;
                this.f49623h = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(g1 g1Var) {
        if (this.f49623h == 2) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f49623h == 2) {
                    return;
                }
                this.f49623h = 2;
                Iterator it = this.f49617b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a(g1Var);
                }
                this.f49617b.clear();
                k1.f49546a.removeCallbacks(this.f49626k);
                this.f49626k = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(int i12) {
        synchronized (this) {
            try {
                this.f49625j = i12;
                this.f49623h = 4;
                Iterator it = this.f49617b.iterator();
                while (it.hasNext()) {
                    ((d1) it.next()).a(i12);
                }
                this.f49617b.clear();
                k1.f49546a.removeCallbacks(this.f49626k);
                this.f49626k = null;
                this.f49623h = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
