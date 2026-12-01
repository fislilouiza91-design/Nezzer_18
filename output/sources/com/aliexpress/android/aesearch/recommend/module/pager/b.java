package com.aliexpress.android.aesearch.recommend.module.pager;

import com.aliexpress.module.home.v4.viewholder.ANCVenueWarmUpEntranceViewHolderSimple;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19081b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f19080a = i12;
        this.f19081b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19080a) {
            case 0:
                PagerFloorHolder.S((PagerFloorHolder) this.f19081b);
                break;
            case 1:
                ANCVenueWarmUpEntranceViewHolderSimple.n0((ANCVenueWarmUpEntranceViewHolderSimple) this.f19081b);
                break;
            default:
                SkyCreatePasskeyActivity.w((SkyCreatePasskeyActivity) this.f19081b);
                break;
        }
    }
}
