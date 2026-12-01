package aa0;

import android.app.Activity;
import android.view.View;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f379b;

    public /* synthetic */ b0(Object obj, int i12) {
        this.f378a = i12;
        this.f379b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f378a) {
            case 0:
                h0.c((Activity) this.f379b, view);
                break;
            case 1:
                AISkuNPSKUFlatStylePropertyValuesView.c((GalaxySKUProperty) this.f379b, view);
                break;
            case 2:
                OrderConfirmReceiptGoodsDialog.E2((OrderConfirmReceiptGoodsDialog) this.f379b, view);
                break;
            case 3:
                ((hd0.a) this.f379b).dismiss();
                break;
            default:
                SkyPasskeyCreateAccountFragment.T2((SkyPasskeyCreateAccountFragment) this.f379b, view);
                break;
        }
    }
}
