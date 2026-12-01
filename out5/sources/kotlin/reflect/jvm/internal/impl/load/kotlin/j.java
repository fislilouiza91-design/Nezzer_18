package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBinaryClassAnnotationAndConstantLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryClassAnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/load/kotlin/BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n808#2,11:246\n1634#2,3:257\n*S KotlinDebug\n*F\n+ 1 BinaryClassAnnotationAndConstantLoaderImpl.kt\norg/jetbrains/kotlin/load/kotlin/BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1\n*L\n93#1:246,11\n93#1:257,3\n*E\n"})
public final class j extends i.a {
    public final HashMap<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> b;
    public final /* synthetic */ i c;
    public final /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.d d;
    public final /* synthetic */ kotlin.reflect.jvm.internal.impl.name.b e;
    public final /* synthetic */ List<rv1.c> f;
    public final /* synthetic */ u0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i iVar, kotlin.reflect.jvm.internal.impl.descriptors.d dVar, kotlin.reflect.jvm.internal.impl.name.b bVar, List<rv1.c> list, u0 u0Var) {
        super();
        this.c = iVar;
        this.d = dVar;
        this.e = bVar;
        this.f = list;
        this.g = u0Var;
        this.b = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v.a
    public final void a() {
        HashMap<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> arguments = this.b;
        i iVar = this.c;
        iVar.getClass();
        kotlin.reflect.jvm.internal.impl.name.b bVar = this.e;
        kotlin.jvm.internal.i.f(arguments, "arguments");
        boolean zO = false;
        if (bVar.equals(pv1.b.b)) {
            kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> gVar = arguments.get(kotlin.reflect.jvm.internal.impl.name.f.i("value"));
            kotlin.reflect.jvm.internal.impl.resolve.constants.r rVar = gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r ? (kotlin.reflect.jvm.internal.impl.resolve.constants.r) gVar : null;
            if (rVar != null) {
                T t = rVar.a;
                kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b bVar2 = t instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b ? (kotlin.reflect.jvm.internal.impl.resolve.constants.r.a.b) t : null;
                if (bVar2 != null) {
                    zO = iVar.o(bVar2.a.a);
                }
            }
        }
        if (zO || iVar.o(bVar)) {
            return;
        }
        this.f.add(new rv1.d(this.d.n(), arguments, this.g));
    }
}
