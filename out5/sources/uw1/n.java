package uw1;

import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n implements f {

    @NotNull
    public final String a;

    public static final class a extends n {

        @NotNull
        public static final a b = new a("must be a member function");

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return javaMethodDescriptor.j != null;
        }
    }

    public static final class b extends n {

        @NotNull
        public static final b b = new b("must be a member or an extension function");

        @Override // uw1.f
        public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
            return (javaMethodDescriptor.j == null && javaMethodDescriptor.i == null) ? false : true;
        }
    }

    public n(String str) {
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
