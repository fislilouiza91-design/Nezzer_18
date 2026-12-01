package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ d0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                KClassImpl kClassImpl = (KClassImpl) obj;
                return kClassImpl.getMembers(kClassImpl.getMemberScope$kotlin_reflection(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            default:
                tv1.a aVar = (tv1.a) obj;
                nw1.j jVarQ = aVar.Q();
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c0 c0Var = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c0(this, 1);
                qw1.g gVar = kotlin.reflect.jvm.internal.impl.types.p1.a;
                return qw1.i.f(aVar) ? qw1.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, aVar.toString()) : kotlin.reflect.jvm.internal.impl.types.p1.l(aVar.g(), jVarQ, c0Var);
        }
    }
}
