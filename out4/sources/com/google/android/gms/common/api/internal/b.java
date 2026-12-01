package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a.d;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class b<O extends com.google.android.gms.common.api.a.d> {
    public final int a;
    public final com.google.android.gms.common.api.a b;

    @Nullable
    public final com.google.android.gms.common.api.a.d c;

    @Nullable
    public final String d;

    public b(com.google.android.gms.common.api.a aVar, @Nullable com.google.android.gms.common.api.a.d dVar, @Nullable String str) {
        this.b = aVar;
        this.c = dVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{aVar, dVar, str});
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.gms.common.internal.f.a(this.b, bVar.b) && com.google.android.gms.common.internal.f.a(this.c, bVar.c) && com.google.android.gms.common.internal.f.a(this.d, bVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
