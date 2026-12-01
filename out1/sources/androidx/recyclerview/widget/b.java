package androidx.recyclerview.widget;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.view.settings.NotificationSettingDetailActivity;
import com.taobao.orange.OrangeConfig;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements g0 {
    public static String a(String str, String str2, String str3, String str4) {
        String config = OrangeConfig.getInstance().getConfig(str, str2, str3);
        i.e(config, str4);
        return config;
    }

    public static StringBuilder b(int i10, String str, int i11, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i11);
        sb2.append(str3);
        return sb2;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return NotificationSettingDetailActivity.t(view, windowInsetsCompat);
    }
}
