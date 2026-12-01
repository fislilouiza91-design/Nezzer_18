package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l extends g<kotlin.l> {

    public static final class a extends l {

        @NotNull
        public final String b;

        public a(@NotNull String str) {
            super(kotlin.l.a);
            this.b = str;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
        public final e0 a(kotlin.reflect.jvm.internal.impl.descriptors.z module) {
            kotlin.jvm.internal.i.f(module, "module");
            return qw1.i.c(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
        @NotNull
        public final String toString() {
            return this.b;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final kotlin.l b() {
        throw new UnsupportedOperationException();
    }
}
