package gi1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import ei1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f53725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static Boolean f53726b;

    @KeepForSdk
    public static synchronized boolean a(@NonNull Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f53725a;
        if (context2 != null && (bool = f53726b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f53726b = null;
        if (i.a()) {
            f53726b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f53726b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f53726b = Boolean.FALSE;
            }
        }
        f53725a = applicationContext;
        return f53726b.booleanValue();
    }
}
