package com.aliexpress.adc.dev.devtools.pannel;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15515a;

    public /* synthetic */ b(int i12) {
        this.f15515a = i12;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f15515a) {
            case 0:
                ADCDevFragment.a.b.S(view);
                break;
            default:
                AISkuSKUBottomBarView.m52setPlusAndMinusBtnVisibility$lambda20(view);
                break;
        }
    }
}
