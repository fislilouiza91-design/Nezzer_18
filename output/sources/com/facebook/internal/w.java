package com.facebook.internal;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Uri f42719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final com.aliexpress.android.aehome.page.repo.w f42720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f42721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f42722d;

    public interface a {
    }

    public static final class b {
        @JvmStatic
        @NotNull
        public static Uri a(int i12, int i13, @Nullable String str, @Nullable String str2) {
            q0.f(str, "userId");
            int iMax = Math.max(i12, 0);
            int iMax2 = Math.max(i13, 0);
            if (iMax == 0 && iMax2 == 0) {
                throw new IllegalArgumentException("Either width or height must be greater than 0");
            }
            int i14 = j0.f42606a;
            Uri.Builder builderPath = Uri.parse(String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.p.f()}, 1))).buildUpon().path(String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{com.facebook.p.e(), str}, 2)));
            if (iMax2 != 0) {
                builderPath.appendQueryParameter("height", String.valueOf(iMax2));
            }
            if (iMax != 0) {
                builderPath.appendQueryParameter("width", String.valueOf(iMax));
            }
            builderPath.appendQueryParameter("migration_overrides", "{october_2012:true}");
            if (!p0.A(str2)) {
                builderPath.appendQueryParameter("access_token", str2);
            } else if (!p0.A(com.facebook.p.c()) && !p0.A(com.facebook.p.b())) {
                builderPath.appendQueryParameter("access_token", com.facebook.p.b() + '|' + com.facebook.p.c());
            }
            Uri uriBuild = builderPath.build();
            kotlin.jvm.internal.i.e(uriBuild, "builder.build()");
            return uriBuild;
        }
    }

    public w(Uri uri, com.aliexpress.android.aehome.page.repo.w wVar, boolean z12, Object obj) {
        this.f42719a = uri;
        this.f42720b = wVar;
        this.f42721c = z12;
        this.f42722d = obj;
    }
}
