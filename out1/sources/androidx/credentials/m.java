package androidx.credentials;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Bundle f2088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Bundle f2089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Set<ComponentName> f2092f;

    public m(@NotNull String str, @NotNull Bundle bundle, @NotNull Bundle bundle2, boolean z10, boolean z11, @NotNull Set<ComponentName> set) {
        kotlin.jvm.internal.i.f(set, "allowedProviders");
        this.f2087a = str;
        this.f2088b = bundle;
        this.f2089c = bundle2;
        this.f2090d = z10;
        this.f2091e = z11;
        this.f2092f = set;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z11);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z11);
    }
}
