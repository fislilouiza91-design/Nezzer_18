package com.alibaba.aliexpress.featuremanager;

import androidx.credentials.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f7654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f7655b;

    public f() {
        throw null;
    }

    public f(String str, String str2) {
        this.f7654a = str;
        this.f7655b = str2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.i.a(this.f7654a, fVar.f7654a) && kotlin.jvm.internal.i.a(this.f7655b, fVar.f7655b);
    }

    public final int hashCode() {
        return d1.a(this.f7654a.hashCode() * 31, 29791, this.f7655b);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Feature(name=");
        sb2.append(this.f7654a);
        sb2.append(", title=");
        return aq0.a0.b(sb2, this.f7655b, ", components=null, commands=null, featureModule=null)");
    }
}
