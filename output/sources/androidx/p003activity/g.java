package androidx.p003activity;

import android.app.Activity;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.webview.PageLayerManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1185b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f1184a = i12;
        this.f1185b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1184a) {
            case 0:
                ComponentActivity.f fVar = (ComponentActivity.f) this.f1185b;
                Runnable runnable = fVar.f1148b;
                if (runnable != null) {
                    runnable.run();
                    fVar.f1148b = null;
                }
                break;
            case 1:
                MainActivity.L((MainActivity) this.f1185b);
                break;
            case 2:
                KRHomeFragmentV5.K2((KRHomeFragmentV5) this.f1185b);
                break;
            case 3:
                ((ITrafficDIService) this.f1185b).trackEvent("setting");
                break;
            default:
                PageLayerManager.d.a((Activity) this.f1185b);
                break;
        }
    }
}
