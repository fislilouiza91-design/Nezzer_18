package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nClassifierBasedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassifierBasedTypeConstructor.kt\norg/jetbrains/kotlin/types/ClassifierBasedTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public abstract class m implements e1 {
    public int a;

    public abstract boolean d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar);

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e1) && obj.hashCode() == hashCode()) {
            e1 e1Var = (e1) obj;
            if (e1Var.getParameters().size() == getParameters().size()) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = b();
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = e1Var.b();
                if (fVarB2 == null || qw1.i.f(fVarB) || iw1.h.o(fVarB) || qw1.i.f(fVarB2) || iw1.h.o(fVarB2)) {
                    return false;
                }
                return d(fVarB2);
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = b();
        int iIdentityHashCode = (qw1.i.f(fVarB) || iw1.h.o(fVarB)) ? System.identityHashCode(this) : iw1.h.g(fVarB).a.hashCode();
        this.a = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
