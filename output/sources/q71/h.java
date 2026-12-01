package q71;

import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f66310a;

    static {
        PackageInfo packageInfo;
        try {
            packageInfo = g.a().f66308a.getPackageManager().getPackageInfo(g.a().f66308a.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        g.a().f66308a.getPackageName();
        f66310a = packageInfo != null ? packageInfo.versionName : null;
    }
}
