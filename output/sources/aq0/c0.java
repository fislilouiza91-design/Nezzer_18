package aq0;

import com.aliexpress.module.cart.anc.biz.components.anc_recomend.addon.AddOnRecommendListPage;
import com.aliexpress.module.cart.impl.CartChoiceBarView;
import com.aliexpress.module.home.v4.viewholder.ANCESVenueWarmUpEntranceViewHolderSimple;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5025b;

    public /* synthetic */ c0(Object obj, int i12) {
        this.f5024a = i12;
        this.f5025b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5024a) {
            case 0:
                e0.f((e0) this.f5025b);
                break;
            case 1:
                AddOnRecommendListPage.a((AddOnRecommendListPage) this.f5025b);
                break;
            case 2:
                ANCESVenueWarmUpEntranceViewHolderSimple.n0((ANCESVenueWarmUpEntranceViewHolderSimple) this.f5025b);
                break;
            case 3:
                com.aliexpress.sky.user.manager.r.q((m61.a) this.f5025b);
                break;
            case 4:
                hm0.h.l((hm0.h) this.f5025b);
                break;
            default:
                CartChoiceBarView.i((CartChoiceBarView) this.f5025b);
                break;
        }
    }
}
