package mtopsdk.common.util;

import ag0.i;
import android.content.Context;
import android.content.SharedPreferences;
import com.braintreepayments.api.c3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f62173a;

    public static String a(Context context, String str, String str2, String str3) {
        if (context != null && !c3.c(str) && !c3.c(str3)) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
                if (!c3.e(str2)) {
                    return sharedPreferences.getString(str3, null);
                }
                return sharedPreferences.getString(str2 + str3, null);
            } catch (Exception unused) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                    StringBuilder sbC = i.c("[getConfigItem] getConfigItem error,store=", str, ",keyprefix=", str2, ",key=");
                    sbC.append(str3);
                    TBSdkLog.i("mtopsdk.ConfigStoreManager", null, sbC.toString());
                }
            }
        }
        return null;
    }

    public static b b() {
        if (f62173a == null) {
            synchronized (b.class) {
                try {
                    if (f62173a == null) {
                        f62173a = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f62173a;
    }

    public static void c(Context context, String str, String str2, String str3, String str4) {
        if (context == null || c3.c(str) || c3.c(str3)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            if (c3.e(str2)) {
                editorEdit.putString(str2 + str3, str4);
            } else {
                editorEdit.putString(str3, str4);
            }
            editorEdit.apply();
        } catch (Exception unused) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
                StringBuilder sbC = i.c("[saveConfigItem] saveConfigItem error,store=", str, ",keyprefix=", str2, ",key=");
                sbC.append(str3);
                TBSdkLog.i("mtopsdk.ConfigStoreManager", null, sbC.toString());
            }
        }
    }
}
