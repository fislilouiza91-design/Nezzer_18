package androidx.core.content;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PermissionChecker {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface PermissionResult {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0084 A[RETURN] */
    public static int a(@NonNull Context context, @NonNull String str) {
        int iA;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            int i10 = Build.VERSION.SDK_INT;
            String strD = i10 >= 23 ? androidx.core.app.h.d(str) : null;
            if (strD != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                int iC = 1;
                if (iMyUid2 == iMyUid && androidx.core.util.b.a(packageName2, packageName)) {
                    if (i10 >= 29) {
                        AppOpsManager appOpsManagerC = i.c(context);
                        iA = i.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                        if (iA == 0) {
                            iA = i.a(appOpsManagerC, strD, iMyUid, i.b(context));
                        }
                    } else if (i10 >= 23) {
                        iC = androidx.core.app.h.c((AppOpsManager) androidx.core.app.h.a(context, AppOpsManager.class), strD, packageName);
                    }
                    if (iA == 0) {
                        return -2;
                    }
                } else if (i10 >= 23) {
                    iC = androidx.core.app.h.c((AppOpsManager) androidx.core.app.h.a(context, AppOpsManager.class), strD, packageName);
                }
                iA = iC;
                if (iA == 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }
}
