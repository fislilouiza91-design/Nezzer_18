package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 implements kv1.a {
    public final KClassImpl a;

    public a0(KClassImpl kClassImpl) {
        this.a = kClassImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        KClassImpl kClassImpl = this.a;
        kotlin.reflect.jvm.internal.impl.name.b classId = kClassImpl.getClassId();
        KClassImpl.a aVar = (KClassImpl.a) kClassImpl.getData().getValue();
        aVar.getClass();
        kotlin.reflect.l<Object> lVar = KDeclarationContainerImpl.b.b[0];
        Object objInvoke = aVar.a.invoke();
        kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
        vv1.j jVar = (vv1.j) objInvoke;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = jVar.a;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = (classId.c && kClassImpl.getJClass().isAnnotationPresent(Metadata.class)) ? mVar.b(classId) : FindClassInModuleKt.a(mVar.b, classId);
        return dVarB == null ? kClassImpl.createSyntheticClassOrFail(classId, jVar) : dVarB;
    }
}
