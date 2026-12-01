package uw1;

import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d0 implements f {

    @NotNull
    public final String a;

    public static final class a extends d0 {
        public final int b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i) {
            StringBuilder sbA = androidx.core.app.q.a(i, "must have at least ", " value parameter");
            sbA.append(i > 1 ? "s" : "");
            super(sbA.toString());
            this.b = i;
        }

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return javaMethodDescriptor.e().size() >= this.b;
        }
    }

    public static final class b extends d0 {
        public final int b;

        public b() {
            super("must have exactly 2 value parameters");
            this.b = 2;
        }

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return javaMethodDescriptor.e().size() == this.b;
        }
    }

    public static final class c extends d0 {

        @NotNull
        public static final c b = new c("must have no value parameters");

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return javaMethodDescriptor.e().isEmpty();
        }
    }

    public static final class d extends d0 {

        @NotNull
        public static final d b = new d("must have a single value parameter");

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return javaMethodDescriptor.e().size() == 1;
        }
    }

    public d0(String str) {
        this.a = str;
    }

    @Override // uw1.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // uw1.f
    @NotNull
    public final String getDescription() {
        return this.a;
    }
}
