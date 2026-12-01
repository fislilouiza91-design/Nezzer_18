package androidx.profileinstaller;

import android.content.Context;
import android.widget.ImageView;
import com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.aliexpress.android.aesearch.srp.module.brandzone.BrandZoneBackgroundModule;
import o61.f0;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3249c;

    public /* synthetic */ h(Object obj, Object obj2, int i10) {
        this.f3247a = i10;
        this.f3248b = obj;
        this.f3249c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3247a) {
            case 0:
                ((ProfileInstallerInitializer) this.f3248b).lambda$delayAfterFirstFrame$0((Context) this.f3249c);
                break;
            case 1:
                AuthCardPollingResultPageViewModel2.H1((hk.a) this.f3248b, (AuthCardPollingResultPageViewModel2) this.f3249c);
                break;
            case 2:
                com.aliexpress.adc.cache.f.d((String) this.f3248b, (byte[]) this.f3249c);
                break;
            case 3:
                com.aliexpress.android.aehome.page.l.S0((com.aliexpress.android.aehome.page.l) this.f3248b, (sw.c) this.f3249c);
                break;
            case 4:
                BrandZoneBackgroundModule.p((ImageView) this.f3248b, (BrandZoneBackgroundModule) this.f3249c);
                break;
            default:
                g0.E((PasskeyChallengeResult.ReturnObjectBean) this.f3248b, (f0) this.f3249c);
                break;
        }
    }
}
