package com.uc.webview.internal.setup.component;

import android.os.Handler;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.export.extension.ICoreVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z1 extends k0 {
    public final t1 b;
    public boolean c;

    public z1(t1 t1Var) {
        this.b = t1Var;
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(int i, x xVar) {
        e0.a(this.a, i, xVar);
        this.b.a(i, xVar);
        if (i != -455) {
            if (i != -162) {
                if (i == -143) {
                    com.uc.webview.base.w.a(0, "tryPatchCount");
                    return;
                } else if (i != -140) {
                    return;
                }
            }
            a(com.uc.webview.internal.setup.d1.a.b().u, i);
            com.uc.webview.base.w.a(0, "tryPatchCount");
            return;
        }
        if (xVar instanceof r) {
            r rVar = (r) xVar;
            if (rVar.c || this.c || !rVar.d || rVar.e / i1.c <= 0) {
                return;
            }
            this.c = true;
            a2.a(-148, false);
        }
    }

    public static void a(ICoreVersion iCoreVersion, int i) {
        synchronized (a2.class) {
            a2.g = iCoreVersion;
        }
        a2.a(i);
        if (a2.e == null) {
            return;
        }
        new Handler(a2.f).post(new x1(iCoreVersion));
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(ICoreVersion iCoreVersion) {
        a(iCoreVersion, BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM);
    }

    @Override // com.uc.webview.internal.setup.component.j0
    public final void a(int i, int i2, int i3) {
        a2.a(i);
        if (a2.e == null) {
            return;
        }
        new Handler(a2.f).post(new y1(i, i2, i3));
    }
}
