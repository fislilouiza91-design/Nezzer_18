package kotlin.reflect.jvm.internal;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 implements kv1.a {
    public final KClassImpl.a a;

    public i0(KClassImpl.a aVar) {
        this.a = aVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        KClassImpl.a aVar = this.a;
        aVar.getClass();
        kotlin.reflect.l<Object>[] lVarArr = KClassImpl.a.t;
        kotlin.reflect.l<Object> lVar = lVarArr[13];
        Object objInvoke = aVar.q.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        kotlin.reflect.l<Object> lVar2 = lVarArr[14];
        Object objInvoke2 = aVar.r.invoke();
        kotlin.jvm.internal.i.e(objInvoke2, "getValue(...)");
        return kotlin.collections.y.V((Collection) objInvoke, (Collection) objInvoke2);
    }
}
