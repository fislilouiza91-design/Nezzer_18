package com.alibaba.aliexpresshd.home.ui;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q0 implements zg0.c, androidx.core.view.g0 {
    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return ANCCartFragment.P2(view, windowInsetsCompat);
    }

    public void onConfigUpdate(String str, Map map) {
        t0.b(str, map);
    }
}
