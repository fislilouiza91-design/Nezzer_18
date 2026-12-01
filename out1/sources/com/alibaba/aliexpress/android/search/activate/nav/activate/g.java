package com.alibaba.aliexpress.android.search.activate.nav.activate;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.module.feedback.region.us.FeedbackFragment;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.aliexpress.module.shippingmethod.v2.engine.ShippingMainViewModel;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements yu1.g, bo0.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6679b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f6678a = i10;
        this.f6679b = obj;
    }

    public void a() {
        FeedbackFragment feedbackFragment = ((yn0.h) this.f6679b).e;
        try {
            ke.i.F(feedbackFragment.getPage(), "DetailFeedbackContentTranslate", feedbackFragment.getKvMap());
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public void accept(Object obj) {
        switch (this.f6678a) {
            case 0:
                h.p1((ActivateViewModel$refresh$2) this.f6679b, obj);
                break;
            case 1:
                GalaxyPlaceOrderMainViewModel.e1((GalaxyPlaceOrderMainViewModel.normalRefresh.1) this.f6679b, obj);
                break;
            default:
                ShippingMainViewModel.p1((ShippingMainViewModel.refreshShippingMethodData.1) this.f6679b, obj);
                break;
        }
    }
}
