package com.uc.webview.internal.setup.component;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements c1 {
    public boolean a;
    public final /* synthetic */ g b;

    public f(g gVar) {
        this.b = gVar;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final boolean a(int i) {
        if (c()) {
            return true;
        }
        t tVar = new t("", Integer.toString(i));
        tVar.a[5] = Long.toString(1L);
        this.b.a(-451, tVar);
        return false;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final void b() {
        if (c()) {
            return;
        }
        this.a = true;
        if (this.b.i) {
            return;
        }
        g gVar = this.b;
        gVar.a();
        com.uc.webview.base.task.i.a("U4BaseM", new d(gVar), null, 0L);
    }

    public final boolean c() {
        return this.b.i || this.a;
    }

    @Override // com.uc.webview.internal.setup.component.c1
    public final boolean a(int i, boolean z) {
        boolean z2;
        if (c()) {
            return true;
        }
        boolean zA = this.b.a(i1.a());
        boolean z3 = this.b.i;
        Iterator it = this.b.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if (((l1) it.next()).c != null) {
                z2 = true;
                break;
            }
        }
        this.b.a(-455, new r(zA, z3, z2, i, z));
        if (!c()) {
            int i2 = i1.c;
            if (i % i2 == 0 && i / i2 == 1) {
                b();
            }
        }
        return this.b.i;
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
        this.b.a(-450, tVar);
    }
}
