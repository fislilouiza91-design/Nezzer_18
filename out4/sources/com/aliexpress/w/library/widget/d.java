package com.aliexpress.w.library.widget;

import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CodeInputView.a((CodeInputView) this.b, (TextView) this.c);
                break;
            default:
                SkyLoginRegisterGuideFragmentV3.T2((SkyLoginRegisterGuideFragmentV3) this.b, (LoginConfigs) this.c);
                break;
        }
    }
}
