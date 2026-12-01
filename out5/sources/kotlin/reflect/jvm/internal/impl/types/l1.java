package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l1 {

    @JvmField
    @NotNull
    public static final a a = new a();

    public static final class a extends l1 {
        @Override // kotlin.reflect.jvm.internal.impl.types.l1
        public final i1 d(e0 e0Var) {
            return null;
        }

        public final String toString() {
            return "Empty TypeSubstitution";
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    @NotNull
    public rv1.g c(@NotNull rv1.g annotations) {
        kotlin.jvm.internal.i.f(annotations, "annotations");
        return annotations;
    }

    @Nullable
    public abstract i1 d(@NotNull e0 e0Var);

    public boolean e() {
        return this instanceof a;
    }

    @NotNull
    public e0 f(@NotNull e0 topLevelType, @NotNull Variance position) {
        kotlin.jvm.internal.i.f(topLevelType, "topLevelType");
        kotlin.jvm.internal.i.f(position, "position");
        return topLevelType;
    }
}
