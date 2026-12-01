package ow1;

import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements g, i {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d b;

    public e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d classDescriptor) {
        kotlin.jvm.internal.i.f(classDescriptor, "classDescriptor");
        this.a = classDescriptor;
        this.b = classDescriptor;
    }

    public final boolean equals(@Nullable Object obj) {
        e eVar = obj instanceof e ? (e) obj : null;
        return kotlin.jvm.internal.i.a(this.a, eVar != null ? eVar.a : null);
    }

    @Override // ow1.g
    public final e0 getType() {
        n0 n0VarN = this.a.n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        return n0VarN;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // ow1.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d r() {
        return this.a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        n0 n0VarN = this.a.n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        sb.append(n0VarN);
        sb.append('}');
        return sb.toString();
    }
}
