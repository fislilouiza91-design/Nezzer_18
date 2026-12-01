package com.t.u.instant;

import android.text.TextUtils;
import java.io.File;
import kr1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f48856g = ze1.a.a("myanFMgTLOCKA6oB8RC3L5p29xScEX+3gFH9VvEX63g=");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f48857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f48858f;

    public final String a() {
        if (this.f60296d == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.f48858f)) {
            this.f48858f = new File(this.f60296d.getCacheDir(), f48856g).getAbsolutePath();
        }
        return this.f48858f;
    }
}
