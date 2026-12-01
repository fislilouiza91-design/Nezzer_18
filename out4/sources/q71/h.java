package q71;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public static final String a;

    static {
        PackageInfo packageInfo;
        try {
            packageInfo = g.a().a.getPackageManager().getPackageInfo(g.a().a.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        g.a().a.getPackageName();
        a = packageInfo != null ? packageInfo.versionName : null;
    }
}
