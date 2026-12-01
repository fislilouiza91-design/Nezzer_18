package com.alibaba.aliexpresshd.home.manager;

import com.alibaba.sky.auth.user.pojo.SkyBindPhoneSendCodeResult;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$scheduleNextSwitch$1;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10342c;

    public /* synthetic */ l(Object obj, Object obj2, int i12) {
        this.f10340a = i12;
        this.f10341b = obj;
        this.f10342c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10340a) {
            case 0:
                p.d((p) this.f10341b, (BottomNavigationView) this.f10342c);
                break;
            case 1:
                com.aliexpress.android.aesearch.common.searchbar.ui.e.a((com.aliexpress.android.aesearch.common.searchbar.ui.e) this.f10341b, (CommonSearchBarViewModel$scheduleNextSwitch$1) this.f10342c);
                break;
            default:
                com.aliexpress.sky.user.manager.r.a((m61.i) this.f10341b, (SkyBindPhoneSendCodeResult) this.f10342c);
                break;
        }
    }
}
