package androidx.coroutines;

import androidx.annotation.RestrictTo;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class q<T> extends WeakReference<ViewDataBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f2257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f2259c;

    public q(ViewDataBinding viewDataBinding, int i10, l<T> lVar, ReferenceQueue<ViewDataBinding> referenceQueue) {
        super(viewDataBinding, referenceQueue);
        this.f2258b = i10;
        this.f2257a = lVar;
    }

    public final boolean a() {
        boolean z10;
        T t7 = this.f2259c;
        if (t7 != null) {
            this.f2257a.removeListener(t7);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f2259c = null;
        return z10;
    }
}
