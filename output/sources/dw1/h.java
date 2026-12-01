package dw1;

import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final h f51687e = new h(null, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final NullabilityQualifier f51688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final MutabilityQualifier f51689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51691d;

    public h(@Nullable NullabilityQualifier nullabilityQualifier, @Nullable MutabilityQualifier mutabilityQualifier, boolean z12, boolean z13) {
        this.f51688a = nullabilityQualifier;
        this.f51689b = mutabilityQualifier;
        this.f51690c = z12;
        this.f51691d = z13;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f51688a == hVar.f51688a && this.f51689b == hVar.f51689b && this.f51690c == hVar.f51690c && this.f51691d == hVar.f51691d;
    }

    public final int hashCode() {
        NullabilityQualifier nullabilityQualifier = this.f51688a;
        int iHashCode = (nullabilityQualifier == null ? 0 : nullabilityQualifier.hashCode()) * 31;
        MutabilityQualifier mutabilityQualifier = this.f51689b;
        return ((((iHashCode + (mutabilityQualifier != null ? mutabilityQualifier.hashCode() : 0)) * 31) + (this.f51690c ? 1231 : 1237)) * 31) + (this.f51691d ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb2.append(this.f51688a);
        sb2.append(", mutability=");
        sb2.append(this.f51689b);
        sb2.append(", definitelyNotNull=");
        sb2.append(this.f51690c);
        sb2.append(", isNullabilityQualifierForWarning=");
        return androidx.recyclerview.widget.c.c(sb2, this.f51691d, ')');
    }

    public /* synthetic */ h(NullabilityQualifier nullabilityQualifier, boolean z12) {
        this(nullabilityQualifier, null, z12, false);
    }
}
