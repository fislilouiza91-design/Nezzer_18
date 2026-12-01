package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f7 {

    @Nullable
    public final String a;

    @Nullable
    public final String b;
    public final long c;
    public boolean d;
    public final boolean e;
    public final long f;

    public f7(@Nullable String str, long j, long j2, @Nullable String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = false;
        this.e = z;
        this.f = j2;
    }

    public f7(@Nullable String str, @Nullable String str2, long j) {
        this(str, j, 0L, str2, false);
    }
}
