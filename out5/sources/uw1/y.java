package uw1;

import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class y implements f {

    @NotNull
    public final kv1.l<qv1.l, e0> a;

    @NotNull
    public final String b;

    public static final class a extends y {

        @NotNull
        public static final a c = new a("Boolean", x.a);
    }

    public static final class b extends y {

        @NotNull
        public static final b c = new b("Int", z.a);
    }

    public static final class c extends y {

        @NotNull
        public static final c c = new c("Unit", a0.a);
    }

    public y(String str, kv1.l lVar) {
        this.a = lVar;
        this.b = "must return ".concat(str);
    }

    @Override // uw1.f
    public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return kotlin.jvm.internal.i.a(javaMethodDescriptor.g, this.a.invoke(DescriptorUtilsKt.e(javaMethodDescriptor)));
    }

    @Override // uw1.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // uw1.f
    @NotNull
    public final String getDescription() {
        return this.b;
    }
}
