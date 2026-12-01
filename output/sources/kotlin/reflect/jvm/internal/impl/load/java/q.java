package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final dw1.j f58616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Collection<AnnotationQualifierApplicabilityType> f58617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58618c;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull dw1.j jVar, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z12) {
        kotlin.jvm.internal.i.f(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f58616a = jVar;
        this.f58617b = qualifierApplicabilityTypes;
        this.f58618c = z12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.i.a(this.f58616a, qVar.f58616a) && kotlin.jvm.internal.i.a(this.f58617b, qVar.f58617b) && this.f58618c == qVar.f58618c;
    }

    public final int hashCode() {
        return ((this.f58617b.hashCode() + (this.f58616a.hashCode() * 31)) * 31) + (this.f58618c ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb2.append(this.f58616a);
        sb2.append(", qualifierApplicabilityTypes=");
        sb2.append(this.f58617b);
        sb2.append(", definitelyNotNull=");
        return androidx.recyclerview.widget.c.c(sb2, this.f58618c, ')');
    }

    public q(dw1.j jVar, Collection collection) {
        this(jVar, collection, jVar.f51699a == NullabilityQualifier.NOT_NULL);
    }
}
