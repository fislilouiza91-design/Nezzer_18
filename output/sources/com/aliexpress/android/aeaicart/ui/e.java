package com.aliexpress.android.aeaicart.ui;

import com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder;
import com.aliexpress.module.home.v4.viewholder.ANCVenueWarmUpEntranceViewHolderSimple;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16732b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f16731a = i12;
        this.f16732b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16731a) {
            case 0:
                CartPageFragment.H2((CartPageFragment) this.f16732b);
                break;
            case 1:
                PagerFloorHolder.T((PagerFloorHolder) this.f16732b);
                break;
            case 2:
                ANCVenueWarmUpEntranceViewHolderSimple.m0((ANCVenueWarmUpEntranceViewHolderSimple) this.f16732b);
                break;
            case 3:
                aj1.j.e("Traffic_Entrance_Outside", (HashMap) this.f16732b);
                break;
            default:
                SkyCreatePasskeyActivity.r((SkyCreatePasskeyActivity) this.f16732b);
                break;
        }
    }
}
