package uv1;

import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h1;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends i1 {

    @NotNull
    public static final a c = new a("package", false);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @Nullable
    public final Integer a(@NotNull i1 visibility) {
        i.f(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        Map<i1, Integer> map = h1.a;
        return (visibility == h1.e.c || visibility == h1.f.c) ? 1 : -1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @NotNull
    public final String b() {
        return "public/*package*/";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @NotNull
    public final i1 c() {
        return h1.g.c;
    }
}
