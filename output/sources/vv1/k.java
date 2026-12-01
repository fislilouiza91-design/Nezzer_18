package vv1;

import cw1.l;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f71773a = new k();

    public static final class a implements bw1.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final s f71774b;

        public a(@NotNull s javaElement) {
            kotlin.jvm.internal.i.f(javaElement, "javaElement");
            this.f71774b = javaElement;
        }

        @Override // bw1.a
        public final s a() {
            return this.f71774b;
        }

        @NotNull
        public final String toString() {
            return a.class.getName() + ": " + this.f71774b;
        }
    }

    @NotNull
    public final a a(@NotNull l javaElement) {
        kotlin.jvm.internal.i.f(javaElement, "javaElement");
        return new a((s) javaElement);
    }
}
