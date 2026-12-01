package be1;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.loadmore.viewmore.SearchViewMoreDelegate;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5895b;

    public /* synthetic */ n(Object obj, int i12) {
        this.f5894a = i12;
        this.f5895b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5894a) {
            case 0:
                PendingBillViewHolder.Z(view, (List) this.f5895b);
                break;
            case 1:
                BottomBarView.c(view, (BottomBarView) this.f5895b);
                break;
            case 2:
                AISkuCountrySizeTypeFragment.F2((AISkuCountrySizeTypeFragment) this.f5895b, view);
                break;
            case 3:
                SearchViewMoreDelegate.s((SearchViewMoreDelegate.a) this.f5895b, view);
                break;
            default:
                CouponCodeDialogV3Fragment.I2((CouponCodeDialogV3Fragment) this.f5895b, view);
                break;
        }
    }
}
