package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f<T> extends e<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2403c;

    public f(int i12) {
        super(i12);
        this.f2403c = new Object();
    }

    @Override // androidx.core.util.e, androidx.core.util.d
    public final boolean a(@NonNull T t7) {
        boolean zA;
        synchronized (this.f2403c) {
            zA = super.a(t7);
        }
        return zA;
    }

    @Override // androidx.core.util.e, androidx.core.util.d
    public final T acquire() {
        T t7;
        synchronized (this.f2403c) {
            t7 = (T) super.acquire();
        }
        return t7;
    }
}
