package be1;

import android.view.View;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.aliexpress.android.aeaicart.usecase.CartChoiceBarManager;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV2Fragment;
import com.aliexpress.sky.user.widgets.SkyEditText;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5873b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f5872a = i12;
        this.f5873b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5872a) {
            case 0:
                PADBillViewHolder.V(view, (List) this.f5873b);
                break;
            case 1:
                CartChoiceBarManager.a((CartChoiceBarManager) this.f5873b, view);
                break;
            case 2:
                SkyEditText.b((SkyEditText) this.f5873b, view);
                break;
            case 3:
                SearchProductSimilarFragment.G2((SearchProductSimilarFragment) this.f5873b, view);
                break;
            default:
                CouponCodeDialogV2Fragment.K2((CouponCodeDialogV2Fragment) this.f5873b, view);
                break;
        }
    }
}
