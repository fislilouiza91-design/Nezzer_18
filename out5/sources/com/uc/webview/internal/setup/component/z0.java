package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 implements ValueCallback {
    public final HashSet a = new HashSet();
    public final /* synthetic */ b1 b;

    public z0(b1 b1Var) {
        this.b = b1Var;
    }

    public final void a(c1 c1Var) {
        synchronized (this.a) {
            this.a.add(c1Var);
        }
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        a((h1) obj, false);
    }

    public final void a(h1 h1Var, boolean z) {
        Set set;
        synchronized (this) {
            try {
                b1 b1Var = this.b;
                if (b1Var.c != 1) {
                    return;
                }
                boolean z2 = false;
                b1Var.c = 0;
                k1.a.removeCallbacks(b1Var.d);
                synchronized (this.a) {
                    try {
                        if (this.a.isEmpty()) {
                            return;
                        }
                        Set<c1> set2 = (Set) this.a.clone();
                        synchronized (this) {
                            try {
                                for (c1 c1Var : set2) {
                                    c1Var.a(this.b.e, z);
                                    if (!z2 && c1Var.a()) {
                                        z2 = true;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            int i = this.b.e;
                            int i2 = i1.c;
                            int length = i / i2;
                            int[] iArr = i1.d;
                            if (length >= iArr.length) {
                                length = iArr.length - 1;
                                if (i % i2 == 0) {
                                    int i3 = iArr[length];
                                }
                            } else if (i % i2 == 0 && length < iArr.length - 1) {
                                int i4 = iArr[length];
                            }
                            long j = iArr[length];
                            k2.a(j);
                            int i5 = this.b.e;
                            com.uc.webview.base.task.i.a("U4Pars", new y0(this, z), null, j * 1000);
                            return;
                        }
                        synchronized (this.a) {
                            set = (Set) this.a.clone();
                            this.a.clear();
                        }
                        synchronized (this) {
                            try {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    ((c1) it.next()).b();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
