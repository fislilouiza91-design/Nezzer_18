package z6;

import androidx.annotation.Nullable;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f17428i;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@Nullable Object obj, e7.c cVar) {
        super(Collections.EMPTY_LIST);
        j(cVar);
        this.f17428i = obj;
    }

    @Override // z6.a
    public final float c() {
        return 1.0f;
    }

    @Override // z6.a
    public final A f() {
        e7.c<A> cVar = this.f17387e;
        A a10 = this.f17428i;
        return (A) cVar.b(a10, a10);
    }

    @Override // z6.a
    public final A g(e7.a<K> aVar, float f10) {
        return f();
    }

    @Override // z6.a
    public final void h() {
        if (this.f17387e != null) {
            super.h();
        }
    }

    @Override // z6.a
    public final void i(float f10) {
        this.f17386d = f10;
    }
}
