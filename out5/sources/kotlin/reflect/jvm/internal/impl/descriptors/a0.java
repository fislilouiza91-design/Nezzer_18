package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import rw1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0<Type extends rw1.e> extends d1<Type> {

    @NotNull
    public final ArrayList a;

    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, Type> b;

    public a0(@NotNull ArrayList arrayList) {
        this.a = arrayList;
        this.b = kotlin.collections.i0.p(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d1
    public final boolean a(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        return this.b.containsKey(fVar);
    }

    @NotNull
    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.a + ')';
    }
}
