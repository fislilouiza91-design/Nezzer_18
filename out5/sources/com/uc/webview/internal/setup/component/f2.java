package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.ICoreVersion;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f2 implements c1 {
    public boolean a;
    public final /* synthetic */ i2 b;

    public f2(i2 i2Var) {
        this.b = i2Var;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final boolean a(int i) {
        if (c()) {
            return true;
        }
        t tVar = new t("", Integer.toString(i));
        tVar.a[5] = Long.toString(1L);
        this.b.c.a(-451, tVar);
        return false;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final void b() {
        if (c()) {
            return;
        }
        this.a = true;
        int iA = i2.a(this.b);
        if (iA != 0) {
            i2 i2Var = this.b;
            i2Var.c.a(-148, new c0(i2Var.a(), iA));
        }
    }

    public final boolean c() {
        i2 i2Var = this.b;
        return i2Var.k || i2Var.b || this.a;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final boolean a(int i, boolean z) {
        boolean z2;
        boolean z3;
        String strVersion;
        int i2;
        l1 l1Var;
        if (c()) {
            return true;
        }
        i2 i2Var = this.b;
        HashMap mapA = i1.a();
        int i3 = 0;
        if (i2Var.k) {
            z2 = true;
        } else {
            if (mapA != null && !mapA.isEmpty()) {
                Iterator it = mapA.keySet().iterator();
                boolean z4 = false;
                while (it.hasNext()) {
                    f1 f1Var = (f1) mapA.get((String) it.next());
                    if (!i2Var.b && f1Var != null) {
                        if (TextUtils.isEmpty(f1Var.d)) {
                            for (c2 c2Var : i2Var.d) {
                                l1 l1VarA = c2Var.a(f1Var.b);
                                if (l1VarA != null) {
                                    i2Var.c.a(-407, new v(l1VarA.a, l1VarA.c));
                                    break;
                                }
                            }
                        } else {
                            i0 i0Var = new i0(f1Var.d);
                            for (c2 c2Var2 : i2Var.d) {
                                l1 l1VarA2 = c2Var2.a(f1Var.b);
                                if (l1VarA2 != null) {
                                    if (!i0Var.e.equals(f1Var.b)) {
                                        j0 j0Var = i2Var.c;
                                        String str = f1Var.d;
                                        v vVar = new v(l1VarA2.a, l1VarA2.c);
                                        vVar.a[5] = str;
                                        j0Var.a(-408, vVar);
                                        break;
                                    }
                                    int iA = l1VarA2.a(i2Var.a, i0Var, i2Var.c);
                                    if (iA != 1 && iA != 2) {
                                        break;
                                    }
                                    i0 i0Var2 = l1VarA2.c;
                                    i0Var2.b = f1Var.a;
                                    i2Var.c.a(iA == 1 ? -279 : -280, new v(l1VarA2.a, i0Var2));
                                    if (!c2Var2.a(1, i2Var.f, i2Var.c)) {
                                        break;
                                    }
                                    z4 = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (z4) {
                    if (!i2.n && i2Var.j != null) {
                        throw new AssertionError();
                    }
                    String str2 = null;
                    for (c2 c2Var3 : i2Var.d) {
                        if (c2Var3.a() && k2.a(c2Var3.c.c.i, str2) > 0) {
                            str2 = c2Var3.c.c.i;
                        }
                    }
                    if (str2 != null) {
                        for (c2 c2Var4 : i2Var.d) {
                            if (c2Var4.a() && str2.equals(c2Var4.c.c.i) && (l1Var = c2Var4.b.d.a) != null && l1Var.a()) {
                                i2Var.j = c2Var4;
                                break;
                            }
                        }
                        if (i2Var.j == null) {
                            for (c2 c2Var5 : i2Var.d) {
                                if (c2Var5.a() && str2.equals(c2Var5.c.c.i) && c2Var5.a()) {
                                    i2Var.j = c2Var5;
                                    break;
                                }
                            }
                        }
                        c2 c2Var6 = i2Var.j;
                        if (c2Var6 != null) {
                            if (!c2.i && c2Var6.b.d.a == null) {
                                throw new AssertionError();
                            }
                            p0 p0Var = c2Var6.b.d;
                            l1 l1Var2 = p0Var.a;
                            l1 l1Var3 = p0Var.b;
                            int i4 = l1Var2.a.b;
                            if (i4 == 100) {
                                c2Var6.e = 0;
                            } else if (i4 != 99) {
                                if (l1Var3 == null) {
                                    c2Var6.e = 1;
                                } else {
                                    c2Var6.e = 2;
                                }
                            } else if (l1Var3 == null) {
                                c2Var6.e = 3;
                            } else {
                                c2Var6.e = 4;
                            }
                            i2Var.k = true;
                        }
                    }
                    z2 = true;
                }
            }
            z2 = false;
        }
        i2 i2Var2 = this.b;
        j0 j0Var2 = i2Var2.c;
        boolean z5 = i2Var2.k;
        if (z5) {
            z3 = true;
            break loop6;
        }
        c2[] c2VarArr = i2Var2.d;
        int length = c2VarArr.length;
        int i5 = 0;
        loop6: while (true) {
            if (i5 >= length) {
                z3 = false;
                break;
            }
            l1[] l1VarArr = c2VarArr[i5].b.c;
            if (!l1VarArr[0].b) {
                int length2 = l1VarArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        continue;
                    } else {
                        if (l1VarArr[i6].c != null) {
                            z3 = true;
                            break loop6;
                        }
                        i6++;
                    }
                }
            }
            i5++;
        }
        j0Var2.a(-455, new r(z2, z5, z3, i, z));
        i2 i2Var3 = this.b;
        if (i2Var3.k) {
            d0 d0Var = new d0(i2Var3.j);
            d0Var.a[4] = Long.toString(i);
            this.b.c.a(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA, d0Var);
            i2 i2Var4 = this.b;
            if (!i2.n) {
                if (!i2Var4.k) {
                    throw new AssertionError();
                }
            } else {
                i2Var4.getClass();
            }
            ICoreVersion iCoreVersion = com.uc.webview.internal.setup.d1.a.b().u;
            if (iCoreVersion != null) {
                strVersion = iCoreVersion.version();
                iCoreVersion.buildTimestamp();
            } else {
                strVersion = UCBuildFlags.UC_CORE_VERSION;
            }
            com.uc.webview.internal.setup.n1 n1Var = i2Var4.e;
            i0 i0Var3 = i2Var4.j.c.c;
            n1Var.getClass();
            File file = new File(PathUtils.a(EnvInfo.getContext()), String.valueOf(i0Var3.b().hashCode()).replace('-', '_'));
            File file2 = new File(file, com.uc.webview.base.io.f.a(".fc", "_s"));
            File file3 = new File(file, com.uc.webview.base.io.f.a(".fc", "_f"));
            if (file2.exists() || !file3.exists()) {
                i2 = strVersion.equals(i2Var4.j.c.c.i) ? -162 : 0;
            } else {
                i2 = BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC;
            }
            d0 d0Var2 = new d0(i2Var4.j);
            if (i2 != 0) {
                i2Var4.c.a(i2, d0Var2);
            } else {
                synchronized (i2Var4) {
                    try {
                        i2Var4.l = new d2(i2Var4, d0Var2);
                        long jA = 0;
                        if (i2Var4.i) {
                            long j = i2Var4.h;
                            if (p.a) {
                                long j2 = i.a;
                                if (j2 <= 0) {
                                    if (j > 0) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (j > jCurrentTimeMillis) {
                                            j = jCurrentTimeMillis;
                                        }
                                        i3 = (int) (jCurrentTimeMillis - j);
                                    }
                                    int i7 = GlobalSettings.get(150, 10);
                                    if (i7 < 1) {
                                        i7 = 1;
                                    } else if (i7 > 120) {
                                        i7 = ThreadSwitcher.WHAT_FPS;
                                    }
                                    long j3 = ((long) i7) * 1000;
                                    long j4 = i3;
                                    if (j3 > j4) {
                                        jA = j3 - j4;
                                    }
                                } else {
                                    jA = j2;
                                }
                            }
                            jA /= (long) ((com.uc.webview.base.w.a("tryPatchCount") / h2.a) + 1);
                        }
                        d0Var2.a[4] = Long.toString(jA);
                        i2Var4.c.a(-160, d0Var2);
                        k2.a(jA);
                        com.uc.webview.base.task.i.a(i2Var4.a, i2Var4.l, new u1(i2Var4.c), jA);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } else {
            int i8 = i1.c;
            if (i % i8 == 0) {
                int i9 = i / i8;
                i2.a(i2Var3);
            }
        }
        return this.b.k;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final boolean a() {
        return !c();
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final void a(t tVar) {
        if (c()) {
            return;
        }
        this.b.c.a(-450, tVar);
    }
}
