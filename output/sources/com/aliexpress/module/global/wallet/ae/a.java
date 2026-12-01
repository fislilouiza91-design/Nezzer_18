package com.aliexpress.module.global.wallet.ae;

import com.alibaba.fastjson.JSONArray;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindCPFFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31162b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f31161a = i12;
        this.f31162b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31161a) {
            case 0:
                AEWalletBindCardActivity.n((AEWalletBindCardActivity) this.f31162b);
                break;
            case 1:
                KRHomeViewPagerFragment.m81onVisible$lambda25((KRHomeViewPagerFragment) this.f31162b);
                break;
            case 2:
                RebindCPFFragment.x3((RebindCPFFragment) this.f31162b);
                break;
            case 3:
                BaseLawfulPermChecker.b.c((BaseLawfulPermChecker) this.f31162b);
                break;
            default:
                nw.d.d((JSONArray) this.f31162b);
                break;
        }
    }
}
