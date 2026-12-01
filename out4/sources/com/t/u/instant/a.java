package com.t.u.instant;

import android.text.TextUtils;
import java.io.File;
import kr1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends b {
    public static final String g = ze1.a.a("myanFMgTLOCKA6oB8RC3L5p29xScEX+3gFH9VvEX63g=");
    public String e;
    public String f;

    public final String a() {
        if (this.d == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = new File(this.d.getCacheDir(), g).getAbsolutePath();
        }
        return this.f;
    }
}
