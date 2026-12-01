package com.uc.webview.base.io;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public final File a;
    public final File b;

    public g(File file, String str) {
        this.a = new File(file, f.a(str, "_s"));
        this.b = new File(file, f.a(str, "_f"));
    }

    public final void a() {
        h.b(this.b, "FlagMarker-cl");
        h.b(this.a, "FlagMarker-cl");
        if (this.a.exists()) {
            return;
        }
        this.b.exists();
    }

    public final boolean b() {
        return !this.a.exists() && this.b.exists();
    }

    public final void c() {
        if (b()) {
            return;
        }
        h.b(this.a, "FlagMarker-mf");
        h.a(this.b, "FlagMarker-mf");
    }
}
