package com.google.android.gms.internal.auth;

import android.net.Uri;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f43674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f43675b;

    public o0(Uri uri, boolean z12, boolean z13) {
        this.f43674a = uri;
        this.f43675b = z12;
    }

    public final void a(long j12, String str) {
        new k0(this, str, Long.valueOf(j12));
    }

    public final l0 b(String str, boolean z12) {
        return new l0(this, str, Boolean.valueOf(z12));
    }
}
