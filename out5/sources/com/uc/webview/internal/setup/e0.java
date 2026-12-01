package com.uc.webview.internal.setup;

import com.uc.webview.base.EnvInfo;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 extends d0 {
    public e0(s0 s0Var) {
        this.a = new String[14];
        File file = s0Var.n;
        a(0, "2");
        a(1, String.valueOf(s0Var.c));
        a(2, String.valueOf(s0Var.b));
        a(3, String.valueOf(s0Var.a));
        a(4, EnvInfo.is64Bit() ? "arm64" : "arm32");
        a(5, s0Var.p);
        a(6, s0Var.q);
        a(7, s0Var.r);
        a(8, s0Var.s);
        a(9, s0Var.t);
        a(10, s0Var.path());
        a(11, file != null ? file.getAbsolutePath() : s0Var.o);
        a(12, c0.a(s0Var.x));
        a(13, c0.a(s0Var.path(), s0Var.a));
    }
}
