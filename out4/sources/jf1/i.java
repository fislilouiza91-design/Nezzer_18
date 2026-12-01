package jf1;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i<T> implements s<T> {
    public final T a;

    public i(@NonNull T t) {
        l.c(t, "Argument must not be null");
        this.a = t;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Class<T> b() {
        return (Class<T>) this.a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final T get() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.s
    public final void recycle() {
    }
}
