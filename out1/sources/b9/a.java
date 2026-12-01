package b9;

import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.adc.dev.devtools.pannel.e;
import com.aliexpress.android.aeaicart.ui.island.DynamicIslandImpl;
import com.aliexpress.android.aeaicart.ui.island.c;
import com.aliexpress.android.aehome.page.NewHomeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4501b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4500a = i10;
        this.f4501b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4500a) {
            case 0:
                b.a((b) this.f4501b);
                break;
            case 1:
                MainActivity.H((MainActivity) this.f4501b);
                break;
            case 2:
                e.a((e) this.f4501b);
                break;
            case 3:
                c.a((DynamicIslandImpl.initIslandBarView.3) this.f4501b);
                break;
            case 4:
                NewHomeFragment.K2((NewHomeFragment) this.f4501b);
                break;
            default:
                r60.a.a((r60.a) this.f4501b);
                break;
        }
    }
}
