package r7;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f67087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f67088c;

    @JvmOverloads
    public a() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a(String code, String msg, int i12) {
        super(null);
        msg = (i12 & 2) != 0 ? "" : msg;
        i.g(code, "code");
        i.g(msg, "msg");
        this.f67087b = code;
        this.f67088c = msg;
    }

    @Override // r7.b
    @Nullable
    public final Map<String, Object> a() {
        return null;
    }
}
