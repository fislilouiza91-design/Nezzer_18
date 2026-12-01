package a7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.airbnb.lottie.j;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import d7.e;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f257e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.b f260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f261d;

    public b(Drawable.Callback callback, String str, com.airbnb.lottie.b bVar, HashMap map) {
        this.f259b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f259b = str.concat(MMYYInputEditText.Separator);
        }
        if (callback instanceof View) {
            this.f258a = ((View) callback).getContext();
            this.f261d = map;
            this.f260c = bVar;
        } else {
            e.b("LottieDrawable must be inside of a view for images to work.");
            this.f261d = new HashMap();
            this.f258a = null;
        }
    }

    public final void a(String str, @Nullable Bitmap bitmap) {
        synchronized (f257e) {
            ((j) this.f261d.get(str)).f8595d = bitmap;
        }
    }
}
