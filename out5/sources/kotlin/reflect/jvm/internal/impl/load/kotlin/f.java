package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements v.c {
    public final /* synthetic */ AbstractBinaryClassAnnotationLoader<Object, AbstractBinaryClassAnnotationLoader.a<Object>> a;
    public final /* synthetic */ ArrayList<Object> b;

    public f(AbstractBinaryClassAnnotationLoader<Object, AbstractBinaryClassAnnotationLoader.a<Object>> abstractBinaryClassAnnotationLoader, ArrayList<Object> arrayList) {
        this.a = abstractBinaryClassAnnotationLoader;
        this.b = arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
    public final void a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.c
    public final v.a b(kotlin.reflect.jvm.internal.impl.name.b bVar, vv1.b bVar2) {
        return this.a.q(bVar, bVar2, this.b);
    }
}
