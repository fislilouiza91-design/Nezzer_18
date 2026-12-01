package com.alibaba.aliexpress.android.search.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.aliexpress.module.webview.PageLayerManager;
import com.lazada.msg.ui.quickandautoreply.QuickReplyEditActivity;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements g0, zg0.c {
    public static View a(int i10, ViewGroup viewGroup, ViewGroup viewGroup2, String str, boolean z10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup2, z10);
        kotlin.jvm.internal.i.e(viewInflate, str);
        return viewInflate;
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = QuickReplyEditActivity.k;
        WindowInsetsCompat.k kVar = windowInsetsCompat.f1911a;
        o1.b bVarF = kVar.f(7);
        view.setPadding(0, bVarF.f14916b, 0, Math.max(bVarF.f14918d, kVar.f(8).f14918d));
        return windowInsetsCompat;
    }

    public void onConfigUpdate(String str, Map map) {
        PageLayerManager.a(str, map);
    }
}
