package ph;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15340a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<a> f15341b = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    public interface a {
        void onBackground();

        void onForeground();
    }

    public static void a(boolean z10) {
        int i10 = 0;
        e.f("UTServerAppStatusTrigger", "postAppStatus mIsAppOnForeground", Boolean.valueOf(f15340a), "isAppOnForeground", Boolean.valueOf(z10));
        f15340a = z10;
        while (true) {
            List<a> list = f15341b;
            if (i10 >= list.size()) {
                return;
            }
            if (z10) {
                list.get(i10).onForeground();
            } else {
                list.get(i10).onBackground();
            }
            i10++;
        }
    }
}
