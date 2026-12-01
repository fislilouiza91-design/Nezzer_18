package com.aliexpress.w.library.widget;

import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41021c;

    public /* synthetic */ d(Object obj, Object obj2, int i12) {
        this.f41019a = i12;
        this.f41020b = obj;
        this.f41021c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f41019a) {
            case 0:
                CodeInputView.a((CodeInputView) this.f41020b, (TextView) this.f41021c);
                break;
            default:
                SkyLoginRegisterGuideFragmentV3.T2((SkyLoginRegisterGuideFragmentV3) this.f41020b, (LoginConfigs) this.f41021c);
                break;
        }
    }
}
