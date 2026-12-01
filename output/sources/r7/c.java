package r7;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f67090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f67091c;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public c(int i12, Map map) {
        map = (i12 & 1) != 0 ? null : map;
        super(map);
        this.f67090b = map;
        this.f67091c = "result";
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return this.f67090b;
    }
}
