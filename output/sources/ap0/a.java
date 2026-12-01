package ap0;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextView;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import cx.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5005b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f5004a = i12;
        this.f5005b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5004a) {
            case 0:
                b.s(view, (vo0.a) this.f5005b);
                break;
            case 1:
                BottomBarView.k(view, (BottomBarView) this.f5005b);
                break;
            case 2:
                AISkuFoldableTextView.b((AISkuFoldableTextView) this.f5005b, view);
                break;
            case 3:
                ANCCartFragment.S2((ANCCartFragment) this.f5005b, view);
                break;
            case 4:
                SkyEditTextForEmailOrPhone.h((SkyEditTextForEmailOrPhone) this.f5005b, view);
                break;
            default:
                c.a((c) this.f5005b, view);
                break;
        }
    }
}
