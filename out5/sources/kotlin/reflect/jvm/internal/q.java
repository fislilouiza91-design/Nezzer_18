package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                y yVar = (y) this.b;
                kotlin.reflect.jvm.internal.impl.types.e0 returnType = yVar.i().getReturnType();
                kotlin.jvm.internal.i.c(returnType);
                return new o2(returnType, new x(yVar));
            default:
                return qw1.i.c(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, ((kotlin.reflect.jvm.internal.impl.types.h1) this.b).toString());
        }
    }
}
