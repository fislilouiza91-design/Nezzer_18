package androidx.credentials.provider;

import android.os.Bundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f2736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Bundle f2737c;

    public z(@NotNull Bundle bundle, @NotNull String id, @NotNull String str) {
        kotlin.jvm.internal.i.f(id, "id");
        this.f2735a = id;
        this.f2736b = str;
        this.f2737c = bundle;
    }
}
