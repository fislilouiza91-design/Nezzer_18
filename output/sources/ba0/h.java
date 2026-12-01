package ba0;

import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.module.addon.anc.engine.ANCAddOnBaseViewModel;
import com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl;
import com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl$initIslandBarView$3;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5733b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f5732a = i12;
        this.f5733b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5732a) {
            case 0:
                k.e((k) this.f5733b);
                break;
            case 1:
                AddOnRecommendListPage.c((AddOnRecommendListPage) this.f5733b);
                break;
            case 2:
                ANCAddOnBaseViewModel.O0((ANCAddOnBaseViewModel) this.f5733b);
                break;
            case 3:
                DynamicIslandImpl.a((DynamicIslandImpl$initIslandBarView$3) this.f5733b);
                break;
            case 4:
                ra.a.b((oa.a) this.f5733b);
                break;
            default:
                SkyPasskeyBindActivity.o((SkyPasskeyBindActivity) this.f5733b);
                break;
        }
    }
}
