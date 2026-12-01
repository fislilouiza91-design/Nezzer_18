package b0;

import android.content.Context;
import android.taobao.windvane.extra.uc.g;
import com.uc.webview.export.WebView;
import java.io.File;
import y.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f4459b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4460a = false;

    public static a a() {
        if (f4459b == null) {
            synchronized (a.class) {
                try {
                    if (f4459b == null) {
                        f4459b = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f4459b;
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        return f.f16985a.f17006t == 0 && new File(g.a(context)).exists();
    }

    public final boolean c() {
        return this.f4460a && WebView.getCoreType() == 3;
    }
}
