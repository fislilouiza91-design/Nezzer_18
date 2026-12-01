package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import com.alibaba.aliexpresshd.home.splash.a0;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.viewmodel.s0;
import com.aliexpress.android.aehome.modules.categoryTab.ui.HomeCategoryTabModule;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.onboard.FirstInstallOnboardManager;
import com.aliexpress.module.share.ui.AEQRCodeActivity;
import o61.g0;
import o61.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2118b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2117a = i10;
        this.f2118b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2117a) {
            case 0:
                CredentialProviderCreatePublicKeyCredentialController.handleResponse$lambda$0((CredentialProviderCreatePublicKeyCredentialController) this.f2118b);
                break;
            case 1:
                a0.c((a0) this.f2118b);
                break;
            case 2:
                s0.Y0((BasePageViewModel$Companion$excuteCollect$1) this.f2118b);
                break;
            case 3:
                HomeCategoryTabModule.q((HomeCategoryTabModule) this.f2118b);
                break;
            case 4:
                FirstInstallOnboardManager.registerOnboardPopUp.1.d((FirstInstallOnboardManager.registerOnboardPopUp.1.getPopUpFragment.onContinueClick.1) this.f2118b);
                break;
            case 5:
                g0.j((t) this.f2118b);
                break;
            case 6:
                AEQRCodeActivity.a aVar = (AEQRCodeActivity.a) this.f2118b;
                String string = com.aidc.immortal.a.f6247a.getResources().getString(2131887089);
                AEQRCodeActivity aEQRCodeActivity = aVar.a;
                ToastUtil.b(aEQRCodeActivity, 1, string);
                aEQRCodeActivity.finish();
                break;
            default:
                zl0.e.f((zl0.e) this.f2118b);
                break;
        }
    }
}
