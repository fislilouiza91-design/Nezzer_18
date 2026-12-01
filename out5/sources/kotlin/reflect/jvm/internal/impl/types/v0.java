package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v0 extends g1 {
    public final /* synthetic */ ArrayList c;

    public v0(ArrayList arrayList) {
        this.c = arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.g1
    public final i1 g(e1 key) {
        kotlin.jvm.internal.i.f(key, "key");
        if (!this.c.contains(key)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = key.b();
        kotlin.jvm.internal.i.d(fVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return p1.j((kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB);
    }
}
