package aw0;

import android.view.View;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.component.photopicker.VideoFragment;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import com.aliexpress.module.placeorder.biz.components_us.order_total.galaxy.USOrderTotalVH$create$1;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5264b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f5263a = i12;
        this.f5264b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5263a) {
            case 0:
                USOrderTotalVH$create$1.Y((iw0.d) this.f5264b, view);
                break;
            case 1:
                RcmdTabPageFragment.G2((RcmdTabPageFragment) this.f5264b, view);
                break;
            case 2:
                ((VideoFragment) this.f5264b).doBack();
                break;
            case 3:
                HomeQuickDebugActivity.r((HomeQuickDebugActivity) this.f5264b, view);
                break;
            default:
                SkyCreatePasskeyActivity.q((SkyCreatePasskeyActivity) this.f5264b, view);
                break;
        }
    }
}
