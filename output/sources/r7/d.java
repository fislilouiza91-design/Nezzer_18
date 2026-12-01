package r7;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f67092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f67093c;

    @JvmOverloads
    public d() {
        this(3, (Map) null);
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return this.f67092b;
    }

    @JvmOverloads
    public d(@Nullable Map<String, ? extends Object> map, @NotNull String str) {
        super(map);
        this.f67092b = map;
        this.f67093c = str;
    }

    @JvmOverloads
    public /* synthetic */ d(int i12, Map map) {
        this((Map<String, ? extends Object>) ((i12 & 1) != 0 ? null : map), "result");
    }
}
