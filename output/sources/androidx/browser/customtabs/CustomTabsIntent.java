package androidx.browser.customtabs;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CustomTabsIntent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Intent f1286a;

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
        public final Intent f1287a = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f1288b = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1289c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1290d = true;
    }

    public CustomTabsIntent(@NonNull Intent intent) {
        this.f1286a = intent;
    }

    public final void a(@NonNull Context context, @NonNull Uri uri) {
        Intent intent = this.f1286a;
        intent.setData(uri);
        ContextCompat.a.b(context, intent, null);
    }
}
