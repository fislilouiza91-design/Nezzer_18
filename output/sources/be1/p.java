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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5899b;

    public /* synthetic */ p(Object obj, int i12) {
        this.f5898a = i12;
        this.f5899b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5898a) {
            case 0:
                PendingBillViewHolder.V(view, (List) this.f5899b);
                break;
            case 1:
                PlaceholderActivity.n((PlaceholderActivity) this.f5899b, view);
                break;
            case 2:
                VerifyEntryActivity.m((VerifyEntryActivity) this.f5899b, view);
                break;
            case 3:
                BottomBarView.n(view, (BottomBarView) this.f5899b);
                break;
            case 4:
                com.aliexpress.module.cart.manage.d.a.S((com.aliexpress.module.cart.manage.d.a) this.f5899b, view);
                break;
            case 5:
                e0.g((e0) this.f5899b, view);
                break;
            case 6:
                PrivacySettingsFragment.E2((PrivacySettingsFragment) this.f5899b);
                break;
            default:
                SkyEditTextForEmailOrPhone.c((SkyEditTextForEmailOrPhone) this.f5899b, view);
                break;
        }
    }
}
