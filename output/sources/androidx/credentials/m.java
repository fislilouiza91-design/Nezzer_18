package androidx.credentials;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Bundle f2616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Bundle f2617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Set<ComponentName> f2620f;

    public m(@NotNull String str, @NotNull Bundle bundle, @NotNull Bundle bundle2, boolean z12, boolean z13, @NotNull Set<ComponentName> allowedProviders) {
        kotlin.jvm.internal.i.f(allowedProviders, "allowedProviders");
        this.f2615a = str;
        this.f2616b = bundle;
        this.f2617c = bundle2;
        this.f2618d = z12;
        this.f2619e = z13;
        this.f2620f = allowedProviders;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z13);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", z13);
    }
}
