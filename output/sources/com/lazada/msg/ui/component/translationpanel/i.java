package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.ahe.android.hybridengine.AHEEngineConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class i implements g0 {
    public static AHEEngineConfig a(String str, boolean z12) {
        return new AHEEngineConfig.a(str).k(z12).d().a();
    }

    public static void b(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        String str = TranslationSettingActivity.EXTRA_ACCOUNT_ID;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), windowInsetsCompat.f2439a.f(2).f63597d);
        return windowInsetsCompat;
    }
}
