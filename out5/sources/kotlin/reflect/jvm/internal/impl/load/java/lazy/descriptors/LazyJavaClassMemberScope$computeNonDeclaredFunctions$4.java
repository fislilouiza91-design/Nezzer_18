package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final /* synthetic */ class LazyJavaClassMemberScope$computeNonDeclaredFunctions$4 extends FunctionReferenceImpl implements kv1.l<kotlin.reflect.jvm.internal.impl.name.f, Collection<? extends t0>> {
    public LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(Object obj) {
        super(1, obj, v.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
    }

    @Override // kv1.l
    public final Collection<t0> invoke(kotlin.reflect.jvm.internal.impl.name.f p0) {
        kotlin.jvm.internal.i.f(p0, "p0");
        v vVar = (v) this.receiver;
        int i = v.v;
        return vVar.O(p0);
    }
}
