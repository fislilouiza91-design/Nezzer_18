package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z0 {

    @Nullable
    public final z0 a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.y0 b;

    @NotNull
    public final List<i1> c;

    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.descriptors.z0, i1> d;

    @SourceDebugExtension({"SMAP\nTypeAliasExpansion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1563#2:44\n1634#2,3:45\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpansion.kt\norg/jetbrains/kotlin/types/TypeAliasExpansion$Companion\n*L\n34#1:44\n34#1:45,3\n*E\n"})
    public static final class a {
        @NotNull
        public static z0 a(@Nullable z0 z0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.y0 typeAliasDescriptor, @NotNull List arguments) {
            kotlin.jvm.internal.i.f(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.i.f(arguments, "arguments");
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = typeAliasDescriptor.g().getParameters();
            kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
            List<kotlin.reflect.jvm.internal.impl.descriptors.z0> list = parameters;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((kotlin.reflect.jvm.internal.impl.descriptors.z0) it.next()).z0());
            }
            return new z0(z0Var, typeAliasDescriptor, arguments, kotlin.collections.i0.p(kotlin.collections.y.o0(arrayList, arguments)));
        }
    }

    public z0(z0 z0Var, kotlin.reflect.jvm.internal.impl.descriptors.y0 y0Var, List list, Map map) {
        this.a = z0Var;
        this.b = y0Var;
        this.c = list;
        this.d = map;
    }

    public final boolean a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.y0 descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        if (kotlin.jvm.internal.i.a(this.b, descriptor)) {
            return true;
        }
        z0 z0Var = this.a;
        return z0Var != null ? z0Var.a(descriptor) : false;
    }
}
