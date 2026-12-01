package uv1;

import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h1;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends i1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f71042c = new b("protected_and_package", true);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @Nullable
    public final Integer a(@NotNull i1 visibility) {
        i.f(visibility, "visibility");
        if (equals(visibility)) {
            return 0;
        }
        if (visibility == h1.b.f58309c) {
            return null;
        }
        Map<i1, Integer> map = h1.f58307a;
        return visibility == h1.e.f58312c || visibility == h1.f.f58313c ? 1 : -1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @NotNull
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i1
    @NotNull
    public final i1 c() {
        return h1.g.f58314c;
    }
}
