package com.facebook.internal;

import android.net.Uri;
import com.facebook.AccessToken;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    @NotNull
    public final Uri a;

    @Nullable
    public final com.aliexpress.android.aehome.page.repo.w b;
    public final boolean c;

    @NotNull
    public final Object d;

    public interface a {
    }

    public static final class b {
        @JvmStatic
        @NotNull
        public static Uri a(int i, int i2, @Nullable String str, @Nullable String str2) {
            q0.f(str, "userId");
            int iMax = Math.max(i, 0);
            int iMax2 = Math.max(i2, 0);
            if (iMax == 0 && iMax2 == 0) {
                throw new IllegalArgumentException("Either width or height must be greater than 0");
            }
            int i3 = j0.a;
            Uri.Builder builderPath = Uri.parse(String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.p.f()}, 1))).buildUpon().path(String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{com.facebook.p.e(), str}, 2)));
            if (iMax2 != 0) {
                builderPath.appendQueryParameter("height", String.valueOf(iMax2));
            }
            if (iMax != 0) {
                builderPath.appendQueryParameter("width", String.valueOf(iMax));
            }
            builderPath.appendQueryParameter("migration_overrides", "{october_2012:true}");
            if (!p0.A(str2)) {
                builderPath.appendQueryParameter(AccessToken.ACCESS_TOKEN_KEY, str2);
            } else if (!p0.A(com.facebook.p.c()) && !p0.A(com.facebook.p.b())) {
                builderPath.appendQueryParameter(AccessToken.ACCESS_TOKEN_KEY, com.facebook.p.b() + '|' + com.facebook.p.c());
            }
            Uri uriBuild = builderPath.build();
            kotlin.jvm.internal.i.e(uriBuild, "builder.build()");
            return uriBuild;
        }
    }

    public w(Uri uri, com.aliexpress.android.aehome.page.repo.w wVar, boolean z, Object obj) {
        this.a = uri;
        this.b = wVar;
        this.c = z;
        this.d = obj;
    }
}
