package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f58317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58318b;

    public i1(@NotNull String str, boolean z12) {
        this.f58317a = str;
        this.f58318b = z12;
    }

    @Nullable
    public Integer a(@NotNull i1 visibility) {
        kotlin.jvm.internal.i.f(visibility, "visibility");
        Map<i1, Integer> map = h1.f58307a;
        if (this == visibility) {
            return 0;
        }
        Map<i1, Integer> map2 = h1.f58307a;
        Integer num = map2.get(this);
        Integer num2 = map2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    @NotNull
    public String b() {
        return this.f58317a;
    }

    @NotNull
    public i1 c() {
        return this;
    }

    @NotNull
    public final String toString() {
        return b();
    }
}
