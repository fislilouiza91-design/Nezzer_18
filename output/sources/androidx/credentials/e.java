package androidx.credentials;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.service.nav.Nav;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements androidx.core.view.g0, zg0.d, zg0.c {
    public static Bundle a(String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        bundle.putString(str3, str4);
        return bundle;
    }

    public static String b(long j12, String str) {
        return str + j12;
    }

    public static void c(Activity activity, Bundle bundle, String str) {
        Nav.d(activity).C(bundle).z(str);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f2439a.f(2).f63597d);
        return windowInsetsCompat;
    }

    @Override // zg0.d
    public void onConfigUpdate(String str) {
        eu0.j.a(str);
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        za.b.a(str, map);
    }
}
