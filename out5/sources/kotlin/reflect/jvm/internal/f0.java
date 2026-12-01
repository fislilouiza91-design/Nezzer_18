package kotlin.reflect.jvm.internal;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ f0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kv1.a
    public final Object invoke() {
        switch (this.a) {
            case 0:
                KClassImpl.a aVar = (KClassImpl.a) this.b;
                aVar.getClass();
                kotlin.reflect.l<Object>[] lVarArr = KClassImpl.a.t;
                kotlin.reflect.l<Object> lVar = lVarArr[9];
                Object objInvoke = aVar.m.invoke();
                kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
                kotlin.reflect.l<Object> lVar2 = lVarArr[11];
                Object objInvoke2 = aVar.o.invoke();
                kotlin.jvm.internal.i.e(objInvoke2, "getValue(...)");
                return kotlin.collections.y.V((Collection) objInvoke, (Collection) objInvoke2);
            case 1:
                return ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0) this.b).i(nw1.d.p, null);
            default:
                return new tv1.a0((tv1.a) this.b);
        }
    }
}
