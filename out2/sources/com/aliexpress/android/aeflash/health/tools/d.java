package com.aliexpress.android.aeflash.health.tools;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements e, g0 {
    public final /* synthetic */ int a;

    @Override // com.aliexpress.android.aeflash.health.tools.e
    public Long get() {
        return Long.valueOf(StaticHook.f);
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        switch (this.a) {
            case 1:
                int i = windowInsetsCompat.a.f(2).d;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.bottomMargin = i;
                view.setLayoutParams(layoutParams);
                break;
            default:
                int i2 = windowInsetsCompat.a.f(2).d;
                Integer numValueOf = (Integer) view.getTag(2131366703);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin);
                    view.setTag(2131366703, numValueOf);
                }
                ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = numValueOf.intValue() + i2;
                view.requestLayout();
                break;
        }
        return windowInsetsCompat;
    }
}
