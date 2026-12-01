package vv1;

import cw1.l;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {

    @NotNull
    public static final k a = new k();

    public static final class a implements bw1.a {

        @NotNull
        public final s b;

        public a(@NotNull s javaElement) {
            kotlin.jvm.internal.i.f(javaElement, "javaElement");
            this.b = javaElement;
        }

        @Override // bw1.a
        public final s a() {
            return this.b;
        }

        @NotNull
        public final String toString() {
            return a.class.getName() + ": " + this.b;
        }
    }

    @NotNull
    public final a a(@NotNull l javaElement) {
        kotlin.jvm.internal.i.f(javaElement, "javaElement");
        return new a((s) javaElement);
    }
}
