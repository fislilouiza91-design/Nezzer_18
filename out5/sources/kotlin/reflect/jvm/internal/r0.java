package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements kv1.a {
    public final KClassImpl.a a;
    public final KClassImpl b;

    public r0(KClassImpl.a aVar, KClassImpl kClassImpl) {
        this.a = aVar;
        this.b = kClassImpl;
    }

    @Override // kv1.a
    public final Object invoke() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> listO = this.a.a().o();
        kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = listO;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        for (kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var : list) {
            kotlin.jvm.internal.i.c(z0Var);
            arrayList.add(new q2(this.b, z0Var));
        }
        return arrayList;
    }
}
