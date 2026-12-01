package com.uc.webview.internal.setup.component;

import com.uc.webview.base.cyclone.BSError;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ g a;

    public d(g gVar) {
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l1 l1Var;
        l1 l1Var2;
        l1 l1VarA;
        l1 l1Var3;
        l1 l1Var4;
        l1 l1VarA2;
        long j;
        l1 l1Var5;
        long j2;
        i0 i0Var;
        g gVar = this.a;
        gVar.getClass();
        HashSet hashSet = new HashSet();
        String strB = gVar.b();
        if (strB == null) {
            try {
                l1 l1Var6 = gVar.h;
                j = (l1Var6 == null || (i0Var = l1Var6.c) == null) ? 0L : Long.parseLong(i0Var.a());
            } catch (Throwable unused) {
            }
            l1 l1Var7 = null;
            for (l1 l1Var8 : gVar.c) {
                i0 i0Var2 = l1Var8.c;
                if (i0Var2 != null) {
                    if (j > 0) {
                        try {
                            j2 = Long.parseLong(i0Var2.j);
                        } catch (Throwable unused2) {
                            j2 = -1;
                        }
                        if (j2 < j) {
                            String str = l1Var8.c.j;
                            String str2 = gVar.h.c.g;
                        }
                    }
                    if (l1Var7 == null || k2.a(l1Var8.c.i, l1Var7.c.i) < 0) {
                        l1Var7 = l1Var8;
                    }
                }
            }
            if (l1Var7 != null) {
                l1 l1VarB = gVar.b(l1Var7.c.i, true);
                if (l1VarB != null) {
                    l1Var7 = l1VarB;
                }
                hashSet.add(l1Var7);
                Iterator it = gVar.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        l1Var5 = null;
                        break;
                    }
                    l1Var5 = (l1) it.next();
                    i0 i0Var3 = l1Var5.c;
                    if (i0Var3 != null && i0Var3.g.equals(l1Var7.c.j)) {
                        break;
                    }
                }
                if (l1Var5 != null) {
                    hashSet.add(l1Var5);
                }
            }
        } else {
            Iterator it2 = gVar.d.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    l1Var = null;
                    break;
                }
                l1Var = (l1) it2.next();
                i0 i0Var4 = l1Var.c;
                if (i0Var4 != null && i0Var4.i.equals(strB)) {
                    break;
                }
            }
            if (l1Var == null || (l1VarA2 = gVar.a(l1Var.c.g, true)) == null || gVar.b(l1Var.c.i, true) != null) {
                l1 l1VarB2 = gVar.b(strB, true);
                if (l1VarB2 == null) {
                    l1VarB2 = gVar.b(strB, false);
                }
                if (l1VarB2 != null) {
                    hashSet.add(l1VarB2);
                } else {
                    Iterator it3 = gVar.d.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            l1Var2 = null;
                            break;
                        }
                        l1Var2 = (l1) it3.next();
                        i0 i0Var5 = l1Var2.c;
                        if (i0Var5 != null && i0Var5.i.equals(strB)) {
                            break;
                        }
                    }
                    if (l1Var2 != null && (l1VarA = gVar.a(l1Var2.c.g, false)) != null && gVar.b(l1Var2.c.i, false) == null) {
                        hashSet.add(l1VarA);
                        hashSet.add(l1Var2);
                    }
                }
            } else {
                hashSet.add(l1VarA2);
                hashSet.add(l1Var);
            }
            for (l1 l1Var9 : gVar.d) {
                i0 i0Var6 = l1Var9.c;
                if (i0Var6 != null) {
                    int iA = k2.a(i0Var6.i, strB);
                    if (iA > 0) {
                        if (gVar.a(l1Var9.c.g, true) != null) {
                            hashSet.add(l1Var9);
                        }
                    } else if (iA == 0) {
                        hashSet.contains(l1Var9);
                    } else if (l1Var9.a()) {
                        n0.a("U4BaseM", "保留旧的 %s（%s < %s）", l1Var9, l1Var9.c.i, strB);
                    }
                }
            }
            for (l1 l1Var10 : gVar.c) {
                i0 i0Var7 = l1Var10.c;
                if (i0Var7 != null && !l1Var10.b) {
                    int iA2 = k2.a(i0Var7.i, strB);
                    if (iA2 > 0) {
                        String str3 = l1Var10.c.i;
                        Iterator it4 = gVar.d.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                l1Var4 = null;
                                break;
                            }
                            l1Var4 = (l1) it4.next();
                            i0 i0Var8 = l1Var4.c;
                            if (i0Var8 != null && i0Var8.i.equals(str3)) {
                                break;
                            }
                        }
                        if (l1Var4 == null || !hashSet.contains(l1Var4)) {
                            l1 l1VarB3 = gVar.b(l1Var10.c.i, true);
                            if (l1VarB3 == null || l1VarB3 == l1Var10 || !l1VarB3.a()) {
                                hashSet.add(l1Var10);
                            } else if (l1VarB3.a.b != 99) {
                                File file = l1VarB3.c.c;
                            }
                        } else {
                            File file2 = l1Var4.c.c;
                        }
                    } else if (iA2 == 0) {
                        hashSet.contains(l1Var10);
                    } else {
                        Iterator it5 = gVar.d.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                l1Var3 = null;
                                break;
                            }
                            l1Var3 = (l1) it5.next();
                            i0 i0Var9 = l1Var3.c;
                            if (i0Var9 != null && i0Var9.g.equals(l1Var10.c.j)) {
                                break;
                            }
                        }
                        if (l1Var3 == null && l1Var10.a()) {
                            n0.a("U4BaseM", "保留旧的 %s（%s < %s）", l1Var10, l1Var10.c.i, strB);
                        }
                    }
                }
            }
        }
        int i = strB != null ? BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED : gVar.h != null ? -147 : -148;
        if (!hashSet.isEmpty()) {
            w wVar = new w(hashSet);
            wVar.a[5] = Long.toString(1L);
            gVar.a(i, wVar);
            new q1("U4BaseM", hashSet, new e(gVar)).a();
            return;
        }
        l1 l1Var11 = gVar.h;
        x vVar = l1Var11 != null ? new v(l1Var11.a, l1Var11.c) : new t("未找到 Patch", null);
        vVar.a[4] = Long.toString(i);
        vVar.a[5] = Long.toString(1L);
        gVar.a(-303, vVar);
    }
}
