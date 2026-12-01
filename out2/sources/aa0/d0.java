package aa0;

import android.app.Activity;
import android.view.View;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.fragments.PaymentContainerFragment;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                h0.e((Activity) this.b, (String) this.c, view);
                break;
            case 1:
                PaymentContainerFragment.a.a((PaymentContainerFragment.a) this.b, (NavToolbarData.FlipperItem) this.c, view);
                break;
            case 2:
                RadioItemView.i((RadioItem) this.b, (RadioItemView) this.c, view);
                break;
            case 3:
                AddonUniProgressBar.a(view, (AddonUniProgressBar) this.b, (String) this.c);
                break;
            case 4:
                AISkuNPSKUFlatStylePropertyValuesView.d((AISkuNPSKUFlatStylePropertyValuesView) this.b, (GalaxySKUProperty) this.c, view);
                break;
            default:
                rd1.a.T((rd1.a) this.b, (BonusItemDTO) this.c, view);
                break;
        }
    }

    public /* synthetic */ d0(String str, AddonUniProgressBar addonUniProgressBar) {
        this.a = 3;
        this.c = str;
        this.b = addonUniProgressBar;
    }
}
