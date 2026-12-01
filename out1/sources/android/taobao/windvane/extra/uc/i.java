package android.taobao.windvane.extra.uc;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.module.view.settings.NotificationSettingsFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements j4.a, g0 {
    public static String b(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    @Override // j4.a
    public void a(ArrayList arrayList, ArrayList arrayList2) {
        NewHomeFragment.J2(arrayList, arrayList2);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return NotificationSettingsFragment.O2(view, windowInsetsCompat);
    }
}
