package com.aliexpress.android.aesearch.category.module.categorynav;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.placeorder.biz.ui.DxNetOnActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements g0 {
    public static StringBuilder a(String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(ky.b.a(str));
        sb2.append(str2);
        return new StringBuilder(str3);
    }

    public static List b() {
        return Collections.synchronizedList(new ArrayList());
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return DxNetOnActivity.s(view, windowInsetsCompat);
    }
}
