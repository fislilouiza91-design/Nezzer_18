package com.aliexpress.anc.recyclerview;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCShippingVH;
import com.aliexpress.component.ahe.view.widgets.ShopCounterView;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.w.library.widget.e;
import tu.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                BaseRecyclerView.a((BaseRecyclerView) this.b, view);
                break;
            case 1:
                AISkuNPANCShippingVH.U((AISkuNPANCShippingVH) this.b, view);
                break;
            case 2:
                ShopCounterView.c((ShopCounterView) this.b, view);
                break;
            case 3:
                e.a((e) this.b, view);
                break;
            case 4:
                SkyLoginRegisterGuideFragmentV3.U2((SkyLoginRegisterGuideFragmentV3) this.b, view);
                break;
            case 5:
                g.j((g) this.b, view);
                break;
            default:
                uc0.b bVar = (uc0.b) this.b;
                bVar.getClass();
                try {
                    if (view.getId() == 2131368458 && (view.getTag() instanceof String)) {
                        MarketingPopupFragment marketingPopupFragment = bVar.a;
                        Nav.d(marketingPopupFragment.getActivity()).z((String) view.getTag());
                        break;
                    }
                } catch (Exception e) {
                    l.d("CouponViewHolder", e, new Object[0]);
                }
                break;
        }
    }
}
