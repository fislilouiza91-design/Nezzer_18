package r7;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f15614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15615c;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public c(int i10, Map map) {
        map = (i10 & 1) != 0 ? null : map;
        super(map);
        this.f15614b = map;
        this.f15615c = "result";
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return this.f15614b;
    }
}
