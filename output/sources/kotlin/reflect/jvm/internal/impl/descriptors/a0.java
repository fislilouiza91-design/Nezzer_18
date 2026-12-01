package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import rw1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0<Type extends rw1.e> extends d1<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f58288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, Type> f58289b;

    public a0(@NotNull ArrayList arrayList) {
        this.f58288a = arrayList;
        this.f58289b = kotlin.collections.i0.p(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d1
    public final boolean a(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        return this.f58289b.containsKey(fVar);
    }

    @NotNull
    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f58288a + ')';
    }
}
