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
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v0.c((Application) this.b);
                break;
            case 1:
                AppCompatDelegate.a((Context) this.b);
                break;
            case 2:
                AdcPageFragment.onPageLoad$lambda$5((AdcPageFragment) this.b);
                break;
            case 3:
                AISkuAddCartToastActivity.p((AISkuAddCartToastActivity) this.b);
                break;
            case 4:
                com.aliexpress.android.placeorder.repo.k.c.c((Lambda) this.b);
                break;
            case 5:
                ANCCartChoiceBarImpl.b((ANCCartChoiceBarImpl) this.b);
                break;
            case 6:
                ((ANCMyAEMixFragment) this.b).c3();
                break;
            case 7:
                com.aliexpress.sky.user.util.x.a((View) this.b);
                break;
            default:
                SkyPasskeySettingActivity.k((SkyPasskeySettingActivity) this.b);
                break;
        }
    }

    public /* synthetic */ u0(kv1.a aVar) {
        this.a = 4;
        this.b = (Lambda) aVar;
    }
}
