package com.google.android.gms.internal.auth;

import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 {
    public final Uri a;
    public final boolean b;

    public o0(Uri uri, boolean z, boolean z2) {
        this.a = uri;
        this.b = z;
    }

    public final void a(long j, String str) {
        new k0(this, str, Long.valueOf(j));
    }

    public final l0 b(String str, boolean z) {
        return new l0(this, str, Boolean.valueOf(z));
    }
}
