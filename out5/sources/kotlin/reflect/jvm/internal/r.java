package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r implements kv1.a {
    public final y a;

    public r(y yVar) {
        this.a = yVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        y yVar = this.a;
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> typeParameters = yVar.i().getTypeParameters();
        kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = typeParameters;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        for (kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var : list) {
            kotlin.jvm.internal.i.c(z0Var);
            arrayList.add(new q2(yVar, z0Var));
        }
        return arrayList;
    }
}
