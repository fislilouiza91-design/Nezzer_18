package com.aliexpress.framework.base;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.braintreepayments.api.r;
import com.braintreepayments.api.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements g0 {
    public static String a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void b(z zVar, String str, String str2, String str3, boolean z12) {
        zVar.b(new r(zVar, str, str2, str3, z12));
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return AEBasicActivity.lambda$initGeneralUI$0(view, windowInsetsCompat);
    }
}
