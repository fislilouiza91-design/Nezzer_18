package ei1;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class l {
    @KeepForSdk
    public static boolean a(int i, @NonNull Context context) {
        if (b(context, i, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                com.google.android.gms.common.l lVarA = com.google.android.gms.common.l.a(context);
                lVarA.getClass();
                if (packageInfo != null && (com.google.android.gms.common.l.d(packageInfo, false) || (com.google.android.gms.common.l.d(packageInfo, true) && com.google.android.gms.common.k.b(lVarA.a)))) {
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    @KeepForSdk
    @TargetApi(19)
    public static boolean b(@NonNull Context context, int i, @NonNull String str) {
        gi1.b bVarA = gi1.c.a(context);
        bVarA.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) bVarA.a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
