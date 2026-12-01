package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h2 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                e2.c cVar = (e2.c) this.b;
                kotlin.reflect.jvm.internal.impl.descriptors.p0 setter = cVar.n().i().getSetter();
                return setter == null ? iw1.g.d(cVar.n().i(), rv1.g.a.a) : setter;
            default:
                ((IntegerLiteralTypeConstructor) this.b).getClass();
                throw null;
        }
    }
}
