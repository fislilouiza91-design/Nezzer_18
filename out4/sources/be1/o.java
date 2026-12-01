package be1;

import android.content.Context;
import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.module.addon.anc.biz.components.search.ANCSearchVH;
import com.aliexpress.module.cart.manage.CartManageDialog;
import com.aliexpress.module.myae.anc.e0;
import com.aliexpress.module.settings.privacy.views.PrivacyQDSettingsFragment;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class o implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                PendingBillViewHolder.Y(view, (List) this.b);
                break;
            case 1:
                BottomBarView.i(view, (BottomBarView) this.b);
                break;
            case 2:
                CartManageDialog.H2((CartManageDialog) this.b, view);
                break;
            case 3:
                e0.e((e0) this.b, view);
                break;
            case 4:
                PrivacyQDSettingsFragment privacyQDSettingsFragment = (PrivacyQDSettingsFragment) this.b;
                privacyQDSettingsFragment.getClass();
                az0.e eVar = new az0.e(privacyQDSettingsFragment.getContext(), privacyQDSettingsFragment.getString(2131886194), privacyQDSettingsFragment.getString(2131886192), privacyQDSettingsFragment.getString(2131886191), new com.alibaba.aliexpresshd.push.b(), privacyQDSettingsFragment.getString(2131886190), new com.alibaba.aliexpresshd.push.b());
                eVar.create();
                eVar.show();
                break;
            case 5:
                WalletHomeBaseFragment.K2((BaseFloorContainerViewModel) this.b, view);
                break;
            default:
                ANCSearchVH.VH.T((Context) this.b, view);
                break;
        }
    }
}
