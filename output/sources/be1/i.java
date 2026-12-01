package be1;

import android.view.View;
import android.widget.PopupWindow;
import com.alibaba.aliexpress.android.search.image.view.SearchProductSimilarFragment;
import com.alibaba.aliexpresshd.home.ui.MiddlePageActivity;
import com.alibaba.global.payment.ui.widgets.VerifyPasswordView;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.AISkuUSSKUPropertyValuesViewV2;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;
import com.aliexpress.w.library.page.home.component.pad2.PADDueAmountViewHolder;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5881b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f5880a = i12;
        this.f5881b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5880a) {
            case 0:
                PADDueAmountViewHolder.V(view, (String) this.f5881b);
                break;
            case 1:
                MiddlePageActivity.p((MiddlePageActivity) this.f5881b, view);
                break;
            case 2:
                VerifyPasswordView.c((VerifyPasswordView) this.f5881b, view);
                break;
            case 3:
                AISkuUSSKUPropertyValuesViewV2.a((GalaxySKUProperty) this.f5881b, view);
                break;
            case 4:
                CartPersistenceService.h((LinkedHashMap) this.f5881b, view);
                break;
            case 5:
                PlaceOrderActivity.p((PopupWindow) this.f5881b, view);
                break;
            default:
                SearchProductSimilarFragment.E2((SearchProductSimilarFragment) this.f5881b, view);
                break;
        }
    }
}
