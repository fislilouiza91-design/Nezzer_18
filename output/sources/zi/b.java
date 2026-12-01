package zi;

import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.core.app.u;
import androidx.core.app.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f75384a;

    public static String b() {
        try {
            PackageManager packageManager = d.f75385b.f75386a.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(d.f75385b.f75386a.getApplicationContext().getPackageName(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public final void a(@NonNull String str, String str2) {
        if (str.trim().length() == 0) {
            throw new IllegalArgumentException("Big Text Style Must Not Be Empty!");
        }
        u uVar = new u();
        uVar.f2259e = v.b(str);
        if (str2 != null) {
            uVar.f2290c = v.b(str2);
            uVar.f2291d = true;
        }
        this.f75384a.j(uVar);
    }

    public final void c(String str) {
        if (str == null || str.trim().length() == 0) {
            str = b();
        }
        this.f75384a.e(str);
    }
}
