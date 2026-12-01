package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o1 implements d1 {
    public final int a;
    public final q1 b;
    public final l1 c;
    public final q d;
    public boolean e;

    public o1(q1 q1Var, l1 l1Var, int i) {
        this.b = q1Var;
        this.c = l1Var;
        q qVar = new q(l1Var);
        this.d = qVar;
        this.a = i;
        q1Var.b.a(i == 0 ? -108 : -128, qVar);
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a() {
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b(int i) {
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                this.d.b();
                q1.a(this.b, -404, i, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void onProgress(int i) {
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(g1 g1Var) {
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                this.d.b();
                int iA = q1.a(this.b, g1Var, this);
                if (iA != -9) {
                    q1.a(this.b, -405, iA, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void b() {
        l1 l1Var = this.c;
        v vVar = new v(l1Var.a, l1Var.c);
        vVar.a[5] = Long.toString(1L);
        this.b.b.a(-119, vVar);
    }

    @Override // com.uc.webview.internal.setup.component.d1
    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                this.d.b();
                q1.a(this.b, -405, i, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
