package be1;

import android.content.Context;
import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.addon.anc.biz.components.search.ANCSearchVH;
import com.aliexpress.module.global.wallet.ae.AEWalletBindCardActivity;
import com.aliexpress.module.myae.anc.e0;
import com.aliexpress.module.placeorder.biz.components_v2.product_item_list.dialog.ProductListDialogFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.w.library.page.home.bean.CreditAssetItem;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5901b;

    public /* synthetic */ q(Object obj, int i12) {
        this.f5900a = i12;
        this.f5901b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5900a) {
            case 0:
                PendingBillViewHolder.W((CreditAssetItem) this.f5901b, view);
                break;
            case 1:
                BottomBarView.f(view, (BottomBarView) this.f5901b);
                break;
            case 2:
                AISkuNPANCBottomBarVHV2.U((AISkuNPANCBottomBarVHV2) this.f5901b, view);
                break;
            case 3:
                AEWalletBindCardActivity.o((AEWalletBindCardActivity) this.f5901b, view);
                break;
            case 4:
                e0.b((e0) this.f5901b, view);
                break;
            case 5:
                SkyEditTextForEmailOrPhone.e((SkyEditTextForEmailOrPhone) this.f5901b, view);
                break;
            case 6:
                RebindVerifyFragment.p3((RebindVerifyFragment) this.f5901b, view);
                break;
            case 7:
                ProductListDialogFragment.F2((ProductListDialogFragment) this.f5901b, view);
                break;
            default:
                ANCSearchVH.VH.W((Context) this.f5901b, view);
                break;
        }
    }
}
