package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class r {

    @NotNull
    public static final c a = new c(JvmPrimitiveType.BOOLEAN);

    @NotNull
    public static final c b = new c(JvmPrimitiveType.CHAR);

    @NotNull
    public static final c c = new c(JvmPrimitiveType.BYTE);

    @NotNull
    public static final c d = new c(JvmPrimitiveType.SHORT);

    @NotNull
    public static final c e = new c(JvmPrimitiveType.INT);

    @NotNull
    public static final c f = new c(JvmPrimitiveType.FLOAT);

    @NotNull
    public static final c g = new c(JvmPrimitiveType.LONG);

    @NotNull
    public static final c h = new c(JvmPrimitiveType.DOUBLE);

    public static final class a extends r {

        @NotNull
        public final r i;

        public a(@NotNull r elementType) {
            kotlin.jvm.internal.i.f(elementType, "elementType");
            this.i = elementType;
        }
    }

    public static final class b extends r {

        @NotNull
        public final String i;

        public b(@NotNull String internalName) {
            kotlin.jvm.internal.i.f(internalName, "internalName");
            this.i = internalName;
        }
    }

    public static final class c extends r {

        @Nullable
        public final JvmPrimitiveType i;

        public c(@Nullable JvmPrimitiveType jvmPrimitiveType) {
            this.i = jvmPrimitiveType;
        }
    }

    @NotNull
    public final String toString() {
        return s.b(this);
    }
}
