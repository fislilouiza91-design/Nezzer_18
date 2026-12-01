package ph;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f65703a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<a> f65704b = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    public interface a {
        void onBackground();

        void onForeground();
    }

    public static void a(boolean z12) {
        int i12 = 0;
        e.f("UTServerAppStatusTrigger", "postAppStatus mIsAppOnForeground", Boolean.valueOf(f65703a), "isAppOnForeground", Boolean.valueOf(z12));
        f65703a = z12;
        while (true) {
            List<a> list = f65704b;
            if (i12 >= list.size()) {
                return;
            }
            if (z12) {
                list.get(i12).onForeground();
            } else {
                list.get(i12).onBackground();
            }
            i12++;
        }
    }
}
