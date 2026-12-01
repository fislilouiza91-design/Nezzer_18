package androidx.credentials.provider;

import androidx.annotation.RestrictTo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final z f2713b;

    public i0(@NotNull String str, @NotNull z zVar) {
        this.f2712a = str;
        this.f2713b = zVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public String a() {
        return this.f2712a;
    }
}
