package com.aliexpress.android.aeaicart.ui;

import com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder;
import com.aliexpress.module.home.v4.viewholder.ANCVenueWarmUpEntranceViewHolderSimple;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CartPageFragment.H2((CartPageFragment) this.b);
                break;
            case 1:
                PagerFloorHolder.T((PagerFloorHolder) this.b);
                break;
            case 2:
                ANCVenueWarmUpEntranceViewHolderSimple.m0((ANCVenueWarmUpEntranceViewHolderSimple) this.b);
                break;
            case 3:
                aj1.j.e("Traffic_Entrance_Outside", (HashMap) this.b);
                break;
            default:
                SkyCreatePasskeyActivity.r((SkyCreatePasskeyActivity) this.b);
                break;
        }
    }
}
