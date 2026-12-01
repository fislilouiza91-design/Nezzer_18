package a7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.j;
import d7.e;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f57e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f58a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f59b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.b f60c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f61d;

    public b(Drawable.Callback callback, String str, com.airbnb.lottie.b bVar, HashMap map) {
        this.f59b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f59b = str.concat("/");
        }
        if (callback instanceof View) {
            this.f58a = ((View) callback).getContext();
            this.f61d = map;
            this.f60c = bVar;
        } else {
            e.b("LottieDrawable must be inside of a view for images to work.");
            this.f61d = new HashMap();
            this.f58a = null;
        }
    }

    public final void a(String str, @Nullable Bitmap bitmap) {
        synchronized (f57e) {
            ((j) this.f61d.get(str)).f6491d = bitmap;
        }
    }
}
