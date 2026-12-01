package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.Intent;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIDetailBottomBarHelper.r((AIDetailBottomBarHelper) this.b, (Integer) obj);
                break;
            case 1:
                KRHomeFragmentV5.R2((KRHomeFragmentV5) this.b, (Boolean) obj);
                break;
            case 2:
                SubmitButtonWithCheckVH.X((SubmitButtonWithCheckVH) this.b, (Intent) obj);
                break;
            default:
                dw.a.q((AEBasicFragment) this.b, (String) obj);
                break;
        }
    }
}
