package cm0;

import android.view.View;
import com.aliexpress.android.aeaicart.ui.widget.BagsPopupManager;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.AISkuNSSKUPropertyValuesViewV2;
import com.aliexpress.component.photopicker.pop.PhotoPickerDialogFragment;
import com.aliexpress.module.cart.biz.components.cart_summary.data.ChosenCartLineItem;
import com.aliexpress.module.global.payment.test.AEGlobalPaymentCopyTestActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6807b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f6806a = i12;
        this.f6807b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6806a) {
            case 0:
                com.aliexpress.module.cart.us.cart_summary.widget.b.T((ChosenCartLineItem) this.f6807b, view);
                break;
            case 1:
                BagsPopupManager.e(view, (Lambda) this.f6807b);
                break;
            case 2:
                AISkuNSSKUPropertyValuesViewV2.d((GalaxySKUProperty) this.f6807b, view);
                break;
            case 3:
                AEGlobalPaymentCopyTestActivity.n((AEGlobalPaymentCopyTestActivity) this.f6807b, view);
                break;
            default:
                ((PhotoPickerDialogFragment) this.f6807b).E2(false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a(kv1.a aVar) {
        this.f6806a = 1;
        this.f6807b = (Lambda) aVar;
    }
}
