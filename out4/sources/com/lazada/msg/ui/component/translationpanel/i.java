package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.ahe.android.hybridengine.AHEEngineConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class i implements g0 {
    public static AHEEngineConfig a(String str, boolean z) {
        return new AHEEngineConfig.a(str).k(z).d().a();
    }

    public static void b(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        String str = TranslationSettingActivity.EXTRA_ACCOUNT_ID;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.a.f(2).d);
        return windowInsetsCompat;
    }
}
