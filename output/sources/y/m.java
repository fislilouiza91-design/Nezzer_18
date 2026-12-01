package y;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f73627a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f73628b = new ConcurrentHashMap();

    public static class a implements zg0.d {
        @Override // zg0.d
        public final void onConfigUpdate(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a1.b.b().a(new n(str));
        }
    }

    static {
        String strE = zg0.a.e("ae_windvane_config", new a());
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        a1.b.b().a(new n(strE));
    }
}
