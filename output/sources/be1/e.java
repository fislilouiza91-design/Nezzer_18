package be1;

import android.view.View;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.module.placeorder.biz.ui.code_popup.CouponCodeDialogV2Fragment;
import com.aliexpress.w.library.page.home.component.pad2.PADBillViewHolder;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5871b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f5870a = i12;
        this.f5871b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5870a) {
            case 0:
                PADBillViewHolder.Z(view, (List) this.f5871b);
                break;
            case 1:
                PlaceOrderActivity.v((PlaceOrderActivity) this.f5871b, view);
                break;
            case 2:
                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.t((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this.f5871b, view);
                break;
            case 3:
                CouponCodeDialogV2Fragment.J2((CouponCodeDialogV2Fragment) this.f5871b, view);
                break;
            default:
                vl0.a.P2((vl0.a) this.f5871b, view);
                break;
        }
    }
}
