package aa0;

import android.app.Activity;
import android.view.View;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                h0.c((Activity) this.b, view);
                break;
            case 1:
                AISkuNPSKUFlatStylePropertyValuesView.c((GalaxySKUProperty) this.b, view);
                break;
            case 2:
                OrderConfirmReceiptGoodsDialog.E2((OrderConfirmReceiptGoodsDialog) this.b, view);
                break;
            case 3:
                ((hd0.a) this.b).dismiss();
                break;
            default:
                SkyPasskeyCreateAccountFragment.T2((SkyPasskeyCreateAccountFragment) this.b, view);
                break;
        }
    }
}
