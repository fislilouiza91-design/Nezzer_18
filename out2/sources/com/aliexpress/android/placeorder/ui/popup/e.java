package com.aliexpress.android.placeorder.ui.popup;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements g0, zg0.c {
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return POBaseDialogFragment.E2(view, windowInsetsCompat);
    }

    public void onConfigUpdate(String str, Map map) {
        x40.d.b(str, map);
    }
}
