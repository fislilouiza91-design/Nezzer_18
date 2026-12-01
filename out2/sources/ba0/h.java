package ba0;

import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.module.addon.anc.engine.ANCAddOnBaseViewModel;
import com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k.e((k) this.b);
                break;
            case 1:
                AddOnRecommendListPage.c((AddOnRecommendListPage) this.b);
                break;
            case 2:
                ANCAddOnBaseViewModel.O0((ANCAddOnBaseViewModel) this.b);
                break;
            case 3:
                DynamicIslandImpl.a((DynamicIslandImpl.initIslandBarView.3) this.b);
                break;
            case 4:
                ra.a.b((oa.a) this.b);
                break;
            default:
                SkyPasskeyBindActivity.o((SkyPasskeyBindActivity) this.b);
                break;
        }
    }
}
