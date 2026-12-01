package aw1;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @NotNull
    public final TypeUsage a;

    @NotNull
    public final JavaTypeFlexibility b;
    public final boolean c;
    public final boolean d;

    @Nullable
    public final Set<z0> e;

    @Nullable
    public final n0 f;

    public /* synthetic */ a(TypeUsage typeUsage, boolean z, boolean z2, Set set, int i) {
        this(typeUsage, JavaTypeFlexibility.INFLEXIBLE, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    public static a a(a aVar, JavaTypeFlexibility javaTypeFlexibility, boolean z, Set set, n0 n0Var, int i) {
        TypeUsage howThisTypeIsUsed = aVar.a;
        if ((i & 2) != 0) {
            javaTypeFlexibility = aVar.b;
        }
        JavaTypeFlexibility flexibility = javaTypeFlexibility;
        if ((i & 4) != 0) {
            z = aVar.c;
        }
        boolean z2 = z;
        boolean z3 = aVar.d;
        if ((i & 16) != 0) {
            set = aVar.e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            n0Var = aVar.f;
        }
        aVar.getClass();
        kotlin.jvm.internal.i.f(howThisTypeIsUsed, "howThisTypeIsUsed");
        kotlin.jvm.internal.i.f(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z2, z3, set2, n0Var);
    }

    @Nullable
    public final Set<z0> b() {
        return this.e;
    }

    @NotNull
    public final a c(@NotNull JavaTypeFlexibility flexibility) {
        kotlin.jvm.internal.i.f(flexibility, "flexibility");
        return a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.i.a(aVar.f, this.f) && aVar.a == this.a && aVar.b == this.b && aVar.c == this.c && aVar.d == this.d;
    }

    public final int hashCode() {
        n0 n0Var = this.f;
        int iHashCode = n0Var != null ? n0Var.hashCode() : 0;
        int iHashCode2 = this.a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i = (iHashCode3 * 31) + (this.c ? 1 : 0) + iHashCode3;
        return (i * 31) + (this.d ? 1 : 0) + i;
    }

    @NotNull
    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.a + ", flexibility=" + this.b + ", isRaw=" + this.c + ", isForAnnotationParameter=" + this.d + ", visitedTypeParameters=" + this.e + ", defaultType=" + this.f + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z, boolean z2, @Nullable Set<? extends z0> set, @Nullable n0 n0Var) {
        kotlin.jvm.internal.i.f(howThisTypeIsUsed, "howThisTypeIsUsed");
        kotlin.jvm.internal.i.f(flexibility, "flexibility");
        kotlin.jvm.internal.i.f(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.a = howThisTypeIsUsed;
        this.b = flexibility;
        this.c = z;
        this.d = z2;
        this.e = set;
        this.f = n0Var;
    }
}
