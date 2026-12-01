package be1;

import android.view.View;
import com.alibaba.aliexpresshd.home.ui.PlaceholderActivity;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.module.myae.anc.e0;
import com.aliexpress.module.settings.privacy.views.PrivacySettingsFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.w.library.page.home.component.pad2.PendingBillViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class p implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                PendingBillViewHolder.V(view, (List) this.b);
                break;
            case 1:
                PlaceholderActivity.n((PlaceholderActivity) this.b, view);
                break;
            case 2:
                VerifyEntryActivity.m((VerifyEntryActivity) this.b, view);
                break;
            case 3:
                BottomBarView.n(view, (BottomBarView) this.b);
                break;
            case 4:
                com.aliexpress.module.cart.manage.d.a.S((com.aliexpress.module.cart.manage.d.a) this.b, view);
                break;
            case 5:
                e0.g((e0) this.b, view);
                break;
            case 6:
                PrivacySettingsFragment.E2((PrivacySettingsFragment) this.b);
                break;
            default:
                SkyEditTextForEmailOrPhone.c((SkyEditTextForEmailOrPhone) this.b, view);
                break;
        }
    }
}
