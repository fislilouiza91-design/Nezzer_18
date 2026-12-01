package dm1;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static String a(String str) {
        Context context = android.taobao.windvane.connect.b.f792x;
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
            return "";
        } catch (Exception e13) {
            e13.getMessage();
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
