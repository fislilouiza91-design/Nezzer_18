package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final V f6518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Throwable f6519b;

    public n(V v10) {
        this.f6518a = v10;
        this.f6519b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        V v10 = this.f6518a;
        if (v10 != null && v10.equals(nVar.f6518a)) {
            return true;
        }
        Throwable th2 = this.f6519b;
        if (th2 == null || nVar.f6519b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6518a, this.f6519b});
    }

    public n(Throwable th2) {
        this.f6519b = th2;
        this.f6518a = null;
    }
}
