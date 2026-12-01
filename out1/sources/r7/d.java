package r7;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f15616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15617c;

    @JvmOverloads
    public d() {
        this(3, (Map) null);
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return this.f15616b;
    }

    @JvmOverloads
    public d(@Nullable Map<String, ? extends Object> map, @NotNull String str) {
        super(map);
        this.f15616b = map;
        this.f15617c = str;
    }

    @JvmOverloads
    public /* synthetic */ d(int i10, Map map) {
        this((Map<String, ? extends Object>) ((i10 & 1) != 0 ? null : map), "result");
    }
}
