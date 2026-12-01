package com.uc.webview.internal.setup.component;

import android.content.Context;
import android.os.Looper;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.cyclone.BSError;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.ICoreVersion;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a2 {
    public static a2 d;
    public static U4Engine.UpgradingObserver e;
    public static Looper f;
    public static ICoreVersion g;
    public static g h;
    public final int a;
    public final j0 b;
    public i2 c;

    static {
        new AtomicBoolean(false);
    }

    public a2(int i, z1 z1Var) {
        this.a = i;
        this.b = z1Var;
    }

    public final boolean a() {
        o oVar = new o();
        a0 a0Var = new a0(oVar, this.a);
        int i = 0;
        if (oVar.f || oVar.g) {
            this.b.a(-9999, a0Var);
            com.uc.webview.base.w.a(0, "tryPatchCount");
            return false;
        }
        if (oVar.e == 2) {
            this.b.a(BSError.BSDIFF_PATCH_FILE_INVALID_VER, a0Var);
            com.uc.webview.base.w.a(0, "tryPatchCount");
            a(BSError.BSDIFF_PATCH_FILE_INVALID_VER, true);
            return false;
        }
        Context context = EnvInfo.getContext();
        HashMap map = PathUtils.a;
        String absolutePath = new File(PathUtils.getDirRoot(context), ".u4patch").getAbsolutePath();
        int i2 = this.a;
        int[] iArr = i2 == 4 ? new int[]{101, 102} : i2 == 3 ? new int[]{102} : new int[]{101};
        int length = iArr.length;
        c2[] c2VarArr = new c2[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            c2VarArr[i3] = new c2(new q0(i4, this.b), l1.a(i4), absolutePath);
        }
        this.b.a(-265, a0Var);
        c2[] c2VarArr2 = new c2[length];
        int i5 = 0;
        while (i < length) {
            c2VarArr2[i5] = c2VarArr[i];
            i++;
            i5++;
        }
        i2 i2Var = new i2(this.b, c2VarArr2, this.a, a0Var);
        this.c = i2Var;
        if (!i2Var.b && !i2Var.m.getAndSet(true)) {
            i2Var.h = System.currentTimeMillis();
            i2Var.c.a(BSError.BSDIFF_PATCH_FILE_INVALID, i2Var.g);
            b1.a(m.a).a(i2Var.a, new f2(i2Var));
        }
        return true;
    }

    public static void a(int i, boolean z) {
        if (h != null) {
            return;
        }
        synchronized (a2.class) {
            try {
                if (h == null) {
                    g gVar = new g(z);
                    h = gVar;
                    gVar.b(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(int i) {
        synchronized (a2.class) {
            d = null;
        }
        a(i, false);
    }
}
