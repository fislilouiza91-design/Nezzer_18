package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f49639a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f49640b;

    public z0(b1 b1Var) {
        this.f49640b = b1Var;
    }

    public final void a(c1 c1Var) {
        synchronized (this.f49639a) {
            this.f49639a.add(c1Var);
        }
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        a((h1) obj, false);
    }

    public final void a(h1 h1Var, boolean z12) {
        Set set;
        synchronized (this) {
            try {
                b1 b1Var = this.f49640b;
                if (b1Var.f49460c != 1) {
                    return;
                }
                boolean z13 = false;
                b1Var.f49460c = 0;
                k1.f49546a.removeCallbacks(b1Var.f49461d);
                synchronized (this.f49639a) {
                    try {
                        if (this.f49639a.isEmpty()) {
                            return;
                        }
                        Set<c1> set2 = (Set) this.f49639a.clone();
                        synchronized (this) {
                            try {
                                for (c1 c1Var : set2) {
                                    c1Var.a(this.f49640b.f49462e, z12);
                                    if (!z13 && c1Var.a()) {
                                        z13 = true;
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (z13) {
                            int i12 = this.f49640b.f49462e;
                            int i13 = i1.f49524c;
                            int length = i12 / i13;
                            int[] iArr = i1.f49525d;
                            if (length >= iArr.length) {
                                length = iArr.length - 1;
                                if (i12 % i13 == 0) {
                                    int i14 = iArr[length];
                                }
                            } else if (i12 % i13 == 0 && length < iArr.length - 1) {
                                int i15 = iArr[length];
                            }
                            long j12 = iArr[length];
                            k2.a(j12);
                            int i16 = this.f49640b.f49462e;
                            com.uc.webview.base.task.i.a("U4Pars", new y0(this, z12), null, j12 * 1000);
                            return;
                        }
                        synchronized (this.f49639a) {
                            set = (Set) this.f49639a.clone();
                            this.f49639a.clear();
                        }
                        synchronized (this) {
                            try {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    ((c1) it.next()).b();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }
}
