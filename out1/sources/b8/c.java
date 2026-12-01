package b8;

import androidx.p001activity.result.ActivityResult;
import com.alibaba.aliexpress.android.search.activate.nav.SearchAncFragment;
import com.alibaba.global.payment.ui.widgets.KlarnaView;
import com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.module.cart.biz.data.CartRepositoryImpl;
import com.aliexpress.module.global.payment.test.AEFrontPaymentSceneTestFragment;
import com.aliexpress.module.view.settings.NotificationSettingsFragment;
import d61.f;
import up0.p;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f.a, SimpleTextInputLayout.c, r40.b.a, g, androidx.p001activity.result.a, zg0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4496b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f4495a = i10;
        this.f4496b = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout.c
    public void a(String str) {
        KlarnaView.c((KlarnaView) this.f4496b, str);
    }

    public void accept(Object obj) {
        switch (this.f4495a) {
            case 3:
                CartRepositoryImpl.F((CartRepositoryImpl.asyncRequest.3) this.f4496b, obj);
                break;
            default:
                com.aliexpress.module.global.payment.test.b.J2((AEFrontPaymentSceneTestFragment.initData.2) this.f4496b, obj);
                break;
        }
    }

    @Override // androidx.p001activity.result.a
    public void c(Object obj) {
        NotificationSettingsFragment.N2((NotificationSettingsFragment) this.f4496b, (ActivityResult) obj);
    }

    public void onConfigUpdate(String str) {
        r40.a.a((r40.a) this.f4496b, str);
    }

    public void onShake() {
        NewHomeFragment.G2((NewHomeFragment) this.f4496b);
    }

    public Object run(f.b bVar) {
        switch (this.f4495a) {
            case 0:
                return SearchAncFragment.E2((SearchAncFragment) this.f4496b, (f.e) bVar);
            default:
                return p.a((p) this.f4496b, (f.e) bVar);
        }
    }
}
