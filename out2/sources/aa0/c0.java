package aa0;

import android.app.Activity;
import android.view.View;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.fragments.PaymentContainerFragment;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c0(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                h0.a((Activity) this.b, (String) this.c, view);
                break;
            case 1:
                PaymentContainerFragment.H2((Lambda) this.b, (PaymentContainerFragment) this.c, view);
                break;
            case 2:
                RadioItemView.c((RadioItem) this.b, (RadioItemView) this.c, view);
                break;
            case 3:
                AddonUniProgressBar.b(view, (AddonUniProgressBar) this.b, (String) this.c);
                break;
            case 4:
                AISkuNPSKUFlatStylePropertyValuesView.e((AISkuNPSKUFlatStylePropertyValuesView) this.b, (GalaxySKUProperty) this.c, view);
                break;
            case 5:
                hd0.a aVar = ((hd0.a.C0135a) this.b).d;
                hd0.a.b bVar = aVar.c;
                if (bVar != null) {
                    bVar.c((com.aliexpress.component.photopicker.f) this.c);
                }
                aVar.dismiss();
                break;
            default:
                rd1.a.S((rd1.a) this.b, (BonusItemDTO) this.c, view);
                break;
        }
    }

    public /* synthetic */ c0(kv1.a aVar, PaymentContainerFragment paymentContainerFragment) {
        this.a = 1;
        this.b = (Lambda) aVar;
        this.c = paymentContainerFragment;
    }
}
