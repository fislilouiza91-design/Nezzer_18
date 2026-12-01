package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ n0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                KClassImpl kClassImpl = (KClassImpl) this.b;
                if (!kClassImpl.getJClass().isAnonymousClass()) {
                    kotlin.reflect.jvm.internal.impl.name.b classId = kClassImpl.getClassId();
                    if (!classId.c) {
                        return classId.a().a.a;
                    }
                }
                return null;
            default:
                tv1.b0 b0Var = (tv1.b0) this.b;
                tv1.h0 h0Var = b0Var.c;
                h0Var.w0();
                return kotlin.reflect.jvm.internal.impl.descriptors.h0.c((tv1.n) h0Var.k.getValue(), b0Var.d);
        }
    }
}
