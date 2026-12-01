package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface x0 {

    public static final class a implements x0 {

        @NotNull
        public static final a a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.x0
        @NotNull
        public final Collection a(@NotNull kotlin.reflect.jvm.internal.impl.types.e1 currentTypeConstructor, @NotNull Collection superTypes, @NotNull dw1.u0 u0Var, @NotNull dw1.v0 v0Var) {
            kotlin.jvm.internal.i.f(currentTypeConstructor, "currentTypeConstructor");
            kotlin.jvm.internal.i.f(superTypes, "superTypes");
            return superTypes;
        }
    }

    @NotNull
    Collection a(@NotNull kotlin.reflect.jvm.internal.impl.types.e1 e1Var, @NotNull Collection collection, @NotNull dw1.u0 u0Var, @NotNull dw1.v0 v0Var);
}
