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
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                PendingBillViewHolder.W((CreditAssetItem) this.b, view);
                break;
            case 1:
                BottomBarView.f(view, (BottomBarView) this.b);
                break;
            case 2:
                AISkuNPANCBottomBarVHV2.U((AISkuNPANCBottomBarVHV2) this.b, view);
                break;
            case 3:
                AEWalletBindCardActivity.o((AEWalletBindCardActivity) this.b, view);
                break;
            case 4:
                e0.b((e0) this.b, view);
                break;
            case 5:
                SkyEditTextForEmailOrPhone.e((SkyEditTextForEmailOrPhone) this.b, view);
                break;
            case 6:
                RebindVerifyFragment.p3((RebindVerifyFragment) this.b, view);
                break;
            case 7:
                ProductListDialogFragment.F2((ProductListDialogFragment) this.b, view);
                break;
            default:
                ANCSearchVH.VH.W((Context) this.b, view);
                break;
        }
    }
}
