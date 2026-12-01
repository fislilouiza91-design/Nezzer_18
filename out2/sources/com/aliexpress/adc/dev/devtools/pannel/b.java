package com.aliexpress.adc.dev.devtools.pannel;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ADCDevFragment.a.b.S(view);
                break;
            default:
                AISkuSKUBottomBarView.m799setPlusAndMinusBtnVisibility$lambda20(view);
                break;
        }
    }
}
