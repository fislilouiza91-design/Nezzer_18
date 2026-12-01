package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.u;
import kotlin.reflect.jvm.internal.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeConstructor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1563#2:291\n1634#2,3:292\n*S KotlinDebug\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeConstructor\n*L\n271#1:291\n271#1:292,3\n*E\n"})
public final class k implements jw1.b {

    @NotNull
    public final i1 a;

    @Nullable
    public kv1.a<? extends List<? extends s1>> b;

    @Nullable
    public final k c;

    @Nullable
    public final z0 d;

    @NotNull
    public final Object e;

    public k() {
        throw null;
    }

    public /* synthetic */ k(i1 i1Var, v vVar, z0 z0Var, int i) {
        this(i1Var, (i & 2) != 0 ? null : vVar, (k) null, (i & 8) != 0 ? null : z0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.f b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final boolean c() {
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        k kVar = (k) obj;
        k kVar2 = this.c;
        if (kVar2 == null) {
            kVar2 = this;
        }
        k kVar3 = kVar.c;
        if (kVar3 != null) {
            obj = kVar3;
        }
        return kVar2 == obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final List<z0> getParameters() {
        return EmptyList.INSTANCE;
    }

    @Override // jw1.b
    @NotNull
    public final i1 getProjection() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final Collection getSupertypes() {
        Collection collection = (List) this.e.getValue();
        if (collection == null) {
            collection = EmptyList.INSTANCE;
        }
        return collection;
    }

    public final int hashCode() {
        k kVar = this.c;
        return kVar != null ? kVar.hashCode() : super.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final qv1.l j() {
        e0 type = this.a.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return sw1.c.e(type);
    }

    @NotNull
    public final String toString() {
        return "CapturedType(" + this.a + ')';
    }

    public k(@NotNull i1 projection, @Nullable kv1.a<? extends List<? extends s1>> aVar, @Nullable k kVar, @Nullable z0 z0Var) {
        kotlin.jvm.internal.i.f(projection, "projection");
        this.a = projection;
        this.b = aVar;
        this.c = kVar;
        this.d = z0Var;
        this.e = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new u(this, 2));
    }
}
