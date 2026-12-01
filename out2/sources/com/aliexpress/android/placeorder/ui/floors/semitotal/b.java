package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.picview.AIPicViewFragment;
import com.aliexpress.module.mytrace.RecentlyViewedFragment;
import com.aliexpress.module.placeorder.biz.ui.half.PlaceOrderHalfScreenActivity;
import com.aliexpress.sky.user.widgets.SkySnsGuideView;
import com.aliexpress.w.library.widget.BonusAndCardTooBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                c.b((c) this.b, view);
                break;
            case 1:
                RecentlyViewedFragment recentlyViewedFragment = (RecentlyViewedFragment) this.b;
                boolean z = !recentlyViewedFragment.F;
                recentlyViewedFragment.F = z;
                recentlyViewedFragment.n.setExpanded(z);
                if (!recentlyViewedFragment.F) {
                    recentlyViewedFragment.D.setImageResource(2131232181);
                    com.aliexpress.module.mytrace.e eVar = recentlyViewedFragment.G;
                    if (eVar != null) {
                        eVar.e();
                    }
                } else {
                    recentlyViewedFragment.D.setImageResource(2131232185);
                    com.aliexpress.module.mytrace.e eVar2 = recentlyViewedFragment.G;
                    if (eVar2 != null) {
                        eVar2.d();
                    }
                }
                break;
            case 2:
                SkySnsGuideView.a((SkySnsGuideView) this.b, view);
                break;
            case 3:
                BonusAndCardTooBar.a((BonusAndCardTooBar) this.b, view);
                break;
            case 4:
                AIPicViewFragment.I2((AIPicViewFragment) this.b, view);
                break;
            case 5:
                o10.a.e((o10.a) this.b, view);
                break;
            default:
                PlaceOrderHalfScreenActivity.J((PlaceOrderHalfScreenActivity) this.b, view);
                break;
        }
    }
}
