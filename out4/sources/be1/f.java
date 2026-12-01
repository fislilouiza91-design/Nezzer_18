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
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                PADBillViewHolder.V(view, (List) this.b);
                break;
            case 1:
                CartChoiceBarManager.a((CartChoiceBarManager) this.b, view);
                break;
            case 2:
                SkyEditText.b((SkyEditText) this.b, view);
                break;
            case 3:
                SearchProductSimilarFragment.G2((SearchProductSimilarFragment) this.b, view);
                break;
            default:
                CouponCodeDialogV2Fragment.K2((CouponCodeDialogV2Fragment) this.b, view);
                break;
        }
    }
}
