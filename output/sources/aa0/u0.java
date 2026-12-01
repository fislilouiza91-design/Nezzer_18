package aa0;

import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.android.moduleaisku.ui.AISkuAddCartToastActivity;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f455b;

    public /* synthetic */ u0(Object obj, int i12) {
        this.f454a = i12;
        this.f455b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.jvm.internal.Lambda, kv1.a] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f454a) {
            case 0:
                v0.c((Application) this.f455b);
                break;
            case 1:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1((Context) this.f455b);
                break;
            case 2:
                AdcPageFragment.onPageLoad$lambda$5((AdcPageFragment) this.f455b);
                break;
            case 3:
                AISkuAddCartToastActivity.p((AISkuAddCartToastActivity) this.f455b);
                break;
            case 4:
                com.aliexpress.android.placeorder.repo.k.c.c((Lambda) this.f455b);
                break;
            case 5:
                ANCCartChoiceBarImpl.b((ANCCartChoiceBarImpl) this.f455b);
                break;
            case 6:
                ((ANCMyAEMixFragment) this.f455b).c3();
                break;
            case 7:
                com.aliexpress.sky.user.util.x.a((View) this.f455b);
                break;
            default:
                SkyPasskeySettingActivity.k((SkyPasskeySettingActivity) this.f455b);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u0(kv1.a aVar) {
        this.f454a = 4;
        this.f455b = (Lambda) aVar;
    }
}
