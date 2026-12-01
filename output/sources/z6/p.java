package z6;

import androidx.annotation.Nullable;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f75229i;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@Nullable Object obj, e7.c cVar) {
        super(Collections.EMPTY_LIST);
        j(cVar);
        this.f75229i = obj;
    }

    @Override // z6.a
    public final float c() {
        return 1.0f;
    }

    @Override // z6.a
    public final A f() {
        e7.c<A> cVar = this.f75188e;
        A a12 = this.f75229i;
        return (A) cVar.b(a12, a12);
    }

    @Override // z6.a
    public final A g(e7.a<K> aVar, float f12) {
        return f();
    }

    @Override // z6.a
    public final void h() {
        if (this.f75188e != null) {
            super.h();
        }
    }

    @Override // z6.a
    public final void i(float f12) {
        this.f75187d = f12;
    }
}
