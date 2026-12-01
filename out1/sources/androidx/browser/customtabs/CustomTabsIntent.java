package androidx.browser.customtabs;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CustomTabsIntent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Intent f758a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ColorScheme {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ShareState {
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f759a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f760b = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f761c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f762d = true;
    }

    public CustomTabsIntent(@NonNull Intent intent) {
        this.f758a = intent;
    }

    public final void a(@NonNull Context context, @NonNull Uri uri) {
        Intent intent = this.f758a;
        intent.setData(uri);
        ContextCompat.a.b(context, intent, null);
    }
}
