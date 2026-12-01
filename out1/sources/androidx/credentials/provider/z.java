package androidx.credentials.provider;

import android.os.Bundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f2208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Bundle f2209c;

    public z(@NotNull Bundle bundle, @NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "id");
        this.f2207a = str;
        this.f2208b = str2;
        this.f2209c = bundle;
    }
}
