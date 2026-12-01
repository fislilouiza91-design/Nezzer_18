package jf1;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i<T> implements s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f57035a;

    public i(@NonNull T t7) {
        l.c(t7, "Argument must not be null");
        this.f57035a = t7;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<T> b() {
        return (Class<T>) this.f57035a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final T get() {
        return this.f57035a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
    }
}
