package dm1;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static String a(String str) {
        Context context = android.taobao.windvane.connect.b.x;
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.getMessage();
            return "";
        } catch (Exception e2) {
            e2.getMessage();
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
