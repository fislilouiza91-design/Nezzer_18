package ei1;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.SideEffectFree;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static Boolean f52237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static Boolean f52238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Boolean f52239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Boolean f52240d;

    @SideEffectFree
    @KeepForSdk
    @TargetApi(20)
    public static boolean a(@NonNull Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f52237a == null) {
            f52237a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f52237a.booleanValue();
    }

    @KeepForSdk
    @TargetApi(26)
    public static boolean b(@NonNull Context context) {
        if (a(context) && Build.VERSION.SDK_INT < 24) {
            return true;
        }
        if (f52238b == null) {
            f52238b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f52238b.booleanValue()) {
            return !i.a() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }
}
