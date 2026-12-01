package uw1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f a;

    @Nullable
    public final Regex b;

    @Nullable
    public final Collection<kotlin.reflect.jvm.internal.impl.name.f> c;

    @NotNull
    public final kv1.l<kotlin.reflect.jvm.internal.impl.descriptors.t, String> d;

    @NotNull
    public final f[] e;

    public k() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(kotlin.reflect.jvm.internal.impl.name.f fVar, Regex regex, Collection<kotlin.reflect.jvm.internal.impl.name.f> collection, kv1.l<? super kotlin.reflect.jvm.internal.impl.descriptors.t, String> lVar, f... fVarArr) {
        this.a = fVar;
        this.b = regex;
        this.c = collection;
        this.d = lVar;
        this.e = fVarArr;
    }

    public /* synthetic */ k(kotlin.reflect.jvm.internal.impl.name.f fVar, f[] fVarArr) {
        this(fVar, fVarArr, h.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull f[] fVarArr, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.descriptors.t, String> lVar) {
        this(name, null, null, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.i.f(name, "name");
    }

    public /* synthetic */ k(Set set, f[] fVarArr) {
        this(set, fVarArr, j.a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(@NotNull Collection<kotlin.reflect.jvm.internal.impl.name.f> nameList, @NotNull f[] fVarArr, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.descriptors.t, String> lVar) {
        this(null, null, nameList, lVar, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.i.f(nameList, "nameList");
    }
}
