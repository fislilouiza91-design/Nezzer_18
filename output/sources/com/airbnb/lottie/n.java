package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final V f8622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Throwable f8623b;

    public n(V v12) {
        this.f8622a = v12;
        this.f8623b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        V v12 = this.f8622a;
        if (v12 != null && v12.equals(nVar.f8622a)) {
            return true;
        }
        Throwable th2 = this.f8623b;
        if (th2 == null || nVar.f8623b == null) {
            return false;
        }
        return th2.toString().equals(th2.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8622a, this.f8623b});
    }

    public n(Throwable th2) {
        this.f8623b = th2;
        this.f8622a = null;
    }
}
