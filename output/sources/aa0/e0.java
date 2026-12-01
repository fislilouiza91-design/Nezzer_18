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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f393b;

    public /* synthetic */ e0(Object obj, int i12) {
        this.f392a = i12;
        this.f393b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f392a) {
            case 0:
                h0.b((Activity) this.f393b, view);
                break;
            case 1:
                RadioItemView.f((RadioItemView) this.f393b, view);
                break;
            case 2:
                DxNetOnActivity.p((DxNetOnActivity) this.f393b, view);
                break;
            case 3:
                QRScanActivity.n((QRScanActivity) this.f393b);
                break;
            case 4:
                ((PhotoPickerDialogFragment) this.f393b).dismissAllowingStateLoss();
                break;
            case 5:
                NoResultFloorViewHolder.S((NoResultFloorViewHolder) this.f393b, view);
                break;
            default:
                ut.a.e((ut.a) this.f393b, view);
                break;
        }
    }
}
