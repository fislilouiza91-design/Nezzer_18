package a5;

import android.content.Context;
import android.view.View;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer;
import com.alibaba.aliexpress.android.search.core.pop.feedback.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.AuthCardPollingResultPageViewModel2;
import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;
import sh1.h;
import sh1.i;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f24a = i10;
        this.f25b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24a) {
            case 0:
                d.a((d) this.f25b);
                break;
            case 1:
                ProfileInstallerInitializer.writeInBackground((Context) this.f25b);
                break;
            case 2:
                b30.a aVar = (b30.a) this.f25b;
                aVar.getClass();
                try {
                    JSONObject jSONObjectH = aVar.h();
                    if (jSONObjectH != null) {
                        k.q(aVar.g(), JSON.toJSONString(jSONObjectH));
                    }
                } catch (Throwable th2) {
                    t30.f.h("PopFileHelper.saveStringToFile.error.", th2);
                    return;
                }
                break;
            case 3:
                q.a((FeedbackContainer) this.f25b);
                break;
            case 4:
                AuthCardPollingResultPageViewModel2.G1((AuthCardPollingResultPageViewModel2) this.f25b);
                break;
            case 5:
                InitUserGrowthLifeCycleListener.b.c((InitUserGrowthLifeCycleListener) this.f25b);
                break;
            case 6:
                OpenWalletCommonPageFragment.V2((View) this.f25b);
                break;
            default:
                i iVar = (i) this.f25b;
                iVar.getClass();
                iVar.d.f(new h(iVar));
                break;
        }
    }
}
