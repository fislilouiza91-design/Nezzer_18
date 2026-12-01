package com.alibaba.aliexpresshd.home.ui;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8568b;

    public /* synthetic */ y(Object obj, int i10) {
        this.f8567a = i10;
        this.f8568b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8567a) {
            case 0:
                MainActivity.C((MainActivity) this.f8568b);
                break;
            case 1:
                com.alibaba.global.payment.ui.utils.p.a((View) this.f8568b);
                break;
            case 2:
                AIDetailBottomBarHelper.c((AIDetailBottomBarHelper) this.f8568b);
                break;
            case 3:
                KRHomeFragmentV5.Z2((KRHomeFragmentV5) this.f8568b);
                break;
            default:
                com.aliexpress.sky.user.ui.newloginandregister.view.u0.d((SkyLoginOrRegisterFragment) this.f8568b);
                break;
        }
    }
}
