package cm0;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment;
import com.aliexpress.android.order.ui.widget.z;
import com.aliexpress.module.cart.cod.dialog.CODCapDialog;
import com.aliexpress.module.cart.dynamic_island.IslandViewHolder;
import com.aliexpress.module.cart.us.cart_summary.widget.UsSummaryInfoLayout;
import com.aliexpress.module.onboard.ui.cookies.LandingCookieFragment;
import com.aliexpress.module.qrcode.view.XSLayoutV2;
import com.aliexpress.module.qrcode.view.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6812b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f6811a = i12;
        this.f6812b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f6812b;
        switch (this.f6811a) {
            case 0:
                UsSummaryInfoLayout.a((UsSummaryInfoLayout) obj, view);
                break;
            case 1:
                RadioItemView.j((RadioItemView) obj, view);
                break;
            case 2:
                CategoryFeedFragment.F2((CategoryFeedFragment) obj, view);
                break;
            case 3:
                z.K2((z) obj, view);
                break;
            case 4:
                IslandViewHolder.d((IslandViewHolder) obj, view);
                break;
            case 5:
                int i12 = XSLayoutV2.STATE_OPEN;
                ((n) ((XSLayoutV2.g) obj)).b();
                break;
            case 6:
                CODCapDialog.F2((CODCapDialog) obj, view);
                break;
            default:
                LandingCookieFragment.F2((LandingCookieFragment) obj, view);
                break;
        }
    }
}
