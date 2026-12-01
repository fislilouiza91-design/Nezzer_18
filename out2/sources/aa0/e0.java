package aa0;

import android.app.Activity;
import android.view.View;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.aliexpress.android.aesearch.srp.module.waterfall.noresult.NoResultFloorViewHolder;
import com.aliexpress.component.photopicker.pop.PhotoPickerDialogFragment;
import com.aliexpress.module.placeorder.biz.ui.DxNetOnActivity;
import com.aliexpress.module.qrcode.view.QRScanActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                h0.b((Activity) this.b, view);
                break;
            case 1:
                RadioItemView.f((RadioItemView) this.b, view);
                break;
            case 2:
                DxNetOnActivity.p((DxNetOnActivity) this.b, view);
                break;
            case 3:
                QRScanActivity.n((QRScanActivity) this.b);
                break;
            case 4:
                ((PhotoPickerDialogFragment) this.b).dismissAllowingStateLoss();
                break;
            case 5:
                NoResultFloorViewHolder.S((NoResultFloorViewHolder) this.b, view);
                break;
            default:
                ut.a.e((ut.a) this.b, view);
                break;
        }
    }
}
