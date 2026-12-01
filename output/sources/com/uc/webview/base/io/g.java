package com.uc.webview.base.io;

import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f49194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f49195b;

    public g(File file, String str) {
        this.f49194a = new File(file, f.a(str, "_s"));
        this.f49195b = new File(file, f.a(str, "_f"));
    }

    public final void a() {
        h.b(this.f49195b, "FlagMarker-cl");
        h.b(this.f49194a, "FlagMarker-cl");
        if (this.f49194a.exists()) {
            return;
        }
        this.f49195b.exists();
    }

    public final boolean b() {
        return !this.f49194a.exists() && this.f49195b.exists();
    }

    public final void c() {
        if (b()) {
            return;
        }
        h.b(this.f49194a, "FlagMarker-mf");
        h.a(this.f49195b, "FlagMarker-mf");
    }
}
