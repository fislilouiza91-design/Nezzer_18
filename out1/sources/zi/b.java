package zi;

import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.core.app.u;
import androidx.core.app.v;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f17476a;

    public static String b() {
        try {
            PackageManager packageManager = d.f17477b.f17478a.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(d.f17477b.f17478a.getApplicationContext().getPackageName(), 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public final void a(@NonNull String str, String str2) {
        if (str.trim().length() == 0) {
            throw new IllegalArgumentException("Big Text Style Must Not Be Empty!");
        }
        u uVar = new u();
        uVar.f1731e = v.b(str);
        if (str2 != null) {
            uVar.f1762c = v.b(str2);
            uVar.f1763d = true;
        }
        this.f17476a.j(uVar);
    }

    public final void c(String str) {
        if (str == null || str.trim().length() == 0) {
            str = b();
        }
        this.f17476a.e(str);
    }
}
