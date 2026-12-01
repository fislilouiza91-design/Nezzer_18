package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.export.extension.ICoreVersion;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements j0 {
    public final boolean a;
    public final t1 b;
    public final HashSet c;
    public final HashSet d;
    public final HashSet e;
    public final HashMap f;
    public int g;
    public l1 h;
    public volatile boolean i;

    public g(boolean z) {
        com.uc.webview.base.w.a(com.uc.webview.base.w.a("tryDLBaseCount") + 1, "tryDLBaseCount");
        this.b = new t1(ThreadSwitcher.WHAT_FPS, 1, -1, "U4BaseM");
        this.c = new HashSet();
        this.d = new HashSet();
        this.e = new HashSet();
        this.f = new HashMap();
        this.a = z;
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(int i, int i2, int i3) {
    }

    public final String b() {
        i0 i0Var;
        l1 l1Var = this.h;
        if (l1Var == null) {
            return null;
        }
        String strA = l1Var.c.a();
        Set[] setArr = {this.c, this.d};
        for (int i = 0; i < 2; i++) {
            for (l1 l1Var2 : setArr[i]) {
                if (l1Var2 != null && (i0Var = l1Var2.c) != null && i0Var.j.equals(strA)) {
                    return l1Var2.c.i;
                }
            }
        }
        return null;
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(ICoreVersion iCoreVersion) {
    }

    public final boolean a(HashMap map) {
        l1 l1Var;
        l1 l1Var2;
        i0 i0Var;
        int iA;
        if (this.i) {
            return true;
        }
        if (map == null || map.isEmpty()) {
            return false;
        }
        Iterator it = map.keySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            f1 f1Var = (f1) map.get((String) it.next());
            if (f1Var != null && !TextUtils.isEmpty(f1Var.d) && (l1Var2 = (l1) this.f.get(f1Var.b)) != null && (iA = l1Var2.a("U4BaseM", (i0Var = new i0(f1Var.d)), this)) != 0 && iA != -1) {
                if (this.e.contains(l1Var2)) {
                    if (this.g == 4 && !l1Var2.c.i.endsWith(".2")) {
                        n0.a("U4BaseM", "不是插件包: %s", f1Var);
                    } else if (!UCBuildFlags.BUILD_TIMESTAMP.equals(i0Var.j)) {
                        n0.a("U4BaseM", "流水号不匹配: %s", f1Var);
                    }
                }
                l1Var2.c = i0Var;
                a(-454, new v(l1Var2.a, i0Var));
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        a();
        this.h = null;
        for (l1 l1Var3 : this.e) {
            i0 i0Var2 = l1Var3.c;
            if (i0Var2 != null && ((l1Var = this.h) == null || k2.a(i0Var2.i, l1Var.c.i) > 0)) {
                this.h = l1Var3;
            }
        }
        this.i = b() != null;
        if (this.i) {
            com.uc.webview.base.task.i.a("U4BaseM", new d(this), null, 0L);
        }
        return true;
    }

    public final l1 b(String str, boolean z) {
        for (l1 l1Var : this.c) {
            if (!z || l1Var.a()) {
                i0 i0Var = l1Var.c;
                if (i0Var != null && i0Var.i.equals(str)) {
                    return l1Var;
                }
            }
        }
        return null;
    }

    public final void b(int i) {
        int i2 = com.uc.webview.internal.setup.j1.a;
        this.g = 2;
        a(BSError.BSDIFF_UNSUPPORT_CMD, new z("strategy: ".concat(g2.b(2)), i));
        com.uc.webview.base.task.i.a("U4BaseM", new c(this), null, 0L);
    }

    public final void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (((l1) it.next()).c == null) {
                return;
            }
        }
        for (l1 l1Var : this.d) {
            i0 i0Var = l1Var.c;
            if (i0Var != null && a(i0Var.g, false) == null) {
                l1Var.c = null;
            }
        }
    }

    public final l1 a(String str, boolean z) {
        for (l1 l1Var : this.c) {
            if (!z || l1Var.a()) {
                i0 i0Var = l1Var.c;
                if (i0Var != null && i0Var.j.equals(str)) {
                    return l1Var;
                }
            }
        }
        return null;
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(int i) {
        a(i, (x) null);
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(int i, x xVar) {
        e0.a("U4BaseM", i, xVar);
        this.b.a(i, xVar);
    }
}
